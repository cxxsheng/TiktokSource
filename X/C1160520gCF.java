package X;

import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0gCF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1160520gCF {
    public static final C1160520gCF LJ = new C1160520gCF();
    public volatile boolean LIZ;
    public volatile boolean LIZIZ;
    public volatile boolean LIZJ;
    public InterfaceC1160890gCq LIZLLL;

    public final void LIZIZ() {
        C1160470gCA.LIZ("InitStateManager", "notifyInitFinish");
        InterfaceC1160890gCq interfaceC1160890gCq = this.LIZLLL;
        if (interfaceC1160890gCq != null) {
            interfaceC1160890gCq.onFinish();
            this.LIZLLL = null;
            C1160470gCA.LIZ("InitStateManager", "notifyInitFinish success");
        }
    }

    public final boolean LIZ() {
        boolean z;
        if (this.LIZ && this.LIZIZ && this.LIZJ) {
            z = true;
        } else {
            z = false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("allInitTaskFinish: ");
        sb.append(z);
        C1160470gCA.LIZ("InitStateManager", StringBuilderCache.release(sb));
        return z;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    public final void LIZJ(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        switch (str.hashCode()) {
            case -1270628295:
                if (str.equals("system_pedometer")) {
                    this.LIZ = true;
                    break;
                }
                break;
            case -1063007343:
                if (str.equals("brand_pedometer")) {
                    this.LIZIZ = true;
                    break;
                }
                break;
            case 317653481:
                if (str.equals("main_process")) {
                    this.LIZJ = true;
                    break;
                }
                break;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onInitTaskFinish: ");
        sb.append(str);
        C1160470gCA.LIZ("InitStateManager", StringBuilderCache.release(sb));
        if (LIZ()) {
            LIZIZ();
        }
    }
}
