package com.bytedance.android.live;

import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import java.lang.reflect.Field;

/* loaded from: classes25.dex */
public class BaseDialogFragmentV2 extends DialogFragment implements SceneInterface {
    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/bytedance/android/live/BaseDialogFragmentV2";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "BaseDialogFragmentV2";
    }

    private void setFieldUseReflect(String str, Object obj) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        try {
            Field declaredField = BaseDialogFragmentV2.class.getSuperclass().getDeclaredField(str);
            declaredField.setAccessible(true);
            declaredField.set(this, obj);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.bas105", "sefieuseref1", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // androidx.fragment.app.DialogFragment
    public void show(FragmentManager fragmentManager, String str) {
        setFieldUseReflect("mDismissed", Boolean.FALSE);
        setFieldUseReflect("mShownByMe", Boolean.TRUE);
        FragmentTransaction fragmentTransactionBeginTransaction = fragmentManager.beginTransaction();
        fragmentTransactionBeginTransaction.add(this, str);
        fragmentTransactionBeginTransaction.commitAllowingStateLoss();
    }

    @Override // androidx.fragment.app.DialogFragment
    public int show(FragmentTransaction fragmentTransaction, String str) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        Boolean bool = Boolean.FALSE;
        setFieldUseReflect("mDismissed", bool);
        setFieldUseReflect("mShownByMe", Boolean.TRUE);
        fragmentTransaction.add(this, str);
        setFieldUseReflect("mViewDestroyed", bool);
        int iCommitAllowingStateLoss = fragmentTransaction.commitAllowingStateLoss();
        setFieldUseReflect("mBackStackId", Integer.valueOf(iCommitAllowingStateLoss));
        return iCommitAllowingStateLoss;
    }

    @Override // androidx.fragment.app.DialogFragment
    public void showNow(FragmentManager fragmentManager, String str) {
        setFieldUseReflect("mDismissed", Boolean.FALSE);
        setFieldUseReflect("mShownByMe", Boolean.TRUE);
        FragmentTransaction fragmentTransactionBeginTransaction = fragmentManager.beginTransaction();
        fragmentTransactionBeginTransaction.remove(this);
        fragmentTransactionBeginTransaction.add(this, str);
        try {
            fragmentTransactionBeginTransaction.commitNowAllowingStateLoss();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.l.bas105", "snow", "java/lang/Throwable", ProfileManager.VERSION);
            fragmentTransactionBeginTransaction.commitAllowingStateLoss();
        }
    }
}
