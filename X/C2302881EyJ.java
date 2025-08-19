package X;

import com.bytedance.android.btm.impl.page.unknown.UnionBufferQueue;
import com.bytedance.android.btm.impl.page.unknown.UnknownPageInfo;
import com.bytedance.android.btm.impl.util.BtmFormatUtils;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.1EyJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2302881EyJ {
    public static final Map<Object, UnknownPageInfo> LIZ = Collections.synchronizedMap(new WeakHashMap());

    public static UnknownPageInfo LIZJ(Object obj) {
        Map<Object, UnknownPageInfo> map = LIZ;
        UnknownPageInfo unknownPageInfo = map.get(obj);
        if (unknownPageInfo == null) {
            UnknownPageInfo unknownPageInfo2 = new UnknownPageInfo();
            map.put(obj, unknownPageInfo2);
            return unknownPageInfo2;
        }
        return unknownPageInfo;
    }

    public static UnknownPageInfo LIZ(Object obj) {
        UnknownPageInfo unknownPageInfoLIZJ = LIZJ(obj);
        if (UnionBufferQueue.LIZ(unknownPageInfoLIZJ)) {
            String className = obj.getClass().getName();
            Regex regex = BtmFormatUtils.LIZ;
            Intrinsics.checkExpressionValueIsNotNull(className, "className");
            String strReplace$default = StringsKt__StringsJVMKt.replace$default(className, '.', '_', false, 4, (Object) null);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("aUnknown.b");
            sb.append(strReplace$default);
            sb.append(".c0.d0");
            unknownPageInfoLIZJ.setPageBtm(StringBuilderCache.release(sb));
        }
        return unknownPageInfoLIZJ;
    }

    public static UnknownPageInfo LIZIZ(String str) {
        UnknownPageInfo unknownPageInfo;
        Object obj = null;
        if (str == null) {
            return null;
        }
        Map<Object, UnknownPageInfo> unknownMap = LIZ;
        Intrinsics.checkExpressionValueIsNotNull(unknownMap, "unknownMap");
        synchronized (unknownMap) {
            Iterator<T> it = unknownMap.values().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                if (((UnknownPageInfo) next).getMountBtmIds().contains(str)) {
                    obj = next;
                    break;
                }
            }
            unknownPageInfo = (UnknownPageInfo) obj;
        }
        return unknownPageInfo;
    }
}
