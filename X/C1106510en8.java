package X;

import Y.ACListenerS50S0100000_13;
import android.content.Context;
import android.net.Uri;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextSwitcher;
import android.widget.ViewSwitcher;
import com.GlobalProxyLancet;
import com.bytedance.dux.button.DuxButton;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.welfare.WelfareSunlightTaskManager;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.HashMap;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* renamed from: X.0en8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1106510en8 extends AbstractC550300LbN {
    public boolean A;
    public boolean B;
    public DuxTextView q;
    public DuxTextView r;
    public DuxTextView s;

    /* renamed from: t, reason: collision with root package name */
    public TextSwitcher f2935t;
    public TextSwitcher u;
    public DuxTextView v;
    public DuxButton w;
    public DuxImageView x;
    public int y;
    public int z;

    @Override // X.AbstractC550510Lbi
    public final void LJIIIIZZ(C1318760kJT c1318760kJT) {
    }

    @Override // X.AbstractC550510Lbi
    public final void LJIIIZ() {
        WelfareSunlightTaskManager.LIZIZ.clear();
    }

    public final TextSwitcher LJJIFFI() {
        TextSwitcher textSwitcher = this.f2935t;
        if (textSwitcher != null) {
            return textSwitcher;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mSunlightWatchTimeEnd");
        return null;
    }

    public final void LJJII(String target) {
        int i;
        Intrinsics.checkNotNullParameter(target, "target");
        TextSwitcher textSwitcher = null;
        DuxTextView duxTextView = null;
        if (Intrinsics.areEqual(target, "watch_time")) {
            int i2 = WelfareSunlightTaskManager.LJ;
            int i3 = i2 / 10;
            int i4 = i2 % 10;
            DuxTextView duxTextView2 = this.s;
            if (duxTextView2 != null) {
                duxTextView = duxTextView2;
            } else {
                Intrinsics.throwUninitializedPropertyAccessException("mSunlightWatchTimeFront");
            }
            if (i3 > 0) {
                i = 0;
            } else {
                i = 8;
            }
            duxTextView.setVisibility(i);
            duxTextView.setText(String.valueOf(i3));
            TextSwitcher textSwitcherLJJIFFI = LJJIFFI();
            textSwitcherLJJIFFI.setText(String.valueOf(i4));
            textSwitcherLJJIFFI.setInAnimation(textSwitcherLJJIFFI.getContext(), R.anim.__res_0x7f010104);
            textSwitcherLJJIFFI.setOutAnimation(textSwitcherLJJIFFI.getContext(), R.anim.__res_0x7f010103);
            return;
        }
        if (!Intrinsics.areEqual(target, "sunlight_value")) {
            return;
        }
        int i5 = WelfareSunlightTaskManager.LJFF;
        TextSwitcher textSwitcher2 = this.u;
        if (textSwitcher2 != null) {
            textSwitcher = textSwitcher2;
        } else {
            Intrinsics.throwUninitializedPropertyAccessException("mSunlightValueCounter");
        }
        textSwitcher.setText(String.valueOf(i5));
        textSwitcher.setInAnimation(textSwitcher.getContext(), R.anim.__res_0x7f010104);
        textSwitcher.setOutAnimation(textSwitcher.getContext(), R.anim.__res_0x7f010103);
    }

    @Override // X.AbstractC550510Lbi
    public final void LJFF(VideoItemParams videoItemParams) {
        int iIntValue;
        Integer intOrNull;
        Integer intOrNull2;
        LJI(videoItemParams);
        if (!this.A) {
            TrackerAttributionWrapper.mobClickHelperOnEventV3("welfare_guide_show", (Map<String, String>) MapsKt__MapsJVMKt.mapOf(TuplesKt.to("enter_from", "welfare_task")), "com.ss.android.ugc.aweme.welfare.mob.WelfareSunlightMobTracker", "com.ss.android.ugc.aweme.welfare.mob.WelfareSunlightMobTracker", "onBottomBarShow", "()V", "0");
            this.A = true;
            WelfareSunlightTaskManager.LIZIZ.put("WelfareSunlightBottomView", this);
            String str = this.i.LJJIL().extra.get("url");
            if (str == null) {
                str = "";
            }
            HashMap map = (HashMap) C544901xc.LIZ(Uri.parse(str));
            String str2 = (String) map.get("watch_duration");
            int iIntValue2 = 0;
            if (str2 != null && (intOrNull2 = StringsKt__StringNumberConversionsKt.toIntOrNull(str2)) != null) {
                iIntValue = intOrNull2.intValue();
            } else {
                iIntValue = 0;
            }
            this.y = iIntValue;
            String str3 = (String) map.get("sunshine");
            if (str3 != null && (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(str3)) != null) {
                iIntValue2 = intOrNull.intValue();
            }
            this.z = iIntValue2;
            DuxTextView duxTextView = this.v;
            if (duxTextView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mSunlightSubTitle");
                duxTextView = null;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("每看");
            sb.append(this.y);
            sb.append("秒公益视频，得");
            sb.append(this.z);
            sb.append("阳光");
            duxTextView.setText(StringBuilderCache.release(sb));
            LJJII("watch_time");
            LJJII("sunlight_value");
        }
    }

    @Override // X.AbstractC550510Lbi
    public final void LJII(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.k = view;
        Intrinsics.checkNotNullExpressionValue(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.nm7), "findViewById(...)");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._3cp_res_0x7f0abec5);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        DuxTextView duxTextView = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        Intrinsics.checkNotNullParameter(duxTextView, "<set-?>");
        this.q = duxTextView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._3co_res_0x7f0abec4);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        DuxTextView duxTextView2 = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        Intrinsics.checkNotNullParameter(duxTextView2, "<set-?>");
        this.r = duxTextView2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._3k1_res_0x7f0ac018);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        DuxTextView duxTextView3 = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        Intrinsics.checkNotNullParameter(duxTextView3, "<set-?>");
        this.s = duxTextView3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._3k0_res_0x7f0ac017);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        TextSwitcher textSwitcher = (TextSwitcher) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        Intrinsics.checkNotNullParameter(textSwitcher, "<set-?>");
        this.f2935t = textSwitcher;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._3cq_res_0x7f0abec6);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        TextSwitcher textSwitcher2 = (TextSwitcher) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        Intrinsics.checkNotNullParameter(textSwitcher2, "<set-?>");
        this.u = textSwitcher2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._3cn_res_0x7f0abec3);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
        DuxTextView duxTextView4 = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        Intrinsics.checkNotNullParameter(duxTextView4, "<set-?>");
        this.v = duxTextView4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.co8);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, "findViewById(...)");
        DuxButton duxButton = (DuxButton) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7;
        Intrinsics.checkNotNullParameter(duxButton, "<set-?>");
        this.w = duxButton;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.nm6);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8, "findViewById(...)");
        DuxImageView duxImageView = (DuxImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8;
        Intrinsics.checkNotNullParameter(duxImageView, "<set-?>");
        this.x = duxImageView;
        LJJIFFI().setFactory(new ViewSwitcher.ViewFactory() { // from class: X.0epr
            @Override // android.widget.ViewSwitcher.ViewFactory
            public final View makeView() {
                Context context = this.LIZ.LJJIFFI().getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                DuxTextView duxTextView5 = new DuxTextView(context, null, 0);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(duxTextView5, new FrameLayout.LayoutParams(-2, -2));
                duxTextView5.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FFFFFF"));
                duxTextView5.setGravity(17);
                return duxTextView5;
            }
        });
        TextSwitcher textSwitcher3 = this.u;
        DuxButton duxButton2 = null;
        if (textSwitcher3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mSunlightValueCounter");
            textSwitcher3 = null;
        }
        textSwitcher3.setFactory(new ViewSwitcher.ViewFactory() { // from class: X.0eps
            @Override // android.widget.ViewSwitcher.ViewFactory
            public final View makeView() {
                Context context = this.LIZ.LJJIFFI().getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                DuxTextView duxTextView5 = new DuxTextView(context, null, 0);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(duxTextView5, new FrameLayout.LayoutParams(-2, -2));
                duxTextView5.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FFA800"));
                duxTextView5.setGravity(17);
                return duxTextView5;
            }
        });
        DuxButton duxButton3 = this.w;
        if (duxButton3 != null) {
            duxButton2 = duxButton3;
        } else {
            Intrinsics.throwUninitializedPropertyAccessException("mSunlightDonateBtn");
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxButton2, new ACListenerS50S0100000_13(this, 247));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1106510en8(View view, InterfaceC550250LbI managerContext) {
        super(view, managerContext);
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(managerContext, "managerContext");
    }

    public final void LJJIII(int i, String target) {
        Intrinsics.checkNotNullParameter(target, "target");
        if (Intrinsics.areEqual(target, "watch_time")) {
            final int i2 = i / 10;
            LJJIFFI().setText(String.valueOf(i % 10));
            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler, "WelfareSunlightBottomView_scrollAnim");
            transmitHandler.postDelayed(new Runnable() { // from class: X.0en9
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    int i3;
                    DuxTextView duxTextView = this.a.s;
                    if (duxTextView == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mSunlightWatchTimeFront");
                        duxTextView = null;
                    }
                    int i4 = i2;
                    C1106510en8 c1106510en8 = this.a;
                    duxTextView.setText(String.valueOf(i4));
                    if (i4 > 0 && !c1106510en8.B) {
                        i3 = 0;
                    } else {
                        i3 = 8;
                    }
                    duxTextView.setVisibility(i3);
                }
            }, 300L);
            return;
        }
        if (!Intrinsics.areEqual(target, "sunlight_value")) {
            return;
        }
        TextSwitcher textSwitcher = this.u;
        if (textSwitcher == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mSunlightValueCounter");
            textSwitcher = null;
        }
        textSwitcher.setText(String.valueOf(i));
    }
}
