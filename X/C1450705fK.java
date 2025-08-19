package X;

import android.os.Bundle;
import android.os.Parcelable;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.ss.android.ugc.aweme.im.sdk.relations.newpanel.ContactSelectFragment;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05fK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1450705fK extends Fragment implements SceneInterface {
    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/im/sdk/relations/newpanel/crossproess/SensitiveRootFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "SensitiveRootFragment";
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        IMLog.e("SensitiveRootFragment", "onDestroy");
    }

    @Override // androidx.fragment.app.Fragment
    public final void onPause() throws NoSuchMethodException, SecurityException {
        super.onPause();
        IMLog.e("SensitiveRootFragment", "onPause");
    }

    @Override // androidx.fragment.app.Fragment
    public final void onResume() throws NoSuchMethodException, SecurityException {
        super.onResume();
        IMLog.e("SensitiveRootFragment", "onResume");
    }

    @Override // androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        Parcelable parcelable;
        super.onCreate(bundle);
        IMLog.e("SensitiveRootFragment", "onCreate");
        Bundle arguments = getArguments();
        if (arguments != null) {
            parcelable = arguments.getParcelable("relation_params");
        } else {
            parcelable = null;
        }
        FragmentActivity activity = getActivity();
        if (activity != null && parcelable != null) {
            FragmentManager supportFragmentManager = activity.getSupportFragmentManager();
            Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
            if (!supportFragmentManager.isStateSaved() && !supportFragmentManager.isDestroyed()) {
                FragmentTransaction fragmentTransactionBeginTransaction = supportFragmentManager.beginTransaction();
                Intrinsics.checkNotNullExpressionValue(fragmentTransactionBeginTransaction, "beginTransaction(...)");
                ContactSelectFragment contactSelectFragment = new ContactSelectFragment();
                Bundle bundle2 = new Bundle();
                bundle2.putParcelable("key_enter_relation_select_params", parcelable);
                contactSelectFragment.setArguments(bundle2);
                fragmentTransactionBeginTransaction.add(contactSelectFragment, "SensitiveRootFragment");
                fragmentTransactionBeginTransaction.addToBackStack(null);
                fragmentTransactionBeginTransaction.commitAllowingStateLoss();
            }
        }
    }
}
