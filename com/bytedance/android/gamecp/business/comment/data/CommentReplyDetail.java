package com.bytedance.android.gamecp.business.comment.data;

import X.C1607280rop;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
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

@ProtoMessage("webcast.data.CommentDetail")
/* loaded from: classes51.dex */
public final class CommentReplyDetail implements InterfaceC2508409lX {
    public static final C21247717yi n;
    public int a;
    public CommentDetail b;
    public long c;
    public boolean d;
    public boolean e;
    public int f;
    public int g;
    public boolean h;
    public boolean i;
    public boolean j;

    @SerializedName("comment_info")
    public ReplyInfo k;

    @SerializedName("out_side_comment_info")
    public List<ReplyInfo> l;

    /* renamed from: m, reason: collision with root package name */
    public final transient ReflectiveFlexDataNode f5382m;

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.f5382m;
    }

    public CommentReplyDetail() {
        this.a = 1;
        this.f5382m = new ReflectiveFlexDataNode(this);
    }

    static {
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {new C21247917yk("out_side_comment_info", 2, new C1607280rop(new C21247617yh("webcast.data.CommentInfo")), AFLambdaS301S0000000_5.get$arr$(48)), new C21247917yk("comment_info", 1, new C21247617yh("webcast.data.CommentInfo"), AFLambdaS301S0000000_5.get$arr$(47))};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(CommentReplyDetail.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.CommentDetail");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        n = new C21247717yi(CommentReplyDetail.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CommentReplyDetail(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.a = 1;
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.f5382m = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, n);
        if (this.l == null) {
            this.l = new ArrayList();
        }
    }
}
