package X;

import com.bytedance.ies.xbridge.event.JsEventSubscriber;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bre, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public abstract class AbstractC993990bre implements JsEventSubscriber {
    public final JsEventSubscriber a;

    public final int hashCode() {
        return this.a.hashCode();
    }

    public AbstractC993990bre(JsEventSubscriber subscriber) {
        Intrinsics.checkNotNullParameter(subscriber, "subscriber");
        this.a = subscriber;
    }

    public final boolean equals(Object obj) {
        AbstractC993990bre abstractC993990bre;
        JsEventSubscriber jsEventSubscriber = null;
        if ((obj instanceof AbstractC993990bre) && (abstractC993990bre = (AbstractC993990bre) obj) != null) {
            jsEventSubscriber = abstractC993990bre.a;
        }
        return Intrinsics.areEqual(jsEventSubscriber, this.a);
    }
}
