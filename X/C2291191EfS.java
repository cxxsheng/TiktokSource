package X;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.Typeface;
import android.graphics.Xfermode;
import android.view.View;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.TypeCastException;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1EfS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2291191EfS implements InterfaceC2288411Eay {
    public final HashMap<String, List<AbstractC2291291Efc>> LIZ = new HashMap<>();
    public final List<AbstractC2291291Efc> LIZIZ = new ArrayList();
    public final List<AbstractC2291291Efc> LIZJ = new ArrayList();
    public C2291341Efh LIZLLL;

    @Override // X.InterfaceC2288411Eay
    public final List<AbstractC2291291Efc> LIZ() {
        return this.LIZIZ;
    }

    @Override // X.InterfaceC2288411Eay
    public final List<AbstractC2291291Efc> LIZIZ() {
        return this.LIZJ;
    }

    public final void LIZLLL(List<AbstractC2291291Efc> list) {
        for (AbstractC2291291Efc abstractC2291291Efc : list) {
            List<AbstractC2291291Efc> arrayList = this.LIZ.get(abstractC2291291Efc.LIZ);
            if (arrayList == null) {
                arrayList = new ArrayList<>();
                this.LIZ.put(abstractC2291291Efc.LIZ, arrayList);
            }
            arrayList.add(abstractC2291291Efc);
        }
        list.clear();
    }

    public final AbstractC2291291Efc LJ(HashMap<String, Object> map) {
        String string;
        List<AbstractC2291291Efc> list;
        AbstractC2291291Efc abstractC2291291EfcRemove;
        Object obj = map.get("tp");
        AbstractC2291291Efc abstractC2291291Efc = null;
        if (obj != null && (string = obj.toString()) != null) {
            if (this.LIZ.containsKey(string) && (list = this.LIZ.get(string)) != null && (!list.isEmpty()) && (abstractC2291291EfcRemove = list.remove(0)) != null) {
                abstractC2291291Efc = abstractC2291291EfcRemove;
            } else {
                switch (string.hashCode()) {
                    case 3181:
                        if (string.equals("cp")) {
                            abstractC2291291Efc = new AbstractC2291291Efc() { // from class: X.1EfU
                                public Path LIZIZ;

                                @Override // X.AbstractC2291291Efc
                                public final String LJII() {
                                    return "cp";
                                }

                                @Override // X.AbstractC2291291Efc
                                public final void LIZIZ(C2288401Eax c2288401Eax) {
                                    Path path = this.LIZIZ;
                                    if (path != null) {
                                        c2288401Eax.LIZ().clipPath(path);
                                    }
                                }

                                @Override // X.AbstractC2291291Efc
                                public final void LJI(Map<String, ? extends Object> map2, C2291341Efh c2291341Efh) {
                                    this.LIZIZ = (Path) CollectionsKt___CollectionsKt.last((List) c2291341Efh.LJIIIZ);
                                    c2291341Efh.LJIIIIZZ = true;
                                }
                            };
                            break;
                        }
                        break;
                    case 3183:
                        if (string.equals("cr")) {
                            abstractC2291291Efc = new AbstractC2291291Efc() { // from class: X.1EfP
                                public RectF LIZIZ;

                                @Override // X.AbstractC2291291Efc
                                public final String LJII() {
                                    return "cr";
                                }

                                @Override // X.AbstractC2291291Efc
                                public final void LIZIZ(C2288401Eax c2288401Eax) {
                                    RectF rectF = this.LIZIZ;
                                    if (rectF != null) {
                                        c2288401Eax.LIZ().drawRect(rectF, c2288401Eax.LIZJ);
                                    }
                                }

                                @Override // X.AbstractC2291291Efc
                                public final void LJI(Map<String, ? extends Object> map2, C2291341Efh c2291341Efh) {
                                    this.LIZIZ = new RectF();
                                    float fLIZJ = AbstractC2291291Efc.LIZJ("x", map2);
                                    float fLIZJ2 = AbstractC2291291Efc.LIZJ("y", map2);
                                    RectF rectF = this.LIZIZ;
                                    if (rectF != null) {
                                        rectF.left = fLIZJ;
                                        rectF.top = fLIZJ2;
                                        rectF.right = AbstractC2291291Efc.LIZJ("w", map2) + fLIZJ;
                                        rectF.bottom = fLIZJ + AbstractC2291291Efc.LIZJ("h", map2);
                                    }
                                }
                            };
                            break;
                        }
                        break;
                    case 3276:
                        if (string.equals("fr")) {
                            abstractC2291291Efc = new AbstractC2291291Efc() { // from class: X.1EfZ
                                public int LIZIZ;
                                public int LIZJ;
                                public int LIZLLL;
                                public final Rect LJ = new Rect();

                                @Override // X.AbstractC2291291Efc
                                public final String LJII() {
                                    return "fr";
                                }

                                @Override // X.AbstractC2291291Efc
                                public final void LIZIZ(C2288401Eax c2288401Eax) {
                                    c2288401Eax.LIZIZ.setStyle(Paint.Style.FILL);
                                    c2288401Eax.LIZIZ.setColor(c2288401Eax.LIZLLL.LIZIZ);
                                    c2288401Eax.LIZIZ.setAlpha(c2288401Eax.LIZLLL.LIZJ);
                                    c2288401Eax.LIZ().drawRect(this.LJ, c2288401Eax.LIZIZ);
                                }

                                @Override // X.AbstractC2291291Efc
                                public final void LJI(Map<String, ? extends Object> map2, C2291341Efh c2291341Efh) {
                                    this.LIZIZ = AbstractC2291291Efc.LJ(map2, "x");
                                    this.LIZJ = AbstractC2291291Efc.LJ(map2, "y");
                                    this.LIZLLL = AbstractC2291291Efc.LJ(map2, "w");
                                    int iLJ = AbstractC2291291Efc.LJ(map2, "h");
                                    Rect rect = this.LJ;
                                    int i = this.LIZIZ;
                                    rect.left = i;
                                    rect.right = i + this.LIZLLL;
                                    int i2 = this.LIZJ;
                                    rect.top = i2;
                                    rect.bottom = i2 + iLJ;
                                }
                            };
                            break;
                        }
                        break;
                    case 3278:
                        if (string.equals("ft")) {
                            abstractC2291291Efc = new AbstractC2291291Efc() { // from class: X.1Efd
                                public String LIZIZ = "";
                                public float LIZJ;
                                public float LIZLLL;

                                @Override // X.AbstractC2291291Efc
                                public final String LJII() {
                                    return "ft";
                                }

                                @Override // X.AbstractC2291291Efc
                                public final void LIZIZ(C2288401Eax c2288401Eax) {
                                    c2288401Eax.LIZIZ.setStyle(Paint.Style.FILL);
                                    c2288401Eax.LIZIZ.setColor(c2288401Eax.LIZLLL.LIZIZ);
                                    c2288401Eax.LIZIZ.setAlpha(c2288401Eax.LIZLLL.LIZJ);
                                    c2288401Eax.LIZ().drawText(this.LIZIZ, this.LIZJ, AbstractC2291291Efc.LIZ(this.LIZLLL, c2288401Eax.LIZIZ, c2288401Eax.LIZLLL.LIZLLL), c2288401Eax.LIZIZ);
                                }

                                @Override // X.AbstractC2291291Efc
                                public final void LJI(Map<String, ? extends Object> map2, C2291341Efh c2291341Efh) {
                                    String string2;
                                    this.LIZJ = AbstractC2291291Efc.LIZJ("x", map2);
                                    this.LIZLLL = AbstractC2291291Efc.LIZJ("y", map2);
                                    Object obj2 = map2.get("text");
                                    if (obj2 == null || (string2 = obj2.toString()) == null) {
                                        string2 = "";
                                    }
                                    this.LIZIZ = string2;
                                }
                            };
                            break;
                        }
                        break;
                    case 3355:
                        if (string.equals("id")) {
                            abstractC2291291Efc = new AbstractC2291291Efc() { // from class: X.1Efb
                                public Bitmap LIZIZ;
                                public float LIZJ;
                                public float LIZLLL;
                                public int LJ;
                                public int LJFF;

                                @Override // X.AbstractC2291291Efc
                                public final String LJII() {
                                    return "id";
                                }

                                @Override // X.AbstractC2291291Efc
                                public final void LIZIZ(C2288401Eax c2288401Eax) {
                                    Bitmap bitmap = this.LIZIZ;
                                    if (bitmap != null) {
                                        c2288401Eax.LIZ().drawBitmap(bitmap, this.LIZJ, this.LIZLLL, c2288401Eax.LIZIZ);
                                    }
                                }

                                @Override // X.AbstractC2291291Efc
                                public final void LJI(Map<String, ? extends Object> map2, C2291341Efh c2291341Efh) {
                                    this.LIZJ = AbstractC2291291Efc.LIZJ("x", map2);
                                    this.LIZLLL = AbstractC2291291Efc.LIZJ("y", map2);
                                    this.LJ = AbstractC2291291Efc.LJ(map2, "w");
                                    this.LJFF = AbstractC2291291Efc.LJ(map2, "h");
                                    ArrayList arrayList = new ArrayList();
                                    Object obj2 = map2.get("id");
                                    if (obj2 != null) {
                                        List list2 = (List) obj2;
                                        int size = list2.size();
                                        for (int i = 0; i < size; i++) {
                                            Object obj3 = list2.get(i);
                                            if (obj3 != null) {
                                                arrayList.add(Integer.valueOf((int) ((Double) obj3).doubleValue()));
                                            } else {
                                                throw new TypeCastException("null cannot be cast to non-null type kotlin.Double");
                                            }
                                        }
                                        int[] intArray = CollectionsKt___CollectionsKt.toIntArray(arrayList);
                                        int length = intArray.length / 4;
                                        int[] iArr = new int[length];
                                        for (int i2 = 0; i2 < length; i2++) {
                                            int i3 = i2 * 4;
                                            iArr[i2] = Color.argb(intArray[i3 + 3], intArray[i3], intArray[i3 + 1], intArray[i3 + 2]);
                                        }
                                        this.LIZIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(iArr, this.LJ, this.LJFF, Bitmap.Config.ARGB_8888);
                                        return;
                                    }
                                    throw new TypeCastException("null cannot be cast to non-null type kotlin.collections.List<*>");
                                }
                            };
                            break;
                        }
                        break;
                    case 3364:
                        if (string.equals("im")) {
                            abstractC2291291Efc = new AbstractC2291291Efc() { // from class: X.1EfY
                                public final int LIZIZ = 1;
                                public String LIZJ;
                                public float LIZLLL;
                                public float LJ;
                                public float LJFF;
                                public float LJI;
                                public float LJII;
                                public float LJIIIIZZ;
                                public float LJIIIZ;
                                public float LJIIJ;

                                @Override // X.AbstractC2291291Efc
                                public final String LJII() {
                                    return "im";
                                }

                                @Override // X.AbstractC2291291Efc
                                public final void LIZIZ(C2288401Eax c2288401Eax) {
                                    Bitmap bitmap = c2288401Eax.LIZLLL.LJIIJ.get(this.LIZJ);
                                    if (bitmap != null) {
                                        int i = this.LIZIZ;
                                        if (i == 0) {
                                            c2288401Eax.LIZ().drawBitmap(bitmap, this.LIZLLL, this.LJ, c2288401Eax.LIZIZ);
                                            return;
                                        }
                                        if (i == 1) {
                                            Canvas canvasLIZ = c2288401Eax.LIZ();
                                            float f = this.LIZLLL;
                                            float f2 = this.LJ;
                                            canvasLIZ.drawBitmap(bitmap, (Rect) null, new RectF(f, f2, this.LJFF + f, this.LJI + f2), c2288401Eax.LIZIZ);
                                            return;
                                        }
                                        if (i != 2) {
                                            return;
                                        }
                                        Canvas canvasLIZ2 = c2288401Eax.LIZ();
                                        float f3 = this.LJII;
                                        float f4 = this.LJIIIIZZ;
                                        Rect rect = new Rect((int) f3, (int) f4, (int) (f3 + this.LJIIIZ), (int) (f4 + this.LJIIJ));
                                        float f5 = this.LIZLLL;
                                        float f6 = this.LJ;
                                        canvasLIZ2.drawBitmap(bitmap, rect, new RectF(f5, f6, this.LJFF + f5, this.LJI + f6), c2288401Eax.LIZIZ);
                                    }
                                }

                                /* JADX WARN: Multi-variable type inference failed */
                                /* JADX WARN: Type inference failed for: r0v13, types: [X.1Efi] */
                                @Override // X.AbstractC2291291Efc
                                public final void LJI(Map<String, ? extends Object> map2, final C2291341Efh c2291341Efh) {
                                    InterfaceC1614420s0L interfaceC1614420s0L;
                                    Object obj2 = map2.get("st");
                                    Object obj3 = null;
                                    if (!(obj2 instanceof String)) {
                                        obj2 = null;
                                    }
                                    String str = (String) obj2;
                                    Object obj4 = map2.get("im");
                                    if (obj4 instanceof String) {
                                        obj3 = obj4;
                                    }
                                    String str2 = (String) obj3;
                                    this.LIZJ = str2;
                                    if (str2 != null && str2.length() != 0 && str != null && str.length() != 0) {
                                        int iHashCode = str.hashCode();
                                        if (iHashCode != 115) {
                                            if (iHashCode != 3178) {
                                                if (iHashCode == 3180 && str.equals("co")) {
                                                    this.LIZLLL = AbstractC2291291Efc.LIZJ("x", map2);
                                                    this.LJ = AbstractC2291291Efc.LIZJ("y", map2);
                                                    this.LJFF = AbstractC2291291Efc.LIZJ("w", map2);
                                                    this.LJI = AbstractC2291291Efc.LIZJ("h", map2);
                                                    this.LJII = AbstractC2291291Efc.LIZJ("sx", map2);
                                                    this.LJIIIIZZ = AbstractC2291291Efc.LIZJ("sy", map2);
                                                    this.LJIIIZ = AbstractC2291291Efc.LIZJ("sw", map2);
                                                    this.LJIIJ = AbstractC2291291Efc.LIZJ("sh", map2);
                                                }
                                            } else if (str.equals("cm")) {
                                                this.LIZLLL = AbstractC2291291Efc.LIZJ("x", map2);
                                                this.LJ = AbstractC2291291Efc.LIZJ("y", map2);
                                                this.LJFF = AbstractC2291291Efc.LIZJ("w", map2);
                                                this.LJI = AbstractC2291291Efc.LIZJ("h", map2);
                                            }
                                        } else if (str.equals("s")) {
                                            this.LIZLLL = AbstractC2291291Efc.LIZJ("x", map2);
                                            this.LJ = AbstractC2291291Efc.LIZJ("y", map2);
                                        }
                                        final String str3 = this.LIZJ;
                                        if (str3 != null && c2291341Efh.LJIIJ.get(str3) == null && (interfaceC1614420s0L = c2291341Efh.LJIIJJI) != 0) {
                                            interfaceC1614420s0L.LIZ(str3, new InterfaceC1614410s0K() { // from class: X.1Efi
                                                @Override // X.InterfaceC1614410s0K
                                                public final void onSuccess(Bitmap bitmap) {
                                                    c2291341Efh.LJIIJ.put(str3, bitmap);
                                                    View view = c2291341Efh.LJIIL;
                                                    if (view != null) {
                                                        view.invalidate();
                                                    }
                                                }
                                            });
                                        }
                                    }
                                }
                            };
                            break;
                        }
                        break;
                    case 3587:
                        if (string.equals("ps")) {
                            abstractC2291291Efc = new AbstractC2291291Efc() { // from class: X.1Efg
                                public float LJIIIIZZ;
                                public float LJIIIZ;
                                public float LJIIJ;
                                public float LJIIJJI;
                                public int LJIIL;
                                public Shader LJIILIIL;
                                public Xfermode LJIILJJIL;
                                public Typeface LJIIZILJ;
                                public boolean LJIJ;
                                public Paint.Cap LIZIZ = Paint.Cap.BUTT;
                                public Paint.Join LIZJ = Paint.Join.BEVEL;
                                public Paint.Align LIZLLL = Paint.Align.LEFT;
                                public float LJ = 20.0f;
                                public int LJFF = ViewCompat.MEASURED_STATE_MASK;
                                public int LJI = ViewCompat.MEASURED_STATE_MASK;
                                public float LJII = 20.0f;
                                public String LJIILL = "";
                                public String LJIILLIIL = "alphabetic";

                                @Override // X.AbstractC2291291Efc
                                public final String LJII() {
                                    return "ps";
                                }

                                {
                                    Typeface typeface = Typeface.DEFAULT;
                                    Intrinsics.checkExpressionValueIsNotNull(typeface, "Typeface.DEFAULT");
                                    this.LJIIZILJ = typeface;
                                }

                                /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
                                @Override // X.AbstractC2291291Efc
                                public final void LIZIZ(C2288401Eax c2288401Eax) {
                                    Shader shader;
                                    Shader shader2;
                                    String str = this.LJIILL;
                                    switch (str.hashCode()) {
                                        case 3104:
                                            if (str.equals("aa")) {
                                                c2288401Eax.LIZIZ.setAntiAlias(this.LJIJ);
                                                break;
                                            }
                                            break;
                                        case 3146:
                                            if (str.equals("bl")) {
                                                c2288401Eax.LIZLLL.LIZLLL = this.LJIILLIIL;
                                                break;
                                            }
                                            break;
                                        case 3277:
                                            if (str.equals("fs")) {
                                                c2288401Eax.LIZIZ.setShader(null);
                                                c2288401Eax.LIZLLL.LIZIZ = this.LJFF;
                                                break;
                                            }
                                            break;
                                        case 3278:
                                            if (str.equals("ft")) {
                                                Paint paint = c2288401Eax.LIZIZ;
                                                paint.setTypeface(this.LJIIZILJ);
                                                paint.setTextSize(this.LJII);
                                                break;
                                            }
                                            break;
                                        case 3447:
                                            if (str.equals("lc")) {
                                                c2288401Eax.LIZIZ.setStrokeCap(this.LIZIZ);
                                                break;
                                            }
                                            break;
                                        case 3454:
                                            if (str.equals("lj")) {
                                                c2288401Eax.LIZIZ.setStrokeJoin(this.LIZJ);
                                                break;
                                            }
                                            break;
                                        case 3467:
                                            if (str.equals("lw")) {
                                                c2288401Eax.LIZIZ.setStrokeWidth(this.LJ);
                                                break;
                                            }
                                            break;
                                        case 3487:
                                            if (str.equals("ml")) {
                                                c2288401Eax.LIZIZ.setStrokeMiter(this.LJIIIIZZ);
                                                break;
                                            }
                                            break;
                                        case 3664:
                                            if (str.equals("sc")) {
                                                C2291341Efh c2291341Efh = c2288401Eax.LIZLLL;
                                                int i = this.LJIIL;
                                                c2291341Efh.LJII = i;
                                                c2288401Eax.LIZIZ.setShadowLayer(c2291341Efh.LJI, c2291341Efh.LJ, c2291341Efh.LJFF, i);
                                                break;
                                            }
                                            break;
                                        case 3679:
                                            if (str.equals("sr")) {
                                                C2291341Efh c2291341Efh2 = c2288401Eax.LIZLLL;
                                                float f = this.LJIIJJI;
                                                c2291341Efh2.LJI = f;
                                                c2288401Eax.LIZIZ.setShadowLayer(f, c2291341Efh2.LJ, c2291341Efh2.LJFF, c2291341Efh2.LJII);
                                                break;
                                            }
                                            break;
                                        case 3680:
                                            if (str.equals("ss")) {
                                                c2288401Eax.LIZIZ.setShader(null);
                                                c2288401Eax.LIZLLL.LIZ = this.LJI;
                                                break;
                                            }
                                            break;
                                        case 3685:
                                            if (str.equals("sx")) {
                                                C2291341Efh c2291341Efh3 = c2288401Eax.LIZLLL;
                                                float f2 = this.LJIIIZ;
                                                c2291341Efh3.LJ = f2;
                                                c2288401Eax.LIZIZ.setShadowLayer(c2291341Efh3.LJI, f2, c2291341Efh3.LJFF, c2291341Efh3.LJII);
                                                break;
                                            }
                                            break;
                                        case 3686:
                                            if (str.equals("sy")) {
                                                C2291341Efh c2291341Efh4 = c2288401Eax.LIZLLL;
                                                float f3 = this.LJIIJ;
                                                c2291341Efh4.LJFF = f3;
                                                c2288401Eax.LIZIZ.setShadowLayer(c2291341Efh4.LJI, c2291341Efh4.LJ, f3, c2291341Efh4.LJII);
                                                break;
                                            }
                                            break;
                                        case 3693:
                                            if (str.equals("ta")) {
                                                c2288401Eax.LIZIZ.setTextAlign(this.LIZLLL);
                                                break;
                                            }
                                            break;
                                        case 102163:
                                            if (str.equals("gco")) {
                                                c2288401Eax.LIZIZ.setXfermode(this.LJIILJJIL);
                                                break;
                                            }
                                            break;
                                        case 113963:
                                            if (str.equals("sld") && (shader2 = this.LJIILIIL) != null) {
                                                c2288401Eax.LIZIZ.setShader(shader2);
                                                break;
                                            }
                                            break;
                                        case 114149:
                                            if (str.equals("srd") && (shader = this.LJIILIIL) != null) {
                                                c2288401Eax.LIZIZ.setShader(shader);
                                                break;
                                            }
                                            break;
                                    }
                                }

                                /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
                                /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
                                java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
                                	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
                                	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
                                	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
                                	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
                                 */
                                /* JADX WARN: Removed duplicated region for block: B:134:0x01ec  */
                                /* JADX WARN: Removed duplicated region for block: B:161:0x0246  */
                                /* JADX WARN: Removed duplicated region for block: B:70:0x0107  */
                                /* JADX WARN: Removed duplicated region for block: B:92:0x014c  */
                                @Override // X.AbstractC2291291Efc
                                /*
                                    Code decompiled incorrectly, please refer to instructions dump.
                                    To view partially-correct add '--show-bad-code' argument
                                */
                                public final void LJI(java.util.Map<java.lang.String, ? extends java.lang.Object> r12, X.C2291341Efh r13) {
                                    /*
                                        Method dump skipped, instructions count: 1040
                                        To view this dump add '--comments-level debug' option
                                    */
                                    throw new UnsupportedOperationException("Method not decompiled: X.C2291331Efg.LJI(java.util.Map, X.1Efh):void");
                                }
                            };
                            break;
                        }
                        break;
                    case 3645:
                        if (string.equals("ro")) {
                            abstractC2291291Efc = new AbstractC2291291Efc() { // from class: X.1EfQ
                                public float LIZIZ;

                                @Override // X.AbstractC2291291Efc
                                public final String LJII() {
                                    return "ro";
                                }

                                @Override // X.AbstractC2291291Efc
                                public final void LIZIZ(C2288401Eax c2288401Eax) {
                                    c2288401Eax.LIZ().rotate(this.LIZIZ);
                                }

                                @Override // X.AbstractC2291291Efc
                                public final void LJI(Map<String, ? extends Object> map2, C2291341Efh c2291341Efh) {
                                    this.LIZIZ = (float) ((AbstractC2291291Efc.LIZJ("degree", map2) / 3.141592653589793d) * 180);
                                }
                            };
                            break;
                        }
                        break;
                    case 3664:
                        if (string.equals("sc")) {
                            abstractC2291291Efc = new AbstractC2291291Efc() { // from class: X.1EfW
                                public float LIZIZ = 1.0f;
                                public float LIZJ = 1.0f;

                                @Override // X.AbstractC2291291Efc
                                public final String LJII() {
                                    return "sc";
                                }

                                @Override // X.AbstractC2291291Efc
                                public final void LIZIZ(C2288401Eax c2288401Eax) {
                                    c2288401Eax.LIZ().scale(this.LIZIZ, this.LIZJ);
                                }

                                @Override // X.AbstractC2291291Efc
                                public final void LJI(Map<String, ? extends Object> map2, C2291341Efh c2291341Efh) {
                                    this.LIZIZ = AbstractC2291291Efc.LIZJ("sX", map2);
                                    this.LIZJ = AbstractC2291291Efc.LIZJ("sY", map2);
                                }
                            };
                            break;
                        }
                        break;
                    case 3679:
                        if (string.equals("sr")) {
                            abstractC2291291Efc = new AbstractC2291291Efc() { // from class: X.1Efa
                                public int LIZIZ;
                                public int LIZJ;
                                public int LIZLLL;
                                public final Rect LJ = new Rect();

                                @Override // X.AbstractC2291291Efc
                                public final String LJII() {
                                    return "sr";
                                }

                                @Override // X.AbstractC2291291Efc
                                public final void LIZIZ(C2288401Eax c2288401Eax) {
                                    c2288401Eax.LIZIZ.setStyle(Paint.Style.STROKE);
                                    c2288401Eax.LIZIZ.setColor(c2288401Eax.LIZLLL.LIZ);
                                    c2288401Eax.LIZIZ.setAlpha(c2288401Eax.LIZLLL.LIZJ);
                                    c2288401Eax.LIZ().drawRect(this.LJ, c2288401Eax.LIZIZ);
                                }

                                @Override // X.AbstractC2291291Efc
                                public final void LJI(Map<String, ? extends Object> map2, C2291341Efh c2291341Efh) {
                                    this.LIZIZ = AbstractC2291291Efc.LJ(map2, "x");
                                    this.LIZJ = AbstractC2291291Efc.LJ(map2, "y");
                                    this.LIZLLL = AbstractC2291291Efc.LJ(map2, "w");
                                    int iLJ = AbstractC2291291Efc.LJ(map2, "h");
                                    Rect rect = this.LJ;
                                    int i = this.LIZIZ;
                                    rect.left = i;
                                    rect.right = i + this.LIZLLL;
                                    int i2 = this.LIZJ;
                                    rect.top = i2;
                                    rect.bottom = i2 + iLJ;
                                }
                            };
                            break;
                        }
                        break;
                    case 3681:
                        if (string.equals("st")) {
                            abstractC2291291Efc = new AbstractC2291291Efc() { // from class: X.1Efe
                                public String LIZIZ = "";
                                public float LIZJ;
                                public float LIZLLL;

                                @Override // X.AbstractC2291291Efc
                                public final String LJII() {
                                    return "st";
                                }

                                @Override // X.AbstractC2291291Efc
                                public final void LIZIZ(C2288401Eax c2288401Eax) {
                                    c2288401Eax.LIZIZ.setStyle(Paint.Style.STROKE);
                                    c2288401Eax.LIZIZ.setColor(c2288401Eax.LIZLLL.LIZ);
                                    c2288401Eax.LIZIZ.setAlpha(c2288401Eax.LIZLLL.LIZJ);
                                    c2288401Eax.LIZ().drawText(this.LIZIZ, this.LIZJ, AbstractC2291291Efc.LIZ(this.LIZLLL, c2288401Eax.LIZIZ, c2288401Eax.LIZLLL.LIZLLL), c2288401Eax.LIZIZ);
                                }

                                @Override // X.AbstractC2291291Efc
                                public final void LJI(Map<String, ? extends Object> map2, C2291341Efh c2291341Efh) {
                                    String string2;
                                    this.LIZJ = AbstractC2291291Efc.LIZJ("x", map2);
                                    this.LIZLLL = AbstractC2291291Efc.LIZJ("y", map2);
                                    Object obj2 = map2.get("text");
                                    if (obj2 == null || (string2 = obj2.toString()) == null) {
                                        string2 = "";
                                    }
                                    this.LIZIZ = string2;
                                }
                            };
                            break;
                        }
                        break;
                    case 3698:
                        if (string.equals("tf")) {
                            abstractC2291291Efc = new AbstractC2291291Efc() { // from class: X.1EfT
                                public float LIZIZ;
                                public float LIZJ;
                                public float LIZLLL = 1.0f;
                                public float LJ = 1.0f;
                                public float LJFF;
                                public float LJI;

                                @Override // X.AbstractC2291291Efc
                                public final String LJII() {
                                    return "tf";
                                }

                                @Override // X.AbstractC2291291Efc
                                public final void LIZIZ(C2288401Eax c2288401Eax) {
                                    c2288401Eax.LIZ().scale(this.LIZLLL, this.LJ);
                                    c2288401Eax.LIZ().skew(this.LIZIZ, this.LIZJ);
                                    c2288401Eax.LIZ().translate(this.LJFF, this.LJI);
                                }

                                @Override // X.AbstractC2291291Efc
                                public final void LJI(Map<String, ? extends Object> map2, C2291341Efh c2291341Efh) {
                                    this.LIZIZ = AbstractC2291291Efc.LIZJ("kx", map2);
                                    this.LIZJ = AbstractC2291291Efc.LIZJ("ky", map2);
                                    this.LIZLLL = AbstractC2291291Efc.LIZJ("sx", map2);
                                    this.LJ = AbstractC2291291Efc.LIZJ("sy", map2);
                                    this.LJFF = AbstractC2291291Efc.LIZJ("dx", map2);
                                    this.LJI = AbstractC2291291Efc.LIZJ("dy", map2);
                                }
                            };
                            break;
                        }
                        break;
                    case 3711:
                        if (string.equals("ts")) {
                            abstractC2291291Efc = new AbstractC2291291Efc() { // from class: X.1EfV
                                public float LIZIZ;
                                public float LIZJ;

                                @Override // X.AbstractC2291291Efc
                                public final String LJII() {
                                    return "ts";
                                }

                                @Override // X.AbstractC2291291Efc
                                public final void LIZIZ(C2288401Eax c2288401Eax) {
                                    c2288401Eax.LIZ().translate(this.LIZIZ, this.LIZJ);
                                }

                                @Override // X.AbstractC2291291Efc
                                public final void LJI(Map<String, ? extends Object> map2, C2291341Efh c2291341Efh) {
                                    this.LIZIZ = AbstractC2291291Efc.LIZJ("dx", map2);
                                    this.LIZJ = AbstractC2291291Efc.LIZJ("dy", map2);
                                }
                            };
                            break;
                        }
                        break;
                    case 110754:
                        if (string.equals("pas")) {
                            abstractC2291291Efc = new AbstractC2291291Efc() { // from class: X.1Eff
                                public int LIZIZ;
                                public Path LIZJ;

                                @Override // X.AbstractC2291291Efc
                                public final String LJII() {
                                    return "pas";
                                }

                                public static void LJIIIIZZ(C2291341Efh c2291341Efh) {
                                    if (((ArrayList) c2291341Efh.LJIIIZ).isEmpty()) {
                                        ((ArrayList) c2291341Efh.LJIIIZ).add(new Path());
                                        if (c2291341Efh.LJIIIIZZ) {
                                            c2291341Efh.LJIIIIZZ = false;
                                        }
                                    }
                                }

                                @Override // X.AbstractC2291291Efc
                                public final void LIZIZ(C2288401Eax c2288401Eax) {
                                    Path path = this.LIZJ;
                                    if (path != null) {
                                        if (this.LIZIZ == 0) {
                                            c2288401Eax.LIZIZ.setStyle(Paint.Style.FILL);
                                            c2288401Eax.LIZIZ.setColor(c2288401Eax.LIZLLL.LIZIZ);
                                            c2288401Eax.LIZIZ.setAlpha(c2288401Eax.LIZLLL.LIZJ);
                                            c2288401Eax.LIZ().drawPath(path, c2288401Eax.LIZIZ);
                                            return;
                                        }
                                        c2288401Eax.LIZIZ.setStyle(Paint.Style.STROKE);
                                        c2288401Eax.LIZIZ.setColor(c2288401Eax.LIZLLL.LIZ);
                                        c2288401Eax.LIZIZ.setAlpha(c2288401Eax.LIZLLL.LIZJ);
                                        c2288401Eax.LIZ().drawPath(path, c2288401Eax.LIZIZ);
                                    }
                                }

                                @Override // X.AbstractC2291291Efc
                                public final void LJI(Map<String, ? extends Object> map2, C2291341Efh c2291341Efh) {
                                    Object obj2 = map2.get("st");
                                    if (obj2 == null) {
                                        obj2 = "";
                                    }
                                    if (Intrinsics.areEqual(obj2, "bp")) {
                                        ((ArrayList) c2291341Efh.LJIIIZ).add(new Path());
                                        return;
                                    }
                                    if (Intrinsics.areEqual(obj2, "mt")) {
                                        LJIIIIZZ(c2291341Efh);
                                        ((Path) CollectionsKt___CollectionsKt.last((List) c2291341Efh.LJIIIZ)).moveTo(AbstractC2291291Efc.LIZJ("x", map2), AbstractC2291291Efc.LIZJ("y", map2));
                                        return;
                                    }
                                    if (Intrinsics.areEqual(obj2, "cp")) {
                                        ((Path) CollectionsKt___CollectionsKt.last((List) c2291341Efh.LJIIIZ)).close();
                                        return;
                                    }
                                    if (Intrinsics.areEqual(obj2, "lt")) {
                                        ((Path) CollectionsKt___CollectionsKt.last((List) c2291341Efh.LJIIIZ)).lineTo(AbstractC2291291Efc.LIZJ("x", map2), AbstractC2291291Efc.LIZJ("y", map2));
                                        return;
                                    }
                                    if (Intrinsics.areEqual(obj2, "ar")) {
                                        float fLIZJ = AbstractC2291291Efc.LIZJ("x", map2);
                                        float fLIZJ2 = AbstractC2291291Efc.LIZJ("y", map2);
                                        float fLIZJ3 = AbstractC2291291Efc.LIZJ("r", map2);
                                        double d = 180;
                                        double dLIZJ = (AbstractC2291291Efc.LIZJ("sAngle", map2) / 3.141592653589793d) * d;
                                        double dLIZJ2 = ((AbstractC2291291Efc.LIZJ("eAngle", map2) / 3.141592653589793d) * d) - dLIZJ;
                                        c2291341Efh.LJIILIIL.set(fLIZJ - fLIZJ3, fLIZJ2 - fLIZJ3, fLIZJ + fLIZJ3, fLIZJ2 + fLIZJ3);
                                        ((Path) CollectionsKt___CollectionsKt.last((List) c2291341Efh.LJIIIZ)).addArc(c2291341Efh.LJIILIIL, (float) dLIZJ, (float) dLIZJ2);
                                        return;
                                    }
                                    if (Intrinsics.areEqual(obj2, "at")) {
                                        float fLIZJ4 = AbstractC2291291Efc.LIZJ("x1", map2);
                                        float fLIZJ5 = AbstractC2291291Efc.LIZJ("y1", map2);
                                        float fLIZJ6 = AbstractC2291291Efc.LIZJ("x2", map2);
                                        float fLIZJ7 = AbstractC2291291Efc.LIZJ("y2", map2);
                                        AbstractC2291291Efc.LIZJ("r", map2);
                                        ((Path) CollectionsKt___CollectionsKt.last((List) c2291341Efh.LJIIIZ)).quadTo(fLIZJ4, fLIZJ5, fLIZJ6, fLIZJ7);
                                        return;
                                    }
                                    if (Intrinsics.areEqual(obj2, "qc")) {
                                        ((Path) CollectionsKt___CollectionsKt.last((List) c2291341Efh.LJIIIZ)).quadTo(AbstractC2291291Efc.LIZJ("cpx", map2), AbstractC2291291Efc.LIZJ("cpy", map2), AbstractC2291291Efc.LIZJ("x", map2), AbstractC2291291Efc.LIZJ("y", map2));
                                        return;
                                    }
                                    if (Intrinsics.areEqual(obj2, "bc")) {
                                        ((Path) CollectionsKt___CollectionsKt.last((List) c2291341Efh.LJIIIZ)).cubicTo(AbstractC2291291Efc.LIZJ("cp1x", map2), AbstractC2291291Efc.LIZJ("cp1y", map2), AbstractC2291291Efc.LIZJ("cp2x", map2), AbstractC2291291Efc.LIZJ("cp2y", map2), AbstractC2291291Efc.LIZJ("x", map2), AbstractC2291291Efc.LIZJ("y", map2));
                                        return;
                                    }
                                    if (Intrinsics.areEqual(obj2, "rc")) {
                                        float fLIZJ8 = AbstractC2291291Efc.LIZJ("x", map2);
                                        float fLIZJ9 = AbstractC2291291Efc.LIZJ("y", map2);
                                        float fLIZJ10 = AbstractC2291291Efc.LIZJ("w", map2);
                                        float fLIZJ11 = AbstractC2291291Efc.LIZJ("h", map2);
                                        LJIIIIZZ(c2291341Efh);
                                        ((Path) CollectionsKt___CollectionsKt.last((List) c2291341Efh.LJIIIZ)).addRect(fLIZJ8, fLIZJ9, fLIZJ8 + fLIZJ10, fLIZJ9 + fLIZJ11, Path.Direction.CW);
                                        return;
                                    }
                                    if (Intrinsics.areEqual(obj2, "st")) {
                                        this.LIZIZ = 1;
                                        this.LIZJ = (Path) CollectionsKt___CollectionsKt.last((List) c2291341Efh.LJIIIZ);
                                    } else {
                                        if (!Intrinsics.areEqual(obj2, "fi")) {
                                            return;
                                        }
                                        this.LIZIZ = 0;
                                        this.LIZJ = (Path) CollectionsKt___CollectionsKt.last((List) c2291341Efh.LJIIIZ);
                                    }
                                }
                            };
                            break;
                        }
                        break;
                    case 114208:
                        if (string.equals("sta")) {
                            abstractC2291291Efc = new AbstractC2291291Efc() { // from class: X.1EfR
                                public String LIZIZ = "";

                                @Override // X.AbstractC2291291Efc
                                public final String LJII() {
                                    return "sta";
                                }

                                @Override // X.AbstractC2291291Efc
                                public final void LIZIZ(C2288401Eax c2288401Eax) {
                                    String str = this.LIZIZ;
                                    int iHashCode = str.hashCode();
                                    if (iHashCode != 3522941) {
                                        if (iHashCode == 1097519758 && str.equals("restore")) {
                                            c2288401Eax.LIZ().restore();
                                            return;
                                        }
                                        return;
                                    }
                                    if (!str.equals("save")) {
                                        return;
                                    }
                                    c2288401Eax.LIZ().save();
                                }

                                @Override // X.AbstractC2291291Efc
                                public final void LJI(Map<String, ? extends Object> map2, C2291341Efh c2291341Efh) {
                                    String string2;
                                    Object obj2 = map2.get("state");
                                    if (obj2 == null || (string2 = obj2.toString()) == null) {
                                        string2 = "";
                                    }
                                    this.LIZIZ = string2;
                                }
                            };
                            break;
                        }
                        break;
                    default:
                        return null;
                }
            }
            C2291341Efh c2291341Efh = this.LIZLLL;
            if (c2291341Efh == null) {
                Intrinsics.throwUninitializedPropertyAccessException("drawDataManager");
            }
            abstractC2291291Efc.LJI(map, c2291341Efh);
        }
        return abstractC2291291Efc;
    }

    public final void LIZJ(List<? extends HashMap<String, Object>> list, boolean z) {
        if (list.isEmpty()) {
            return;
        }
        if (!z) {
            LIZLLL(this.LIZIZ);
            C2291341Efh c2291341Efh = this.LIZLLL;
            if (c2291341Efh == null) {
                Intrinsics.throwUninitializedPropertyAccessException("drawDataManager");
            }
            ((ArrayList) c2291341Efh.LJIIIZ).clear();
            Iterator<? extends HashMap<String, Object>> it = list.iterator();
            while (it.hasNext()) {
                AbstractC2291291Efc abstractC2291291EfcLJ = LJ(it.next());
                if (abstractC2291291EfcLJ != null) {
                    ((ArrayList) this.LIZIZ).add(abstractC2291291EfcLJ);
                }
            }
            return;
        }
        LIZLLL(this.LIZJ);
        Iterator<? extends HashMap<String, Object>> it2 = list.iterator();
        while (it2.hasNext()) {
            AbstractC2291291Efc abstractC2291291EfcLJ2 = LJ(it2.next());
            if (abstractC2291291EfcLJ2 != null) {
                ((ArrayList) this.LIZJ).add(abstractC2291291EfcLJ2);
            }
        }
    }
}
