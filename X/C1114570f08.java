package X;

import com.bytedance.ies.nle.editor_jni.INLEFilterRuntime;
import com.bytedance.ies.nle.editor_jni.NLEFilterRuntimeController;
import com.bytedance.ies.nle.mediapublic.nlesession.NLEMediaSessionWrapper;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0f08, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1114570f08 extends C1097570eYi implements INLEFilterRuntime {
    @Override // com.bytedance.ies.nle.editor_jni.INLEFilterRuntime
    public final int LJJIJ() {
        int iLIZJ;
        synchronized (this.LIZ) {
            NLEFilterRuntimeController nLEFilterRuntimeControllerLJZL = LJZL();
            if (nLEFilterRuntimeControllerLJZL != null) {
                iLIZJ = nLEFilterRuntimeControllerLJZL.LIZJ();
            } else {
                iLIZJ = -1;
            }
        }
        return iLIZJ;
    }

    public final NLEFilterRuntimeController LJZL() {
        NLEMediaSessionWrapper nLEMediaSessionWrapper = this.LIZ;
        if (nLEMediaSessionWrapper.LIZ != null && !nLEMediaSessionWrapper.LIZLLL.get()) {
            return (NLEFilterRuntimeController) nLEMediaSessionWrapper.LJIIIIZZ.getValue();
        }
        return null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1114570f08(NLEMediaSessionWrapper session) {
        super(session);
        Intrinsics.checkNotNullParameter(session, "session");
    }

    @Override // com.bytedance.ies.nle.editor_jni.INLEFilterRuntime
    public final float LIZ(String str) {
        NLEFilterRuntimeController nLEFilterRuntimeControllerLJZL = LJZL();
        if (nLEFilterRuntimeControllerLJZL == null) {
            return 0.0f;
        }
        return nLEFilterRuntimeControllerLJZL.LIZLLL(str);
    }

    public final ArrayList LJZI(String str, String str2) {
        ArrayList arrayListLIZ;
        NLEFilterRuntimeController nLEFilterRuntimeControllerLJZL = LJZL();
        if (nLEFilterRuntimeControllerLJZL == null || (arrayListLIZ = nLEFilterRuntimeControllerLJZL.LIZ(str, str2)) == null) {
            return new ArrayList();
        }
        return arrayListLIZ;
    }

    @Override // com.bytedance.ies.nle.editor_jni.INLEFilterRuntime
    public final int LJLLILLLL(String str, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3) {
        NLEFilterRuntimeController nLEFilterRuntimeControllerLJZL = LJZL();
        if (nLEFilterRuntimeControllerLJZL == null) {
            return 0;
        }
        return nLEFilterRuntimeControllerLJZL.LJ(str, arrayList, arrayList2, arrayList3);
    }

    @Override // com.bytedance.ies.nle.editor_jni.INLEFilterRuntime
    public final int LJLJJL(String str, double d, double d2, double d3, double d4, double d5) {
        int iLJFF;
        synchronized (this.LIZ) {
            NLEFilterRuntimeController nLEFilterRuntimeControllerLJZL = LJZL();
            if (nLEFilterRuntimeControllerLJZL != null) {
                iLJFF = nLEFilterRuntimeControllerLJZL.LJFF(str, d, d2, d3, d4, d5);
            } else {
                iLJFF = -1;
            }
        }
        return iLJFF;
    }
}
