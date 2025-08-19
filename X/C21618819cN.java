package X;

import Y.ACListenerS6S0300000_4;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.toast.DuxToastV2;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.base.utils.NetworkStateManager;
import com.ss.android.ugc.aweme.dsp.luna.MusicCardExtensionDialogContext;
import com.ss.android.ugc.aweme.feed.controller.FeedPlayerWrapperV3;
import com.ss.android.ugc.aweme.feed.ui.shareim.layout.MaxHeightRecyclerView;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.service.IIMService;
import com.ss.android.ugc.aweme.im.service.model.ChatRoomEnterType;
import com.ss.android.ugc.aweme.im.service.model.EnterChatParamsV2;
import com.ss.android.ugc.aweme.im.service.service.IExternalConversationService;
import com.ss.android.ugc.aweme.metrics.FollowUserEvent;
import com.ss.android.ugc.aweme.miniluna.idl.artist.NetArtistLink;
import com.ss.android.ugc.aweme.miniluna.idl.artist.NetMyArtistState;
import com.ss.android.ugc.aweme.miniluna.idl.base.FollowStatus;
import com.ss.android.ugc.aweme.miniluna.idl.base.UrlInfo;
import com.ss.android.ugc.aweme.miniluna.idl.user.UserBrief;
import com.ss.android.ugc.aweme.miniluna.util.image.ImageTemplateType;
import defpackage.v2;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.19cN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21618819cN extends FrameLayout implements C08OY {
    public static final C21618919cO d = new C21618919cO();
    public List<NetArtistLink> a;
    public MusicCardExtensionDialogContext b;
    public final C2195931AqC c;

    public final List<NetArtistLink> getDataList() {
        return this.a;
    }

    public final MusicCardExtensionDialogContext getDialogContext() {
        return this.b;
    }

    public final void setDialogContext(MusicCardExtensionDialogContext musicCardExtensionDialogContext) {
        this.b = musicCardExtensionDialogContext;
    }

    public final void setDataList(List<NetArtistLink> list) {
        this.a = list;
        notifyDataSetChanged();
    }

    @Override // X.C08OY
    public final void LIZJ(NetArtistLink artist) {
        String str;
        Intrinsics.checkNotNullParameter(artist, "artist");
        C21618919cO c21618919cO = d;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        MusicCardExtensionDialogContext musicCardExtensionDialogContext = this.b;
        if (musicCardExtensionDialogContext == null || (str = musicCardExtensionDialogContext.b) == null) {
            str = "homepage_hot";
        }
        c21618919cO.getClass();
        C21618919cO.LIZ(artist, context, str);
    }

    public final UserBrief LJ(NetArtistLink netArtistLink) {
        UserBrief userInfo = netArtistLink.getUserInfo();
        if (userInfo == null) {
            DuxToastV2 duxToastV2 = DuxToastV2.INSTANCE;
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            DuxToastV2.makeShowSystemToast$default(duxToastV2, context, C1900440zRf.LJFF(R.string.__res_0x7f115f99), null, null, 0, false, null, false, 252, null);
            return null;
        }
        return userInfo;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mus4.al.artistpanel.MultiArtistView", "com_ss_android_ugc_aweme_musiccard_album_artistpanel_MultiArtistView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [X.1AqC, androidx.recyclerview.widget.RecyclerView$Adapter] */
    public C21618819cN(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        ?? r3 = new RecyclerView.Adapter<C2195941AqD>() { // from class: X.1AqC
            @Override // androidx.recyclerview.widget.RecyclerView.Adapter
            public final int getItemCount() {
                List<NetArtistLink> dataList = this.a.getDataList();
                if (dataList != null) {
                    return dataList.size();
                }
                return 0;
            }

            @Override // androidx.recyclerview.widget.RecyclerView.Adapter
            public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
                Intrinsics.checkNotNullParameter(parent, "parent");
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d1ef3, parent, false);
                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                return new C2195941AqD(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this.a);
            }

            @Override // androidx.recyclerview.widget.RecyclerView.Adapter
            public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
                NetArtistLink netArtistLink;
                boolean z;
                float f;
                UrlInfo urlAvatar;
                C2195941AqD holder = (C2195941AqD) viewHolder;
                Intrinsics.checkNotNullParameter(holder, "holder");
                List<NetArtistLink> dataList = this.a.getDataList();
                if (dataList != null && (netArtistLink = (NetArtistLink) CollectionsKt___CollectionsKt.getOrNull(dataList, i)) != null) {
                    holder.getClass();
                    RemoteImageView remoteImageView = holder.b;
                    if (remoteImageView != null) {
                        int iLIZLLL = C1900440zRf.LIZLLL(R.dimen.__res_0x7f07085a);
                        AbstractC2195881Aq7 abstractC2195881Aq7 = new AbstractC2195881Aq7(iLIZLLL, iLIZLLL) { // from class: X.1AqB
                        };
                        ImageTemplateType type = ImageTemplateType.CROP_CENTER;
                        Intrinsics.checkNotNullParameter(type, "type");
                        C2370031HjK c2370031HjK = new C2370031HjK(abstractC2195881Aq7, type);
                        UserBrief userInfo = netArtistLink.getUserInfo();
                        if (userInfo == null || (urlAvatar = userInfo.getMediumAvatarUrl()) == null) {
                            urlAvatar = netArtistLink.getUrlAvatar();
                        }
                        remoteImageView.setImageURI(urlAvatar.getFormatUri(c2370031HjK));
                    }
                    DuxTextView duxTextView = holder.c;
                    if (duxTextView != null) {
                        duxTextView.setText(netArtistLink.getName());
                    }
                    NetMyArtistState state = netArtistLink.getState();
                    int i2 = 0;
                    if (state != null && (state.getFollowStatus() == FollowStatus.FOLLOWING.getValue() || state.getFollowStatus() == FollowStatus.FOLLOW_EACH_OTHER.getValue())) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z) {
                        DuxTextView duxTextView2 = holder.d;
                        if (duxTextView2 != null) {
                            duxTextView2.setVisibility(0);
                        }
                        DuxTextView duxTextView3 = holder.e;
                        if (duxTextView3 != null) {
                            duxTextView3.setVisibility(8);
                        }
                    } else {
                        DuxTextView duxTextView4 = holder.d;
                        if (duxTextView4 != null) {
                            duxTextView4.setVisibility(8);
                        }
                        DuxTextView duxTextView5 = holder.e;
                        if (duxTextView5 != null) {
                            duxTextView5.setVisibility(0);
                        }
                    }
                    View view = holder.f;
                    if (view != null) {
                        if (netArtistLink.getUserInfo() != null) {
                            f = 1.0f;
                        } else {
                            f = 0.34f;
                        }
                        view.setAlpha(f);
                    }
                    View itemView = holder.itemView;
                    Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(itemView, new ACListenerS6S0300000_4(itemView, holder, netArtistLink, 3));
                    DuxTextView duxTextView6 = holder.d;
                    if (duxTextView6 != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxTextView6, new ACListenerS6S0300000_4(duxTextView6, holder, netArtistLink, 4));
                    }
                    DuxTextView duxTextView7 = holder.e;
                    if (duxTextView7 != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxTextView7, new ACListenerS6S0300000_4(duxTextView7, holder, netArtistLink, 5));
                    }
                    View view2 = holder.g;
                    if (view2 != null) {
                        if (netArtistLink.getUserInfo() != null) {
                            i2 = 8;
                        }
                        view2.setVisibility(i2);
                    }
                }
            }
        };
        this.c = r3;
        MaxHeightRecyclerView maxHeightRecyclerView = (MaxHeightRecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(View.inflate(context, R.layout.__res_0x7f0d200f, this), R.id.qme);
        if (maxHeightRecyclerView != 0) {
            maxHeightRecyclerView.setAdapter(r3);
            maxHeightRecyclerView.setLayoutManager(new LinearLayoutManager(context, 1, false));
            maxHeightRecyclerView.setItemAnimator(null);
            maxHeightRecyclerView.setMaxHeight((int) ((UIUtils.getScreenHeight(context) * 0.9f) - C1098904Bk.LIZIZ(60)));
        }
    }

    @Override // X.C08OY
    public final void LIZ(NetArtistLink artist) {
        String str;
        IExternalConversationService conversationService;
        Intrinsics.checkNotNullParameter(artist, "artist");
        UserBrief userBriefLJ = LJ(artist);
        if (userBriefLJ != null && IMProxy.get().canIm()) {
            IIMService iIMService = IMProxy.get();
            C0LKR c0lkr = new C0LKR(ChatRoomEnterType.TypeFriend.getIntValue());
            c0lkr.LIZIZ = userBriefLJ.getId();
            MusicCardExtensionDialogContext musicCardExtensionDialogContext = this.b;
            if (musicCardExtensionDialogContext == null || (str = musicCardExtensionDialogContext.b) == null) {
                str = "homepage_hot";
            }
            c0lkr.LJI = str;
            EnterChatParamsV2 enterChatParamsV2LIZ = c0lkr.LIZ();
            if (iIMService != null && (conversationService = iIMService.getConversationService()) != null) {
                conversationService.LJIILL(getContext(), enterChatParamsV2LIZ, null);
            }
        }
    }

    @Override // X.C08OY
    public final void LIZIZ(NetArtistLink artist) {
        String str;
        Intrinsics.checkNotNullParameter(artist, "artist");
        final UserBrief userBriefLJ = LJ(artist);
        if (userBriefLJ == null) {
            return;
        }
        if (!NetworkStateManager.getInstance().LIZ()) {
            DuxToastV2 duxToastV2 = DuxToastV2.INSTANCE;
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            DuxToastV2.makeShowSystemToast$default(duxToastV2, context, C1900440zRf.LJFF(R.string.__res_0x7f115736), null, null, 0, false, null, false, 252, null);
            return;
        }
        if (!AccountProxyService.userService().isLogin()) {
            String string = getContext().getString(R.string.__res_0x7f113151);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            Context context2 = getContext();
            C0VSS c0vss = new C0VSS();
            c0vss.LIZ.putString("login_title", string);
            MusicCardExtensionDialogContext musicCardExtensionDialogContext = this.b;
            String str2 = null;
            if (musicCardExtensionDialogContext != null) {
                str = musicCardExtensionDialogContext.d;
            } else {
                str = null;
            }
            c0vss.LIZ.putString("group_id", str);
            MusicCardExtensionDialogContext musicCardExtensionDialogContext2 = this.b;
            if (musicCardExtensionDialogContext2 != null) {
                str2 = musicCardExtensionDialogContext2.d;
            }
            c0vss.LIZ.putString("log_pb", C16EO.LJIJ(str2));
            AccountProxyService.showLogin(context2, "MultiArtistView", "click_follow", c0vss.LIZ, new AccountProxyService.OnLoginCallback() { // from class: X.19cQ
                @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                public final void onResultCancelled(Bundle bundle) {
                }

                @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                public final void onResultOK() {
                    this.a.LIZLLL(userBriefLJ);
                }
            });
            return;
        }
        LIZLLL(userBriefLJ);
    }

    public final void LIZLLL(UserBrief userBrief) {
        String str;
        String str2;
        String str3;
        String str4;
        FollowUserEvent followUserEvent = new FollowUserEvent();
        if (((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).getDuration() > 0) {
            followUserEvent.LIZLLL("interact_video_progress", String.valueOf((((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).getCurrentPosition() * 1.0f) / ((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).getDuration()));
        }
        MusicCardExtensionDialogContext musicCardExtensionDialogContext = this.b;
        if (musicCardExtensionDialogContext == null || (str = musicCardExtensionDialogContext.b) == null) {
            str = "homepage_hot";
        }
        followUserEvent.LIZJ = str;
        if (musicCardExtensionDialogContext == null || (str2 = musicCardExtensionDialogContext.a) == null) {
            str2 = "";
        }
        followUserEvent.LJJJJZI = str2;
        String str5 = null;
        if (musicCardExtensionDialogContext != null) {
            str3 = musicCardExtensionDialogContext.d;
        } else {
            str3 = null;
        }
        followUserEvent.LJJLIIIJJI = str3;
        C562730LvQ c562730LvQ = C1994307ko.b;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        c562730LvQ.getClass();
        followUserEvent.LJJIL = C562730LvQ.LIZ(context).getSearchId();
        Context context2 = getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        followUserEvent.LJJIZ = C562730LvQ.LIZ(context2).getVsEnterFrom();
        Context context3 = getContext();
        Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
        followUserEvent.LJJJ = C562730LvQ.LIZ(context3).getVsEntranceType();
        Context context4 = getContext();
        Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
        followUserEvent.LJJJI = C562730LvQ.LIZ(context4).getVsSessionId();
        MusicCardExtensionDialogContext musicCardExtensionDialogContext2 = this.b;
        if (musicCardExtensionDialogContext2 != null) {
            str4 = musicCardExtensionDialogContext2.d;
        } else {
            str4 = null;
        }
        followUserEvent.LJLJL = str4;
        String id = userBrief.getId();
        followUserEvent.LJJJLL = id;
        followUserEvent.LLFII = id;
        followUserEvent.post();
        InterfaceC19319110bK interfaceC19319110bKLIZJ = C19471010zp.LIZIZ.LIZJ();
        interfaceC19319110bKLIZJ.LJIIIZ(new InterfaceC19359610hr() { // from class: X.19cP
            @Override // X.InterfaceC19359610hr
            public final void onFollowSuccess(com.ss.android.ugc.aweme.profile.model.FollowStatus followStatus) {
            }

            @Override // X.InterfaceC19359610hr
            public final void onFollowFail(Exception exc) {
                if (exc != null) {
                    C819590Vyk.LJFF(this.a.getContext(), exc, R.string.__res_0x7f11316d);
                }
            }
        });
        C19358810hj c19358810hj = new C19358810hj();
        c19358810hj.LIZJ(userBrief.getId());
        c19358810hj.LIZIZ(userBrief.getSecUid());
        C19358710hi c19358710hi = c19358810hj.LIZ;
        c19358710hi.LJIJ = -1;
        c19358710hi.LIZLLL = 0;
        c19358710hi.LJ = -1;
        c19358710hi.LJFF = 0;
        c19358710hi.LIZJ = 1;
        MusicCardExtensionDialogContext musicCardExtensionDialogContext3 = this.b;
        if (musicCardExtensionDialogContext3 != null) {
            str5 = musicCardExtensionDialogContext3.d;
        }
        c19358710hi.LJII = str5;
        interfaceC19319110bKLIZJ.LJIIZILJ(c19358810hj.LIZ());
    }
}
