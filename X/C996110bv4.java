package X;

import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.event.JsEventSubscriber;
import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bv4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C996110bv4 {
    public final List<Pair<String, JsEventSubscriber>> LIZ = new ArrayList();

    public final void LIZ(String eventName, JsEventSubscriber jsEventSubscriber) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(jsEventSubscriber, "jsEventSubscriber");
        synchronized (this.LIZ) {
            ((ArrayList) this.LIZ).add(TuplesKt.to(eventName, jsEventSubscriber));
        }
        EventCenter.registerJsEventSubscriber(eventName, jsEventSubscriber);
    }
}
