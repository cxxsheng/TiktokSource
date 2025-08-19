package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0272, reason: invalid class name */
/* loaded from: classes.dex */
public final class AnonymousClass0272 {
    public static final void LIZ(StringBuilder sb, Object obj) {
        Intrinsics.checkNotNullParameter(sb, "<this>");
        if (obj instanceof String) {
            sb.append((String) obj);
            return;
        }
        if (obj instanceof StringBuffer) {
            sb.append((StringBuffer) obj);
            return;
        }
        if (obj instanceof CharSequence) {
            sb.append((CharSequence) obj);
            return;
        }
        if (obj instanceof Integer) {
            sb.append(((Number) obj).intValue());
            return;
        }
        if (obj instanceof Long) {
            sb.append(((Number) obj).longValue());
            return;
        }
        if (obj instanceof Float) {
            sb.append(((Number) obj).floatValue());
            return;
        }
        if (obj instanceof Double) {
            sb.append(((Number) obj).doubleValue());
            return;
        }
        if (obj instanceof Boolean) {
            sb.append(((Boolean) obj).booleanValue());
        } else if (obj instanceof Character) {
            sb.append(((Character) obj).charValue());
        } else {
            sb.append(obj);
        }
    }
}
