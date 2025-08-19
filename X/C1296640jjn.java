package X;

import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ainflate.StrongGcAsyncInflater;
import com.ss.android.ugc.aweme.comment.CommentServiceImpl;
import com.ss.android.ugc.aweme.comment.services.CommentService;
import com.ss.android.ugc.aweme.detail.ultra.component.base.lifecycle.LifecycleOwnerType;
import com.ss.android.ugc.aweme.detail.ultra.ui.UltraDetailActivity;
import com.ss.android.ugc.aweme.experiment.StrongGcInflaterOpt;
import com.ss.android.ugc.aweme.experiment.X2CInflaterLeakFix;
import com.ss.android.ugc.aweme.nita.inflate.DetailInflateCommitter;
import com.ss.android.ugc.aweme.nita.inflate.IDetailInflaterCommitter;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0jjn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1296640jjn extends C0LOB implements InterfaceC21599019Yb, InterfaceC551280Lcx {
    public C1220930hlg b;
    public boolean c;
    public boolean d;
    public C1180380giH e;

    @Override // X.InterfaceC551280Lcx
    public final void finish() {
    }

    @Override // X.InterfaceC551280Lcx
    public final boolean onBackPressed() {
        return false;
    }

    @Override // X.InterfaceC551280Lcx
    public final void onWindowFocusChanged(boolean z) {
    }

    @Override // X.C0QLV
    /* renamed from: LJIJJ, reason: merged with bridge method [inline-methods] */
    public final C1180380giH getInflater() {
        C1180380giH c1180380giHLIZ = this.e;
        if (c1180380giHLIZ == null) {
            if ((((Number) StrongGcInflaterOpt.LIZ.getValue()).intValue() & 1) == 1) {
                c1180380giHLIZ = new StrongGcAsyncInflater(LJIILL().getActivity());
            } else {
                c1180380giHLIZ = C1180390giI.LIZ(ImSdkSlowDbOpCostLimitSettings.DEFAULT, LJIILL().getActivity());
            }
            this.e = c1180380giHLIZ;
        }
        return c1180380giHLIZ;
    }

    @Override // X.InterfaceC551500LdJ
    public final void LIZJ(LifecycleOwnerType type) {
        Intrinsics.checkNotNullParameter(type, "type");
    }

    @Override // X.InterfaceC551500LdJ
    public final void LJI(LifecycleOwnerType type) {
        Intrinsics.checkNotNullParameter(type, "type");
    }

    @Override // X.InterfaceC551500LdJ
    public final void LJIIIZ(LifecycleOwnerType type) {
        Intrinsics.checkNotNullParameter(type, "type");
    }

    @Override // X.InterfaceC551280Lcx
    public final void dispatchTouchEvent(MotionEvent ev) {
        Intrinsics.checkNotNullParameter(ev, "ev");
    }

    @Override // X.InterfaceC551280Lcx
    public final void onSaveInstanceState(Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
    }

    @Override // X.InterfaceC551500LdJ
    public final void LJ(LifecycleOwnerType type) {
        Intrinsics.checkNotNullParameter(type, "type");
        C1220930hlg.LJIIJJI(this.b);
    }

    @Override // X.InterfaceC551280Lcx
    public final void onConfigurationChanged(Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        C1220930hlg.LJIIIIZZ(this.b);
    }

    @Override // X.InterfaceC551500LdJ
    public final void LJIIIIZZ(LifecycleOwnerType type) {
        C1180380giH c1180380giH;
        Intrinsics.checkNotNullParameter(type, "type");
        C1220930hlg.LJIIJJI(this.b);
        if (X2CInflaterLeakFix.LIZ() && (c1180380giH = this.e) != null) {
            c1180380giH.LJFF();
            this.e = null;
        }
    }

    @Override // X.InterfaceC551500LdJ
    public final void LJIIL(LifecycleOwnerType type) {
        Intrinsics.checkNotNullParameter(type, "type");
        if (this.b == null) {
            this.b = C1220930hlg.LJIIJ(2, true, new InterfaceC1220940hlh() { // from class: X.0jjp
                @Override // X.InterfaceC1220940hlh
                public final Context LIZIZ() {
                    return this.LIZ.LJIILL().getActivity();
                }

                @Override // X.InterfaceC1220940hlh
                public final LayoutInflater LIZ() {
                    LayoutInflater layoutInflater = this.LIZ.LJIILL().getActivity().getLayoutInflater();
                    Intrinsics.checkNotNullExpressionValue(layoutInflater, "getLayoutInflater(...)");
                    return layoutInflater;
                }

                @Override // X.InterfaceC1220940hlh
                public final Resources LIZJ() {
                    FragmentActivity activity = this.LIZ.LJIILL().getActivity();
                    Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type com.ss.android.ugc.aweme.detail.ultra.ui.UltraDetailActivity");
                    return ((UltraDetailActivity) activity).a4();
                }

                @Override // X.InterfaceC1220940hlh
                public final Resources.Theme LIZLLL() {
                    FragmentActivity activity = this.LIZ.LJIILL().getActivity();
                    Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type com.ss.android.ugc.aweme.detail.ultra.ui.UltraDetailActivity");
                    return ((UltraDetailActivity) activity).c4();
                }
            });
        }
        IDetailInflaterCommitter iDetailInflaterCommitterLIZ = DetailInflateCommitter.LIZ();
        FragmentActivity activity = LJIILL().getActivity();
        CommentService.LIZ.getClass();
        CommentServiceImpl.LLLL().LLJLLL();
        CommentService commentServiceLLLL = CommentServiceImpl.LLLL();
        new Intent().putExtra("video_from", C549580LaD.LIZ(LJIILL()));
        iDetailInflaterCommitterLIZ.preloadOtherView(activity, new int[]{R.layout.__res_0x7f0d0448, commentServiceLLLL.LLJLL(), R.layout.__res_0x7f0d0b48, R.layout.__res_0x7f0d0888});
    }

    @Override // X.InterfaceC21599019Yb
    public final boolean preloadView(String action) {
        Intrinsics.checkNotNullParameter(action, "action");
        if (!this.d && Intrinsics.areEqual("click", action)) {
            CommentService.LIZ.getClass();
            CommentServiceImpl.LLLL().LJLIIL(LJIILL().getActivity(), action);
            this.d = true;
            this.c = true;
            return true;
        }
        if (!this.c && Intrinsics.areEqual("page_selected", action)) {
            CommentService.LIZ.getClass();
            CommentServiceImpl.LLLL().LJLIIL(LJIILL().getActivity(), action);
            this.c = true;
            return true;
        }
        return false;
    }
}
