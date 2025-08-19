package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.search.ai.ab.SearchAiFeedPauseWordExperiment;
import com.ss.ugc.aweme.PauseSearchStruct;
import java.util.List;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.14dM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C20350914dM implements QModel {
    public final PauseSearchStruct a;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C20350914dM) && Intrinsics.areEqual(this.a, ((C20350914dM) obj).a);
    }

    public final int hashCode() {
        PauseSearchStruct pauseSearchStruct = this.a;
        if (pauseSearchStruct == null) {
            return 0;
        }
        return pauseSearchStruct.hashCode();
    }

    @Override // com.ss.android.ugc.aweme.kiwi.model.QModel
    public final int modelType() {
        return 0;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SearchAiFeedPauseModel(pauseSearchInfo=");
        sb.append(this.a);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C20350914dM() {
        this(null);
    }

    public final String LIZ() {
        PauseSearchStruct pauseSearchStruct;
        List<String> list;
        Lazy lazy = SearchAiFeedPauseWordExperiment.LIZ;
        if (!((Boolean) SearchAiFeedPauseWordExperiment.LIZ.getValue()).booleanValue() || (pauseSearchStruct = this.a) == null || (list = pauseSearchStruct.keyWords) == null) {
            return null;
        }
        return (String) CollectionsKt___CollectionsKt.firstOrNull((List) list);
    }

    public C20350914dM(PauseSearchStruct pauseSearchStruct) {
        this.a = pauseSearchStruct;
    }
}
