package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.miniluna.idl.media.NetMediaType;
import com.ss.android.ugc.aweme.miniluna.idl.media.Track;
import com.ss.android.ugc.aweme.miniluna.idl.media.Video;
import com.ss.android.ugc.aweme.miniluna.share.ShareItemType;
import com.ss.android.ugc.aweme.miniluna.share.sync.ShareCountService;

/* renamed from: X.1AnD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2194081AnD {
    public static ShareCountService LIZ(Object obj) {
        if (!(obj instanceof Track) && obj != ShareItemType.Track && obj != NetMediaType.TRACK) {
            NetMediaType netMediaType = NetMediaType.UGC_VIDEO;
            if (obj != netMediaType && obj != ShareItemType.UgcVideo) {
                if (obj != NetMediaType.MV && obj != ShareItemType.Video) {
                    if (obj instanceof Video) {
                        if (((Video) obj).getType() == netMediaType) {
                            return (ShareCountService) C2194111AnG.LIZ.LIZ(C2194071AnC.class);
                        }
                        return (ShareCountService) C2194111AnG.LIZ.LIZ(C2194101AnF.class);
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("You are trying to get a unknown service thought #getShareCountService. Key is ");
                    sb.append(obj);
                    EnsureManager.ensureNotReachHere(StringBuilderCache.release(sb));
                    return null;
                }
                return (ShareCountService) C2194111AnG.LIZ.LIZ(C2194101AnF.class);
            }
            return (ShareCountService) C2194111AnG.LIZ.LIZ(C2194071AnC.class);
        }
        return (ShareCountService) C2194111AnG.LIZ.LIZ(C2194061AnB.class);
    }
}
