package X;

import com.bytedance.android.live.ktv.common.model.bean.DownloadResourceType;
import com.bytedance.android.live.ktv.common.music.download.KtvMusicManager;
import com.bytedance.android.livesdk.ktvimpl.base.util.KtvUtilsKt;
import com.bytedance.android.livesdk.message.model.MusicPanel;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;

/* renamed from: X.0PRJ, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0PRJ {
    public final ConcurrentHashMap<String, Boolean> LIZ = new ConcurrentHashMap<>();

    /* JADX WARN: Type inference failed for: r0v8, types: [X.0PPu] */
    public static void LIZ(final C0PRJ c0prj, MusicPanel panel, final InterfaceC271070Ad4 downloadCallback, boolean z) {
        c0prj.getClass();
        Intrinsics.checkNotNullParameter(panel, "panel");
        Intrinsics.checkNotNullParameter(downloadCallback, "downloadCallback");
        Boolean bool = c0prj.LIZ.get(String.valueOf(panel.getMusicId()));
        Boolean bool2 = Boolean.TRUE;
        if (!Intrinsics.areEqual(bool, bool2)) {
            c0prj.LIZ.put(String.valueOf(panel.getMusicId()), bool2);
            C0PRK c0prk = new C0PRK(new InterfaceC271070Ad4() { // from class: X.0PPu
                @Override // X.InterfaceC271070Ad4
                public final void LIZJ(int i, MusicPanel musicPanel) {
                    downloadCallback.LIZJ(i, musicPanel);
                }

                @Override // X.InterfaceC271070Ad4
                public final void LIZ(MusicPanel musicPanel, int i, String str) {
                    String string;
                    downloadCallback.LIZ(musicPanel, i, str);
                    ConcurrentHashMap<String, Boolean> concurrentHashMap = c0prj.LIZ;
                    if (musicPanel != null) {
                        string = Long.valueOf(musicPanel.getMusicId()).toString();
                    } else {
                        string = null;
                    }
                    TypeIntrinsics.asMutableMap(concurrentHashMap).remove(string);
                }

                @Override // X.InterfaceC271070Ad4
                public final void LIZIZ(MusicPanel musicPanel, String str, String str2) {
                    String string;
                    downloadCallback.LIZIZ(musicPanel, str, str2);
                    ConcurrentHashMap<String, Boolean> concurrentHashMap = c0prj.LIZ;
                    if (musicPanel != null) {
                        string = Long.valueOf(musicPanel.getMusicId()).toString();
                    } else {
                        string = null;
                    }
                    TypeIntrinsics.asMutableMap(concurrentHashMap).remove(string);
                }
            }, z);
            panel.setProgress(0);
            panel.setState(2);
            c0prk.LIZJ.put(String.valueOf(panel.getMusic().getId()), Long.valueOf(System.currentTimeMillis()));
            boolean zLIZ = KtvUtilsKt.LIZ(panel, true);
            C0PRK.LIZIZ(panel, new C0PDC(DownloadResourceType.MAIN_RESOURCE, true));
            KtvMusicManager.LJ(KtvMusicManager.LIZ, panel, c0prk.LJ, false, new C271050Ad2(zLIZ, !zLIZ, 25), c0prk.LIZIZ, 4);
            if (C668970Q5s.LJIILIIL()) {
                C0PRG.LIZIZ.getClass();
                C0PRG.LJIIL.LJFF("download", new C0PRQ(panel, null));
            } else {
                C0PRG.LIZIZ.getClass();
                C0PRG.LJJIIJ(panel, "download", null);
            }
        }
    }
}
