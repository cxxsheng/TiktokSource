package X;

import com.ss.android.ugc.aweme.im.sdk.components.common.priority.PriorityVisibleWrapper;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1IPh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public abstract class AbstractC2386941IPh implements Comparable<AbstractC2386941IPh> {
    public final float a;
    public final InterfaceC205063155u b;
    public WeakReference<PriorityVisibleWrapper> c;

    @Override // java.lang.Comparable
    /* renamed from: LIZIZ, reason: merged with bridge method [inline-methods] */
    public final int compareTo(AbstractC2386941IPh other) {
        Intrinsics.checkNotNullParameter(other, "other");
        if ((this instanceof C2386951IPi) || !(other instanceof C2386951IPi)) {
            float f = this.a;
            float f2 = other.a;
            if (f <= f2) {
                if (f < f2) {
                    return -1;
                }
                return 0;
            }
        }
        return 1;
    }

    public AbstractC2386941IPh(float f, InterfaceC205063155u provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        this.a = f;
        this.b = provider;
    }
}
