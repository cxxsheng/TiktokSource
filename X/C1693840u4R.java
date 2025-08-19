package X;

import com.bytedance.ies.xbridge.XReadableArray;
import com.bytedance.ies.xbridge.XReadableMap;
import com.ss.android.ugc.aweme.exp.PaymentVideoRefreshOptimize;
import com.ss.android.ugc.aweme.payment.feedrefresh.base.VideoType;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;

/* renamed from: X.0u4R, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1693840u4R extends C1693620u45 {
    @Override // X.C1693620u45
    public final C1693800u4N dl1() {
        return new C1693800u4N(this) { // from class: X.0u4M
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(this);
                Intrinsics.checkNotNullParameter(this, "listener");
            }

            @Override // X.C1693800u4N
            public final C1693980u4f LIZ(XReadableMap xReadableMap) {
                if (xReadableMap == null) {
                    return new C1693980u4f();
                }
                C1693980u4f c1693980u4f = new C1693980u4f();
                c1693980u4f.LIZIZ = xReadableMap.getString("container_id");
                c1693980u4f.LIZ = xReadableMap.getString("a_id");
                c1693980u4f.LIZJ = xReadableMap.getInt("video_type");
                return c1693980u4f;
            }
        };
    }

    @Override // X.C1693620u45
    public final C1693680u4B el1() {
        return new C1693680u4B(this) { // from class: X.0u4F
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(this);
                Intrinsics.checkNotNullParameter(this, "listener");
            }

            @Override // X.C1693680u4B
            public final C1693640u47 LIZ(XReadableMap xReadableMap) {
                List<Integer> listLIZ;
                List<Object> arrayList;
                String string;
                LinkedHashMap linkedHashMap;
                Object obj;
                if (xReadableMap == null) {
                    return new C1693640u47();
                }
                C1693640u47 c1693640u47 = new C1693640u47();
                c1693640u47.LIZ = xReadableMap.getInt("status");
                c1693640u47.LIZIZ = xReadableMap.getString("a_id");
                c1693640u47.LJIILIIL = xReadableMap.getString("event_id");
                c1693640u47.LIZLLL = xReadableMap.getInt("order_type");
                c1693640u47.LIZJ = xReadableMap.getInt("video_type");
                c1693640u47.LJ = xReadableMap.getString("container_id");
                XReadableArray array = xReadableMap.getArray("unlock_episodes");
                List arrayList2 = null;
                if (array != null) {
                    arrayList2 = array.toList();
                }
                if (!(arrayList2 instanceof List) || arrayList2 == null) {
                    arrayList2 = new ArrayList();
                }
                c1693640u47.LJFF = arrayList2;
                C1692840u2p c1692840u2pLIZ = PaymentVideoRefreshOptimize.LIZ();
                if (c1692840u2pLIZ != null && (listLIZ = c1692840u2pLIZ.LIZ()) != null && listLIZ.contains(Integer.valueOf(VideoType.AWEME.getType()))) {
                    XReadableArray array2 = xReadableMap.getArray("unlock_items");
                    if (array2 == null || (arrayList = array2.toList()) == null) {
                        arrayList = new ArrayList<>();
                    }
                    for (Object obj2 : arrayList) {
                        List<String> list = c1693640u47.LJIILL;
                        if (TypeIntrinsics.isMutableList(list) && list != null) {
                            if (!(obj2 instanceof LinkedHashMap) || (linkedHashMap = (LinkedHashMap) obj2) == null || (obj = linkedHashMap.get("a_id")) == null || (string = obj.toString()) == null) {
                                string = "";
                            }
                            list.add(string);
                        }
                    }
                }
                c1693640u47.LJIILLIIL = xReadableMap.getString("order_id");
                c1693640u47.LJIILJJIL = xReadableMap.getString("log_extra");
                return c1693640u47;
            }
        };
    }
}
