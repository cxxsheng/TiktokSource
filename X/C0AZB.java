package X;

import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkUserBridge;
import com.bytedance.android.livesdkapi.depend.model.live.linker.CPositionModeUtil;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;

/* renamed from: X.0AZB, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0AZB {
    public final int LIZ;
    public int LIZIZ;
    public final boolean LIZJ;
    public final int LIZLLL;
    public int LJ;
    public boolean LJFF;
    public long LJI;
    public long LJII;
    public long LJIIIIZZ;

    public C0AZB() {
        C0AZA c0azaLJIILJJIL = C0Q6W.LJIILJJIL();
        this.LIZ = c0azaLJIILJJIL.LIZJ;
        this.LIZJ = c0azaLJIILJJIL.LJ;
        this.LIZLLL = c0azaLJIILJJIL.LIZLLL;
        this.LJFF = c0azaLJIILJJIL.LJFF;
        this.LJI = System.currentTimeMillis();
        this.LJII = System.currentTimeMillis();
        this.LJIIIIZZ = System.currentTimeMillis();
    }

    public static String LIZIZ(IAnchorLinkUserBridge iAnchorLinkUserBridge) {
        String idString;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AnchorLinkUser{uid=");
        IBaseUser user = iAnchorLinkUserBridge.getUser();
        if (user != null) {
            idString = user.getIdString();
        } else {
            idString = null;
        }
        sb.append(idString);
        sb.append(",linkId=");
        sb.append(iAnchorLinkUserBridge.getLinkMicIdStr());
        sb.append(",linkType=");
        sb.append(iAnchorLinkUserBridge.getLinkType());
        sb.append(",silence=");
        sb.append(iAnchorLinkUserBridge.getSilenceStatus());
        sb.append(",userPos=");
        sb.append(iAnchorLinkUserBridge.getUserPosition());
        sb.append(",mc=");
        sb.append(iAnchorLinkUserBridge.getMcStatus());
        sb.append(",isBg=");
        sb.append(iAnchorLinkUserBridge.isBackground());
        sb.append(", isCPos=");
        sb.append(CPositionModeUtil.isCPositionUser(iAnchorLinkUserBridge));
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public static void LIZ(Map map, String str, long j, C0AZI c0azi) {
        map.put("from", str);
        map.put("current_version", Long.valueOf(j));
        map.put("refresh_info", String.valueOf(c0azi));
    }
}
