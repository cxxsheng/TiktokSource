package com.bytedance.android.live.liveinteract.widget.widget;

import X.C05C8;
import X.C0B5M;
import X.C12M5;
import X.C1614220s01;
import X.C1621630sBy;
import X.C1637570sbg;
import X.C309360Bxj;
import X.C941030aUE;
import X.C945080aal;
import X.InterfaceC1162204Zt;
import Y.ACListenerS40S0100000_2;
import Y.AConsumerS94S0100000_6;
import android.content.Context;
import android.os.Bundle;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.api.KtExtFunsKt;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.liveinteract.linkpanel.api.LinkAnchorApi;
import com.bytedance.android.live.liveinteract.plantform.api.LinkApi;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge;
import com.bytedance.android.live.liveinteract.plantform.model.IPairUser;
import com.bytedance.android.live.liveinteract.plantform.model.IUpdatePairUserData;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.livesdk.rank.model.LinkerRankListResponse;
import com.bytedance.android.livesdk.widget.CommonBottomDialog;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.ss.android.ugc.aweme.R;
import io.reactivex.Observable;
import io.reactivex.Single;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS358S0000000_6;
import kotlin.jvm.internal.ALambdaS890S0100000_6;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class VideoFriendSelectPairDialog extends CommonBottomDialog implements C05C8 {
    public C1614220s01 adapter;
    public CompositeDisposable compositeDisposable;
    public DataCenter dataCenter;
    public C0B5M mCallBack;
    public String mGuestId;
    public String mGuestIdString;
    public IPairUser pairUser;

    @Override // com.bytedance.android.livesdk.widget.CommonBottomDialog
    public int getLayoutId() {
        return R.layout.__res_0x7f0d3ac0;
    }

    public final C1614220s01 getAdapter() {
        return this.adapter;
    }

    public final DataCenter getDataCenter() {
        return this.dataCenter;
    }

    public final C0B5M getMCallBack() {
        return this.mCallBack;
    }

    public final IPairUser getPairUser() {
        return this.pairUser;
    }

    @Override // com.bytedance.android.livesdk.widget.CommonBottomDialog, com.bytedance.android.livesdk.widget.LiveBottomSheetDialog, android.app.Dialog, android.view.Window.Callback
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.compositeDisposable.dispose();
    }

    public final void setAdapter(C1614220s01 c1614220s01) {
        Intrinsics.checkNotNullParameter(c1614220s01, "<set-?>");
        this.adapter = c1614220s01;
    }

    public final void setDataCenter(DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(dataCenter, "<set-?>");
        this.dataCenter = dataCenter;
    }

    public final void setMCallBack(C0B5M c0b5m) {
        Intrinsics.checkNotNullParameter(c0b5m, "<set-?>");
        this.mCallBack = c0b5m;
    }

    public final void setPairUser(IPairUser iPairUser) {
        Intrinsics.checkNotNullParameter(iPairUser, "<set-?>");
        this.pairUser = iPairUser;
    }

    @Override // X.C05C8
    public void onSelectRankItem(IBaseUser iBaseUser) {
        IRoom value;
        String idString;
        InterfaceC1162204Zt<IRoom> room = C309360Bxj.LJIIJ().getRoom();
        String idString2 = null;
        if (room != null && (value = room.getValue()) != null) {
            LinkAnchorApi linkAnchorApi = (LinkAnchorApi) LiveClient.get().getService(LinkAnchorApi.class);
            long id = value.getId();
            long j = KtExtFunsKt.parseLong(this.mGuestIdString);
            String str = this.mGuestIdString;
            if (iBaseUser != null) {
                idString2 = iBaseUser.getIdString();
            }
            long j2 = KtExtFunsKt.parseLong(idString2);
            if (iBaseUser == null || (idString = iBaseUser.getIdString()) == null) {
                idString = "";
            }
            Single<C12M5<IUpdatePairUserData>> singleUpdatePairUser = linkAnchorApi.updatePairUser(id, j, str, j2, idString);
            C1637570sbg c1637570sbg = RxUtil.LIZ;
            this.compositeDisposable.add(singleUpdatePairUser.compose(new C945080aal()).subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS890S0100000_6(this, 448), 216), new AConsumerS94S0100000_6((Function1) new ALambdaS890S0100000_6(this, 449), 216)));
        }
    }

    @Override // com.bytedance.android.livesdk.widget.CommonBottomDialog, com.bytedance.android.livesdk.widget.LiveBottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        String idString;
        String nickName;
        IRoom value;
        String secUid;
        String idString2;
        IBaseUser user;
        IBaseUser user2;
        String secUid2;
        IBaseUser user3;
        ILinkPlayerInfoBridge guest;
        IBaseUser user4;
        super.onCreate(bundle);
        setCanceledOnTouchOutside(true);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.iv_back), new ACListenerS40S0100000_2(this, 435));
        IPairUser iPairUser = this.pairUser;
        String str = "";
        if (iPairUser == null || (guest = iPairUser.getGuest()) == null || (user4 = guest.getUser()) == null || (idString = user4.getIdString()) == null) {
            idString = "";
        }
        this.mGuestIdString = idString;
        TextView textView = (TextView) findViewById(R.id._29v_res_0x7f0abdb3);
        Object[] objArr = new Object[1];
        ILinkPlayerInfoBridge guest2 = this.pairUser.getGuest();
        if (guest2 == null || (user3 = guest2.getUser()) == null || (nickName = user3.getNickName()) == null) {
            nickName = "";
        }
        objArr[0] = nickName;
        textView.setText(C1621630sBy.LJJIIJ(R.string.__res_0x7f11a53f, objArr));
        ((RecyclerView) findViewById(R.id.wo2)).setAdapter(this.adapter);
        ((RecyclerView) findViewById(R.id.wo2)).setLayoutManager(new LinearLayoutManager(getContext(), 1, false));
        InterfaceC1162204Zt<IRoom> room = C309360Bxj.LJIIJ().getRoom();
        String idString3 = null;
        if (room != null && (value = room.getValue()) != null) {
            LinkApi linkApi = (LinkApi) LiveClient.get().getService(LinkApi.class);
            long id = value.getId();
            IBaseUser owner = value.getOwner();
            if (owner != null) {
                secUid = owner.getSecUid();
            } else {
                secUid = null;
            }
            ILinkPlayerInfoBridge guest3 = this.pairUser.getGuest();
            if (guest3 != null && (user2 = guest3.getUser()) != null && (secUid2 = user2.getSecUid()) != null) {
                str = secUid2;
            }
            IBaseUser owner2 = value.getOwner();
            if (owner2 != null) {
                idString2 = owner2.getIdString();
            } else {
                idString2 = null;
            }
            ILinkPlayerInfoBridge guest4 = this.pairUser.getGuest();
            if (guest4 != null && (user = guest4.getUser()) != null) {
                idString3 = user.getIdString();
            }
            Observable<C941030aUE<LinkerRankListResponse>> linkerRankList = linkApi.getLinkerRankList(id, secUid, str, idString2, idString3, 8L);
            C1637570sbg c1637570sbg = RxUtil.LIZ;
            Disposable disposableSubscribe = linkerRankList.compose(new C945080aal()).subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS890S0100000_6(this, 447), 216), new AConsumerS94S0100000_6((Function1) AFLambdaS358S0000000_6.get$arr$(154), 216));
            if (disposableSubscribe != null) {
                this.compositeDisposable.add(disposableSubscribe);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VideoFriendSelectPairDialog(Context context, DataCenter dataCenter, IPairUser pairUser, C0B5M mCallBack) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        Intrinsics.checkNotNullParameter(pairUser, "pairUser");
        Intrinsics.checkNotNullParameter(mCallBack, "mCallBack");
        this.dataCenter = dataCenter;
        this.pairUser = pairUser;
        this.mCallBack = mCallBack;
        this.compositeDisposable = new CompositeDisposable();
        this.adapter = new C1614220s01(context, this);
        this.mGuestIdString = "";
    }
}
