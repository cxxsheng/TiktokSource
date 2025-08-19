package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0tjI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public abstract class AbstractC1680730tjI {
    public final int hashCode() {
        if (!(this instanceof C1680630tj8)) {
            return super.hashCode();
        }
        if (((C1680630tj8) this).LIZ) {
            return 1231;
        }
        return 1237;
    }

    public final String toString() {
        if (this instanceof C1680760tjL) {
            return "Initialized";
        }
        if (this instanceof C1680630tj8) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Display(isBackup:");
            sb.append(((C1680630tj8) this).LIZ);
            sb.append(')');
            return StringBuilderCache.release(sb);
        }
        return "Invalid";
    }

    public final boolean equals(Object obj) {
        Class<?> cls;
        if (this == obj) {
            return true;
        }
        Class<?> cls2 = getClass();
        if (obj != null) {
            cls = obj.getClass();
        } else {
            cls = null;
        }
        if (!Intrinsics.areEqual(cls2, cls)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.bytedance.android.gamecp_business_impl.service.cloudgame.feedalien.instantplay.datamodel.DirectCardDisplayState");
        if ((this instanceof C1680630tj8) && (obj instanceof C1680630tj8) && ((C1680630tj8) this).LIZ == ((C1680630tj8) obj).LIZ) {
            return true;
        }
        return false;
    }
}
