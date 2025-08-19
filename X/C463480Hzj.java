package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.user.engagement.service.SysSuggestionService;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Hzj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C463480Hzj {
    public final SysSuggestionService.SuggestionType LIZ;
    public final boolean LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C463480Hzj)) {
            return false;
        }
        C463480Hzj c463480Hzj = (C463480Hzj) obj;
        return this.LIZ == c463480Hzj.LIZ && this.LIZIZ == c463480Hzj.LIZIZ && Intrinsics.areEqual(this.LIZJ, c463480Hzj.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c463480Hzj.LIZLLL);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        boolean z = this.LIZIZ;
        int i = z;
        if (z != 0) {
            i = 1;
        }
        int i2 = (iHashCode + i) * 31;
        String str = this.LIZJ;
        int iHashCode2 = (i2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZLLL;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DeviceTokenModel(suggestionType=");
        sb.append(this.LIZ);
        sb.append(", success=");
        sb.append(this.LIZIZ);
        sb.append(", token=");
        sb.append((Object) this.LIZJ);
        sb.append(", errorMsg=");
        sb.append((Object) this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C463480Hzj(SysSuggestionService.SuggestionType suggestionType, boolean z, String str, String str2) {
        Intrinsics.checkNotNullParameter(suggestionType, "suggestionType");
        this.LIZ = suggestionType;
        this.LIZIZ = z;
        this.LIZJ = str;
        this.LIZLLL = str2;
    }

    public /* synthetic */ C463480Hzj(SysSuggestionService.SuggestionType suggestionType, boolean z, String str, String str2, int i) {
        this(suggestionType, z, (i & 4) != 0 ? null : str, (i & 8) != 0 ? null : str2);
    }
}
