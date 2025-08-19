package com.bytedance.android.gamecp.business.comment.edit;

import X.C1261510ip8;
import X.C1261570ipE;
import X.C1627510sLS;
import X.C183P;
import X.C19615911i6;
import X.C846970X4i;
import X.InterfaceC19679111sI;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.ViewTreeObserver;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.FragmentTransaction;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.gamecp.business.comment.data.GamePromoteCommentViewModel;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class CommentEditorFullscreenActivity extends AppCompatActivity {
    public final Lazy a = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 6));
    public CommentEditorFullscreenDialog b;

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        CommentEditorFullscreenDialog commentEditorFullscreenDialog = this.b;
        if (commentEditorFullscreenDialog == null || !commentEditorFullscreenDialog.showDismissConfirmDialog()) {
            super.onBackPressed();
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.g.bu.com4.edi.CommentEditorFullscreenActivity", "com_bytedance_android_gamecp_business_comment_edit_CommentEditorFullscreenActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.a.g.bu.com4.edi.CommentEditorFullscreenActivity", "com_bytedance_android_gamecp_business_comment_edit_CommentEditorFullscreenActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        String name = CommentEditorFullscreenActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d00e2);
        getWindow().setSoftInputMode(16);
        C846970X4i.LJ(getWindow());
        CommentEditorFullscreenDialog commentEditorFullscreenDialog = new CommentEditorFullscreenDialog();
        this.b = commentEditorFullscreenDialog;
        commentEditorFullscreenDialog.setOnGlobalLayoutDelegate(new InterfaceC19679111sI() { // from class: X.0WUV
            @Override // X.InterfaceC19679111sI
            public final void LIZ(ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(this.LIZ.getWindow()).getViewTreeObserver(), onGlobalLayoutListener);
            }

            @Override // X.InterfaceC19679111sI
            public final void LIZIZ(ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(this.LIZ.getWindow()).getViewTreeObserver(), onGlobalLayoutListener);
            }
        });
        commentEditorFullscreenDialog.setDismissAction(new ALambdaS851S0100000_20(this, 5));
        C1627510sLS c1627510sLSLJFF = C183P.LJFF(GamePromoteCommentViewModel.class);
        if (!(c1627510sLSLJFF instanceof GamePromoteCommentViewModel)) {
            c1627510sLSLJFF = null;
        }
        GamePromoteCommentViewModel gamePromoteCommentViewModel = (GamePromoteCommentViewModel) c1627510sLSLJFF;
        if (gamePromoteCommentViewModel != null) {
            commentEditorFullscreenDialog.preloadData(C19615911i6.LIZ(gamePromoteCommentViewModel));
        }
        commentEditorFullscreenDialog.setArguments(getIntent().getExtras());
        FragmentTransaction fragmentTransactionBeginTransaction = getSupportFragmentManager().beginTransaction();
        Intrinsics.checkNotNullExpressionValue(fragmentTransactionBeginTransaction, "beginTransaction(...)");
        fragmentTransactionBeginTransaction.replace(R.id.hkp, commentEditorFullscreenDialog, "CommentEditorDialogV2");
        fragmentTransactionBeginTransaction.commit();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), CommentEditorFullscreenActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
