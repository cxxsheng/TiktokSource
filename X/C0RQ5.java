package X;

import androidx.appcompat.app.AppCompatActivity;
import com.bytedance.creativex.camerakit.camera.session.ICaptureSessionProtoService;
import com.ss.android.ugc.asve.recorder.effect.IEffectController;
import com.ss.android.ugc.aweme.shortvideo.AVChallenge;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.MusicRecommendControl;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.model.RecordPresetResource;
import com.ss.android.ugc.aweme.shortvideo.permission.CreativePermissionManager;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0RQ5, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0RQ5 {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZJ(RecordPresetResource resource) {
        Intrinsics.checkNotNullParameter(resource, "resource");
        if (resource.getCustomizedProp() != null) {
            return true;
        }
        String customizedPropId = resource.getCustomizedPropId();
        if (customizedPropId != null && customizedPropId.length() != 0) {
            return true;
        }
        return false;
    }

    public static boolean LIZIZ(AppCompatActivity activity, Effect effect) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (effect == null || !C699860RQn.LJIIJJI(effect) || CreativePermissionManager.LJIILIIL(42, activity)) {
            return false;
        }
        C1G59.LIZJ(C1339120kqJ.LIZIZ, "RecordPresetLoader : game sticker forbidden apply");
        return true;
    }

    public static void LIZLLL(AppCompatActivity activity, ShortVideoContext shortVideoContext, InterfaceC687550QrG interfaceC687550QrG) {
        ICaptureSessionProtoService iCaptureSessionProtoServiceL0;
        IEffectController effectController;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
        if (interfaceC687550QrG != null && (iCaptureSessionProtoServiceL0 = interfaceC687550QrG.l0()) != null && (effectController = iCaptureSessionProtoServiceL0.getEffectController()) != null) {
            effectController.LJJIJIIJIL(shortVideoContext.LJJJ());
        }
    }

    public static void LJ(ShortVideoContext shortVideoContext, RecordPresetResource resource, AVMusic avMusic) {
        boolean z;
        String str;
        String str2;
        Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
        Intrinsics.checkNotNullParameter(resource, "resource");
        Intrinsics.checkNotNullParameter(avMusic, "avMusic");
        if (shortVideoContext.LJIJ() != null) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            AVChallenge aVChallengeLJIJ = shortVideoContext.LJIJ();
            if (aVChallengeLJIJ != null) {
                str = aVChallengeLJIJ.musicId;
            } else {
                str = null;
            }
            if (Intrinsics.areEqual(str, avMusic.getMusicId())) {
                Map<MusicRecommendControl.MusicSource, AVMusic> map = MusicRecommendControl.LIZ;
                MusicRecommendControl.MusicSource musicSource = MusicRecommendControl.MusicSource.CHALLENGE;
                AVChallenge aVChallengeLJIJ2 = shortVideoContext.LJIJ();
                if (aVChallengeLJIJ2 != null) {
                    str2 = aVChallengeLJIJ2.challengeName;
                } else {
                    str2 = null;
                }
                MusicRecommendControl.LIZLLL(musicSource, avMusic, str2);
            }
        }
        if (resource.getEffect() != null) {
            shortVideoContext.getEditReportModel().getEnterFrom();
            Map<MusicRecommendControl.MusicSource, AVMusic> map2 = MusicRecommendControl.LIZ;
            MusicRecommendControl.LIZLLL(MusicRecommendControl.MusicSource.KIND_EFFECT, avMusic, null);
        }
        if (Intrinsics.areEqual(shortVideoContext.getEditReportModel().getEnterFrom(), "music_detail")) {
            Map<MusicRecommendControl.MusicSource, AVMusic> map3 = MusicRecommendControl.LIZ;
            MusicRecommendControl.LIZLLL(MusicRecommendControl.MusicSource.SHOT_SAME, avMusic, null);
        }
    }

    public static void LJFF(ShortVideoContext shortVideoContext, boolean z, Effect effect) {
        String propReqId;
        Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
        if (effect == null) {
            return;
        }
        if ((C757910ThS.LJFF(shortVideoContext.getEditReportModel().getShootWay()) || Intrinsics.areEqual(shortVideoContext.getEditReportModel().getShootWay(), "prop_page")) && !z && (propReqId = shortVideoContext.getEditReportModel().getPropReqId()) != null && propReqId.length() != 0) {
            effect.setRecId(shortVideoContext.getEditReportModel().getPropReqId());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0034  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LIZ(androidx.appcompat.app.AppCompatActivity r7, com.ss.android.ugc.effectmanager.effect.model.Effect r8, java.lang.String r9) {
        /*
            java.lang.String r0 = "activity"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            boolean r0 = com.ss.android.ugc.aweme.property.EffectFollowupInheritMusic.LIZ()
            r5 = 1
            java.lang.String r6 = "single_song"
            r1 = 0
            if (r0 == 0) goto L22
            boolean r0 = X.C0RQX.LJIILLIIL(r8)
            if (r0 == 0) goto L22
            boolean r0 = X.C0RQX.LIZ(r8)
            if (r0 != 0) goto L22
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r9, r6)
            if (r0 != 0) goto L22
            return r1
        L22:
            if (r8 == 0) goto L8f
            java.lang.String r0 = "cancel_music"
            boolean r0 = X.C699860RQn.LJIILIIL(r8, r0)
            if (r0 != r5) goto L34
            boolean r0 = LIZIZ(r7, r8)
            if (r0 == 0) goto L90
            if (r8 == 0) goto L8f
        L34:
            java.lang.String r1 = r8.getExtra()
            java.lang.String r0 = "cannot_use_video_music"
            boolean r0 = X.C699860RQn.LJIILJJIL(r1, r0)
            if (r0 == r5) goto L90
            com.google.gson.Gson r2 = com.ss.android.ugc.aweme.utils.GsonUtil.getGson()     // Catch: java.lang.Throwable -> L64
            java.lang.String r0 = "tool_music"
            java.lang.String r1 = X.C699860RQn.LJIIIIZZ(r8, r0)     // Catch: java.lang.Throwable -> L64
            java.lang.Class<com.google.gson.JsonObject> r0 = com.google.gson.JsonObject.class
            java.lang.Object r1 = r2.fromJson(r1, r0)     // Catch: java.lang.Throwable -> L64
            com.google.gson.JsonObject r1 = (com.google.gson.JsonObject) r1     // Catch: java.lang.Throwable -> L64
            java.lang.String r0 = "not_use_video_music_out_enterfrom_music"
            com.google.gson.JsonElement r0 = r1.get(r0)     // Catch: java.lang.Throwable -> L64
            boolean r0 = r0.getAsBoolean()     // Catch: java.lang.Throwable -> L64
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r0)     // Catch: java.lang.Throwable -> L64
            kotlin.Result.m1866constructorimpl(r2)     // Catch: java.lang.Throwable -> L64
            goto L77
        L64:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Throwable"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.u.aw.sho.sho25"
            java.lang.String r0 = "not1usevimuouenfmu"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            java.lang.Object r2 = kotlin.ResultKt.createFailure(r4)
            kotlin.Result.m1866constructorimpl(r2)
        L77:
            java.lang.Boolean r1 = java.lang.Boolean.FALSE
            boolean r0 = kotlin.Result.m1872isFailureimpl(r2)
            if (r0 == 0) goto L80
            r2 = r1
        L80:
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            boolean r0 = r2.booleanValue()
            if (r0 != r5) goto L8f
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r9, r6)
            if (r0 != 0) goto L8f
            return r5
        L8f:
            r5 = 0
        L90:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0RQ5.LIZ(androidx.appcompat.app.AppCompatActivity, com.ss.android.ugc.effectmanager.effect.model.Effect, java.lang.String):boolean");
    }
}
