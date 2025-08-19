package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.NoWhenBranchMatchedException;

/* renamed from: X.14PH, reason: invalid class name */
/* loaded from: classes37.dex */
public abstract class C14PH {
    public final int LIZ() {
        if (this instanceof C20300214On) {
            return 0;
        }
        if (this instanceof C20300114Om) {
            return 1;
        }
        if (this instanceof C14PJ) {
            return 2;
        }
        if (this instanceof C14PI) {
            return 3;
        }
        throw new NoWhenBranchMatchedException();
    }

    public final float LIZIZ() {
        if (this instanceof C20300214On) {
            return ((C20300214On) this).LIZ;
        }
        if (this instanceof C20300114Om) {
            return ((C20300114Om) this).LIZ;
        }
        if (!(this instanceof C14PJ) && !(this instanceof C14PI)) {
            throw new NoWhenBranchMatchedException();
        }
        return 0.0f;
    }

    public String toString() {
        if (this instanceof C20300214On) {
            return "Dimension.Points";
        }
        if (this instanceof C20300114Om) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Dimension.Percent(value=");
            sb.append(LIZIZ());
            sb.append(')');
            return StringBuilderCache.release(sb);
        }
        if (this instanceof C14PJ) {
            return "Dimension.Undefined";
        }
        if (this instanceof C14PI) {
            return "Dimension.Auto";
        }
        throw new NoWhenBranchMatchedException();
    }
}
