package X;

import android.text.TextUtils;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import java.util.HashMap;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.032j, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C8206032j extends C03O2 {
    public final Aweme LIZJ;
    public final FeedParam LIZLLL;

    @Override // X.C03O2
    public final Map<String, String> LIZIZ() {
        HashMap mapLJIILIIL;
        FeedParam feedParam = this.LIZLLL;
        String firstPage = null;
        if (feedParam != null) {
            mapLJIILIIL = C1694610u5g.LIZIZ.LJIILIIL(this.LIZJ, feedParam, false);
        } else {
            mapLJIILIIL = null;
        }
        FeedParam feedParam2 = this.LIZLLL;
        if (feedParam2 != null) {
            firstPage = feedParam2.getFirstPage();
        }
        if (!TextUtils.isEmpty(firstPage)) {
            if (mapLJIILIIL != null) {
                FeedParam feedParam3 = this.LIZLLL;
                Intrinsics.checkNotNull(feedParam3);
                mapLJIILIIL.put("first_page", feedParam3.getFirstPage());
                return mapLJIILIIL;
            }
        } else if (mapLJIILIIL != null) {
            return mapLJIILIIL;
        }
        return MapsKt__MapsKt.emptyMap();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8206032j(String scene, FeedParam feedParam, Aweme aweme) {
        super(scene, CollectionsKt__CollectionsKt.emptyList());
        Intrinsics.checkNotNullParameter(scene, "scene");
        this.LIZJ = aweme;
        this.LIZLLL = feedParam;
    }
}
