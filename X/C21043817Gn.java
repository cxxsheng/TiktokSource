package X;

import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdk.chatroom.model.interact.LinkReplyResult;
import com.bytedance.android.livesdk.link.model.bridge.IMultiChannelInfoBridge;
import com.bytedance.android.livesdkapi.depend.model.live.linker.MultiChannelInfo;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17Gn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21043817Gn {
    public long LIZ;
    public int LIZIZ;
    public MultiChannelInfo LIZLLL;
    public int LJ;
    public String LJII;
    public String LIZJ = "0";
    public String LJFF = "";
    public String LJI = "";

    /* JADX WARN: Removed duplicated region for block: B:13:0x0018  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x001b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZJ(int r2) {
        /*
            r1 = this;
            r1.LJ = r2
            r0 = 1
            if (r2 == r0) goto L1b
            r0 = 2
            if (r2 == r0) goto L18
            r0 = 101(0x65, float:1.42E-43)
            if (r2 == r0) goto L1b
            r0 = 102(0x66, float:1.43E-43)
            if (r2 == r0) goto L18
            r0 = 0
            java.lang.String r0 = com.bytedance.android.live.link.constants.UserListInviteType.LIZ(r2, r0)
        L15:
            r1.LJFF = r0
            return
        L18:
            java.lang.String r0 = "recommend"
            goto L15
        L1b:
            java.lang.String r0 = "mutual_follow"
            goto L15
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C21043817Gn.LIZJ(int):void");
    }

    public final void LIZIZ(String source) {
        Intrinsics.checkNotNullParameter(source, "source");
        this.LIZ = 0L;
        this.LIZIZ = 0;
        this.LIZJ = "0";
        this.LIZLLL = null;
        LIZJ(0);
        this.LJFF = "";
        this.LJI = "";
        this.LJII = null;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MultiLinkLaunchParameters.Record reset from ");
        sb.append(source);
        ALogger.e("MediaLinkTracer", StringBuilderCache.release(sb));
    }

    public final void LIZ(LinkReplyResult replyResult, C20990416yJ replyParams) {
        String strValueOf;
        Map<Long, String> channelMap;
        Intrinsics.checkNotNullParameter(replyResult, "replyResult");
        Intrinsics.checkNotNullParameter(replyParams, "replyParams");
        String linkMicIdStr = replyResult.getLinkMicIdStr();
        if (linkMicIdStr != null && linkMicIdStr.length() != 0) {
            strValueOf = replyResult.getLinkMicIdStr();
            strValueOf.toString();
        } else {
            strValueOf = String.valueOf(replyResult.getLinkMicId());
        }
        this.LJI = strValueOf;
        this.LJII = replyResult.getRtcExtInfo();
        IMultiChannelInfoBridge multiChannelInfo = replyResult.getMultiChannelInfo();
        if (multiChannelInfo != null) {
            if (multiChannelInfo.getUseMultiChannel() && (channelMap = multiChannelInfo.getChannelMap()) != null && !channelMap.isEmpty()) {
                this.LIZLLL = replyResult.mMultiChannelInfo;
            }
            if (Intrinsics.areEqual(replyParams.LJIIJ, this.LIZJ)) {
                this.LIZJ = "0";
            }
        }
    }
}
