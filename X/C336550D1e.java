package X;

import com.bytedance.android.ec.core.utils.GsonUtil;
import com.bytedance.android.ec.hybrid.list.util.ECHybridGsonUtilKt;
import com.bytedance.android.shopping.anchorv3.comment.model.StatTagItem;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0D1e, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C336550D1e {
    public static final C336550D1e LIZ = new C336550D1e();

    public static StatTagItem LIZIZ(Map map) {
        Object obj;
        String str;
        if (map != null && (obj = map.get("id")) != null && C0DZ4.LJIIJ(0L, obj) != 1) {
            Object obj2 = null;
            if (1 != 0) {
                long jLJIIJ = C0DZ4.LJIIJ(0L, map.get("id"));
                long jLJIIJ2 = C0DZ4.LJIIJ(0L, map.get("sentiment"));
                long jLJIIJ3 = C0DZ4.LJIIJ(0L, map.get("count_number"));
                Object obj3 = map.get("tag_name");
                if (!(obj3 instanceof String) || (str = (String) obj3) == null) {
                    str = "";
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append(str);
                sb.append(' ');
                sb.append(jLJIIJ3);
                String strRelease = StringBuilderCache.release(sb);
                Object obj4 = map.get("tag_type");
                if (obj4 instanceof String) {
                    obj2 = obj4;
                }
                return new StatTagItem(jLJIIJ, jLJIIJ3, strRelease, str, jLJIIJ2, Intrinsics.areEqual(obj2, ProfileManager.VERSION), "", 0L);
            }
        }
        return new StatTagItem(1L, -1L, "", "全部", -2L, true, "", 0L);
    }

    public static Object LIZ(Class objectClass, Map map) {
        Intrinsics.checkNotNullParameter(objectClass, "objectClass");
        if (map != null && !map.isEmpty()) {
            try {
                return GsonUtil.fromJson(ECHybridGsonUtilKt.toJSONString(map), objectClass);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.sh.sl.act1.cus44", "gobfma", "java/lang/Throwable", ProfileManager.VERSION);
                return null;
            }
        }
        return null;
    }
}
