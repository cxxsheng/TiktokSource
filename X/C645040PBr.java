package X;

import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.liveinteract.plantform.spatial.SpatialAudioStrategyManager;
import com.bytedance.android.live.liveinteract.utils.CheckLinkIdUtils;
import com.bytedance.android.livelinksdk.model.Config;
import com.bytedance.android.livesdk.model.SpatialPosition;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.HashMap;
import java.util.Map;

/* renamed from: X.0PBr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C645040PBr implements InterfaceC641520OzD {
    public Config LIZJ;
    public final InterfaceC645050PBs LIZLLL;
    public final CheckLinkIdUtils LJ = new CheckLinkIdUtils();
    public final Map<String, Integer> LJFF = new HashMap();
    public final String LIZ = C0C58.LJIIL().LJFF;
    public final long LIZIZ = C0C58.LJIIL().getChannelId();

    public C645040PBr(InterfaceC645050PBs interfaceC645050PBs, C0C8C c0c8c) {
        this.LIZLLL = interfaceC645050PBs;
        C0PB6.LIZ("video talk mixer init", null, c0c8c);
    }

    @Override // X.InterfaceC641520OzD
    public final boolean LIZ(C641810Ozg c641810Ozg, C641880Ozn c641880Ozn) {
        if (!C0PP1.LJ(this.LIZLLL.LJLLILLLL())) {
            return false;
        }
        C314360CDv c314360CDv = SpatialAudioStrategyManager.LIZIZ;
        SpatialPosition spatialPositionLIZ = c314360CDv.LIZ().LIZ(this.LIZLLL.LJLLILLLL());
        c641810Ozg.LIZ = spatialPositionLIZ.getX();
        c641810Ozg.LIZIZ = spatialPositionLIZ.getY();
        c641810Ozg.LIZJ = spatialPositionLIZ.getZ();
        C641880Ozn c641880OznLIZIZ = c314360CDv.LIZ().LIZIZ(this.LIZLLL.LJLLILLLL());
        c641880Ozn.LIZ = c641880OznLIZIZ.LIZ;
        c641880Ozn.LIZIZ = c641880OznLIZIZ.LIZIZ;
        c641880Ozn.LIZJ = c641880OznLIZIZ.LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SpatialStrategyId : ");
        sb.append(this.LIZLLL.LJLLILLLL());
        sb.append(" listenerPos :");
        sb.append(spatialPositionLIZ.toString());
        ALogger.d("SpatialAudio_VideoTalkRoomStreamMixer", StringBuilderCache.release(sb));
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x01ed  */
    @Override // X.InterfaceC641520OzD
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String LIZIZ(int r23, int r24, java.util.List<X.C641740OzZ> r25) {
        /*
            Method dump skipped, instructions count: 570
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C645040PBr.LIZIZ(int, int, java.util.List):java.lang.String");
    }
}
