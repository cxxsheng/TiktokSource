package X;

import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Uoh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C787880Uoh {
    public static final Map<NearbyPageType, WeakReference<LifecycleOwner>> LIZ = new LinkedHashMap();

    public static LifecycleOwner LIZ(NearbyPageType pageType) {
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        Reference reference = (Reference) ((LinkedHashMap) LIZ).get(pageType);
        if (reference != null) {
            return (LifecycleOwner) reference.get();
        }
        return null;
    }
}
