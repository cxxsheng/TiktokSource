package X;

import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import kotlin.jvm.internal.ALambdaS0S2020100_16;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Rjq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C708430Rjq extends AbstractC708340Rjh {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C708430Rjq(C708410Rjo data) {
        super(data);
        Intrinsics.checkNotNullParameter(data, "data");
    }

    /* JADX WARN: Removed duplicated region for block: B:58:0x0117  */
    @Override // X.InterfaceC708230RjW
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(final java.lang.Object r18) {
        /*
            Method dump skipped, instructions count: 399
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C708430Rjq.LIZ(java.lang.Object):void");
    }

    public static void LIZIZ(long j, String musicId, String url, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(musicId, "musicId");
        Intrinsics.checkNotNullParameter(url, "url");
        CreativeMonitorExperiment.LJII("music_panel_download_music_edit_page", new ALambdaS0S2020100_16(musicId, url, z, j, z2, 3));
    }

    public static void LIZJ(long j, String musicId, String url, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(musicId, "musicId");
        Intrinsics.checkNotNullParameter(url, "url");
        if (z) {
            LIZIZ(System.currentTimeMillis() - j, musicId, url, z2, false);
        } else {
            CreativeMonitorExperiment.LJII("music_panel_download_music_edit_page_stream", new ALambdaS0S2020100_16(musicId, url, z2, System.currentTimeMillis() - j, false, 4));
        }
    }
}
