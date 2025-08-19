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

/* renamed from: X.0u0F, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1691240u0F extends C1693620u45 {
    @Override // X.C1693620u45
    public final C1693800u4N dl1() {
        return new C1693800u4N(this) { // from class: X.0u4J
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(this);
                Intrinsics.checkNotNullParameter(this, "listener");
            }

            @Override // X.C1693800u4N
            public final C1693980u4f LIZ(XReadableMap xReadableMap) {
                if (xReadableMap == null) {
                    return new C1693970u4e();
                }
                C1693970u4e c1693970u4e = new C1693970u4e();
                c1693970u4e.LIZIZ = xReadableMap.getString("container_id");
                c1693970u4e.LIZLLL = xReadableMap.getString("content_id");
                c1693970u4e.LIZ = xReadableMap.getString("a_id");
                c1693970u4e.LIZJ = xReadableMap.getInt("video_type");
                return c1693970u4e;
            }
        };
    }

    @Override // X.C1693620u45
    public final C1693680u4B el1() {
        return new C1693680u4B(this) { // from class: X.0u4D
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(this);
                Intrinsics.checkNotNullParameter(this, "listener");
            }

            @Override // X.C1693680u4B
            public final C1693640u47 LIZ(XReadableMap xReadableMap) {
                List<Object> list;
                boolean z;
                List<Integer> listLIZ;
                List<Object> arrayList;
                String string;
                LinkedHashMap linkedHashMap;
                Object obj;
                if (xReadableMap == null) {
                    return new C1693940u4b();
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("buildPayResult status =");
                sb.append(Integer.valueOf(xReadableMap.getInt("status")));
                sb.append(" container_id = ");
                sb.append(xReadableMap.getString("container_id"));
                sb.append(" order_type = ");
                sb.append(xReadableMap.getInt("order_type"));
                sb.append(" unlockEpisodes = ");
                XReadableArray array = xReadableMap.getArray("unlock_episodes");
                List arrayList2 = null;
                if (array != null) {
                    list = array.toList();
                } else {
                    list = null;
                }
                sb.append(list);
                sb.append(" from_recharge = ");
                sb.append(xReadableMap.getBoolean("from_recharge"));
                StringBuilderCache.release(sb);
                C1693940u4b c1693940u4b = new C1693940u4b();
                c1693940u4b.LIZ = xReadableMap.getInt("status");
                c1693940u4b.LIZIZ = xReadableMap.getString("a_id");
                c1693940u4b.LJIILIIL = xReadableMap.getString("event_id");
                c1693940u4b.LJIIZILJ = xReadableMap.getString("content_id");
                c1693940u4b.LIZLLL = xReadableMap.getInt("order_type");
                c1693940u4b.LIZJ = xReadableMap.getInt("video_type");
                c1693940u4b.LJ = xReadableMap.getString("container_id");
                XReadableArray array2 = xReadableMap.getArray("unlock_episodes");
                if (array2 != null) {
                    arrayList2 = array2.toList();
                }
                if (!(arrayList2 instanceof List) || arrayList2 == null) {
                    arrayList2 = new ArrayList();
                }
                c1693940u4b.LJFF = arrayList2;
                C1692840u2p c1692840u2pLIZ = PaymentVideoRefreshOptimize.LIZ();
                boolean z2 = false;
                if (c1692840u2pLIZ != null && (listLIZ = c1692840u2pLIZ.LIZ()) != null && listLIZ.contains(Integer.valueOf(VideoType.SERIES.getType()))) {
                    c1693940u4b.LJIILL = new ArrayList();
                    XReadableArray array3 = xReadableMap.getArray("unlock_items");
                    if (array3 == null || (arrayList = array3.toList()) == null) {
                        arrayList = new ArrayList<>();
                    }
                    for (Object obj2 : arrayList) {
                        List<String> list2 = c1693940u4b.LJIILL;
                        if (TypeIntrinsics.isMutableList(list2) && list2 != null) {
                            if (!(obj2 instanceof LinkedHashMap) || (linkedHashMap = (LinkedHashMap) obj2) == null || (obj = linkedHashMap.get("a_id")) == null || (string = obj.toString()) == null) {
                                string = "";
                            }
                            list2.add(string);
                        }
                    }
                }
                c1693940u4b.LJIILLIIL = xReadableMap.getString("order_id");
                if (xReadableMap.getInt("from_repurchase") == 1) {
                    z = true;
                } else {
                    z = false;
                }
                c1693940u4b.LJIIIIZZ = Boolean.valueOf(z);
                c1693940u4b.LJIIIZ = Boolean.valueOf(xReadableMap.getBoolean("from_recharge"));
                if (xReadableMap.getInt("is_auto_unlock_open") == 1) {
                    z2 = true;
                }
                c1693940u4b.LJIIJ = Boolean.valueOf(z2);
                c1693940u4b.LJIILJJIL = xReadableMap.getString("log_extra");
                return c1693940u4b;
            }
        };
    }

    @Override // X.C1693620u45, X.C1681230tk6
    public final boolean Zk1(Aweme aweme) {
        if (!C1693090u3E.LJIIJ(aweme) && !C1694520u5X.LIZIZ.LJI(aweme) && !C1691500u0f.LIZIZ.LJIIIZ(aweme) && !C1692490u2G.LIZIZ.LJIIIIZZ(aweme) && !C1697760uAl.LIZIZ.LJIIIZ(aweme)) {
            return false;
        }
        return true;
    }
}
