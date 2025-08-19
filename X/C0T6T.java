package X;

import com.bytedance.wave.core.WaveException;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0T6T, reason: invalid class name */
/* loaded from: classes11.dex */
public abstract class C0T6T implements C0T73 {
    public final Map<Object, C0T6U> LIZ;
    public final Map<Object, Object> LIZIZ;
    public final Object LIZJ;
    public final List<Object> LIZLLL;

    public abstract void LIZIZ(Object obj, AbstractC745160T4t abstractC745160T4t, int i, int i2);

    public abstract void LIZJ(Object obj, WaveException waveException, int i, int i2);

    public abstract void LIZLLL(Object obj, C0T42 c0t42);

    public abstract void LJ(int i, int i2, Object obj, Object obj2, boolean z);

    public void onCustomEvent(Object sourceTag, C0T5O happenTime, Object info) {
        Intrinsics.checkNotNullParameter(sourceTag, "sourceTag");
        Intrinsics.checkNotNullParameter(happenTime, "happenTime");
        Intrinsics.checkNotNullParameter(info, "info");
    }

    public void onOtherEvent(Object sourceTag, C0T5O happenTime, AbstractC745520T6d event) {
        Intrinsics.checkNotNullParameter(sourceTag, "sourceTag");
        Intrinsics.checkNotNullParameter(happenTime, "happenTime");
        Intrinsics.checkNotNullParameter(event, "event");
    }

    public final Map<Object, Object> LIZ() {
        return this.LIZIZ;
    }

    @Override // X.C0T73
    public void onEvent(AbstractC745520T6d event) {
        Intrinsics.checkNotNullParameter(event, "event");
        List<Object> list = this.LIZLLL;
        if (list != null && (event instanceof C0T6V) && list.contains(event.LIZ)) {
            this.LIZIZ.put(event.LIZ, ((C0T6V) event).LIZLLL);
        }
        if (this.LIZJ != null && (!Intrinsics.areEqual(r1, event.LIZ))) {
            return;
        }
        if (event instanceof C0T6X) {
            C0T6X c0t6x = (C0T6X) event;
            this.LIZ.put(event.LIZ, new C0T6U(event.LIZIZ, c0t6x.LIZJ));
            LIZLLL(event.LIZ, c0t6x.LIZLLL);
            return;
        }
        if (event instanceof C0T6V) {
            Object obj = ((LinkedHashMap) this.LIZ).get(event.LIZ);
            Intrinsics.checkNotNull(obj);
            C0T5O c0t5oLIZJ = event.LIZIZ.LIZJ(((C0T6U) obj).LIZ);
            long j = c0t5oLIZJ.LIZ;
            long j2 = c0t5oLIZJ.LIZIZ;
            Object obj2 = event.LIZ;
            C0T6V c0t6v = (C0T6V) event;
            LJ((int) j, (int) j2, obj2, c0t6v.LIZLLL, c0t6v.LJ);
            return;
        }
        if (event instanceof C0T6Z) {
            Object obj3 = ((LinkedHashMap) this.LIZ).get(event.LIZ);
            Intrinsics.checkNotNull(obj3);
            C0T5O c0t5oLIZJ2 = event.LIZIZ.LIZJ(((C0T6U) obj3).LIZ);
            LIZJ(event.LIZ, ((C0T6Z) event).LIZLLL, (int) c0t5oLIZJ2.LIZ, (int) c0t5oLIZJ2.LIZIZ);
            return;
        }
        if (event instanceof C0T6W) {
            Object obj4 = ((LinkedHashMap) this.LIZ).get(event.LIZ);
            Intrinsics.checkNotNull(obj4);
            C0T5O c0t5oLIZJ3 = event.LIZIZ.LIZJ(((C0T6U) obj4).LIZ);
            LIZIZ(event.LIZ, ((C0T6W) event).LIZLLL, (int) c0t5oLIZJ3.LIZ, (int) c0t5oLIZJ3.LIZIZ);
            return;
        }
        if (event instanceof C745500T6b) {
            onCustomEvent(event.LIZ, event.LIZIZ, ((C745500T6b) event).LIZJ);
        } else {
            onOtherEvent(event.LIZ, event.LIZIZ, event);
        }
    }

    public C0T6T(Object obj, List<? extends Object> list) {
        this.LIZJ = obj;
        this.LIZLLL = list;
        this.LIZ = new LinkedHashMap();
        this.LIZIZ = new LinkedHashMap();
    }

    public /* synthetic */ C0T6T(List list, Object obj, int i) {
        this((i & 1) != 0 ? null : obj, (i & 2) != 0 ? null : list);
    }
}
