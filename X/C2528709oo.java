package X;

import Y.AObjectS15S0000000_5;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.tools.pbadapter.annotation.IgnoreProtoFieldCheck;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.09oo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2528709oo implements InterfaceC2508409lX {
    public static final C21247717yi i;

    @IgnoreProtoFieldCheck
    @SerializedName("user_id")
    public long a;

    @IgnoreProtoFieldCheck
    @SerializedName("open_id")
    public String b;

    @SerializedName("nickname")
    public String c;

    @SerializedName("score")
    public long d;

    @SerializedName("avatar_thumb")
    public IImageModel e;

    @SerializedName("avatar_medium")
    public IImageModel f;

    @SerializedName("avatar_large")
    public IImageModel g;
    public final transient ReflectiveFlexDataNode h;

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.h;
    }

    public C2528709oo() {
        this.b = "";
        this.c = "";
        this.h = new ReflectiveFlexDataNode(this);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("{user_id=");
        sb.append(this.a);
        sb.append(", nickname=");
        sb.append(this.c);
        sb.append(", score=");
        sb.append(this.d);
        sb.append(", avatar_thumb=");
        sb.append(this.e);
        sb.append(", avatar_medium=");
        sb.append(this.f);
        sb.append(", avatar_large=");
        sb.append(this.g);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    static {
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("user_id", 1, c0a2z, null);
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("open_id", 5000, c260390A2g, null);
        C21247917yk c21247917yk3 = new C21247917yk("nickname", 2, c260390A2g, null);
        C21247917yk c21247917yk4 = new C21247917yk("score", 3, c0a2z, null);
        C21247917yk c21247917yk5 = new C21247917yk("avatar_thumb", 4, new C21247617yh("webcast.data.Image"), new AObjectS15S0000000_5(296));
        int i2 = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk4, new C21247917yk("avatar_large", 6, new C21247617yh("webcast.data.Image"), new AObjectS15S0000000_5(299)), new C21247917yk("avatar_medium", 5, new C21247617yh("webcast.data.Image"), new AObjectS15S0000000_5(298)), c21247917yk, c21247917yk2, c21247917yk3, c21247917yk5};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(C2528709oo.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.im.KTVChallengeRankMessage.ChallengeRankUser");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i2];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i2++;
        } while (i2 < 7);
        i = new C21247717yi(C2528709oo.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C2528709oo(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.b = "";
        this.c = "";
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.h = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, i);
    }
}
