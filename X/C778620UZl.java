package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.profile.preload.PreloadScene;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UZl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C778620UZl {
    public final PreloadScene LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final List<C1251800iZT<?>> LIZLLL;

    public C778620UZl() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C778620UZl)) {
            return false;
        }
        C778620UZl c778620UZl = (C778620UZl) obj;
        return this.LIZ == c778620UZl.LIZ && Intrinsics.areEqual(this.LIZIZ, c778620UZl.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c778620UZl.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c778620UZl.LIZLLL);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZJ;
        return ((iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31) + this.LIZLLL.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PreloadStruct(scene=");
        sb.append(this.LIZ);
        sb.append(", uid=");
        sb.append(this.LIZIZ);
        sb.append(", secUid=");
        sb.append(this.LIZJ);
        sb.append(", preloadReqInfos=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C778620UZl(PreloadScene scene, String str, String str2) {
        ArrayList arrayList = new ArrayList();
        Intrinsics.checkNotNullParameter(scene, "scene");
        this.LIZ = scene;
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = arrayList;
    }
}
