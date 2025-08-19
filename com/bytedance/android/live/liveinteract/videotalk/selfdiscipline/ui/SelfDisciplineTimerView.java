package com.bytedance.android.live.liveinteract.videotalk.selfdiscipline.ui;

import X.C05F3;
import X.C0XNL;
import X.C311330C2e;
import Y.AConsumerS94S0100000_6;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge;
import com.bytedance.android.live.liveinteract.videotalk.selfdiscipline.SelfDisciplineContext;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS132S1100000_6;
import kotlin.jvm.internal.ALambdaS479S0200000_6;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class SelfDisciplineTimerView extends FrameLayout {
    public Map<Integer, View> a;
    public final ConcurrentHashMap<String, Long> b;
    public ILinkPlayerInfoBridge c;
    public Disposable d;

    public final ConcurrentHashMap<String, Long> getMDurationHolder() {
        return this.b;
    }

    public final ILinkPlayerInfoBridge getMPlayerInfo() {
        return this.c;
    }

    public final void LIZJ() {
        Disposable disposable = this.d;
        if (disposable != null) {
            disposable.dispose();
        }
        this.c = null;
        TextView textView = (TextView) LIZ(R.id._3e3_res_0x7f0abf23);
        if (textView != null) {
            textView.setText(LJ(0L));
        }
        View viewLIZ = LIZ(R.id._3e3_res_0x7f0abf23);
        if (viewLIZ != null) {
            viewLIZ.setVisibility(8);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Disposable disposable = this.d;
        if (disposable != null) {
            disposable.dispose();
        }
        TextView textView = (TextView) LIZ(R.id._3e3_res_0x7f0abf23);
        if (textView != null) {
            textView.setText(LJ(0L));
        }
        View viewLIZ = LIZ(R.id._3e3_res_0x7f0abf23);
        if (viewLIZ != null) {
            viewLIZ.setVisibility(4);
        }
    }

    public final void setMPlayerInfo(ILinkPlayerInfoBridge iLinkPlayerInfoBridge) {
        this.c = iLinkPlayerInfoBridge;
    }

    public static String LIZLLL(long j) {
        if (j == 0) {
            return "00";
        }
        if (1 <= j && j < 10) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append('0');
            sb.append(j);
            return StringBuilderCache.release(sb);
        }
        return String.valueOf(j);
    }

    public static String LJ(long j) {
        long j2 = 60;
        TimeUnit timeUnit = TimeUnit.SECONDS;
        long minutes = timeUnit.toMinutes(j) % j2;
        long hours = timeUnit.toHours(j);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(LIZLLL(hours));
        sb.append(':');
        sb.append(LIZLLL(minutes));
        sb.append(':');
        sb.append(LIZLLL(j % j2));
        return StringBuilderCache.release(sb);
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
                CatcherTrace.reportThrowable(e, "c.b.a.l.liv1.vid5.selfdiscipline.ui.SelfDisciplineTimerView", "com_bytedance_android_live_liveinteract_videotalk_selfdiscipline_ui_SelfDisciplineTimerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZIZ(ILinkPlayerInfoBridge playerInfo) {
        Intrinsics.checkNotNullParameter(playerInfo, "playerInfo");
        this.c = playerInfo;
        IBaseUser user = playerInfo.getUser();
        Intrinsics.checkNotNull(user);
        String idString = user.getIdString();
        long selfDisciplineDuration = playerInfo.getSelfDisciplineDuration();
        boolean z = true;
        if (this.b.containsKey(idString)) {
            Long l = this.b.get(idString);
            if (l != null && selfDisciplineDuration > l.longValue()) {
                l.longValue();
                this.b.put(idString, Long.valueOf(selfDisciplineDuration));
            }
        } else {
            this.b.put(idString, Long.valueOf(selfDisciplineDuration));
        }
        View viewLIZ = LIZ(R.id._3e3_res_0x7f0abf23);
        if (viewLIZ == null || viewLIZ.getVisibility() != 0) {
            z = false;
        }
        if (!z) {
            View viewLIZ2 = LIZ(R.id._3e3_res_0x7f0abf23);
            if (viewLIZ2 != null) {
                viewLIZ2.setVisibility(0);
            }
            TextView textView = (TextView) LIZ(R.id._3e3_res_0x7f0abf23);
            if (textView != null) {
                textView.setText(LJ(0L));
            }
        }
        Disposable disposable = this.d;
        if (disposable != null) {
            disposable.dispose();
        }
        this.d = Observable.interval(0L, 1L, TimeUnit.SECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS132S1100000_6(this, idString, 3), 195));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SelfDisciplineTimerView(Context context, AttributeSet attributeSet) {
        ConcurrentHashMap<String, Long> concurrentHashMap;
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new LinkedHashMap();
        SelfDisciplineContext.i.getClass();
        SelfDisciplineContext selfDisciplineContextLIZLLL = C311330C2e.LIZLLL();
        this.b = (selfDisciplineContextLIZLLL == null || (concurrentHashMap = (ConcurrentHashMap) selfDisciplineContextLIZLLL.f.getValue()) == null) ? new ConcurrentHashMap<>() : concurrentHashMap;
        LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d4160, this);
        LIZ(R.id._3e3_res_0x7f0abf23).setVisibility(8);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this, C05F3.LIZ(500L, new ALambdaS479S0200000_6(this, context, 43)));
    }
}
