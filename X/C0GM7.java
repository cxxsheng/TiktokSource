package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GM7, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C0GM7 {
    public final String LIZ;
    public final List<String> LIZIZ;
    public final String LIZJ;
    public final Function0<Unit> LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0GM7)) {
            return false;
        }
        C0GM7 c0gm7 = (C0GM7) obj;
        return Intrinsics.areEqual(this.LIZ, c0gm7.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0gm7.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0gm7.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c0gm7.LIZLLL);
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31;
        String str = this.LIZJ;
        return ((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.LIZLLL.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AIGCLoraUnifyToEditPageJumperBizData(modelId=");
        sb.append(this.LIZ);
        sb.append(", portraitCoverUrl=");
        sb.append(this.LIZIZ);
        sb.append(", loadingCover=");
        sb.append(this.LIZJ);
        sb.append(", actionAfterJump2Edit=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0GM7(String modelId, List<String> portraitCoverUrl, String str, Function0<Unit> actionAfterJump2Edit) {
        Intrinsics.checkNotNullParameter(modelId, "modelId");
        Intrinsics.checkNotNullParameter(portraitCoverUrl, "portraitCoverUrl");
        Intrinsics.checkNotNullParameter(actionAfterJump2Edit, "actionAfterJump2Edit");
        this.LIZ = modelId;
        this.LIZIZ = portraitCoverUrl;
        this.LIZJ = str;
        this.LIZLLL = actionAfterJump2Edit;
    }

    public /* synthetic */ C0GM7(String str, List list, String str2, int i) {
        this(str, (List<String>) list, (i & 4) != 0 ? null : str2, (i & 8) != 0 ? AFLambdaS305S0000000_9.get$arr$(566) : null);
    }
}
