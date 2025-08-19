package X;

import android.os.Bundle;

/* renamed from: X.15tL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20704815tL implements InterfaceC20704715tK {
    public String LIZ;

    @Override // X.InterfaceC20704715tK
    public final void LIZ() {
    }

    @Override // X.InterfaceC20704715tK
    public final void type() {
    }

    @Override // X.InterfaceC20704715tK
    public final boolean checkArgs() {
        String str = this.LIZ;
        if (str != null && str.length() != 0 && this.LIZ.length() <= 10240) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC20704715tK
    public final void serialize(Bundle bundle) {
        bundle.putString("android.intent.lark.EXTRA_TEXT_OBJECT_TEXT", this.LIZ);
    }
}
