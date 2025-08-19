package X;

import X.AbstractC1239610iFo;
import android.content.Context;
import com.bytedance.jarvis.base.monitor.MonitorConfig;

/* renamed from: X.0inr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public abstract class AbstractC1260720inr<T extends MonitorConfig, E extends AbstractC1239610iFo> extends AbstractC1260730ins<T> {
    public abstract void onCollectTimeRange(InterfaceC1260670inm interfaceC1260670inm, long j, InterfaceC1239600iFn<E> interfaceC1239600iFn);

    public abstract void onCollectTokenRange(InterfaceC1260670inm interfaceC1260670inm, InterfaceC1260670inm interfaceC1260670inm2, boolean z, InterfaceC1239600iFn<E> interfaceC1239600iFn);

    public abstract void onFlush(String str, String str2);

    public abstract void onFlushPart(String str, String str2, InterfaceC1260670inm interfaceC1260670inm, long j);

    public abstract void onFlushPart(String str, String str2, InterfaceC1260670inm interfaceC1260670inm, InterfaceC1260670inm interfaceC1260670inm2);

    public abstract InterfaceC1260670inm onMark();

    public final InterfaceC1260670inm mark() {
        if (isOpen()) {
            return onMark();
        }
        return null;
    }

    public AbstractC1260720inr(Context context, boolean z) {
        super(context, z);
    }

    public void flush(String str, String str2) {
        if (isOpen()) {
            onFlush(str, str2);
        }
    }

    public void collect(InterfaceC1260670inm interfaceC1260670inm, InterfaceC1260670inm interfaceC1260670inm2, InterfaceC1239600iFn<E> interfaceC1239600iFn) {
        if (isOpen()) {
            onCollectTokenRange(interfaceC1260670inm, interfaceC1260670inm2, false, interfaceC1239600iFn);
        }
    }

    public void collectForMainThread(InterfaceC1260670inm interfaceC1260670inm, InterfaceC1260670inm interfaceC1260670inm2, InterfaceC1239600iFn<E> interfaceC1239600iFn) {
        if (isOpen()) {
            onCollectTokenRange(interfaceC1260670inm, interfaceC1260670inm2, true, interfaceC1239600iFn);
        }
    }

    public void collect(InterfaceC1260670inm interfaceC1260670inm, long j, InterfaceC1239600iFn<E> interfaceC1239600iFn) {
        if (isOpen()) {
            onCollectTimeRange(interfaceC1260670inm, j, interfaceC1239600iFn);
        }
    }

    public void flushPart(String str, String str2, InterfaceC1260670inm interfaceC1260670inm, long j) {
        if (isOpen()) {
            onFlushPart(str, str2, interfaceC1260670inm, j);
        }
    }

    public void flushPart(String str, String str2, InterfaceC1260670inm interfaceC1260670inm, InterfaceC1260670inm interfaceC1260670inm2) {
        if (isOpen()) {
            onFlushPart(str, str2, interfaceC1260670inm, interfaceC1260670inm2);
        }
    }
}
