package com.bytedance.android.live.ktv.common.model.api;

import X.C0A2Z;
import X.C1607300ror;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260390A2g;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes51.dex */
public final class MultiChorusSongListItem implements InterfaceC2508409lX {
    public static final C21247717yi d;
    public final transient ReflectiveFlexDataNode a;

    @SerializedName("user_base_map")
    public Map<Long, MultiChorusUserBase> b;

    @SerializedName("open_user_base_map")
    public Map<String, MultiChorusUserBase> c;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MultiChorusSongListItem(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.a = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, d);
        if (this.b == null) {
            this.b = new LinkedHashMap();
        }
        if (this.c == null) {
            this.c = new LinkedHashMap();
        }
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.a;
    }

    public MultiChorusSongListItem() {
        this.a = new ReflectiveFlexDataNode(this);
    }

    static {
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {new C21247917yk("open_user_base_map", 5000, new C1607300ror(C260390A2g.LIZJ, new C21247617yh("webcast.data.MultiChorusUserBase")), AFLambdaS301S0000000_5.get$arr$(522)), new C21247917yk("user_base_map", 1, new C1607300ror(C0A2Z.LIZJ, new C21247617yh("webcast.data.MultiChorusUserBase")), AFLambdaS301S0000000_5.get$arr$(523))};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(MultiChorusSongListItem.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.MultiChorusSongListItem");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        d = new C21247717yi(MultiChorusSongListItem.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }
}
