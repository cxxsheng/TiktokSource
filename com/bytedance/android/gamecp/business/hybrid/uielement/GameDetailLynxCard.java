package com.bytedance.android.gamecp.business.hybrid.uielement;

import X.C0XNL;
import X.C19697811vJ;
import X.C637502Ty;
import X.InterfaceC19653411o9;
import X.InterfaceC19653811oD;
import X.ViewTreeObserverOnScrollChangedListenerC19653711oC;
import android.content.Context;
import android.content.res.Configuration;
import android.net.Uri;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.annie.api.card.HybridCard;
import com.bytedance.android.anniex.ui.AnnieXLynxView;
import com.bytedance.android.gamecp.business.hybrid.GameDetailHybridCardPool;
import com.bytedance.android.gamecp.business.hybrid.GameDetailLynxConfigProvider;
import com.bytedance.android.gamecp.business.hybrid.uielement.GameDetailLynxCard;
import com.bytedance.android.gamecp.common.setting.config.GamePromoteIconLocation;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public final class GameDetailLynxCard extends FrameLayout implements InterfaceC19653411o9 {
    public static final /* synthetic */ int l = 0;
    public final /* synthetic */ C19697811vJ a;
    public View b;
    public long c;
    public final ConcurrentHashMap<String, Integer> d;
    public InterfaceC19653811oD e;
    public Map<String, ? extends Object> f;
    public String g;
    public boolean h;
    public final ViewTreeObserverOnScrollChangedListenerC19653711oC i;
    public String j;
    public Function1<? super Triple<Boolean, ? extends GamePromoteIconLocation, String>, Unit> k;

    @Override // X.InterfaceC19653411o9
    public final void LIZ() {
        this.a.LIZ();
    }

    @Override // X.InterfaceC19653411o9
    public final void LIZIZ(View view, Function2<? super Boolean, ? super Float, Unit> appearObserver) {
        Intrinsics.checkNotNullParameter(appearObserver, "appearObserver");
        this.a.LIZIZ(view, appearObserver);
    }

    public final void LJ() {
        ViewTreeObserver viewTreeObserver;
        LIZIZ(this.b, new Function2<Boolean, Float, Unit>() { // from class: com.bytedance.android.gamecp.business.hybrid.uielement.GameDetailLynxCard$registerScrollOrDrawListenerForLynxCard$1
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(Boolean bool, Float f) {
                boolean zBooleanValue = bool.booleanValue();
                float fFloatValue = f.floatValue();
                if (zBooleanValue) {
                    GameDetailLynxCard gameDetailLynxCard = this.this$0;
                    gameDetailLynxCard.getClass();
                    try {
                        String strLJIIIIZZ = C637502Ty.LJIIIIZZ(MapsKt__MapsJVMKt.mapOf(TuplesKt.to("duration", Float.valueOf(fFloatValue))));
                        Intrinsics.checkNotNullExpressionValue(strLJIIIIZZ, "toJSONString(...)");
                        gameDetailLynxCard.LJI("gamecpCardVisible", strLJIIIIZZ);
                        Result.m1866constructorimpl(Unit.INSTANCE);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.a.g.bu.hy.uie1.gam48", "nolycarisvis", "java/lang/Throwable", ProfileManager.VERSION);
                        Result.m1866constructorimpl(ResultKt.createFailure(th));
                    }
                }
                return Unit.INSTANCE;
            }
        });
        View view = this.b;
        if (view != null && (viewTreeObserver = view.getViewTreeObserver()) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnScrollChangedListener(viewTreeObserver, this.i);
        }
    }

    public final void LJFF() {
        AnnieXLynxView annieXLynxView;
        HybridCard hybridCard;
        ViewTreeObserver viewTreeObserver;
        try {
            LIZ();
            this.c = 0L;
            View view = this.b;
            if (view != null && (viewTreeObserver = view.getViewTreeObserver()) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnScrollChangedListener(viewTreeObserver, this.i);
            }
            View view2 = this.b;
            if (view2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(this, view2);
                if (this.h && ((Boolean) GameDetailLynxConfigProvider.LIZIZ.getValue()).booleanValue()) {
                    String str = this.g;
                    if (str != null) {
                        GameDetailHybridCardPool.LJIIIIZZ(getContext(), Uri.parse(str).getQueryParameter("game_id"), str, this.b);
                    }
                } else {
                    View view3 = this.b;
                    if (view3 instanceof HybridCard) {
                        if ((view3 instanceof HybridCard) && (hybridCard = (HybridCard) view3) != null) {
                            hybridCard.release();
                        }
                    } else if ((view3 instanceof AnnieXLynxView) && (annieXLynxView = (AnnieXLynxView) view3) != null) {
                        annieXLynxView.destroy();
                    }
                }
            }
            this.b = null;
            this.f = null;
            this.d.clear();
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.g.bu.hy.uie1.gam48", "rellycar", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
    }

    public final void setPreLoadEnabled(boolean z) {
        this.h = z;
    }

    public final void setCardLifeCycle(InterfaceC19653811oD cardLifeCycle) {
        Intrinsics.checkNotNullParameter(cardLifeCycle, "cardLifeCycle");
        this.e = cardLifeCycle;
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
                CatcherTrace.reportThrowable(e, "c.b.a.g.bu.hy.uie1.gam48", "com_bytedance_android_gamecp_business_hybrid_uielement_GameDetailLynxCard_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v3, types: [X.11oC] */
    public GameDetailLynxCard(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new C19697811vJ(0L, false, 0.0f, false, null, 63);
        this.d = new ConcurrentHashMap<>();
        this.i = new ViewTreeObserver.OnScrollChangedListener() { // from class: X.11oC
            @Override // android.view.ViewTreeObserver.OnScrollChangedListener
            public final void onScrollChanged() {
                long jCurrentTimeMillis = System.currentTimeMillis();
                GameDetailLynxCard gameDetailLynxCard = this.a;
                if (jCurrentTimeMillis - gameDetailLynxCard.c < 300) {
                    return;
                }
                gameDetailLynxCard.LJI("gamecpCardScrollChange", "{}");
                this.a.c = jCurrentTimeMillis;
            }
        };
    }

    public final void LIZLLL(String str, Map map) {
        Object objCreateFailure;
        if (str != null) {
            try {
                String strLJIIIIZZ = C637502Ty.LJIIIIZZ(map);
                Intrinsics.checkNotNullExpressionValue(strLJIIIIZZ, "toJSONString(...)");
                LJI(str, strLJIIIIZZ);
                objCreateFailure = Unit.INSTANCE;
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.g.bu.hy.uie1.gam48", "nolycarud", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            Result.m1865boximpl(objCreateFailure);
        }
    }

    public final <T> void LJI(String name, T data) {
        AnnieXLynxView annieXLynxView;
        AnnieXLynxView annieXLynxView2;
        HybridCard hybridCard;
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(data, "data");
        View view = this.b;
        if (view instanceof HybridCard) {
            if ((view instanceof HybridCard) && (hybridCard = (HybridCard) view) != null) {
                hybridCard.sendJsEvent(name, data);
                return;
            }
            return;
        }
        if (data instanceof Map) {
            if (!(view instanceof AnnieXLynxView) || (annieXLynxView2 = (AnnieXLynxView) view) == null) {
                return;
            }
            annieXLynxView2.sendEvent(name, new JSONObject((Map) data), true);
            return;
        }
        if (!(view instanceof AnnieXLynxView) || (annieXLynxView = (AnnieXLynxView) view) == null) {
            return;
        }
        annieXLynxView.sendEvent(name, data, true);
    }

    /* JADX WARN: Removed duplicated region for block: B:73:0x01cf  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0252  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0266  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZJ(final com.bytedance.android.gamecp.business.hybrid.uielement.GameDetailLynxCard r14, java.lang.String r15, java.util.Map r16) {
        /*
            Method dump skipped, instructions count: 946
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.gamecp.business.hybrid.uielement.GameDetailLynxCard.LIZJ(com.bytedance.android.gamecp.business.hybrid.uielement.GameDetailLynxCard, java.lang.String, java.util.Map):void");
    }
}
