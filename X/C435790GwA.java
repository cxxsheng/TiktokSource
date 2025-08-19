package X;

import android.content.Context;
import com.bytedance.android.livesdk.player.LivePlayerService;
import com.bytedance.android.livesdk.player.utils.PlayerNetworkUtils;
import com.bytedance.android.livesdkapi.host.ILivePlayerHostService;
import com.ss.videoarch.live.ILiveIOSettingBundle;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GwA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C435790GwA implements ILiveIOSettingBundle {
    @Override // com.ss.videoarch.live.ILiveIOSettingBundle
    public final <T> T getSettingsValueForKey(String str, T defaultValue) {
        T t2;
        ILivePlayerHostService iLivePlayerHostServiceHostService;
        Context context;
        Intrinsics.checkNotNullParameter(defaultValue, "defaultValue");
        if (Intrinsics.areEqual(str, "network_type") && (iLivePlayerHostServiceHostService = LivePlayerService.INSTANCE.hostService()) != null && (context = iLivePlayerHostServiceHostService.context()) != null) {
            T t3 = (T) PlayerNetworkUtils.LIZIZ(context);
            if (t3 != null) {
                return t3;
            }
            return defaultValue;
        }
        ILivePlayerHostService iLivePlayerHostServiceHostService2 = LivePlayerService.INSTANCE.hostService();
        if (iLivePlayerHostServiceHostService2 != null && (t2 = (T) iLivePlayerHostServiceHostService2.getSettingsValueForKey(str, defaultValue)) != null) {
            return t2;
        }
        return defaultValue;
    }
}
