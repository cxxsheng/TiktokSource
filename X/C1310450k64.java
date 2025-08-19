package X;

import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelStoreOwner;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.teen.common.base.TeenAmeBaseFragment;
import com.ss.android.ugc.aweme.teen.search.fragment.TeenSearchResultGeneralFragment;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0k64, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1310450k64 {
    public final TeenAmeBaseFragment LIZ;
    public final FragmentActivity LIZIZ;
    public final ViewModelStoreOwner LIZJ;
    public final Map<Class<?>, Object> LIZLLL;

    public C1310450k64() {
        this(null, null, 7);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1310450k64)) {
            return false;
        }
        C1310450k64 c1310450k64 = (C1310450k64) obj;
        return Intrinsics.areEqual(this.LIZ, c1310450k64.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1310450k64.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1310450k64.LIZJ);
    }

    public final int hashCode() {
        TeenAmeBaseFragment teenAmeBaseFragment = this.LIZ;
        int iHashCode = (teenAmeBaseFragment == null ? 0 : teenAmeBaseFragment.hashCode()) * 31;
        FragmentActivity fragmentActivity = this.LIZIZ;
        int iHashCode2 = (iHashCode + (fragmentActivity == null ? 0 : fragmentActivity.hashCode())) * 31;
        ViewModelStoreOwner viewModelStoreOwner = this.LIZJ;
        return iHashCode2 + (viewModelStoreOwner != null ? viewModelStoreOwner.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ViewHolderContext(fragment=");
        sb.append(this.LIZ);
        sb.append(", activity=");
        sb.append(this.LIZIZ);
        sb.append(", delegateViewModelStoreOwner=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final <T> T LIZ(Class<T> clazz) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        return clazz.cast(((LinkedHashMap) this.LIZLLL).get(clazz));
    }

    public C1310450k64(TeenSearchResultGeneralFragment teenSearchResultGeneralFragment, FragmentActivity fragmentActivity, int i) {
        teenSearchResultGeneralFragment = (i & 1) != 0 ? null : teenSearchResultGeneralFragment;
        fragmentActivity = (i & 2) != 0 ? null : fragmentActivity;
        this.LIZ = teenSearchResultGeneralFragment;
        this.LIZIZ = fragmentActivity;
        this.LIZJ = null;
        this.LIZLLL = new LinkedHashMap();
    }
}
