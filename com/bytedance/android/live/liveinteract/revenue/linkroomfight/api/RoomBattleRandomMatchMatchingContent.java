package com.bytedance.android.live.liveinteract.revenue.linkroomfight.api;

import X.C07WH;
import X.C0A2Z;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C2560109ts;
import X.C260360A2d;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.livesdk.multilink.base.model.IRoomBattleRandomMatchMatchingContent;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.NullableCachedModelProperty;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public final class RoomBattleRandomMatchMatchingContent extends FlexModelBase<IRoomBattleRandomMatchMatchingContent> implements IRoomBattleRandomMatchMatchingContent, InterfaceC2508409lX, C07WH {
    public static final C2560109ts Companion = new Object() { // from class: X.09ts
    };
    public static final InterfaceC21248117ym<RoomBattleRandomMatchMatchingContent> META;
    public static final InterfaceC21252217zR meta_anchor_user;
    public static final InterfaceC21252217zR meta_is_matching;
    public static final InterfaceC21252217zR meta_matching_expected_time;
    public static final InterfaceC21252217zR meta_opening_time_title;
    public static final InterfaceC21252217zR meta_subtitle;

    @SerializedName("is_matching")
    public boolean isMatching;

    @SerializedName("matching_expected_time")
    public long matchingExpectedTime;

    @SerializedName("opening_time_title")
    public String openingTimeTitle;
    public Long operatorUserId;

    @SerializedName("subtitle")
    public String subtitle;

    @SerializedName("anchor_user")
    public IBaseUser user;
    public NullableCachedModelProperty<IBaseUser> userDelegate;

    @Override // com.bytedance.android.livesdk.multilink.base.model.IRoomBattleRandomMatchMatchingContent
    public long getMatchingExpectedTime() {
        return ((Long) getDataNode().get(meta_matching_expected_time, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdk.multilink.base.model.IRoomBattleRandomMatchMatchingContent
    public String getOpeningTimeTitle() {
        return (String) getDataNode().get(meta_opening_time_title, null);
    }

    @Override // com.bytedance.android.livesdk.multilink.base.model.IRoomBattleRandomMatchMatchingContent
    public String getSubtitle() {
        return (String) getDataNode().get(meta_subtitle, null);
    }

    public final IBaseUser getUser() {
        return this.userDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.multilink.base.model.IRoomBattleRandomMatchMatchingContent
    public boolean isMatching() {
        return ((Boolean) getDataNode().get(meta_is_matching, Boolean.FALSE)).booleanValue();
    }

    public void setMatching(boolean z) {
        getDataNode().set(meta_is_matching, Boolean.valueOf(z));
    }

    public void setMatchingExpectedTime(long j) {
        getDataNode().set(meta_matching_expected_time, Long.valueOf(j));
    }

    public void setOpeningTimeTitle(String str) {
        getDataNode().set(meta_opening_time_title, str);
    }

    public void setSubtitle(String str) {
        getDataNode().set(meta_subtitle, str);
    }

    public final void setUser(IBaseUser iBaseUser) {
        this.userDelegate.setValue(iBaseUser);
    }

    @Override // com.bytedance.android.livesdk.multilink.base.model.IRoomBattleRandomMatchMatchingContent
    public Long getOperatorUserId() {
        return this.operatorUserId;
    }

    public RoomBattleRandomMatchMatchingContent() {
        super(IRoomBattleRandomMatchMatchingContent.class);
        this.userDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_anchor_user, null);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.09ts] */
    static {
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("subtitle", 1, c260390A2g, null);
        meta_subtitle = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("opening_time_title", 2, c260390A2g, null);
        meta_opening_time_title = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("matching_expected_time", 3, C0A2Z.LIZJ, null);
        meta_matching_expected_time = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("is_matching", 4, C260360A2d.LIZJ, null);
        meta_is_matching = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("anchor_user", 6, new C21247617yh("webcast.data.User"), AFLambdaS301S0000000_5.get$arr$(651));
        meta_anchor_user = c21247917yk5;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk4, c21247917yk5, c21247917yk, c21247917yk3, c21247917yk2};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(RoomBattleRandomMatchMatchingContent.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.api.linkmic_profit.RoomBattleRandomMatchMatchingContent");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 5);
        META = new C21247817yj(RoomBattleRandomMatchMatchingContent.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }

    public void setOperatorUserId(Long l) {
        this.operatorUserId = l;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RoomBattleRandomMatchMatchingContent(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.userDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_anchor_user, null);
        getDataNode().initWith(reader, META);
    }
}
