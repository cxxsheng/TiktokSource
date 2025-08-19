package com.bytedance.android.live.liveinteract.chatroom.chatroom.ui;

import X.AbstractC667770Q1c;
import X.C0Q1T;
import X.C0XNL;
import X.C1621630sBy;
import X.C307220BuH;
import X.C309430Bxq;
import X.C663220Pt7;
import X.C665310PwU;
import X.C667760Q1b;
import X.InterfaceC663260PtB;
import X.InterfaceC663270PtC;
import X.InterfaceC663280PtD;
import X.InterfaceC665060Pw5;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.LayoutParamExtensionsKt;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.seat.GuestBattleSeatAnimTask;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.seat.SeatAnimTaskState;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.seat.layer.base.MicSeatScene;
import com.bytedance.android.live.liveinteract.view.MicSeatSponsorView;
import com.bytedance.android.livesdk.chatroom.interact.model.LinkMicPlayMode;
import com.bytedance.android.livesdk.chatroom.ui.DynamicEmojiView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public final class SeatAnimationView extends FrameLayout implements InterfaceC665060Pw5 {

    /* renamed from: t, reason: collision with root package name */
    public static final /* synthetic */ int f5841t = 0;
    public C0Q1T a;
    public View b;
    public InterfaceC663280PtD c;
    public LinkSucAnimationView d;
    public DynamicEmojiView e;
    public HSImageView f;
    public ViewGroup g;
    public ViewGroup h;
    public HSImageView i;
    public MicSeatSponsorView j;
    public HSImageView k;
    public KtvSeatAnimationView l;

    /* renamed from: m, reason: collision with root package name */
    public int f5842m;
    public int n;
    public int o;
    public int p;
    public int q;
    public int r;
    public boolean s;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SeatAnimationView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 4);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final InterfaceC663280PtD getLinkSucAnimCallback() {
        return this.c;
    }

    public final SeatAnimTaskState getTaskState() {
        C0Q1T c0q1t = this.a;
        if (c0q1t != null) {
            return c0q1t.LIZ;
        }
        return null;
    }

    public final void LIZLLL() {
        int i;
        HSImageView hSImageView;
        int i2;
        int i3;
        int i4 = this.f5842m;
        if (i4 != 0 && (i3 = this.n) != 0) {
            LJFF(i4, i3, this.d);
        }
        int i5 = this.o;
        if (i5 != 0 && (i2 = this.p) != 0) {
            LJFF(i5, i2, this.e);
            LJFF(this.o, this.p, this.i);
            LJFF(this.o, this.p, this.k);
        }
        Integer numLJI = C309430Bxq.LJI();
        if (numLJI != null && numLJI.intValue() == 24 && (hSImageView = this.i) != null) {
            hSImageView.setPadding(C1621630sBy.LIZJ(10.0f), C1621630sBy.LIZJ(10.0f), C1621630sBy.LIZJ(10.0f), 0);
        }
        int i6 = this.q;
        if (i6 != 0 && (i = this.r) != 0) {
            LJFF(i6, i, this.f);
        }
    }

    public final void setEmojiCallback(InterfaceC663270PtC emojiCallback) {
        Intrinsics.checkNotNullParameter(emojiCallback, "emojiCallback");
        DynamicEmojiView dynamicEmojiView = this.e;
        if (dynamicEmojiView != null) {
            dynamicEmojiView.setEmojiAnimCallback(emojiCallback);
        }
    }

    public final void setEnableShowKtvSeatAnimation(boolean z) {
        this.s = z;
        if (!z) {
            LIZ(new C663220Pt7(false));
        }
    }

    public final void setGuestAvatar(ImageView guestAvatar) {
        Intrinsics.checkNotNullParameter(guestAvatar, "guestAvatar");
        LinkSucAnimationView linkSucAnimationView = this.d;
        if (linkSucAnimationView != null) {
            linkSucAnimationView.setGuestAvatar(guestAvatar);
        }
    }

    public final void setGuestName(TextView guestName) {
        Intrinsics.checkNotNullParameter(guestName, "guestName");
        LinkSucAnimationView linkSucAnimationView = this.d;
        if (linkSucAnimationView != null) {
            linkSucAnimationView.setGuestName(guestName);
        }
    }

    public final void setLinkSucCallback(InterfaceC663280PtD linkSucCallback) {
        Intrinsics.checkNotNullParameter(linkSucCallback, "linkSucCallback");
        this.c = linkSucCallback;
        LinkSucAnimationView linkSucAnimationView = this.d;
        if (linkSucAnimationView != null) {
            linkSucAnimationView.setCallback(linkSucCallback);
        }
    }

    public final void setTaskChain(C667760Q1b taskChain) {
        Intrinsics.checkNotNullParameter(taskChain, "taskChain");
        C0Q1T c0q1t = this.a;
        if (c0q1t != null) {
            c0q1t.LIZIZ = taskChain;
        }
    }

    public final void LIZ(C663220Pt7 event) {
        C0Q1T c0q1t;
        Intrinsics.checkNotNullParameter(event, "event");
        if (this.s && (c0q1t = this.a) != null) {
            c0q1t.LIZJ(event);
        }
    }

    public final void setSeatAnimTaskListener(InterfaceC663260PtB listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        C0Q1T c0q1t = this.a;
        if (c0q1t != null) {
            for (AbstractC667770Q1c abstractC667770Q1cLIZ = c0q1t.LIZIZ; abstractC667770Q1cLIZ != null; abstractC667770Q1cLIZ = abstractC667770Q1cLIZ.LIZ()) {
                if (abstractC667770Q1cLIZ instanceof GuestBattleSeatAnimTask) {
                    ((GuestBattleSeatAnimTask) abstractC667770Q1cLIZ).LJFF = listener;
                }
            }
        }
    }

    @Override // X.InterfaceC665060Pw5
    public final void LJ(C307220BuH event) {
        Function0<Unit> function0;
        Intrinsics.checkNotNullParameter(event, "event");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("handleWidgetInfo taskEngine: ");
        sb.append(this.a);
        ALogger.i("TAG", StringBuilderCache.release(sb));
        C0Q1T c0q1t = this.a;
        if (c0q1t != null) {
            c0q1t.LIZJ(event);
            return;
        }
        if (!(event instanceof C665310PwU)) {
            return;
        }
        C665310PwU c665310PwU = (C665310PwU) event;
        if (!c665310PwU.LJIIIIZZ || (function0 = c665310PwU.LJI) == null) {
            return;
        }
        function0.invoke();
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
                CatcherTrace.reportThrowable(e, "c.b.a.l.liv1.ch.ch.ui.SeatAnimationView", "com_bytedance_android_live_liveinteract_chatroom_chatroom_ui_SeatAnimationView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public SeatAnimationView(Context context, AttributeSet attributeSet, int i) {
        attributeSet = (i & 2) != 0 ? null : attributeSet;
        Intrinsics.checkNotNullParameter(context, "context");
        super(context, attributeSet, 0);
        this.s = true;
    }

    public static void LJFF(int i, int i2, View view) {
        if (view != null) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.width = i;
            }
            ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
            if (layoutParams2 != null) {
                layoutParams2.height = i2;
            }
        }
    }

    public static int LIZJ(int i, MicSeatScene micSeatScene, boolean z, List list) {
        if (i != 4) {
            if (i != 5) {
                if (i != 8) {
                    if (i != 9) {
                        if (i != 12) {
                            return R.layout.__res_0x7f0d42db;
                        }
                        if (LinkMicPlayMode.haveCPositionPlayModeVideo(list)) {
                            return R.layout.__res_0x7f0d4326;
                        }
                        return R.layout.__res_0x7f0d4327;
                    }
                    return R.layout.__res_0x7f0d4277;
                }
                if (z) {
                    return R.layout.__res_0x7f0d4325;
                }
                return R.layout.__res_0x7f0d432a;
            }
            if (micSeatScene == MicSeatScene.AUDIO_LINK_HAMLET_AVATAR_C_POSITION) {
                return R.layout.__res_0x7f0d37e5;
            }
            return R.layout.__res_0x7f0d4223;
        }
        return R.layout.__res_0x7f0d41ff;
    }

    public final void LIZIZ(int i, MicSeatScene micSeatScene, boolean z, boolean z2, List list, int i2, int i3) {
        ViewGroup viewGroup;
        FrameLayout.LayoutParams layoutParams;
        LinkSucAnimationView linkSucAnimationView;
        DynamicEmojiView dynamicEmojiView;
        HSImageView hSImageView;
        HSImageView hSImageView2;
        MicSeatSponsorView micSeatSponsorView;
        HSImageView hSImageView3;
        KtvSeatAnimationView ktvSeatAnimationView;
        float fDip2Px;
        int i4;
        Intrinsics.checkNotNullParameter(micSeatScene, "micSeatScene");
        View viewInflate = FrameLayout.inflate(getContext(), R.layout.__res_0x7f0d42a1, this);
        this.b = viewInflate;
        ViewGroup viewGroup2 = null;
        if (viewInflate != null) {
            viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id._0_j_res_0x7f0ab15f);
        } else {
            viewGroup = null;
        }
        this.g = viewGroup;
        Integer numLJI = C309430Bxq.LJI();
        if (numLJI != null && numLJI.intValue() == 24) {
            ViewGroup viewGroup3 = this.g;
            if (viewGroup3 != null) {
                LayoutParamExtensionsKt.LJIIIZ(viewGroup3, 17);
            }
        } else {
            ViewGroup viewGroup4 = this.g;
            if (viewGroup4 != null) {
                LayoutParamExtensionsKt.LJIIIZ(viewGroup4, 1);
            }
        }
        ViewGroup viewGroup5 = this.g;
        if (viewGroup5 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroup5);
        }
        int dimensionPixelSize = -1;
        if (i2 > 0 && i3 > 0) {
            layoutParams = new FrameLayout.LayoutParams(i2, i3);
        } else {
            layoutParams = new FrameLayout.LayoutParams(-1, -1);
        }
        ViewGroup viewGroup6 = this.g;
        if (viewGroup6 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewGroup6, layoutParams);
        }
        View viewInflate2 = FrameLayout.inflate(getContext(), LIZJ(i, micSeatScene, z2, list), this.g);
        Integer numLJI2 = C309430Bxq.LJI();
        if (numLJI2 != null && numLJI2.intValue() == 24) {
            ViewGroup.LayoutParams layoutParams2 = viewInflate2.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams2, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
            ((FrameLayout.LayoutParams) layoutParams2).gravity = 17;
        } else {
            ViewGroup.LayoutParams layoutParams3 = viewInflate2.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams3, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
            ((FrameLayout.LayoutParams) layoutParams3).gravity = 1;
        }
        ViewGroup viewGroup7 = this.g;
        if (viewGroup7 != null) {
            linkSucAnimationView = (LinkSucAnimationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup7, R.id.oww);
        } else {
            linkSucAnimationView = null;
        }
        this.d = linkSucAnimationView;
        ViewGroup viewGroup8 = this.g;
        if (viewGroup8 != null) {
            dynamicEmojiView = (DynamicEmojiView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup8, R.id.gqo);
        } else {
            dynamicEmojiView = null;
        }
        this.e = dynamicEmojiView;
        ViewGroup viewGroup9 = this.g;
        if (viewGroup9 != null) {
            hSImageView = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup9, R.id.hl6);
        } else {
            hSImageView = null;
        }
        this.f = hSImageView;
        ViewGroup viewGroup10 = this.g;
        if (viewGroup10 != null) {
            hSImageView2 = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup10, R.id.ka7);
        } else {
            hSImageView2 = null;
        }
        this.i = hSImageView2;
        ViewGroup viewGroup11 = this.g;
        if (viewGroup11 != null) {
            micSeatSponsorView = (MicSeatSponsorView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup11, R.id.pl6);
        } else {
            micSeatSponsorView = null;
        }
        this.j = micSeatSponsorView;
        ViewGroup viewGroup12 = this.g;
        if (viewGroup12 != null) {
            hSImageView3 = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup12, R.id._0gr_res_0x7f0aac74);
        } else {
            hSImageView3 = null;
        }
        this.k = hSImageView3;
        ViewGroup viewGroup13 = this.g;
        if (viewGroup13 != null) {
            ktvSeatAnimationView = (KtvSeatAnimationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup13, R.id.n3g);
        } else {
            ktvSeatAnimationView = null;
        }
        this.l = ktvSeatAnimationView;
        LIZLLL();
        if (i != 5) {
            i4 = 0;
            if (i == 9) {
                dimensionPixelSize = (int) UIUtils.dip2Px(getContext(), 52.0f);
            }
        } else {
            if (z) {
                dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.__res_0x7f070e00);
                fDip2Px = UIUtils.dip2Px(getContext(), 2.0f);
            } else {
                dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.__res_0x7f070dfd);
                fDip2Px = UIUtils.dip2Px(getContext(), -4.0f);
            }
            i4 = (int) fDip2Px;
        }
        FrameLayout.LayoutParams layoutParams4 = new FrameLayout.LayoutParams(dimensionPixelSize, dimensionPixelSize);
        layoutParams4.gravity = 17;
        if (i4 != 0) {
            layoutParams4.topMargin = i4;
        }
        View view = this.b;
        if (view != null) {
            viewGroup2 = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._0_e_res_0x7f0ab15a);
        }
        this.h = viewGroup2;
        C0Q1T c0q1t = new C0Q1T();
        this.a = c0q1t;
        Intrinsics.checkNotNull(c0q1t);
        c0q1t.LIZIZ(this.i, this.j, this.k, this.d, this.e, this.f, this.l);
    }
}
