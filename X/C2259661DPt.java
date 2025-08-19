package X;

import com.ss.android.ugc.aweme.shortvideo.model.MusicWaveBean;
import com.ss.android.ugc.music_legacy.DownloadException;
import com.ss.android.ugc.musicprovider.dependencies.IMusicExternalServiceKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1DPt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2259661DPt implements InterfaceC20148213ll {
    public static final /* synthetic */ int LJI = 0;
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final InterfaceC20148213ll LIZLLL;
    public final String LJ;
    public long LJFF;

    @Override // X.InterfaceC20148213ll
    public final void onStart() {
        this.LJFF = System.currentTimeMillis();
        InterfaceC20148213ll interfaceC20148213ll = this.LIZLLL;
        if (interfaceC20148213ll != null) {
            interfaceC20148213ll.onStart();
        }
    }

    @Override // X.InterfaceC20148213ll
    public final void onCancel() {
        long jCurrentTimeMillis = System.currentTimeMillis() - this.LJFF;
        InterfaceC20148213ll interfaceC20148213ll = this.LIZLLL;
        if (interfaceC20148213ll != null) {
            interfaceC20148213ll.onCancel();
        }
        C1DQS c1dqsLJIIJ = IMusicExternalServiceKt.LIZ().LJIIJ();
        C1AI2 c1ai2 = new C1AI2();
        c1ai2.LJ("resource_type", "music");
        c1ai2.LIZIZ(jCurrentTimeMillis, "duration");
        c1ai2.LIZ(2, "status");
        c1ai2.LJ("resource_id", this.LIZ);
        c1ai2.LJ("error_domain", this.LIZJ);
        String str = this.LJ;
        if (str == null) {
            str = "";
        }
        c1ai2.LJ("enter_from", str);
        c1dqsLJIIJ.onEventV3("tool_performance_resource_download", c1ai2.LIZ);
    }

    @Override // X.InterfaceC20148213ll
    public final void onProgress(int i) {
        InterfaceC20148213ll interfaceC20148213ll = this.LIZLLL;
        if (interfaceC20148213ll != null) {
            interfaceC20148213ll.onProgress(i);
        }
    }

    @Override // X.InterfaceC20148213ll
    public final void LIZIZ(DownloadException error) {
        Intrinsics.checkNotNullParameter(error, "error");
        long jCurrentTimeMillis = System.currentTimeMillis() - this.LJFF;
        InterfaceC20148213ll interfaceC20148213ll = this.LIZLLL;
        if (interfaceC20148213ll != null) {
            interfaceC20148213ll.LIZIZ(error);
        }
        C1DQS c1dqsLJIIJ = IMusicExternalServiceKt.LIZ().LJIIJ();
        C1AI2 c1ai2 = new C1AI2();
        c1ai2.LJ("resource_type", "music");
        c1ai2.LIZIZ(jCurrentTimeMillis, "duration");
        c1ai2.LIZ(1, "status");
        c1ai2.LJ("resource_id", this.LIZ);
        c1ai2.LJ("error_domain", this.LIZJ);
        c1ai2.LIZ(error.getErrorCode(), "error_code");
        String str = this.LJ;
        if (str == null) {
            str = "";
        }
        c1ai2.LJ("enter_from", str);
        c1dqsLJIIJ.onEventV3("tool_performance_resource_download", c1ai2.LIZ);
        C1DQS c1dqsLJIIJ2 = IMusicExternalServiceKt.LIZ().LJIIJ();
        C20306014Qt c20306014Qt = new C20306014Qt();
        c20306014Qt.LIZ.put("duration", Long.valueOf(jCurrentTimeMillis));
        c20306014Qt.LIZ.put("music_id", this.LIZ);
        c20306014Qt.LIZ.put("url", this.LIZIZ);
        c20306014Qt.LIZ.put("error_code", Integer.valueOf(error.getErrorCode()));
        c1dqsLJIIJ2.monitorStatusRate("aweme_resource_music_download", 1, c20306014Qt.LIZ());
    }

    @Override // X.InterfaceC20148213ll
    public final void LIZ(String musicFile, MusicWaveBean musicWaveBean) {
        Intrinsics.checkNotNullParameter(musicFile, "musicFile");
        long jCurrentTimeMillis = System.currentTimeMillis() - this.LJFF;
        InterfaceC20148213ll interfaceC20148213ll = this.LIZLLL;
        if (interfaceC20148213ll != null) {
            interfaceC20148213ll.LIZ(musicFile, musicWaveBean);
        }
        C1DQS c1dqsLJIIJ = IMusicExternalServiceKt.LIZ().LJIIJ();
        C1AI2 c1ai2 = new C1AI2();
        c1ai2.LJ("resource_type", "music");
        c1ai2.LIZIZ(jCurrentTimeMillis, "duration");
        c1ai2.LIZ(0, "status");
        c1ai2.LJ("resource_id", this.LIZ);
        String str = this.LJ;
        if (str == null) {
            str = "";
        }
        c1ai2.LJ("enter_from", str);
        c1dqsLJIIJ.onEventV3("tool_performance_resource_download", c1ai2.LIZ);
        C1DQS c1dqsLJIIJ2 = IMusicExternalServiceKt.LIZ().LJIIJ();
        C20306014Qt c20306014Qt = new C20306014Qt();
        c20306014Qt.LIZ.put("duration", Long.valueOf(jCurrentTimeMillis));
        c20306014Qt.LIZ.put("music_id", this.LIZ);
        c20306014Qt.LIZ.put("url", this.LIZIZ);
        c1dqsLJIIJ2.monitorStatusRate("aweme_resource_music_download", 0, c20306014Qt.LIZ());
    }

    public C2259661DPt(String str, String str2, String str3, InterfaceC20148213ll interfaceC20148213ll, String str4) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = interfaceC20148213ll;
        this.LJ = str4;
    }
}
