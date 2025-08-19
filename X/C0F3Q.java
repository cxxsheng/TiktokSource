package X;

import com.bytedance.kmp.live.router.bizhandler.LiveTabOperationHandler;
import java.util.LinkedHashMap;
import java.util.Map;

/* renamed from: X.0F3Q, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0F3Q {
    public final Map<String, C0F3S> LIZ;

    public C0F3Q() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        this.LIZ = linkedHashMap;
        linkedHashMap.put("webcast_open_operation_page", new LiveTabOperationHandler());
    }
}
