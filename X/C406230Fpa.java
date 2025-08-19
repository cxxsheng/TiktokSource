package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Fpa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C406230Fpa {
    public final Function1<Creation, Creation> LIZ;
    public final Map<String, Object> LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C406230Fpa)) {
            return false;
        }
        C406230Fpa c406230Fpa = (C406230Fpa) obj;
        return Intrinsics.areEqual(this.LIZ, c406230Fpa.LIZ) && Intrinsics.areEqual(this.LIZIZ, c406230Fpa.LIZIZ);
    }

    public final int hashCode() {
        Function1<Creation, Creation> function1 = this.LIZ;
        int iHashCode = (function1 == null ? 0 : function1.hashCode()) * 31;
        Map<String, Object> map = this.LIZIZ;
        return iHashCode + (map != null ? map.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AIGCEffectAlbumJumperBizData(tryMergeSocialCameraCreation=");
        sb.append(this.LIZ);
        sb.append(", featuresParams=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C406230Fpa() {
        this(null, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C406230Fpa(Function1<? super Creation, ? extends Creation> function1, Map<String, ? extends Object> map) {
        this.LIZ = function1;
        this.LIZIZ = map;
    }
}
