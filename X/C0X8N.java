package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.danmaku.blocking.ModifyType;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0X8N, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0X8N implements InterfaceC848240X9f {
    public final ModifyType LIZ;
    public final String LIZIZ;
    public final String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0X8N)) {
            return false;
        }
        C0X8N c0x8n = (C0X8N) obj;
        return this.LIZ == c0x8n.LIZ && Intrinsics.areEqual(this.LIZIZ, c0x8n.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0x8n.LIZJ);
    }

    @Override // X.InterfaceC848240X9f
    public final String getEnterMethod() {
        return null;
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZJ;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BlockingWordModifyAction(modifyType=");
        sb.append(this.LIZ);
        sb.append(", origin=");
        sb.append(this.LIZIZ);
        sb.append(", text=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public static C0X8N LIZ(C0X8N c0x8n, String str) {
        ModifyType modifyType = c0x8n.LIZ;
        String str2 = c0x8n.LIZIZ;
        Intrinsics.checkNotNullParameter(modifyType, "modifyType");
        return new C0X8N(modifyType, str2, str);
    }

    public C0X8N(ModifyType modifyType, String str, String str2) {
        Intrinsics.checkNotNullParameter(modifyType, "modifyType");
        this.LIZ = modifyType;
        this.LIZIZ = str;
        this.LIZJ = str2;
    }

    public /* synthetic */ C0X8N(ModifyType modifyType, String str, String str2, int i) {
        this(modifyType, (i & 2) != 0 ? null : str, (i & 4) != 0 ? null : str2);
    }
}
