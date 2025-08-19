package com.bytedance.android.livesdk.interactivity.medialink.ui;

import X.AbstractC20956016sl;
import X.C05F3;
import X.C0CPA;
import X.C0CPB;
import X.C0XNL;
import X.C1621630sBy;
import X.C1684106bs;
import X.C17I5;
import X.C17I8;
import X.C17IV;
import X.C17J6;
import X.C17JB;
import X.C17LI;
import X.C17LJ;
import X.C20933116p4;
import X.C20951216rz;
import X.C20991116yQ;
import X.C21044317Gs;
import X.C21044717Gw;
import X.C21047817Ib;
import X.C21049617It;
import X.C280530AsK;
import X.InterfaceC21044417Gt;
import X.InterfaceC21052517Jw;
import X.InterfaceC21056217Lh;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS55S0200000_43;
import Y.ACListenerS80S0100000_43;
import Y.AConsumerS117S0100000_30;
import Y.AFunctionS475S0100000_43;
import Y.AObjectS180S0100000_43;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.DataCenterExtensionsKt;
import com.bytedance.android.live.core.utils.ImageLoader;
import com.bytedance.android.live.core.utils.LayoutParamExtensionsKt;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.liveinteract.multianchor.model.AnchorLinkMicIdInfo;
import com.bytedance.android.live.liveinteract.multianchor.model.AnchorLinkUser;
import com.bytedance.android.live.room.IRoomService;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.utils.LiveImageUtils;
import com.bytedance.android.livesdk.interactivity.medialink.intercomment.MediaInteractCommentDataContext;
import com.bytedance.android.livesdk.interactivity.medialink.intercomment.MediaInteractCommentView;
import com.bytedance.android.livesdk.interactivity.medialink.ui.layout.MediaMultiAnchorGuestInfoCleanScreenLayout;
import com.bytedance.android.livesdk.interactivity.medialink.ui.layout.MediaMultiAnchorGuestInfoLayout;
import com.bytedance.android.livesdk.interactivity.medialink.ui.window.UILayout;
import com.bytedance.android.livesdk.interactivity.medialink.ui.window.WindowLayoutType;
import com.bytedance.android.livesdk.message.linker.utils.ModelXCastToKt;
import com.bytedance.android.livesdk.padutils.PadConfigUtils;
import com.bytedance.android.livesdk.utils.ab.CleanScreenABUtils;
import com.bytedance.android.livesdkapi.depend.live.ILiveRoomService;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.model.SeiRegion;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.ttm.player.MediaPlayer;
import com.xiaomi.mipush.sdk.Constants;
import defpackage.v2;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.LinkedHashMap;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.AFLambdaS357S0000000_5;
import kotlin.jvm.internal.AFLambdaS402S0000000_43;
import kotlin.jvm.internal.ALambdaS516S0200000_43;
import kotlin.jvm.internal.ALambdaS555S0200000_30;
import kotlin.jvm.internal.ALambdaS927S0100000_43;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes39.dex */
public final class MediaMultiAnchorWindowV2 extends FrameLayout implements C17LJ, InterfaceC21052517Jw {
    public static final /* synthetic */ int I = 0;
    public final C17J6 A;
    public final C21049617It B;
    public final MediaMultiAnchorGuestInfoLayout C;
    public final MediaMultiAnchorGuestInfoCleanScreenLayout D;
    public final C17J6 E;
    public final C17J6 F;
    public WindowLayoutType G;
    public final AObjectS180S0100000_43 H;
    public View a;
    public AnchorLinkUser b;
    public final String c;
    public Disposable d;
    public CompositeDisposable e;
    public boolean f;
    public final DataCenter g;
    public final MediaMultiAnchorPauseTipsView h;
    public final View i;
    public final HSImageView j;
    public final LinearLayout k;
    public final FrameLayout l;

    /* renamed from: m, reason: collision with root package name */
    public final LinearLayout f6634m;
    public final LinearLayout n;
    public final View o;
    public boolean p;
    public boolean q;
    public int r;
    public SeiRegion s;

    /* renamed from: t, reason: collision with root package name */
    public Integer f6635t;
    public final Room u;
    public final InterfaceC21056217Lh v;
    public int w;
    public final LinearLayout x;
    public FrameLayout y;
    public MediaInteractCommentView z;

    @Override // X.InterfaceC21052517Jw
    public View getView() {
        return this;
    }

    public final void setDebugText(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
    }

    public final AnchorLinkUser getAnchorLinkUser() {
        return this.b;
    }

    public final CompositeDisposable getCompositeDisposable() {
        return this.e;
    }

    public final FrameLayout getInterCommentContainer() {
        return this.y;
    }

    public final MediaInteractCommentView getInterCommentView() {
        return this.z;
    }

    public final String getInteractId() {
        return this.c;
    }

    public final Disposable getMDisposable() {
        return this.d;
    }

    public final boolean getMIsAnchor() {
        return this.f;
    }

    @Override // X.InterfaceC21052517Jw
    public Integer getMPosition() {
        return this.f6635t;
    }

    @Override // X.InterfaceC21052517Jw
    public SeiRegion getMSeiRegion() {
        return this.s;
    }

    private final int getAnchorInfoMarginTop() {
        return C1621630sBy.LIZJ(4.0f);
    }

    public final boolean LJ() {
        if (PadConfigUtils.LIZJ() && !this.f) {
            return true;
        }
        return false;
    }

    public final String getBackupLinkMicId() {
        AnchorLinkMicIdInfo anchorLinkMicIdInfo;
        AnchorLinkUser anchorLinkUser = this.b;
        if (anchorLinkUser != null && (anchorLinkMicIdInfo = anchorLinkUser.getAnchorLinkMicIdInfo()) != null) {
            return anchorLinkMicIdInfo.backupLinkMicId;
        }
        return null;
    }

    private final String getSelfInteractId() {
        LiveData<AbstractC20956016sl> liveDataLIZIZ;
        AbstractC20956016sl value;
        C17I8.LIZ.getClass();
        C20991116yQ c20991116yQLIZ = C17I5.LIZ();
        if (c20991116yQLIZ != null && (liveDataLIZIZ = c20991116yQLIZ.LIZIZ()) != null && (value = liveDataLIZIZ.getValue()) != null) {
            return value.LJ;
        }
        return null;
    }

    public final String getLinkMicId() {
        AnchorLinkMicIdInfo anchorLinkMicIdInfo;
        AnchorLinkUser anchorLinkUser = this.b;
        if (anchorLinkUser != null && (anchorLinkMicIdInfo = anchorLinkUser.getAnchorLinkMicIdInfo()) != null && anchorLinkMicIdInfo.useBackupStream) {
            return getBackupLinkMicId();
        }
        return this.c;
    }

    public final String getUid() {
        User user;
        AnchorLinkUser anchorLinkUser = this.b;
        if (anchorLinkUser != null && (user = anchorLinkUser.getUser()) != null) {
            return user.getIdStr();
        }
        return null;
    }

    private final int getTopConflictHeightForPad() {
        FrameLayout.LayoutParams layoutParams;
        if (!LJ()) {
            return C1621630sBy.LIZJ(16.0f);
        }
        ViewGroup.LayoutParams layoutParams2 = getLayoutParams();
        if ((layoutParams2 instanceof FrameLayout.LayoutParams) && (layoutParams = (FrameLayout.LayoutParams) layoutParams2) != null) {
            int i = layoutParams.topMargin;
            if (!this.q && i < this.v.LJIIIIZZ()) {
                return this.v.LJIIIIZZ();
            }
            return C1621630sBy.LIZJ(16.0f);
        }
        return C1621630sBy.LIZJ(16.0f);
    }

    public final String LIZJ() {
        String simpleString;
        StringBuilder sb = new StringBuilder("Window{");
        sb.append(getInteractId());
        sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
        AnchorLinkUser anchorLinkUser = this.b;
        if (anchorLinkUser != null) {
            simpleString = anchorLinkUser.toSimpleString();
        } else {
            simpleString = null;
        }
        sb.append(simpleString);
        if (this.G != WindowLayoutType.Normal) {
            sb.append(",layoutType=");
            sb.append(this.G);
        }
        sb.append("}");
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public final int getAnchorInfoMarginBottom() {
        if (LJ()) {
            return C1621630sBy.LIZJ(16.0f);
        }
        if (C21047817Ib.LIZ() == UILayout.Enlarge) {
            return C1621630sBy.LIZJ(3.0f);
        }
        return C1621630sBy.LIZJ(5.0f);
    }

    public final boolean LJFF() {
        User user;
        User user2;
        AnchorLinkUser anchorLinkUser = this.b;
        String idStr = null;
        if (anchorLinkUser != null) {
            user = anchorLinkUser.getUser();
        } else {
            user = null;
        }
        if (user == null && this.f) {
            String str = this.c;
            if (str == null || str.length() == 0 || !Intrinsics.areEqual(this.c, getSelfInteractId())) {
                return false;
            }
            return true;
        }
        AnchorLinkUser anchorLinkUser2 = this.b;
        if (anchorLinkUser2 != null && (user2 = anchorLinkUser2.getUser()) != null) {
            idStr = user2.getIdStr();
        }
        if (!Intrinsics.areEqual(idStr, this.u.getOwnerUserIdString()) || !C280530AsK.LIZIZ(this.u.getOwnerUserIdString())) {
            return false;
        }
        return true;
    }

    public final void LJI() {
        FrameLayout.LayoutParams layoutParams;
        int anchorInfoMarginBottom;
        LJIIIIZZ(this, this.C, 16.0f, true, 14);
        if (LJ()) {
            ViewGroup.LayoutParams layoutParams2 = getLayoutParams();
            if ((layoutParams2 instanceof FrameLayout.LayoutParams) && (layoutParams = (FrameLayout.LayoutParams) layoutParams2) != null) {
                int iLJIL = C1621630sBy.LJIL() - (layoutParams.height + layoutParams.topMargin);
                if (iLJIL < C1621630sBy.LIZJ(64.0f)) {
                    anchorInfoMarginBottom = C1621630sBy.LIZJ(64.0f) - iLJIL;
                } else {
                    anchorInfoMarginBottom = getAnchorInfoMarginBottom();
                }
                UIUtils.updateLayoutMargin(this.l, -3, -3, -3, anchorInfoMarginBottom);
                UIUtils.updateLayoutMargin(this.l, 0, getAnchorInfoMarginTop(), 0, anchorInfoMarginBottom);
            }
        }
        if (LJ()) {
            UIUtils.updateLayoutMargin(this.n, -3, getTopConflictHeightForPad(), -3, -3);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        MutableLiveData<Boolean> mutableLiveData;
        C17IV c17ivR5;
        super.onDetachedFromWindow();
        InterfaceC21044417Gt.X3.getClass();
        InterfaceC21044417Gt interfaceC21044417GtLIZ = C21044317Gs.LIZ();
        if (interfaceC21044417GtLIZ != null && (c17ivR5 = interfaceC21044417GtLIZ.R5()) != null) {
            c17ivR5.LJFF(this);
        }
        MediaInteractCommentDataContext.p.getClass();
        MediaInteractCommentDataContext mediaInteractCommentDataContextLIZ = C17JB.LIZ();
        if (mediaInteractCommentDataContextLIZ != null && (mutableLiveData = mediaInteractCommentDataContextLIZ.j) != null) {
            mutableLiveData.removeObserver(this.H);
        }
        Disposable disposable = this.d;
        if (disposable != null && !disposable.isDisposed()) {
            disposable.dispose();
        }
        this.e.clear();
        ((LinkedHashMap) this.B.LIZ).clear();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        String idStr;
        MutableLiveData<Boolean> mutableLiveData;
        C17IV c17ivR5;
        super.onAttachedToWindow();
        InterfaceC21044417Gt.X3.getClass();
        InterfaceC21044417Gt interfaceC21044417GtLIZ = C21044317Gs.LIZ();
        if (interfaceC21044417GtLIZ != null && (c17ivR5 = interfaceC21044417GtLIZ.R5()) != null) {
            c17ivR5.LIZIZ(this);
        }
        ((LinkedHashMap) this.B.LIZ).clear();
        this.B.LIZJ(this.C.getComponent());
        this.B.LIZJ(this.F);
        this.B.LIZJ(this.E);
        this.B.LIZJ(this.A);
        C21049617It c21049617It = this.B;
        UILayout uiLayout = C21047817Ib.LIZ();
        c21049617It.getClass();
        Intrinsics.checkNotNullParameter(uiLayout, "uiLayout");
        if (c21049617It.LJFF != uiLayout) {
            c21049617It.LJFF = uiLayout;
            c21049617It.LIZIZ();
        }
        this.B.LIZIZ();
        MediaInteractCommentDataContext.p.getClass();
        MediaInteractCommentDataContext mediaInteractCommentDataContextLIZ = C17JB.LIZ();
        if (mediaInteractCommentDataContextLIZ != null && (mutableLiveData = mediaInteractCommentDataContextLIZ.j) != null) {
            mutableLiveData.observeForever(this.H);
        }
        this.C.setUILayout(C21047817Ib.LIZ());
        AnchorLinkUser anchorLinkUser = this.b;
        if (anchorLinkUser != null) {
            User user = anchorLinkUser.getUser();
            if (user != null && (idStr = user.getIdStr()) != null && this.r == 0) {
                LJIIJ(idStr);
            }
            User user2 = anchorLinkUser.getUser();
            if (user2 != null) {
                LJII(user2);
            }
        }
    }

    public final void setAnchorLinkUser(AnchorLinkUser anchorLinkUser) {
        this.b = anchorLinkUser;
    }

    public final void setMDisposable(Disposable disposable) {
        this.d = disposable;
    }

    public final void setMIsAnchor(boolean z) {
        this.f = z;
    }

    public void setMPosition(Integer num) {
        this.f6635t = num;
    }

    public void setMSeiRegion(SeiRegion seiRegion) {
        this.s = seiRegion;
    }

    public final void setCompositeDisposable(CompositeDisposable compositeDisposable) {
        Intrinsics.checkNotNullParameter(compositeDisposable, "<set-?>");
        this.e = compositeDisposable;
    }

    public final void setCoverVisible(int i) {
        this.i.setVisibility(i);
    }

    public final void setInterCommentContainer(FrameLayout frameLayout) {
        Intrinsics.checkNotNullParameter(frameLayout, "<set-?>");
        this.y = frameLayout;
    }

    public final void setInterCommentView(MediaInteractCommentView mediaInteractCommentView) {
        Intrinsics.checkNotNullParameter(mediaInteractCommentView, "<set-?>");
        this.z = mediaInteractCommentView;
    }

    public final void setTotalWindowCount(int i) {
        C21049617It c21049617It = this.B;
        if (c21049617It.LIZLLL != i) {
            c21049617It.LIZLLL = i;
            c21049617It.LIZIZ();
        }
        this.C.setWindowCount(i);
        this.D.setWindowCount(i);
    }

    public final void LJIIJJI(boolean z) {
        int i;
        boolean z2;
        this.p = z;
        MediaMultiAnchorGuestInfoLayout mediaMultiAnchorGuestInfoLayout = this.C;
        if (mediaMultiAnchorGuestInfoLayout.j != z) {
            mediaMultiAnchorGuestInfoLayout.j = z;
            mediaMultiAnchorGuestInfoLayout.LIZ();
        }
        C17J6 c17j6 = this.F;
        if (c17j6 != null) {
            if (z && !LJ()) {
                z2 = true;
            } else {
                z2 = false;
            }
            c17j6.LJIIIZ(z2);
        }
        HSImageView hSImageView = this.j;
        if (z) {
            i = R.drawable.__res_0x7f086ff3;
        } else {
            i = R.drawable.__res_0x7f086ff5;
        }
        hSImageView.setImageResource(i);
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
                CatcherTrace.reportThrowable(e, "c.b.a.li.int.med2.ui.MediaMultiAnchorWindowV2", "com_bytedance_android_livesdk_interactivity_medialink_ui_MediaMultiAnchorWindowV2_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LJII(User user) {
        RxUtilKt.LIZIZ(((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().followStateChanged(user.getIdStr()).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS927S0100000_43(this, 383), MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_FILENAME), new AConsumerS117S0100000_30((Function1) AFLambdaS356S0000000_4.get$arr$(93), MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_FILENAME)), this.e);
    }

    public final void LJIIJ(String userId) {
        Intrinsics.checkNotNullParameter(userId, "userId");
        this.e.add(((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().LLILZ(userId).map(new AFunctionS475S0100000_43((Function1) AFLambdaS357S0000000_5.get$arr$(61), 50)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS927S0100000_43(this, 384), MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_FILENAME), new AConsumerS117S0100000_30((Function1) AFLambdaS356S0000000_4.get$arr$(94), MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_FILENAME)));
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x002d, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r0, r1) != false) goto L15;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIL(int r7) {
        /*
            r6 = this;
            java.lang.Class<com.bytedance.android.live.room.IRoomService> r0 = com.bytedance.android.live.room.IRoomService.class
            com.bytedance.android.live.base.IService r0 = com.bytedance.android.live.utility.ServiceManager.LJIIJ(r0)
            com.bytedance.android.livesdkapi.depend.live.ILiveRoomService r0 = (com.bytedance.android.livesdkapi.depend.live.ILiveRoomService) r0
            com.bytedance.android.livesdkapi.depend.model.live.Room r2 = r0.getCurrentRoom()
            r0 = 2
            r5 = 16
            if (r7 == r0) goto L2f
            r0 = 4
            if (r7 >= r0) goto L4b
            com.bytedance.android.live.liveinteract.multianchor.model.AnchorLinkUser r0 = r6.b
            r1 = 0
            if (r0 == 0) goto L49
            com.bytedance.android.live.base.model.user.User r0 = r0.getUser()
            if (r0 == 0) goto L49
            java.lang.String r0 = r0.getIdStr()
        L23:
            if (r2 == 0) goto L29
            java.lang.String r1 = r2.getOwnerUserIdString()
        L29:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
            if (r0 == 0) goto L4b
        L2f:
            com.bytedance.android.livesdk.interactivity.medialink.ui.MediaMultiAnchorPauseTipsView r4 = r6.h
            int r3 = com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt.LJIIJ(r5)
            r0 = 56
            int r2 = com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt.LJIIJ(r0)
            int r1 = com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt.LJIIJ(r5)
            r0 = 72
            int r0 = com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt.LJIIJ(r0)
            r4.setPadding(r3, r2, r1, r0)
            return
        L49:
            r0 = r1
            goto L23
        L4b:
            com.bytedance.android.livesdk.interactivity.medialink.ui.MediaMultiAnchorPauseTipsView r4 = r6.h
            int r3 = com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt.LJIIJ(r5)
            r0 = 13
            int r2 = com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt.LJIIJ(r0)
            int r1 = com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt.LJIIJ(r5)
            r0 = 32
            int r0 = com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt.LJIIJ(r0)
            r4.setPadding(r3, r2, r1, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.interactivity.medialink.ui.MediaMultiAnchorWindowV2.LJIIL(int):void");
    }

    public final void setFollowStatus(User user) {
        int i = 2;
        if (user.isVcdContentAuthorized() && user.isVcdRelationAuthorized()) {
            if (!user.isFollowing()) {
                i = 1;
            }
            this.r = i;
            UtilityKotlinExtentionsKt.LJJIFFI(this.C.d, !user.isFollowing());
            MediaMultiAnchorGuestInfoLayout mediaMultiAnchorGuestInfoLayout = this.C;
            ALambdaS555S0200000_30 aLambdaS555S0200000_30 = new ALambdaS555S0200000_30(this, user, 99);
            mediaMultiAnchorGuestInfoLayout.getClass();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(mediaMultiAnchorGuestInfoLayout.d, new ACListenerS40S0100000_2(aLambdaS555S0200000_30, 4685));
            LJII(user);
            return;
        }
        if (!user.isFollowing()) {
            i = 1;
        }
        this.r = i;
        UtilityKotlinExtentionsKt.LJJIFFI(this.C.d, false);
    }

    public final void setWindowLayoutType(WindowLayoutType layoutType) {
        Intrinsics.checkNotNullParameter(layoutType, "layoutType");
        if (this.G == layoutType) {
            return;
        }
        this.G = layoutType;
        C21049617It c21049617It = this.B;
        c21049617It.getClass();
        if (c21049617It.LJI != layoutType) {
            c21049617It.LJI = layoutType;
            c21049617It.LIZIZ();
        }
        this.h.setWindowLayoutType(layoutType);
        if (LJ()) {
            LJI();
            return;
        }
        WindowLayoutType windowLayoutType = this.G;
        Intrinsics.checkNotNullParameter(windowLayoutType, "<this>");
        if (windowLayoutType != WindowLayoutType.EnlargeSmall && windowLayoutType != WindowLayoutType.EnlargeBig) {
            LJIIIZ(this, this.C, 8.0f);
        } else if (this.G == WindowLayoutType.EnlargeBig) {
            LJIIIZ(this, this.C, 4.0f);
        } else {
            LJIIIIZZ(this, this.C, 0.0f, false, 31);
        }
        UIUtils.updateLayoutMargin(this.l, 0, getAnchorInfoMarginTop(), 0, getAnchorInfoMarginBottom());
    }

    public final void LIZIZ(final boolean z) {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.C, "alpha", 0.0f, 1.0f);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this.D, "alpha", 0.0f, 1.0f);
        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(this.C, "alpha", 1.0f, 0.0f);
        ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(this.D, "alpha", 1.0f, 0.0f);
        if (z) {
            objectAnimatorOfFloat3.setDuration(360L);
            objectAnimatorOfFloat3.start();
            this.e.add(Observable.timer(40L, TimeUnit.MILLISECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS516S0200000_43(this, objectAnimatorOfFloat2, 83), MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_FILENAME)));
        } else {
            objectAnimatorOfFloat4.setDuration(360L);
            objectAnimatorOfFloat4.start();
            this.e.add(Observable.timer(40L, TimeUnit.MILLISECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS516S0200000_43(this, objectAnimatorOfFloat, 84), MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_FILENAME)));
        }
        TimonTransmit.android_animation_Animator_addListener(objectAnimatorOfFloat3, new AnimatorListenerAdapter() { // from class: X.17Jb
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation, boolean z2) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                if (z) {
                    this.C.getComponent().LJIIIZ(false);
                }
            }
        });
        TimonTransmit.android_animation_Animator_addListener(objectAnimatorOfFloat4, new AnimatorListenerAdapter() { // from class: X.17Jm
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                if (!z) {
                    this.D.setVisibility(4);
                }
            }
        });
    }

    public final void LJIILJJIL(AnchorLinkUser anchorLinkUser) {
        boolean z;
        String idString;
        String ownerUserIdString;
        boolean z2;
        String idString2;
        boolean z3;
        String realNickName;
        ImageModel avatarThumb;
        String realNickName2;
        ImageModel avatarThumb2;
        String idString3;
        C21049617It c21049617It = this.B;
        if (anchorLinkUser != null) {
            z = true;
        } else {
            z = false;
        }
        if (c21049617It.LJ != z) {
            c21049617It.LJ = z;
            c21049617It.LIZIZ();
        }
        this.b = (AnchorLinkUser) ModelXCastToKt.getFlexOriginInstance(anchorLinkUser);
        if (anchorLinkUser == null) {
            return;
        }
        Room currentRoom = ((ILiveRoomService) ServiceManager.LJIIJ(IRoomService.class)).getCurrentRoom();
        User user = anchorLinkUser.getUser();
        String ownerUserIdString2 = null;
        if (user != null) {
            idString = user.getIdString();
        } else {
            idString = null;
        }
        if (currentRoom != null) {
            ownerUserIdString = currentRoom.getOwnerUserIdString();
        } else {
            ownerUserIdString = null;
        }
        if (Intrinsics.areEqual(idString, ownerUserIdString)) {
            setClickable(false);
        } else {
            setClickable(true);
            Boolean bool = (Boolean) this.g.get("DATA_IS_HIDE_INTERACTION", (String) Boolean.FALSE);
            if (bool != null && bool.booleanValue() && CleanScreenABUtils.enableOptimize(Boolean.valueOf(this.f))) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z2) {
                this.D.setVisibility(0);
            } else {
                this.D.setVisibility(4);
            }
            if (C1684106bs.LIZ()) {
                this.D.setVisibility(4);
            }
            User user2 = anchorLinkUser.getUser();
            if (user2 != null && (idString2 = user2.getIdString()) != null) {
                int i = this.r;
                if (i == 0) {
                    LJIIJ(idString2);
                } else {
                    if (i == 2) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    UtilityKotlinExtentionsKt.LJJIFFI(this.C.d, true ^ z3);
                }
            }
        }
        MediaMultiAnchorGuestInfoLayout mediaMultiAnchorGuestInfoLayout = this.C;
        TextView textView = mediaMultiAnchorGuestInfoLayout.c;
        User user3 = anchorLinkUser.getUser();
        if (user3 != null) {
            realNickName = user3.getRealNickName();
        } else {
            realNickName = null;
        }
        textView.setText(realNickName);
        HSImageView hSImageView = mediaMultiAnchorGuestInfoLayout.a;
        User user4 = anchorLinkUser.getUser();
        if (user4 != null) {
            avatarThumb = user4.getAvatarThumb();
        } else {
            avatarThumb = null;
        }
        LiveImageUtils.LJIJJLI(hSImageView, avatarThumb, R.drawable.__res_0x7f086941);
        MediaMultiAnchorGuestInfoCleanScreenLayout mediaMultiAnchorGuestInfoCleanScreenLayout = this.D;
        TextView textView2 = mediaMultiAnchorGuestInfoCleanScreenLayout.b;
        User user5 = anchorLinkUser.getUser();
        if (user5 != null) {
            realNickName2 = user5.getRealNickName();
        } else {
            realNickName2 = null;
        }
        textView2.setText(realNickName2);
        HSImageView hSImageView2 = mediaMultiAnchorGuestInfoCleanScreenLayout.a;
        User user6 = anchorLinkUser.getUser();
        if (user6 != null) {
            avatarThumb2 = user6.getAvatarThumb();
        } else {
            avatarThumb2 = null;
        }
        LiveImageUtils.LJIJJLI(hSImageView2, avatarThumb2, R.drawable.__res_0x7f086941);
        C21049617It c21049617It2 = this.B;
        User user7 = anchorLinkUser.getUser();
        if (user7 != null) {
            idString3 = user7.getIdString();
        } else {
            idString3 = null;
        }
        if (currentRoom != null) {
            ownerUserIdString2 = currentRoom.getOwnerUserIdString();
        }
        boolean zAreEqual = Intrinsics.areEqual(idString3, ownerUserIdString2);
        if (c21049617It2.LIZIZ != zAreEqual) {
            c21049617It2.LIZIZ = zAreEqual;
            c21049617It2.LIZIZ();
        }
        C21049617It c21049617It3 = this.B;
        boolean zLIZ = C1684106bs.LIZ();
        if (c21049617It3.LIZJ != zLIZ) {
            c21049617It3.LIZJ = zLIZ;
            c21049617It3.LIZIZ();
        }
        if (LJ()) {
            LJIIIIZZ(this, this.y, 16.0f, false, 30);
            if (!LJFF()) {
                MediaInteractCommentDataContext.p.getClass();
                C17LI c17liLIZIZ = C17JB.LIZIZ();
                if (c17liLIZIZ != null) {
                    c17liLIZIZ.x6();
                    return;
                }
                return;
            }
            return;
        }
        LIZLLL(this.x, this.y, 0.0f, 6.0f, 1.0f, 0.0f, true);
        if (LJFF()) {
            return;
        }
        MediaInteractCommentDataContext.p.getClass();
        C17LI c17liLIZIZ2 = C17JB.LIZIZ();
        if (c17liLIZIZ2 == null) {
            return;
        }
        c17liLIZIZ2.x6();
    }

    public final void LJIILIIL(int i, boolean z) {
        String strLJIJI;
        C20933116p4 c20933116p4LJLJLJ;
        LJIIL(i);
        if (z) {
            this.h.setVisibility(8);
            return;
        }
        if (this.f) {
            String str = this.c;
            C0CPA.LIZ.getClass();
            C0CPA c0cpaLIZ = C0CPB.LIZ();
            if (c0cpaLIZ != null && (c20933116p4LJLJLJ = c0cpaLIZ.LJLJLJ()) != null) {
                strLJIJI = c20933116p4LJLJLJ.LJIJI();
            } else {
                strLJIJI = null;
            }
            if (Intrinsics.areEqual(str, strLJIJI)) {
                return;
            }
        }
        this.h.setVisibility(0);
    }

    public static void LJIIIZ(MediaMultiAnchorWindowV2 mediaMultiAnchorWindowV2, MediaMultiAnchorGuestInfoLayout mediaMultiAnchorGuestInfoLayout, float f) {
        LIZLLL(mediaMultiAnchorWindowV2.f6634m, mediaMultiAnchorGuestInfoLayout, 0.0f, f, 0.0f, 0.0f, false);
    }

    @Override // X.InterfaceC21052517Jw
    public void onLayoutEvent(boolean z, int i, int i2) {
        if (LJ()) {
            this.q = z;
            LJI();
        }
    }

    @Override // X.C17LJ
    public final void LIZ(String uid, boolean z, C21044717Gw source) {
        String idStr;
        User user;
        Intrinsics.checkNotNullParameter(uid, "uid");
        Intrinsics.checkNotNullParameter(source, "source");
        AnchorLinkUser anchorLinkUser = this.b;
        if (anchorLinkUser != null && (user = anchorLinkUser.getUser()) != null) {
            idStr = user.getIdStr();
        } else {
            idStr = null;
        }
        if (!Intrinsics.areEqual(uid, idStr)) {
            return;
        }
        if (z) {
            this.p = true;
            this.j.setImageResource(R.drawable.__res_0x7f086ff3);
            ToastUtil.centerToast(C1621630sBy.LJJIIJ(R.string.__res_0x7f11a5fe, this.C.getNickName()));
        } else {
            this.p = false;
            this.j.setImageResource(R.drawable.__res_0x7f086ff5);
        }
        MediaMultiAnchorGuestInfoLayout mediaMultiAnchorGuestInfoLayout = this.C;
        if (mediaMultiAnchorGuestInfoLayout.j != z) {
            mediaMultiAnchorGuestInfoLayout.j = z;
            mediaMultiAnchorGuestInfoLayout.LIZ();
        }
    }

    public static void LJIIIIZZ(MediaMultiAnchorWindowV2 mediaMultiAnchorWindowV2, View view, float f, boolean z, int i) {
        boolean z2 = z;
        float f2 = f;
        if ((i & 1) != 0) {
            f2 = 0.0f;
        }
        if ((i & 16) != 0) {
            z2 = false;
        }
        LIZLLL(mediaMultiAnchorWindowV2.k, view, f2, 0.0f, 0.0f, 0.0f, z2);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int width;
        super.onLayout(z, i, i2, i3, i4);
        MediaMultiAnchorGuestInfoLayout mediaMultiAnchorGuestInfoLayout = this.C;
        if (mediaMultiAnchorGuestInfoLayout != null) {
            width = mediaMultiAnchorGuestInfoLayout.getWidth();
        } else {
            width = 0;
        }
        if (width != this.w) {
            this.C.LIZIZ();
            this.C.getComponent().LJIIIZ(true);
            this.w = width;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MediaMultiAnchorWindowV2(Context context, DataCenter dataCenter, String str, AnchorLinkUser anchorLinkUser, InterfaceC21056217Lh wm) {
        C20933116p4 c20933116p4LJLJLJ;
        ViewGroup.LayoutParams layoutParams;
        boolean zBooleanValue;
        boolean zBooleanValue2;
        String idStr;
        String ownerUserIdString;
        C20951216rz c20951216rzLJ;
        User user;
        MutableLiveData<Boolean> mutableLiveData;
        Boolean value;
        FrameLayout.LayoutParams layoutParams2;
        FrameLayout.LayoutParams layoutParams3;
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        Intrinsics.checkNotNullParameter(wm, "wm");
        this.e = new CompositeDisposable();
        this.q = true;
        this.r = 0;
        C0CPA.LIZ.getClass();
        C0CPA c0cpaLIZ = C0CPB.LIZ();
        if (c0cpaLIZ != null) {
            c20933116p4LJLJLJ = c0cpaLIZ.LJLJLJ();
        } else {
            c20933116p4LJLJLJ = null;
        }
        this.G = WindowLayoutType.Normal;
        this.H = new AObjectS180S0100000_43(this, (MediatorLiveData<Integer>) 29);
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d3c71, this);
        this.B = new C21049617It();
        this.v = wm;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id._0___res_0x7f0ab17c);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        MediaMultiAnchorGuestInfoLayout mediaMultiAnchorGuestInfoLayout = (MediaMultiAnchorGuestInfoLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.C = mediaMultiAnchorGuestInfoLayout;
        mediaMultiAnchorGuestInfoLayout.setIsPad(PadConfigUtils.LIZJ());
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id._0___res_0x7f0ab17d);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        MediaMultiAnchorGuestInfoCleanScreenLayout mediaMultiAnchorGuestInfoCleanScreenLayout = (MediaMultiAnchorGuestInfoCleanScreenLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        this.D = mediaMultiAnchorGuestInfoCleanScreenLayout;
        if (mediaMultiAnchorGuestInfoCleanScreenLayout != null) {
            layoutParams = mediaMultiAnchorGuestInfoCleanScreenLayout.getLayoutParams();
        } else {
            layoutParams = null;
        }
        if ((layoutParams instanceof FrameLayout.LayoutParams) && (layoutParams3 = (FrameLayout.LayoutParams) layoutParams) != null) {
            layoutParams3.bottomMargin = getAnchorInfoMarginBottom();
        }
        mediaMultiAnchorGuestInfoCleanScreenLayout.setIsPad(PadConfigUtils.LIZJ());
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.s5t);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        MediaMultiAnchorPauseTipsView mediaMultiAnchorPauseTipsView = (MediaMultiAnchorPauseTipsView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        this.h = mediaMultiAnchorPauseTipsView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.cover);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.i = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.j6u);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        HSImageView hSImageView = (HSImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        this.j = hSImageView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.a_x_res_0x7f0a0c61);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
        FrameLayout frameLayout = (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        this.l = frameLayout;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.b_e);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, "findViewById(...)");
        this.f6634m = (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id._0y6_res_0x7f0aaf6e);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8, "findViewById(...)");
        this.n = (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.pcm);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9, "findViewById(...)");
        this.k = (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9;
        ViewGroup.LayoutParams layoutParams4 = frameLayout.getLayoutParams();
        if ((layoutParams4 instanceof FrameLayout.LayoutParams) && (layoutParams2 = (FrameLayout.LayoutParams) layoutParams4) != null) {
            layoutParams2.bottomMargin = getAnchorInfoMarginBottom();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.stp);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10, "findViewById(...)");
        C17J6 c17j6 = new C17J6(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10, false, true, null, AFLambdaS402S0000000_43.get$arr$(168), AFLambdaS402S0000000_43.get$arr$(169), 294);
        this.E = c17j6;
        c17j6.LJIIIZ(true);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.dqn);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11, "findViewById(...)");
        this.o = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById12 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id._0yv_res_0x7f0aaf62);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById12, "findViewById(...)");
        this.x = (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById12;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById13 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.l05);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById13, "findViewById(...)");
        this.y = (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById13;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById14 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.l07);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById14, "findViewById(...)");
        this.z = (MediaInteractCommentView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById14;
        C17J6 c17j62 = new C17J6(this.y, false, false, new ALambdaS927S0100000_43(this, 382), null, null, 478);
        MediaInteractCommentDataContext.p.getClass();
        MediaInteractCommentDataContext mediaInteractCommentDataContextLIZ = C17JB.LIZ();
        if (mediaInteractCommentDataContextLIZ != null && (mutableLiveData = mediaInteractCommentDataContextLIZ.j) != null && (value = mutableLiveData.getValue()) != null) {
            zBooleanValue = value.booleanValue();
        } else {
            zBooleanValue = false;
        }
        c17j62.LJIIIZ(zBooleanValue);
        this.A = c17j62;
        C17J6 c17j63 = new C17J6(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11, true, false, null, AFLambdaS402S0000000_43.get$arr$(170), null, 432);
        this.F = c17j63;
        c17j63.LJIIIZ(!LJ());
        Room room = DataCenterExtensionsKt.room(dataCenter);
        this.u = room;
        this.b = anchorLinkUser;
        this.c = str;
        UIUtils.updateLayoutMargin(mediaMultiAnchorPauseTipsView.D1(R.id.vz6), -3, -3, -3, (int) UIUtils.dip2Px(context, 4.0f));
        mediaMultiAnchorPauseTipsView.e.setTextSize(1, 15.0f);
        mediaMultiAnchorPauseTipsView.f.setTextSize(1, 11.0f);
        Boolean bool = (Boolean) dataCenter.get("data_is_anchor");
        if (bool != null) {
            zBooleanValue2 = bool.booleanValue();
        } else {
            zBooleanValue2 = false;
        }
        this.f = zBooleanValue2;
        this.g = dataCenter;
        if (zBooleanValue2) {
            if (anchorLinkUser != null && (user = anchorLinkUser.getUser()) != null) {
                idStr = user.getIdStr();
            } else {
                idStr = null;
            }
            if (room != null) {
                ownerUserIdString = room.getOwnerUserIdString();
            } else {
                ownerUserIdString = null;
            }
            if (!Intrinsics.areEqual(idStr, ownerUserIdString)) {
                hSImageView.setImageResource(R.drawable.__res_0x7f086ff5);
                if (mediaMultiAnchorGuestInfoLayout.j) {
                    mediaMultiAnchorGuestInfoLayout.j = false;
                    mediaMultiAnchorGuestInfoLayout.LIZ();
                }
                if (c20933116p4LJLJLJ != null && (c20951216rzLJ = c20933116p4LJLJLJ.LJJIFFI().LJ(getLinkMicId())) != null && c20951216rzLJ.LIZ.LJFF) {
                    this.p = true;
                    hSImageView.setImageResource(R.drawable.__res_0x7f086ff3);
                    if (!mediaMultiAnchorGuestInfoLayout.j) {
                        mediaMultiAnchorGuestInfoLayout.j = true;
                        mediaMultiAnchorGuestInfoLayout.LIZ();
                    }
                }
            }
        }
        if (!this.f) {
            ImageLoader.LIZIZ((HSImageView) this.z.LIZ(R.id.qn2), R.drawable.__res_0x7f086d65);
        }
        if (!LJFF()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.y, C05F3.LIZ(500L, AFLambdaS402S0000000_43.get$arr$(171)));
        }
        if (LJ()) {
            int iLIZJ = C1621630sBy.LIZJ(32.0f);
            LayoutParamExtensionsKt.LJIIJ(this.y, iLIZJ);
            LayoutParamExtensionsKt.LJIILL(this.y, iLIZJ);
            LayoutParamExtensionsKt.LJIIJ(this.z, iLIZJ);
            LayoutParamExtensionsKt.LJIILL(this.z, iLIZJ);
        }
        StringBuilder sb = new StringBuilder("MultiAnchorWindow init ");
        sb.append(str);
        sb.append(' ');
        sb.append(anchorLinkUser != null ? anchorLinkUser.toSimpleString() : null);
        ALogger.e("ttlive_anchor_link_window", sb.toString());
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11, new ACListenerS80S0100000_43(this, 19));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this, new ACListenerS55S0200000_43(this, dataCenter, 1));
        if (LJ()) {
            LJI();
        }
    }

    public static void LIZLLL(LinearLayout linearLayout, View view, float f, float f2, float f3, float f4, boolean z) {
        int i;
        ViewGroup viewGroupLJIILLIIL = UtilityKotlinExtentionsKt.LJIILLIIL(view);
        if (viewGroupLJIILLIIL != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroupLJIILLIIL, view);
        }
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        int i2 = -2;
        if (layoutParams != null) {
            i = layoutParams.width;
        } else {
            i = -2;
        }
        ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
        if (layoutParams2 != null) {
            i2 = layoutParams2.height;
        }
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(i, i2);
        layoutParams3.leftMargin = C1621630sBy.LIZJ(f);
        layoutParams3.rightMargin = C1621630sBy.LIZJ(f2);
        layoutParams3.topMargin = C1621630sBy.LIZJ(f3);
        layoutParams3.bottomMargin = C1621630sBy.LIZJ(f4);
        if (z) {
            linearLayout.addView(view, 0, layoutParams3);
        } else {
            linearLayout.addView(view, layoutParams3);
        }
    }
}
