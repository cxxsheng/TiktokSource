package X;

import android.app.Activity;
import com.ss.android.ugc.aweme.im.NotificationManager;
import com.ss.android.ugc.aweme.im.sdk.group.GroupMemberSelectActivity;
import com.ss.android.ugc.aweme.im.sdk.relations.RelationSelectActivity;
import com.ss.android.ugc.aweme.im.sdk.service.ImUtilService;
import com.ss.android.ugc.aweme.im.service.service.IExternalUtilService;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yUG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1863610yUG extends ImUtilService implements IExternalUtilService {
    public static final C1863610yUG LIZIZ = new C1863610yUG();

    /* JADX WARN: Type inference failed for: r0v0, types: [X.155V] */
    @Override // com.ss.android.ugc.aweme.im.service.service.IExternalUtilService
    public final C155V LIZIZ() {
        return new C158B() { // from class: X.155V
            /* JADX WARN: Code restructure failed: missing block: B:7:0x0011, code lost:
            
                if (r1 == 1015) goto L17;
             */
            @Override // X.C158B
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object LIZ(X.C155W r7) {
                /*
                    r6 = this;
                    int r2 = r7.getMethod()
                    int r1 = r7.getService()
                    r5 = 0
                    r0 = 1
                    if (r2 != r0) goto L14
                    r0 = 5
                    if (r1 == r0) goto L17
                Lf:
                    r0 = 1015(0x3f7, float:1.422E-42)
                    if (r1 != r0) goto L3f
                    goto L17
                L14:
                    if (r2 != r0) goto L3f
                    goto Lf
                L17:
                    X.155U r1 = new X.155U     // Catch: java.lang.Exception -> L32
                    r1.<init>()     // Catch: java.lang.Exception -> L32
                    int r0 = r7.getMethod()     // Catch: java.lang.Exception -> L32
                    r1.LIZ = r0     // Catch: java.lang.Exception -> L32
                    r7.getPayload()     // Catch: java.lang.Exception -> L32
                    java.lang.String r0 = r7.getPayloadEncoding()     // Catch: java.lang.Exception -> L32
                    r1.LIZIZ = r0     // Catch: java.lang.Exception -> L32
                    java.lang.String r0 = r7.getPayloadType()     // Catch: java.lang.Exception -> L32
                    r1.LIZJ = r0     // Catch: java.lang.Exception -> L32
                    return r1
                L32:
                    r4 = move-exception
                    java.lang.String r3 = "c.s.a.u.aw.i.sd.web3.imp33"
                    java.lang.String r2 = "geimcha2ms"
                    java.lang.String r1 = "java/lang/Exception"
                    java.lang.String r0 = "1"
                    com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
                    return r5
                L3f:
                    return r5
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C155V.LIZ(X.155W):java.lang.Object");
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IExternalUtilService
    public final long LJIIJJI() {
        return C1737530vCu.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IExternalUtilService
    public final boolean isImNotAttachXrFloatingWindowActivity(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (!(activity instanceof GroupMemberSelectActivity) && !(activity instanceof RelationSelectActivity)) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IExternalUtilService
    public final boolean isInChatRoot(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        C2246801Cq3 c2246801Cq3 = C2246801Cq3.LIZ;
        Activity activityLJFF = C2246801Cq3.LJFF();
        if ((activityLJFF != null && (C2246801Cq3.LJIILIIL(activityLJFF) || C2246801Cq3.LJIILLIIL() || C2246801Cq3.LJIIIIZZ())) || NotificationManager.LIZ().LJJIIJZLJL()) {
            return true;
        }
        return false;
    }
}
