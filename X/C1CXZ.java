package X;

import android.app.Activity;
import android.content.Intent;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1CXZ, reason: invalid class name */
/* loaded from: classes44.dex */
public final class C1CXZ {
    public List<AbstractC2236041CWx> LIZ;

    public C1CXZ() {
        this.LIZ = new ArrayList();
        AbstractC2236041CWx abstractC2236041CWx = new AbstractC2236041CWx() { // from class: X.1CiW
            @Override // X.AbstractC2236041CWx
            public final String LIZJ() {
                return "notification";
            }

            @Override // X.AbstractC2236041CWx
            public final Intent LIZ(Activity activity) {
                return LIZIZ(activity);
            }

            /* JADX WARN: Removed duplicated region for block: B:195:0x0454  */
            /* JADX WARN: Removed duplicated region for block: B:57:0x0161  */
            /* JADX WARN: Removed duplicated region for block: B:65:0x0187  */
            /* JADX WARN: Removed duplicated region for block: B:68:0x0192  */
            @Override // X.AbstractC2236041CWx
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final android.content.Intent LIZIZ(android.content.Context r27) {
                /*
                    Method dump skipped, instructions count: 1299
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C2242131CiW.LIZIZ(android.content.Context):android.content.Intent");
            }
        };
        if (this.LIZ == null) {
            this.LIZ = new ArrayList();
        }
        if (!((ArrayList) this.LIZ).contains(abstractC2236041CWx)) {
            ((ArrayList) this.LIZ).add(abstractC2236041CWx);
        }
        AbstractC2236041CWx abstractC2236041CWx2 = new AbstractC2236041CWx() { // from class: X.1CiX
            @Override // X.AbstractC2236041CWx
            public final String LIZJ() {
                return "chat";
            }

            @Override // X.AbstractC2236041CWx
            public final Intent LIZ(Activity adsAppActivity) {
                Intrinsics.checkNotNullParameter(adsAppActivity, "adsAppActivity");
                return LIZIZ(adsAppActivity);
            }

            /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
            /* JADX WARN: Code restructure failed: missing block: B:58:0x0149, code lost:
            
                if (r5.equals("LivePlayActivity") == false) goto L47;
             */
            /* JADX WARN: Code restructure failed: missing block: B:61:0x0152, code lost:
            
                if (r5.equals("LiveGameActivity") != false) goto L32;
             */
            /* JADX WARN: Code restructure failed: missing block: B:64:0x015c, code lost:
            
                if (r5.equals("LiveBroadcastActivity") == false) goto L47;
             */
            /* JADX WARN: Code restructure failed: missing block: B:67:0x0165, code lost:
            
                if (r5.equals("TransparentLiveBroadcastActivity") == false) goto L47;
             */
            /* JADX WARN: Code restructure failed: missing block: B:70:0x016e, code lost:
            
                if (r5.equals("VideoRecordNewActivity") == false) goto L47;
             */
            /* JADX WARN: Code restructure failed: missing block: B:73:0x0177, code lost:
            
                if (r5.equals("LivePlayActivityV2") == false) goto L47;
             */
            /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
            java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
            	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
            	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
            	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
            	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
             */
            @Override // X.AbstractC2236041CWx
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final android.content.Intent LIZIZ(android.content.Context r31) {
                /*
                    Method dump skipped, instructions count: 858
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C2242141CiX.LIZIZ(android.content.Context):android.content.Intent");
            }
        };
        if (this.LIZ == null) {
            this.LIZ = new ArrayList();
        }
        if (!((ArrayList) this.LIZ).contains(abstractC2236041CWx2)) {
            ((ArrayList) this.LIZ).add(abstractC2236041CWx2);
        }
    }
}
