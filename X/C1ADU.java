package X;

import com.bytedance.ies.fluent.net.RequestType;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1ADU, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1ADU<RequestParam, Item> {
    public final C1ADK<RequestParam> LIZ;
    public C1ADU<RequestParam, Item>.a LIZIZ;
    public C1ADU<RequestParam, Item>.a LIZJ;
    public C1ADU<RequestParam, Item>.a LIZLLL;
    public final Map<Item, C1ADU<RequestParam, Item>.a> LJ;

    /* renamed from: X.1ADU$a */
    /* loaded from: classes40.dex */
    public final class a {
        public final Runnable LIZ;
        public boolean LIZIZ;

        public final String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(super.toString());
            sb.append("[running: ");
            sb.append(this.LIZIZ);
            sb.append(']');
            return StringBuilderCache.release(sb);
        }

        public a(C1ADU this$0, Runnable task) {
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            Intrinsics.checkNotNullParameter(task, "task");
            this.LIZ = task;
            this.LIZIZ = false;
        }
    }

    public C1ADU(C1ADK<RequestParam> eventDispatcher) {
        Intrinsics.checkNotNullParameter(eventDispatcher, "eventDispatcher");
        this.LIZ = eventDispatcher;
        this.LJ = new LinkedHashMap();
    }

    public final void LIZIZ(RequestType type) {
        Intrinsics.checkNotNullParameter(type, "type");
        int i = C1AD7.LIZ[type.ordinal()];
        if (i != 1 && i != 2) {
            if (i != 3) {
                if (i == 4) {
                    this.LIZJ = null;
                    return;
                }
                return;
            }
            this.LIZLLL = null;
            return;
        }
        this.LIZIZ = null;
    }

    public final void LIZ(RequestType type, Runnable task) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(task, "task");
        int i = C1AD7.LIZ[type.ordinal()];
        if (i != 1 && i != 2) {
            if (i != 3) {
                if (i == 4) {
                    this.LIZJ = new a(this, task);
                    return;
                }
                return;
            }
            this.LIZLLL = new a(this, task);
            return;
        }
        this.LIZIZ = new a(this, task);
    }
}
