package com.bytedance.android.live.room.navi.userinfo_p.flipper.core;

import X.C1613890rzU;
import X.C1613930rzY;
import X.C1613940rzZ;
import X.C1614000rzf;
import X.InterfaceC1613920rzX;
import X.InterfaceC1613970rzc;
import X.InterfaceC1614020rzh;
import android.content.res.Resources;
import android.view.View;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS330S0000000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class TabAnimDelegate implements InterfaceC1613970rzc {
    public final String LIZ = "TabAnimDelegate";
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS330S0000000_32.get$arr$(45));

    @Override // X.InterfaceC1613970rzc
    public final boolean LIZ(C1614000rzf params) {
        boolean z;
        Intrinsics.checkNotNullParameter(params, "params");
        List list = (List) this.LIZIZ.getValue();
        if ((list instanceof Collection) && list.isEmpty()) {
            z = false;
        } else {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (((InterfaceC1614020rzh) it.next()).LIZ(params)) {
                    z = true;
                    break;
                }
            }
            z = false;
        }
        return !z;
    }

    @Override // X.InterfaceC1613970rzc
    public final void LIZIZ(InterfaceC1613920rzX interfaceC1613920rzX, InterfaceC1613920rzX enterHolder, C1613890rzU listener) throws Resources.NotFoundException {
        C1613940rzZ c1613940rzZLIZ;
        Intrinsics.checkNotNullParameter(enterHolder, "enterHolder");
        Intrinsics.checkNotNullParameter(listener, "listener");
        C1613930rzY c1613930rzY = new C1613930rzY(this, interfaceC1613920rzX, listener, enterHolder);
        View itemView = null;
        if (interfaceC1613920rzX != null) {
            c1613940rzZLIZ = interfaceC1613920rzX.LIZ();
            itemView = interfaceC1613920rzX.getItemView();
        } else {
            c1613940rzZLIZ = null;
        }
        C1613940rzZ c1613940rzZLIZ2 = enterHolder.LIZ();
        View itemView2 = enterHolder.getItemView();
        if (itemView != null) {
            itemView.clearAnimation();
        }
        itemView2.clearAnimation();
        c1613940rzZLIZ2.LJ(itemView2, c1613930rzY);
        LIZJ(false, c1613940rzZLIZ, itemView, c1613930rzY);
        LIZJ(true, c1613940rzZLIZ2, itemView2, c1613930rzY);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0032, code lost:
    
        if (r1 == null) goto L21;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZJ(final boolean r7, X.InterfaceC1613960rzb r8, android.view.View r9, final X.C1613930rzY r10) throws android.content.res.Resources.NotFoundException {
        /*
            r6 = this;
            if (r8 != 0) goto L3
            return
        L3:
            if (r9 != 0) goto L6
            return
        L6:
            r5 = -1
            java.lang.String r4 = "1"
            java.lang.String r3 = "doitani1"
            java.lang.String r2 = "c.b.a.l.r.nav.use1.fli.co.tab20"
            if (r7 == 0) goto L21
            android.view.animation.Animation r1 = r8.LIZLLL()     // Catch: android.content.res.Resources.NotFoundException -> L40 java.lang.Exception -> L4e
            if (r1 != 0) goto L34
            android.content.Context r0 = r9.getContext()     // Catch: android.content.res.Resources.NotFoundException -> L40 java.lang.Exception -> L4e
            r8.LIZ()     // Catch: android.content.res.Resources.NotFoundException -> L40 java.lang.Exception -> L4e
            android.view.animation.Animation r1 = android.view.animation.AnimationUtils.loadAnimation(r0, r5)     // Catch: android.content.res.Resources.NotFoundException -> L40 java.lang.Exception -> L4e
            goto L32
        L21:
            android.view.animation.Animation r1 = r8.LIZJ()     // Catch: android.content.res.Resources.NotFoundException -> L40 java.lang.Exception -> L4e
            if (r1 != 0) goto L34
            android.content.Context r0 = r9.getContext()     // Catch: android.content.res.Resources.NotFoundException -> L40 java.lang.Exception -> L4e
            r8.LIZIZ()     // Catch: android.content.res.Resources.NotFoundException -> L40 java.lang.Exception -> L4e
            android.view.animation.Animation r1 = android.view.animation.AnimationUtils.loadAnimation(r0, r5)     // Catch: android.content.res.Resources.NotFoundException -> L40 java.lang.Exception -> L4e
        L32:
            if (r1 == 0) goto L59
        L34:
            X.0rza r0 = new X.0rza
            r0.<init>()
            r1.setAnimationListener(r0)
            r9.startAnimation(r1)
            return
        L40:
            r1 = move-exception
            java.lang.String r0 = "android/content/res/Resources$NotFoundException"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r2, r3, r0, r4)
            java.lang.String r1 = r6.LIZ
            java.lang.String r0 = "解析动画文件出错"
            com.bytedance.android.live.core.log.ALogger.e(r1, r0)
            goto L59
        L4e:
            r1 = move-exception
            java.lang.String r0 = "java/lang/Exception"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r2, r3, r0, r4)
            java.lang.String r0 = r6.LIZ
            com.bytedance.android.live.core.log.ALogger.e(r0, r1)
        L59:
            if (r7 == 0) goto L62
            r10.onEnterStart()
            r10.onEnterEnd()
            return
        L62:
            r10.LIZ()
            r10.LIZIZ()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.room.navi.userinfo_p.flipper.core.TabAnimDelegate.LIZJ(boolean, X.0rzb, android.view.View, X.0rzY):void");
    }
}
