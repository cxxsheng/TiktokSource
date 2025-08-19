package X;

import Y.AObjectS332S0100000_43;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.im.PreviewCommentSyncData")
/* renamed from: X.09dd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2459409dd implements InterfaceC2508409lX {
    public static final C21247717yi e;
    public final transient ReflectiveFlexDataNode a;

    @SerializedName("hot_comment")
    public String b;

    @SerializedName("hot_comment_time")
    public long c;

    @SerializedName("hot_comment_sequence_id")
    public long d;

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.a;
    }

    public C2459409dd() {
        this.a = new ReflectiveFlexDataNode(this);
        this.b = "";
    }

    public final int hashCode() {
        int iHashCode;
        String str = this.b;
        if (str != null) {
            iHashCode = str.hashCode();
        } else {
            iHashCode = 0;
        }
        long j = this.d;
        return (iHashCode * 31) + ((int) (j ^ (j >>> 32)));
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("hot_comment", 1, C260390A2g.LIZJ, null);
        C0A2Z c0a2z = C0A2Z.LIZJ;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, new C21247917yk("hot_comment_sequence_id", 3, c0a2z, null), new C21247917yk("hot_comment_time", 2, c0a2z, null)};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(C2459409dd.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.im.PreviewCommentSyncData");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 3);
        e = new C21247717yi(C2459409dd.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PreviewCommentSyncData{ hotComment =");
        sb.append(this.b);
        sb.append(" createTime = ");
        sb.append(this.c);
        sb.append(" seqId = ");
        sb.append(this.d);
        sb.append(" isShowing ");
        sb.append(false);
        sb.append(" showTime = ");
        sb.append(0L);
        sb.append(" stopTime = ");
        sb.append(0L);
        sb.append(" hideReason = ");
        sb.append(0);
        sb.append(" count = ");
        sb.append(0);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C2459409dd(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.a = reflectiveFlexDataNode;
        this.b = "";
        reflectiveFlexDataNode.initWith(reader, e);
    }

    public final boolean equals(Object obj) {
        Class<?> cls;
        if (this == obj) {
            return true;
        }
        if (obj != null) {
            cls = obj.getClass();
        } else {
            cls = null;
        }
        if (!Intrinsics.areEqual(C2459409dd.class, cls)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.bytedance.android.livesdkapi.depend.message.PreviewCommentSyncData");
        C2459409dd c2459409dd = (C2459409dd) obj;
        if (Intrinsics.areEqual(this.b, c2459409dd.b) && this.d == c2459409dd.d) {
            return true;
        }
        return false;
    }
}
