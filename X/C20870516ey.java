package X;

import com.bytedance.android.live.revenue.model.extension.IRoomLinkExt;
import com.bytedance.android.livesdk.link.model.ILinkerDetail;
import com.bytedance.android.livesdk.link.model.IRoomLinkInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16ey, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20870516ey {
    public final Map<String, Long> LIZ;
    public final IRoomLinkExt LIZIZ;
    public final C20870616ez LIZJ;
    public final C0AWA LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C20870516ey)) {
            return false;
        }
        C20870516ey c20870516ey = (C20870516ey) obj;
        return Intrinsics.areEqual(this.LIZ, c20870516ey.LIZ) && Intrinsics.areEqual(this.LIZIZ, c20870516ey.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c20870516ey.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c20870516ey.LIZLLL);
    }

    public final int hashCode() {
        Map<String, Long> map = this.LIZ;
        int iHashCode = (map == null ? 0 : map.hashCode()) * 31;
        IRoomLinkExt iRoomLinkExt = this.LIZIZ;
        int iHashCode2 = (iHashCode + (iRoomLinkExt == null ? 0 : iRoomLinkExt.hashCode())) * 31;
        C20870616ez c20870616ez = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (c20870616ez == null ? 0 : c20870616ez.hashCode())) * 31;
        C0AWA c0awa = this.LIZLLL;
        return iHashCode3 + (c0awa != null ? c0awa.hashCode() : 0);
    }

    public final String toString() {
        String strLIZ;
        ILinkerDetail linkerDetail;
        StringBuilder sb = new StringBuilder("EnterRoomLinkInfo{");
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("linkMap=");
        sb2.append(this.LIZ);
        sb.append(StringBuilderCache.release(sb2));
        IRoomLinkExt iRoomLinkExt = this.LIZIZ;
        if (iRoomLinkExt != null && (linkerDetail = iRoomLinkExt.getLinkerDetail()) != null) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(",playModes=");
            sb3.append(linkerDetail.getPlayModes());
            sb.append(StringBuilderCache.release(sb3));
        }
        if (this.LIZJ != null) {
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append(',');
            sb4.append(this.LIZJ);
            sb.append(StringBuilderCache.release(sb4));
        } else {
            Map<String, Long> map = this.LIZ;
            if (map != null && map.containsKey(ProfileManager.VERSION)) {
                if (this.LIZIZ != null) {
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append(", ");
                    String strLIZ2 = null;
                    if (this.LIZIZ.getLinkMicInfo() != null) {
                        IRoomLinkInfo linkMicInfo = this.LIZIZ.getLinkMicInfo();
                        if (linkMicInfo != null) {
                            strLIZ = C0PH7.LIZ(linkMicInfo);
                        } else {
                            strLIZ = null;
                        }
                    } else {
                        strLIZ = "link_mic=null";
                    }
                    sb5.append(strLIZ);
                    sb.append(StringBuilderCache.release(sb5));
                    StringBuilder sb6 = StringBuilderCache.get();
                    sb6.append(", ");
                    IRoomLinkExt iRoomLinkExt2 = this.LIZIZ;
                    Intrinsics.checkNotNullParameter(iRoomLinkExt2, "<this>");
                    if (iRoomLinkExt2.getLinkerDetail() != null) {
                        IRoomLinkExt iRoomLinkExt3 = this.LIZIZ;
                        Intrinsics.checkNotNullParameter(iRoomLinkExt3, "<this>");
                        ILinkerDetail linkerDetail2 = iRoomLinkExt3.getLinkerDetail();
                        if (linkerDetail2 != null) {
                            strLIZ2 = C0PH7.LIZ(linkerDetail2);
                        }
                    } else {
                        strLIZ2 = "linker_detail=null";
                    }
                    sb6.append(strLIZ2);
                    sb.append(StringBuilderCache.release(sb6));
                } else {
                    sb.append(", linkRoom is null");
                }
            }
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public C20870516ey(Map<String, Long> map, IRoomLinkExt iRoomLinkExt, C20870616ez c20870616ez, C0AWA c0awa) {
        this.LIZ = map;
        this.LIZIZ = iRoomLinkExt;
        this.LIZJ = c20870616ez;
        this.LIZLLL = c0awa;
    }
}
