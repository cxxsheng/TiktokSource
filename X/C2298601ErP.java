package X;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.util.DisplayMetrics;
import androidx.core.view.ViewCompat;
import com.edu.onetex.latex.LaTeXParam;
import com.edu.onetex.latex.icon.LaTeXIcon;
import io.noties.markwon.AbstractMarkwonPlugin;
import io.noties.markwon.core.MarkwonTheme;
import io.noties.markwon.ext.onetex.LaTexHelper;
import io.noties.markwon.image.AsyncDrawable;
import io.noties.markwon.image.AsyncDrawableSpan;
import io.noties.markwon.image.ImageSizeResolver;
import io.noties.markwon.onetex.LatexMathNode;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.commonmark.node.Node;

/* renamed from: X.1ErP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public class C2298601ErP extends AbstractMarkwonPlugin {
    public final C2298521ErH LIZ;
    public final C2297711Epy LIZIZ;
    public final C2297721Epz LIZJ;
    public final Context LIZLLL;
    public final C2298611ErQ LJ;

    public AsyncDrawableSpan LIZIZ(MarkwonTheme markwonTheme, String str) {
        throw null;
    }

    public AsyncDrawableSpan LIZJ(MarkwonTheme markwonTheme, String str, boolean z, LaTeXIcon laTeXIcon, Integer num, Integer num2, Float f) {
        throw null;
    }

    public List<LaTeXIcon> LIZLLL(LaTeXParam laTeXParam) {
        throw null;
    }

    public static String LJ(String str) {
        int i;
        boolean z;
        int i2 = 0;
        String strReplace$default = StringsKt__StringsJVMKt.replace$default(str, '\n', ' ', false, 4, (Object) null);
        int length = strReplace$default.length() - 1;
        boolean z2 = false;
        while (i2 <= length) {
            if (!z2) {
                i = i2;
            } else {
                i = length;
            }
            if (strReplace$default.charAt(i) <= ' ') {
                z = true;
            } else {
                z = false;
            }
            if (!z2) {
                if (!z) {
                    z2 = true;
                } else {
                    i2++;
                }
            } else {
                if (!z) {
                    break;
                }
                length--;
            }
        }
        return strReplace$default.subSequence(i2, length + 1).toString();
    }

    public final boolean LIZ(String str) {
        List<String> list = this.LJ.LJII;
        if (list.isEmpty()) {
            return true;
        }
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            if (StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) it.next(), false, 2, (Object) null)) {
                return false;
            }
        }
        return true;
    }

    @Override // io.noties.markwon.AbstractMarkwonPlugin, io.noties.markwon.MarkwonPlugin
    public final void configureVisitor(InterfaceC2298631ErS interfaceC2298631ErS) {
        C2298611ErQ c2298611ErQ = this.LJ;
        if (c2298611ErQ.LJFF) {
            if (c2298611ErQ.LIZIZ) {
                ((C2299781EtJ) interfaceC2298631ErS).LIZ(C2328591Fyg.class, new InterfaceC2299951Eta<C2328591Fyg>() { // from class: X.1ErW
                    @Override // X.InterfaceC2299951Eta
                    public final void LIZ(Node node, InterfaceC2299621Et3 interfaceC2299621Et3) {
                        C2328591Fyg c2328591Fyg = (C2328591Fyg) node;
                        interfaceC2299621Et3.LJJIIZ(c2328591Fyg);
                        String str = c2328591Fyg.LIZLLL;
                        Intrinsics.checkExpressionValueIsNotNull(str, "jLatexMathBlock.latex()");
                        int length = interfaceC2299621Et3.length();
                        C2299081EsB c2299081EsBBuilder = interfaceC2299621Et3.builder();
                        this.LIZ.getClass();
                        c2299081EsBBuilder.LIZJ(C2298601ErP.LJ(str));
                        C2298601ErP c2298601ErP = this.LIZ;
                        MarkwonTheme markwonThemeTheme = interfaceC2299621Et3.LJJIIZI().theme();
                        Intrinsics.checkExpressionValueIsNotNull(markwonThemeTheme, "visitor.configuration().theme()");
                        interfaceC2299621Et3.LJI(length, c2298601ErP.LIZJ(markwonThemeTheme, str, true, null, null, Integer.valueOf(this.LIZ.LJ.LIZ.LJFF), Float.valueOf(this.LIZ.LJ.LIZ.LIZIZ)));
                        interfaceC2299621Et3.LJIL(c2328591Fyg);
                    }
                });
            }
            if (this.LJ.LIZJ) {
                ((C2299781EtJ) interfaceC2298631ErS).LIZ(LatexMathNode.class, new InterfaceC2299951Eta<LatexMathNode>() { // from class: X.1ErX
                    @Override // X.InterfaceC2299951Eta
                    public final void LIZ(Node node, InterfaceC2299621Et3 interfaceC2299621Et3) {
                        String str = ((LatexMathNode) node).LIZLLL;
                        Intrinsics.checkExpressionValueIsNotNull(str, "jLatexMathNode.latex()");
                        int length = interfaceC2299621Et3.length();
                        C2299081EsB c2299081EsBBuilder = interfaceC2299621Et3.builder();
                        this.LIZ.getClass();
                        c2299081EsBBuilder.LIZJ(C2298601ErP.LJ(str));
                        C2298601ErP c2298601ErP = this.LIZ;
                        MarkwonTheme markwonThemeTheme = interfaceC2299621Et3.LJJIIZI().theme();
                        Intrinsics.checkExpressionValueIsNotNull(markwonThemeTheme, "visitor.configuration().theme()");
                        interfaceC2299621Et3.LJI(length, c2298601ErP.LIZJ(markwonThemeTheme, str, false, null, null, Integer.valueOf(this.LIZ.LJ.LIZ.LJ), Float.valueOf(this.LIZ.LJ.LIZ.LIZ)));
                    }
                });
                return;
            }
            return;
        }
        if (c2298611ErQ.LIZIZ) {
            ((C2299781EtJ) interfaceC2298631ErS).LIZ(C2328591Fyg.class, new InterfaceC2299951Eta<C2328591Fyg>() { // from class: X.1ErV
                @Override // X.InterfaceC2299951Eta
                public final void LIZ(Node node, InterfaceC2299621Et3 interfaceC2299621Et3) {
                    int i;
                    C2328591Fyg c2328591Fyg = (C2328591Fyg) node;
                    interfaceC2299621Et3.LJJIIZ(c2328591Fyg);
                    String str = c2328591Fyg.LIZLLL;
                    Intrinsics.checkExpressionValueIsNotNull(str, "jLatexMathBlock.latex()");
                    C2298601ErP c2298601ErP = this.LIZ;
                    if (c2298601ErP.LJ.LJI && !c2298601ErP.LIZ(str)) {
                        int length = interfaceC2299621Et3.length();
                        C2299081EsB c2299081EsBBuilder = interfaceC2299621Et3.builder();
                        this.LIZ.getClass();
                        c2299081EsBBuilder.LIZJ(C2298601ErP.LJ(str));
                        C2298601ErP c2298601ErP2 = this.LIZ;
                        MarkwonTheme markwonThemeTheme = interfaceC2299621Et3.LJJIIZI().theme();
                        Intrinsics.checkExpressionValueIsNotNull(markwonThemeTheme, "visitor.configuration().theme()");
                        interfaceC2299621Et3.LJI(length, c2298601ErP2.LIZIZ(markwonThemeTheme, str));
                        interfaceC2299621Et3.LJIL(c2328591Fyg);
                        return;
                    }
                    C2298601ErP c2298601ErP3 = this.LIZ;
                    C2298701ErZ c2298701ErZ = c2298601ErP3.LJ.LIZ;
                    float f = c2298701ErZ.LIZIZ;
                    int i2 = c2298701ErZ.LJFF;
                    Resources resources = c2298601ErP3.LIZLLL.getResources();
                    Intrinsics.checkExpressionValueIsNotNull(resources, "context.resources");
                    DisplayMetrics displayMetrics = resources.getDisplayMetrics();
                    C2220051Bo0 c2220051Bo0 = new C2220051Bo0(Float.MAX_VALUE, 0);
                    C2220051Bo0 c2220051Bo02 = new C2220051Bo0(f, 0);
                    if (i2 != 0) {
                        i = i2;
                    } else {
                        i = ViewCompat.MEASURED_STATE_MASK;
                    }
                    LaTeXParam laTeXParam = new LaTeXParam(str, c2220051Bo0, c2220051Bo02, displayMetrics.density, 0, 0.0d, null, i, 0, false, false, null, false, 8048, null);
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    List<LaTeXIcon> listLIZLLL = this.LIZ.LIZLLL(laTeXParam);
                    LaTexHelper.LIZLLL.LIZIZ(System.currentTimeMillis() - jCurrentTimeMillis);
                    if (listLIZLLL != null) {
                        int size = listLIZLLL.size();
                        for (int i3 = 0; i3 < size; i3++) {
                            int length2 = interfaceC2299621Et3.length();
                            C2298601ErP c2298601ErP4 = this.LIZ;
                            MarkwonTheme markwonThemeTheme2 = interfaceC2299621Et3.LJJIIZI().theme();
                            Intrinsics.checkExpressionValueIsNotNull(markwonThemeTheme2, "visitor.configuration().theme()");
                            Object objLIZJ = c2298601ErP4.LIZJ(markwonThemeTheme2, str, false, listLIZLLL.get(i3), Integer.valueOf(i3), Integer.valueOf(i2), Float.valueOf(f));
                            interfaceC2299621Et3.builder().LIZJ(" ");
                            interfaceC2299621Et3.LJI(length2, objLIZJ);
                        }
                        interfaceC2299621Et3.LJIL(c2328591Fyg);
                        return;
                    }
                    if (!this.LIZ.LJ.LJI) {
                        return;
                    }
                    int length3 = interfaceC2299621Et3.length();
                    C2299081EsB c2299081EsBBuilder2 = interfaceC2299621Et3.builder();
                    this.LIZ.getClass();
                    c2299081EsBBuilder2.LIZJ(C2298601ErP.LJ(str));
                    C2298601ErP c2298601ErP5 = this.LIZ;
                    MarkwonTheme markwonThemeTheme3 = interfaceC2299621Et3.LJJIIZI().theme();
                    Intrinsics.checkExpressionValueIsNotNull(markwonThemeTheme3, "visitor.configuration().theme()");
                    interfaceC2299621Et3.LJI(length3, c2298601ErP5.LIZIZ(markwonThemeTheme3, str));
                    interfaceC2299621Et3.LJIL(c2328591Fyg);
                }
            });
        }
        if (!this.LJ.LIZJ) {
            return;
        }
        ((C2299781EtJ) interfaceC2298631ErS).LIZ(LatexMathNode.class, new InterfaceC2299951Eta<LatexMathNode>() { // from class: X.1ErU
            @Override // X.InterfaceC2299951Eta
            public final void LIZ(Node node, InterfaceC2299621Et3 interfaceC2299621Et3) {
                int i;
                String str = ((LatexMathNode) node).LIZLLL;
                Intrinsics.checkExpressionValueIsNotNull(str, "jLatexMathNode.latex()");
                C2298601ErP c2298601ErP = this.LIZ;
                C2298701ErZ c2298701ErZ = c2298601ErP.LJ.LIZ;
                float f = c2298701ErZ.LIZ;
                int i2 = c2298701ErZ.LJ;
                Resources resources = c2298601ErP.LIZLLL.getResources();
                Intrinsics.checkExpressionValueIsNotNull(resources, "context.resources");
                DisplayMetrics displayMetrics = resources.getDisplayMetrics();
                C2298601ErP c2298601ErP2 = this.LIZ;
                if (c2298601ErP2.LJ.LJI && !c2298601ErP2.LIZ(str)) {
                    int length = interfaceC2299621Et3.length();
                    C2299081EsB c2299081EsBBuilder = interfaceC2299621Et3.builder();
                    this.LIZ.getClass();
                    c2299081EsBBuilder.LIZJ(C2298601ErP.LJ(str));
                    C2298601ErP c2298601ErP3 = this.LIZ;
                    MarkwonTheme markwonThemeTheme = interfaceC2299621Et3.LJJIIZI().theme();
                    Intrinsics.checkExpressionValueIsNotNull(markwonThemeTheme, "visitor.configuration().theme()");
                    interfaceC2299621Et3.LJI(length, c2298601ErP3.LIZIZ(markwonThemeTheme, str));
                    return;
                }
                C2220051Bo0 c2220051Bo0 = new C2220051Bo0(Float.MAX_VALUE, 0);
                C2220051Bo0 c2220051Bo02 = new C2220051Bo0(f, 0);
                if (i2 != 0) {
                    i = i2;
                } else {
                    i = ViewCompat.MEASURED_STATE_MASK;
                }
                LaTeXParam laTeXParam = new LaTeXParam(str, c2220051Bo0, c2220051Bo02, displayMetrics.density, 0, 0.0d, null, i, 0, false, false, null, false, 8048, null);
                long jCurrentTimeMillis = System.currentTimeMillis();
                List<LaTeXIcon> listLIZLLL = this.LIZ.LIZLLL(laTeXParam);
                LaTexHelper.LIZLLL.LIZIZ(System.currentTimeMillis() - jCurrentTimeMillis);
                if (listLIZLLL != null) {
                    int size = listLIZLLL.size();
                    for (int i3 = 0; i3 < size; i3++) {
                        int length2 = interfaceC2299621Et3.length();
                        C2298601ErP c2298601ErP4 = this.LIZ;
                        MarkwonTheme markwonThemeTheme2 = interfaceC2299621Et3.LJJIIZI().theme();
                        Intrinsics.checkExpressionValueIsNotNull(markwonThemeTheme2, "visitor.configuration().theme()");
                        AsyncDrawableSpan asyncDrawableSpanLIZJ = c2298601ErP4.LIZJ(markwonThemeTheme2, str, false, listLIZLLL.get(i3), Integer.valueOf(i3), Integer.valueOf(i2), Float.valueOf(f));
                        interfaceC2299621Et3.builder().LIZJ(" ");
                        interfaceC2299621Et3.LJI(length2, asyncDrawableSpanLIZJ);
                    }
                    return;
                }
                if (!this.LIZ.LJ.LJI) {
                    return;
                }
                int length3 = interfaceC2299621Et3.length();
                C2299081EsB c2299081EsBBuilder2 = interfaceC2299621Et3.builder();
                this.LIZ.getClass();
                c2299081EsBBuilder2.LIZJ(C2298601ErP.LJ(str));
                C2298601ErP c2298601ErP5 = this.LIZ;
                MarkwonTheme markwonThemeTheme3 = interfaceC2299621Et3.LJJIIZI().theme();
                Intrinsics.checkExpressionValueIsNotNull(markwonThemeTheme3, "visitor.configuration().theme()");
                interfaceC2299621Et3.LJI(length3, c2298601ErP5.LIZIZ(markwonThemeTheme3, str));
            }
        });
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [X.1Epy] */
    /* JADX WARN: Type inference failed for: r1v1, types: [X.1Epz] */
    public C2298601ErP(Context context, C2298611ErQ c2298611ErQ) {
        this.LIZLLL = context;
        this.LJ = c2298611ErQ;
        this.LIZ = new C2298521ErH(context, c2298611ErQ);
        this.LIZIZ = new ImageSizeResolver(c2298611ErQ.LIZ.LIZJ) { // from class: X.1Epy
            public final boolean LIZ;

            {
                this.LIZ = z;
            }

            @Override // io.noties.markwon.image.ImageSizeResolver
            public final Rect resolveImageSize(AsyncDrawable asyncDrawable) {
                Rect bounds = asyncDrawable.getResult().getBounds();
                int lastKnownCanvasWidth = asyncDrawable.getLastKnownCanvasWidth();
                if (this.LIZ) {
                    int iWidth = bounds.width();
                    if (iWidth < lastKnownCanvasWidth) {
                        return new Rect(0, 0, lastKnownCanvasWidth, bounds.height());
                    }
                    if (iWidth > lastKnownCanvasWidth) {
                        return new Rect(0, 0, lastKnownCanvasWidth, (int) ((lastKnownCanvasWidth / (iWidth / bounds.height())) + 0.5f));
                    }
                }
                return bounds;
            }
        };
        this.LIZJ = new ImageSizeResolver(c2298611ErQ.LIZ.LIZJ) { // from class: X.1Epz
            public final boolean LIZ;

            {
                this.LIZ = z;
            }

            @Override // io.noties.markwon.image.ImageSizeResolver
            public final Rect resolveImageSize(AsyncDrawable asyncDrawable) {
                Rect bounds = asyncDrawable.getResult().getBounds();
                int lastKnownCanvasWidth = asyncDrawable.getLastKnownCanvasWidth();
                int iWidth = bounds.width();
                if (this.LIZ && iWidth > lastKnownCanvasWidth) {
                    return new Rect(0, 0, lastKnownCanvasWidth, (int) ((lastKnownCanvasWidth / (iWidth / bounds.height())) + 0.5f));
                }
                return bounds;
            }
        };
    }
}
