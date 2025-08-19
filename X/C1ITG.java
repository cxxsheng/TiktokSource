package X;

import androidx.core.view.MotionEventCompat;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1ITG, reason: invalid class name */
/* loaded from: classes49.dex */
public final class C1ITG {
    public final int LIZ;
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1ITG)) {
            return false;
        }
        C1ITG c1itg = (C1ITG) obj;
        return this.LIZ == c1itg.LIZ && Intrinsics.areEqual(this.LIZIZ, c1itg.LIZIZ);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        String str = this.LIZIZ;
        return i + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        String str;
        StringBuilder sb = StringBuilderCache.get();
        sb.append('(');
        switch (this.LIZ) {
            case 0:
                str = "Identifier";
                break;
            case 1:
                str = "String";
                break;
            case 2:
                str = "Number";
                break;
            case 3:
                str = "Minus";
                break;
            case 4:
                str = "Plus";
                break;
            case 5:
                str = "Asterisk";
                break;
            case 6:
                str = "Slash";
                break;
            case 7:
                str = "Percent";
                break;
            case 8:
            case 31:
            default:
                str = "UNKNOWN";
                break;
            case 9:
                str = "Less";
                break;
            case 10:
                str = "LessEqual";
                break;
            case 11:
                str = "Greater";
                break;
            case 12:
                str = "GreaterEqual";
                break;
            case 13:
                str = "Equal";
                break;
            case 14:
                str = "NotEqual";
                break;
            case 15:
                str = "LogicNot";
                break;
            case 16:
                str = "LogicAnd";
                break;
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                str = "LogicOr";
                break;
            case 18:
                str = "BitNot";
                break;
            case 19:
                str = "BitAnd";
                break;
            case 20:
                str = "BitOr";
                break;
            case 21:
                str = "BitXor";
                break;
            case MotionEventCompat.AXIS_GAS /* 22 */:
                str = "Dot";
                break;
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                str = "Comma";
                break;
            case 24:
                str = "LeftParen";
                break;
            case MotionEventCompat.AXIS_TILT /* 25 */:
                str = "RightParen";
                break;
            case 26:
                str = "LeftBracket";
                break;
            case GsonReflectExperiment.GSON_REDEX_CACHE_NEED /* 27 */:
                str = "RightBracket";
                break;
            case 28:
                str = "True";
                break;
            case 29:
                str = "False";
                break;
            case 30:
                str = "Null";
                break;
            case 32:
                str = "Eof";
                break;
        }
        sb.append(str);
        sb.append(", ");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1ITG(int i, String str) {
        this.LIZ = i;
        this.LIZIZ = str;
    }
}
