package X;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.monitor.attribution.ActionTrackerPlugin;
import com.bytedance.android.ec.core.plugin.PluginResourcesKt;
import com.bytedance.android.ec.live.api.commerce.smallwindow.model.EcomLiveBizWindowAbilityEnv;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.ui.ec.widget.ecdraweeview.ECDraweeView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zUg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1902310zUg extends FrameLayout implements InterfaceC1902450zUu {
    public EcomLiveBizWindowAbilityEnv a;
    public C1902320zUh b;
    public final ECDraweeView c;
    public final TextView d;

    @Override // X.InterfaceC1902450zUu
    public View getView() {
        return this;
    }

    public final C1902320zUh getData() {
        return this.b;
    }

    @Override // X.InterfaceC1902450zUu
    public final void LIZ() {
        if (this.b == null) {
            return;
        }
        LIZIZ("show");
    }

    @Override // X.InterfaceC1902450zUu
    public Long getRollingInterval() {
        Long lLIZ;
        C1902320zUh c1902320zUh = this.b;
        if (c1902320zUh != null && (lLIZ = c1902320zUh.LIZ()) != null) {
            return Long.valueOf(lLIZ.longValue() * 1000);
        }
        return -1L;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1902310zUg(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        PluginResourcesKt.inflate(context, R.layout.__res_0x7f0d0e0f, this, true);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.icon);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.c = (ECDraweeView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.desc);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.d = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
    }

    public final void LIZIZ(String str) {
        String strLJFF;
        C1902320zUh c1902320zUh;
        final Map<String, String> mapLJI;
        final EcomLiveBizWindowAbilityEnv ecomLiveBizWindowAbilityEnv;
        C1902320zUh c1902320zUh2 = this.b;
        if (c1902320zUh2 == null || (strLJFF = c1902320zUh2.LJFF()) == null || (c1902320zUh = this.b) == null || (mapLJI = c1902320zUh.LJI()) == null || (ecomLiveBizWindowAbilityEnv = this.a) == null) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(strLJFF);
        sb.append(str);
        final String strRelease = StringBuilderCache.release(sb);
        new AbstractC621950OKw(strRelease, ecomLiveBizWindowAbilityEnv, mapLJI) { // from class: X.0zUz
            public final Map<String, String> LIZLLL;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(strRelease);
                Intrinsics.checkNotNullParameter(strRelease, "eventName");
                Intrinsics.checkNotNullParameter(ecomLiveBizWindowAbilityEnv, "params");
                Intrinsics.checkNotNullParameter(mapLJI, "trackParams");
                this.LIZLLL = mapLJI;
                LIZLLL("anchor_id", ecomLiveBizWindowAbilityEnv.getAnchorId());
                LIZLLL("room_id", ecomLiveBizWindowAbilityEnv.getRoomId());
                LIZLLL("request_id", ecomLiveBizWindowAbilityEnv.getRequestId());
                LIZLLL("ecom_group_type", "live");
                LIZLLL("EVENT_ORIGIN_FEATURE", "TEMAI");
                LIZLLL("ec_live_btm_chain", String.valueOf(ActionTrackerPlugin.Companion.getINSTANCE().getBtmChain()));
                for (Map.Entry<String, String> entry : mapLJI.entrySet()) {
                    LIZLLL(entry.getKey(), entry.getValue());
                }
            }
        }.LJII();
    }

    @Override // android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.li.liv.r.sma16.v.liv700.car55", "com_bytedance_android_livesdk_livecommerce_room_smallwindow_view_livesmallwindowview_CarouseViewItem_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }
}
