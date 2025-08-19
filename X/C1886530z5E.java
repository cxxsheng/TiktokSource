package X;

import com.bytedance.android.ec.core.imagex.tmplConv.ECImageXUrlEditorImpl;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0z5E, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1886530z5E implements InterfaceC974100bLZ {
    public final int LIZ;
    public final ECImageXUrlEditorImpl.TmplParamType LIZIZ;
    public Integer LIZJ;
    public boolean LIZLLL;
    public boolean LJ;
    public final /* synthetic */ ECImageXUrlEditorImpl LJFF;

    public C1886530z5E() {
        throw null;
    }

    @Override // X.InterfaceC1884740z2L
    public final Integer getValue() {
        Integer num = this.LIZJ;
        if (num == null) {
            if (this.LIZLLL) {
                return Integer.valueOf(this.LIZ);
            }
            return null;
        }
        return num;
    }

    public final String LIZLLL() {
        String string;
        int iIntValue;
        if (C1886560z5H.LIZ[this.LIZIZ.ordinal()] == 1) {
            Integer value = getValue();
            if (value != null) {
                iIntValue = value.intValue();
            } else {
                iIntValue = 0;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append('q');
            sb.append(iIntValue);
            return StringBuilderCache.release(sb);
        }
        Integer value2 = getValue();
        if (value2 != null && (string = value2.toString()) != null) {
            return string;
        }
        return "0";
    }

    @Override // X.InterfaceC974100bLZ
    public final void LIZIZ(Integer num) {
        LIZJ(num);
    }

    @Override // X.InterfaceC974100bLZ
    public final boolean LIZJ(Integer num) {
        ECImageXUrlEditorImpl eCImageXUrlEditorImpl = this.LJFF;
        boolean z = false;
        if (!eCImageXUrlEditorImpl.LIZLLL && eCImageXUrlEditorImpl.LIZJ.LJIL) {
            if (!Intrinsics.areEqual(num, this.LIZJ)) {
                ECImageXUrlEditorImpl eCImageXUrlEditorImpl2 = this.LJFF;
                boolean z2 = eCImageXUrlEditorImpl2.LJFF;
                if (z2 || (this.LIZLLL && this.LJ)) {
                    this.LIZJ = num;
                    if (!z2 && !eCImageXUrlEditorImpl2.LJ) {
                        eCImageXUrlEditorImpl2.LJ = true;
                    }
                    z = true;
                }
            } else {
                z = true;
            }
        }
        if (this.LJFF.LJFF && z) {
            this.LIZLLL = true;
        }
        return z;
    }

    @Override // X.InterfaceC1884740z2L
    public final Integer LIZ(String str) {
        boolean z;
        int i;
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            return null;
        }
        if ((this.LIZIZ != ECImageXUrlEditorImpl.TmplParamType.QUALITY || str.charAt(0) != 'q') && str.charAt(0) != 'Q') {
            i = 0;
        } else {
            i = 1;
        }
        int length = str.length();
        int i2 = 0;
        while (i < length) {
            char cCharAt = str.charAt(i);
            if ('0' > cCharAt || cCharAt >= ':') {
                return null;
            }
            i2 = (i2 * 10) + (cCharAt - '0');
            i++;
        }
        return Integer.valueOf(i2);
    }

    public C1886530z5E(ECImageXUrlEditorImpl eCImageXUrlEditorImpl, ECImageXUrlEditorImpl.TmplParamType type, int i) {
        type = (i & 2) != 0 ? ECImageXUrlEditorImpl.TmplParamType.NUMBER : type;
        Intrinsics.checkNotNullParameter(type, "type");
        this.LJFF = eCImageXUrlEditorImpl;
        this.LIZ = 0;
        this.LIZIZ = type;
    }
}
