package com.bytedance.android.accessibilityLib_Core.processor;

import O.O;
import X.C563130Lw4;
import X.C563140Lw5;
import X.C563170Lw8;
import X.C563310LwM;
import X.C563320LwN;
import X.InterfaceC563390LwU;
import android.view.View;
import com.bytedance.android.accessibilityLib_Core.tool.AccessibilityCommonToolExtKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.ref.WeakReference;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS310S0000000_13;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class ViewAccessibilityDelegateProcessor implements InterfaceC563390LwU {
    public final C563310LwM LIZ;
    public final Lazy LIZIZ;
    public final Lazy LIZJ;
    public final Lazy LIZLLL;

    public ViewAccessibilityDelegateProcessor(C563310LwM viewMemcache) {
        Intrinsics.checkNotNullParameter(viewMemcache, "viewMemcache");
        this.LIZ = viewMemcache;
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 5));
        this.LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS310S0000000_13.get$arr$(10));
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS310S0000000_13.get$arr$(11));
    }

    /* JADX WARN: Removed duplicated region for block: B:78:0x0160  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZJ(X.C563320LwN r15) {
        /*
            Method dump skipped, instructions count: 636
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.accessibilityLib_Core.processor.ViewAccessibilityDelegateProcessor.LIZJ(X.0LwN):void");
    }

    @Override // X.InterfaceC563390LwU
    public final void LIZIZ(WeakReference<View> view, C563140Lw5 viewIdentifyDsl) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(viewIdentifyDsl, "viewIdentifyDsl");
        C563170Lw8 c563170Lw8 = (C563170Lw8) this.LIZLLL.getValue();
        c563170Lw8.getClass();
        View view2 = view.get();
        if (view2 != null) {
            String strLIZJ = C563130Lw4.LIZJ(viewIdentifyDsl);
            String strLIZ = C563170Lw8.LIZ(view2);
            if (strLIZ != null && strLIZ.length() != 0) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("store key = ");
                sb.append(strLIZJ);
                sb.append(", contentDesc = ");
                sb.append(strLIZ);
                AccessibilityCommonToolExtKt.LJ(StringBuilderCache.release(sb));
                c563170Lw8.LIZ.put(strLIZJ, strLIZ);
            }
            if (c563170Lw8.LIZIZ.size() >= c563170Lw8.LIZJ) {
                AccessibilityCommonToolExtKt.LJ("view map size is too large");
            } else {
                c563170Lw8.LIZIZ.put(strLIZJ, view);
            }
        }
    }

    @Override // X.InterfaceC563390LwU
    public final void LIZ(int i, View view, boolean z) {
        Intrinsics.checkNotNullParameter(view, "view");
        try {
            C563320LwN c563320LwNLIZ = this.LIZ.LIZ(i, view);
            if (c563320LwNLIZ.LIZIZ == -1 && i != -1) {
                c563320LwNLIZ.LIZIZ = i;
            }
            c563320LwNLIZ.LIZJ = z;
            LIZJ(c563320LwNLIZ);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.acc.pro13.vie16", "con15vdir3", "java/lang/Exception", ProfileManager.VERSION);
            AccessibilityCommonToolExtKt.LJ(O.C("Try exception occur ", e.getMessage()));
        }
    }
}
