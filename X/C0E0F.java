package X;

import android.view.View;
import com.bytedance.android.ec.yata.YaTaInstance;
import com.bytedance.android.ec.yata.common.protocol.data.DownLinkData;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0E0F, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0E0F {
    public static final Long LIZ(DownLinkData downLinkData) {
        Object obj;
        Number number;
        Map<String, Object> global = downLinkData.getGlobal();
        if (global != null) {
            obj = global.get("current_time");
        } else {
            obj = null;
        }
        if (!(obj instanceof Number) || (number = (Number) obj) == null) {
            return null;
        }
        return Long.valueOf(number.longValue());
    }

    public static final void LIZIZ(YaTaInstance yaTaInstance, C0E0G eventChain, View view, String bizMonitorTag) {
        String str;
        Intrinsics.checkNotNullParameter(eventChain, "eventChain");
        Intrinsics.checkNotNullParameter(bizMonitorTag, "bizMonitorTag");
        String str2 = eventChain.LIZ;
        if (str2 != null && str2.length() != 0 && (str = eventChain.LIZIZ) != null && str.length() != 0 && yaTaInstance != null && yaTaInstance.LJIIZILJ(eventChain.LIZIZ) != null) {
            yaTaInstance.LJIIJJI().LJII(C0E62.LIZIZ.LIZ(yaTaInstance, view, eventChain.LIZIZ, eventChain.LIZ, eventChain.LIZJ, bizMonitorTag));
        }
    }
}
