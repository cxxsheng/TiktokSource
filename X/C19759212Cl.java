package X;

import com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive;
import com.ss.android.ugc.aweme.plugin.xground.player.api.IResolutionInfo;

/* renamed from: X.12Cl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19759212Cl implements IXPlayApiForLive.IResolutionInfo {
    public final /* synthetic */ IResolutionInfo LIZ;

    public final int LIZ() {
        return this.LIZ.getFrameRate();
    }

    @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive.IResolutionInfo
    public final long getBitRate() {
        return this.LIZ.getBitRate();
    }

    @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive.IResolutionInfo
    public final String getId() {
        return this.LIZ.getId();
    }

    @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive.IResolutionInfo
    public final String getName() {
        return this.LIZ.getName();
    }

    public C19759212Cl(IResolutionInfo iResolutionInfo) {
        this.LIZ = iResolutionInfo;
    }
}
