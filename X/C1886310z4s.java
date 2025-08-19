package X;

import com.bytedance.android.ec.core.imagex.common.ImageUrlParser;
import java.util.LinkedHashMap;

/* renamed from: X.0z4s, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1886310z4s implements InterfaceC1886370z4y {
    public final /* synthetic */ ImageUrlParser LIZ;

    public C1886310z4s(ImageUrlParser imageUrlParser) {
        this.LIZ = imageUrlParser;
    }

    @Override // X.InterfaceC1886670z5S
    public final String LIZIZ(String str) {
        return (String) ((LinkedHashMap) this.LIZ.LJIIZILJ).get(str);
    }

    @Override // X.InterfaceC1886670z5S
    public final boolean LIZJ(String str) {
        if (str != null && this.LIZ.LJIIZILJ.containsKey(str)) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC1886370z4y
    public final void LIZ(String str, String str2) {
        if (str != null && str2 != null) {
            this.LIZ.LJIIZILJ.put(str, str2);
        }
    }
}
