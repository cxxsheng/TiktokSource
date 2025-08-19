package X;

import android.content.Context;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;

/* renamed from: X.0Wex, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C832800Wex implements InterfaceC21312018Lr {
    public static InterfaceC832770Weu LIZ;
    public static final C832800Wex LIZIZ = new C832800Wex();

    @Override // X.InterfaceC21312018Lr
    public final void LIZLLL() {
        InterfaceC832770Weu interfaceC832770Weu = LIZ;
        if (interfaceC832770Weu != null) {
            interfaceC832770Weu.putBoolean("has_create_account", true);
        }
    }

    @Override // X.InterfaceC21312018Lr
    public final Map<String, ?> getAll() {
        Map<String, ?> all;
        InterfaceC832770Weu interfaceC832770Weu = LIZ;
        if (interfaceC832770Weu != null && (all = interfaceC832770Weu.getAll()) != null) {
            return all;
        }
        return MapsKt__MapsKt.emptyMap();
    }

    @Override // X.InterfaceC21312018Lr
    public final Boolean LIZ() {
        InterfaceC832770Weu interfaceC832770Weu = LIZ;
        if (interfaceC832770Weu != null) {
            return Boolean.valueOf(interfaceC832770Weu.getBoolean("has_create_account", false));
        }
        return null;
    }

    @Override // X.InterfaceC21312018Lr
    public final Long LIZIZ() {
        C1243720iMR.LIZ("KevaCalendarStore", "Keva getLong");
        InterfaceC832770Weu interfaceC832770Weu = LIZ;
        if (interfaceC832770Weu != null) {
            return Long.valueOf(interfaceC832770Weu.getLong("timon_calendar_id", -1L));
        }
        return null;
    }

    @Override // X.InterfaceC21312018Lr
    public final void LJ(Context context) {
        LIZ = C1243490iM4.LIZJ().LIZ(1, context, "timon_calendar_keva_repo");
    }

    @Override // X.InterfaceC21312018Lr
    public final boolean remove(String str) {
        InterfaceC832770Weu interfaceC832770Weu = LIZ;
        if (interfaceC832770Weu != null) {
            interfaceC832770Weu.remove(str);
        }
        C1243720iMR.LIZ("KevaCalendarStore", "Keva remove");
        return true;
    }

    @Override // X.InterfaceC21312018Lr
    public final boolean LIZJ(long j) {
        InterfaceC832770Weu interfaceC832770Weu = LIZ;
        if (interfaceC832770Weu == null) {
            return false;
        }
        interfaceC832770Weu.putLong("timon_calendar_id", j);
        C1243720iMR.LIZ("KevaCalendarStore", "Keva putLong");
        return true;
    }

    @Override // X.InterfaceC21312018Lr
    public final String getString(String str) {
        C1243720iMR.LIZ("KevaCalendarStore", "Keva getString");
        InterfaceC832770Weu interfaceC832770Weu = LIZ;
        if (interfaceC832770Weu != null) {
            return interfaceC832770Weu.getString(str, "");
        }
        return null;
    }

    @Override // X.InterfaceC21312018Lr
    public final boolean putString(String str, String str2) {
        InterfaceC832770Weu interfaceC832770Weu = LIZ;
        if (interfaceC832770Weu == null) {
            return false;
        }
        interfaceC832770Weu.putString(str, str2);
        C1243720iMR.LIZ("KevaCalendarStore", "Keva putString");
        return true;
    }
}
