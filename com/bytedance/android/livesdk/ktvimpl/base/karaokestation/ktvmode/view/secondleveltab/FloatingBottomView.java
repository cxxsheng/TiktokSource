package com.bytedance.android.livesdk.ktvimpl.base.karaokestation.ktvmode.view.secondleveltab;

import X.C05F3;
import X.C0C07;
import X.C0C7H;
import X.C0PV9;
import X.C0PWP;
import X.C0Q6W;
import X.C0XNL;
import X.C1621630sBy;
import X.C313670CBe;
import X.C651880Pap;
import X.InterfaceC655010Pfs;
import Y.ACListenerS28S0200000_15;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.core.utils.ImageLoader;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.ktv.common.ordersong.theme.KtvOrderSongThemeManager;
import com.bytedance.android.live.ktv.common.util.KtvUtilsKt;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.utils.LiveImageUtils;
import com.bytedance.android.livesdk.ktvapi.util.KtvCommonSettingHelper;
import com.bytedance.android.livesdk.ktvimpl.base.KtvContext;
import com.bytedance.android.livesdk.ktvimpl.base.logger.KtvLoggerHelper;
import com.bytedance.android.livesdk.message.model.InteractiveSongUserInfo;
import com.bytedance.android.livesdk.message.model.KtvMusic;
import com.bytedance.android.livesdk.message.model.MusicPanel;
import com.bytedance.android.livesdk.message.model.OrderInfo;
import com.bytedance.android.livesdk.user.IMiddlewareUserCenter;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS312S0000000_15;
import kotlin.jvm.internal.AFLambdaS369S0000000_15;
import kotlin.jvm.internal.ALambdaS846S0100000_15;
import kotlin.jvm.internal.ALambdaS899S0100000_15;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes8.dex */
public final class FloatingBottomView extends FrameLayout {
    public static final /* synthetic */ int y = 0;
    public InterfaceC655010Pfs a;
    public final Lazy b;
    public final Lazy c;
    public final Lazy d;
    public final Lazy e;
    public final Lazy f;
    public final Lazy g;
    public final Lazy h;
    public final Lazy i;
    public final Lazy j;
    public final Lazy k;
    public final Lazy l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f6691m;
    public final Lazy n;
    public final Lazy o;
    public final View p;
    public final Lazy q;
    public final Lazy r;
    public final Lazy s;

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f6692t;
    public final Lazy u;
    public final Lazy v;
    public final Lazy w;
    public MusicPanel x;

    public final InterfaceC655010Pfs getBaseOrderSongViewModel() {
        return this.a;
    }

    private final View getBottomDiver() {
        return (View) this.c.getValue();
    }

    private final TextView getChangeRoomStartSong() {
        return (TextView) this.f6691m.getValue();
    }

    private final DataCenter getDataCenter() {
        return (DataCenter) this.b.getValue();
    }

    private final TextView getLinkMic() {
        return (TextView) this.n.getValue();
    }

    private final TextView getMusicAuthor() {
        return (TextView) this.h.getValue();
    }

    private final HSImageView getMusicCover() {
        return (HSImageView) this.e.getValue();
    }

    private final TextView getMusicDuration() {
        return (TextView) this.f.getValue();
    }

    private final LinearLayout getMusicInfoLl() {
        return (LinearLayout) this.w.getValue();
    }

    private final TextView getMusicName() {
        return (TextView) this.g.getValue();
    }

    private final View getMvPreViewBtn() {
        return (View) this.l.getValue();
    }

    private final View getRemove() {
        return (View) this.o.getValue();
    }

    private final HSImageView getRtChorusArrowIv() {
        return (HSImageView) this.v.getValue();
    }

    private final HSImageView getRtChorusAvatar1Iv() {
        return (HSImageView) this.s.getValue();
    }

    private final HSImageView getRtChorusAvatar2Iv() {
        return (HSImageView) this.f6692t.getValue();
    }

    private final FrameLayout getRtChorusAvatarFl() {
        return (FrameLayout) this.r.getValue();
    }

    private final TextView getRtChorusJoinTv() {
        return (TextView) this.u.getValue();
    }

    private final HSImageView getRtChorusLiveIv() {
        return (HSImageView) this.q.getValue();
    }

    private final TextView getSequenceNum() {
        return (TextView) this.d.getValue();
    }

    private final View getUp() {
        return (View) this.k.getValue();
    }

    private final HSImageView getUserAvatar() {
        return (HSImageView) this.i.getValue();
    }

    private final TextView getUserName() {
        return (TextView) this.j.getValue();
    }

    public static boolean LIZJ() {
        Boolean boolIsAnchor = C313670CBe.LJ().isAnchor();
        if (boolIsAnchor != null) {
            return boolIsAnchor.booleanValue();
        }
        return false;
    }

    public final int getOnlineLinkMicCount() {
        List list;
        DataCenter dataCenter = getDataCenter();
        if (dataCenter != null && (list = (List) dataCenter.get("data_online_changed_list", (String) new ArrayList())) != null) {
            return list.size();
        }
        return 0;
    }

    public final void LIZ() {
        View remove;
        View remove2;
        TextView musicName;
        TextView changeRoomStartSong;
        TextView musicName2;
        View up = getUp();
        if ((up == null || up.getVisibility() != 0) && (remove = getRemove()) != null && remove.getVisibility() == 0) {
            TextView musicName3 = getMusicName();
            if (musicName3 != null) {
                musicName3.setMaxWidth(C1621630sBy.LJIIIIZZ(R.dimen.__res_0x7f070c44));
            }
            TextView musicAuthor = getMusicAuthor();
            if (musicAuthor != null) {
                musicAuthor.setMaxWidth(C1621630sBy.LJIIIIZZ(R.dimen.__res_0x7f070c42));
            }
        }
        View up2 = getUp();
        if ((up2 == null || up2.getVisibility() != 0) && (((remove2 = getRemove()) == null || remove2.getVisibility() != 0) && (musicName = getMusicName()) != null)) {
            musicName.setMaxWidth(C1621630sBy.LJIIIIZZ(R.dimen.__res_0x7f070c41));
        }
        TextView linkMic = getLinkMic();
        if (((linkMic != null && linkMic.getVisibility() == 0) || ((changeRoomStartSong = getChangeRoomStartSong()) != null && changeRoomStartSong.getVisibility() == 0)) && (musicName2 = getMusicName()) != null) {
            musicName2.setMaxWidth(C1621630sBy.LJIIIIZZ(R.dimen.__res_0x7f070c43));
        }
    }

    public final void setBaseOrderSongViewModel(InterfaceC655010Pfs interfaceC655010Pfs) {
        this.a = interfaceC655010Pfs;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static String LJ(boolean z) {
        if (z) {
            return "anchor";
        }
        if (KtvUtilsKt.LJIIIZ()) {
            return "administrator";
        }
        Integer num = (Integer) C0C7H.LJIIJ().LIZIZ;
        if (num != null && num.intValue() == 2) {
            return "guest";
        }
        return "user";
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
                CatcherTrace.reportThrowable(e, "c.b.a.li.ktv.ba.ka.ktvmode.v.secondleveltab.FloatingBottomView", "com_bytedance_android_livesdk_ktvimpl_base_karaokestation_ktvmode_view_secondleveltab_FloatingBottomView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LIZLLL(int i) {
        boolean z;
        Integer num;
        if (!LIZJ() && !((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().isAdmin()) {
            z = true;
        } else {
            z = false;
        }
        if (!z || i <= 3 || (((num = (Integer) C0C7H.LJIIJ().LIZIZ) != null && num.intValue() == 2) || !C0Q6W.LJ().ktvSupportFastMatch())) {
            TextView changeRoomStartSong = getChangeRoomStartSong();
            if (changeRoomStartSong != null) {
                changeRoomStartSong.setVisibility(4);
                return;
            }
            return;
        }
        TextView changeRoomStartSong2 = getChangeRoomStartSong();
        if (changeRoomStartSong2 != null) {
            changeRoomStartSong2.setVisibility(0);
        }
        TextView changeRoomStartSong3 = getChangeRoomStartSong();
        if (changeRoomStartSong3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(changeRoomStartSong3, new View.OnClickListener() { // from class: X.0C2i
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ViewEventTracker.onViewClick(view);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view);
                    } else {
                        OperateMonitor.onClick(view, ViewOnClickListenerC311370C2i.class.getName());
                        LIZ(this, view);
                    }
                }

                public static void LIZ(ViewOnClickListenerC311370C2i viewOnClickListenerC311370C2i, View view) {
                    String simpleName;
                    viewOnClickListenerC311370C2i.getClass();
                    ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getAudioTalkService().Z();
                    KtvContext.L1.getClass();
                    if (C0PWP.LJIIIZ()) {
                        C0CC1.LJIIJJI.getClass();
                        C0CC1 c0cc1LIZ = C0CC0.LIZ();
                        if (c0cc1LIZ != null) {
                            c0cc1LIZ.tryFastMatch("song_guide");
                        }
                    } else {
                        ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getVideoTalkService().LJIILIIL();
                    }
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(viewOnClickListenerC311370C2i.toString());
                            sb.append(',');
                            if (view == null) {
                                simpleName = null;
                            } else {
                                simpleName = view.getClass().getSimpleName();
                            }
                            sb.append(simpleName);
                            sb.append(',');
                            sb.append(strLIZ);
                            C0XNL.LIZJ.LIZ(sb.toString());
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.li.ktv.ba.ka.ktvmode.v.secondleveltab.FloatingBottomView$showChangeRoomButton$1", "com_bytedance_android_livesdk_ktvimpl_base_karaokestation_ktvmode_view_secondleveltab_FloatingBottomView$showChangeRoomButton$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
        }
        ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getAudioTalkService().U();
        LIZ();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FloatingBottomView(Context context, AttributeSet attributeSet) throws Throwable {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.b = LazyKt__LazyJVMKt.lazy(AFLambdaS312S0000000_15.get$arr$(158));
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS846S0100000_15(this, 313));
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS846S0100000_15(this, 329));
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS846S0100000_15(this, 317));
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS846S0100000_15(this, 318));
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS846S0100000_15(this, 320));
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS846S0100000_15(this, 316));
        this.i = LazyKt__LazyJVMKt.lazy(new ALambdaS846S0100000_15(this, 331));
        this.j = LazyKt__LazyJVMKt.lazy(new ALambdaS846S0100000_15(this, 332));
        this.k = LazyKt__LazyJVMKt.lazy(new ALambdaS846S0100000_15(this, 330));
        this.l = LazyKt__LazyJVMKt.lazy(new ALambdaS846S0100000_15(this, 321));
        this.f6691m = LazyKt__LazyJVMKt.lazy(new ALambdaS846S0100000_15(this, 314));
        this.n = LazyKt__LazyJVMKt.lazy(new ALambdaS846S0100000_15(this, 315));
        this.o = LazyKt__LazyJVMKt.lazy(new ALambdaS846S0100000_15(this, 322));
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.wk9);
        this.p = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.q = LazyKt__LazyJVMKt.lazy(new ALambdaS846S0100000_15(this, 328));
        this.r = LazyKt__LazyJVMKt.lazy(new ALambdaS846S0100000_15(this, 326));
        this.s = LazyKt__LazyJVMKt.lazy(new ALambdaS846S0100000_15(this, 324));
        this.f6692t = LazyKt__LazyJVMKt.lazy(new ALambdaS846S0100000_15(this, 325));
        this.u = LazyKt__LazyJVMKt.lazy(new ALambdaS846S0100000_15(this, 327));
        this.v = LazyKt__LazyJVMKt.lazy(new ALambdaS846S0100000_15(this, 323));
        this.w = LazyKt__LazyJVMKt.lazy(new ALambdaS846S0100000_15(this, 319));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d3d9b, this, true);
        KtvOrderSongThemeManager.LIZIZ(300, this);
        View bottomDiver = getBottomDiver();
        if (bottomDiver != null) {
            bottomDiver.setVisibility(0);
        }
        TextView sequenceNum = getSequenceNum();
        if (sequenceNum != null) {
            KtvOrderSongThemeManager.LIZLLL(KtvOrderSongThemeManager.LIZ, sequenceNum);
        }
        TextView musicName = getMusicName();
        if (musicName != null) {
            KtvOrderSongThemeManager.LIZLLL(10, musicName);
        }
        TextView userName = getUserName();
        if (userName != null) {
            KtvOrderSongThemeManager.LIZLLL(KtvOrderSongThemeManager.LIZ, userName);
        }
        View mvPreViewBtn = getMvPreViewBtn();
        if (mvPreViewBtn != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(mvPreViewBtn, C05F3.LIZ(500L, new ALambdaS899S0100000_15(this, 448)));
        }
        View remove = getRemove();
        if (remove != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(remove, C05F3.LIZ(500L, new ALambdaS899S0100000_15(this, 449)));
        }
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, C05F3.LIZ(500L, AFLambdaS369S0000000_15.get$arr$(173)));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LIZIZ(final MusicPanel music, boolean z, int i) {
        boolean z2;
        String strValueOf;
        View mvPreViewBtn;
        IMiddlewareUserCenter iMiddlewareUserCenterUser;
        String currentUserIdStr;
        String nickNameFlex;
        InteractiveSongUserInfo interactiveSongUserInfo;
        IImageModel avatarThumbFlex;
        InteractiveSongUserInfo interactiveSongUserInfo2;
        Intrinsics.checkNotNullParameter(music, "music");
        this.x = music;
        ImageLoader.LJIIJ(getMusicCover(), music.getMusic().getCoverUrl());
        String strLJIJJ = music.getMusic().LJIJJ();
        String str = "";
        if (strLJIJJ == null) {
            strLJIJJ = "";
        }
        TextView musicName = getMusicName();
        if (musicName != null) {
            musicName.setText(StringsKt__StringsKt.trimStart((CharSequence) strLJIJJ).toString());
        }
        String strLJIIJ = music.getMusic().LJIIJ();
        if (strLJIIJ == null) {
            strLJIIJ = "";
        }
        TextView musicAuthor = getMusicAuthor();
        int i2 = 0;
        if (musicAuthor != null) {
            musicAuthor.setText(C1621630sBy.LJJIIJ(R.string.__res_0x7f119ed0, StringsKt__StringsKt.trimStart((CharSequence) strLJIIJ).toString()));
        }
        HSImageView userAvatar = getUserAvatar();
        if (userAvatar != null) {
            OrderInfo orderInfoLJJ = music.getMusic().LJJ();
            if (orderInfoLJJ != null && (interactiveSongUserInfo2 = orderInfoLJJ.topUser) != null) {
                avatarThumbFlex = interactiveSongUserInfo2.getAvatarThumbFlex();
            } else {
                avatarThumbFlex = null;
            }
            LiveImageUtils.LJJ(userAvatar, avatarThumbFlex, userAvatar.getWidth(), userAvatar.getHeight(), R.drawable.__res_0x7f086c48);
        }
        TextView userName = getUserName();
        if (userName != null) {
            OrderInfo orderInfoLJJ2 = music.getMusic().LJJ();
            if (orderInfoLJJ2 != null && (interactiveSongUserInfo = orderInfoLJJ2.topUser) != null) {
                nickNameFlex = interactiveSongUserInfo.getNickNameFlex();
            } else {
                nickNameFlex = null;
            }
            userName.setText(nickNameFlex);
        }
        final boolean zLIZJ = LIZJ();
        Integer num = (Integer) C0C7H.LJIIJ().LIZIZ;
        if (num != null && num.intValue() == 2) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (i == -1) {
            strValueOf = C1621630sBy.LJJIII(R.string.__res_0x7f119edb);
        } else {
            strValueOf = String.valueOf(i + 1);
        }
        C0PV9.LIZ.getClass();
        if (C0PV9.LJIIIIZZ()) {
            TextView sequenceNum = getSequenceNum();
            if (sequenceNum != null) {
                C651880Pap.LIZ(sequenceNum);
            }
        } else {
            TextView sequenceNum2 = getSequenceNum();
            if (sequenceNum2 != null) {
                sequenceNum2.setText(strValueOf);
            }
            TextView sequenceNum3 = getSequenceNum();
            if (sequenceNum3 != null) {
                sequenceNum3.setVisibility(0);
            }
        }
        if (!KtvUtilsKt.LJIIIZ() && !zLIZJ) {
            View up = getUp();
            if (up != null) {
                C651880Pap.LIZ(up);
            }
            TextView linkMic = getLinkMic();
            if (linkMic != null) {
                C651880Pap.LIZ(linkMic);
            }
        } else if (!z2) {
            View up2 = getUp();
            if (up2 != null) {
                C651880Pap.LIZ(up2);
            }
            if (C0C07.LLFFF.LIZ().booleanValue()) {
                TextView linkMic2 = getLinkMic();
                if (linkMic2 != null) {
                    linkMic2.setVisibility(0);
                }
                TextView linkMic3 = getLinkMic();
                if (linkMic3 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(linkMic3, new ACListenerS28S0200000_15(this, music, 3));
                }
            } else {
                TextView linkMic4 = getLinkMic();
                if (linkMic4 != null) {
                    C651880Pap.LIZ(linkMic4);
                }
            }
        } else if (z) {
            TextView linkMic5 = getLinkMic();
            if (linkMic5 != null) {
                C651880Pap.LIZ(linkMic5);
            }
            View up3 = getUp();
            if (up3 != null) {
                up3.setVisibility(0);
            }
            View up4 = getUp();
            if (up4 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(up4, new View.OnClickListener() { // from class: X.0PRi
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        ViewEventTracker.onViewClick(view);
                        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                            LIZ(this, view);
                        } else {
                            OperateMonitor.onClick(view, ViewOnClickListenerC649110PRi.class.getName());
                            LIZ(this, view);
                        }
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    public static void LIZ(ViewOnClickListenerC649110PRi viewOnClickListenerC649110PRi, View view) {
                        String str2;
                        String idString;
                        String simpleName;
                        InteractiveSongUserInfo interactiveSongUserInfo3;
                        InterfaceC655010Pfs baseOrderSongViewModel = viewOnClickListenerC649110PRi.a.getBaseOrderSongViewModel();
                        if (baseOrderSongViewModel != null) {
                            baseOrderSongViewModel.AR(music);
                        }
                        if (zLIZJ) {
                            str2 = "anchor";
                        } else {
                            Integer num2 = (Integer) C0C7H.LJIIJ().LIZIZ;
                            if (num2 != null && num2.intValue() == 0) {
                                str2 = "user";
                            } else {
                                str2 = "guest";
                            }
                        }
                        String strLJIJJ2 = music.getMusic().LJIJJ();
                        if (strLJIJJ2 == null) {
                            strLJIJJ2 = "";
                        }
                        long jLJIILIIL = music.getMusic().LJIILIIL();
                        OrderInfo orderInfoLJJ3 = music.getMusic().LJJ();
                        if (orderInfoLJJ3 == null || (interactiveSongUserInfo3 = orderInfoLJJ3.topUser) == null || (idString = interactiveSongUserInfo3.getIdString()) == null) {
                            idString = "";
                        }
                        String strLIZIZ = music.getMusic().LIZIZ();
                        if (strLIZIZ == null) {
                            strLIZIZ = "";
                        }
                        String artistIdsString = music.getArtistIdsString();
                        String strLJIIJ2 = music.getMusic().LJIIJ();
                        if (strLJIIJ2 == null) {
                            strLJIIJ2 = "";
                        }
                        KtvLoggerHelper.LJJJJLL("sticky", strLJIJJ2, jLJIILIIL, idString, str2, strLIZIZ, artistIdsString, strLJIIJ2, Intrinsics.areEqual(music.isFromPlayAll(), Boolean.TRUE), null, music);
                        try {
                            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                String strLIZ = v2.LIZ();
                                StringBuilder sb = new StringBuilder();
                                sb.append(System.currentTimeMillis());
                                sb.append(",2,");
                                sb.append(viewOnClickListenerC649110PRi.toString());
                                sb.append(',');
                                if (view == null) {
                                    simpleName = null;
                                } else {
                                    simpleName = view.getClass().getSimpleName();
                                }
                                sb.append(simpleName);
                                sb.append(',');
                                sb.append(strLIZ);
                                C0XNL.LIZJ.LIZ(sb.toString());
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.b.a.li.ktv.ba.ka.ktvmode.v.secondleveltab.FloatingBottomView$showPinButton$1", "com_bytedance_android_livesdk_ktvimpl_base_karaokestation_ktvmode_view_secondleveltab_FloatingBottomView$showPinButton$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                        }
                    }
                });
            }
        } else {
            TextView linkMic6 = getLinkMic();
            if (linkMic6 != null) {
                C651880Pap.LIZ(linkMic6);
            }
            View up5 = getUp();
            if (up5 != null) {
                C651880Pap.LIZ(up5);
            }
        }
        LIZ();
        Lazy lazy = KtvCommonSettingHelper.LIZ;
        if (KtvCommonSettingHelper.LIZ(null)) {
            KtvContext.L1.getClass();
            if (C0PWP.LJIIIZ() && !C0PWP.LJIIIIZZ() && (mvPreViewBtn = getMvPreViewBtn()) != null) {
                KtvMusic music2 = music.getMusic();
                IMiddlewareUserService iMiddlewareUserService = (IMiddlewareUserService) ServiceManager.getService(IMiddlewareUserService.class);
                if (iMiddlewareUserService != null && (iMiddlewareUserCenterUser = iMiddlewareUserService.user()) != null && (currentUserIdStr = iMiddlewareUserCenterUser.getCurrentUserIdStr()) != null) {
                    str = currentUserIdStr;
                }
                if (!music2.LJJIJL(str)) {
                    i2 = 8;
                }
                mvPreViewBtn.setVisibility(i2);
            }
        }
        View view = this.p;
        if (view != null) {
            UtilityKotlinExtentionsKt.LJIJI(view);
        }
        LinearLayout musicInfoLl = getMusicInfoLl();
        if (musicInfoLl != null) {
            musicInfoLl.setDividerDrawable(C1621630sBy.LJIIJJI(R.drawable.__res_0x7f0863b8));
        }
        UIUtils.updateLayout(getMusicCover(), C1621630sBy.LIZJ(52.0f), C1621630sBy.LIZJ(52.0f));
        UIUtils.updateLayout(getMusicDuration(), C1621630sBy.LIZJ(52.0f), -3);
    }
}
