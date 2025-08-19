package X;

import com.ss.android.ugc.aweme.poi.lynx.element.base.input.PoiLynxBaseInputView;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Eiz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2293381Eiz implements InterfaceC2293611EjM {
    public int a = 140;
    public CharSequence b = "";
    public final /* synthetic */ PoiLynxBaseInputView c;

    @Override // X.InterfaceC2293611EjM
    public final InterfaceC2293611EjM o0(int i) {
        this.a = i;
        return this;
    }

    @Override // X.InterfaceC2293611EjM
    public final InterfaceC2293611EjM LLJLLIL(String pattern) {
        Intrinsics.checkNotNullParameter(pattern, "pattern");
        this.b = pattern;
        return this;
    }

    public C2293381Eiz(PoiLynxBaseInputView poiLynxBaseInputView) {
        this.c = poiLynxBaseInputView;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0048  */
    @Override // android.text.InputFilter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.CharSequence filter(java.lang.CharSequence r10, int r11, int r12, android.text.Spanned r13, int r14, int r15) {
        /*
            Method dump skipped, instructions count: 414
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2293381Eiz.filter(java.lang.CharSequence, int, int, android.text.Spanned, int, int):java.lang.CharSequence");
    }
}
