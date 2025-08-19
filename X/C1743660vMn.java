package X;

import android.util.LruCache;
import com.bytedance.ies.im.core.send.MessageSender;
import com.bytedance.im.core.model.Message;
import java.util.Map;
import kotlin.Lazy;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vMn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1743660vMn {
    @JvmStatic
    public static C1743650vMm LIZIZ(Map map) {
        C1730040v0p.LIZ.getClass();
        return new C1743650vMm(map);
    }

    @JvmStatic
    public static C1724660us9 LIZ(Message msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        C1730040v0p.LIZ.getClass();
        Lazy lazy = MessageSender.LIZ;
        return (C1724660us9) ((LruCache) MessageSender.LIZJ.getValue()).get(msg.getUuid());
    }
}
