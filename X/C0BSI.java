package X;

import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.liveinteract.linkpanel.fragment.SettingLynxContainerFragment;
import com.bytedance.android.livesdk.utils.IsNotNullOrEmptyKt;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0BSI, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0BSI {
    @JvmStatic
    public static SettingLynxContainerFragment LIZ(C0BUS c0bus, DataCenter dataCenter, IRoom room, C1627510sLS c1627510sLS, String str, int i, boolean z) {
        Intrinsics.checkNotNullParameter(room, "room");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SettingLynxContainerFragment newInstance call title=");
        sb.append((String) null);
        sb.append(" urlFromInit.isNotNullOrEmpty=");
        sb.append(IsNotNullOrEmptyKt.isNotNullOrEmpty(null));
        ALogger.i("SettingLynxContainerFragment", StringBuilderCache.release(sb));
        C293120BUd.LIZ("setting_panel");
        System.currentTimeMillis();
        SettingLynxContainerFragment settingLynxContainerFragment = new SettingLynxContainerFragment();
        settingLynxContainerFragment.n = dataCenter;
        settingLynxContainerFragment.c = c0bus;
        settingLynxContainerFragment.h = room;
        settingLynxContainerFragment.j = c1627510sLS;
        settingLynxContainerFragment.o = i;
        settingLynxContainerFragment.f5893m = z;
        settingLynxContainerFragment.k = "";
        settingLynxContainerFragment.l = "";
        if (str != null) {
            C0BSN.LIZIZ = str;
            return settingLynxContainerFragment;
        }
        C0BSN.LIZIZ = "link_setting_click";
        return settingLynxContainerFragment;
    }
}
