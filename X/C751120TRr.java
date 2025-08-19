package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.shortvideo.edit.model.EditPreviewInfo;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.ugc.aweme.creative.DuetModel;
import com.xiaomi.mipush.sdk.Constants;
import java.io.File;
import java.util.UUID;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.CharsKt;
import kotlin.text.Regex;

/* renamed from: X.0TRr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C751120TRr {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final void LIZIZ(AwemeDraft draft) {
        Intrinsics.checkNotNullParameter(draft, "draft");
        if (draft.LLJ() || draft.LLJJI()) {
            String string = UUID.randomUUID().toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            String strReplace = new Regex(Constants.ACCEPT_TIME_SEPARATOR_SERVER).replace(string, "");
            if (draft.LLJ()) {
                DuetModel duet = draft.LJJIJ().getDuet();
                Intrinsics.checkNotNull(duet);
                duet.setChecksumSalt(strReplace);
                DuetModel duet2 = draft.LJJIJ().getDuet();
                Intrinsics.checkNotNull(duet2);
                String duetVideoPath = duet2.getDuetVideoPath();
                if (duetVideoPath.length() > 0) {
                    String strLIZ = LIZ(duetVideoPath, strReplace);
                    DuetModel duet3 = draft.LJJIJ().getDuet();
                    Intrinsics.checkNotNull(duet3);
                    duet3.setDuetVideoChecksum(strLIZ);
                }
                DuetModel duet4 = draft.LJJIJ().getDuet();
                Intrinsics.checkNotNull(duet4);
                String duetAudioPath = duet4.getDuetAudioPath();
                if (duetAudioPath.length() > 0) {
                    String strLIZ2 = LIZ(duetAudioPath, strReplace);
                    DuetModel duet5 = draft.LJJIJ().getDuet();
                    Intrinsics.checkNotNull(duet5);
                    duet5.setDuetAudioChecksum(strLIZ2);
                }
                if (!draft.LLJIJIL()) {
                    C750150TNy c750150TNyLJJJJI = draft.LJJJJI();
                    Intrinsics.checkNotNull(c750150TNyLJJJJI);
                    Intrinsics.checkNotNull(c750150TNyLJJJJI.LLFFF());
                    if (!r0.getVideoList().isEmpty()) {
                        C750150TNy c750150TNyLJJJJI2 = draft.LJJJJI();
                        Intrinsics.checkNotNull(c750150TNyLJJJJI2);
                        EditPreviewInfo editPreviewInfoLLFFF = c750150TNyLJJJJI2.LLFFF();
                        Intrinsics.checkNotNull(editPreviewInfoLLFFF);
                        String videoPath = editPreviewInfoLLFFF.getVideoList().get(0).getVideoPath();
                        if (videoPath.length() > 0) {
                            String strLIZ3 = LIZ(videoPath, strReplace);
                            DuetModel duet6 = draft.LJJIJ().getDuet();
                            Intrinsics.checkNotNull(duet6);
                            duet6.setDuetRecordVideoChecksum(strLIZ3);
                        }
                        C750150TNy c750150TNyLJJJJI3 = draft.LJJJJI();
                        Intrinsics.checkNotNull(c750150TNyLJJJJI3);
                        EditPreviewInfo editPreviewInfoLLFFF2 = c750150TNyLJJJJI3.LLFFF();
                        Intrinsics.checkNotNull(editPreviewInfoLLFFF2);
                        String audioPath = editPreviewInfoLLFFF2.getVideoList().get(0).getAudioPath();
                        if (audioPath != null && audioPath.length() != 0) {
                            String strLIZ4 = LIZ(audioPath, strReplace);
                            DuetModel duet7 = draft.LJJIJ().getDuet();
                            Intrinsics.checkNotNull(duet7);
                            duet7.setDuetRecordAudioChecksum(strLIZ4);
                        }
                    }
                }
            }
            if (draft.LLJJI()) {
                draft.LJJLIIIJLLLLLLLZ().setChecksumSalt(strReplace);
                String filePath = draft.LJJLIIIJLLLLLLLZ().getFilePath();
                if (filePath != null && filePath.length() != 0) {
                    draft.LJJLIIIJLLLLLLLZ().setLiveShootScreenChecksum(LIZ(filePath, strReplace));
                }
            }
        }
    }

    @JvmStatic
    public static final String LIZ(String filePath, String salt) throws NumberFormatException {
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        Intrinsics.checkNotNullParameter(salt, "salt");
        try {
            String strLIZIZ = C0HJ8.LIZIZ(salt);
            String strLIZ = C0HJ8.LIZ(new File(filePath), salt);
            StringBuilder sb = new StringBuilder();
            int i = 0;
            while (i < strLIZIZ.length() && i < strLIZ.length()) {
                int i2 = i + 2;
                int iMin = Math.min(i2, strLIZIZ.length());
                Intrinsics.checkNotNull(strLIZIZ);
                String strSubstring = strLIZIZ.substring(i, iMin);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                Intrinsics.checkNotNull(strLIZ);
                String strSubstring2 = strLIZ.substring(i, iMin);
                Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
                CharsKt.checkRadix(16);
                long j = Long.parseLong(strSubstring, 16);
                CharsKt.checkRadix(16);
                String hexString = Long.toHexString(j + Long.parseLong(strSubstring2, 16));
                Intrinsics.checkNotNull(hexString);
                String strSubstring3 = hexString.substring(hexString.length() - 2);
                Intrinsics.checkNotNullExpressionValue(strSubstring3, "substring(...)");
                sb.append(strSubstring3);
                i = i2;
            }
            return sb.toString();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.dr.ut.dra59", "gsadrche7", "java/lang/Exception", ProfileManager.VERSION);
            CreativeMonitorExperiment.LJ("draft_checksum_failed");
            return null;
        }
    }
}
