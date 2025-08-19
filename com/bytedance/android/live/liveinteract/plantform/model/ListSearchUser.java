package com.bytedance.android.live.liveinteract.plantform.model;

import X.C07WH;
import X.C0AIK;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C260330A2a;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS15S0000000_5;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.NullableCachedModelProperty;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import java.lang.reflect.Type;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public final class ListSearchUser extends FlexModelBase<IListSearchUser> implements IListSearchUser, InterfaceC2508409lX, C07WH {
    public static final C0AIK Companion = new C0AIK();
    public static final InterfaceC21248117ym<ListSearchUser> META;
    public static final InterfaceC21252217zR meta_invite_user;
    public static final InterfaceC21252217zR meta_search_type;
    public static final InterfaceC21252217zR meta_waiting_user;

    @SerializedName("invite_user")
    public ILinkPlayerInfoBridge inviteInfo;
    public NullableCachedModelProperty<ILinkPlayerInfoBridge> inviteInfoDelegate;

    @SerializedName("search_type")
    public int searchType;

    @SerializedName("waiting_user")
    public IWaitingListUser waitingInfo;
    public NullableCachedModelProperty<IWaitingListUser> waitingInfoDelegate;

    public static final Type meta_invite_user$_anonymous_$0() {
        return C21247217yd.LIZJ(ILinkPlayerInfoBridge.class);
    }

    public static final Type meta_waiting_user$_anonymous_() {
        return C21247217yd.LIZJ(IWaitingListUser.class);
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.IListSearchUser
    public ILinkPlayerInfoBridge getInviteInfo() {
        return this.inviteInfoDelegate.getValue();
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.IListSearchUser
    public int getSearchType() {
        return ((Integer) getDataNode().get(meta_search_type, 0)).intValue();
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.IListSearchUser
    public IWaitingListUser getWaitingInfo() {
        return this.waitingInfoDelegate.getValue();
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.IListSearchUser
    public void setInviteInfo(ILinkPlayerInfoBridge iLinkPlayerInfoBridge) {
        this.inviteInfoDelegate.setValue(iLinkPlayerInfoBridge);
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.IListSearchUser
    public void setSearchType(int i) {
        getDataNode().set(meta_search_type, Integer.valueOf(i));
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.IListSearchUser
    public void setWaitingInfo(IWaitingListUser iWaitingListUser) {
        this.waitingInfoDelegate.setValue(iWaitingListUser);
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.IListSearchUser
    public IBaseUser getUser() {
        if (getSearchType() == 1) {
            IWaitingListUser waitingInfo = getWaitingInfo();
            if (waitingInfo == null) {
                return null;
            }
            return waitingInfo.getUserFlex();
        }
        ILinkPlayerInfoBridge inviteInfo = getInviteInfo();
        if (inviteInfo == null) {
            return null;
        }
        return inviteInfo.getUser();
    }

    public ListSearchUser() {
        super(IListSearchUser.class);
        this.waitingInfoDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_waiting_user, null);
        this.inviteInfoDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_invite_user, null);
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("search_type", 1, C260330A2a.LIZJ, null);
        meta_search_type = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("waiting_user", 3, new C21247617yh("webcast.data.WaitingListUser"), new AObjectS15S0000000_5(39));
        meta_waiting_user = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("invite_user", 4, new C21247617yh("webcast.api.linkmic_audience.ListResponse.ListUser"), new AObjectS15S0000000_5(41));
        meta_invite_user = c21247917yk3;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk3, c21247917yk2, c21247917yk};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(ListSearchUser.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.api.linkmic_audience.UserSearchResponse.ListUser");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 3);
        META = new C21247817yj(ListSearchUser.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ListSearchUser(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.waitingInfoDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_waiting_user, null);
        this.inviteInfoDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_invite_user, null);
        getDataNode().initWith(reader, META);
    }
}
