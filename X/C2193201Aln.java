package X;

import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.apibean.miniluna.idl.IPlayable;
import com.ss.android.ugc.aweme.dsp.playerservice.datasource.MDLunaDataSource;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.musicdsp.MDAweme;
import com.ss.android.ugc.aweme.musicdsp.MDMediaStruct;
import com.ss.android.ugc.aweme.musicdsp.MDMusic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Aln, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2193201Aln {
    public static final String LIZ(C2194581Ao1 c2194581Ao1) {
        MDLunaDataSource mDLunaDataSource;
        IPlayable lunaOriginData;
        Intrinsics.checkNotNullParameter(c2194581Ao1, "<this>");
        if (!(c2194581Ao1 instanceof MDLunaDataSource) || (mDLunaDataSource = (MDLunaDataSource) c2194581Ao1) == null || (lunaOriginData = mDLunaDataSource.getLunaOriginData()) == null) {
            return null;
        }
        return lunaOriginData.getOriginalID();
    }

    public static final String LIZJ(C2194521Anv c2194521Anv) {
        MDLunaDataSource mDLunaDataSource;
        IPlayable lunaOriginData;
        Intrinsics.checkNotNullParameter(c2194521Anv, "<this>");
        if (!(c2194521Anv instanceof MDLunaDataSource) || (mDLunaDataSource = (MDLunaDataSource) c2194521Anv) == null || (lunaOriginData = mDLunaDataSource.getLunaOriginData()) == null) {
            return null;
        }
        return lunaOriginData.getPlayableId();
    }

    public static final String LIZIZ(MDMediaStruct mDMediaStruct) {
        Music music;
        String mid;
        Intrinsics.checkNotNullParameter(mDMediaStruct, "<this>");
        MDAweme aweme = mDMediaStruct.getAweme();
        if (aweme == null || (music = aweme.getMusic()) == null || (mid = music.getMid()) == null) {
            MDMusic music2 = mDMediaStruct.getMusic();
            if (music2 == null) {
                return null;
            }
            return music2.getMid();
        }
        return mid;
    }

    public static final String LIZLLL(C2194521Anv c2194521Anv) {
        String sourceQueue;
        Intrinsics.checkNotNullParameter(c2194521Anv, "<this>");
        if (c2194521Anv instanceof MDLunaDataSource) {
            String sourceQueue2 = ((MDLunaDataSource) c2194521Anv).getLunaOriginData().getSourceQueue();
            if (sourceQueue2 == null) {
                EnsureManager.ensureNotReachHere("Src is luna, but luna src is null");
            } else {
                return sourceQueue2;
            }
        } else {
            MDMediaStruct mDMediaStruct = c2194521Anv.LIZ;
            if (mDMediaStruct != null && (sourceQueue = mDMediaStruct.getSourceQueue()) != null) {
                return sourceQueue;
            }
            if (c2194521Anv.getReallyPlayable()) {
                EnsureManager.ensureNotReachHere("Src is Dsp, but Dsp original src is null");
                return null;
            }
        }
        return null;
    }
}
