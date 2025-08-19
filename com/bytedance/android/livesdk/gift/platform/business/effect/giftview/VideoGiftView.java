package com.bytedance.android.livesdk.gift.platform.business.effect.giftview;

import X.C0XNL;
import X.C1634810sXE;
import X.C1640050sfg;
import X.C1640320sg7;
import X.C1640370sgC;
import X.C1645650soi;
import X.C1646420spx;
import X.C1648180ssn;
import X.C21223317um;
import X.InterfaceC1637870scA;
import X.InterfaceC1640390sgE;
import X.RunnableC1639750sfC;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.livesdk.gift.effect.model.EffectMessage;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.GiftSwitchImageView;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.NewGiftSwitchImageView;
import com.bytedance.android.livesdk.message.model.ITextEffect;
import com.bytedance.android.livesdk.padutils.PadConfigUtils;
import com.bytedance.android.livesdk.utils.OrientationUtils;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import t.TimonTransmit;

/* loaded from: classes27.dex */
public class VideoGiftView extends FrameLayout {
    public static final /* synthetic */ int v = 0;
    public FrameLayout a;
    public View b;
    public GiftSwitchImageView c;
    public NewGiftSwitchImageView d;
    public boolean e;
    public ITextEffect.IDetail f;
    public String g;
    public C1640370sgC h;
    public final Map<String, Object> i;
    public Runnable j;
    public Disposable k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public EffectMessage f6509m;
    public long n;
    public C1634810sXE o;
    public InterfaceC1637870scA p;
    public boolean q;
    public final List<Long> r;
    public long s;

    /* renamed from: t, reason: collision with root package name */
    public int f6510t;
    public int u;

    public FrameLayout getVideoContainer() {
        return this.a;
    }

    public int getDuration() {
        InterfaceC1640390sgE interfaceC1640390sgE;
        C1640370sgC c1640370sgC = this.h;
        if (c1640370sgC == null || (interfaceC1640390sgE = c1640370sgC.LJFF) == null) {
            return 0;
        }
        return interfaceC1640390sgE.getDuration();
    }

    public String getPlayerType() {
        InterfaceC1640390sgE interfaceC1640390sgE;
        C1640370sgC c1640370sgC = this.h;
        if (c1640370sgC == null || (interfaceC1640390sgE = c1640370sgC.LJFF) == null) {
            return "unknown";
        }
        return interfaceC1640390sgE.getPlayerType();
    }

    private int getResourceLayout() {
        if (!PadConfigUtils.LIZJ() && !C1648180ssn.LIZ()) {
            return R.layout.__res_0x7f0d4328;
        }
        return R.layout.__res_0x7f0d4329;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Runnable runnable = this.j;
        if (runnable != null) {
            TimonTransmit.android_view_View_removeCallbacks(this, runnable);
        }
        C1640370sgC c1640370sgC = this.h;
        if (c1640370sgC != null) {
            c1640370sgC.LIZ();
        }
    }

    public final void LIZLLL() {
        if (this.f == null) {
            return;
        }
        this.b.setVisibility(0);
        ObjectAnimator duration = ObjectAnimator.ofFloat(this.b, "alpha", 0.0f, 0.0f).setDuration(this.f.getStart());
        ObjectAnimator duration2 = ObjectAnimator.ofFloat(this.b, "alpha", 0.0f, 1.0f).setDuration(500L);
        ObjectAnimator duration3 = ObjectAnimator.ofFloat(this.b, "alpha", 1.0f, 1.0f).setDuration(this.f.getDuration() - 500);
        ObjectAnimator duration4 = ObjectAnimator.ofFloat(this.b, "alpha", 1.0f, 0.0f).setDuration(500L);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playSequentially(duration, duration2, duration3, duration4);
        animatorSet.start();
    }

    public void setPortrait(boolean z) {
        this.e = z;
    }

    private void setTextEffect(ITextEffect iTextEffect) {
        ITextEffect.IDetail landscapeDetail;
        if (iTextEffect == null) {
            return;
        }
        if (this.e) {
            landscapeDetail = iTextEffect.getPortraitDetail();
        } else {
            landscapeDetail = iTextEffect.getLandscapeDetail();
        }
        this.f = landscapeDetail;
    }

    public final void LIZJ(boolean z) {
        InterfaceC1640390sgE interfaceC1640390sgE;
        C1640370sgC c1640370sgC = this.h;
        if (c1640370sgC != null && (interfaceC1640390sgE = c1640370sgC.LJFF) != null) {
            if (z) {
                interfaceC1640390sgE.LIZ(c1640370sgC.LIZIZ);
            } else {
                interfaceC1640390sgE.LIZJ(c1640370sgC.LIZIZ);
            }
        }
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
                CatcherTrace.reportThrowable(e, "c.b.a.li.gi.pla.bu.ef.gif11.vid102", "com_bytedance_android_livesdk_gift_platform_business_effect_giftview_VideoGiftView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZ(EffectMessage effectMessage) {
        String strValueOf;
        ((HashMap) this.i).put("effect_id", Long.valueOf(effectMessage.b));
        ((HashMap) this.i).put("gift_id", Long.valueOf(effectMessage.l));
        ((HashMap) this.i).put("msg_id", Long.valueOf(effectMessage.a));
        Map<String, Object> map = this.i;
        IBaseUser iBaseUser = effectMessage.i;
        if (iBaseUser != null) {
            strValueOf = String.valueOf(iBaseUser.getIdString());
        } else {
            strValueOf = "";
        }
        ((HashMap) map).put("from_user_id", strValueOf);
        ((HashMap) this.i).put("log_id", effectMessage.n);
        C21223317um.LIZLLL("ttlive_gift", this.i.toString());
    }

    public static void LIZIZ(EffectMessage effectMessage) {
        HashMap map = new HashMap();
        C1640320sg7 c1640320sg7LIZIZ = C1640050sfg.LIZIZ(effectMessage.d);
        if (c1640320sg7LIZIZ != null) {
            if (PadConfigUtils.LIZJ()) {
                if (c1640320sg7LIZIZ.LIZ != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(c1640320sg7LIZIZ.LIZ.LJI);
                    sb.append("*");
                    sb.append(c1640320sg7LIZIZ.LIZ.LJII);
                    map.put("origin_resolution_ratio", StringBuilderCache.release(sb));
                }
            } else {
                if (c1640320sg7LIZIZ.LIZIZ != null && OrientationUtils.LJIIL()) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(c1640320sg7LIZIZ.LIZIZ.LJI);
                    sb2.append("*");
                    sb2.append(c1640320sg7LIZIZ.LIZIZ.LJII);
                    map.put("origin_resolution_ratio", StringBuilderCache.release(sb2));
                }
                if (c1640320sg7LIZIZ.LIZ != null && !OrientationUtils.LJIIL()) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append(c1640320sg7LIZIZ.LIZ.LJI);
                    sb3.append("*");
                    sb3.append(c1640320sg7LIZIZ.LIZ.LJII);
                    map.put("origin_resolution_ratio", StringBuilderCache.release(sb3));
                }
            }
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append(effectMessage.l);
            sb4.append("");
            map.put("gift_id", StringBuilderCache.release(sb4));
            C1645650soi.LJJJLIIL("livesdk_gift_resolution_change", map);
        }
    }

    public final boolean LJ(EffectMessage effectMessage, RunnableC1639750sfC runnableC1639750sfC) {
        if (this.h == null) {
            return false;
        }
        this.j = runnableC1639750sfC;
        this.g = effectMessage.d;
        setTextEffect(effectMessage.k);
        LIZ(effectMessage);
        setVisibility(0);
        LIZLLL();
        TimonTransmit.android_view_View_postDelayed(this, runnableC1639750sfC, 1500L);
        return true;
    }

    public VideoGiftView(Context context, AttributeSet attributeSet) throws Throwable {
        super(context, attributeSet);
        HashMap map = new HashMap();
        this.i = map;
        this.q = false;
        ArrayList arrayList = new ArrayList();
        this.r = arrayList;
        this.f6510t = 0;
        this.u = 0;
        getResources().getDimension(R.dimen.__res_0x7f070de5);
        getResources().getDimension(R.dimen.__res_0x7f070de4);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), getResourceLayout(), this, true);
        this.a = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.video_view);
        this.b = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._0bj_res_0x7f0aaba1);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._0bk_res_0x7f0aaba2);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._0bl_res_0x7f0aaba3);
        this.c = (GiftSwitchImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.zny);
        this.d = (NewGiftSwitchImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.zn2);
        map.put("desc", "播放大礼物动画");
        Collection collection = (Collection) C1646420spx.LIZIZ.getValue(null, C1646420spx.LIZ[0]);
        if (collection != null) {
            arrayList.addAll(collection);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x009c, code lost:
    
        if (r2.LIZLLL == null) goto L23;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJFF(com.bytedance.android.livesdk.gift.effect.model.EffectMessage r23, X.C1639810sfI r24) {
        /*
            Method dump skipped, instructions count: 481
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.gift.platform.business.effect.giftview.VideoGiftView.LJFF(com.bytedance.android.livesdk.gift.effect.model.EffectMessage, X.0sfI):boolean");
    }
}
