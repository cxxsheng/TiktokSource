package com.bytedance.android.livesdk.gift.platform.business.effect.giftview.lynxView;

import X.C02OX;
import X.C0XNL;
import X.C1486800ogV;
import X.C1638910sdq;
import X.C1640730sgm;
import X.C1641610siC;
import X.C1643510slG;
import X.C17AI;
import X.C17MI;
import X.C17NE;
import X.C21142717hm;
import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.web.jsbridge2.BaseStatefulMethod;
import com.bytedance.ies.web.jsbridge2.BaseStatelessMethod;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS157S1100000_32;
import kotlin.jvm.internal.ALambdaS505S0200000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public class BaseLynxGiftView extends FrameLayout {
    public C17MI a;

    public final C17MI getLynxCard() {
        return this.a;
    }

    public final void LIZ() {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this);
        C17MI c17mi = this.a;
        if (c17mi != null) {
            c17mi.dispose();
        }
        this.a = null;
    }

    public final void setLynxCard(C17MI c17mi) {
        this.a = c17mi;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.gi.pla.bu.ef.gif11.lyn20.bas165", "com_bytedance_android_livesdk_gift_platform_business_effect_giftview_lynxView_BaseLynxGiftView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZIZ(Activity activity, C1640730sgm lynxViewParam) {
        String strRelease;
        C17NE<?> c17neM8;
        C17NE<?> c17neM82;
        Object objLIZIZ;
        String string;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(lynxViewParam, "lynxViewParam");
        LIZ();
        if (lynxViewParam.LJ) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(lynxViewParam.LIZ);
            sb.append("&enable_canvas=1");
            strRelease = StringBuilderCache.release(sb);
        } else {
            strRelease = lynxViewParam.LIZ;
        }
        C1641610siC c1641610siC = new C1641610siC(strRelease);
        C1641610siC value = c1641610siC.LIZLLL("url");
        Map<String, String> map = lynxViewParam.LIZIZ;
        if (map != null) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                value.LIZIZ(entry.getKey(), entry.getValue());
            }
        }
        Intrinsics.checkNotNullParameter(value, "value");
        c1641610siC.LIZIZ.put("url", value);
        C21142717hm c21142717hmBD = ((C17AI) C1486800ogV.LIZ(C17AI.class)).bD(activity, Uri.parse(c1641610siC.toString()), new ALambdaS505S0200000_32(this, lynxViewParam, 113));
        this.a = c21142717hmBD;
        if (c21142717hmBD != null) {
            try {
                c21142717hmBD.yB0();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.gi.pla.bu.ef.gif11.lyn20.bas165", "slyv", "java/lang/Exception", ProfileManager.VERSION);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("registerKryptonServices error ");
                sb2.append(e);
                C1638910sdq.LIZIZ("LynxGiftView", StringBuilderCache.release(sb2));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        String string2 = value.toString();
        if (((Boolean) C1643510slG.LJIJI.getValue(null, C1643510slG.LIZ[18])).booleanValue()) {
            C17MI c17mi = this.a;
            if (c17mi != null && (c17neM82 = c17mi.m8()) != null) {
                if (string2 != null && (objLIZIZ = C02OX.LIZIZ(GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.android.live.browser.debug.mock.HybridMockTool"), "onLynxLoad", Uri.parse(string2))) != null && (string = objLIZIZ.toString()) != null) {
                    string2 = string;
                }
                c17neM82.load(string2);
            }
        } else {
            C17MI c17mi2 = this.a;
            if (c17mi2 != null && (c17neM8 = c17mi2.m8()) != null) {
                c17neM8.load(string2);
            }
        }
        Map<String, BaseStatefulMethod.Provider> map2 = lynxViewParam.LIZJ;
        if (map2 != null) {
            for (Map.Entry<String, BaseStatefulMethod.Provider> entry2 : map2.entrySet()) {
                String key = entry2.getKey();
                BaseStatefulMethod.Provider value2 = entry2.getValue();
                C17MI c17mi3 = this.a;
                if (c17mi3 != null) {
                    c17mi3.A20(new ALambdaS157S1100000_32(key, value2, 2));
                }
            }
        }
        Map<String, BaseStatelessMethod<Object, Object>> map3 = lynxViewParam.LIZLLL;
        if (map3 != null) {
            for (Map.Entry<String, BaseStatelessMethod<Object, Object>> entry3 : map3.entrySet()) {
                String key2 = entry3.getKey();
                BaseStatelessMethod<Object, Object> value3 = entry3.getValue();
                C17MI c17mi4 = this.a;
                if (c17mi4 != null) {
                    c17mi4.A20(new ALambdaS157S1100000_32(key2, (String) value3, (BaseStatelessMethod<Object, Object>) 3));
                }
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseLynxGiftView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
