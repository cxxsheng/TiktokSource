package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitModelStruct;
import com.ss.android.ugc.gamora.recorder.aicreation.multi_portrait.AiPortraitCellEnum;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GPq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C419350GPq {
    public final AiPortraitModelStruct LIZ;
    public final Integer LIZIZ;
    public final AiPortraitCellEnum LIZJ;

    public C419350GPq() {
        this(null, null, 7);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C419350GPq)) {
            return false;
        }
        C419350GPq c419350GPq = (C419350GPq) obj;
        return Intrinsics.areEqual(this.LIZ, c419350GPq.LIZ) && Intrinsics.areEqual(this.LIZIZ, c419350GPq.LIZIZ) && this.LIZJ == c419350GPq.LIZJ;
    }

    public final int hashCode() {
        AiPortraitModelStruct aiPortraitModelStruct = this.LIZ;
        int iHashCode = (aiPortraitModelStruct == null ? 0 : aiPortraitModelStruct.hashCode()) * 31;
        Integer num = this.LIZIZ;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        AiPortraitCellEnum aiPortraitCellEnum = this.LIZJ;
        return iHashCode2 + (aiPortraitCellEnum != null ? aiPortraitCellEnum.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Item(model=");
        sb.append(this.LIZ);
        sb.append(", imageDrawable=");
        sb.append(this.LIZIZ);
        sb.append(", cellStatus=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C419350GPq(AiPortraitModelStruct aiPortraitModelStruct, AiPortraitCellEnum aiPortraitCellEnum, int i) {
        aiPortraitModelStruct = (i & 1) != 0 ? null : aiPortraitModelStruct;
        aiPortraitCellEnum = (i & 4) != 0 ? null : aiPortraitCellEnum;
        this.LIZ = aiPortraitModelStruct;
        this.LIZIZ = null;
        this.LIZJ = aiPortraitCellEnum;
    }
}
