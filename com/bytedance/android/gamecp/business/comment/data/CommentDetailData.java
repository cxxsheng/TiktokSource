package com.bytedance.android.gamecp.business.comment.data;

import X.C0A2Z;
import X.C1607280rop;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C2458509dU;
import X.C2546809rj;
import X.C260360A2d;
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

@ProtoMessage("webcast.game_evaluation.api.GetEvaluationListResponse.Data")
/* loaded from: classes51.dex */
public final class CommentDetailData implements InterfaceC2508409lX {
    public static final C21247717yi j;

    @SerializedName("total")
    public Long a;

    @SerializedName("has_more")
    public Boolean b;

    @SerializedName("evaluation_detail")
    public List<? extends CommentDetail> c;

    @SerializedName("user_evaluation_detail")
    public List<? extends CommentDetail> d;

    @SerializedName("comment_entrance_info")
    public CommentEntranceInfo e;

    @SerializedName("grade_info")
    public CommentGradeInfo f;

    @SerializedName("tag_list")
    public List<C2546809rj> g;

    @SerializedName("comment_nps_entrance")
    public C2458509dU h;
    public final transient ReflectiveFlexDataNode i;

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.i;
    }

    public CommentDetailData() {
        this.a = 0L;
        this.b = Boolean.FALSE;
        this.g = new ArrayList();
        this.i = new ReflectiveFlexDataNode(this);
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("total", 1, C0A2Z.LIZJ, null);
        C21247917yk c21247917yk2 = new C21247917yk("has_more", 2, C260360A2d.LIZJ, null);
        C21247917yk c21247917yk3 = new C21247917yk("evaluation_detail", 3, new C1607280rop(new C21247617yh("webcast.data.EvaluationDetail")), AFLambdaS301S0000000_5.get$arr$(37));
        C21247917yk c21247917yk4 = new C21247917yk("user_evaluation_detail", 4, new C1607280rop(new C21247617yh("webcast.data.EvaluationDetail")), AFLambdaS301S0000000_5.get$arr$(40));
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, new C21247917yk("comment_entrance_info", 5, new C21247617yh("webcast.data.CommentEntranceInfo"), AFLambdaS301S0000000_5.get$arr$(35)), new C21247917yk("tag_list", 6, new C1607280rop(new C21247617yh("webcast.data.CommentPrimaryTag")), AFLambdaS301S0000000_5.get$arr$(39)), c21247917yk3, new C21247917yk("grade_info", 7, new C21247617yh("webcast.data.GradeInfo"), AFLambdaS301S0000000_5.get$arr$(38)), c21247917yk2, new C21247917yk("comment_nps_entrance", 8, new C21247617yh("webcast.game_evaluation.api.CommentNpsEntrance"), AFLambdaS301S0000000_5.get$arr$(36)), c21247917yk4};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(CommentDetailData.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.game_evaluation.api.GetEvaluationListResponse.Data");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 8);
        j = new C21247717yi(CommentDetailData.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CommentDetailData(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.a = 0L;
        this.b = Boolean.FALSE;
        this.g = new ArrayList();
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.i = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, j);
        if (this.c == null) {
            this.c = new ArrayList();
        }
        if (this.d == null) {
            this.d = new ArrayList();
        }
        if (this.g == null) {
            this.g = new ArrayList();
        }
    }
}
