package X;

import Y.ACListenerS42S0100000_4;
import android.app.Activity;
import android.content.Context;
import android.util.TypedValue;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.ug.Log;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.popover.DuxPopover;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.arch.ui2.UIModule;
import com.ss.android.ugc.aweme.comment.CommentServiceImpl;
import com.ss.android.ugc.aweme.comment.services.CommentService;
import com.ss.android.ugc.aweme.comment.util.CommentColorUtil;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import t.TimonTransmit;

/* renamed from: X.0dcP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1061420dcP extends UIModule<C1061440dcR, C1061390dcM> {
    public DuxImageView e;
    public boolean f;

    public final void LJJIIJ() {
        View view;
        if (this.f || (view = this.d) == null) {
            return;
        }
        this.f = true;
        DuxImageView duxImageView = (DuxImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._o_res_0x7f0a060f);
        this.e = duxImageView;
        if (duxImageView != null) {
            duxImageView.setImageDrawable(CommentColorUtil.LIZIZ(LJJ(), R.drawable.__res_0x7f0807d6, ((C1061390dcM) this.a).g.g));
        }
        DuxImageView duxImageView2 = this.e;
        if (duxImageView2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxImageView2, new ACListenerS42S0100000_4(this, 184));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1061420dcP(C1061390dcM viewModel) {
        super(viewModel);
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
    }

    @Override // com.ss.android.ugc.aweme.arch.ui2.UIModule
    public final void LJJII(View rootView) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        super.LJJII(rootView);
        if (!C1038630d1e.LIZ) {
            LJJIIJ();
        }
        v6(C2164108Tc.LIZ);
    }

    @Override // X.InterfaceC1038770d1s
    public final void JU(InterfaceC374110Ees interfaceC374110Ees) {
        DuxImageView duxImageView;
        final C1061440dcR s = (C1061440dcR) interfaceC374110Ees;
        Intrinsics.checkNotNullParameter(s, "s");
        if (s.LIZ == 0) {
            LJJIIJ();
        }
        DuxImageView duxImageView2 = this.e;
        if (duxImageView2 != null) {
            duxImageView2.setVisibility(s.LIZ);
        }
        DuxImageView duxImageView3 = this.e;
        if (duxImageView3 != null) {
            duxImageView3.setActivated(s.LIZIZ);
        }
        if (s.LIZJ && (duxImageView = this.e) != null) {
            TimonTransmit.android_view_View_postDelayed(duxImageView, new Runnable() { // from class: X.0dcN
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    Context context;
                    Activity activity;
                    Context context2;
                    int i;
                    C1061420dcP c1061420dcP = this.a;
                    boolean z = s.LIZIZ;
                    DuxImageView duxImageView4 = c1061420dcP.e;
                    Context context3 = null;
                    if (duxImageView4 != null) {
                        context = duxImageView4.getContext();
                    } else {
                        context = null;
                    }
                    if ((context instanceof FragmentActivity) && (activity = (Activity) context) != null) {
                        CommentService.LIZ.getClass();
                        CommentService commentServiceLLLL = CommentServiceImpl.LLLL();
                        DuxImageView duxImageView5 = c1061420dcP.e;
                        if (duxImageView5 != null) {
                            context2 = duxImageView5.getContext();
                        } else {
                            context2 = null;
                        }
                        if (!commentServiceLLLL.LJJJ(context2)) {
                            CommentService commentServiceLLLL2 = CommentServiceImpl.LLLL();
                            DuxImageView duxImageView6 = c1061420dcP.e;
                            if (duxImageView6 != null) {
                                context3 = duxImageView6.getContext();
                            }
                            if (commentServiceLLLL2.LLJZ(context3)) {
                                Log.e("ffxxxx", "real show popup guide");
                                DuxPopover.Builder builder = new DuxPopover.Builder(activity);
                                builder.setNeedArrow(true);
                                Context contextLJJ = c1061420dcP.LJJ();
                                if (z) {
                                    i = R.string.__res_0x7f110929;
                                } else {
                                    i = R.string.__res_0x7f110928;
                                }
                                String string = contextLJJ.getString(i);
                                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                                builder.setBubbleText(string);
                                float f = 0;
                                builder.setXOffset(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                                builder.setYOffset(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                                builder.setArrowOffset(0.0f);
                                builder.setAutoDismissDelayMillis(PageSessionHandleDelay.DEFAULT);
                                builder.build().show(c1061420dcP.e, 48, false);
                                C1061510dcY.LIZIZ.LIZ().LIZ.storeBoolean("comment_ai_clone_switch_guide", true);
                            }
                        }
                    }
                }
            }, 1000L);
        }
    }
}
