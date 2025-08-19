package X;

import com.ss.android.ugc.aweme.apibean.miniluna.idl.IPlayable;
import com.ss.android.ugc.aweme.dsp.playerservice.datasource.MDLunaDataSource;
import com.ss.android.ugc.aweme.miniluna.idl.media.NetMediaType;
import com.ss.android.ugc.aweme.music.model.MusicPreviewInfoStruct;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1AmJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2193521AmJ {
    public static final NetMediaType LIZ(MDLunaDataSource mDLunaDataSource) {
        Intrinsics.checkNotNullParameter(mDLunaDataSource, "<this>");
        return mDLunaDataSource.getLunaOriginData().getNetMediaType();
    }

    public static final long LIZIZ(MDLunaDataSource mDLunaDataSource) {
        MusicPreviewInfoStruct previewInfoStruct;
        Long startMs;
        IPlayable lunaOriginData = mDLunaDataSource.getLunaOriginData();
        if (lunaOriginData != null && C2194531Anw.LJIJJ(lunaOriginData) && (previewInfoStruct = mDLunaDataSource.getPreviewInfoStruct()) != null && (startMs = previewInfoStruct.getStartMs()) != null) {
            return startMs.longValue();
        }
        return 0L;
    }
}
