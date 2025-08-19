package X;

import android.view.View;
import android.view.ViewGroup;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.miniluna.vip.view.Popup;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import org.json.JSONException;

/* renamed from: X.1B04, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1B04 {
    public static final C1B04 LIZ = new C1B04();
    public static final C21712719rW LIZIZ = new C21712719rW("ViewGroupShowHelper");

    /* JADX WARN: Removed duplicated region for block: B:17:0x0048  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZIZ(X.C1B0D r6, android.view.ViewGroup.MarginLayoutParams r7) {
        /*
            r6.getClass()
            int r5 = r6.LJIIJJI()
            int r4 = r6.LJIIL()
            int r3 = r6.LJIILIIL()
            boolean r1 = r6.LJIIIIZZ
            r0 = 0
            if (r1 == 0) goto L24
            android.view.ViewGroup r1 = r6.LJII
            if (r1 == 0) goto L1b
            r1.setClipChildren(r0)
        L1b:
            r7.topMargin = r0
            r7.bottomMargin = r5
            r7.leftMargin = r4
            r7.rightMargin = r3
            return
        L24:
            int r0 = r6.LIZJ()
            r1 = 48
            r0 = r0 & 48
            if (r0 == r1) goto L3d
            int r0 = r6.LIZJ()
            r1 = 80
            r0 = r0 & 80
            if (r0 != r1) goto L53
            int r0 = r6.LJFF()
            int r5 = r5 - r0
        L3d:
            r0 = 0
        L3e:
            int r2 = r6.LIZJ()
            r1 = 8388611(0x800003, float:1.1754948E-38)
            r2 = r2 & r1
            if (r2 == r1) goto L1b
            int r2 = r6.LIZJ()
            r1 = 8388613(0x800005, float:1.175495E-38)
            r2 = r2 & r1
            if (r2 != r1) goto L1b
            goto L1b
        L53:
            int r0 = r6.LJFF()
            if (r0 <= 0) goto L5e
            int r0 = r6.LJFF()
            goto L3e
        L5e:
            int r0 = r6.LJFF()
            int r0 = -r0
            int r5 = r5 + r0
            goto L3d
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1B04.LIZIZ(X.1B0D, android.view.ViewGroup$MarginLayoutParams):void");
    }

    public final void LIZ(C1B0D c1b0d, ViewGroup.LayoutParams layoutParams, Function2<? super Popup, ? super C19910712oY, Unit> function2) throws JSONException {
        View viewLJI = c1b0d.LJI();
        ViewGroup viewGroup = c1b0d.LJII;
        if (viewGroup == null) {
            return;
        }
        if (viewLJI.getParent() != null) {
            C21712719rW c21712719rW = LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("addPopupToViewGroup failed to remove ");
            sb.append(viewLJI);
            sb.append(" from its parent");
            c21712719rW.d(StringBuilderCache.release(sb), null);
            if (function2 != null) {
                function2.invoke(c1b0d, new C19910712oY("view_in_another_viewgroup", false, (Exception) null));
                return;
            }
            return;
        }
        try {
            viewGroup.addView(viewLJI, layoutParams);
            if (function2 != null) {
                function2.invoke(c1b0d, C19910712oY.LJ);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.min4.vip.v.vie7", "chnopar4andav", "java/lang/Exception", ProfileManager.VERSION);
            EnsureManager.ensureNotReachHere(e);
            C21712719rW c21712719rW2 = LIZIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("addPopupToViewGroup  failed to add ");
            sb2.append(viewLJI);
            sb2.append(" to ");
            sb2.append(this);
            c21712719rW2.LIZIZ(StringBuilderCache.release(sb2), null, null);
            if (function2 != null) {
                function2.invoke(c1b0d, new C19910712oY("exception_when_add", false, e));
            }
        }
    }
}
