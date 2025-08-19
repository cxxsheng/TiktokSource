package com.bytedance.android.livesdk.ktvimpl.multichorus.model;

import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260330A2a;
import X.C260390A2g;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes51.dex */
public final class FinishMultiChorusContent implements InterfaceC2508409lX {
    public static final C21247717yi e;
    public final transient ReflectiveFlexDataNode a;

    @SerializedName("common")
    public MultiChorusCommonContent b;

    @SerializedName("finish_reason")
    public int c;

    @SerializedName("toast")
    public String d;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FinishMultiChorusContent(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.a = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, e);
    }

    public final MultiChorusCommonContent getCommonContent() {
        return this.b;
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.a;
    }

    public final int getFinishReason() {
        return this.c;
    }

    public final String getToast() {
        return this.d;
    }

    public FinishMultiChorusContent() {
        this.a = new ReflectiveFlexDataNode(this);
    }

    static {
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {new C21247917yk("toast", 3, C260390A2g.LIZJ, null), new C21247917yk("finish_reason", 2, C260330A2a.LIZJ, null), new C21247917yk("common", 1, new C21247617yh("webcast.data.MultiChorusCommonContent"), AFLambdaS301S0000000_5.get$arr$(1157))};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(FinishMultiChorusContent.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.FinishMultiChorusContent");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 3);
        e = new C21247717yi(FinishMultiChorusContent.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }
}
