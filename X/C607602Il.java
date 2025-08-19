package X;

import com.bytedance.keva.Keva;
import java.util.Map;

/* renamed from: X.02Il, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C607602Il implements InterfaceC1241000iI3 {
    public final Keva LIZ;

    @Override // X.InterfaceC1241000iI3
    public final void clear() {
        this.LIZ.clear();
    }

    @Override // X.InterfaceC1241000iI3
    public final Map<String, ?> getAll() {
        return this.LIZ.getAll();
    }

    @Override // X.InterfaceC1241000iI3
    public final int size() {
        return this.LIZ.count();
    }

    @Override // X.InterfaceC1241000iI3
    public final boolean LIZ() {
        return this.LIZ.getBoolean("is_suspicious", false);
    }

    @Override // X.InterfaceC1241000iI3
    public final void LIZLLL() {
        this.LIZ.storeBoolean("is_suspicious", true);
    }

    public C607602Il(Keva keva) {
        this.LIZ = keva;
    }

    @Override // X.InterfaceC1241000iI3
    public final void remove(String str) {
        this.LIZ.erase(str);
    }

    @Override // X.InterfaceC1241000iI3
    public final String LIZIZ(String str) {
        String stringJustDisk = this.LIZ.getStringJustDisk(str, null);
        if (stringJustDisk == null) {
            return null;
        }
        return stringJustDisk;
    }

    @Override // X.InterfaceC1241000iI3
    public final String getString(String str) {
        String string = this.LIZ.getString(str, null);
        if (string == null) {
            return null;
        }
        return string;
    }

    @Override // X.InterfaceC1241000iI3
    public final void LIZJ(String str, String str2) {
        this.LIZ.storeStringJustDisk(str, str2);
    }

    @Override // X.InterfaceC1241000iI3
    public final int getInt(String str, int i) {
        return this.LIZ.getInt(str, i);
    }

    @Override // X.InterfaceC1241000iI3
    public final long getLong(String str, long j) {
        return this.LIZ.getLong(str, j);
    }

    @Override // X.InterfaceC1241000iI3
    public final void putInt(String str, int i) {
        this.LIZ.storeInt(str, i);
    }

    @Override // X.InterfaceC1241000iI3
    public final void putLong(String str, long j) {
        this.LIZ.storeLong(str, j);
    }

    @Override // X.InterfaceC1241000iI3
    public final void putString(String str, String str2) {
        this.LIZ.storeString(str, str2);
    }
}
