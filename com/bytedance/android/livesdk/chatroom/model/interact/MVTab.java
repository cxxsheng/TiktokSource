package com.bytedance.android.livesdk.chatroom.model.interact;

import X.C07WH;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C260390A2g;
import X.C262170A9c;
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

@ProtoMessage("webcast.api.linkmic_profit.MVTab")
@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public final class MVTab extends FlexModelBase<IMVTab> implements IMVTab, InterfaceC2508409lX, C07WH {
    public static final C262170A9c Companion = new C262170A9c();
    public static final InterfaceC21248117ym<MVTab> META;
    public static final InterfaceC21252217zR meta_id;
    public static final InterfaceC21252217zR meta_name;

    @SerializedName("id")
    public final String id;

    @SerializedName("name")
    public final String name;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MVTab(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        getDataNode().initWith(reader, META);
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.IMVTab
    public String getId() {
        return (String) getDataNode().get(meta_id, "");
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.IMVTab
    public String getName() {
        return (String) getDataNode().get(meta_name, "");
    }

    public MVTab() {
        super(IMVTab.class);
    }

    static {
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("id", 1, c260390A2g, null);
        meta_id = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("name", 2, c260390A2g, null);
        meta_name = c21247917yk2;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(MVTab.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.api.linkmic_profit.MVTab");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        META = new C21247817yj(MVTab.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }
}
