package X;

import com.bytedance.android.xrsdk.api.model.XrChatMsgType;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import java.util.UUID;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xNx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1821260xNx {
    public final Long LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final long LIZLLL;
    public final int LJ;
    public Object LJFF;
    public final long LJI;
    public int LJII;
    public final boolean LJIIIIZZ;
    public final String LJIIIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1821260xNx)) {
            return false;
        }
        C1821260xNx c1821260xNx = (C1821260xNx) obj;
        return Intrinsics.areEqual(this.LIZ, c1821260xNx.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1821260xNx.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1821260xNx.LIZJ) && this.LIZLLL == c1821260xNx.LIZLLL && this.LJ == c1821260xNx.LJ && Intrinsics.areEqual(this.LJFF, c1821260xNx.LJFF) && this.LJI == c1821260xNx.LJI && this.LJII == c1821260xNx.LJII && this.LJIIIIZZ == c1821260xNx.LJIIIIZZ && Intrinsics.areEqual(this.LJIIIZ, c1821260xNx.LJIIIZ);
    }

    public final int hashCode() {
        Long l = this.LIZ;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZJ;
        int iHashCode3 = str2 == null ? 0 : str2.hashCode();
        long j = this.LIZLLL;
        int i = (((((iHashCode2 + iHashCode3) * 31) + ((int) (j ^ (j >>> 32)))) * 31) + this.LJ) * 31;
        Object obj = this.LJFF;
        int iHashCode4 = obj == null ? 0 : obj.hashCode();
        long j2 = this.LJI;
        int i2 = (((((((i + iHashCode4) * 31) + ((int) (j2 ^ (j2 >>> 32)))) * 31) + this.LJII) * 31) + (this.LJIIIIZZ ? 1231 : 1237)) * 31;
        String str3 = this.LJIIIZ;
        return i2 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("XrChatMsgModel(uid=");
        sb.append(this.LIZ);
        sb.append(", secUid=");
        sb.append(this.LIZIZ);
        sb.append(", uuid=");
        sb.append(this.LIZJ);
        sb.append(", msgId=");
        sb.append(this.LIZLLL);
        sb.append(", msgType=");
        sb.append(this.LJ);
        sb.append(", msgContent=");
        sb.append(this.LJFF);
        sb.append(", showTime=");
        sb.append(this.LJI);
        sb.append(", gravity=");
        sb.append(this.LJII);
        sb.append(", needRecord=");
        sb.append(this.LJIIIIZZ);
        sb.append(", conversationId=");
        sb.append(this.LJIIIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1821260xNx(Long l, String str, String str2, long j, int i, Object obj, String str3, int i2) {
        long j2;
        int i3;
        l = (i2 & 1) != 0 ? -1L : l;
        str = (i2 & 2) != 0 ? "" : str;
        str2 = (i2 & 4) != 0 ? UUID.randomUUID().toString() : str2;
        j = (i2 & 8) != 0 ? -1L : j;
        i = (i2 & 16) != 0 ? XrChatMsgType.UNKNOWN.getValue() : i;
        if ((i2 & 64) != 0) {
            j2 = PageSessionHandleDelay.DEFAULT;
        } else {
            j2 = 0;
        }
        if ((i2 & 128) != 0) {
            i3 = 48;
        } else {
            i3 = 0;
        }
        boolean z = (i2 & 256) != 0;
        str3 = (i2 & 512) != 0 ? null : str3;
        this.LIZ = l;
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = j;
        this.LJ = i;
        this.LJFF = obj;
        this.LJI = j2;
        this.LJII = i3;
        this.LJIIIIZZ = z;
        this.LJIIIZ = str3;
    }
}
