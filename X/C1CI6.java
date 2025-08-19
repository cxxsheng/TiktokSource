package X;

import android.content.res.ColorStateList;
import android.graphics.Shader;

/* renamed from: X.1CI6, reason: invalid class name */
/* loaded from: classes43.dex */
public final class C1CI6 {
    public final Shader LIZ;
    public final ColorStateList LIZIZ;
    public int LIZJ;

    public final boolean LIZIZ() {
        ColorStateList colorStateList;
        if (this.LIZ == null && (colorStateList = this.LIZIZ) != null && colorStateList.isStateful()) {
            return true;
        }
        return false;
    }

    public C1CI6(Shader shader, ColorStateList colorStateList, int i) {
        this.LIZ = shader;
        this.LIZIZ = colorStateList;
        this.LIZJ = i;
    }

    /* JADX WARN: Code restructure failed: missing block: B:47:0x0172, code lost:
    
        throw new org.xmlpull.v1.XmlPullParserException(r9.getPositionDescription() + ": <item> tag requires a 'color' attribute and a 'offset' attribute!");
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static X.C1CI6 LIZ(android.content.res.Resources r24, int r25, android.content.res.Resources.Theme r26) throws org.xmlpull.v1.XmlPullParserException, android.content.res.Resources.NotFoundException, java.io.IOException {
        /*
            Method dump skipped, instructions count: 562
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1CI6.LIZ(android.content.res.Resources, int, android.content.res.Resources$Theme):X.1CI6");
    }
}
