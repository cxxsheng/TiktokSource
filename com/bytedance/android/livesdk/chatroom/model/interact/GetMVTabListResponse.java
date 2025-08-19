package com.bytedance.android.livesdk.chatroom.model.interact;

import X.C07WH;
import X.C1607280rop;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C262180A9d;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.CachedModelProperty;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.api.linkmic_profit.GetMVTabListResponse.ResponseData")
@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public final class GetMVTabListResponse extends FlexModelBase<IGetMVTabListResponse> implements IGetMVTabListResponse, InterfaceC2508409lX, C07WH {
    public static final C262180A9d Companion = new C262180A9d();
    public static final InterfaceC21248117ym<GetMVTabListResponse> META;
    public static final InterfaceC21252217zR meta_default_tab;
    public static final InterfaceC21252217zR meta_tab_list;

    @SerializedName("default_tab")
    public final MVTab defaultTab;
    public CachedModelProperty<MVTab> defaultTabDelegate;

    @SerializedName("tab_list")
    public final List<MVTab> tabList;

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.IGetMVTabListResponse
    public MVTab getDefaultTab() {
        return this.defaultTabDelegate.getValue();
    }

    public GetMVTabListResponse() {
        super(IGetMVTabListResponse.class);
        InterfaceC21252217zR interfaceC21252217zR = meta_default_tab;
        this.defaultTabDelegate = new CachedModelProperty<>(getDataNode(), (C21247917yk) interfaceC21252217zR, new MVTab());
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.IGetMVTabListResponse
    public List<MVTab> getTabList() {
        return (List) getDataNode().get(meta_tab_list, CollectionsKt__CollectionsKt.emptyList());
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("tab_list", 1, new C1607280rop(new C21247617yh("webcast.api.linkmic_profit.MVTab")), AFLambdaS301S0000000_5.get$arr$(889));
        meta_tab_list = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("default_tab", 2, new C21247617yh("webcast.api.linkmic_profit.MVTab"), AFLambdaS301S0000000_5.get$arr$(888));
        meta_default_tab = c21247917yk2;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk2};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(GetMVTabListResponse.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.api.linkmic_profit.GetMVTabListResponse.ResponseData");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        META = new C21247817yj(GetMVTabListResponse.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public GetMVTabListResponse(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        InterfaceC21252217zR interfaceC21252217zR = meta_default_tab;
        this.defaultTabDelegate = new CachedModelProperty<>(getDataNode(), (C21247917yk) interfaceC21252217zR, new MVTab());
        getDataNode().initWith(reader, META);
    }
}
