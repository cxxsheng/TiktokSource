package com.bytedance.android.gamecp.business.comment.data;

import X.C0A2Z;
import X.C1607280rop;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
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

@ProtoMessage("webcast.game_evaluation.api.GetCommentListResponse.Data")
/* loaded from: classes51.dex */
public final class ReplyListResponseData implements InterfaceC2508409lX {
    public static final C21247717yi e;

    @SerializedName("total")
    public long a;

    @SerializedName("has_more")
    public boolean b;

    @SerializedName("comment_detail")
    public List<CommentReplyDetail> c;
    public final transient ReflectiveFlexDataNode d;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ReplyListResponseData(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.d = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, e);
        if (this.c == null) {
            this.c = new ArrayList();
        }
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.d;
    }

    public ReplyListResponseData() {
        this.d = new ReflectiveFlexDataNode(this);
    }

    static {
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {new C21247917yk("total", 1, C0A2Z.LIZJ, null), new C21247917yk("has_more", 2, C260360A2d.LIZJ, null), new C21247917yk("comment_detail", 3, new C1607280rop(new C21247617yh("webcast.data.CommentDetail")), AFLambdaS301S0000000_5.get$arr$(53))};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(ReplyListResponseData.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.game_evaluation.api.GetCommentListResponse.Data");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 3);
        e = new C21247717yi(ReplyListResponseData.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }
}
