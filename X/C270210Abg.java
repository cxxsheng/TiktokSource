package X;

import com.bytedance.android.livesdk.message.model.KtvMusic;
import com.bytedance.android.livesdk.message.model.MusicPanel;
import com.bytedance.android.livesdk.message.model.WantListenInfo;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Abg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C270210Abg {
    public static final void LIZ(MusicPanel musicPanel, Map<String, String> logParams, boolean z) {
        String string;
        KtvMusic music;
        WantListenInfo wantListenInfoLJJIIZ;
        Intrinsics.checkNotNullParameter(logParams, "logParams");
        if (!z || C270760AcZ.LJIIIIZZ()) {
            if (musicPanel == null || (music = musicPanel.getMusic()) == null || (wantListenInfoLJJIIZ = music.LJJIIZ()) == null || (string = Long.valueOf(wantListenInfoLJJIIZ.getWantListenCount()).toString()) == null) {
                string = "0";
            }
            logParams.put("listen_song_cnt", string);
        }
    }
}
