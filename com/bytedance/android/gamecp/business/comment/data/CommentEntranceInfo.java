package com.bytedance.android.gamecp.business.comment.data;

import X.C1607280rop;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C2470109fM;
import X.C2532409pP;
import X.C2542209qz;
import X.C2542509r2;
import X.C260360A2d;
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

@ProtoMessage("webcast.data.CommentEntranceInfo")
/* loaded from: classes51.dex */
public final class CommentEntranceInfo implements InterfaceC2508409lX {
    public static final C21247717yi l;

    @SerializedName("score_guide_prompt")
    public String a;

    @SerializedName("content_guide_prompt")
    public String b;

    @SerializedName("show_entrance")
    public Boolean c;

    @SerializedName("device_series")
    public String d;

    @SerializedName("char_num_check_prompt")
    public C2532409pP e;

    @SerializedName("first_make_comment_guide")
    public C2542509r2 f;

    @SerializedName("score_guide")
    public C2470109fM g;

    @SerializedName("make_comment_guide_tag_list")
    public List<String> h;

    @SerializedName("game_info")
    public C2542209qz i;

    @SerializedName("user_score_evaluation")
    public EvaluationInfo j;
    public final transient ReflectiveFlexDataNode k;

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.k;
    }

    public CommentEntranceInfo() {
        this.a = "";
        this.b = "";
        this.c = Boolean.FALSE;
        this.d = "";
        this.k = new ReflectiveFlexDataNode(this);
    }

    static {
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("score_guide_prompt", 1, c260390A2g, null);
        C21247917yk c21247917yk2 = new C21247917yk("content_guide_prompt", 2, c260390A2g, null);
        C21247917yk c21247917yk3 = new C21247917yk("show_entrance", 3, C260360A2d.LIZJ, null);
        C21247917yk c21247917yk4 = new C21247917yk("device_series", 4, c260390A2g, null);
        C21247917yk c21247917yk5 = new C21247917yk("char_num_check_prompt", 5, new C21247617yh("webcast.data.CharNumCheckPrompt"), AFLambdaS301S0000000_5.get$arr$(41));
        C21247917yk c21247917yk6 = new C21247917yk("first_make_comment_guide", 6, new C21247617yh("webcast.data.FirstMakeCommentGuide"), AFLambdaS301S0000000_5.get$arr$(42));
        C21247917yk c21247917yk7 = new C21247917yk("score_guide", 7, new C21247617yh("webcast.data.ScoreGuide"), AFLambdaS301S0000000_5.get$arr$(44));
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {new C21247917yk("make_comment_guide_tag_list", 8, new C1607280rop(c260390A2g), null), c21247917yk, new C21247917yk("user_score_evaluation", 10, new C21247617yh("webcast.data.EvaluationInfo"), AFLambdaS301S0000000_5.get$arr$(45)), c21247917yk2, c21247917yk5, c21247917yk7, c21247917yk3, new C21247917yk("game_info", 9, new C21247617yh("webcast.data.CommentGameInfo"), AFLambdaS301S0000000_5.get$arr$(43)), c21247917yk4, c21247917yk6};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(CommentEntranceInfo.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.CommentEntranceInfo");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 10);
        l = new C21247717yi(CommentEntranceInfo.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CommentEntranceInfo(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.a = "";
        this.b = "";
        this.c = Boolean.FALSE;
        this.d = "";
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.k = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, l);
        if (this.h == null) {
            this.h = new ArrayList();
        }
    }
}
