package com.bytedance.android.live.liveinteract.widget.widget;

import X.AbstractC19783912Ly;
import X.C08SK;
import X.C0B5M;
import X.C0B5N;
import X.C12M5;
import X.C1637570sbg;
import X.C2238908jA;
import X.C309360Bxj;
import X.C945080aal;
import X.InterfaceC1162204Zt;
import Y.ACListenerS40S0100000_2;
import Y.AConsumerS94S0100000_6;
import android.content.Context;
import android.os.Bundle;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.api.KtExtFunsKt;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.liveinteract.linkpanel.api.LinkAnchorApi;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge;
import com.bytedance.android.live.liveinteract.plantform.model.IListPairUsersData;
import com.bytedance.android.live.liveinteract.plantform.model.IPairUser;
import com.bytedance.android.live.liveinteract.plantform.utils.TalkRoomLogUtils;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.widget.CommonBottomDialog;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.ss.android.ugc.aweme.R;
import io.reactivex.Single;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.HashMap;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS358S0000000_6;
import kotlin.jvm.internal.ALambdaS229S0300000_6;
import kotlin.jvm.internal.ALambdaS479S0200000_6;
import kotlin.jvm.internal.ALambdaS890S0100000_6;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class VideoFriendPairDialog extends CommonBottomDialog implements C08SK, C0B5M {
    public C2238908jA adapter;
    public C0B5N callBack;
    public CompositeDisposable compositeDisposable;
    public DataCenter dataCenter;
    public Disposable mCoolingCountDownSubscribe;
    public String requestPage;
    public boolean showExtraButton;
    public int showFrom;

    @Override // com.bytedance.android.livesdk.widget.CommonBottomDialog
    public int getLayoutId() {
        return R.layout.__res_0x7f0d3abf;
    }

    public final C2238908jA getAdapter() {
        return this.adapter;
    }

    public final C0B5N getCallBack() {
        return this.callBack;
    }

    public final DataCenter getDataCenter() {
        return this.dataCenter;
    }

    public final String getRequestPage() {
        return this.requestPage;
    }

    public final boolean getShowExtraButton() {
        return this.showExtraButton;
    }

    public final int getShowFrom() {
        return this.showFrom;
    }

    @Override // com.bytedance.android.livesdk.widget.CommonBottomDialog, com.bytedance.android.livesdk.widget.LiveBottomSheetDialog, android.app.Dialog, android.view.Window.Callback
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Disposable disposable = this.mCoolingCountDownSubscribe;
        if (disposable != null) {
            disposable.dispose();
        }
        this.compositeDisposable.dispose();
    }

    private final void updatePairUserList() {
        IRoom value;
        InterfaceC1162204Zt<IRoom> room = C309360Bxj.LJIIJ().getRoom();
        if (room != null && (value = room.getValue()) != null) {
            Single<C12M5<IListPairUsersData>> pairUserList = ((LinkAnchorApi) LiveClient.get().getService(LinkAnchorApi.class)).getPairUserList(value.getId());
            C1637570sbg c1637570sbg = RxUtil.LIZ;
            this.compositeDisposable.add(pairUserList.compose(new C945080aal()).subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS479S0200000_6(value, this, 51), 215), new AConsumerS94S0100000_6((Function1) AFLambdaS358S0000000_6.get$arr$(153), 215)));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x00c9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void updateCoolingStatus() {
        /*
            r14 = this;
            com.bytedance.android.livesdk.sharedpref.PluginProperty<java.lang.Long> r8 = com.bytedance.android.live.core.setting.LiveInfraPluginProperties.VIDEO_FRIEND_OPEN_PAIR_TIME
            java.lang.Object r0 = r8.LIZ()
            java.lang.Long r0 = (java.lang.Long) r0
            r1 = 2131408394(0x7f0ab60a, float:1.8437866E38)
            r2 = 0
            if (r0 == 0) goto L17
            long r4 = r0.longValue()
            int r0 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r0 == 0) goto Lc9
        L17:
            long r12 = android.os.SystemClock.elapsedRealtime()
            java.lang.Object r0 = r8.LIZ()
            java.lang.String r9 = "getValue(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r9)
            java.lang.Number r0 = (java.lang.Number) r0
            long r4 = r0.longValue()
            long r12 = r12 - r4
            kotlin.properties.ReadOnlyProperty r7 = X.C0Q6W.l1
            kotlin.reflect.KProperty<java.lang.Object>[] r11 = X.C0Q6W.LIZ
            r10 = 347(0x15b, float:4.86E-43)
            r0 = r11[r10]
            r6 = 0
            java.lang.Object r0 = r7.getValue(r6, r0)
            java.lang.Number r0 = (java.lang.Number) r0
            long r4 = r0.longValue()
            int r0 = (r12 > r4 ? 1 : (r12 == r4 ? 0 : -1))
            if (r0 >= 0) goto Lc9
            android.view.View r1 = r14.findViewById(r1)
            r0 = 0
            r1.setVisibility(r0)
            X.08jA r1 = r14.adapter
            r0 = 2
            r1.d = r0
            r0 = r11[r10]
            java.lang.Object r0 = r7.getValue(r6, r0)
            java.lang.Number r0 = (java.lang.Number) r0
            long r4 = r0.longValue()
            long r6 = android.os.SystemClock.elapsedRealtime()
            java.lang.Object r0 = r8.LIZ()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r9)
            java.lang.Number r0 = (java.lang.Number) r0
            long r0 = r0.longValue()
            long r6 = r6 - r0
            long r4 = r4 - r6
            io.reactivex.disposables.Disposable r0 = r14.mCoolingCountDownSubscribe
            if (r0 == 0) goto L75
            r0.dispose()
        L75:
            java.util.concurrent.TimeUnit r0 = java.util.concurrent.TimeUnit.SECONDS
            r6 = 1
            io.reactivex.Observable r2 = X.C1631590sS2.LIZIZ(r2, r6, r0)
            r0 = 1000(0x3e8, float:1.401E-42)
            long r0 = (long) r0
            long r0 = r4 / r0
            long r0 = r0 + r6
            io.reactivex.Observable r3 = r2.take(r0)
            kotlin.jvm.internal.ALambdaS10S0000100_1 r2 = new kotlin.jvm.internal.ALambdaS10S0000100_1
            r0 = 1
            r2.<init>(r4, r0)
            Y.AFunctionS440S0100000_6 r1 = new Y.AFunctionS440S0100000_6
            r0 = 22
            r1.<init>(r2, r0)
            io.reactivex.Observable r1 = r3.map(r1)
            io.reactivex.Scheduler r0 = io.reactivex.android.schedulers.AndroidSchedulers.mainThread()
            io.reactivex.Observable r4 = r1.observeOn(r0)
            kotlin.jvm.internal.ALambdaS890S0100000_6 r1 = new kotlin.jvm.internal.ALambdaS890S0100000_6
            r0 = 446(0x1be, float:6.25E-43)
            r1.<init>(r14, r0)
            Y.AConsumerS94S0100000_6 r3 = new Y.AConsumerS94S0100000_6
            r0 = 215(0xd7, float:3.01E-43)
            r3.<init>(r1, r0)
            r0 = 152(0x98, float:2.13E-43)
            kotlin.jvm.internal.AFLambdaS358S0000000_6 r2 = kotlin.jvm.internal.AFLambdaS358S0000000_6.get$arr$(r0)
            kotlin.jvm.internal.AFLambdaS358S0000000_6 r2 = (kotlin.jvm.internal.AFLambdaS358S0000000_6) r2
            Y.AConsumerS94S0100000_6 r1 = new Y.AConsumerS94S0100000_6
            r0 = 215(0xd7, float:3.01E-43)
            r1.<init>(r2, r0)
            io.reactivex.disposables.Disposable r0 = r4.subscribe(r3, r1)
            r14.mCoolingCountDownSubscribe = r0
        Lc3:
            X.08jA r0 = r14.adapter
            r0.notifyDataSetChanged()
            return
        Lc9:
            android.view.View r1 = r14.findViewById(r1)
            r0 = 8
            r1.setVisibility(r0)
            java.lang.Long r0 = java.lang.Long.valueOf(r2)
            X.C289910BHu.LJ(r8, r0)
            X.08jA r1 = r14.adapter
            r0 = 1
            r1.d = r0
            goto Lc3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.liveinteract.widget.widget.VideoFriendPairDialog.updateCoolingStatus():void");
    }

    public final void setCallBack(C0B5N c0b5n) {
        this.callBack = c0b5n;
    }

    public final void setShowExtraButton(boolean z) {
        this.showExtraButton = z;
    }

    public final void setShowFrom(int i) {
        this.showFrom = i;
    }

    public final void setAdapter(C2238908jA c2238908jA) {
        Intrinsics.checkNotNullParameter(c2238908jA, "<set-?>");
        this.adapter = c2238908jA;
    }

    public final void setDataCenter(DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(dataCenter, "<set-?>");
        this.dataCenter = dataCenter;
    }

    public final void setRequestPage(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.requestPage = str;
    }

    @Override // com.bytedance.android.livesdk.widget.CommonBottomDialog, com.bytedance.android.livesdk.widget.LiveBottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setCanceledOnTouchOutside(true);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.iv_back), new ACListenerS40S0100000_2(this, 434));
        updateCoolingStatus();
        ((RecyclerView) findViewById(R.id.wo3)).setLayoutManager(new LinearLayoutManager(getContext(), 1, false));
        ((RecyclerView) findViewById(R.id.wo3)).setAdapter(this.adapter);
        updatePairUserList();
    }

    @Override // X.C0B5M
    public void onUpdatePairSuccess(List<? extends IPairUser> users) {
        Intrinsics.checkNotNullParameter(users, "users");
        if (users.size() > 0) {
            findViewById(R.id.wo3).setVisibility(0);
            findViewById(R.id.hsp).setVisibility(8);
            C2238908jA c2238908jA = this.adapter;
            c2238908jA.getClass();
            c2238908jA.c.clear();
            c2238908jA.c.addAll(users);
            this.adapter.notifyDataSetChanged();
        }
    }

    @Override // X.C08SK
    public void onClickChangePair(IPairUser pairUser) {
        IRoom value;
        String idString;
        String idString2;
        IBaseUser user;
        String idString3;
        IBaseUser user2;
        IBaseUser owner;
        Intrinsics.checkNotNullParameter(pairUser, "pairUser");
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(new VideoFriendSelectPairDialog(context, this.dataCenter, pairUser, this));
        InterfaceC1162204Zt<IRoom> room = C309360Bxj.LJIIJ().getRoom();
        Long lValueOf = null;
        if (room != null) {
            value = room.getValue();
        } else {
            value = null;
        }
        HashMap map = new HashMap();
        String str = "";
        if (value == null || (owner = value.getOwner()) == null || (idString = owner.getIdString()) == null) {
            idString = "";
        }
        map.put("anchor_id", idString);
        if (value != null) {
            lValueOf = Long.valueOf(value.getId());
        }
        map.put("room_id", String.valueOf(lValueOf));
        map.put("live_type", "video_live");
        map.put("function_type", "party");
        ILinkPlayerInfoBridge guest = pairUser.getGuest();
        if (guest == null || (user2 = guest.getUser()) == null || (idString2 = user2.getIdString()) == null) {
            idString2 = "";
        }
        map.put("first_user_id", idString2);
        ILinkPlayerInfoBridge investor = pairUser.getInvestor();
        if (investor != null && (user = investor.getUser()) != null && (idString3 = user.getIdString()) != null) {
            str = idString3;
        }
        map.put("second_user_id", str);
        TalkRoomLogUtils.LJLZ(map);
        MiddlewareLiveLogger.inst().sendLog("livesdk_date_pairing_replace_icon_click", map, new Object[0]);
    }

    @Override // X.C08SK
    public void onClickPair(IPairUser pairUser) {
        IRoom value;
        String idString;
        String idString2;
        String idString3;
        IBaseUser user;
        IBaseUser user2;
        IBaseUser user3;
        IBaseUser user4;
        Intrinsics.checkNotNullParameter(pairUser, "pairUser");
        InterfaceC1162204Zt<IRoom> room = C309360Bxj.LJIIJ().getRoom();
        String idString4 = null;
        if (room != null && (value = room.getValue()) != null) {
            LinkAnchorApi linkAnchorApi = (LinkAnchorApi) LiveClient.get().getService(LinkAnchorApi.class);
            long id = value.getId();
            ILinkPlayerInfoBridge guest = pairUser.getGuest();
            if (guest != null && (user4 = guest.getUser()) != null) {
                idString = user4.getIdString();
            } else {
                idString = null;
            }
            long j = KtExtFunsKt.parseLong(idString);
            ILinkPlayerInfoBridge guest2 = pairUser.getGuest();
            if (guest2 != null && (user3 = guest2.getUser()) != null) {
                idString2 = user3.getIdString();
            } else {
                idString2 = null;
            }
            ILinkPlayerInfoBridge investor = pairUser.getInvestor();
            if (investor != null && (user2 = investor.getUser()) != null) {
                idString3 = user2.getIdString();
            } else {
                idString3 = null;
            }
            long j2 = KtExtFunsKt.parseLong(idString3);
            ILinkPlayerInfoBridge investor2 = pairUser.getInvestor();
            if (investor2 != null && (user = investor2.getUser()) != null) {
                idString4 = user.getIdString();
            }
            Single<AbstractC19783912Ly> singleOpenPair = linkAnchorApi.openPair(id, j, idString2, j2, idString4);
            C1637570sbg c1637570sbg = RxUtil.LIZ;
            this.compositeDisposable.add(singleOpenPair.compose(new C945080aal()).subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS229S0300000_6(this, pairUser, value, 8), 215), new AConsumerS94S0100000_6((Function1) new ALambdaS890S0100000_6(this, 445), 215)));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VideoFriendPairDialog(Context context, DataCenter dataCenter, boolean z, String requestPage, int i, C0B5N c0b5n) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        Intrinsics.checkNotNullParameter(requestPage, "requestPage");
        this.dataCenter = dataCenter;
        this.showExtraButton = z;
        this.requestPage = requestPage;
        this.showFrom = i;
        this.callBack = c0b5n;
        this.compositeDisposable = new CompositeDisposable();
        this.adapter = new C2238908jA(context, this);
    }
}
