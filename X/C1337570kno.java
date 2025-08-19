package X;

import android.os.Bundle;
import com.ss.android.ugc.aweme.music.pagedata.MusicDetailFragmentData;

/* renamed from: X.0kno, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1337570kno implements InterfaceC1332450kfY<MusicDetailFragmentData> {
    @Override // X.InterfaceC1332450kfY
    public final /* bridge */ /* synthetic */ MusicDetailFragmentData LIZ(Bundle bundle) {
        return LIZIZ(bundle);
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.ss.android.ugc.aweme.music.pagedata.MusicDetailFragmentData LIZIZ(android.os.Bundle r4) {
        /*
            com.ss.android.ugc.aweme.music.pagedata.MusicDetailFragmentData r3 = new com.ss.android.ugc.aweme.music.pagedata.MusicDetailFragmentData
            r0 = 0
            r2 = 1
            r3.<init>(r0)
            r3.bindData(r4)
            com.ss.android.ugc.aweme.music.service.IMusicExperimentService r0 = com.ss.android.ugc.aweme.music.service.MusicExperimentService.LIZJ()
            boolean r0 = r0.LIZIZ()
            if (r0 != 0) goto L22
            java.lang.String r1 = r3.getMusicUnavailableReason()
            if (r1 == 0) goto L27
            java.lang.String r0 = "enable"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 != 0) goto L27
        L22:
            r2 = 0
        L23:
            r3.setMultiDetail$follow_shot_api_release(r2)
            return r3
        L27:
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r3.getAweme()
            if (r0 == 0) goto L32
            com.ss.android.ugc.aweme.music.model.Music r0 = r0.keyClip
            if (r0 == 0) goto L32
            goto L23
        L32:
            int r0 = r3.getSupportMultiMusic()
            if (r0 != r2) goto L22
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.ab.MusicMultiDetailNoAwemeEnable.LIZ
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r2 = r0.booleanValue()
            goto L23
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1337570kno.LIZIZ(android.os.Bundle):com.ss.android.ugc.aweme.music.pagedata.MusicDetailFragmentData");
    }
}
