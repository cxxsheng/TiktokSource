package X;

import com.bytedance.ies.xbridge.XReadableArray;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0u4S, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1693850u4S extends C1693620u45 {
    @Override // X.C1693620u45
    public final C1693800u4N dl1() {
        return new C1693800u4N(this) { // from class: X.0u4K
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(this);
                Intrinsics.checkNotNullParameter(this, "listener");
            }

            @Override // X.C1693800u4N
            public final C1693980u4f LIZ(XReadableMap xReadableMap) {
                if (xReadableMap == null) {
                    return new C1693960u4d();
                }
                C1693960u4d c1693960u4d = new C1693960u4d();
                c1693960u4d.LIZIZ = xReadableMap.getString("container_id");
                c1693960u4d.LIZLLL = xReadableMap.getString("content_id");
                c1693960u4d.LIZ = xReadableMap.getString("a_id");
                c1693960u4d.LIZJ = xReadableMap.getInt("video_type");
                return c1693960u4d;
            }
        };
    }

    @Override // X.C1693620u45
    public final C1693680u4B el1() {
        return new C1693680u4B(this) { // from class: X.0u4G
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(this);
                Intrinsics.checkNotNullParameter(this, "listener");
            }

            @Override // X.C1693680u4B
            public final C1693640u47 LIZ(XReadableMap xReadableMap) {
                Integer numValueOf;
                String string;
                Integer numValueOf2;
                List<Object> list;
                Integer numValueOf3;
                XReadableArray array;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("buildPayResult status =");
                List arrayList = null;
                if (xReadableMap != null) {
                    numValueOf = Integer.valueOf(xReadableMap.getInt("status"));
                } else {
                    numValueOf = null;
                }
                sb.append(numValueOf);
                sb.append(" container_id = ");
                if (xReadableMap != null) {
                    string = xReadableMap.getString("container_id");
                } else {
                    string = null;
                }
                sb.append(string);
                sb.append(" order_type = ");
                if (xReadableMap != null) {
                    numValueOf2 = Integer.valueOf(xReadableMap.getInt("order_type"));
                } else {
                    numValueOf2 = null;
                }
                sb.append(numValueOf2);
                sb.append(" unlockEpisodes = ");
                if (xReadableMap != null && (array = xReadableMap.getArray("unlock_episodes")) != null) {
                    list = array.toList();
                } else {
                    list = null;
                }
                sb.append(list);
                sb.append(" videoType=");
                if (xReadableMap != null) {
                    numValueOf3 = Integer.valueOf(xReadableMap.getInt("video_type"));
                } else {
                    numValueOf3 = null;
                }
                sb.append(numValueOf3);
                StringBuilderCache.release(sb);
                if (xReadableMap == null) {
                    return new C1693930u4a();
                }
                C1693930u4a c1693930u4a = new C1693930u4a();
                c1693930u4a.LIZ = xReadableMap.getInt("status");
                c1693930u4a.LIZIZ = xReadableMap.getString("album_id");
                c1693930u4a.LJIILIIL = xReadableMap.getString("event_id");
                c1693930u4a.LJIIZILJ = xReadableMap.getString("content_id");
                c1693930u4a.LIZLLL = xReadableMap.getInt("order_type");
                c1693930u4a.LIZJ = xReadableMap.getInt("video_type");
                c1693930u4a.LJ = xReadableMap.getString("container_id");
                XReadableArray array2 = xReadableMap.getArray("unlock_episodes");
                if (array2 != null) {
                    arrayList = array2.toList();
                }
                if (!(arrayList instanceof List) || arrayList == null) {
                    arrayList = new ArrayList();
                }
                c1693930u4a.LJFF = arrayList;
                c1693930u4a.LJIILJJIL = xReadableMap.getString("log_extra");
                return c1693930u4a;
            }
        };
    }
}
