package X;

import android.app.Dialog;
import android.content.Context;
import android.view.Window;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.ec.core.utils.UIUtils;
import com.bytedance.android.ec.host.api.hybrid.ECBaseBridgeMethod;
import java.util.List;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0D7a, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C338070D7a extends ECBaseBridgeMethod {
    public final String a = "ec.setNavigationBarColor";

    @Override // com.bytedance.android.ec.host.api.hybrid.ECBaseBridgeMethod, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.ec.model.hybrid.IECBridgeMethod
    public final String getName() {
        return this.a;
    }

    @Override // com.bytedance.android.ec.host.api.hybrid.ECBaseBridgeMethod
    public final void handle(JSONObject params, ECBaseBridgeMethod.IReturn iReturn) {
        Window window;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(iReturn, "iReturn");
        String strOptString = params.optString("color", "");
        String strOptString2 = params.optString("parent_color", "");
        Intrinsics.checkNotNull(strOptString);
        if (strOptString.length() == 0) {
            iReturn.onFailed(0, "color is empty");
            return;
        }
        Context context = getContext();
        if (!(context instanceof AppCompatActivity)) {
            iReturn.onFailed(0, "context is not AppCompatActivity");
            return;
        }
        FragmentActivity fragmentActivity = (FragmentActivity) context;
        Intrinsics.checkNotNull(strOptString2);
        FragmentManager supportFragmentManager = fragmentActivity.getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        List<Fragment> fragments = supportFragmentManager.getFragments();
        Intrinsics.checkNotNullExpressionValue(fragments, "getFragments(...)");
        int size = fragments.size() - 1;
        while (true) {
            if (-1 < size) {
                Fragment fragment = (Fragment) CollectionsKt___CollectionsKt.getOrNull(fragments, size);
                if (fragment instanceof DialogFragment) {
                    DialogFragment dialogFragment = (DialogFragment) fragment;
                    if (dialogFragment.isVisible()) {
                        Lazy lazy = UIUtils.LIZ;
                        Dialog dialog = dialogFragment.getDialog();
                        if (dialog != null) {
                            window = dialog.getWindow();
                        } else {
                            window = null;
                        }
                        UIUtils.LJFF(window, strOptString);
                        UIUtils.LJFF(fragmentActivity.getWindow(), strOptString2);
                    }
                }
                size--;
            } else {
                Lazy lazy2 = UIUtils.LIZ;
                UIUtils.LJFF(fragmentActivity.getWindow(), strOptString);
                break;
            }
        }
        iReturn.onSuccess(new JSONObject());
    }
}
