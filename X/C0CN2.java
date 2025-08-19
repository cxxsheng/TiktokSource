package X;

import Y.ACListenerS41S0100000_3;
import Y.ACListenerS43S0100000_6;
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
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.liveinteract.plantform.model.LinkPlayerInfo;
import com.bytedance.android.live.livepkaudience.seat.PkDynamicEmojiTask;
import com.bytedance.android.live.livepkaudience.seat.PkSeatAnimationView;
import com.bytedance.android.live.ui.LinkGuestSendGiftNoAnimationView;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.event.UserProfileEvent;
import com.bytedance.android.livesdk.chatroom.ui.DynamicEmojiView;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CN2, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0CN2 extends FrameLayout implements InterfaceC316920CNr {
    public final C0CNR a;
    public final C0CN6 b;
    public View c;
    public View d;
    public TextView e;
    public TextView f;
    public View g;
    public PkSeatAnimationView h;
    public LinkGuestSendGiftNoAnimationView i;
    public View j;
    public final DataCenter k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f1451m;
    public boolean n;
    public boolean o;
    public boolean p;

    public final boolean getMIsBackGround() {
        return this.p;
    }

    public final C0CNR getPresenter() {
        return this.a;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        C0CNR c0cnr = this.a;
        if (c0cnr != null) {
            c0cnr.LIZIZ();
        }
        super.onDetachedFromWindow();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        boolean zBooleanValue;
        C0CN6 c0cn6;
        String idString;
        LinkPlayerInfo linkPlayerInfoLIZLLL;
        IBaseUser user;
        DynamicEmojiView dynamicEmojiView;
        Boolean bool;
        super.onAttachedToWindow();
        View.inflate(getContext(), R.layout.__res_0x7f0d4022, this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this, new ACListenerS43S0100000_6(this, 640));
        DataCenter dataCenter = this.k;
        int i = 0;
        if (dataCenter != null && (bool = (Boolean) dataCenter.get("data_is_anchor", (String) Boolean.FALSE)) != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            zBooleanValue = false;
        }
        this.l = zBooleanValue;
        this.d = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.shv);
        this.e = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.sjg);
        this.j = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.m_3);
        this.g = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.bxe);
        this.h = (PkSeatAnimationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.xjm);
        this.f = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.kat);
        this.i = (LinkGuestSendGiftNoAnimationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.sjc);
        PkSeatAnimationView pkSeatAnimationView = this.h;
        if (pkSeatAnimationView != null) {
            View viewInflate = FrameLayout.inflate(pkSeatAnimationView.getContext(), R.layout.__res_0x7f0d4203, pkSeatAnimationView);
            pkSeatAnimationView.b = viewInflate;
            HSImageView hSImageView = null;
            if (viewInflate != null) {
                dynamicEmojiView = (DynamicEmojiView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.gqo);
            } else {
                dynamicEmojiView = null;
            }
            pkSeatAnimationView.c = dynamicEmojiView;
            View view = pkSeatAnimationView.b;
            if (view != null) {
                hSImageView = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.hl6);
            }
            pkSeatAnimationView.d = hSImageView;
            C316910CNq c316910CNq = new C316910CNq();
            pkSeatAnimationView.a = c316910CNq;
            PkDynamicEmojiTask pkDynamicEmojiTask = new PkDynamicEmojiTask(c316910CNq, pkSeatAnimationView.c, pkSeatAnimationView.d);
            C316900CNp c316900CNp = c316910CNq.LIZIZ;
            c316900CNp.getClass();
            if (c316900CNp.LIZIZ == null) {
                c316900CNp.LIZIZ = pkDynamicEmojiTask;
                c316900CNp.LIZJ = pkDynamicEmojiTask;
            } else {
                AbstractC316930CNs abstractC316930CNs = c316900CNp.LIZJ;
                if (abstractC316930CNs != null) {
                    abstractC316930CNs.LIZIZ(pkDynamicEmojiTask);
                }
                c316900CNp.LIZJ = pkDynamicEmojiTask;
            }
        }
        C0CNR c0cnr = this.a;
        if (c0cnr != null) {
            c0cnr.LIZ(this);
        }
        LLLILZLLLI(true);
        PkSeatAnimationView pkSeatAnimationView2 = this.h;
        if (pkSeatAnimationView2 != null && (c0cn6 = this.b) != null) {
            C0CNR c0cnr2 = this.a;
            if (c0cnr2 == null || (linkPlayerInfoLIZLLL = c0cnr2.LIZLLL()) == null || (user = linkPlayerInfoLIZLLL.getUser()) == null || (idString = user.getIdString()) == null) {
                idString = "0";
            }
            c0cn6.LIZ.put(idString, pkSeatAnimationView2);
        }
        LinkGuestSendGiftNoAnimationView linkGuestSendGiftNoAnimationView = this.i;
        if (linkGuestSendGiftNoAnimationView != null) {
            if (!this.o) {
                i = 8;
            }
            linkGuestSendGiftNoAnimationView.setVisibility(i);
        }
        LinkGuestSendGiftNoAnimationView linkGuestSendGiftNoAnimationView2 = this.i;
        if (linkGuestSendGiftNoAnimationView2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(linkGuestSendGiftNoAnimationView2, new ACListenerS41S0100000_3(this, 463));
        }
    }

    public final void setIsBackGround(boolean z) {
        this.p = z;
    }

    public final void setIsSelfRoomWindow(boolean z) {
        this.f1451m = z;
    }

    public final void setMIsBackGround(boolean z) {
        this.p = z;
    }

    @Override // X.InterfaceC316920CNr
    public final void c1(String str) {
        LinkGuestSendGiftNoAnimationView linkGuestSendGiftNoAnimationView = this.i;
        if (linkGuestSendGiftNoAnimationView != null) {
            linkGuestSendGiftNoAnimationView.LIZIZ(str);
        }
    }

    public final void setIsOpenSendGift(boolean z) {
        int i;
        this.o = z;
        LinkGuestSendGiftNoAnimationView linkGuestSendGiftNoAnimationView = this.i;
        if (linkGuestSendGiftNoAnimationView != null) {
            if (z) {
                i = 0;
            } else {
                i = 8;
            }
            linkGuestSendGiftNoAnimationView.setVisibility(i);
        }
    }

    @Override // X.InterfaceC316920CNr
    public void setVisibility(boolean z) {
        int i;
        if (z) {
            i = 0;
        } else {
            i = 4;
        }
        setVisibility(i);
    }

    @Override // X.InterfaceC316920CNr
    public final void LLLILZLLLI(boolean z) {
        LinkPlayerInfo linkPlayerInfoLIZLLL;
        int i;
        C0CNR c0cnr = this.a;
        if (c0cnr != null) {
            linkPlayerInfoLIZLLL = c0cnr.LIZLLL();
        } else {
            linkPlayerInfoLIZLLL = null;
        }
        boolean zLIZIZ = LIZIZ(linkPlayerInfoLIZLLL);
        View view = this.d;
        if (view != null) {
            if (!z && !zLIZIZ) {
                i = 0;
            } else {
                i = 4;
            }
            view.setVisibility(i);
        }
    }

    public final void LIZ(View view) {
        if (view == null) {
            return;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(this, this.c);
        this.c = view;
        ViewParent parent = view.getParent();
        if (parent != null && (parent instanceof ViewGroup)) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView((ViewGroup) parent, this.c);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, new FrameLayout.LayoutParams(-1, -1));
        this.c = view;
        addView(view, 0);
    }

    public final boolean LIZIZ(LinkPlayerInfo linkPlayerInfo) {
        String idString;
        IBaseUser user;
        if (linkPlayerInfo != null && (user = linkPlayerInfo.getUser()) != null) {
            idString = user.getIdString();
        } else {
            idString = null;
        }
        if (Intrinsics.areEqual(idString, ((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().getCurrentUser().getIdString())) {
            return true;
        }
        return false;
    }

    public final void LIZJ(LinkPlayerInfo userInfo) {
        String idString;
        Intrinsics.checkNotNullParameter(userInfo, "userInfo");
        IBaseUser user = userInfo.getUser();
        if (user != null && (idString = user.getIdString()) != null) {
            UserProfileEvent userProfileEvent = new UserProfileEvent(idString);
            userProfileEvent.setClickUserPosition("pk_linked_audience");
            userProfileEvent.interactLogLabel = "right_anchor";
            userProfileEvent.setReportSource("anchor_linkmic");
            userProfileEvent.setReportType("data_card_linked_audience");
            userProfileEvent.user = userInfo.getUser();
            DataCenter dataCenter = this.k;
            if (dataCenter != null) {
                dataCenter.lambda$put$1("cmd_show_user_profile", userProfileEvent);
            }
        }
    }

    public final void LJ(boolean z) {
        LinkPlayerInfo linkPlayerInfoLIZLLL;
        View view;
        boolean z2 = true;
        if (z) {
            View view2 = this.j;
            if (view2 != null) {
                UtilityKotlinExtentionsKt.LJJIFFI(view2, true);
                return;
            }
            return;
        }
        C0CNR c0cnr = this.a;
        if (c0cnr == null || (linkPlayerInfoLIZLLL = c0cnr.LIZLLL()) == null || (view = this.j) == null) {
            return;
        }
        int i = linkPlayerInfoLIZLLL.silenceStatus;
        if (i != 3 && i != 2 && i != 1) {
            z2 = false;
        }
        UtilityKotlinExtentionsKt.LJJIFFI(view, z2);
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
                CatcherTrace.reportThrowable(e, "c.b.a.l.liv93.wi.LinkPKAudienceInteractWindow", "com_bytedance_android_live_livepkaudience_window_LinkPKAudienceInteractWindow_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setDebugText(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        if (new SSettingKey<Boolean>() { // from class: X.0CNx
            {
                Boolean bool = Boolean.FALSE;
            }
        }.getValue().booleanValue()) {
            TextView textView = this.f;
            if (textView != null) {
                textView.setVisibility(0);
            }
            TextView textView2 = this.f;
            if (textView2 != null) {
                textView2.setText(text);
            }
        }
    }

    @Override // X.InterfaceC316920CNr
    public final void Tv(LinkPlayerInfo linkPlayerInfo) {
        Object obj;
        String strRelease;
        if (linkPlayerInfo != null) {
            DataCenter dataCenter = this.k;
            CharSequence charSequenceSubSequence = null;
            if (dataCenter != null) {
                obj = dataCenter.get("data_pk_anchor_silence_status_change", (String) Boolean.FALSE);
            } else {
                obj = null;
            }
            IBaseUser user = linkPlayerInfo.getUser();
            if (user != null) {
                strRelease = user.getRealNickName();
            } else {
                strRelease = null;
            }
            if (strRelease != null && strRelease.length() >= 10) {
                StringBuilder sb = StringBuilderCache.get();
                if (strRelease != null) {
                    charSequenceSubSequence = strRelease.subSequence(0, 10);
                }
                sb.append((String) charSequenceSubSequence);
                sb.append("...");
                strRelease = StringBuilderCache.release(sb);
            }
            if (TextUtils.isEmpty(strRelease)) {
                TextView textView = this.e;
                if (textView != null) {
                    UtilityKotlinExtentionsKt.LJJIFFI(textView, false);
                }
            } else {
                TextView textView2 = this.e;
                if (textView2 != null) {
                    UtilityKotlinExtentionsKt.LJJIFFI(textView2, true);
                }
                TextView textView3 = this.e;
                if (textView3 != null) {
                    textView3.setText(strRelease);
                }
            }
            c1(linkPlayerInfo.getFanTicketDisplayStr());
            if (Intrinsics.areEqual(obj, Boolean.TRUE) && !this.f1451m) {
                View view = this.j;
                if (view != null) {
                    UtilityKotlinExtentionsKt.LJJIFFI(view, true);
                    return;
                }
                return;
            }
            int i = linkPlayerInfo.silenceStatus;
            if (i != 3 && i != 2 && i != 1) {
                View view2 = this.j;
                if (view2 == null) {
                    return;
                }
                UtilityKotlinExtentionsKt.LJJIFFI(view2, false);
                return;
            }
            View view3 = this.j;
            if (view3 == null) {
                return;
            }
            UtilityKotlinExtentionsKt.LJJIFFI(view3, true);
        }
    }

    public final void LIZLLL(boolean z, boolean z2) {
        this.f1451m = z2;
        View view = this.g;
        if (view != null) {
            UtilityKotlinExtentionsKt.LJJIFFI(view, true);
        }
        int i = R.drawable.__res_0x7f086fed;
        if (z) {
            View view2 = this.g;
            if (view2 != null) {
                if (z2) {
                    i = R.drawable.__res_0x7f087000;
                }
                view2.setBackgroundResource(i);
                return;
            }
            return;
        }
        View view3 = this.g;
        if (view3 == null) {
            return;
        }
        if (z2 && (this.l || ((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().isTalkRoomAdmin())) {
            i = R.drawable.__res_0x7f087001;
        }
        view3.setBackgroundResource(i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0CN2(FragmentActivity context, C0CNR c0cnr, InterfaceC317040COd interfaceC317040COd, DataCenter dataCenter, C0CN6 c0cn6) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = c0cnr;
        this.b = c0cn6;
        this.k = dataCenter;
    }
}
