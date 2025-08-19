package X;

import Y.ACListenerS61S0100000_24;
import android.app.Activity;
import android.view.View;
import android.view.Window;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.arch.ui2.UIModule;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.ui.diggbury.view.DiggNewView2;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0d00, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1037610d00 extends UIModule<C1035300cwH, C1037520czr> implements InterfaceC1037540czt {
    public DiggNewView2 e;
    public Comment f;
    public long g;

    @Override // X.InterfaceC1037540czt
    public final void updateState() {
        Comment comment = this.f;
        if (comment == null) {
            return;
        }
        this.g = comment.getDiggCount();
        DiggNewView2 diggNewView2 = this.e;
        if (diggNewView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("diggNewView");
            diggNewView2 = null;
        }
        boolean zIsUserDigged = comment.isUserDigged();
        long j = this.g;
        if (diggNewView2 != null) {
            diggNewView2.LIZJ(j, zIsUserDigged, false);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1037610d00(C1037520czr viewModel) {
        super(viewModel);
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.g = -1L;
    }

    @Override // com.ss.android.ugc.aweme.arch.ui2.UIModule
    public final void LJJII(View rootView) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        super.LJJII(rootView);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.f62);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        DiggNewView2 diggNewView2 = (DiggNewView2) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.e = diggNewView2;
        if (diggNewView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("diggNewView");
            diggNewView2 = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(diggNewView2, new ACListenerS61S0100000_24(this, 62));
        C1037520czr c1037520czr = (C1037520czr) this.a;
        c1037520czr.getClass();
        c1037520czr.g = this;
    }

    @Override // X.InterfaceC1038770d1s
    public final void JU(InterfaceC374110Ees interfaceC374110Ees) {
        long diggCount;
        C1035300cwH s = (C1035300cwH) interfaceC374110Ees;
        Intrinsics.checkNotNullParameter(s, "s");
        Comment comment = s.LIZ;
        this.f = comment;
        if (comment != null) {
            diggCount = comment.getDiggCount();
        } else {
            diggCount = 0;
        }
        this.g = diggCount;
        DiggNewView2 diggNewView2 = this.e;
        DiggNewView2 diggNewView22 = null;
        if (diggNewView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("diggNewView");
            diggNewView2 = null;
        }
        diggNewView2.setAccessibilityDelegate(new C566060M1x(LJJ(), this.f));
        DiggNewView2 diggNewView23 = this.e;
        if (diggNewView23 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("diggNewView");
        } else {
            diggNewView22 = diggNewView23;
        }
        boolean zIsUserDigged = s.LIZ.isUserDigged();
        long j = this.g;
        if (diggNewView22 != null) {
            diggNewView22.LIZJ(j, zIsUserDigged, false);
        }
    }

    @Override // X.InterfaceC1037540czt
    public final void MA(int i, long j) {
        boolean z;
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView2;
        DiggNewView2 diggNewView2 = this.e;
        if (diggNewView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("diggNewView");
            diggNewView2 = null;
        }
        if (i == 1) {
            z = true;
        } else {
            z = false;
        }
        diggNewView2.LIZJ(j, z, true);
        try {
            Activity topActivity = ActivityStack.getTopActivity();
            if (topActivity != null && !topActivity.isFinishing() && !topActivity.isDestroyed()) {
                Window window = topActivity.getWindow();
                if (window != null && (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window)) != null) {
                    viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView2.setHapticFeedbackEnabled(true);
                }
                Window window2 = topActivity.getWindow();
                if (window2 != null && (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window2)) != null) {
                    viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView.performHapticFeedback(3);
                }
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com4.ui.he.CommentHeaderDiggModule$Companion", "trivib1", "java/lang/Throwable", ProfileManager.VERSION);
            EnsureManager.ensureNotReachHere(th);
        }
    }
}
