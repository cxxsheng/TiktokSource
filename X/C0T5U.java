package X;

import com.bytedance.wave.core.WaveException;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0T5U, reason: invalid class name */
/* loaded from: classes11.dex */
public abstract class C0T5U {
    public final Map<Object, Object> LIZ;
    public final Object LIZIZ;
    public final List<Object> LIZJ;

    public C0T5U() {
        this((Object) null, 3);
    }

    public abstract void LIZ(C0T4Y c0t4y);

    public void LIZIZ(C0T4Y fields, Object nodeTag, AbstractC745160T4t cause) {
        Intrinsics.checkNotNullParameter(fields, "fields");
        Intrinsics.checkNotNullParameter(nodeTag, "nodeTag");
        Intrinsics.checkNotNullParameter(cause, "cause");
    }

    public void LIZJ(C0T4Y fields, Object nodeTag, AbstractC745160T4t cause) {
        Intrinsics.checkNotNullParameter(fields, "fields");
        Intrinsics.checkNotNullParameter(nodeTag, "nodeTag");
        Intrinsics.checkNotNullParameter(cause, "cause");
    }

    public void LIZLLL(C0T4Y fields, Object nodeTag, WaveException error) {
        Intrinsics.checkNotNullParameter(fields, "fields");
        Intrinsics.checkNotNullParameter(nodeTag, "nodeTag");
        Intrinsics.checkNotNullParameter(error, "error");
    }

    public void LJ(C0T4Y fields, Object nodeTag, WaveException error) {
        Intrinsics.checkNotNullParameter(fields, "fields");
        Intrinsics.checkNotNullParameter(nodeTag, "nodeTag");
        Intrinsics.checkNotNullParameter(error, "error");
    }

    public abstract void LJFF(C0T4Y c0t4y, Object obj, C0T42 c0t42);

    public abstract void LJI(C0T4Y c0t4y, Object obj, Object obj2, int i);

    public void onCustomEvent(Object nodeTag, C0T5O happenTime, Object info) {
        Intrinsics.checkNotNullParameter(nodeTag, "nodeTag");
        Intrinsics.checkNotNullParameter(happenTime, "happenTime");
        Intrinsics.checkNotNullParameter(info, "info");
    }

    public void onEvent(AbstractC745520T6d event) {
        Intrinsics.checkNotNullParameter(event, "event");
    }

    public void onOtherEvent(Object nodeTag, C0T5O happenTime, AbstractC745520T6d event) {
        Intrinsics.checkNotNullParameter(nodeTag, "nodeTag");
        Intrinsics.checkNotNullParameter(happenTime, "happenTime");
        Intrinsics.checkNotNullParameter(event, "event");
    }

    public /* synthetic */ C0T5U(Object obj, int i) {
        this((i & 1) != 0 ? null : obj, (List<? extends Object>) null);
    }

    public C0T5U(Object obj, List<? extends Object> list) {
        this.LIZIZ = obj;
        this.LIZJ = list;
        this.LIZ = new LinkedHashMap();
    }
}
