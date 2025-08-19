package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0jM0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1281890jM0 extends AbstractC1281900jM1 {
    public C1281890jM0() {
        super("/proc/self/time_in_state");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C1281890jM0(int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("/proc/self/task/");
        sb.append(i);
        sb.append("/time_in_state");
        super(StringBuilderCache.release(sb));
    }

    /* JADX WARN: Can't wrap try/catch for region: R(14:6|(1:8)(6:10|(1:12)|13|(0)|57|58)|9|59|16|(2:18|(3:20|(1:22)|61))(1:(2:23|(1:25)(1:70)))|26|(4:29|(1:68)(3:64|33|(5:35|(3:(1:42)|45|69)(1:(2:40|43))|44|45|69)(1:65))|66|27)|62|(1:47)|(2:49|55)|56|57|58) */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00ce, code lost:
    
        r4 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x00cf, code lost:
    
        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, "c.b.watson.ass36.fil.ProcTimeInStateFile", "pafi", "java/lang/Exception", com.bytedance.common.profilesdk.ProfileManager.VERSION);
        com.bytedance.watson.assist.utils.DebugLog.LIZ(android.util.Log.getStackTraceString(r4));
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x00e2, code lost:
    
        if (r16 == false) goto L55;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x00e5, code lost:
    
        if (r16 == false) goto L55;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.InterfaceC967510bAw LIZ(int r19) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 238
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1281890jM0.LIZ(int):X.0bAw");
    }
}
