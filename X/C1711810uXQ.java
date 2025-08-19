package X;

import com.bytedance.im.core.model.Message;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uXQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1711810uXQ extends AbstractC1727340uwT {
    public final Message LIZ;

    public C1711810uXQ(Message msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        this.LIZ = msg;
    }

    @Override // X.AbstractC1727340uwT
    public final Map<String, String> LIZJ(C1727330uwS engine, Map<String, String> params) {
        Intrinsics.checkNotNullParameter(engine, "engine");
        Intrinsics.checkNotNullParameter(params, "params");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        C576790Md0.LJIIIIZZ(this.LIZ, linkedHashMap);
        linkedHashMap.remove("message_id");
        return linkedHashMap;
    }
}
