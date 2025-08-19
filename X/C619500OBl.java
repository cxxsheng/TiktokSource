package X;

import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.reflect.Method;
import java.util.List;

/* renamed from: X.0OBl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public class C619500OBl {
    public final Method LIZ;
    public boolean LIZIZ;
    public boolean LIZJ = true;
    public int LIZLLL;
    public int LJ;
    public int LJFF;
    public int LJI;
    public int LJII;
    public int LJIIIIZZ;
    public int LJIIIZ;
    public boolean LJIIJ;
    public List<RecyclerView.ViewHolder> LJIIJJI;

    public C619500OBl() throws NoSuchMethodException, SecurityException {
        try {
            Method declaredMethod = RecyclerView.ViewHolder.class.getDeclaredMethod("isRemoved", new Class[0]);
            this.LIZ = declaredMethod;
            declaredMethod.setAccessible(true);
        } catch (NoSuchMethodException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.e.vlayout.ExposeLinearLayoutManagerEx$LayoutState", "<i", "java/lang/NoSuchMethodException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            throw new RuntimeException(e);
        }
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LayoutState{vhIsRemoved=");
        sb.append(this.LIZ);
        sb.append(", mOnRefresLayout=");
        sb.append(this.LIZIZ);
        sb.append(", mRecycle=");
        sb.append(this.LIZJ);
        sb.append(", mOffset=");
        sb.append(this.LIZLLL);
        sb.append(", mAvailable=");
        sb.append(this.LJ);
        sb.append(", mCurrentPosition=");
        sb.append(this.LJFF);
        sb.append(", mItemDirection=");
        sb.append(this.LJI);
        sb.append(", mLayoutDirection=");
        sb.append(this.LJII);
        sb.append(", mScrollingOffset=");
        sb.append(this.LJIIIIZZ);
        sb.append(", mExtra=");
        sb.append(this.LJIIIZ);
        sb.append(", mFixOffset=");
        sb.append(0);
        sb.append(", mIsPreLayout=");
        sb.append(this.LJIIJ);
        sb.append(", mScrapList=");
        sb.append(this.LJIIJJI);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0048 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x005d A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x005f A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.view.View LIZ(androidx.recyclerview.widget.RecyclerView.Recycler r13) {
        /*
            r12 = this;
            java.util.List<androidx.recyclerview.widget.RecyclerView$ViewHolder> r0 = r12.LJIIJJI
            if (r0 == 0) goto L70
            java.lang.String r11 = "1"
            java.lang.String r10 = "nextFromLimitedList"
            java.lang.String r9 = "c.b.a.e.vlayout.ExposeLinearLayoutManagerEx$LayoutState"
            int r8 = r0.size()
            r7 = 0
            r6 = 2147483647(0x7fffffff, float:NaN)
            r5 = 0
            r4 = r7
            r3 = 0
        L15:
            if (r3 >= r8) goto L62
            java.util.List<androidx.recyclerview.widget.RecyclerView$ViewHolder> r0 = r12.LJIIJJI
            java.lang.Object r2 = r0.get(r3)
            androidx.recyclerview.widget.RecyclerView$ViewHolder r2 = (androidx.recyclerview.widget.RecyclerView.ViewHolder) r2
            boolean r0 = r12.LJIIJ
            if (r0 != 0) goto L3c
            java.lang.reflect.Method r1 = r12.LIZ     // Catch: java.lang.reflect.InvocationTargetException -> L32 java.lang.IllegalAccessException -> L4f
            java.lang.Object[] r0 = new java.lang.Object[r5]     // Catch: java.lang.reflect.InvocationTargetException -> L32 java.lang.IllegalAccessException -> L4f
            java.lang.Object r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(r1, r2, r0)     // Catch: java.lang.reflect.InvocationTargetException -> L32 java.lang.IllegalAccessException -> L4f
            java.lang.Boolean r0 = (java.lang.Boolean) r0     // Catch: java.lang.reflect.InvocationTargetException -> L32 java.lang.IllegalAccessException -> L4f
            boolean r1 = r0.booleanValue()     // Catch: java.lang.reflect.InvocationTargetException -> L32 java.lang.IllegalAccessException -> L4f
            goto L59
        L32:
            r1 = move-exception
            java.lang.String r0 = "java/lang/reflect/InvocationTargetException"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r9, r10, r0, r11)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r1)
            goto L58
        L3c:
            int r1 = r2.getPosition()
            int r0 = r12.LJFF
            int r1 = r1 - r0
            int r0 = r12.LJI
            int r1 = r1 * r0
            if (r1 < 0) goto L5f
            if (r1 >= r6) goto L5f
            r4 = r2
            if (r1 == 0) goto L62
            r6 = r1
            goto L5f
        L4f:
            r1 = move-exception
            java.lang.String r0 = "java/lang/IllegalAccessException"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r9, r10, r0, r11)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r1)
        L58:
            r1 = 0
        L59:
            boolean r0 = r12.LJIIJ
            if (r0 != 0) goto L3c
            if (r1 == 0) goto L3c
        L5f:
            int r3 = r3 + 1
            goto L15
        L62:
            if (r4 == 0) goto L6f
            int r1 = r4.getPosition()
            int r0 = r12.LJI
            int r1 = r1 + r0
            r12.LJFF = r1
            android.view.View r7 = r4.itemView
        L6f:
            return r7
        L70:
            int r0 = r12.LJFF
            android.view.View r2 = r13.getViewForPosition(r0)
            int r1 = r12.LJFF
            int r0 = r12.LJI
            int r1 = r1 + r0
            r12.LJFF = r1
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C619500OBl.LIZ(androidx.recyclerview.widget.RecyclerView$Recycler):android.view.View");
    }
}
