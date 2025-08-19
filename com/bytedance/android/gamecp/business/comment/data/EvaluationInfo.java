package com.bytedance.android.gamecp.business.comment.data;

import X.C0A2Z;
import X.C1607280rop;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260360A2d;
import X.C260370A2e;
import X.C260390A2g;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.gamecp.host_api.model.ImageModelLive;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.AFLambdaS337S0000000_39;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.data.EvaluationInfo")
/* loaded from: classes35.dex */
public final class EvaluationInfo implements InterfaceC2508409lX {
    public static final C21247717yi q;

    @SerializedName("evaluation_id")
    public long a;

    @SerializedName("eval_id")
    public String b;

    @SerializedName("game_id")
    public String c;

    @SerializedName("evaluation_type")
    public long d;

    @SerializedName("score")
    public double e;

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public String f;

    @SerializedName("image_list")
    public List<ImageModelLive> g;

    @SerializedName("submit_time")
    public long h;

    @SerializedName("like_count")
    public long i;

    @SerializedName("bury_count")
    public long j;

    @SerializedName("relation_type_flag")
    public long k;

    @SerializedName("comment_count")
    public long l;

    /* renamed from: m, reason: collision with root package name */
    @SerializedName("device_series")
    public String f5383m;

    @SerializedName("selected")
    public boolean n;

    @SerializedName("is_own_evaluation")
    public Boolean o;
    public final transient ReflectiveFlexDataNode p;

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.p;
    }

    public EvaluationInfo() {
        this.b = "";
        this.c = "";
        this.f = "";
        this.f5383m = "";
        this.o = Boolean.FALSE;
        this.p = new ReflectiveFlexDataNode(this);
    }

    static {
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("evaluation_id", 1, c0a2z, null);
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("eval_id", 11, c260390A2g, null);
        C21247917yk c21247917yk3 = new C21247917yk("game_id", 2, c260390A2g, null);
        C21247917yk c21247917yk4 = new C21247917yk("evaluation_type", 3, c0a2z, null);
        C21247917yk c21247917yk5 = new C21247917yk("score", 4, C260370A2e.LIZJ, null);
        C21247917yk c21247917yk6 = new C21247917yk(MiPushMessage.KEY_CONTENT, 5, c260390A2g, null);
        C21247917yk c21247917yk7 = new C21247917yk("image_list", 12, new C1607280rop(new C21247617yh("webcast.data.Image")), AFLambdaS337S0000000_39.get$arr$(21));
        C21247917yk c21247917yk8 = new C21247917yk("submit_time", 7, c0a2z, null);
        C21247917yk c21247917yk9 = new C21247917yk("like_count", 8, c0a2z, null);
        C21247917yk c21247917yk10 = new C21247917yk("bury_count", 16, c0a2z, null);
        C21247917yk c21247917yk11 = new C21247917yk("relation_type_flag", 9, c0a2z, null);
        C21247917yk c21247917yk12 = new C21247917yk("comment_count", 10, c0a2z, null);
        C21247917yk c21247917yk13 = new C21247917yk("device_series", 13, c260390A2g, null);
        C260360A2d c260360A2d = C260360A2d.LIZJ;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk12, c21247917yk, c21247917yk9, c21247917yk2, c21247917yk8, c21247917yk4, c21247917yk6, c21247917yk11, c21247917yk13, c21247917yk5, c21247917yk10, new C21247917yk("is_own_evaluation", 17, c260360A2d, null), new C21247917yk("selected", 14, c260360A2d, null), c21247917yk3, c21247917yk7};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(EvaluationInfo.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.EvaluationInfo");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 15);
        q = new C21247717yi(EvaluationInfo.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public EvaluationInfo(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.b = "";
        this.c = "";
        this.f = "";
        this.f5383m = "";
        this.o = Boolean.FALSE;
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.p = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, q);
        if (this.g == null) {
            this.g = new ArrayList();
        }
    }
}
