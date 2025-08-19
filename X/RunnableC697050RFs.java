package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.effect.ClipsModel;
import com.ss.android.ugc.aweme.effect.MultiSegmentPropExtra;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import com.ss.android.ugc.aweme.property.EnableUploadMetadata;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.CameraComponentModel;
import com.ss.android.ugc.aweme.shortvideo.DuetContext;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoSegments;
import com.ss.android.ugc.aweme.shortvideo.model.ExtractFramesModel;
import com.ss.android.ugc.aweme.shortvideo.model.FrameItem;
import com.ss.android.ugc.aweme.shortvideo.recordcontrol.AwemeRecordControlComponent;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0RFs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final /* synthetic */ class RunnableC697050RFs implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ AwemeRecordControlComponent a;

    public RunnableC697050RFs(AwemeRecordControlComponent awemeRecordControlComponent) {
        this.a = awemeRecordControlComponent;
    }

    @Override // java.lang.Runnable
    public final void run() throws Exception {
        CameraComponentModel cameraComponentModel;
        String strLIZJ;
        List<ClipsModel> clips;
        AwemeRecordControlComponent awemeRecordControlComponent = this.a;
        awemeRecordControlComponent.getClass();
        System.currentTimeMillis();
        ShortVideoContext shortVideoContext = awemeRecordControlComponent.getShortVideoContext();
        if (shortVideoContext != null && (cameraComponentModel = shortVideoContext.b) != null) {
            int size = 0;
            if (C0RXV.LIZ == null) {
                C0RXV.LIZ = KevaSpAopHook.getSharedPreferences(C2268221DjV.LIZIZ(), "publish", 0).edit();
            }
            C0RXV.LIZ.putLong("max_duration", cameraComponentModel.b);
            DuetContext duetContext = cameraComponentModel.s;
            String str = duetContext.c;
            String str2 = duetContext.d;
            C0RXV.LIZ.putString("duet_video_path", str);
            C0RXV.LIZ.putString("duet_audio_path", str2);
            C0RXV.LIZ.putString("challenge_center", GsonProtectorUtils.toJson(C2268221DjV.LIZ().LJJLIIIJLJLI().getGson(), shortVideoContext.P0));
            C0RXV.LIZ.putInt("face_beauty", cameraComponentModel.G ? 1 : 0);
            C0RXV.LIZ.putInt("hard_encode", cameraComponentModel.f);
            String str3 = cameraComponentModel.D;
            AVMusic aVMusic = C701690RXo.LJ().LIZ;
            int i = cameraComponentModel.f12347t;
            C0RXV.LIZ.putString("music_path", str3);
            if (aVMusic != null) {
                try {
                    strLIZJ = C2325508x8.LIZJ(aVMusic);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.bl.pub8", "samuv2", "java/lang/Exception", ProfileManager.VERSION);
                    StringBuilder sb = new StringBuilder();
                    if (aVMusic.getMusicWaveData() != null) {
                        float[] musicWaveData = aVMusic.getMusicWaveData();
                        int length = musicWaveData.length;
                        while (size < length) {
                            sb.append(musicWaveData[size] + Constants.ACCEPT_TIME_SEPARATOR_SP);
                            size++;
                        }
                    }
                    C1G59.LJI(C0GHI.LIZIZ, "music id:" + aVMusic.getMusicId() + "; music name:" + aVMusic.getName() + "; music wave data:" + sb.toString());
                    throw e;
                }
            } else {
                strLIZJ = "";
            }
            C0RXV.LIZ.putString("music_model", strLIZJ);
            C0RXV.LIZ.putInt("music_start", i);
            ShortVideoSegments shortVideoSegments = cameraComponentModel.g;
            Intrinsics.checkNotNull(shortVideoSegments, "null cannot be cast to non-null type java.util.ArrayList<com.ss.android.ugc.aweme.shortvideo.ui.TimeSpeedModelExtension>");
            C0RXV.LIZ.putString("segment_video", C701490RWu.LIZIZ(shortVideoSegments));
            ExtractFramesModel extractFramesModel = ((C705360Ret) awemeRecordControlComponent.P0().Ep()).LJIIZILJ;
            ExtractFramesModel extractFramesModel2 = new ExtractFramesModel(extractFramesModel.getExtractType());
            extractFramesModel2.setExtractFramesDir(extractFramesModel.getExtractFramesDir());
            if (!extractFramesModel.getFrames().isEmpty()) {
                extractFramesModel2.getFrames().putAll(extractFramesModel.getFrames());
            }
            HashMap<Integer, ArrayList<FrameItem>> framesV1 = extractFramesModel.getFramesV1();
            if (framesV1 != null && !framesV1.isEmpty() && extractFramesModel2.getFramesV1() != null) {
                extractFramesModel2.getFramesV1().putAll(framesV1);
            }
            HashMap<Integer, String> stickerPersons = extractFramesModel.getStickerPersons();
            if (!stickerPersons.isEmpty()) {
                extractFramesModel2.getStickerPersons().putAll(stickerPersons);
            }
            HashMap<Integer, List<String>> multiStickers = extractFramesModel.getMultiStickers();
            if (multiStickers != null && !multiStickers.isEmpty() && extractFramesModel2.getMultiStickers() != null) {
                extractFramesModel2.getMultiStickers().putAll(multiStickers);
            }
            C0RXV.LIZ.putString("shot_extract_frame", GsonProtectorUtils.toJson(C2268221DjV.LIZ().LJJLIIIJLJLI().getGson(), extractFramesModel2));
            String string = cameraComponentModel.N.a.toString();
            String string2 = cameraComponentModel.N.b.toString();
            C0RXV.LIZ.putString("filter_labels", string);
            C0RXV.LIZ.putString("filter_ids", string2);
            MultiSegmentPropExtra multiSegmentPropExtra = shortVideoContext.S5;
            if (multiSegmentPropExtra != null && (clips = multiSegmentPropExtra.getClips()) != null) {
                size = clips.size();
            }
            C0RXV.LIZ.putInt("multi_segment_prop_clip_count", size);
            C0RXV.LIZ.putBoolean("mic_muted", shortVideoContext.isMuted());
            if (EnableUploadMetadata.LIZ()) {
                Map<String, Object> map = shortVideoContext.b.K;
                if (map == null) {
                    shortVideoContext.b.K = C0TRM.LJFF();
                } else {
                    map.putAll(C0TRM.LJFF());
                }
                Map<String, Object> map2 = cameraComponentModel.K;
                if (map2 != null && !map2.isEmpty()) {
                    C0RXV.LIZ.putString("video_record_metadata", C01ZR.LIZJ(map2));
                }
            }
            C0RXV.LIZ.apply();
        }
    }
}
