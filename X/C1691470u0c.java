package X;

import com.bytedance.ies.xbridge.XReadableArray;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.exp.PaymentVideoRefreshOptimize;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.payment.feedrefresh.base.VideoType;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;

/* renamed from: X.0u0c, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1691470u0c extends C1693620u45 {
    @Override // X.C1693620u45
    public final C1693800u4N dl1() {
        return new C1693800u4N(this) { // from class: X.0u4I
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
        return new C1693680u4B(this) { // from class: X.0u4E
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
                List<Integer> listLIZ;
                List<Object> arrayList;
                String string2;
                LinkedHashMap linkedHashMap;
                Object obj;
                XReadableArray array;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("buildPayResult status =");
                List arrayList2 = null;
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
                c1693930u4a.LIZIZ = xReadableMap.getString("a_id");
                c1693930u4a.LJIILIIL = xReadableMap.getString("event_id");
                c1693930u4a.LJIIZILJ = xReadableMap.getString("content_id");
                c1693930u4a.LIZLLL = xReadableMap.getInt("order_type");
                c1693930u4a.LIZJ = xReadableMap.getInt("video_type");
                c1693930u4a.LJ = xReadableMap.getString("container_id");
                XReadableArray array2 = xReadableMap.getArray("unlock_episodes");
                if (array2 != null) {
                    arrayList2 = array2.toList();
                }
                if (!(arrayList2 instanceof List) || arrayList2 == null) {
                    arrayList2 = new ArrayList();
                }
                c1693930u4a.LJFF = arrayList2;
                C1692840u2p c1692840u2pLIZ = PaymentVideoRefreshOptimize.LIZ();
                if (c1692840u2pLIZ != null && (listLIZ = c1692840u2pLIZ.LIZ()) != null && listLIZ.contains(Integer.valueOf(VideoType.MIX.getType()))) {
                    c1693930u4a.LJIILL = new ArrayList();
                    XReadableArray array3 = xReadableMap.getArray("unlock_items");
                    if (array3 == null || (arrayList = array3.toList()) == null) {
                        arrayList = new ArrayList<>();
                    }
                    for (Object obj2 : arrayList) {
                        List<String> list2 = c1693930u4a.LJIILL;
                        if (TypeIntrinsics.isMutableList(list2) && list2 != null) {
                            if (!(obj2 instanceof LinkedHashMap) || (linkedHashMap = (LinkedHashMap) obj2) == null || (obj = linkedHashMap.get("a_id")) == null || (string2 = obj.toString()) == null) {
                                string2 = "";
                            }
                            list2.add(string2);
                        }
                    }
                }
                c1693930u4a.LJIILLIIL = xReadableMap.getString("order_id");
                c1693930u4a.LJIILJJIL = xReadableMap.getString("log_extra");
                return c1693930u4a;
            }
        };
    }

    @Override // X.C1693620u45, X.C1681230tk6
    public final boolean Zk1(Aweme aweme) {
        if (!C1693090u3E.LJIIJ(aweme) && !C1694520u5X.LIZIZ.LJI(aweme) && !C1697760uAl.LIZIZ.LJIIIZ(aweme)) {
            return false;
        }
        return true;
    }
}
