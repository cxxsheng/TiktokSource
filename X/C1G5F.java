package X;

import com.bytedance.ecg_engine.api.common.AttributeType;

/* renamed from: X.1G5F, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1G5F<T> implements C1G5L<T> {
    public final AttributeType LIZ;
    public final String LIZIZ;
    public final int LIZJ;

    @Override // X.C1G5L
    public final String getKey() {
        return this.LIZIZ;
    }

    public final int hashCode() {
        return this.LIZJ;
    }

    public final String toString() {
        return this.LIZIZ;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C1G5F)) {
            return false;
        }
        C1G5F c1g5f = (C1G5F) obj;
        if (this.LIZ.equals(c1g5f.LIZ) && this.LIZIZ.equals(c1g5f.LIZIZ)) {
            return true;
        }
        return false;
    }

    public C1G5F(AttributeType attributeType, String str) {
        if (attributeType != null) {
            this.LIZ = attributeType;
            this.LIZIZ = str;
            this.LIZJ = ((attributeType.hashCode() ^ 1000003) * 1000003) ^ str.hashCode();
            return;
        }
        throw new NullPointerException("Null type");
    }
}
