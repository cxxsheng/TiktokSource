package com.bytedance.android.live.liveinteract.interact.audience;

import X.AbstractC309520Bxz;
import X.C0AZZ;
import X.C0C7H;
import X.C0XNL;
import X.C1604450rkG;
import X.C1621630sBy;
import X.C1634230sWI;
import X.C1944307ck;
import X.C21248617yr;
import X.C297210Be8;
import X.C307650Buy;
import X.C309360Bxj;
import X.InterfaceC1162204Zt;
import X.InterfaceC1616790s4A;
import X.InterfaceC307050Bu0;
import X.InterfaceC309510Bxy;
import X.InterfaceC918970Zue;
import Y.ACListenerS43S0100000_6;
import Y.AConsumerS94S0100000_6;
import Y.AUListenerS192S0100000_4;
import android.animation.ValueAnimator;
import android.content.Context;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.ui.KtvSeatAnimationView;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge;
import com.bytedance.android.live.ui.LinkGuestSendGiftView;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.ktvapi.IKtvService;
import com.bytedance.android.livesdk.ktvapi.KtvSingerChangedEvent;
import com.bytedance.android.livesdk.message.model.IInteractiveSongUserInfo;
import com.bytedance.android.livesdk.message.model.IOrderInfo;
import com.bytedance.android.livesdk.utils.LiveCoinConfigUtils;
import com.bytedance.android.livesdk.utils.TimeUtil;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.IStreamUrlExtra;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS890S0100000_6;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class InteractAudienceGuestWindow extends FrameLayout implements InterfaceC309510Bxy {
    public final AbstractC309520Bxz a;
    public View b;
    public View c;
    public TextView d;
    public TextView e;
    public View f;
    public View g;
    public View h;
    public HSImageView i;
    public TextView j;
    public final DataCenter k;
    public LinkGuestSendGiftView l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f5877m;
    public boolean n;
    public boolean o;
    public long p;
    public long q;
    public KtvSeatAnimationView r;

    public final AbstractC309520Bxz getPresenter() {
        return this.a;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        this.a.LIZIZ();
        this.p = 0L;
        this.q = 0L;
        super.onDetachedFromWindow();
    }

    public final void LIZJ() {
        if (this.o) {
            return;
        }
        this.o = true;
        ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(300L);
        duration.addUpdateListener(new AUListenerS192S0100000_4(this, 2));
        duration.setInterpolator(new C1604450rkG(0.0f, 0.0f, 0.58f, 1.0f));
        duration.start();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        IOrderInfo iOrderInfoKtvCurrentSingerOrderInfo;
        InterfaceC1616790s4A<KtvSingerChangedEvent> interfaceC1616790s4AKtvComponentSingerChangedEvent;
        IRoom iRoom;
        int i;
        super.onAttachedToWindow();
        View.inflate(getContext(), R.layout.__res_0x7f0d426d, this);
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.owc);
        if (textView != null) {
            textView.setText(C1621630sBy.LJJIIJ(R.string.__res_0x7f119ae1, LiveCoinConfigUtils.INSTANCE.getCurrencyDesc()));
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this, new ACListenerS43S0100000_6(this, 110));
        this.c = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.shv);
        this.d = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.sjg);
        this.e = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.e9q);
        this.p = 0L;
        this.q = 0L;
        LinkGuestSendGiftView linkGuestSendGiftView = (LinkGuestSendGiftView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.sjc);
        this.l = linkGuestSendGiftView;
        if (linkGuestSendGiftView != null) {
            if (this.f5877m) {
                i = 0;
            } else {
                i = 8;
            }
            linkGuestSendGiftView.setVisibility(i);
        }
        LinkGuestSendGiftView linkGuestSendGiftView2 = this.l;
        if (linkGuestSendGiftView2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(linkGuestSendGiftView2, new ACListenerS43S0100000_6(this, 111));
        }
        DataCenter dataCenter = this.k;
        if (dataCenter != null && (iRoom = (IRoom) dataCenter.get("data_room", (String) C21248617yr.LIZLLL(IRoom.class))) != null && iRoom.isThirdParty() && ((Boolean) this.k.get("data_is_portrait", (String) Boolean.FALSE)).booleanValue()) {
            TextView textView2 = this.d;
            if (textView2 != null) {
                textView2.setTextSize(9.0f);
            }
            LinkGuestSendGiftView linkGuestSendGiftView3 = this.l;
            if (linkGuestSendGiftView3 != null) {
                linkGuestSendGiftView3.LIZJ(UtilityKotlinExtentionsKt.LJIIJ(8));
            }
            UIUtils.updateLayout(this.l, -3, UtilityKotlinExtentionsKt.LJIIJ(9));
            UIUtils.updateLayoutMargin(this.l, 0, -3, -3, -3);
            UIUtils.updateLayoutMargin(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.l15), UtilityKotlinExtentionsKt.LJIIJ(2), -3, UtilityKotlinExtentionsKt.LJIIJ(2), -3);
        }
        this.g = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.sja);
        this.f = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.xxj);
        this.h = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.owb);
        this.j = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.owa);
        this.i = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.ov_);
        this.a.LIZ(this);
        LLLILZLLLI(true);
        IKtvService iKtvService = (IKtvService) ServiceManager.getService(IKtvService.class);
        if (iKtvService != null && (interfaceC1616790s4AKtvComponentSingerChangedEvent = iKtvService.ktvComponentSingerChangedEvent()) != null) {
            ((InterfaceC918970Zue) interfaceC1616790s4AKtvComponentSingerChangedEvent.onEvent().as(C1634230sWI.LIZJ(this))).LIZ(new AConsumerS94S0100000_6((Function1) new ALambdaS890S0100000_6(this, 136), 69));
        }
        IKtvService iKtvService2 = (IKtvService) ServiceManager.getService(IKtvService.class);
        if (iKtvService2 != null) {
            iOrderInfoKtvCurrentSingerOrderInfo = iKtvService2.ktvCurrentSingerOrderInfo();
        } else {
            iOrderInfoKtvCurrentSingerOrderInfo = null;
        }
        LIZLLL(iOrderInfoKtvCurrentSingerOrderInfo);
    }

    public final void setMicRoomHost(boolean z) {
        this.n = z;
    }

    @Override // X.InterfaceC309510Bxy
    public final void LLLILZLLLI(boolean z) {
        int i;
        View view = this.c;
        if (view != null) {
            if (z) {
                i = 4;
            } else {
                i = 0;
            }
            view.setVisibility(i);
        }
    }

    @Override // X.InterfaceC309510Bxy
    public final void c1(String str) {
        LinkGuestSendGiftView linkGuestSendGiftView = this.l;
        if (linkGuestSendGiftView != null) {
            linkGuestSendGiftView.LIZIZ(str);
            if (linkGuestSendGiftView.f) {
                linkGuestSendGiftView.setVisibility(0);
            }
        }
    }

    @Override // X.InterfaceC309510Bxy
    public void setVisibility(boolean z) {
        int i;
        if (z) {
            i = 0;
        } else {
            i = 4;
        }
        setVisibility(i);
    }

    public final void LIZ(View view) {
        if (view == null) {
            return;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(this, this.b);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, new FrameLayout.LayoutParams(-1, -1));
        this.b = view;
        ViewParent parent = view.getParent();
        if (parent != null && (parent instanceof ViewGroup)) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView((ViewGroup) parent, this.b);
        }
        addView(this.b, 0);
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
                CatcherTrace.reportThrowable(e, "c.b.a.l.liv1.int3.aud14.InteractAudienceGuestWindow", "com_bytedance_android_live_liveinteract_interact_audience_InteractAudienceGuestWindow_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setIsOpenSendGift(boolean z) {
        Boolean bool;
        if (this.n) {
            DataCenter dataCenter = this.k;
            if (dataCenter != null && (bool = (Boolean) dataCenter.get("data_support_send_gift_to_official_channel_host", (String) Boolean.TRUE)) != null) {
                z = bool.booleanValue();
            } else {
                z = true;
            }
        }
        LinkGuestSendGiftView linkGuestSendGiftView = this.l;
        if (linkGuestSendGiftView == null) {
            this.f5877m = z;
        } else {
            linkGuestSendGiftView.setAllowSendGift(z);
        }
    }

    public final void LIZLLL(IOrderInfo iOrderInfo) {
        String idString;
        String idString2;
        IInteractiveSongUserInfo topUserFlex;
        IBaseUser iBaseUserLJ = this.a.LJ();
        if (iBaseUserLJ != null) {
            idString = iBaseUserLJ.getIdString();
        } else {
            idString = null;
        }
        if (iOrderInfo != null && (topUserFlex = iOrderInfo.getTopUserFlex()) != null) {
            idString2 = topUserFlex.getIdString();
        } else {
            idString2 = null;
        }
        boolean zAreEqual = Intrinsics.areEqual(idString, idString2);
        KtvSeatAnimationView ktvSeatAnimationView = this.r;
        int i = 0;
        if (ktvSeatAnimationView != null) {
            if (!zAreEqual) {
                i = 8;
            }
            ktvSeatAnimationView.setVisibility(i);
        } else {
            if (!zAreEqual) {
                return;
            }
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            KtvSeatAnimationView ktvSeatAnimationView2 = new KtvSeatAnimationView(context, null, 6);
            this.r = ktvSeatAnimationView2;
            addView(ktvSeatAnimationView2, new FrameLayout.LayoutParams(-1, -1));
            KtvSeatAnimationView ktvSeatAnimationView3 = this.r;
            if (ktvSeatAnimationView3 == null) {
                return;
            }
            ktvSeatAnimationView3.setVisibility(0);
        }
    }

    @Override // X.InterfaceC309510Bxy
    public final void IM(ILinkPlayerInfoBridge iLinkPlayerInfoBridge) {
        String strRelease;
        boolean zBooleanValue;
        IRoom value;
        boolean z;
        boolean z2;
        Boolean bool;
        CharSequence charSequenceSubSequence;
        if (iLinkPlayerInfoBridge != null) {
            IBaseUser user = iLinkPlayerInfoBridge.getUser();
            IOrderInfo iOrderInfoKtvCurrentSingerOrderInfo = null;
            if (user != null) {
                strRelease = user.getRealNickName();
            } else {
                strRelease = null;
            }
            if (strRelease != null && strRelease.length() >= 5) {
                StringBuilder sb = StringBuilderCache.get();
                if (strRelease != null) {
                    charSequenceSubSequence = strRelease.subSequence(0, 5);
                } else {
                    charSequenceSubSequence = null;
                }
                sb.append((String) charSequenceSubSequence);
                sb.append("...");
                strRelease = StringBuilderCache.release(sb);
            }
            TextView textView = this.d;
            if (textView != null) {
                textView.setText(strRelease);
            }
            if (iLinkPlayerInfoBridge.isHost()) {
                View view = this.f;
                if (view != null) {
                    view.setVisibility(0);
                }
            } else {
                View view2 = this.f;
                if (view2 != null) {
                    view2.setVisibility(8);
                }
            }
            this.n = iLinkPlayerInfoBridge.isHost();
            DataCenter dataCenter = this.k;
            if (dataCenter != null && (bool = (Boolean) dataCenter.get("data_support_send_gift_to_official_channel_host", (String) Boolean.TRUE)) != null) {
                zBooleanValue = bool.booleanValue();
            } else {
                zBooleanValue = true;
            }
            if (this.n) {
                setIsOpenSendGift(zBooleanValue);
            }
            InterfaceC1162204Zt<IRoom> room = C309360Bxj.LJIIJ().getRoom();
            if (room != null && (value = room.getValue()) != null) {
                if (value.getStreamType() == LiveMode.THIRD_PARTY) {
                    z = true;
                } else {
                    z = false;
                }
                IStreamUrlExtra streamUrlExtraSafely = value.getStreamUrlExtraSafely();
                Intrinsics.checkNotNullExpressionValue(streamUrlExtraSafely, "getStreamUrlExtraSafely(...)");
                long jLIZ = C1944307ck.LIZ(streamUrlExtraSafely);
                IStreamUrlExtra streamUrlExtraSafely2 = value.getStreamUrlExtraSafely();
                Intrinsics.checkNotNullExpressionValue(streamUrlExtraSafely2, "getStreamUrlExtraSafely(...)");
                if (jLIZ < streamUrlExtraSafely2.getWidthFlex()) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                boolean zEquals = TextUtils.equals(value.getAnchorAbValue("live_pc_helper_new_layout"), ProfileManager.VERSION);
                if (z && z2 && zEquals && !(getChildAt(0) instanceof C297210Be8)) {
                    Context context = getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    IBaseUser user2 = iLinkPlayerInfoBridge.getUser();
                    Intrinsics.checkNotNull(user2);
                    LIZ(new C297210Be8(context, user2));
                }
            }
            IKtvService iKtvService = (IKtvService) ServiceManager.getService(IKtvService.class);
            if (iKtvService != null) {
                iOrderInfoKtvCurrentSingerOrderInfo = iKtvService.ktvCurrentSingerOrderInfo();
            }
            LIZLLL(iOrderInfoKtvCurrentSingerOrderInfo);
        }
    }

    public final void LIZIZ(Long l, boolean z) {
        if (this.a.LJI() && C0C7H.LJIIJ().LJIIL()) {
            long j = this.q;
            if (j == 1) {
                if (z) {
                    C0AZZ.LIZIZ(j, this.p);
                } else {
                    C0AZZ.LIZ(j, this.p, l);
                }
                InterfaceC307050Bu0.T3.getClass();
                InterfaceC307050Bu0 interfaceC307050Bu0LIZ = C307650Buy.LIZ();
                if (interfaceC307050Bu0LIZ != null) {
                    interfaceC307050Bu0LIZ.gd("limit_time_up");
                }
            }
        }
    }

    @Override // X.InterfaceC309510Bxy
    public final void NC(long j, long j2) {
        if (this.a.LJI() && !C0C7H.LJIIJ().LJIIL()) {
            TextView textView = this.e;
            if (textView != null) {
                textView.setText("");
            }
            TextView textView2 = this.e;
            if (textView2 != null) {
                textView2.setVisibility(8);
                return;
            }
            return;
        }
        this.p = j;
        if (j == 0) {
            TextView textView3 = this.e;
            if (textView3 != null) {
                textView3.setText("");
            }
            TextView textView4 = this.e;
            if (textView4 != null) {
                textView4.setVisibility(8);
                return;
            }
            return;
        }
        long j3 = j - j2;
        this.q = j3;
        if (j3 < 0) {
            this.q = 0L;
        }
        LIZIZ(Long.valueOf(j2), false);
        TextView textView5 = this.e;
        if (textView5 != null) {
            textView5.setText(TimeUtil.LIZ(this.q));
        }
        TextView textView6 = this.e;
        if (textView6 != null) {
            textView6.setVisibility(0);
        }
        this.a.LJII(this.q);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateCountDown remaining=");
        sb.append(this.q);
        sb.append(" expectLeave=");
        sb.append(j);
        sb.append(" current=");
        sb.append(j2);
        ALogger.i("ttlive_link_paid", StringBuilderCache.release(sb));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InteractAudienceGuestWindow(FragmentActivity context, AbstractC309520Bxz presenter, DataCenter dataCenter) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(presenter, "presenter");
        this.a = presenter;
        this.k = dataCenter;
        this.f5877m = true;
    }
}
