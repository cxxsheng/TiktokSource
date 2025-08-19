package X;

import com.dragon.reader.lib.datalevel.model.Catalog;
import com.dragon.reader.lib.datalevel.model.ChapterItem;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt___CollectionsKt;

/* renamed from: X.1BiB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2216441BiB {
    public final List<ChapterItem> LIZ;
    public final List<Catalog> LIZIZ;
    public final Map<String, ChapterItem> LIZJ;

    public C2216441BiB(List list, Map map) {
        this.LIZIZ = list;
        this.LIZJ = map;
        this.LIZ = CollectionsKt___CollectionsKt.toList(map.values());
    }
}
