package X;

import android.content.Context;
import android.graphics.RenderEffect;
import android.graphics.Shader;
import android.os.Build;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.livesdk.vscore_api.paid.PaidSceneEnum;
import com.bytedance.android.livesdk.vscore_api.paidlive.PaidSceneState;
import com.bytedance.android.livesdk.vscore_api.paidlive.scope.IPaidScope;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS476S0200000_3;
import kotlin.jvm.internal.ALambdaS834S0100000_3;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07Tl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1910207Tl extends FrameLayout {
    public final IPaidScope a;
    public final Lazy b;
    public final Lazy c;
    public final Lazy d;
    public final Lazy e;
    public boolean f;
    public final Map<PaidSceneEnum, Function1<AbstractC909630Zfa<? extends PaidSceneState, ? extends C07VM, ? extends C07W4>, Unit>> g;

    private final C07PA getPaidManagerService() {
        return C07NN.LIZIZ(this.a);
    }

    private final TextView getDebugPaidStatusView() {
        return (TextView) this.e.getValue();
    }

    private final TextView getFloatWindowTempText() {
        return (TextView) this.c.getValue();
    }

    private final View getFloatWindowWatchEndArea() {
        return (View) this.d.getValue();
    }

    private final FrameLayout getFloatWindowWatchEndBg() {
        return (FrameLayout) this.b.getValue();
    }

    public final void LIZJ() {
        C07U5 c07u5RL0;
        InterfaceC1162204Zt<C07UR> interfaceC1162204ZtIl1;
        C07UR value;
        Object obj;
        this.f = false;
        Iterator<Map.Entry<PaidSceneEnum, InterfaceC1910407Tn>> it = getPaidManagerService().Og().entrySet().iterator();
        while (it.hasNext()) {
            PaidSceneEnum key = it.next().getKey();
            InterfaceC1910407Tn interfaceC1910407TnPg = getPaidManagerService().Pg(key);
            if (interfaceC1910407TnPg != null && (c07u5RL0 = interfaceC1910407TnPg.RL0()) != null && (interfaceC1162204ZtIl1 = c07u5RL0.il1()) != null && (value = interfaceC1162204ZtIl1.getValue()) != null && (obj = ((LinkedHashMap) this.g).get(key)) != null) {
                ((ArrayList) value.LIZJ).remove(obj);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("unregister transition Listener for ");
                sb.append(key.name());
                LIZ(StringBuilderCache.release(sb));
            }
        }
        ((LinkedHashMap) this.g).clear();
    }

    public final void LIZIZ() {
        C07U5 c07u5RL0;
        InterfaceC1162204Zt<C07UR> interfaceC1162204ZtIl1;
        C07UR value;
        PaidSceneState paidSceneStateLIZIZ;
        PaidSceneState paidSceneStateLIZIZ2;
        C07U5 c07u5RL02;
        InterfaceC1162204Zt<C07UR> interfaceC1162204ZtIl12;
        C07UR value2;
        this.f = true;
        Iterator<Map.Entry<PaidSceneEnum, InterfaceC1910407Tn>> it = getPaidManagerService().Og().entrySet().iterator();
        while (it.hasNext()) {
            PaidSceneEnum key = it.next().getKey();
            InterfaceC1910407Tn interfaceC1910407TnPg = getPaidManagerService().Pg(key);
            if (interfaceC1910407TnPg != null && (c07u5RL02 = interfaceC1910407TnPg.RL0()) != null && (interfaceC1162204ZtIl12 = c07u5RL02.il1()) != null && (value2 = interfaceC1162204ZtIl12.getValue()) != null) {
                PaidSceneState paidSceneStateLIZIZ3 = value2.LIZIZ();
                if (paidSceneStateLIZIZ3 != null) {
                    if (!paidSceneStateLIZIZ3.hasFullRight() && !paidSceneStateLIZIZ3.hasBuyTicket()) {
                        if (paidSceneStateLIZIZ3.isTempWatchEnd()) {
                            UtilityKotlinExtentionsKt.LJIL(this);
                            TextView floatWindowTempText = getFloatWindowTempText();
                            if (floatWindowTempText != null) {
                                UtilityKotlinExtentionsKt.LJIJI(floatWindowTempText);
                            }
                            View floatWindowWatchEndArea = getFloatWindowWatchEndArea();
                            if (floatWindowWatchEndArea != null) {
                                UtilityKotlinExtentionsKt.LJIL(floatWindowWatchEndArea);
                            }
                            FrameLayout floatWindowWatchEndBg = getFloatWindowWatchEndBg();
                            if (floatWindowWatchEndBg != null) {
                                UtilityKotlinExtentionsKt.LJIL(floatWindowWatchEndBg);
                            }
                        } else if (paidSceneStateLIZIZ3.isTempWatching()) {
                            UtilityKotlinExtentionsKt.LJIL(this);
                            TextView floatWindowTempText2 = getFloatWindowTempText();
                            if (floatWindowTempText2 != null) {
                                UtilityKotlinExtentionsKt.LJIL(floatWindowTempText2);
                            }
                            View floatWindowWatchEndArea2 = getFloatWindowWatchEndArea();
                            if (floatWindowWatchEndArea2 != null) {
                                UtilityKotlinExtentionsKt.LJIJI(floatWindowWatchEndArea2);
                            }
                            FrameLayout floatWindowWatchEndBg2 = getFloatWindowWatchEndBg();
                            if (floatWindowWatchEndBg2 != null) {
                                UtilityKotlinExtentionsKt.LJIJI(floatWindowWatchEndBg2);
                            }
                        }
                    } else {
                        UtilityKotlinExtentionsKt.LJIJI(this);
                    }
                }
                if (value2 != null) {
                    ALambdaS476S0200000_3 aLambdaS476S0200000_3 = new ALambdaS476S0200000_3(this, key, 125);
                    this.g.put(key, aLambdaS476S0200000_3);
                    value2.LIZ(aLambdaS476S0200000_3);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("register transition Listener for ");
                    sb.append(key.name());
                    LIZ(StringBuilderCache.release(sb));
                }
            }
        }
        if (Build.VERSION.SDK_INT >= 31) {
            FrameLayout floatWindowWatchEndBg3 = getFloatWindowWatchEndBg();
            if (floatWindowWatchEndBg3 != null) {
                floatWindowWatchEndBg3.setRenderEffect(RenderEffect.createBlurEffect(10.0f, 10.0f, Shader.TileMode.CLAMP));
            }
        } else {
            FrameLayout floatWindowWatchEndBg4 = getFloatWindowWatchEndBg();
            if (floatWindowWatchEndBg4 != null) {
                floatWindowWatchEndBg4.setBackgroundColor(ViewCompat.MEASURED_STATE_MASK);
            }
        }
        Iterator<Map.Entry<PaidSceneEnum, InterfaceC1910407Tn>> it2 = getPaidManagerService().Bg().entrySet().iterator();
        while (it2.hasNext()) {
            InterfaceC1910407Tn interfaceC1910407TnPg2 = getPaidManagerService().Pg(it2.next().getKey());
            if (interfaceC1910407TnPg2 != null && (c07u5RL0 = interfaceC1910407TnPg2.RL0()) != null && (interfaceC1162204ZtIl1 = c07u5RL0.il1()) != null && (value = interfaceC1162204ZtIl1.getValue()) != null && (paidSceneStateLIZIZ = value.LIZIZ()) != null && !paidSceneStateLIZIZ.hasFullRight() && (paidSceneStateLIZIZ2 = value.LIZIZ()) != null && paidSceneStateLIZIZ2.isTempWatchEnd()) {
                UtilityKotlinExtentionsKt.LJIL(this);
                TextView floatWindowTempText3 = getFloatWindowTempText();
                if (floatWindowTempText3 != null) {
                    UtilityKotlinExtentionsKt.LJIJI(floatWindowTempText3);
                }
                View floatWindowWatchEndArea3 = getFloatWindowWatchEndArea();
                if (floatWindowWatchEndArea3 != null) {
                    UtilityKotlinExtentionsKt.LJIL(floatWindowWatchEndArea3);
                }
                FrameLayout floatWindowWatchEndBg5 = getFloatWindowWatchEndBg();
                if (floatWindowWatchEndBg5 != null) {
                    UtilityKotlinExtentionsKt.LJIL(floatWindowWatchEndBg5);
                }
            }
        }
    }

    public final void LIZ(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PaidInRoomFloatWindowView(");
        sb.append(hashCode());
        sb.append(')');
        ALogger.i(StringBuilderCache.release(sb), msg);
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
                CatcherTrace.reportThrowable(e, "c.b.a.li.vsc.pai.abl.com.fl.PaidInRoomFloatWindowView", "com_bytedance_android_livesdk_vscore_impl_paidlive_ablity_common_floatwindow_PaidInRoomFloatWindowView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1910207Tl(IPaidScope scope, Context context) throws Throwable {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = scope;
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS834S0100000_3(this, 417));
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS834S0100000_3(this, 415));
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS834S0100000_3(this, 416));
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS834S0100000_3(this, 414));
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PaidInRoomFloatWindowView[");
        sb.append(hashCode());
        sb.append("][");
        sb.append(scope.getPaidSceneViewEntry());
        sb.append(']');
        StringBuilderCache.release(sb);
        this.g = new LinkedHashMap();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d400b, this, true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LIZLLL(PaidSceneEnum paidSceneEnum, AbstractC909630Zfa<? extends PaidSceneState, ? extends C07VM, ? extends C07W4> abstractC909630Zfa) {
        C909620ZfZ c909620ZfZ;
        Object obj;
        C909610ZfY c909610ZfY;
        C07U5 c07u5RL0;
        String strLJJIII;
        InterfaceC1162304Zu interfaceC1162304Zu;
        InterfaceC1162204Zt<Triple<Long, Long, Long>> interfaceC1162204ZtHl1;
        Triple<Long, Long, Long> value;
        if (!this.f) {
            return;
        }
        Object obj2 = null;
        third = null;
        third = null;
        third = null;
        Long third = null;
        if ((abstractC909630Zfa instanceof C909610ZfY) && (c909610ZfY = (C909610ZfY) abstractC909630Zfa) != null) {
            PaidSceneState paidSceneState = (PaidSceneState) c909610ZfY.LIZJ;
            InterfaceC1910407Tn interfaceC1910407TnPg = getPaidManagerService().Pg(paidSceneEnum);
            if (interfaceC1910407TnPg != null) {
                c07u5RL0 = interfaceC1910407TnPg.RL0();
                if (c07u5RL0 != null && (interfaceC1162204ZtHl1 = c07u5RL0.hl1()) != null && (value = interfaceC1162204ZtHl1.getValue()) != null) {
                    third = value.getThird();
                }
            } else {
                c07u5RL0 = null;
            }
            if (third != null && third.longValue() < 0) {
                third = 0L;
                LIZ("adjust remain time to 0 ");
            }
            int i = 2;
            if (paidSceneState.hasFullRight()) {
                UtilityKotlinExtentionsKt.LJIJI(this);
            } else if (paidSceneState.hasBuyTicket() && !paidSceneState.hasFullRight()) {
                UtilityKotlinExtentionsKt.LJIJI(this);
                if (c07u5RL0 != null && (interfaceC1162304Zu = (InterfaceC1162304Zu) c07u5RL0.j.LIZ(c07u5RL0, C07U5.y[8])) != null && ((Boolean) interfaceC1162304Zu.getValue()).booleanValue()) {
                    i = 3;
                } else {
                    i = 4;
                }
            } else if (paidSceneState.isTempWatchEnd()) {
                UtilityKotlinExtentionsKt.LJIL(this);
                TextView floatWindowTempText = getFloatWindowTempText();
                if (floatWindowTempText != null) {
                    UtilityKotlinExtentionsKt.LJIJI(floatWindowTempText);
                }
                View floatWindowWatchEndArea = getFloatWindowWatchEndArea();
                if (floatWindowWatchEndArea != null) {
                    UtilityKotlinExtentionsKt.LJIL(floatWindowWatchEndArea);
                }
                FrameLayout floatWindowWatchEndBg = getFloatWindowWatchEndBg();
                if (floatWindowWatchEndBg != null) {
                    UtilityKotlinExtentionsKt.LJIL(floatWindowWatchEndBg);
                }
                i = 1;
            } else {
                UtilityKotlinExtentionsKt.LJIL(this);
                TextView floatWindowTempText2 = getFloatWindowTempText();
                if (floatWindowTempText2 != null) {
                    UtilityKotlinExtentionsKt.LJIL(floatWindowTempText2);
                }
                View floatWindowWatchEndArea2 = getFloatWindowWatchEndArea();
                if (floatWindowWatchEndArea2 != null) {
                    UtilityKotlinExtentionsKt.LJIJI(floatWindowWatchEndArea2);
                }
                FrameLayout floatWindowWatchEndBg2 = getFloatWindowWatchEndBg();
                if (floatWindowWatchEndBg2 != null) {
                    UtilityKotlinExtentionsKt.LJIJI(floatWindowWatchEndBg2);
                }
                if (third != null && third.longValue() != -1) {
                    if (third.longValue() <= 0) {
                        strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11a9b4);
                    } else {
                        long jLongValue = third.longValue();
                        long j = 60;
                        String str = String.format("%02d:%02d", Arrays.copyOf(new Object[]{Long.valueOf((jLongValue / j) % j), Long.valueOf(jLongValue % j)}, 2));
                        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                        strLJJIII = C1621630sBy.LJJIIJ(R.string.__res_0x7f11a9b5, str);
                    }
                } else {
                    strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11a9b6);
                }
                TextView floatWindowTempText3 = getFloatWindowTempText();
                if (floatWindowTempText3 != null) {
                    floatWindowTempText3.setText(strLJJIII);
                }
                i = 0;
            }
            LIZ("onTransition for " + paidSceneEnum + ", curState = " + i + ", remainTime = " + third);
            return;
        }
        if (abstractC909630Zfa instanceof C909620ZfZ) {
            c909620ZfZ = (C909620ZfZ) abstractC909630Zfa;
        } else {
            c909620ZfZ = null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onStateTransition, InValid transition from: ");
        if (c909620ZfZ != null) {
            obj = c909620ZfZ.LIZ;
        } else {
            obj = null;
        }
        sb.append(obj);
        sb.append(",event: ");
        if (c909620ZfZ != null) {
            obj2 = c909620ZfZ.LIZIZ;
        }
        sb.append(obj2);
        LIZ(StringBuilderCache.release(sb));
    }
}
