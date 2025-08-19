package X;

import android.graphics.Rect;
import android.view.View;
import com.bytedance.android.accessibilityLib_Core.base.largertoucharea.TouchDelegateComposite;
import com.bytedance.android.accessibilityLib_Core.processor.ViewAccessibilityDelegateProcessor;
import com.bytedance.android.accessibilityLib_Core.tool.AccessibilityCommonToolExtKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.ref.WeakReference;
import java.util.WeakHashMap;
import kotlin.jvm.internal.AFLambdaS310S0000000_13;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0LwV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C563400LwV implements InterfaceC563390LwU {
    public static final int LJFF = AccessibilityCommonToolExtKt.LIZJ();
    public static final int LJI = AccessibilityCommonToolExtKt.LIZJ();
    public final C563310LwM LIZ;
    public final InterfaceC563390LwU LIZIZ;
    public final WeakHashMap<View, WeakReference<TouchDelegateComposite>> LIZJ;
    public final Rect LIZLLL;
    public final WeakHashMap<View, Boolean> LJ;

    public final void LIZLLL(C563320LwN c563320LwN) {
        try {
            View viewLIZIZ = c563320LwN.LIZIZ();
            if (viewLIZIZ == null) {
                return;
            }
            Boolean bool = this.LJ.get(viewLIZIZ);
            if (Intrinsics.areEqual(bool, Boolean.TRUE)) {
                InterfaceC563390LwU interfaceC563390LwU = this.LIZIZ;
                if (interfaceC563390LwU != null) {
                    interfaceC563390LwU.LIZ(c563320LwN.LIZIZ, viewLIZIZ, true);
                    return;
                }
                return;
            }
            if (Intrinsics.areEqual(bool, Boolean.FALSE)) {
                InterfaceC563390LwU interfaceC563390LwU2 = this.LIZIZ;
                if (interfaceC563390LwU2 != null) {
                    interfaceC563390LwU2.LIZ(c563320LwN.LIZIZ, viewLIZIZ, false);
                    return;
                }
                return;
            }
            if (LJFF(viewLIZIZ, AFLambdaS310S0000000_13.get$arr$(2))) {
                boolean zLJ = LJ(this, viewLIZIZ);
                InterfaceC563390LwU interfaceC563390LwU3 = this.LIZIZ;
                if (interfaceC563390LwU3 != null) {
                    interfaceC563390LwU3.LIZ(c563320LwN.LIZIZ, viewLIZIZ, zLJ);
                }
                synchronized (this.LJ) {
                    this.LJ.put(viewLIZIZ, Boolean.valueOf(zLJ));
                }
                return;
            }
            InterfaceC563390LwU interfaceC563390LwU4 = this.LIZIZ;
            if (interfaceC563390LwU4 != null) {
                interfaceC563390LwU4.LIZ(c563320LwN.LIZIZ, viewLIZIZ, false);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.acc.ba.lar2.lar4", "exp2int1", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Try exception occur ");
            sb.append(e.getMessage());
            AccessibilityCommonToolExtKt.LJ(StringBuilderCache.release(sb));
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("expandInternal fail, e = ");
            sb2.append(e.getMessage());
            AccessibilityCommonToolExtKt.LJ(StringBuilderCache.release(sb2));
        }
    }

    public static boolean LIZJ(C563400LwV c563400LwV, View view) {
        AFLambdaS310S0000000_13 condition = AFLambdaS310S0000000_13.get$arr$(1);
        c563400LwV.getClass();
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(condition, "condition");
        return LJFF(view, condition);
    }

    @Override // X.InterfaceC563390LwU
    public final void LIZIZ(WeakReference<View> view, C563140Lw5 viewIdentifyDsl) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(viewIdentifyDsl, "viewIdentifyDsl");
        InterfaceC563390LwU interfaceC563390LwU = this.LIZIZ;
        if (interfaceC563390LwU != null) {
            interfaceC563390LwU.LIZIZ(view, viewIdentifyDsl);
        }
    }

    public C563400LwV(C563310LwM viewMemcache, ViewAccessibilityDelegateProcessor viewAccessibilityDelegateProcessor) {
        Intrinsics.checkNotNullParameter(viewMemcache, "viewMemcache");
        this.LIZ = viewMemcache;
        this.LIZIZ = viewAccessibilityDelegateProcessor;
        this.LIZJ = new WeakHashMap<>();
        this.LIZLLL = new Rect();
        this.LJ = new WeakHashMap<>();
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x005a, code lost:
    
        if (r3 == 0) goto L20;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v1, types: [android.view.ViewParent] */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LJ(X.C563400LwV r7, android.view.View r8) {
        /*
            Method dump skipped, instructions count: 236
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C563400LwV.LJ(X.0LwV, android.view.View):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0058 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LJFF(android.view.View r6, kotlin.jvm.functions.Function0 r7) {
        /*
            boolean r0 = r6.isClickable()
            r5 = 0
            if (r0 != 0) goto Ld
            boolean r0 = r6.isLongClickable()
            if (r0 == 0) goto Lb6
        Ld:
            int r0 = r6.getWidth()
            if (r0 == 0) goto Lb6
            int r0 = r6.getHeight()
            if (r0 == 0) goto Lb6
            int r1 = r6.getWidth()
            int r0 = X.C563400LwV.LJFF
            if (r1 >= r0) goto Lb6
            int r1 = r6.getHeight()
            int r0 = X.C563400LwV.LJI
            if (r1 >= r0) goto Lb6
            boolean r0 = r6 instanceof android.view.ViewGroup     // Catch: java.lang.Exception -> L9d
            if (r0 == 0) goto L3d
            r0 = r6
            android.view.ViewGroup r0 = (android.view.ViewGroup) r0     // Catch: java.lang.Exception -> L9d
            java.lang.CharSequence r0 = r0.getContentDescription()     // Catch: java.lang.Exception -> L9d
            if (r0 == 0) goto Lb6
            int r0 = r0.length()     // Catch: java.lang.Exception -> L9d
            if (r0 != 0) goto L3d
            return r5
        L3d:
            r2 = r6
        L3e:
            boolean r0 = r2 instanceof android.view.View
            if (r0 == 0) goto L58
            android.view.View r2 = (android.view.View) r2
            float r1 = r2.getAlpha()
            r0 = 0
            int r0 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r0 <= 0) goto Lb6
            int r0 = r2.getVisibility()
            if (r0 != 0) goto Lb6
            android.view.ViewParent r2 = r2.getParent()
            goto L3e
        L58:
            android.graphics.Rect r0 = new android.graphics.Rect
            r0.<init>()
            boolean r0 = r6.getGlobalVisibleRect(r0)
            if (r0 == 0) goto Lb6
            boolean r0 = r6.isImportantForAccessibility()
            if (r0 == 0) goto Lb6
            boolean r0 = X.C563410LwW.LIZLLL(r6)
            if (r0 == 0) goto L90
            boolean r0 = r6 instanceof android.view.ViewGroup
            if (r0 == 0) goto L82
            r0 = r6
            android.view.ViewGroup r0 = (android.view.ViewGroup) r0
            boolean r0 = X.C563410LwW.LIZ(r0)
            if (r0 == 0) goto L82
            boolean r0 = X.C563410LwW.LJ(r6)
            if (r0 == 0) goto Lb6
        L82:
            java.lang.Object r0 = r7.invoke()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto Lb6
            r5 = 1
            return r5
        L90:
            boolean r0 = X.C563410LwW.LIZJ(r6)
            if (r0 == 0) goto Lb6
            boolean r0 = X.C563410LwW.LIZIZ(r6)
            if (r0 != 0) goto Lb6
            goto L82
        L9d:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.b.a.acc.ba.lar2.lar4"
            java.lang.String r0 = "isvgrmeecon18"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            java.lang.String r1 = "Try exception occur "
            java.lang.String r0 = r4.getMessage()
            java.lang.String r0 = O.O.C(r1, r0)
            com.bytedance.android.accessibilityLib_Core.tool.AccessibilityCommonToolExtKt.LJ(r0)
        Lb6:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C563400LwV.LJFF(android.view.View, kotlin.jvm.functions.Function0):boolean");
    }

    @Override // X.InterfaceC563390LwU
    public final void LIZ(int i, View view, boolean z) {
        Intrinsics.checkNotNullParameter(view, "view");
        try {
            int width = view.getWidth();
            int height = view.getHeight();
            if (width > 0 && height > 0) {
                if (LJFF(view, AFLambdaS310S0000000_13.get$arr$(2))) {
                    LIZLLL(this.LIZ.LIZ(i, view));
                    return;
                }
                InterfaceC563390LwU interfaceC563390LwU = this.LIZIZ;
                if (interfaceC563390LwU != null) {
                    interfaceC563390LwU.LIZ(i, view, false);
                    return;
                }
                return;
            }
            InterfaceC563390LwU interfaceC563390LwU2 = this.LIZIZ;
            if (interfaceC563390LwU2 != null) {
                interfaceC563390LwU2.LIZ(i, view, false);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.acc.ba.lar2.lar4", "con15vdir3", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Try exception occur ");
            sb.append(e.getMessage());
            AccessibilityCommonToolExtKt.LJ(StringBuilderCache.release(sb));
            AccessibilityCommonToolExtKt.LJ("exception occur in large touch area consumeViewDirectly");
        }
    }
}
