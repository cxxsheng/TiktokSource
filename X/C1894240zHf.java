package X;

import O.O;
import android.util.Base64;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.draft.repository.DraftResourceType;
import java.io.File;
import java.io.FileOutputStream;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zHf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1894240zHf {
    public static C1894250zHg LIZ;

    /* JADX WARN: Multi-variable type inference failed */
    public static boolean LIZIZ(String str) {
        if (LIZ == null) {
            try {
                LIZ = (C1894250zHg) SettingsManager.getInstance().getValue("creative_read_text_sticker_config", C1894250zHg.class);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.ga.ed.st.rea4.rea25", "gcon", "java/lang/Exception", ProfileManager.VERSION);
                C1G59.LJI(C1776250wDM.LIZIZ, O.C("ReadTextHelper#getConfig: e: ", e.getMessage()));
            }
        }
        C1894250zHg c1894250zHg = LIZ;
        C1894250zHg c1894250zHg2 = c1894250zHg;
        if (c1894250zHg == null) {
            c1894250zHg2 = new Object() { // from class: X.0zHg

                @SerializedName("read_text_char_count")
                public int LIZ = 300;

                @SerializedName("read_text_polling_interval")
                public int LIZIZ = 4;

                @SerializedName("read_text_polling_times")
                public int LIZJ = 5;

                public final int LIZ() {
                    return this.LIZ;
                }
            };
        }
        int iLIZ = c1894250zHg2.LIZ();
        if (str == null) {
            str = "";
        }
        int length = str.length();
        int i = 0;
        int i2 = 0;
        while (i < length) {
            char cCharAt = str.charAt(i);
            if (cCharAt <= 127) {
                i2++;
            } else if (cCharAt <= 2047) {
                i2 += 2;
            } else if (Character.isHighSurrogate(cCharAt)) {
                i2 += 4;
                i++;
            } else {
                i2 += 3;
            }
            i++;
        }
        if (i2 > iLIZ) {
            return false;
        }
        return true;
    }

    public static File LIZJ(String str) {
        String strLJII;
        if (str != null) {
            strLJII = C2268221DjV.LIZ().LJJIJL().LIZIZ(str, DraftResourceType.READ_TEXT_AUDIO);
        } else {
            strLJII = C2268221DjV.LIZ().LIZ().getFileProvider().LJII("read_text_audio");
        }
        if (!new File(strLJII).exists()) {
            new File(strLJII).mkdirs();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(strLJII);
        sb.append(C542850LAq.LJII(".mp3"));
        return new File(StringBuilderCache.release(sb));
    }

    public static File LIZ(String data, String str) {
        Intrinsics.checkNotNullParameter(data, "data");
        try {
            File fileLIZJ = LIZJ(str);
            byte[] bArrDecode = Base64.decode(data, 0);
            FileOutputStream fileOutputStream = new FileOutputStream(fileLIZJ);
            fileOutputStream.write(bArrDecode);
            fileOutputStream.close();
            return fileLIZJ;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.ga.ed.st.rea4.rea25", "bas2tfi", "java/lang/Exception", ProfileManager.VERSION);
            C1G59.LJI(C1776250wDM.LIZIZ, O.C("Base64 to File failed, Exception: ", e.getMessage()));
            return null;
        }
    }
}
