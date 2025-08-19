package X;

import com.bytedance.android.livesdk.log.filter.ILiveChatChannelLogger;
import com.bytedance.common.profilesdk.ProfileManager;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rQD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1592020rQD extends AbstractC1816306xC<ILiveChatChannelLogger> {
    public boolean LIZIZ;

    public C1592020rQD() {
        setData(null);
    }

    @Override // X.AbstractC1816306xC, com.bytedance.android.livesdk.log.filter.ILiveLogFilter
    public final void filter(Map<String, String> map) {
        Intrinsics.checkNotNullParameter(map, "map");
        super.filter(map);
        Map<String, String> map2 = this.LIZ;
        Intrinsics.checkNotNullExpressionValue(map2, "getMap(...)");
        map.putAll(map2);
    }

    @Override // X.AbstractC1816306xC, com.bytedance.android.livesdk.log.filter.ILiveLogFilter
    /* renamed from: LJFF, reason: merged with bridge method [inline-methods] */
    public final void setData(ILiveChatChannelLogger iLiveChatChannelLogger) {
        String str;
        this.LIZ.clear();
        String str2 = ProfileManager.VERSION;
        if (iLiveChatChannelLogger != null) {
            Map<String, String> map = this.LIZ;
            Intrinsics.checkNotNullExpressionValue(map, "getMap(...)");
            map.put("channel_id", String.valueOf(iLiveChatChannelLogger.getLogChannelId()));
            Map<String, String> map2 = this.LIZ;
            Intrinsics.checkNotNullExpressionValue(map2, "getMap(...)");
            map2.put("channel_name", iLiveChatChannelLogger.getLogChannelName());
            Map<String, String> map3 = this.LIZ;
            Intrinsics.checkNotNullExpressionValue(map3, "getMap(...)");
            map3.put("member_number", String.valueOf(iLiveChatChannelLogger.getLogMemberCount()));
            Map<String, String> map4 = this.LIZ;
            Intrinsics.checkNotNullExpressionValue(map4, "getMap(...)");
            if (!iLiveChatChannelLogger.getLogIsChannelOwner()) {
                str = "0";
            } else {
                str = ProfileManager.VERSION;
            }
            map4.put("is_creator", str);
            if (!iLiveChatChannelLogger.getLogIsChannelOwner()) {
                Map<String, String> map5 = this.LIZ;
                Intrinsics.checkNotNullExpressionValue(map5, "getMap(...)");
                map5.put("creator_id", iLiveChatChannelLogger.LJIILLIIL());
                Map<String, String> map6 = this.LIZ;
                Intrinsics.checkNotNullExpressionValue(map6, "getMap(...)");
                map6.put("sec_creator_id", iLiveChatChannelLogger.getLogChannelOwnerSecUid());
            }
        }
        Map<String, String> map7 = this.LIZ;
        Intrinsics.checkNotNullExpressionValue(map7, "getMap(...)");
        if (!this.LIZIZ) {
            str2 = "0";
        }
        map7.put("is_tab_mode", str2);
    }
}
