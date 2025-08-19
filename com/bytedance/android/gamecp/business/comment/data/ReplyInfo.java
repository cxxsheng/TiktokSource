package com.bytedance.android.gamecp.business.comment.data;

import X.C0A2Z;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C2512709mE;
import X.C260330A2a;
import X.C260360A2d;
import X.C260390A2g;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.gamecp.host_api.model.user.User;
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

@ProtoMessage("webcast.data.CommentInfo")
/* loaded from: classes51.dex */
public final class ReplyInfo implements InterfaceC2508409lX {
    public static final C21247717yi r;

    @SerializedName("comment_id")
    public String a;

    @SerializedName("eval_id")
    public String b;

    @SerializedName("game_id")
    public String c;

    @SerializedName("layer")
    public long d;

    @SerializedName("game_user")
    public User e;

    @SerializedName("reply_to_comment_id")
    public String f;

    @SerializedName("reply_to_game_user")
    public User g;

    @SerializedName("reply_to_reply_id")
    public String h;

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public String i;

    @SerializedName("create_time")
    public long j;

    @SerializedName("like_count")
    public long k;

    @SerializedName("comment_count")
    public long l;

    /* renamed from: m, reason: collision with root package name */
    @SerializedName("relation_type_flag")
    public long f5387m;

    @SerializedName("comment_status")
    public int n;

    @SerializedName("user_extra")
    public C2512709mE o;

    @SerializedName("is_own_reply")
    public Boolean p;
    public final transient ReflectiveFlexDataNode q;

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.q;
    }

    public ReplyInfo() {
        this.a = "";
        this.b = "";
        this.f = "";
        this.h = "";
        this.n = -1;
        this.p = Boolean.FALSE;
        this.q = new ReflectiveFlexDataNode(this);
    }

    static {
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("comment_id", 1, c260390A2g, null);
        C21247917yk c21247917yk2 = new C21247917yk("eval_id", 2, c260390A2g, null);
        C21247917yk c21247917yk3 = new C21247917yk("game_id", 3, c260390A2g, null);
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk4 = new C21247917yk("layer", 4, c0a2z, null);
        C21247917yk c21247917yk5 = new C21247917yk("game_user", 16, new C21247617yh("webcast.data.GameUser"), AFLambdaS301S0000000_5.get$arr$(50));
        C21247917yk c21247917yk6 = new C21247917yk("reply_to_comment_id", 6, c260390A2g, null);
        C21247917yk c21247917yk7 = new C21247917yk("reply_to_game_user", 17, new C21247617yh("webcast.data.GameUser"), AFLambdaS301S0000000_5.get$arr$(51));
        C21247917yk c21247917yk8 = new C21247917yk("reply_to_reply_id", 8, c260390A2g, null);
        C21247917yk c21247917yk9 = new C21247917yk(MiPushMessage.KEY_CONTENT, 9, c260390A2g, null);
        C21247917yk c21247917yk10 = new C21247917yk("create_time", 10, c0a2z, null);
        C21247917yk c21247917yk11 = new C21247917yk("like_count", 11, c0a2z, null);
        C21247917yk c21247917yk12 = new C21247917yk("comment_count", 12, c0a2z, null);
        C21247917yk c21247917yk13 = new C21247917yk("relation_type_flag", 13, c0a2z, null);
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk12, c21247917yk8, c21247917yk11, c21247917yk2, c21247917yk10, c21247917yk, c21247917yk6, new C21247917yk("comment_status", 14, C260330A2a.LIZJ, null), c21247917yk4, c21247917yk7, c21247917yk9, c21247917yk13, new C21247917yk("is_own_reply", 18, C260360A2d.LIZJ, null), new C21247917yk("user_extra", 15, new C21247617yh("webcast.data.GameCPUserExtra"), AFLambdaS301S0000000_5.get$arr$(52)), c21247917yk5, c21247917yk3};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(ReplyInfo.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.CommentInfo");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 16);
        r = new C21247717yi(ReplyInfo.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ReplyInfo(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.a = "";
        this.b = "";
        this.f = "";
        this.h = "";
        this.n = -1;
        this.p = Boolean.FALSE;
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.q = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, r);
    }
}
