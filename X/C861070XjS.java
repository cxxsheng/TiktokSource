package X;

import com.ss.android.ugc.aweme.model.TextExtraStruct;

/* renamed from: X.0XjS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C861070XjS implements InterfaceC861590XkI {
    public final boolean LIZ;

    public C861070XjS(boolean z) {
        this.LIZ = z;
    }

    @Override // X.InterfaceC861590XkI
    public final boolean LIZ(TextExtraStruct textExtraStruct) {
        if (!this.LIZ && textExtraStruct.getType() == 1) {
            return true;
        }
        return false;
    }
}
