package com.bytedance.android.gamecp.host_api.model.introducecard;

import X.C1607280rop;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260330A2a;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.gamecp.api.FeaturedContent")
/* loaded from: classes51.dex */
public class FeatureContent implements InterfaceC2508409lX {
    public static final C21247717yi b;
    public final transient ReflectiveFlexDataNode a;

    @SerializedName("contents")
    public List<Content> contentList;

    @SerializedName("rotation_time")
    public Integer rotationTime;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FeatureContent(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.a = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, b);
        if (this.contentList == null) {
            this.contentList = new ArrayList();
        }
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.a;
    }

    public FeatureContent() {
        this.a = new ReflectiveFlexDataNode(this);
    }

    static {
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {new C21247917yk("rotation_time", 1, C260330A2a.LIZJ, null), new C21247917yk("contents", 2, new C1607280rop(new C21247617yh("webcast.gamecp.api.Content")), AFLambdaS301S0000000_5.get$arr$(99))};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(FeatureContent.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.gamecp.api.FeaturedContent");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        b = new C21247717yi(FeatureContent.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }
}
