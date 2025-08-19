package com.bytedance.android.gamecp.business.comment.data;

import X.C1607280rop;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C2541509qs;
import X.C260370A2e;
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

@ProtoMessage("webcast.data.GradeInfo")
/* loaded from: classes51.dex */
public final class CommentGradeInfo implements InterfaceC2508409lX {
    public static final C21247717yi e;

    @SerializedName("avg_grade")
    public double a;

    @SerializedName("version_grade")
    public double b;

    @SerializedName("star_groups")
    public List<C2541509qs> c;
    public final transient ReflectiveFlexDataNode d;

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.d;
    }

    public CommentGradeInfo() {
        this.a = -1.0d;
        this.b = -1.0d;
        this.d = new ReflectiveFlexDataNode(this);
    }

    static {
        C260370A2e c260370A2e = C260370A2e.LIZJ;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {new C21247917yk("star_groups", 3, new C1607280rop(new C21247617yh("webcast.data.StarGroup")), AFLambdaS301S0000000_5.get$arr$(46)), new C21247917yk("avg_grade", 1, c260370A2e, null), new C21247917yk("version_grade", 2, c260370A2e, null)};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(CommentGradeInfo.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.GradeInfo");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 3);
        e = new C21247717yi(CommentGradeInfo.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CommentGradeInfo(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.a = -1.0d;
        this.b = -1.0d;
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.d = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, e);
        if (this.c == null) {
            this.c = new ArrayList();
        }
    }
}
