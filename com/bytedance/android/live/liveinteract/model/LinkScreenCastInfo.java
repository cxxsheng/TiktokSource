package com.bytedance.android.live.liveinteract.model;

import X.C07WH;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C2580809xD;
import X.C260330A2a;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.livesdk.chatroom.model.interact.ILinkScreenCastInfo;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public final class LinkScreenCastInfo extends FlexModelBase<ILinkScreenCastInfo> implements ILinkScreenCastInfo, InterfaceC2508409lX, C07WH {
    public static final C2580809xD Companion = new C2580809xD();
    public static final InterfaceC21248117ym<LinkScreenCastInfo> META;
    public static final InterfaceC21252217zR meta_item_app_id;
    public static final InterfaceC21252217zR meta_item_type;

    @SerializedName("item_app_id")
    public String appId;

    @SerializedName("item_type")
    public int itemType;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LinkScreenCastInfo(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        getDataNode().initWith(reader, META);
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.ILinkScreenCastInfo
    public String getAppId() {
        return (String) getDataNode().get(meta_item_app_id, "");
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.ILinkScreenCastInfo
    public int getItemType() {
        return ((Integer) getDataNode().get(meta_item_type, 0)).intValue();
    }

    public void setAppId(String str) {
        getDataNode().set(meta_item_app_id, str);
    }

    public void setItemType(int i) {
        getDataNode().set(meta_item_type, Integer.valueOf(i));
    }

    public LinkScreenCastInfo() {
        super(ILinkScreenCastInfo.class);
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("item_app_id", 1, C260390A2g.LIZJ, null);
        meta_item_app_id = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("item_type", 2, C260330A2a.LIZJ, null);
        meta_item_type = c21247917yk2;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(LinkScreenCastInfo.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.InteractiveScreenCastInfo");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        META = new C21247817yj(LinkScreenCastInfo.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }
}
