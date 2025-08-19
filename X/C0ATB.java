package X;

import com.bytedance.android.live.api.KtExtFunsKt;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.liveinteract.multianchor.model.AnchorLinkUser;
import com.bytedance.android.livesdk.config.LIST_USER_VERSION_CONFIG;
import com.bytedance.android.livesdkapi.depend.model.live.linker.CPositionModeUtil;
import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0ATB, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0ATB {
    public final int LIZ;
    public int LIZIZ;
    public final boolean LIZJ;
    public long LIZLLL;

    public C0ATB() {
        C0AZA value = LIST_USER_VERSION_CONFIG.INSTANCE.getValue();
        this.LIZ = value.LIZJ;
        this.LIZJ = value.LJ;
        this.LIZLLL = System.currentTimeMillis();
    }

    public static String LIZ(AnchorLinkUser anchorLinkUser) {
        Long lValueOf;
        String idString;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AnchorLinkUser{uid=");
        User user = anchorLinkUser.getUser();
        if (user != null && (idString = user.getIdString()) != null) {
            lValueOf = Long.valueOf(KtExtFunsKt.parseLong(idString));
        } else {
            lValueOf = null;
        }
        sb.append(lValueOf);
        sb.append(",linkId=");
        sb.append(anchorLinkUser.getLinkMicIdStr());
        sb.append(",linkType=");
        sb.append(anchorLinkUser.getLinkType());
        sb.append(",silence=");
        sb.append(anchorLinkUser.getSilenceStatus());
        sb.append(",userPos=");
        sb.append(anchorLinkUser.getUserPosition());
        sb.append(",mc=");
        sb.append(anchorLinkUser.mcStatus);
        sb.append(",isBg=");
        sb.append(anchorLinkUser.isBackground);
        sb.append(", isCPos=");
        sb.append(CPositionModeUtil.isCPositionUser(anchorLinkUser));
        sb.append('}');
        return StringBuilderCache.release(sb);
    }
}
