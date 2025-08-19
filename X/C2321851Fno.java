package X;

import com.bytedance.kmp.network.Header;
import com.bytedance.multi.rpc.annotation.ContentType;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.text.StringsKt__StringsKt;
import okio.BufferedSource;
import okio.Source;

/* renamed from: X.1Fno, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2321851Fno {
    public final /* synthetic */ C2321751Fne LIZ;

    public final Source LIZ() {
        BufferedSource bufferedSourceLIZ;
        C1GFP c1gfp = this.LIZ.LJFF;
        if (c1gfp != null && (bufferedSourceLIZ = c1gfp.LIZ()) != null) {
            return bufferedSourceLIZ;
        }
        return null;
    }

    public final long LIZIZ() {
        C1GFP c1gfp = this.LIZ.LJFF;
        if (c1gfp != null) {
            return c1gfp.LIZIZ();
        }
        return 0L;
    }

    public final String LIZJ() {
        ContentType contentType;
        List<Header> list = this.LIZ.LJ;
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt___RangesKt.coerceAtLeast(MapsKt__MapsJVMKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10)), 16));
        for (Header header : list) {
            Pair pair = TuplesKt.to(header.LIZ, header.LIZIZ);
            linkedHashMap.put(pair.getFirst(), pair.getSecond());
        }
        String str = (String) linkedHashMap.get("Content-Type");
        if (str != null && StringsKt__StringsKt.contains((CharSequence) str, (CharSequence) "protobuf", true)) {
            contentType = ContentType.PB;
        } else {
            contentType = ContentType.JSON;
        }
        return contentType.getType();
    }

    public C2321851Fno(C2321751Fne c2321751Fne) {
        this.LIZ = c2321751Fne;
    }
}
