package X;

import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.ktv.common.model.bean.DownloadResourceType;
import com.bytedance.android.livesdk.message.model.KtvMusic;
import com.bytedance.android.livesdk.message.model.MusicPanel;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.LinkedHashMap;
import java.util.Map;

/* renamed from: X.0PRP, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0PRP implements InterfaceC271070Ad4 {
    public final /* synthetic */ C0PRK LIZ;

    @Override // X.InterfaceC271070Ad4
    public final void LIZJ(int i, MusicPanel musicPanel) {
    }

    public C0PRP(C0PRK c0prk) {
        this.LIZ = c0prk;
    }

    @Override // X.InterfaceC271070Ad4
    public final void LIZ(MusicPanel musicPanel, int i, String str) {
        Long lValueOf;
        long jLongValue;
        String strLJIJJ;
        KtvMusic music;
        KtvMusic music2;
        KtvMusic music3;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("other_resource download fail duration == ");
        long jCurrentTimeMillis = System.currentTimeMillis();
        Map<String, Long> map = this.LIZ.LIZLLL;
        Long lValueOf2 = null;
        if (musicPanel != null && (music3 = musicPanel.getMusic()) != null) {
            lValueOf = Long.valueOf(music3.getId());
        } else {
            lValueOf = null;
        }
        Long l = (Long) ((LinkedHashMap) map).get(String.valueOf(lValueOf));
        if (l != null) {
            jLongValue = l.longValue();
        } else {
            jLongValue = 0;
        }
        sb.append(jCurrentTimeMillis - jLongValue);
        sb.append(" ;; songName == ");
        if (musicPanel != null && (music2 = musicPanel.getMusic()) != null) {
            strLJIJJ = music2.LJIJJ();
        } else {
            strLJIJJ = null;
        }
        sb.append(strLJIJJ);
        ALogger.i("ktv_music_resource_download_opt_tag", StringBuilderCache.release(sb));
        C0PRK c0prk = this.LIZ;
        C0PDC c0pdc = new C0PDC(DownloadResourceType.OTHER_RESOURCE, false);
        c0prk.getClass();
        C0PRK.LIZIZ(musicPanel, c0pdc);
        Map<String, Long> map2 = this.LIZ.LIZLLL;
        if (musicPanel != null && (music = musicPanel.getMusic()) != null) {
            lValueOf2 = Long.valueOf(music.getId());
        }
        map2.remove(String.valueOf(lValueOf2));
    }

    @Override // X.InterfaceC271070Ad4
    public final void LIZIZ(MusicPanel musicPanel, String str, String str2) {
        Long lValueOf;
        long jLongValue;
        Long lValueOf2;
        String strLJIJJ;
        KtvMusic music;
        KtvMusic music2;
        KtvMusic music3;
        KtvMusic music4;
        KtvMusic music5;
        Map<String, Long> map = this.LIZ.LIZLLL;
        Long lValueOf3 = null;
        strLJIJJ = null;
        String strLJIJJ2 = null;
        lValueOf3 = null;
        if (musicPanel != null && (music5 = musicPanel.getMusic()) != null) {
            lValueOf = Long.valueOf(music5.getId());
        } else {
            lValueOf = null;
        }
        Long l = (Long) ((LinkedHashMap) map).get(String.valueOf(lValueOf));
        long jLongValue2 = 0;
        if (l != null) {
            jLongValue = l.longValue();
        } else {
            jLongValue = 0;
        }
        if (jLongValue == 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("repeat other_resource success callback ;; songName == ");
            if (musicPanel != null && (music4 = musicPanel.getMusic()) != null) {
                strLJIJJ2 = music4.LJIJJ();
            }
            sb.append(strLJIJJ2);
            sb.append(' ');
            ALogger.i("ktv_music_resource_download_opt_tag", StringBuilderCache.release(sb));
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("other_resource download success duration == ");
        long jCurrentTimeMillis = System.currentTimeMillis();
        Map<String, Long> map2 = this.LIZ.LIZLLL;
        if (musicPanel != null && (music3 = musicPanel.getMusic()) != null) {
            lValueOf2 = Long.valueOf(music3.getId());
        } else {
            lValueOf2 = null;
        }
        Long l2 = (Long) ((LinkedHashMap) map2).get(String.valueOf(lValueOf2));
        if (l2 != null) {
            jLongValue2 = l2.longValue();
        }
        sb2.append(jCurrentTimeMillis - jLongValue2);
        sb2.append(" ;; songName == ");
        if (musicPanel != null && (music2 = musicPanel.getMusic()) != null) {
            strLJIJJ = music2.LJIJJ();
        } else {
            strLJIJJ = null;
        }
        sb2.append(strLJIJJ);
        ALogger.i("ktv_music_resource_download_opt_tag", StringBuilderCache.release(sb2));
        C0PRK c0prk = this.LIZ;
        C0PDC c0pdc = new C0PDC(DownloadResourceType.OTHER_RESOURCE, false);
        c0prk.getClass();
        C0PRK.LIZIZ(musicPanel, c0pdc);
        Map<String, Long> map3 = this.LIZ.LIZLLL;
        if (musicPanel != null && (music = musicPanel.getMusic()) != null) {
            lValueOf3 = Long.valueOf(music.getId());
        }
        map3.remove(String.valueOf(lValueOf3));
    }
}
