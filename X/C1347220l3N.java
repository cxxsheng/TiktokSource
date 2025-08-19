package X;

import com.ss.android.ugc.musicprovider.dependencies.IMusicExternalServiceKt;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0l3N, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1347220l3N {
    public final String LIZ;
    public final String LIZIZ;

    public final void LIZ() {
        C1DQS c1dqsLJIIJ = IMusicExternalServiceKt.LIZ().LJIIJ();
        HashMap map = new HashMap();
        map.put("enter_from", this.LIZIZ);
        map.put("music_id", this.LIZ);
        c1dqsLJIIJ.onEventV3("download_music", map);
    }

    public C1347220l3N(String mMusicId) {
        Intrinsics.checkNotNullParameter(mMusicId, "mMusicId");
        this.LIZ = mMusicId;
        this.LIZIZ = "draft_page";
    }
}
