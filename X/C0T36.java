package X;

import android.content.Context;
import android.graphics.Typeface;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.editSticker.text.font.ThreadSafeLinkedHashMap;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.tools.CukaieManifest;
import com.ss.android.ugc.tools.utils.FileUtils;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0T36, reason: invalid class name */
/* loaded from: classes10.dex */
public final class C0T36 {
    public static C0T36 LJIIJJI;
    public C0GDR LJIIIIZZ;
    public C0T32 LJIIIZ;
    public final C738060SqX LIZ = new C738060SqX();
    public String LIZIZ = "default";
    public String LIZJ = "default";
    public String LIZLLL = "default";
    public String LJ = "default";
    public String LJFF = "default";
    public String LJI = "default";
    public String LJII = "default";
    public boolean LJIIJ = false;

    public final boolean LJIILIIL() {
        C0T32 c0t32 = this.LJIIIZ;
        if (c0t32 == null) {
            return true;
        }
        return c0t32.LIZJ;
    }

    public static C0T36 LJIIIIZZ() {
        if (LJIIJJI == null) {
            synchronized (C0T36.class) {
                if (LJIIJJI == null) {
                    LJIIJJI = new C0T36();
                }
            }
        }
        return LJIIJJI;
    }

    public final void LIZ() {
        if (this.LJIIJ && this.LJIIIIZZ != null && this.LJIIIZ != null) {
            for (String str : C0T3F.LIZ.keySet()) {
                if (C0T3F.LIZIZ.get(str) == null) {
                    InterfaceC699930RQu interfaceC699930RQuLJFF = CukaieManifest.LJFF();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("text font ");
                    sb.append(str);
                    sb.append(" is null");
                    interfaceC699930RQuLJFF.i(StringBuilderCache.release(sb));
                    this.LJIIIIZZ.LJJJIL(new C0T38(this), this.LJIIIZ.LIZ, false, true);
                    return;
                }
            }
        }
    }

    public final List<C1371380lgL> LJI() {
        ThreadSafeLinkedHashMap threadSafeLinkedHashMap = C0T3F.LIZ;
        if (threadSafeLinkedHashMap.size() == 0) {
            return new ArrayList();
        }
        if (LJIILIIL()) {
            for (C1371380lgL c1371380lgL : threadSafeLinkedHashMap.values()) {
                if (c1371380lgL != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("[EditStickerFontStyleManager:getFontList] ");
                    sb.append(c1371380lgL.LJ);
                    C737430SpW.LIZ(StringBuilderCache.release(sb));
                    Effect effect = c1371380lgL.LJIILIIL;
                    if (effect != null && !TextUtils.isEmpty(effect.getUnzipPath()) && FileUtils.LIZJ(c1371380lgL.LJIILIIL.getUnzipPath())) {
                        c1371380lgL.LJIIL = 1;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("[EditStickerFontStyleManager:getFontList] ");
                        sb2.append(c1371380lgL.LJIILIIL.getUnzipPath());
                        C737430SpW.LIZ(StringBuilderCache.release(sb2));
                    } else {
                        c1371380lgL.LJIIL = 2;
                    }
                }
            }
        } else {
            for (C1371380lgL c1371380lgL2 : threadSafeLinkedHashMap.values()) {
                if (c1371380lgL2 != null) {
                    if (!TextUtils.isEmpty(c1371380lgL2.LJ) && C0T3F.LIZIZ.get(c1371380lgL2.LJ) != null) {
                        c1371380lgL2.LJIIL = 1;
                    } else {
                        Typeface typefaceLJIILJJIL = LJIILJJIL(c1371380lgL2.LJIIJJI);
                        if (typefaceLJIILJJIL != null) {
                            C0T3F.LIZIZ.put(c1371380lgL2.LJ, typefaceLJIILJJIL);
                            c1371380lgL2.LJIIL = 1;
                        } else {
                            c1371380lgL2.LJIIL = 2;
                        }
                    }
                }
            }
        }
        return new ArrayList(C0T3F.LIZ.values());
    }

    public static int LJII(String str) {
        C1371380lgL c1371380lgL = (C1371380lgL) C0T3F.LIZ.get(str);
        if (c1371380lgL != null) {
            return c1371380lgL.LJFF;
        }
        return 0;
    }

    public final int LIZIZ(int i) {
        return LJII(LIZLLL(i));
    }

    public final C1371380lgL LIZJ(int i) {
        return (C1371380lgL) C0T3F.LIZ.get(LIZLLL(i));
    }

    public final boolean LJIIL(int i) {
        return "default".equals(LIZLLL(i));
    }

    public static C1371380lgL LJ(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return (C1371380lgL) C0T3F.LIZ.get(str);
    }

    public static Pair LJFF(String str) {
        Typeface typefaceLJIIJ;
        C1371380lgL c1371380lgLLJ = LJ(str);
        if (c1371380lgLLJ == null || (typefaceLJIIJ = LJIIJ(str)) == null) {
            return null;
        }
        return new Pair(typefaceLJIIJ, c1371380lgLLJ);
    }

    public final void LJIILL(String str) {
        if (str != null && !"default".equals(str)) {
            C738060SqX c738060SqX = this.LIZ;
            c738060SqX.getClass();
            c738060SqX.LIZ.storeString("last_selected_font_type", str);
            this.LIZIZ = str;
        }
    }

    public static String LJIIIZ(Typeface typeface) {
        for (String str : C0T3F.LIZIZ.keySet()) {
            if (typeface != null && typeface.equals(C0T3F.LIZIZ.get(str))) {
                return str;
            }
        }
        return "default";
    }

    public static Typeface LJIIJ(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        ThreadSafeLinkedHashMap threadSafeLinkedHashMap = C0T3F.LIZIZ;
        Typeface typefaceLJIILJJIL = (Typeface) threadSafeLinkedHashMap.get(str);
        C1371380lgL c1371380lgL = (C1371380lgL) C0T3F.LIZ.get(str);
        if (typefaceLJIILJJIL == null && c1371380lgL != null && (typefaceLJIILJJIL = LJIILJJIL(c1371380lgL.LJIIJJI)) != null) {
            threadSafeLinkedHashMap.put(str, typefaceLJIILJJIL);
        }
        return typefaceLJIILJJIL;
    }

    public static Typeface LJIIJJI(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        ThreadSafeLinkedHashMap threadSafeLinkedHashMap = C0T3F.LIZ;
        if (threadSafeLinkedHashMap.size() == 0) {
            return null;
        }
        for (C1371380lgL c1371380lgL : threadSafeLinkedHashMap.values()) {
            if (str.equals(c1371380lgL.LIZ)) {
                return LJIIJ(c1371380lgL.LJ);
            }
        }
        return null;
    }

    public static Typeface LJIILJJIL(String str) {
        if (TextUtils.isEmpty(str) || !new File(str).exists()) {
            return null;
        }
        try {
            return GlobalProxyLancet.com_bytedance_sysoptimizer_TypeFaceLancet_createFromFile(str);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.edi1.tex.fon.edi36", "loty", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return null;
        }
    }

    public final String LIZLLL(int i) {
        if (i == 1) {
            return this.LIZJ;
        }
        if (i == 2) {
            return this.LIZLLL;
        }
        if (i == 3) {
            return this.LJ;
        }
        if (i == 4) {
            return this.LJFF;
        }
        if (i == 6) {
            return this.LJI;
        }
        if (i == 7) {
            return this.LJII;
        }
        return this.LIZIZ;
    }

    public final void LJIIZILJ(Context context, boolean z) {
        C0GDR c0gdr;
        C0T32 c0t32;
        if (context != null && this.LJIIJ && (c0gdr = this.LJIIIIZZ) != null && (c0t32 = this.LJIIIZ) != null) {
            c0gdr.LJIILL(c0t32.LIZ, false, new C0T37(this, z));
        }
    }

    public final void LJIJ(int i, String str) {
        if (i == 1) {
            this.LIZJ = str;
            return;
        }
        if (i == 2) {
            this.LIZLLL = str;
            return;
        }
        if (i == 3) {
            this.LJ = str;
            return;
        }
        if (i == 4) {
            this.LJFF = str;
            return;
        }
        if (i == 6) {
            this.LJI = str;
        } else if (i == 7) {
            this.LJII = str;
        } else {
            this.LIZIZ = str;
        }
    }

    public final void LJIJI(int i, List<C1371380lgL> list) {
        ArrayList arrayList = (ArrayList) list;
        if (!arrayList.isEmpty() && ((C1371380lgL) arrayList.get(0)).LIZJ()) {
            if (LJIILIIL()) {
                C1371370lgK.LJII((C1371380lgL) arrayList.get(0), C0T3F.LIZIZ, null);
            }
            LJIJ(i, ((C1371380lgL) arrayList.get(0)).LJ);
            return;
        }
        LJIJ(i, "default");
    }

    public final void LJIJJ(int i, boolean z) {
        boolean z2;
        List<C1371380lgL> listLJI = LJI();
        if (!z) {
            LJIJI(i, listLJI);
            return;
        }
        String string = this.LIZ.LIZ.getString("last_selected_font_type", "");
        Intrinsics.checkNotNull(string);
        if (string.length() > 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!z2) {
            string = null;
        }
        Iterator it = ((ArrayList) listLJI).iterator();
        while (it.hasNext()) {
            C1371380lgL c1371380lgL = (C1371380lgL) it.next();
            String str = c1371380lgL.LJ;
            if (str != null && str.equals(string)) {
                if (LJIILIIL()) {
                    C1371370lgK.LJII(c1371380lgL, C0T3F.LIZIZ, null);
                }
                LJIJ(i, string);
                return;
            }
        }
        LJIJI(i, listLJI);
    }

    public final void LJIILLIIL(C1371380lgL c1371380lgL, boolean z, Exception exc) {
        C0T32 c0t32;
        C0T34 c0t34;
        if (c1371380lgL != null && (c0t32 = this.LJIIIZ) != null && (c0t34 = c0t32.LIZIZ) != null) {
            c0t34.LIZ(c1371380lgL, z, exc);
        }
    }

    public final void LJIJJLI(Context context, List<String> list, Function1<Boolean, Unit> function1) {
        C0GDR c0gdr;
        if (context != null && this.LJIIJ && (c0gdr = this.LJIIIIZZ) != null) {
            c0gdr.LIZJ(list, true, null, new C1371390lgM(this, function1));
        } else {
            function1.invoke(Boolean.FALSE);
        }
    }
}
