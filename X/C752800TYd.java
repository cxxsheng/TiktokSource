package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.TerminalMonitor;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackDataReviewerExtKt;
import com.ss.android.ugc.aweme.tools.biz.effect.VolumeAdjustmentOpt;
import com.ss.android.ugc.aweme.tools.extract.UploadFrameMonitorHelper;
import com.ss.android.vesdk.VEUtils;
import java.io.File;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0TYd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C752800TYd {
    public int LIZ = -999;

    public static String LIZ() {
        String path = new File(C1FEY.LIZJ("-concat-a")).getPath();
        Intrinsics.checkNotNullExpressionValue(path, "getPath(...)");
        return C752950TYs.LIZ(path);
    }

    public final void LIZIZ(CreationData creationData, InfiniPackData packData) {
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        Intrinsics.checkNotNullParameter(packData, "packData");
        boolean zLJFF = C732740Shx.LJFF(creationData, packData);
        C0GHI c0ghi = C0GHI.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("OriginalSoundSeparator neededUploadAudio:");
        sb.append(zLJFF);
        C1G59.LJIILIIL(c0ghi, StringBuilderCache.release(sb));
        if (zLJFF) {
            new File(C1FEY.LJIIJ).mkdirs();
            String strLIZ = LIZ();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("OriginalSoundSeparator VolumeAdjustmentOpt.enable():");
            sb2.append(VolumeAdjustmentOpt.LIZ());
            C1G59.LJIILIIL(c0ghi, StringBuilderCache.release(sb2));
            if (VolumeAdjustmentOpt.LIZ() && CreationReviewerExtKt.LLIILII(creationData)) {
                C1G59.LJIILIIL(c0ghi, "OriginalSoundSeparator hasTemplateOfGeneric");
                this.LIZ = C732740Shx.LIZJ(strLIZ, creationData, packData);
            } else {
                this.LIZ = C732740Shx.LIZIZ(strLIZ, creationData, packData);
            }
            if (InfiniPackDataReviewerExtKt.LJJI(packData) || CreationReviewerExtKt.LL(creationData)) {
                this.LIZ = C732740Shx.LJ(strLIZ, creationData, packData);
            }
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("OriginalSoundSeparator outFile = ");
            sb3.append(strLIZ);
            C1G59.LJIILIIL(c0ghi, StringBuilderCache.release(sb3));
            packData.getSecurityData().setEncodedAudioOutputFile(strLIZ);
            int iCheckAudioFile = VEUtils.checkAudioFile(packData.getSecurityData().getEncodedAudioOutputFile());
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("encodeResult = ");
            sb4.append(this.LIZ);
            sb4.append(" checkResult = ");
            sb4.append(iCheckAudioFile);
            sb4.append(" path = ");
            sb4.append(packData.getSecurityData().getEncodedAudioOutputFile());
            String strRelease = StringBuilderCache.release(sb4);
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("OriginalSoundSeparator errorDesc=");
            sb5.append(strRelease);
            C1G59.LJIILIIL(c0ghi, StringBuilderCache.release(sb5));
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("errorDesc", strRelease);
                jSONObject.put("status", iCheckAudioFile + 10000);
                TerminalMonitor.monitorDuration("encode_audio_file", new JSONObject().put("duration", 0), jSONObject);
                Result.m1866constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.t.inf.ext10.voi.inf59", "sepori1souvesdk", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
            UploadFrameMonitorHelper.LJIILLIIL(creationData, this.LIZ, strRelease);
        }
    }
}
