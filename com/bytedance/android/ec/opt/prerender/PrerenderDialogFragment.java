package com.bytedance.android.ec.opt.prerender;

import X.C351090Diq;
import X.C351100Dir;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.View;
import androidx.appcompat.app.AppCompatDialog;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.opt.prerender.PrerenderDialog;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public abstract class PrerenderDialogFragment extends Fragment implements DialogInterface.OnDismissListener, PrerenderDialog.HideListener, PrerenderDialog.ShowListener, PrerenderDialog.ShadowViewClickListener, SceneInterface {
    public int contentHeight;
    public PrerenderDialog dialog;
    public int hasCommitShowRequest = -1;
    public String attachParentId = "";
    public final C351090Diq fragmentLifeCycle = new FragmentManager.FragmentLifecycleCallbacks() { // from class: X.0Diq
        @Override // androidx.fragment.app.FragmentManager.FragmentLifecycleCallbacks
        public final void onFragmentDestroyed(FragmentManager fm, Fragment f) {
            Intrinsics.checkNotNullParameter(fm, "fm");
            Intrinsics.checkNotNullParameter(f, "f");
            super.onFragmentDestroyed(fm, f);
            String strValueOf = String.valueOf(f.hashCode());
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[Django] >> onFragmentDestroyed ");
            sb.append(strValueOf);
            sb.append(" attachFragments: ");
            sb.append(this.a.attachParentId);
            System.out.println((Object) StringBuilderCache.release(sb));
            if (Intrinsics.areEqual(strValueOf, this.a.attachParentId)) {
                this.a.dismissAllowingStateLoss();
            }
        }
    };

    public Integer getDialogStyle() {
        return null;
    }

    public String getSceneFullName() {
        return "com/bytedance/android/ec/opt/prerender/PrerenderDialogFragment";
    }

    public String getSceneSimpleName() {
        return "PrerenderDialogFragment";
    }

    public boolean needAdaptTranslucent() {
        return false;
    }

    public void onHideFinished() {
    }

    public void onHideStarted() {
    }

    @Override // com.bytedance.android.ec.opt.prerender.PrerenderDialog.ShowListener
    public void onPreShow() {
    }

    public void onShadowViewClick() {
    }

    public void onShowFinished() {
    }

    public void onShowStarted() {
    }

    public final int getContentHeight() {
        return this.contentHeight;
    }

    public final AppCompatDialog getDialog() {
        return this.dialog;
    }

    public final void dismiss() {
        dismissInner$default(this, false, 1, null);
    }

    public void dismissAllowingStateLoss() {
        dismissInner(true);
    }

    public void hide() {
        PrerenderDialog prerenderDialog = this.dialog;
        if (prerenderDialog != null) {
            prerenderDialog.hide();
        }
    }

    public final boolean isShowing() {
        PrerenderDialog prerenderDialog = this.dialog;
        if (prerenderDialog == null || !prerenderDialog.isShowing()) {
            return false;
        }
        return true;
    }

    public void show() {
        if (this.hasCommitShowRequest == 0) {
            this.hasCommitShowRequest = 1;
            return;
        }
        PrerenderDialog prerenderDialog = this.dialog;
        if (prerenderDialog == null) {
            return;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(prerenderDialog);
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        PrerenderDialog prerenderDialog;
        super.onDestroyView();
        PrerenderDialog prerenderDialog2 = this.dialog;
        if (prerenderDialog2 != null && !prerenderDialog2.isDismissed() && (prerenderDialog = this.dialog) != null) {
            prerenderDialog.dismiss();
        }
        PrerenderDialog prerenderDialog3 = this.dialog;
        if (prerenderDialog3 != null) {
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_setOnDismissListener(prerenderDialog3, null);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onDetach() {
        super.onDetach();
        this.dialog = null;
        FragmentManager fragmentManager = getFragmentManager();
        if (fragmentManager != null) {
            fragmentManager.unregisterFragmentLifecycleCallbacks(this.fragmentLifeCycle);
        }
    }

    public final void setContentHeight(int i) {
        this.contentHeight = i;
    }

    public final void hideOnClickShadow(boolean z) {
        PrerenderDialog prerenderDialog = this.dialog;
        if (prerenderDialog != null) {
            prerenderDialog.setHideOnClickShadow(z);
        }
    }

    public final void hideOnKeyBack(boolean z) {
        PrerenderDialog prerenderDialog = this.dialog;
        if (prerenderDialog != null) {
            prerenderDialog.setHideOnKeyBack(z);
        }
    }

    public final void setAttachParentId(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        this.attachParentId = id;
    }

    public void ensureNotReachHere(Exception e) {
        Intrinsics.checkNotNullParameter(e, "e");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        dismissInner(true);
    }

    private final void dismissInner(boolean z) {
        FragmentTransaction fragmentTransactionBeginTransaction;
        FragmentManager fragmentManager = getFragmentManager();
        if (fragmentManager != null && (fragmentTransactionBeginTransaction = fragmentManager.beginTransaction()) != null) {
            fragmentTransactionBeginTransaction.remove(this);
        } else {
            fragmentTransactionBeginTransaction = null;
        }
        if (z) {
            if (fragmentTransactionBeginTransaction != null) {
                fragmentTransactionBeginTransaction.commitAllowingStateLoss();
            }
        } else {
            if (fragmentTransactionBeginTransaction == null) {
                return;
            }
            fragmentTransactionBeginTransaction.commit();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        PrerenderDialog prerenderDialog;
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        C351100Dir c351100Dir = PrerenderDialog.Companion;
        Integer dialogStyle = getDialogStyle();
        boolean zNeedAdaptTranslucent = needAdaptTranslucent();
        c351100Dir.getClass();
        if (dialogStyle != null) {
            prerenderDialog = new PrerenderDialog(context, dialogStyle.intValue(), zNeedAdaptTranslucent);
        } else {
            prerenderDialog = new PrerenderDialog(context, 0, false);
        }
        this.dialog = prerenderDialog;
        FragmentManager fragmentManager = getFragmentManager();
        if (fragmentManager != null) {
            fragmentManager.registerFragmentLifecycleCallbacks(this.fragmentLifeCycle, false);
        }
    }

    public final void setWindowAnimation(int i, long j) {
        PrerenderDialog prerenderDialog = this.dialog;
        if (prerenderDialog != null) {
            prerenderDialog.setWindowAnimations(i);
        }
        PrerenderDialog prerenderDialog2 = this.dialog;
        if (prerenderDialog2 != null) {
            prerenderDialog2.setWindowAnimationsTime(j);
        }
    }

    public final void commit(FragmentManager manager, String tag) {
        Intrinsics.checkNotNullParameter(manager, "manager");
        Intrinsics.checkNotNullParameter(tag, "tag");
        try {
            FragmentTransaction fragmentTransactionBeginTransaction = manager.beginTransaction();
            Intrinsics.checkNotNullExpressionValue(fragmentTransactionBeginTransaction, "beginTransaction(...)");
            fragmentTransactionBeginTransaction.add(this, tag);
            fragmentTransactionBeginTransaction.commit();
            this.hasCommitShowRequest = 0;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.e.op.pre7.pre87", "com11", "java/lang/Exception", ProfileManager.VERSION);
            this.hasCommitShowRequest = -1;
            ensureNotReachHere(e);
        }
    }

    public final void commitNow(FragmentManager manager, String tag) {
        Intrinsics.checkNotNullParameter(manager, "manager");
        Intrinsics.checkNotNullParameter(tag, "tag");
        try {
            FragmentTransaction fragmentTransactionBeginTransaction = manager.beginTransaction();
            Intrinsics.checkNotNullExpressionValue(fragmentTransactionBeginTransaction, "beginTransaction(...)");
            fragmentTransactionBeginTransaction.add(this, tag);
            fragmentTransactionBeginTransaction.commitNow();
            this.hasCommitShowRequest = -1;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.e.op.pre7.pre87", "com11now", "java/lang/Exception", ProfileManager.VERSION);
            this.hasCommitShowRequest = -1;
            ensureNotReachHere(e);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        PrerenderDialog prerenderDialog = this.dialog;
        if (prerenderDialog != null) {
            prerenderDialog.setContentView(this.contentHeight, view);
        }
        PrerenderDialog prerenderDialog2 = this.dialog;
        if (prerenderDialog2 != null) {
            prerenderDialog2.setHideListener(this);
        }
        PrerenderDialog prerenderDialog3 = this.dialog;
        if (prerenderDialog3 != null) {
            prerenderDialog3.setShadowClickListener(this);
        }
        PrerenderDialog prerenderDialog4 = this.dialog;
        if (prerenderDialog4 != null) {
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_setOnDismissListener(prerenderDialog4, this);
        }
        PrerenderDialog prerenderDialog5 = this.dialog;
        if (prerenderDialog5 != null) {
            prerenderDialog5.setShowListener(this);
        }
        if (this.hasCommitShowRequest > 0) {
            this.hasCommitShowRequest = -1;
            PrerenderDialog prerenderDialog6 = this.dialog;
            if (prerenderDialog6 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(prerenderDialog6);
                return;
            }
            return;
        }
        PrerenderDialog prerenderDialog7 = this.dialog;
        if (prerenderDialog7 == null) {
            return;
        }
        prerenderDialog7.prepare();
    }

    public static /* synthetic */ void dismissInner$default(PrerenderDialogFragment prerenderDialogFragment, boolean z, int i, Object obj) {
        if (obj == null) {
            if ((i & 1) != 0) {
                z = false;
            }
            prerenderDialogFragment.dismissInner(z);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: dismissInner");
    }
}
