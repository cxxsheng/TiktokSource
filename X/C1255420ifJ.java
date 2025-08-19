package X;

import android.app.Activity;
import android.os.IBinder;
import com.ss.android.ugc.aweme.routemonitorapi.IRouteMonitorApi;
import java.lang.reflect.Method;

/* renamed from: X.0ifJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1255420ifJ extends AbstractC1254960ieZ {
    public final boolean LIZ;
    public final IRouteMonitorApi LIZIZ;
    public final C1255410ifI LIZJ;

    @Override // X.AbstractC1254960ieZ
    public final String LIZ() {
        return "finishActivity";
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public C1255420ifJ() {
        /*
            r2 = this;
            r2.<init>()
            java.lang.String r0 = "onBeforeMethodInvoke"
            X.01Gq r0 = X.C01G9.LIZ(r0)
            if (r0 == 0) goto L22
            boolean r1 = r0.LIZJ()
            r0 = 1
            if (r1 != r0) goto L22
        L12:
            r2.LIZ = r0
            com.ss.android.ugc.aweme.routemonitorapi.IRouteMonitorApi r0 = com.ss.android.ugc.aweme.routemonitor.RouteMonitor.LJJJJLL()
            r2.LIZIZ = r0
            X.0ifI r0 = new X.0ifI
            r0.<init>()
            r2.LIZJ = r0
            return
        L22:
            r0 = 0
            goto L12
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1255420ifJ.<init>():void");
    }

    @Override // X.AbstractC1254960ieZ
    public final void LIZJ(Object obj, Method method, Object[] objArr) {
        if (C01AH.LIZIZ.LIZIZ()) {
            this.LIZJ.LIZJ(obj, method, objArr);
            return;
        }
        if (!this.LIZ || objArr == null || objArr.length == 0) {
            return;
        }
        Object obj2 = objArr[0];
        if (!(obj2 instanceof IBinder)) {
            return;
        }
        Activity activityLJII = this.LIZIZ.LJII((IBinder) obj2);
        if (activityLJII == null) {
            return;
        }
        this.LIZJ.LJIIIIZZ(activityLJII);
    }

    @Override // X.AbstractC1254960ieZ
    public final void LIZIZ(Object obj, Method method, Object[] objArr, Object obj2) {
        if (C01AH.LIZIZ.LIZIZ()) {
            this.LIZJ.LIZIZ(obj, method, objArr, obj2);
            return;
        }
        if (this.LIZ || objArr == null || objArr.length == 0) {
            return;
        }
        Object obj3 = objArr[0];
        if (!(obj3 instanceof IBinder)) {
            return;
        }
        Activity activityLJII = this.LIZIZ.LJII((IBinder) obj3);
        if (activityLJII == null) {
            return;
        }
        this.LIZJ.LJIIIIZZ(activityLJII);
    }
}
