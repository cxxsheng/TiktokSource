package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Osd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C637440Osd implements InterfaceC637510Osk<String> {
    public final String a;

    public C637440Osd() {
        this(0);
    }

    @Override // X.InterfaceC637510Osk
    public final String getValue() {
        return this.a;
    }

    public final int hashCode() {
        return Objects.hash(this.a);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ExtraMessage:%s", this.a);
    }

    public /* synthetic */ C637440Osd(int i) {
        this("");
    }

    public C637440Osd(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.a = value;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C637440Osd)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C637440Osd) obj).a}, new Object[]{this.a});
    }
}
