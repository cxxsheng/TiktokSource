package X;

import com.bytedance.android.livesdk.chatroom.model.interact.MultiLiveCoreInfo;
import com.bytedance.android.livesdk.chatroom.model.interact.MultiRtcInfo;
import com.bytedance.android.livesdk.interactivity.medialink.contract.AnchorLinkInitType;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16kn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20906616kn {
    public static final /* synthetic */ int LJIIIIZZ = 0;
    public final AnchorLinkInitType LIZ;
    public final String LIZIZ;
    public final boolean LIZJ;
    public final String LIZLLL;
    public final C20906316kk LJ;
    public final MultiLiveCoreInfo LJFF;
    public final MultiRtcInfo LJI;
    public final long LJII;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MediaAnchorConnectionContext{Type=");
        sb.append(this.LIZ);
        sb.append(", inviteeList=");
        sb.append(this.LIZIZ);
        sb.append(", switchChannel=");
        sb.append(this.LIZJ);
        sb.append(", connectionType=");
        sb.append(this.LIZLLL);
        sb.append(", extra=");
        sb.append(this.LJ);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public C20906616kn(AnchorLinkInitType initType, String inviteeList, String linkConnectionType, C20906316kk extra, int i) {
        initType = (i & 1) != 0 ? AnchorLinkInitType.NONE : initType;
        inviteeList = (i & 4) != 0 ? "" : inviteeList;
        linkConnectionType = (i & 32) != 0 ? "manual_link" : linkConnectionType;
        extra = (i & 64) != 0 ? new C20906316kk(0, 7) : extra;
        Intrinsics.checkNotNullParameter(initType, "initType");
        Intrinsics.checkNotNullParameter(inviteeList, "inviteeList");
        Intrinsics.checkNotNullParameter(linkConnectionType, "linkConnectionType");
        Intrinsics.checkNotNullParameter(extra, "extra");
        this.LIZ = initType;
        this.LIZIZ = inviteeList;
        this.LIZJ = false;
        this.LIZLLL = linkConnectionType;
        this.LJ = extra;
        this.LJFF = null;
        this.LJI = null;
        this.LJII = 0L;
    }
}
