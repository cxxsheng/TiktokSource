package com.bytedance.android.live.livepkaudience.emoji;

import X.C05F2;
import X.C05F4;
import X.C0A2M;
import X.C0BVD;
import X.C0C0I;
import X.C0C7H;
import X.C0CB7;
import X.C0CN9;
import X.C0CNS;
import X.C0CON;
import X.C12M5;
import X.C1478810oTc;
import X.C1485210odw;
import X.C1621630sBy;
import X.C1637570sbg;
import X.C1906107Rw;
import X.C267220ASn;
import X.C289910BHu;
import X.C297250BeC;
import X.C945080aal;
import X.InterfaceC1485280oe3;
import X.InterfaceC1698806eF;
import X.InterfaceC2168008Up;
import X.InterfaceC316800CNf;
import Y.ACListenerS57S1200000_6;
import Y.AConsumerS94S0100000_6;
import Y.ASListenerS2S0100000_6;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.base.exception.ApiServerException;
import com.bytedance.android.live.base.model.ModelUtilsKt;
import com.bytedance.android.live.base.model.user.FollowInfo;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.utils.DataCenterExtensionsKt;
import com.bytedance.android.live.core.utils.ExceptionUtils;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.liveinteract.plantform.api.LinkApi;
import com.bytedance.android.live.liveinteract.plantform.model.LinkPlayerInfo;
import com.bytedance.android.live.liveinteract.videotalk.emoji.model.TalkRoomBaseDynamicEmoji;
import com.bytedance.android.live.liveinteract.videotalk.emoji.model.TalkRoomDynamicEmoji;
import com.bytedance.android.live.liveinteract.videotalk.emoji.model.TalkRoomEmojiListResponse;
import com.bytedance.android.live.liveinteract.videotalk.emoji.model.TalkRoomEmojiPermission;
import com.bytedance.android.live.livepkaudience.emoji.BaseInteractEmojiPanel;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.event.UserProfileEvent;
import com.bytedance.android.livesdk.chatroom.ui.RtlViewPagerShower;
import com.bytedance.android.livesdk.chatroom.ui.SSGridLayoutManager;
import com.bytedance.android.livesdk.message.linker.utils.ModelXCastToKt;
import com.bytedance.android.livesdk.message.model.ILinkMicDynamicEmojiMessage;
import com.bytedance.android.livesdk.message.model.LinkMicDynamicEmojiMessage;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.schema.interfaces.IBaseLiveActionHandler;
import com.bytedance.android.livesdk.schema.interfaces.ILiveActionHandler;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdk.user.FollowParams;
import com.bytedance.android.livesdk.user.LiveFollowExtraInfoHelper;
import com.bytedance.android.livesdk.user.LiveFollowScene;
import com.bytedance.android.livesdk.widget.LiveDialog;
import com.bytedance.android.livesdk.widget.pager.GridPagerSnapHelper;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import java.util.HashMap;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS358S0000000_6;
import kotlin.jvm.internal.ALambdaS23S0200100_6;
import kotlin.jvm.internal.ALambdaS2S0102100_6;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.ALambdaS890S0100000_6;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public abstract class BaseInteractEmojiPanel extends LinkCommonBottomDialog implements InterfaceC2168008Up, InterfaceC316800CNf, C0CNS {
    public static final C0CON Companion = new Object() { // from class: X.0CON
    };
    public static long sendInteractEmojiLastTime;
    public int currentPosition;
    public final DataCenter dataCenter;
    public C0C0I emojiListAdapter;
    public final int emojiPageColumn;
    public final int emojiPageRow;
    public final boolean isAnchor;
    public final InterfaceC1698806eF<Integer> linkStateObserver;
    public final Context mContext;
    public final int pageItemCount;
    public int pageNum;
    public C05F2 panelItemAdapter;
    public final C0CN9 presenter;
    public String requestPage;
    public final Room room;
    public String sendEmojiLimitDesc;
    public long sendEmojiLimitTime;
    public final boolean showEmoji;
    public User targetUser;
    public int totalPages;
    public final LinkPlayerInfo userInfo;

    @Override // X.InterfaceC316800CNf
    public void changeController() {
    }

    @Override // X.InterfaceC316800CNf
    public abstract /* synthetic */ void disconnect();

    public abstract int getEmojiCategories();

    @Override // com.bytedance.android.livesdk.widget.CommonBottomDialog
    public int getLayoutId() {
        return R.layout.__res_0x7f0d39ff;
    }

    public abstract List<C05F4> getPanelItems();

    public abstract boolean isTargetUserOnline();

    public String obtainTitleFore() {
        return "";
    }

    @Override // X.InterfaceC316800CNf
    public void showBeautyDialog() {
    }

    @Override // X.InterfaceC316800CNf
    public abstract /* synthetic */ void silence();

    @Override // X.InterfaceC316800CNf
    public void switchCamera(boolean z, boolean z2) {
    }

    @Override // X.InterfaceC316800CNf
    public void switchShowMode(int i, boolean z) {
    }

    @Override // X.InterfaceC316800CNf
    public abstract /* synthetic */ void unSilence();

    @Override // X.InterfaceC316800CNf
    public void dismissDialog() {
        dismiss();
    }

    public final DataCenter getDataCenter() {
        return this.dataCenter;
    }

    public final Context getMContext() {
        return this.mContext;
    }

    public final C05F2 getPanelItemAdapter() {
        return this.panelItemAdapter;
    }

    public final C0CN9 getPresenter() {
        return this.presenter;
    }

    public final String getRequestPage() {
        return this.requestPage;
    }

    public final Room getRoom() {
        return this.room;
    }

    public final boolean getShowEmoji() {
        return this.showEmoji;
    }

    public final User getTargetUser() {
        return this.targetUser;
    }

    public final LinkPlayerInfo getUserInfo() {
        return this.userInfo;
    }

    public final boolean isAnchor() {
        return this.isAnchor;
    }

    public final boolean isSilence() {
        if (this.userInfo.silenceStatus != 0) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.livesdk.widget.CommonBottomDialog, android.app.Dialog, android.view.Window.Callback
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        C0C7H.LJIIJ().LJI(this.linkStateObserver);
    }

    public String obtainTitle() {
        String realNickName;
        Object[] objArr = new Object[1];
        User user = this.targetUser;
        if (user != null) {
            realNickName = user.getRealNickName();
        } else {
            realNickName = null;
        }
        objArr[0] = realNickName;
        String strLJJIIJ = C1621630sBy.LJJIIJ(R.string.__res_0x7f11b0c1, objArr);
        Intrinsics.checkNotNullExpressionValue(strLJJIIJ, "getString(...)");
        return strLJJIIJ;
    }

    @Override // com.bytedance.android.livesdk.widget.CommonBottomDialog, com.bytedance.android.livesdk.widget.LiveBottomSheetDialog, android.app.Dialog, android.view.Window.Callback
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        C0C7H.LJIIJ().LJIIIZ(this.linkStateObserver);
        this.presenter.detachView();
    }

    private final void attachSnapHelper() {
        GridPagerSnapHelper gridPagerSnapHelper = new GridPagerSnapHelper() { // from class: X.0CNa
            @Override // com.bytedance.android.livesdk.widget.pager.GridPagerSnapHelper, com.bytedance.android.livesdk.widget.pager.SnapHelper
            public final View findSnapView(RecyclerView.LayoutManager layoutManager) {
                int position;
                View viewFindSnapView = super.findSnapView(layoutManager);
                if (viewFindSnapView == null) {
                    return null;
                }
                BaseInteractEmojiPanel baseInteractEmojiPanel = this.LJIIIIZZ;
                if (layoutManager != null) {
                    position = layoutManager.getPosition(viewFindSnapView);
                } else {
                    position = 0;
                }
                baseInteractEmojiPanel.currentPosition = position;
                BaseInteractEmojiPanel baseInteractEmojiPanel2 = this.LJIIIIZZ;
                baseInteractEmojiPanel2.updatePage(baseInteractEmojiPanel2.currentPosition);
                return viewFindSnapView;
            }

            @Override // com.bytedance.android.livesdk.widget.pager.GridPagerSnapHelper, com.bytedance.android.livesdk.widget.pager.SnapHelper
            public final int findTargetSnapPosition(RecyclerView.LayoutManager layoutManager, int i, int i2) {
                this.LJIIIIZZ.currentPosition = super.findTargetSnapPosition(layoutManager, i, i2);
                BaseInteractEmojiPanel baseInteractEmojiPanel = this.LJIIIIZZ;
                baseInteractEmojiPanel.updatePage(baseInteractEmojiPanel.currentPosition);
                return this.LJIIIIZZ.currentPosition;
            }
        };
        gridPagerSnapHelper.setRow(this.emojiPageRow);
        gridPagerSnapHelper.setColumn(this.emojiPageColumn);
        gridPagerSnapHelper.attachToRecyclerView((RecyclerView) findViewById(R.id.z06));
        ((RecyclerView) findViewById(R.id.z06)).addOnScrollListener(new ASListenerS2S0100000_6(this, 14));
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final List<TalkRoomDynamicEmoji> getLocalDynamicEmojiList() {
        String str = (String) new PluginProperty("interact_emoji_list", "").LIZ();
        if (StringUtils.isEmpty(str)) {
            return null;
        }
        return ((TalkRoomEmojiListResponse) GsonProtectorUtils.fromJson(GsonHelper.get(), str, TalkRoomEmojiListResponse.class)).emojiList;
    }

    @Override // X.InterfaceC316800CNf
    public void showProfile() {
        if (!isTargetUserOnline()) {
            ToastUtil.centerToast(R.string.__res_0x7f11b0c2);
            dismiss();
            return;
        }
        dismiss();
        RxBus rxBusLIZJ = RxBus.LIZJ();
        UserProfileEvent userProfileEvent = new UserProfileEvent(this.targetUser);
        userProfileEvent.setReportSource("pk_with_audience");
        userProfileEvent.setReportType("data_card_linked_audience_mutiaudience");
        userProfileEvent.setShowSendGift(true);
        rxBusLIZJ.LIZ(userProfileEvent);
    }

    @Override // X.InterfaceC316800CNf
    public void unFollow() {
        String idStr;
        String str;
        User user = this.targetUser;
        if (user == null) {
            return;
        }
        if (this.isAnchor) {
            str = "live_anchor_c_audience";
        } else {
            String idStr2 = user.getIdStr();
            User owner = this.room.getOwner();
            if (owner != null) {
                idStr = owner.getIdStr();
            } else {
                idStr = null;
            }
            if (Intrinsics.areEqual(idStr2, idStr)) {
                str = "live_audience_c_anchor";
            } else {
                str = "live_audience_c_audience";
            }
        }
        C0BVD c0bvdLIZ = C0BVD.LIZ();
        Context context = this.mContext;
        c0bvdLIZ.getClass();
        LiveDialog.Builder builderLIZIZ = C0BVD.LIZIZ(context);
        builderLIZIZ.LJFF(R.string.__res_0x7f11b0c3);
        builderLIZIZ.LIZIZ(0, R.string.__res_0x7f11a812, new ACListenerS57S1200000_6(user, str, this, 1));
        builderLIZIZ.LIZIZ(1, R.string.__res_0x7f11921e, new DialogInterface.OnClickListener() { // from class: X.0CO9
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                dialogInterface.dismiss();
            }
        });
        builderLIZIZ.LJII();
    }

    @Override // X.InterfaceC316800CNf
    public void follow() {
        String idStr;
        String str;
        User user = this.targetUser;
        if (user == null) {
            return;
        }
        if (this.isAnchor) {
            str = "live_anchor_c_audience";
        } else {
            String idStr2 = user.getIdStr();
            User owner = this.room.getOwner();
            if (owner != null) {
                idStr = owner.getIdStr();
            } else {
                idStr = null;
            }
            if (Intrinsics.areEqual(idStr2, idStr)) {
                str = "live_audience_c_anchor";
            } else {
                str = "live_audience_c_audience";
            }
        }
        C0CN9 c0cn9 = this.presenter;
        String requestId = this.room.getRequestId();
        String idStr3 = user.getIdStr();
        Intrinsics.checkNotNullExpressionValue(idStr3, "getIdStr(...)");
        long id = this.room.getId();
        String labels = this.room.getLabels();
        c0cn9.getClass();
        if (!c0cn9.c) {
            c0cn9.c = true;
            InterfaceC1485280oe3 interfaceC1485280oe3User = ((IUserService) ServiceManager.LJIIJ(IUserService.class)).user();
            FollowParams.BuilderForKt builderForKt = new FollowParams.BuilderForKt();
            builderForKt.setUserId(idStr3);
            FollowParams.BuilderForKt builderForKt2 = builderForKt;
            builderForKt2.setRequestId(requestId);
            builderForKt2.setEnterLiveSource("live_detail");
            builderForKt2.setFromLabel(str);
            builderForKt2.setRoomId(id);
            builderForKt2.setExtraParams(LiveFollowExtraInfoHelper.getFollowExtraParamsMap(LiveFollowScene.PK_GUEST_INTERACT_PANEL));
            builderForKt2.setRoomLabels(labels);
            interfaceC1485280oe3User.follow(builderForKt2.build()).subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS890S0100000_6(c0cn9, 484), 235), new AConsumerS94S0100000_6((Function1) new ALambdaS890S0100000_6(c0cn9, 485), 235));
        }
        C0CN9 c0cn92 = this.presenter;
        Room room = this.room;
        String idStr4 = user.getIdStr();
        boolean z = this.isAnchor;
        c0cn92.getClass();
        C0CN9.LJJJJL(room, idStr4, true, z);
    }

    public final void setPanelItemAdapter(C05F2 c05f2) {
        this.panelItemAdapter = c05f2;
    }

    public final void setTargetUser(User user) {
        this.targetUser = user;
    }

    public final void setRequestPage(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.requestPage = str;
    }

    private final void updateLocalCache(TalkRoomEmojiListResponse talkRoomEmojiListResponse) {
        C289910BHu.LJ(new PluginProperty("interact_emoji_list", ""), GsonProtectorUtils.toJson(GsonHelper.get(), talkRoomEmojiListResponse));
    }

    @Override // X.InterfaceC2168008Up
    public void onEmojiShow(TalkRoomBaseDynamicEmoji emoji) {
        Intrinsics.checkNotNullParameter(emoji, "emoji");
        TalkRoomDynamicEmoji talkRoomDynamicEmoji = (TalkRoomDynamicEmoji) ModelUtilsKt.LIZ(TalkRoomDynamicEmoji.class, emoji);
        if (talkRoomDynamicEmoji == null) {
            return;
        }
        C297250BeC.LIZJ(talkRoomDynamicEmoji, this.requestPage, this.isAnchor, false);
    }

    @Override // X.C0CNS
    public void onFollowOperationFailed(Throwable th) {
        if (th instanceof ApiServerException) {
            C1478810oTc.LIZIZ(this.mContext, ((ApiServerException) th).getPrompt());
        } else {
            ToastUtil.centerToast(R.string.__res_0x7f11a3b8);
        }
    }

    @Override // X.C0CNS
    public void onSendInteractEmojiFailed(Throwable throwable) {
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        if (throwable instanceof ApiServerException) {
            ToastUtil.centerToast(((ApiServerException) throwable).getPrompt());
        } else {
            ExceptionUtils.handleException(getContext(), throwable);
            dismiss();
        }
    }

    public final void updatePage(int i) {
        int i2 = i / this.pageItemCount;
        if (i2 >= 0 && i2 < this.totalPages) {
            this.pageNum = i2;
            ((RtlViewPagerShower) findViewById(R.id.szm)).LIZIZ(this.pageNum);
        }
    }

    private final void showEmptyListTips(boolean z) {
        if (z) {
            findViewById(R.id.hoh).setVisibility(0);
            findViewById(R.id.z06).setVisibility(4);
            findViewById(R.id.szm).setVisibility(8);
        } else {
            findViewById(R.id.hoh).setVisibility(8);
            findViewById(R.id.z06).setVisibility(0);
        }
    }

    private final void updateEmojiData(List<? extends TalkRoomDynamicEmoji> list) {
        int i;
        C0C0I c0c0i = this.emojiListAdapter;
        if (c0c0i != null) {
            c0c0i.LLLLIL(list);
        }
        int size = list.size() / this.pageItemCount;
        if (list.size() % this.pageItemCount > 0) {
            i = 1;
        } else {
            i = 0;
        }
        this.totalPages = size + i;
        ((RtlViewPagerShower) findViewById(R.id.szm)).LIZ(this.totalPages, this.pageNum);
        findViewById(R.id.szm).setVisibility(4);
    }

    @Override // X.C0CNS
    public void onFollowOperationSuccess(C1485210odw c1485210odw) {
        FollowInfo followInfo;
        User user = this.targetUser;
        if (user != null && (followInfo = user.getFollowInfo()) != null) {
            long j = followInfo.followStatus;
            if (c1485210odw != null) {
                int i = (int) j;
                int i2 = c1485210odw.LJFF;
                if (i != i2) {
                    User user2 = this.targetUser;
                    if (user2 != null) {
                        user2.setFollowStatus(i2);
                    }
                    C05F2 c05f2 = this.panelItemAdapter;
                    if (c05f2 != null) {
                        List<C05F4> items = getPanelItems();
                        Intrinsics.checkNotNullParameter(items, "items");
                        c05f2.a.clear();
                        c05f2.a.addAll(items);
                        c05f2.notifyDataSetChanged();
                    }
                }
            }
        }
    }

    @Override // X.C0CNS
    public void onGetInteractEmojiListFailed(Throwable throwable) {
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        UtilityKotlinExtentionsKt.LJIJI(findViewById(R.id.oyn));
        List<TalkRoomDynamicEmoji> localDynamicEmojiList = getLocalDynamicEmojiList();
        if (localDynamicEmojiList != null) {
            updateEmojiData(localDynamicEmojiList);
        }
        C0C0I c0c0i = this.emojiListAdapter;
        if (c0c0i != null && c0c0i.getItemCount() == 0) {
            showEmptyListTips(true);
        }
        C0CB7.LJIILIIL(throwable, true);
    }

    @Override // X.C0CNS
    public void onGetInteractEmojiListSuccess(TalkRoomEmojiListResponse response) {
        Intrinsics.checkNotNullParameter(response, "response");
        UtilityKotlinExtentionsKt.LJIJI(findViewById(R.id.oyn));
        List<TalkRoomDynamicEmoji> list = response.emojiList;
        if (list != null && !list.isEmpty()) {
            showEmptyListTips(false);
            updateEmojiData(list);
            updateLocalCache(response);
        } else {
            showEmptyListTips(true);
        }
        long j = response.sendLimitTime;
        if (j <= 1000) {
            j = 1000;
        }
        this.sendEmojiLimitTime = j;
        String str = response.sendLimitDesc;
        if (str != null && str.length() != 0) {
            this.sendEmojiLimitDesc = response.sendLimitDesc;
        }
    }

    @Override // X.C0CNS
    public void onSendInteractEmojiSuccess(C0A2M response) {
        String idString;
        Intrinsics.checkNotNullParameter(response, "response");
        ILinkMicDynamicEmojiMessage iLinkMicDynamicEmojiMessage = response.LIZ;
        if (iLinkMicDynamicEmojiMessage == null) {
            return;
        }
        Intrinsics.checkNotNull(iLinkMicDynamicEmojiMessage, "null cannot be cast to non-null type com.bytedance.android.livesdk.message.model.LinkMicDynamicEmojiMessage");
        LinkMicDynamicEmojiMessage linkMicDynamicEmojiMessage = (LinkMicDynamicEmojiMessage) iLinkMicDynamicEmojiMessage;
        String idString2 = null;
        IMessageManager iMessageManager = (IMessageManager) this.dataCenter.get("data_message_manager", (String) null);
        linkMicDynamicEmojiMessage.setCurrUserIsAnchor(this.isAnchor);
        if (iMessageManager != null) {
            iMessageManager.insertMessage(linkMicDynamicEmojiMessage);
        }
        boolean z = this.isAnchor;
        String str = this.requestPage;
        int iLIZ = C267220ASn.LIZ();
        TalkRoomDynamicEmoji dynamicEmoji = linkMicDynamicEmojiMessage.dynamicEmoji;
        Intrinsics.checkNotNullExpressionValue(dynamicEmoji, "dynamicEmoji");
        IBaseUser toUser = linkMicDynamicEmojiMessage.getToUser();
        if (toUser == null || (idString = toUser.getIdString()) == null) {
            idString = "";
        }
        IBaseUser toUser2 = linkMicDynamicEmojiMessage.getToUser();
        if (toUser2 != null) {
            idString2 = toUser2.getIdString();
        }
        C297250BeC.LIZLLL(z, str, iLIZ, dynamicEmoji, idString, Boolean.valueOf(Intrinsics.areEqual(idString2, this.room.getOwnerUserIdString())));
        dismiss();
    }

    @Override // X.InterfaceC2168008Up
    public void onEmojiClick(TalkRoomBaseDynamicEmoji emoji) {
        User user;
        String idStr;
        String str;
        Intrinsics.checkNotNullParameter(emoji, "emoji");
        TalkRoomDynamicEmoji talkRoomDynamicEmoji = (TalkRoomDynamicEmoji) ModelUtilsKt.LIZ(TalkRoomDynamicEmoji.class, emoji);
        if (talkRoomDynamicEmoji != null && (user = this.targetUser) != null && (idStr = user.getIdStr()) != null) {
            if (!isTargetUserOnline()) {
                ToastUtil.centerToast(R.string.__res_0x7f11b0c2);
                dismiss();
                return;
            }
            C297250BeC.LIZIZ(talkRoomDynamicEmoji, this.requestPage, this.isAnchor, false);
            TalkRoomEmojiPermission talkRoomEmojiPermission = talkRoomDynamicEmoji.emojiPermission;
            String str2 = null;
            if (talkRoomEmojiPermission != null) {
                str = talkRoomEmojiPermission.schemaJumpUrl;
            } else {
                str = null;
            }
            if (!TextUtils.isEmpty(str)) {
                IBaseLiveActionHandler iBaseLiveActionHandler = (IBaseLiveActionHandler) ServiceManager.LJIIJ(ILiveActionHandler.class);
                Context context = getContext();
                TalkRoomEmojiPermission talkRoomEmojiPermission2 = talkRoomDynamicEmoji.emojiPermission;
                if (talkRoomEmojiPermission2 != null) {
                    str2 = talkRoomEmojiPermission2.schemaJumpUrl;
                }
                iBaseLiveActionHandler.handle(context, str2);
                dismiss();
                return;
            }
            TalkRoomEmojiPermission talkRoomEmojiPermission3 = talkRoomDynamicEmoji.emojiPermission;
            if (talkRoomEmojiPermission3 != null && talkRoomEmojiPermission3.hasPermission && System.currentTimeMillis() - sendInteractEmojiLastTime < this.sendEmojiLimitTime) {
                ToastUtil.centerToast(this.sendEmojiLimitDesc);
                return;
            }
            sendInteractEmojiLastTime = System.currentTimeMillis();
            C0CN9 c0cn9 = this.presenter;
            long id = this.room.getId();
            c0cn9.getClass();
            if (!c0cn9.b && System.currentTimeMillis() - c0cn9.d >= 1000) {
                c0cn9.b = true;
                c0cn9.d = System.currentTimeMillis();
                long jCurrentTimeMillis = System.currentTimeMillis();
                Observable<C12M5<C0A2M>> observableSendTalkRoomInteractEmoji = ((LinkApi) LiveClient.get().getService(LinkApi.class)).sendTalkRoomInteractEmoji(id, talkRoomDynamicEmoji.getEmojiId(), 4, 2, idStr, idStr);
                C1637570sbg c1637570sbg = RxUtil.LIZ;
                observableSendTalkRoomInteractEmoji.compose(new C945080aal()).subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS23S0200100_6(c0cn9, talkRoomDynamicEmoji, jCurrentTimeMillis, 35), 235), new AConsumerS94S0100000_6((Function1) new ALambdaS23S0200100_6(c0cn9, talkRoomDynamicEmoji, jCurrentTimeMillis, 36), 235));
            }
        }
    }

    @Override // com.bytedance.android.livesdk.widget.CommonBottomDialog, com.bytedance.android.livesdk.widget.LiveBottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ((TextView) findViewById(R.id._0r4_res_0x7f0aae44)).setText(obtainTitle());
        ((TextView) findViewById(R.id._0r3_res_0x7f0aae43)).setText(obtainTitleFore());
        if (this.showEmoji) {
            UtilityKotlinExtentionsKt.LJIL(findViewById(R.id.oyn));
            UtilityKotlinExtentionsKt.LJIL(findViewById(R.id.hmo));
            UtilityKotlinExtentionsKt.LJIL(findViewById(R.id.divider));
            UtilityKotlinExtentionsKt.LJIL(findViewById(R.id.z06));
            UtilityKotlinExtentionsKt.LJIL(findViewById(R.id.szm));
        } else {
            UtilityKotlinExtentionsKt.LJIJI(findViewById(R.id.oyn));
            UtilityKotlinExtentionsKt.LJIJI(findViewById(R.id.divider));
            UtilityKotlinExtentionsKt.LJIJI(findViewById(R.id.hmo));
            UtilityKotlinExtentionsKt.LJIJI(findViewById(R.id.z06));
            UtilityKotlinExtentionsKt.LJIJI(findViewById(R.id.szm));
        }
        this.panelItemAdapter = new C05F2(getPanelItems());
        ((RecyclerView) findViewById(R.id.z04)).setLayoutManager(new LinearLayoutManager(getContext(), 0, false));
        ((RecyclerView) findViewById(R.id.z04)).setAdapter(this.panelItemAdapter);
        ((RecyclerView) findViewById(R.id.z04)).setHasFixedSize(true);
        C0C0I c0c0i = new C0C0I(this.emojiPageRow, this.emojiPageColumn, UIUtils.getScreenWidth(getContext()));
        this.emojiListAdapter = c0c0i;
        c0c0i.f = this;
        ((RecyclerView) findViewById(R.id.z06)).setLayoutManager(new SSGridLayoutManager(getContext(), this.emojiPageRow, 0));
        ((RecyclerView) findViewById(R.id.z06)).setAdapter(this.emojiListAdapter);
        ((RecyclerView) findViewById(R.id.z06)).setHasFixedSize(true);
        ((RecyclerView) findViewById(R.id.z06)).setItemViewCacheSize(this.pageItemCount * 2);
        findViewById(R.id.z06).getLayoutParams().height = this.emojiPageRow * C1621630sBy.LJIIIIZZ(R.dimen.__res_0x7f070c1e);
        attachSnapHelper();
        ((RtlViewPagerShower) findViewById(R.id.szm)).setMargin(C1621630sBy.LJIIIIZZ(R.dimen.__res_0x7f070cc4));
        RtlViewPagerShower rtlViewPagerShower = (RtlViewPagerShower) findViewById(R.id.szm);
        Drawable drawableLJIIJJI = C1621630sBy.LJIIJJI(R.drawable.__res_0x7f0866fc);
        Drawable drawableLJIIJJI2 = C1621630sBy.LJIIJJI(R.drawable.__res_0x7f0866fd);
        rtlViewPagerShower.c = drawableLJIIJJI;
        rtlViewPagerShower.d = drawableLJIIJJI2;
        this.presenter.attachView(this);
        if (this.showEmoji) {
            C0CN9 c0cn9 = this.presenter;
            long id = this.room.getId();
            int emojiCategories = getEmojiCategories();
            c0cn9.getClass();
            long jCurrentTimeMillis = System.currentTimeMillis();
            Observable talkRoomEmojiList$default = LinkApi.CC.getTalkRoomEmojiList$default((LinkApi) LiveClient.get().getService(LinkApi.class), id, 8, 2, emojiCategories, null, 16, null);
            C1637570sbg c1637570sbg = RxUtil.LIZ;
            c0cn9.e.add(talkRoomEmojiList$default.compose(new C945080aal()).subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS2S0102100_6(8, emojiCategories, jCurrentTimeMillis, c0cn9, 3), 235), new AConsumerS94S0100000_6((Function1) new ALambdaS2S0102100_6(8, emojiCategories, jCurrentTimeMillis, c0cn9, 4), 235)));
        }
        C0CN9 c0cn92 = this.presenter;
        Room room = this.room;
        User user = this.targetUser;
        ALambdaS890S0100000_6 aLambdaS890S0100000_6 = new ALambdaS890S0100000_6(this, 483);
        c0cn92.getClass();
        Intrinsics.checkNotNullParameter(room, "room");
        if (user != null) {
            HashMap<String, String> map = new HashMap<>();
            map.put("target_uid", user.getIdStr());
            map.put("user_open_id", user.getIdStr());
            map.put("current_room_id", String.valueOf(room.getId()));
            map.put("packed_level", "2");
            map.put("request_from", "admin");
            String secUid = user.getSecUid();
            if (secUid == null) {
                secUid = "";
            }
            map.put("sec_target_uid", secUid);
            RxUtilKt.LIZIZ(((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().queryUserWithParamsMap(map).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS887S0100000_3(aLambdaS890S0100000_6, (Function1<? super C1906107Rw, Unit>) 92), 235), new AConsumerS94S0100000_6((Function1) AFLambdaS358S0000000_6.get$arr$(163), 235)), c0cn92.e);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseInteractEmojiPanel(Context mContext, DataCenter dataCenter, LinkPlayerInfo userInfo, boolean z) {
        super(mContext);
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        Intrinsics.checkNotNullParameter(userInfo, "userInfo");
        this.mContext = mContext;
        this.dataCenter = dataCenter;
        this.userInfo = userInfo;
        this.showEmoji = z;
        this.sendEmojiLimitTime = 1000L;
        this.sendEmojiLimitDesc = C1621630sBy.LJJIII(R.string.__res_0x7f11b0ac);
        this.emojiPageRow = 1;
        this.emojiPageColumn = 6;
        this.pageItemCount = 6;
        this.room = DataCenterExtensionsKt.room(dataCenter);
        this.isAnchor = DataCenterExtensionsKt.isAnchor(dataCenter, false);
        this.requestPage = "seat";
        this.targetUser = (User) ModelXCastToKt.toModel(userInfo.getUser());
        this.presenter = new C0CN9();
        this.linkStateObserver = new InterfaceC1698806eF() { // from class: X.0CNP
            @Override // X.InterfaceC1698806eF
            public final void onChanged(Object obj) {
                Integer num = (Integer) obj;
                if ((num == null || num.intValue() != 2) && !C267220ASn.LIZLLL()) {
                    this.a.dismiss();
                }
            }
        };
    }
}
