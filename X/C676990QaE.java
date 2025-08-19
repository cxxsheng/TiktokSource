package X;

import com.ss.android.ugc.aweme.memories.data.pastmemory.aggregate.AlbumType;
import com.ss.android.ugc.aweme.memories.data.pastmemory.aggregate.SortKey;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.model.AggregateTagWeight;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;

/* renamed from: X.0QaE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C676990QaE {
    public ArrayList<Pair<Long, Long>> LIZ;
    public Integer LIZLLL;
    public Integer LJ;
    public Integer LJIIIZ;
    public List<AggregateTagWeight> LJIIJ;
    public boolean LIZIZ = true;
    public boolean LIZJ = true;
    public AlbumType LJFF = AlbumType.PastYearsToday;
    public String LJI = "";
    public Map<SortKey, Boolean> LJII = MapsKt__MapsKt.mutableMapOf(TuplesKt.to(SortKey.AssetCreateTime, Boolean.FALSE));
    public Map<String, String> LJIIIIZZ = new LinkedHashMap();
    public Integer LJIIJJI = 0;
    public Integer LJIIL = 0;
}
