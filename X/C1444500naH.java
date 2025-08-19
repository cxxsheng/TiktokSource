package X;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.broadcast.LiveTypeButton;
import com.bytedance.android.live.broadcast.preview.PreviewWidgetContext;
import com.bytedance.android.live.core.monitor.NewBroadcastMonitor;
import com.bytedance.android.livesdk.LiveAccessibilityHelper;
import com.bytedance.android.livesdk.config.setting.StartPageAbConfig;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0naH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1444500naH extends FrameLayout {
    public Map<Integer, View> a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1444500naH(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new LinkedHashMap();
        LinearLayout.inflate(context, R.layout.__res_0x7f0d43a8, this);
    }

    public final View LIZ(int i) {
        if (this.a == null) {
            this.a = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.a.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, i);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                this.a.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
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
                CatcherTrace.reportThrowable(e, "c.b.a.l.bro.w.SelectLiveTypeRadicalItem", "com_bytedance_android_live_broadcast_widget_SelectLiveTypeRadicalItem_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZLLL(int i, boolean z) {
        if (z) {
            ((TextView) LIZ(R.id.ca0)).setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.__res_0x7f060919));
            ((TextView) LIZ(R.id.ca0)).getPaint().setFakeBoldText(true);
            StringBuilder sb = StringBuilderCache.get();
            sb.append((Object) ((TextView) LIZ(R.id.ca0)).getText());
            sb.append(" 已选中");
            setContentDescription(StringBuilderCache.release(sb));
            UIUtils.setViewVisibility(LIZ(R.id.caz), 0);
        } else {
            ((TextView) LIZ(R.id.ca0)).setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.__res_0x7f0622a7));
            ((TextView) LIZ(R.id.ca0)).getPaint().setFakeBoldText(false);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append((Object) ((TextView) LIZ(R.id.ca0)).getText());
            sb2.append(" 未选中");
            setContentDescription(StringBuilderCache.release(sb2));
            UIUtils.setViewVisibility(LIZ(R.id.caz), 4);
        }
        if (i == 1 && C1409070mf8.LIZ().booleanValue()) {
            UIUtils.setViewVisibility(LIZ(R.id.caz), 4);
        }
    }

    public static void LIZIZ(LiveMode liveMode, AbstractC1444290nZw source, InterfaceC1572905z2 interfaceC1572905z2) {
        InterfaceC1444510naI interfaceC1444510naI;
        C1444370na4 c1444370na4;
        if (StartPageAbConfig.LIZLLL()) {
            if (interfaceC1572905z2 != null && (c1444370na4 = (C1444370na4) interfaceC1572905z2.getAbility(C1444370na4.class)) != null) {
                Intrinsics.checkNotNullParameter(source, "source");
                c1444370na4.b.LIZJ(source);
                return;
            }
            return;
        }
        if (interfaceC1572905z2 != null && (interfaceC1444510naI = (InterfaceC1444510naI) interfaceC1572905z2.getAbility(InterfaceC1444510naI.class)) != null) {
            interfaceC1444510naI.GP(liveMode);
        }
    }

    public final void LIZJ(LiveMode liveMode, final PreviewWidgetContext previewWidgetContext, final LiveTypeButton liveTypeButton, final InterfaceC1572905z2 interfaceC1572905z2) {
        String str;
        C944660aa5 c944660aa5LIZJ = NewBroadcastMonitor.LIZJ(NewBroadcastMonitor.SERVICE.SERVICE_CHANGE_LIVE_MODE, null, null, null);
        c944660aa5LIZJ.LJIIIIZZ(liveMode.sceneName, "status_msg");
        if (previewWidgetContext.pl1().getValue().booleanValue()) {
            str = "single_page";
        } else {
            str = "take_page";
        }
        c944660aa5LIZJ.LJ("start_live_page_mode", str);
        c944660aa5LIZJ.LIZJ(liveMode.sceneName);
        c944660aa5LIZJ.LIZJ(liveTypeButton.getLiveMode().sceneName);
        c944660aa5LIZJ.LIZ().LIZ();
        if (LiveAccessibilityHelper.LJIIIZ(getContext())) {
            TimonTransmit.android_view_View_postDelayed(this, new Runnable(liveTypeButton, previewWidgetContext, this, interfaceC1572905z2) { // from class: X.0naG
                public CallbackRunnable _d_p;
                public final /* synthetic */ C1444500naH a;
                public final /* synthetic */ LiveTypeButton b;
                public final /* synthetic */ InterfaceC1572905z2 c;

                {
                    this.a = this;
                    this.c = interfaceC1572905z2;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    C1444500naH c1444500naH = this.a;
                    LiveMode liveMode2 = this.b.getLiveMode();
                    AbstractC1444290nZw titleType = this.b.getTitleType();
                    InterfaceC1572905z2 interfaceC1572905z22 = this.c;
                    c1444500naH.getClass();
                    C1444500naH.LIZIZ(liveMode2, titleType, interfaceC1572905z22);
                }
            }, 50L);
        } else {
            LIZIZ(liveTypeButton.getLiveMode(), liveTypeButton.getTitleType(), interfaceC1572905z2);
        }
    }
}
