package X;

import com.bytedance.ies.fluent2.net.RequestType;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1AFH, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1AFH {
    public final Object LIZ;
    public final RequestType LIZIZ;
    public final Integer LIZJ;
    public int LIZLLL;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CacheOperateSource(source: ");
        sb.append(this.LIZ);
        sb.append(", trigger: ");
        sb.append(this.LIZIZ);
        sb.append(", monitorTriggerType: ");
        sb.append(this.LIZJ);
        sb.append(", opFlag: ");
        StringBuilder sb2 = new StringBuilder("");
        if ((this.LIZLLL & 1) == 1) {
            sb2.append("add");
        }
        if ((this.LIZLLL & 2) == 2) {
            if (sb2.length() > 0) {
                sb2.append("|");
            }
            sb2.append("delete");
        }
        if ((this.LIZLLL & 4) == 4) {
            if (sb2.length() > 0) {
                sb2.append("|");
            }
            sb2.append("refresh");
        }
        if ((this.LIZLLL & 8) == 8) {
            if (sb2.length() > 0) {
                sb2.append("|");
            }
            sb2.append("update");
        }
        if ((this.LIZLLL & 16) == 16) {
            if (sb2.length() > 0) {
                sb2.append("|");
            }
            sb2.append("move");
        }
        String string = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string, "opFlagStr.toString()");
        sb.append(string);
        sb.append(", origin: ");
        sb.append((Object) null);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1AFH(Object obj, RequestType requestType, Integer num) {
        this.LIZ = obj;
        this.LIZIZ = requestType;
        this.LIZJ = num;
    }
}
