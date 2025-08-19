package com.bytedance.android.live.core.widget;

import X.C1DMB;
import Y.ARunnableS179S0200000_48;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.bytedance.android.live.BaseDialogFragmentV2;
import com.bytedance.android.logsdk.collect.data.ITrackData;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.collection.WeakContainer;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Iterator;
import java.util.Map;
import t.TimonTransmit;

/* loaded from: classes44.dex */
public class BaseDialogFragment extends BaseDialogFragmentV2 implements ITrackData {
    public WeakContainer<C1DMB> mMonitors = new WeakContainer<>();
    public DialogInterface.OnDismissListener mOnClickListener;
    public boolean mSoftKeyIsShow;
    public boolean mStatusActive;
    public boolean mStatusDestroyed;
    public boolean mStatusViewValid;

    @Override // com.bytedance.android.logsdk.collect.data.IEnvData
    public Map<String, Object> getEnvData() {
        return null;
    }

    @Override // com.bytedance.android.logsdk.collect.data.ITrackData
    public Map<String, Object> getPropertyParams() {
        return null;
    }

    @Override // com.bytedance.android.live.BaseDialogFragmentV2, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/bytedance/android/live/core/widget/BaseDialogFragment";
    }

    @Override // com.bytedance.android.live.BaseDialogFragmentV2, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "BaseDialogFragment";
    }

    @Override // com.bytedance.android.logsdk.collect.data.ITrackData
    public String getSpm() {
        return null;
    }

    @Override // com.bytedance.android.logsdk.collect.data.ITrackData
    public boolean isIgnored() {
        return false;
    }

    public boolean onBackPressed() {
        return false;
    }

    public void setUpWindowParams(int i) {
    }

    public boolean isActive() {
        return this.mStatusActive;
    }

    public boolean isDestroyed() {
        return this.mStatusDestroyed;
    }

    public boolean isViewValid() {
        return this.mStatusViewValid;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        this.mStatusViewValid = false;
    }

    public boolean isShowing() {
        if (getDialog() != null && getDialog().isShowing()) {
            return true;
        }
        return false;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        this.mStatusViewValid = false;
        this.mStatusDestroyed = true;
        if (!this.mMonitors.isEmpty()) {
            Iterator<C1DMB> it = this.mMonitors.iterator();
            while (it.hasNext()) {
                C1DMB next = it.next();
                if (next != null) {
                    next.onDestroy();
                }
            }
            this.mMonitors.clear();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() throws NoSuchMethodException, SecurityException {
        super.onPause();
        if (!this.mMonitors.isEmpty()) {
            Iterator<C1DMB> it = this.mMonitors.iterator();
            while (it.hasNext()) {
                C1DMB next = it.next();
                if (next != null) {
                    next.onPause();
                }
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() throws NoSuchMethodException, SecurityException {
        super.onResume();
        this.mStatusActive = true;
        if (!this.mMonitors.isEmpty()) {
            Iterator<C1DMB> it = this.mMonitors.iterator();
            while (it.hasNext()) {
                C1DMB next = it.next();
                if (next != null) {
                    next.onResume();
                }
            }
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStop() {
        super.onStop();
        this.mStatusActive = false;
        if (!this.mMonitors.isEmpty()) {
            Iterator<C1DMB> it = this.mMonitors.iterator();
            while (it.hasNext()) {
                C1DMB next = it.next();
                if (next != null) {
                    next.onStop();
                }
            }
        }
    }

    public void setOnDismissListener(DialogInterface.OnDismissListener onDismissListener) {
        this.mOnClickListener = onDismissListener;
    }

    public void registerLifeCycleMonitor(C1DMB c1dmb) {
        this.mMonitors.add(c1dmb);
    }

    public void unregisterLifeCycleMonitor(C1DMB c1dmb) {
        this.mMonitors.remove(c1dmb);
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.mStatusActive = false;
        this.mStatusViewValid = false;
        this.mStatusDestroyed = false;
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        super.onDismiss(dialogInterface);
        DialogInterface.OnDismissListener onDismissListener = this.mOnClickListener;
        if (onDismissListener != null) {
            onDismissListener.onDismiss(dialogInterface);
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        if (bundle != null) {
            bundle.putBoolean("WORKAROUND_FOR_BUG_19917_KEY", true);
        }
        super.onSaveInstanceState(bundle);
    }

    public void showIme(View view) {
        if (view == null) {
            return;
        }
        TimonTransmit.android_view_View_postDelayed(view, new ARunnableS179S0200000_48(this, view, 0), 100L);
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        super.onCancel(dialogInterface);
        try {
            dismiss();
        } catch (IllegalStateException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.co.w.bas113", "ocan1", "java/lang/IllegalStateException", ProfileManager.VERSION);
            dismissAllowingStateLoss();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$showIme$1(View view) {
        if (getActivity() == null) {
            return;
        }
        view.requestFocus();
        ((InputMethodManager) getActivity().getSystemService("input_method")).showSoftInput(view, 1);
        setUpWindowParams(0);
        this.mSoftKeyIsShow = true;
    }

    @Override // com.bytedance.android.live.BaseDialogFragmentV2, androidx.fragment.app.DialogFragment
    public void show(FragmentManager fragmentManager, String str) {
        super.show(fragmentManager, str);
    }

    @Override // com.bytedance.android.live.BaseDialogFragmentV2, androidx.fragment.app.DialogFragment
    public void showNow(FragmentManager fragmentManager, String str) {
        super.showNow(fragmentManager, str);
    }

    @Override // com.bytedance.android.live.BaseDialogFragmentV2, androidx.fragment.app.DialogFragment
    public int show(FragmentTransaction fragmentTransaction, String str) {
        return super.show(fragmentTransaction, str);
    }

    public static void show(FragmentActivity fragmentActivity, DialogFragment dialogFragment) {
        show(fragmentActivity, dialogFragment, dialogFragment.getClass().getCanonicalName());
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.mStatusViewValid = true;
        getDialog().setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: X.1DMA
            @Override // android.content.DialogInterface.OnKeyListener
            public final boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
                return this.a.lambda$onViewCreated$0(dialogInterface, i, keyEvent);
            }
        });
    }

    public static void show(FragmentManager fragmentManager, BaseDialogFragment baseDialogFragment) {
        if (fragmentManager != null && baseDialogFragment != null) {
            baseDialogFragment.show(fragmentManager, baseDialogFragment.getClass().getCanonicalName());
        }
    }

    public void hideIme(View view, int i) {
        if (view != null && getActivity() != null) {
            ((InputMethodManager) getActivity().getSystemService("input_method")).hideSoftInputFromWindow(view.getWindowToken(), 0);
            setUpWindowParams(i);
            this.mSoftKeyIsShow = false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean lambda$onViewCreated$0(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
        if (4 == i && 1 == keyEvent.getAction()) {
            return onBackPressed();
        }
        return false;
    }

    public static void show(FragmentActivity fragmentActivity, DialogFragment dialogFragment, String str) {
        if (fragmentActivity != null && dialogFragment != null) {
            dialogFragment.show(fragmentActivity.getSupportFragmentManager(), str);
        }
    }
}
