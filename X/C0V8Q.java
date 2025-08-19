package X;

import android.os.Bundle;
import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.bean.OneLoginPhoneBean;
import com.ss.android.ugc.aweme.account.log.AccountLog;
import java.lang.ref.WeakReference;

/* renamed from: X.0V8Q, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0V8Q {
    public static volatile C0V8Q LIZ;

    public static C0V8Q LIZ() {
        if (LIZ == null) {
            synchronized (C0V8Q.class) {
                if (LIZ == null) {
                    LIZ = new C0V8Q();
                }
            }
        }
        return LIZ;
    }

    public final synchronized void LIZLLL(C0V1Q<OneLoginPhoneBean> c0v1q) {
        LJ(null, c0v1q);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String LIZIZ(java.lang.String r2) {
        /*
            boolean r0 = android.text.TextUtils.isEmpty(r2)
            java.lang.String r1 = ""
            if (r0 == 0) goto L9
            return r1
        L9:
            r2.getClass()
            int r0 = r2.hashCode()
            switch(r0) {
                case -1856351708: goto L3d;
                case -1429363305: goto L34;
                case -1068855134: goto L14;
                case -944421142: goto L28;
                case -840542575: goto L1f;
                default: goto L13;
            }
        L13:
            return r1
        L14:
            java.lang.String r0 = "mobile"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto L13
            java.lang.String r0 = "china_mobile"
            return r0
        L1f:
            java.lang.String r0 = "unicom"
            boolean r0 = r2.equals(r0)
            if (r0 != 0) goto L31
            return r1
        L28:
            java.lang.String r0 = "unicom_v2"
            boolean r0 = r2.equals(r0)
            if (r0 != 0) goto L31
            return r1
        L31:
            java.lang.String r0 = "china_unicom"
            return r0
        L34:
            java.lang.String r0 = "telecom"
            boolean r0 = r2.equals(r0)
            if (r0 != 0) goto L46
            return r1
        L3d:
            java.lang.String r0 = "telecom_v2"
            boolean r0 = r2.equals(r0)
            if (r0 != 0) goto L46
            return r1
        L46:
            java.lang.String r0 = "china_telecom"
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0V8Q.LIZIZ(java.lang.String):java.lang.String");
    }

    public final synchronized void LJ(String str, C0V1Q<OneLoginPhoneBean> c0v1q) {
        AccountLog.LIZJ("OneLoginGetPhoneManager", "requestPhoneInfo(), start request");
        final WeakReference weakReference = new WeakReference(c0v1q);
        InterfaceC799770VIu interfaceC799770VIuLJIIJJI = C800460VLl.LJIIJJI();
        final long jCurrentTimeMillis = System.currentTimeMillis();
        interfaceC799770VIuLJIIJJI.LIZJ(str, new C0VIV() { // from class: X.0V8R
            @Override // X.C0VIV
            public final void LIZ(Bundle bundle) {
                long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                String string = bundle.getString("security_phone");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("requestPhoneInfo(), success, phone is empty: ");
                sb.append(TextUtils.isEmpty(string));
                sb.append(" costTime: ");
                sb.append(jCurrentTimeMillis2);
                AccountLog.LIZJ("OneLoginGetPhoneManager", StringBuilderCache.release(sb));
                if (TextUtils.isEmpty(string)) {
                    C0V8Q c0v8q = this.LIZJ;
                    WeakReference weakReference2 = weakReference;
                    c0v8q.getClass();
                    C0V8Q.LIZJ(null, weakReference2, null);
                    return;
                }
                String string2 = bundle.getString("carrier_from");
                OneLoginPhoneBean oneLoginPhoneBean = new OneLoginPhoneBean(string, string2, C0V8Q.LIZIZ(string2));
                C0V8Q c0v8q2 = this.LIZJ;
                WeakReference weakReference3 = weakReference;
                c0v8q2.getClass();
                C0V8Q.LIZJ(oneLoginPhoneBean, weakReference3, null);
            }

            @Override // X.C0VIV
            public final void LJ(C0V1C c0v1c) {
                long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("requestPhoneInfo(), onError, code: ");
                sb.append(c0v1c.LIZJ);
                sb.append(" msg: ");
                sb.append(c0v1c.LIZLLL);
                sb.append(" detail: ");
                sb.append(c0v1c.LJ);
                sb.append(" costTime: ");
                sb.append(jCurrentTimeMillis2);
                AccountLog.LIZJ("OneLoginGetPhoneManager", StringBuilderCache.release(sb));
                C0V8Q c0v8q = this.LIZJ;
                WeakReference weakReference2 = weakReference;
                c0v8q.getClass();
                C0V8Q.LIZJ(null, weakReference2, c0v1c);
            }
        });
    }

    public static void LIZJ(OneLoginPhoneBean oneLoginPhoneBean, WeakReference weakReference, C0V1C c0v1c) {
        if (weakReference.get() != null) {
            ((C0V1Q) weakReference.get()).LIZ(oneLoginPhoneBean, c0v1c);
        } else {
            AccountLog.LIZJ("OneLoginGetPhoneManager", "WeakReference OnOneLoginGetDataListener is null");
        }
    }
}
