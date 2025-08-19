package X;

import android.graphics.Bitmap;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.nle.editor_jni.INLEMediaSession;
import com.bytedance.ies.nle.editor_jni.INLEPlayer;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.ies.nle.mediapublic.NLEPlayerPublic;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ScZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C729400ScZ {
    public static final void LIZ(NLEModel nleModel, INLEMediaSession mediaSession, String dumpDirPrefix) {
        String strLJZL;
        String strLJZI;
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(nleModel, "nleModel");
        Intrinsics.checkNotNullParameter(mediaSession, "mediaSession");
        Intrinsics.checkNotNullParameter(dumpDirPrefix, "dumpDirPrefix");
        INLEPlayer iNLEPlayerLJIIIIZZ = mediaSession.LJIIIIZZ();
        if (iNLEPlayerLJIIIIZZ instanceof NLEPlayerPublic) {
            NLEPlayerPublic nLEPlayerPublic = (NLEPlayerPublic) iNLEPlayerLJIIIIZZ;
            strLJZL = nLEPlayerPublic.LJZL();
            strLJZI = nLEPlayerPublic.LJZI();
        } else {
            strLJZL = "";
            strLJZI = "";
        }
        try {
            objCreateFailure = mediaSession.LJI().LJJI();
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.nl.med15.NLEDebugToolKt", "dumpNLEDraft", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        C1101180eeX.LIZ(nleModel, strLJZL, (Bitmap) objCreateFailure, dumpDirPrefix, strLJZI);
    }
}
