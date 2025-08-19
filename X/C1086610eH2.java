package X;

import com.ss.android.ugc.aweme.sharer.ui.utils.KeyFrom;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0eH2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1086610eH2 implements InterfaceC1081140e8D {
    public final String a;

    @Override // X.InterfaceC1081140e8D
    public final String getValue() {
        return this.a;
    }

    public final int hashCode() {
        return Objects.hash(this.a, KeyFrom.common);
    }

    public C1086610eH2(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        this.a = key;
    }

    public final boolean equals(Object obj) {
        InterfaceC1081140e8D interfaceC1081140e8D;
        if (this == obj) {
            return true;
        }
        String value = null;
        if ((obj instanceof InterfaceC1081140e8D) && (interfaceC1081140e8D = (InterfaceC1081140e8D) obj) != null) {
            value = interfaceC1081140e8D.getValue();
        }
        return Intrinsics.areEqual(value, this.a);
    }
}
