package com.bytedance.android.livesdk.ktvimpl.ktvroom.view.singer;

import X.AbstractC650230PVq;
import X.C0PW4;
import X.C0XNL;
import X.C1615680s2N;
import X.C1621630sBy;
import X.C293180BUj;
import X.C668970Q5s;
import X.InterfaceC281100AtF;
import android.content.Context;
import android.net.Uri;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.core.utils.ImageLoader;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.livesdk.chatroom.utils.LiveImageUtils;
import com.bytedance.android.livesdk.ktvimpl.ktvroom.viewmodel.KtvRoomViewModel;
import com.bytedance.android.livesdk.widget.GradientTextView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class KtvRoomSingEndedFeedbackViewMidiStageV2 extends ConstraintLayout implements View.OnClickListener, InterfaceC281100AtF {

    /* renamed from: m, reason: collision with root package name */
    public static final String f6755m;
    public static final String n;
    public KtvRoomViewModel a;
    public final HSImageView b;
    public final TextView c;
    public final TextView d;
    public final HSImageView e;
    public final GradientTextView f;
    public final GradientTextView g;
    public final HSImageView h;
    public final View i;
    public final View j;
    public final C293180BUj k;
    public C0PW4 l;

    @Override // X.InterfaceC281100AtF
    public final void LJLZ(boolean z) {
    }

    static {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("https://");
        sb.append("lf1-webcastcdn-tos.douyinstatic.com");
        sb.append("/obj/live-ios-resource/live_ktv_midi_feedback_unhigh_bg_mv.png");
        f6755m = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("https://");
        sb2.append("lf1-webcastcdn-tos.douyinstatic.com");
        sb2.append("/obj/live-ios-resource/live_ktv_midi_feedback_highscore_bg_mv.png");
        n = StringBuilderCache.release(sb2);
    }

    @Override // X.InterfaceC281100AtF
    public void setKtvRoomViewModel(KtvRoomViewModel ktvRoomViewModel) {
        this.a = ktvRoomViewModel;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            D1(this, view);
        } else {
            OperateMonitor.onClick(view, KtvRoomSingEndedFeedbackViewMidiStageV2.class.getName());
            D1(this, view);
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.ktv.ktv1.v.singer.KtvRoomSingEndedFeedbackViewMidiStageV2", "com_bytedance_android_livesdk_ktvimpl_ktvroom_view_singer_KtvRoomSingEndedFeedbackViewMidiStageV2_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // X.InterfaceC281100AtF
    public final void LLZLLIL(AbstractC650230PVq abstractC650230PVq) {
        C0PW4 c0pw4;
        String strLIZIZ;
        float fLJI;
        Boolean boolValueOf;
        String strLJ;
        String strLJIIIZ = null;
        if (abstractC650230PVq instanceof C0PW4) {
            c0pw4 = (C0PW4) abstractC650230PVq;
        } else {
            c0pw4 = null;
        }
        this.l = c0pw4;
        C1615680s2N c1615680s2NLJIIJJI = C1615680s2N.LJIIJJI(getContext());
        C0PW4 c0pw42 = this.l;
        if (c0pw42 != null) {
            strLIZIZ = c0pw42.LIZIZ();
        } else {
            strLIZIZ = null;
        }
        c1615680s2NLJIIJJI.LJII(strLIZIZ);
        c1615680s2NLJIIJJI.LJIIJ();
        c1615680s2NLJIIJJI.LJFF(this.b);
        HSImageView hSImageView = this.b;
        if (hSImageView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(hSImageView, this);
        }
        C0PW4 c0pw43 = this.l;
        if (c0pw43 != null) {
            fLJI = c0pw43.LJI();
        } else {
            fLJI = 0.0f;
        }
        String str = String.format("%.1f ", Arrays.copyOf(new Object[]{Float.valueOf(fLJI)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        C0PW4 c0pw44 = this.l;
        if (c0pw44 != null) {
            boolValueOf = Boolean.valueOf(c0pw44.LJIIL());
        } else {
            boolValueOf = null;
        }
        GradientTextView gradientTextView = this.f;
        if (gradientTextView != null) {
            gradientTextView.setText(str);
        }
        TextView textView = this.d;
        if (textView != null) {
            C0PW4 c0pw45 = this.l;
            if (c0pw45 != null) {
                strLJ = c0pw45.LJ();
            } else {
                strLJ = null;
            }
            textView.setText(strLJ);
        }
        TextView textView2 = this.c;
        if (textView2 != null) {
            Object[] objArr = new Object[1];
            C0PW4 c0pw46 = this.l;
            if (c0pw46 != null) {
                strLJIIIZ = c0pw46.LJIIIZ();
            }
            objArr[0] = strLJIIIZ;
            textView2.setText(C1621630sBy.LJJIIJ(R.string.__res_0x7f119ec3, objArr));
        }
        if (Intrinsics.areEqual(boolValueOf, Boolean.TRUE)) {
            HSImageView hSImageView2 = this.e;
            if (hSImageView2 != null) {
                hSImageView2.setVisibility(0);
            }
            HSImageView hSImageView3 = this.e;
            C293180BUj c293180BUj = this.k;
            c293180BUj.getClass();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("https://");
            sb.append("lf1-webcastcdn-tos.douyinstatic.com");
            sb.append("/obj/live-android/");
            sb.append(c293180BUj.LIZIZ);
            LiveImageUtils.LJIILJJIL(hSImageView3, Uri.parse(StringBuilderCache.release(sb)));
            ImageLoader.LJI(this.h, IImageModel.CC.genBy(n), 0, C1621630sBy.LIZJ(6.0f));
            GradientTextView gradientTextView2 = this.f;
            if (gradientTextView2 != null) {
                gradientTextView2.setGradientColor(true, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#F8BA72"), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#F27A3E"));
            }
            GradientTextView gradientTextView3 = this.g;
            if (gradientTextView3 != null) {
                gradientTextView3.setGradientColor(true, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#F8BA72"), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#F27A3E"));
            }
            TextView textView3 = this.c;
            if (textView3 != null) {
                textView3.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FF9852"));
            }
            View view = this.i;
            if (view != null) {
                view.setBackground(getResources().getDrawable(R.drawable.__res_0x7f0862b8));
            }
            View view2 = this.j;
            if (view2 != null) {
                view2.setBackground(getResources().getDrawable(R.drawable.__res_0x7f0862b9));
                return;
            }
            return;
        }
        HSImageView hSImageView4 = this.e;
        if (hSImageView4 != null) {
            hSImageView4.setVisibility(8);
        }
        ImageLoader.LJI(this.h, IImageModel.CC.genBy(f6755m), 0, C1621630sBy.LIZJ(6.0f));
        GradientTextView gradientTextView4 = this.f;
        if (gradientTextView4 != null) {
            gradientTextView4.setGradientColor(true, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#E963FF"), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#F190C9"));
        }
        GradientTextView gradientTextView5 = this.g;
        if (gradientTextView5 != null) {
            gradientTextView5.setGradientColor(true, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#DE89FF"), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#EB00FF"));
        }
        TextView textView4 = this.c;
        if (textView4 != null) {
            textView4.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#DB75FF"));
        }
        View view3 = this.i;
        if (view3 != null) {
            view3.setBackground(getResources().getDrawable(R.drawable.__res_0x7f0862ba));
        }
        View view4 = this.j;
        if (view4 == null) {
            return;
        }
        view4.setBackground(getResources().getDrawable(R.drawable.__res_0x7f0862bb));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public KtvRoomSingEndedFeedbackViewMidiStageV2(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public static void D1(KtvRoomSingEndedFeedbackViewMidiStageV2 ktvRoomSingEndedFeedbackViewMidiStageV2, View view) {
        Integer numValueOf;
        KtvRoomViewModel ktvRoomViewModel;
        String strLJIIJ;
        ktvRoomSingEndedFeedbackViewMidiStageV2.getClass();
        String simpleName = null;
        if (view != null && (numValueOf = Integer.valueOf(view.getId())) != null && numValueOf.intValue() == R.id.yc7 && (ktvRoomViewModel = ktvRoomSingEndedFeedbackViewMidiStageV2.a) != null) {
            C0PW4 c0pw4 = ktvRoomSingEndedFeedbackViewMidiStageV2.l;
            if (c0pw4 == null || (strLJIIJ = c0pw4.LJIIJ()) == null) {
                strLJIIJ = "";
            }
            ktvRoomViewModel.xl1(strLJIIJ);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(ktvRoomSingEndedFeedbackViewMidiStageV2.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.ktv.ktv1.v.singer.KtvRoomSingEndedFeedbackViewMidiStageV2", "com_bytedance_android_livesdk_ktvimpl_ktvroom_view_singer_KtvRoomSingEndedFeedbackViewMidiStageV2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KtvRoomSingEndedFeedbackViewMidiStageV2(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.k = (C293180BUj) C668970Q5s.T.getValue(null, C668970Q5s.LIZ[278]);
        ViewGroup.inflate(context, R.layout.__res_0x7f0d3dba, this);
        this.b = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.yc7);
        this.c = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.yc__res_0x7f0a9f4a);
        this.d = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.n2z);
        this.e = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.n2t);
        this.f = (GradientTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.n2u);
        this.g = (GradientTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.n2x);
        this.h = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.n2v);
        this.i = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._4qq_res_0x7f0ac74a);
        this.j = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._4qr_res_0x7f0ac74b);
    }
}
