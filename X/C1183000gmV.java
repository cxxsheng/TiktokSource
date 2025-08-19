package X;

import com.ss.android.ugc.aweme.discover.metrics.SearchResultShowEvent;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0gmV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1183000gmV {
    public SearchResultShowEvent LIZ;
    public final Map<C1183050gma, SearchResultShowEvent> LIZIZ = new LinkedHashMap();

    public final void LIZJ(C1183050gma sceneKey) {
        Intrinsics.checkNotNullParameter(sceneKey, "sceneKey");
        if ((Intrinsics.areEqual(sceneKey, C1178380gf3.LIZ) || this.LIZIZ.remove(sceneKey) == null) && this.LIZ != null) {
            this.LIZ = null;
        }
    }

    public final SearchResultShowEvent LIZ(C1183050gma sceneKey) {
        SearchResultShowEvent searchResultShowEvent;
        Intrinsics.checkNotNullParameter(sceneKey, "sceneKey");
        if (!Intrinsics.areEqual(sceneKey, C1178380gf3.LIZ) && (searchResultShowEvent = (SearchResultShowEvent) ((LinkedHashMap) this.LIZIZ).get(sceneKey)) != null) {
            return searchResultShowEvent;
        }
        SearchResultShowEvent searchResultShowEvent2 = this.LIZ;
        if (searchResultShowEvent2 != null) {
            return searchResultShowEvent2;
        }
        return null;
    }

    public final void LIZIZ(C1183050gma sceneKey, SearchResultShowEvent event) {
        Intrinsics.checkNotNullParameter(sceneKey, "sceneKey");
        Intrinsics.checkNotNullParameter(event, "event");
        C1183050gma c1183050gma = C1178380gf3.LIZ;
        if (!Intrinsics.areEqual(sceneKey, c1183050gma)) {
            if (Intrinsics.areEqual(event.LIZ, c1183050gma)) {
                event.LIZ = sceneKey;
            }
            this.LIZIZ.put(sceneKey, event);
            if (Intrinsics.areEqual(event, this.LIZ)) {
                this.LIZ = null;
                return;
            }
            return;
        }
        this.LIZ = event;
    }
}
