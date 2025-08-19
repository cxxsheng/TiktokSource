package X;

import com.bytedance.android.anya.BaseMVIDataStore;
import kotlin.reflect.KProperty;

/* renamed from: X.17dg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21117317dg<OWNER extends BaseMVIDataStore<?>, T> {
    public final C21117117de<OWNER, T> LIZ;

    public C21117317dg(C21117117de<OWNER, T> c21117117de) {
        this.LIZ = c21117117de;
    }

    public final C21116817db LIZ(KProperty kProperty) {
        C21117117de<OWNER, T> c21117117de = this.LIZ;
        c21117117de.a = kProperty.getName();
        return new C21116817db(c21117117de);
    }
}
