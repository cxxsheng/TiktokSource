package com.bytedance.android.gamecp.business.comment.data;

import X.C0A2Z;
import X.C1607280rop;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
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
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.game_evaluation.api.MakeCommentResponse.Data")
/* loaded from: classes51.dex */
public final class MakeCommentResponse implements InterfaceC2508409lX {
    public static final C21247717yi f;

    @SerializedName("evaluation_id")
    public long a;

    @SerializedName("audit_status")
    public int b;

    @SerializedName("audit_toast")
    public String c;

    @SerializedName("user_evaluation_detail")
    public List<? extends CommentDetail> d;
    public final transient ReflectiveFlexDataNode e;

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.e;
    }

    public MakeCommentResponse() {
        this.c = "";
        this.e = new ReflectiveFlexDataNode(this);
    }

    static {
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {new C21247917yk("evaluation_id", 1, C0A2Z.LIZJ, null), new C21247917yk("audit_toast", 3, C260390A2g.LIZJ, null), new C21247917yk("audit_status", 2, C260330A2a.LIZJ, null), new C21247917yk("user_evaluation_detail", 5, new C1607280rop(new C21247617yh("webcast.data.EvaluationDetail")), AFLambdaS301S0000000_5.get$arr$(49))};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(MakeCommentResponse.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.game_evaluation.api.MakeCommentResponse.Data");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 4);
        f = new C21247717yi(MakeCommentResponse.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MakeCommentResponse(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.c = "";
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.e = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, f);
        if (this.d == null) {
            this.d = new ArrayList();
        }
    }
}
