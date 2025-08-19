package com.bytedance.android.livesdk.chatroom.model.interact;

import X.C07WH;
import X.C0A2Z;
import X.C1607280rop;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C2455209cx;
import X.C260360A2d;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.NullableCachedModelProperty;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.data.LinkmicStarWishInfo")
@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public final class LinkMicStarWishInfo extends FlexModelBase<ILinkMicStarWishInfo> implements ILinkMicStarWishInfo, InterfaceC2508409lX, C07WH {
    public static final C2455209cx Companion = new C2455209cx();
    public static final InterfaceC21248117ym<LinkMicStarWishInfo> META;
    public static final InterfaceC21252217zR meta_dress_id;
    public static final InterfaceC21252217zR meta_is_gift_open;
    public static final InterfaceC21252217zR meta_performance_info;
    public static final InterfaceC21252217zR meta_play_id;
    public static final InterfaceC21252217zR meta_player_info;
    public static final InterfaceC21252217zR meta_star_gifts;

    @SerializedName("dress_id")
    public String dressId;

    @SerializedName("is_gift_open")
    public boolean isGiftOpen;

    @SerializedName("performance_info")
    public StarWishPerformanceInfo performanceInfo;
    public NullableCachedModelProperty<StarWishPerformanceInfo> performanceInfoDelegate;

    @SerializedName("play_id")
    public long playId;

    @SerializedName("player_info")
    public List<LinkMicStarWishPlayerInfo> playerInfo;

    @SerializedName("star_gifts")
    public List<LinkmicStarGift> starGifts;

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.ILinkMicStarWishInfo
    public String getDressId() {
        return (String) getDataNode().get(meta_dress_id, "");
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.ILinkMicStarWishInfo
    public StarWishPerformanceInfo getPerformanceInfo() {
        return this.performanceInfoDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.ILinkMicStarWishInfo
    public long getPlayId() {
        return ((Long) getDataNode().get(meta_play_id, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.ILinkMicStarWishInfo
    public boolean isGiftOpen() {
        return ((Boolean) getDataNode().get(meta_is_gift_open, Boolean.FALSE)).booleanValue();
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.ILinkMicStarWishInfo
    public void setDressId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        getDataNode().set(meta_dress_id, str);
    }

    public void setGiftOpen(boolean z) {
        getDataNode().set(meta_is_gift_open, Boolean.valueOf(z));
    }

    public void setPerformanceInfo(StarWishPerformanceInfo starWishPerformanceInfo) {
        this.performanceInfoDelegate.setValue(starWishPerformanceInfo);
    }

    public void setPlayId(long j) {
        getDataNode().set(meta_play_id, Long.valueOf(j));
    }

    public void setPlayerInfo(List<LinkMicStarWishPlayerInfo> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        getDataNode().set(meta_player_info, list);
    }

    public void setStarGifts(List<LinkmicStarGift> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        getDataNode().set(meta_star_gifts, list);
    }

    public LinkMicStarWishInfo() {
        super(ILinkMicStarWishInfo.class);
        this.performanceInfoDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_performance_info, null);
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.ILinkMicStarWishInfo
    public List<LinkMicStarWishPlayerInfo> getPlayerInfo() {
        return (List) getDataNode().get(meta_player_info, new ArrayList());
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.ILinkMicStarWishInfo
    public List<LinkmicStarGift> getStarGifts() {
        return (List) getDataNode().get(meta_star_gifts, new ArrayList());
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("play_id", 1, C0A2Z.LIZJ, null);
        meta_play_id = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("player_info", 2, new C1607280rop(new C21247617yh("webcast.data.LinkmicStarWishPlayerInfo")), AFLambdaS301S0000000_5.get$arr$(927));
        meta_player_info = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("is_gift_open", 3, C260360A2d.LIZJ, null);
        meta_is_gift_open = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("star_gifts", 4, new C1607280rop(new C21247617yh("webcast.data.StarGift")), AFLambdaS301S0000000_5.get$arr$(928));
        meta_star_gifts = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("performance_info", 5, new C21247617yh("webcast.data.StarWishPerformanceInfo"), AFLambdaS301S0000000_5.get$arr$(926));
        meta_performance_info = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("dress_id", 6, C260390A2g.LIZJ, null);
        meta_dress_id = c21247917yk6;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk5, c21247917yk4, c21247917yk2, c21247917yk6, c21247917yk3};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(LinkMicStarWishInfo.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.LinkmicStarWishInfo");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 6);
        META = new C21247817yj(LinkMicStarWishInfo.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LinkMicStarWishInfo(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.performanceInfoDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_performance_info, null);
        getDataNode().initWith(reader, META);
    }
}
