package X;

import android.os.Bundle;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.04S1, reason: invalid class name */
/* loaded from: classes23.dex */
public final class C04S1 implements InterfaceC20880616gb {
    public int LIZ = 0;
    public InterfaceC20880516ga LIZIZ = null;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C04S1)) {
            return false;
        }
        C04S1 c04s1 = (C04S1) obj;
        return this.LIZ == c04s1.LIZ && Intrinsics.areEqual(this.LIZIZ, c04s1.LIZIZ);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        InterfaceC20880516ga interfaceC20880516ga = this.LIZIZ;
        return i + (interfaceC20880516ga == null ? 0 : interfaceC20880516ga.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PreviewClickBundle(clickType=");
        sb.append(this.LIZ);
        sb.append(", trackDict=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // X.InterfaceC20880616gb
    public final int LIZ() {
        return this.LIZ;
    }

    @Override // X.InterfaceC20880616gb
    public final InterfaceC20880516ga getTrackDict() {
        return this.LIZIZ;
    }

    public final void LIZIZ(Bundle bundle) {
        int i;
        String string;
        String string2;
        String string3;
        String string4;
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        Bundle bundle2 = bundle.getBundle("preview_click_bundle");
        int i2 = 0;
        if (bundle2 != null) {
            i = bundle2.getInt("click_type", 0);
        } else {
            i = 0;
        }
        this.LIZ = i;
        String string5 = null;
        if (bundle2 != null) {
            string = bundle2.getString("toast", null);
            string2 = bundle2.getString("join_fansclub_toast");
            i2 = bundle2.getInt("from_expand_area");
        } else {
            string = null;
            string2 = null;
        }
        Integer numValueOf = Integer.valueOf(i2);
        if (bundle2 != null) {
            string3 = bundle2.getString("gift_source", null);
            string4 = bundle2.getString("gift_show_from", null);
            string5 = bundle2.getString("join_action_from", null);
        } else {
            string3 = null;
            string4 = null;
        }
        this.LIZIZ = new C04S2(string, string2, numValueOf, string3, string4, string5);
        bundle.remove("preview_click_bundle");
    }
}
