package com.bytedance.android.livesdk.chatroom.model.interact;

import X.C07WH;
import X.C0A2Z;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C2455709d2;
import X.C260330A2a;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.data.StarWishPerformanceInfo")
@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public final class StarWishPerformanceInfo extends FlexModelBase<IStarWishPerformanceInfo> implements IStarWishPerformanceInfo, InterfaceC2508409lX, C07WH {
    public static final C2455709d2 Companion = new C2455709d2();
    public static final InterfaceC21248117ym<StarWishPerformanceInfo> META;
    public static final InterfaceC21252217zR meta_item_id;
    public static final InterfaceC21252217zR meta_status;
    public static final InterfaceC21252217zR meta_user_id;
    public static final InterfaceC21252217zR meta_user_open_id;

    @SerializedName("item_id")
    public String itemId;

    @SerializedName("status")
    public int status;

    @SerializedName("user_id")
    public long userId;

    @SerializedName("user_open_id")
    public String userOpenId;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public StarWishPerformanceInfo(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        getDataNode().initWith(reader, META);
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.IStarWishPerformanceInfo
    public String getItemId() {
        return (String) getDataNode().get(meta_item_id, null);
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.IStarWishPerformanceInfo
    public int getStatus() {
        return ((Integer) getDataNode().get(meta_status, 0)).intValue();
    }

    public final long getUserId() {
        return ((Long) getDataNode().get(meta_user_id, 0L)).longValue();
    }

    public final String getUserOpenId() {
        return (String) getDataNode().get(meta_user_open_id, null);
    }

    public void setItemId(String str) {
        getDataNode().set(meta_item_id, str);
    }

    public void setStatus(int i) {
        getDataNode().set(meta_status, Integer.valueOf(i));
    }

    public final void setUserId(long j) {
        getDataNode().set(meta_user_id, Long.valueOf(j));
    }

    public final void setUserOpenId(String str) {
        getDataNode().set(meta_user_open_id, str);
    }

    public StarWishPerformanceInfo() {
        super(IStarWishPerformanceInfo.class);
    }

    static {
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("item_id", 1, c260390A2g, null);
        meta_item_id = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("user_id", 2, C0A2Z.LIZJ, null);
        meta_user_id = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("status", 3, C260330A2a.LIZJ, null);
        meta_status = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("user_open_id", 5000, c260390A2g, null);
        meta_user_open_id = c21247917yk4;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk2, c21247917yk4, c21247917yk3};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(StarWishPerformanceInfo.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.StarWishPerformanceInfo");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 4);
        META = new C21247817yj(StarWishPerformanceInfo.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }
}
