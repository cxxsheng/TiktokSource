package X;

import com.bytedance.im.core.model.LocalPropertyItem;
import com.bytedance.im.core.model.Message;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uYj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1712620uYj {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ(Message msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (msg.getPropertyItemListMap() == null) {
            return false;
        }
        return !r0.isEmpty();
    }

    public static boolean LIZIZ(long j, Message msg) {
        List<LocalPropertyItem> list;
        Intrinsics.checkNotNullParameter(msg, "msg");
        Map<String, List<LocalPropertyItem>> propertyItemListMap = msg.getPropertyItemListMap();
        if (propertyItemListMap == null || (list = propertyItemListMap.get(C1712640uYl.LIZLLL("[爱心]"))) == null) {
            return false;
        }
        for (Object obj : list) {
            Long l = ((LocalPropertyItem) obj).uid;
            if (l != null && l.longValue() == j) {
                if (obj == null) {
                    return false;
                }
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x0156  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x02ef  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x02f6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZJ(com.bytedance.im.core.proto.OPERATION_TYPE r20, java.lang.String r21, com.bytedance.im.core.model.Message r22, java.lang.String r23, java.lang.String r24, java.util.Map r25) {
        /*
            Method dump skipped, instructions count: 785
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1712620uYj.LIZJ(com.bytedance.im.core.proto.OPERATION_TYPE, java.lang.String, com.bytedance.im.core.model.Message, java.lang.String, java.lang.String, java.util.Map):void");
    }
}
