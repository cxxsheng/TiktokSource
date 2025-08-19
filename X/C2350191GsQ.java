package X;

import android.content.Context;
import android.os.BaseBundle;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.bdpbase.core.BdpAppInstanceEventListener;
import com.bytedance.bdp.bdpbase.core.BdpResultListener;
import com.bytedance.bdp.bdpbase.core.IBdpAppInstance;
import com.bytedance.bdp.bdpbase.core.container.BdpAppContainer;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.minigame_impl.merge.bdp.view.lynx.LynxMiniGameViewNGStatusListener;
import com.ss.android.ugc.aweme.util.CountDownTimer;
import defpackage.v2;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS882S0100000_51;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1GsQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2350191GsQ extends FrameLayout implements InterfaceC2350281GsZ {
    public final Context a;
    public InterfaceC2350261GsX b;
    public BdpAppContainer c;
    public IBdpAppInstance d;
    public final Map<String, BdpAppInstanceEventListener> e;
    public int f;
    public CountDownTimer g;

    @Override // X.InterfaceC2350281GsZ
    public View getView() {
        return this;
    }

    public final InterfaceC2350261GsX getListener() {
        return this.b;
    }

    public final void LIZ() {
        BdpAppContainer bdpAppContainer = this.c;
        if (bdpAppContainer != null) {
            bdpAppContainer.dispatchPause();
        }
        CountDownTimer countDownTimer = this.g;
        if (countDownTimer != null) {
            countDownTimer.pause();
        }
    }

    public final void LIZJ() {
        BdpAppContainer bdpAppContainer = this.c;
        if (bdpAppContainer != null) {
            bdpAppContainer.dispatchResume();
        }
        CountDownTimer countDownTimer = this.g;
        if (countDownTimer != null) {
            countDownTimer.resume();
        }
    }

    public final void getGameSnapshot() {
        IBdpAppInstance iBdpAppInstance = this.d;
        if (iBdpAppInstance != null) {
            iBdpAppInstance.executeCommandAsync("command_get_game_snapshot", null, new BdpResultListener() { // from class: X.1GsU
                @Override // com.bytedance.bdp.bdpbase.core.BdpResultListener
                public final void onResult(int i, String str, Object obj) {
                    BaseBundle baseBundle = (BaseBundle) obj;
                    if (baseBundle != null) {
                        C2350191GsQ c2350191GsQ = this.LIZ;
                        String string = baseBundle.getString("snapshot_base64");
                        if (string != null) {
                            c2350191GsQ.getListener().LIZLLL(string);
                        }
                    }
                    BdpPool.postMain(100L, new ALambdaS882S0100000_51(this.LIZ, 300));
                }
            });
        }
    }

    public final void LIZIZ() {
        IBdpAppInstance iBdpAppInstance = this.d;
        if (iBdpAppInstance != null) {
            iBdpAppInstance.finish();
        }
        BdpAppContainer bdpAppContainer = this.c;
        if (bdpAppContainer != null) {
            bdpAppContainer.destroy();
        }
        CountDownTimer countDownTimer = this.g;
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
        this.c = null;
        setGameInstance(null);
        this.g = null;
    }

    public final void setListener(InterfaceC2350261GsX interfaceC2350261GsX) {
        Intrinsics.checkNotNullParameter(interfaceC2350261GsX, "<set-?>");
        this.b = interfaceC2350261GsX;
    }

    @Override // X.InterfaceC2350281GsZ
    public void setPlayTime(int i) {
        this.f = Math.max(this.f, i);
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.min3.me.bd.v.MiniGameViewWrapper", "com_ss_android_ugc_aweme_minigame_impl_merge_bdp_view_MiniGameViewWrapper_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setGameInstance(IBdpAppInstance iBdpAppInstance) {
        if (iBdpAppInstance != null) {
            this.d = iBdpAppInstance;
            this.b.onLoadStart();
            BdpAppInstanceEventListener bdpAppInstanceEventListener = new BdpAppInstanceEventListener() { // from class: X.1GsS
                @Override // com.bytedance.bdp.bdpbase.core.BdpAppInstanceEventListener
                public final Bundle onEvent(String str, Bundle bundle) {
                    if (bundle != null) {
                        C2350191GsQ c2350191GsQ = this.LIZ;
                        if (bundle.containsKey("game_interrupt")) {
                            if (bundle.getBoolean("game_interrupt")) {
                                c2350191GsQ.getListener().LIZ();
                                CountDownTimer countDownTimer = c2350191GsQ.g;
                                if (countDownTimer != null) {
                                    countDownTimer.pause();
                                    return null;
                                }
                                return null;
                            }
                            c2350191GsQ.getListener().LJ();
                            CountDownTimer countDownTimer2 = c2350191GsQ.g;
                            if (countDownTimer2 == null) {
                                return null;
                            }
                            countDownTimer2.resume();
                            return null;
                        }
                        return null;
                    }
                    return null;
                }
            };
            this.e.put("on_mini_game_interrupt", bdpAppInstanceEventListener);
            IBdpAppInstance iBdpAppInstance2 = this.d;
            if (iBdpAppInstance2 != null) {
                iBdpAppInstance2.addEventListener("on_mini_game_interrupt", bdpAppInstanceEventListener);
                return;
            }
            return;
        }
        Iterator it = ((LinkedHashMap) this.e).entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            IBdpAppInstance iBdpAppInstance3 = this.d;
            if (iBdpAppInstance3 != null) {
                iBdpAppInstance3.removeEventListener((String) entry.getKey(), (BdpAppInstanceEventListener) entry.getValue());
            }
            it.remove();
        }
        this.d = null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2350191GsQ(Context ctx, LynxMiniGameViewNGStatusListener listener) {
        super(ctx);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.a = ctx;
        this.b = listener;
        this.e = new LinkedHashMap();
        this.f = 30;
    }
}
