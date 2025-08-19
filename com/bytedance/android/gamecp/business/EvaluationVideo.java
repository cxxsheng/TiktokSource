package com.bytedance.android.gamecp.business;

import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C2473709fw;
import X.C260330A2a;
import X.C260390A2g;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.gamecp.api.EvaluationVideo")
/* loaded from: classes51.dex */
public final class EvaluationVideo implements InterfaceC2508409lX {
    public static final C21247717yi g;

    @SerializedName("item_id")
    public String a;

    @SerializedName("author")
    public C2473709fw b;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String c;

    @SerializedName("cover_url")
    public String d;

    @SerializedName("digg_count")
    public Integer e;
    public final transient ReflectiveFlexDataNode f;

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.f;
    }

    public EvaluationVideo() {
        this.a = "";
        this.c = "";
        this.d = "";
        this.e = 0;
        this.f = new ReflectiveFlexDataNode(this);
    }

    static {
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {new C21247917yk("cover_url", 4, c260390A2g, null), new C21247917yk("item_id", 1, c260390A2g, null), new C21247917yk("digg_count", 5, C260330A2a.LIZJ, null), new C21247917yk("author", 2, new C21247617yh("webcast.gamecp.api.AuthorBriefInfo"), AFLambdaS301S0000000_5.get$arr$(12)), new C21247917yk(MiPushMessage.KEY_TITLE, 3, c260390A2g, null)};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(EvaluationVideo.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.gamecp.api.EvaluationVideo");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 5);
        g = new C21247717yi(EvaluationVideo.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public EvaluationVideo(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.a = "";
        this.c = "";
        this.d = "";
        this.e = 0;
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.f = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, g);
    }
}
