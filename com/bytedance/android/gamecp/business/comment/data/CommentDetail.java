package com.bytedance.android.gamecp.business.comment.data;

import X.C1607280rop;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C2512709mE;
import X.C2543109r8;
import X.C2546809rj;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.gamecp.host_api.model.user.User;
import com.bytedance.android.tools.pbadapter.annotation.IgnoreProtoFieldCheck;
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

@ProtoMessage("webcast.data.EvaluationDetail")
/* loaded from: classes51.dex */
public class CommentDetail implements InterfaceC2508409lX {
    public static final C21247717yi n;
    public int a;
    public Long b;
    public boolean c;
    public CommentGradeInfo d;
    public List<C2546809rj> e;
    public String f;

    @IgnoreProtoFieldCheck
    @SerializedName("user")
    public User g;

    @SerializedName("evaluation_info")
    public EvaluationInfo h;

    @SerializedName("user_extra")
    public C2512709mE i;

    @SerializedName("outside_comment_info")
    public List<ReplyInfo> j;

    @SerializedName("highlight_index_list")
    public List<C2543109r8> k;
    public final transient ReflectiveFlexDataNode l;

    /* renamed from: m, reason: collision with root package name */
    @SerializedName("game_user")
    public User f5381m;

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.l;
    }

    public final User LIZ() {
        User user = this.f5381m;
        if (user == null) {
            return this.g;
        }
        return user;
    }

    public CommentDetail() {
        this.a = 2;
        this.b = 0L;
        this.c = true;
        this.e = new ArrayList();
        this.k = new ArrayList();
        this.l = new ReflectiveFlexDataNode(this);
    }

    static {
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {new C21247917yk("highlight_index_list", 5, new C1607280rop(new C21247617yh("webcast.data.CommentHighlightIndex")), AFLambdaS301S0000000_5.get$arr$(30)), new C21247917yk("user_extra", 3, new C21247617yh("webcast.data.GameCPUserExtra"), AFLambdaS301S0000000_5.get$arr$(32)), new C21247917yk("game_user", 6, new C21247617yh("webcast.data.GameUser"), AFLambdaS301S0000000_5.get$arr$(29)), new C21247917yk("outside_comment_info", 4, new C1607280rop(new C21247617yh("webcast.data.CommentInfo")), AFLambdaS301S0000000_5.get$arr$(31)), new C21247917yk("evaluation_info", 2, new C21247617yh("webcast.data.EvaluationInfo"), AFLambdaS301S0000000_5.get$arr$(28))};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(CommentDetail.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.EvaluationDetail");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 5);
        n = new C21247717yi(CommentDetail.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    public final void LIZIZ(User user) {
        this.f5381m = user;
        this.g = user;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CommentDetail(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.a = 2;
        this.b = 0L;
        this.c = true;
        this.e = new ArrayList();
        this.k = new ArrayList();
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.l = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, n);
        if (this.j == null) {
            this.j = new ArrayList();
        }
        if (this.k == null) {
            this.k = new ArrayList();
        }
    }
}
