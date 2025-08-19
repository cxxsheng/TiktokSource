package X;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.text.TextUtils;
import android.view.Window;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonObject;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0Km9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C531500Km9 extends AbstractC1506330pC0 {
    public final String a;

    @Override // X.AbstractC1506330pC0, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
    public final String getName() {
        return this.a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C531500Km9(ContextProviderFactory contextProviderFactory) {
        super(contextProviderFactory);
        Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
        this.a = "darkMode";
    }

    @Override // X.AbstractC1506330pC0
    public final void handle(JSONObject params, InterfaceC537170KvI iReturn) {
        Activity activity;
        Window window;
        Dialog dialog;
        Fragment fragmentFindFragmentByTag;
        FragmentActivity fragmentActivity;
        FragmentManager supportFragmentManager;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(iReturn, "iReturn");
        String strOptString = params.optString("enable");
        try {
            Context context = getContext();
            Window window2 = null;
            if (context instanceof Activity) {
                activity = (Activity) context;
            } else {
                activity = null;
            }
            DialogFragment dialogFragment = (DialogFragment) getContextProviderFactory().provideInstance(DialogFragment.class);
            if (dialogFragment == null) {
                if (!(activity instanceof FragmentActivity) || (fragmentActivity = (FragmentActivity) activity) == null || (supportFragmentManager = fragmentActivity.getSupportFragmentManager()) == null) {
                    fragmentFindFragmentByTag = null;
                } else {
                    fragmentFindFragmentByTag = supportFragmentManager.findFragmentByTag("BulletPopUp");
                }
                if (fragmentFindFragmentByTag instanceof DialogFragment) {
                    dialogFragment = (DialogFragment) fragmentFindFragmentByTag;
                } else {
                    dialogFragment = null;
                }
            }
            if (activity == null) {
                window = null;
            } else {
                window = activity.getWindow();
            }
            C853490XTk.LIZIZ(activity, window, TextUtils.equals(strOptString, "true"));
            if (dialogFragment != null && (dialog = dialogFragment.getDialog()) != null) {
                window2 = dialog.getWindow();
            }
            C853490XTk.LIZIZ(activity, window2, TextUtils.equals(strOptString, "true"));
            iReturn.onSuccess(new JsonObject());
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bul.br.fra1.dar", "h", "java/lang/Exception", ProfileManager.VERSION);
            iReturn.onFailed(0, "");
        }
    }
}
