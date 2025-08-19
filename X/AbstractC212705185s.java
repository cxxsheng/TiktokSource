package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.common.base.Objects;

/* renamed from: X.185s, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public abstract class AbstractC212705185s<E> implements InterfaceC212706185t<E> {
    public int hashCode() {
        int iHashCode;
        E element = getElement();
        if (element == null) {
            iHashCode = 0;
        } else {
            iHashCode = element.hashCode();
        }
        return iHashCode ^ getCount();
    }

    public String toString() {
        String strValueOf = String.valueOf(getElement());
        int count = getCount();
        if (count != 1) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(strValueOf);
            sb.append(" x ");
            sb.append(count);
            return StringBuilderCache.release(sb);
        }
        return strValueOf;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof InterfaceC212706185t)) {
            return false;
        }
        InterfaceC212706185t interfaceC212706185t = (InterfaceC212706185t) obj;
        if (getCount() != interfaceC212706185t.getCount() || !Objects.equal(getElement(), interfaceC212706185t.getElement())) {
            return false;
        }
        return true;
    }
}
