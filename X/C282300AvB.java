package X;

import android.app.Activity;
import android.os.Bundle;
import android.text.TextUtils;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.room.IRoomService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IHostFeed;
import com.bytedance.android.livehostapi.foundation.IHostApp;
import com.bytedance.android.livehostapi.foundation.depend.SwitchAccountSource;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdk.utils.IsNotNullOrEmptyKt;
import com.bytedance.android.livesdk.utils.LiveRoomEventParamUtils;
import com.bytedance.android.livesdkapi.depend.live.ILiveRoomService;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.feed.ArgumentsBuilder;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.disposables.CompositeDisposable;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AvB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C282300AvB {
    public static final long LIZ;
    public static final C282310AvC LIZIZ;

    static {
        long j;
        if (C1641000shD.LIZ()) {
            j = 1;
        } else {
            j = -1;
        }
        LIZ = j;
        LIZIZ = new SSettingKey<C282310AvC>() { // from class: X.0AvD
            {
                new C282310AvC();
                new C282310AvC();
            }
        }.getValue();
        new CompositeDisposable();
    }

    public static boolean LIZ(int i) {
        C282310AvC c282310AvC = LIZIZ;
        if (c282310AvC.LIZ()) {
            if (i < c282310AvC.LIZIZ()) {
                Boolean boolLIZ = LivePluginProperties.LJJIIJZLJL.LIZ();
                Intrinsics.checkNotNullExpressionValue(boolLIZ, "getValue(...)");
                if (boolLIZ.booleanValue()) {
                    return true;
                }
                return false;
            }
            return true;
        }
        return false;
    }

    public static void LIZIZ(SwitchAccountSource source) {
        final Room currentRoomFromRoomContext;
        Intrinsics.checkNotNullParameter(source, "source");
        IHostApp iHostApp = (IHostApp) ServiceManager.getService(IHostApp.class);
        if (iHostApp == null) {
            return;
        }
        Class liveActivityClass = iHostApp.getLiveActivityClass();
        Activity topActivity = iHostApp.getTopActivity();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("show switch account page, liveActivity=");
        sb.append(liveActivityClass);
        sb.append(", topActivity=");
        sb.append(topActivity);
        ALogger.i("LiveSwitchAccountHelper", StringBuilderCache.release(sb));
        final boolean zEquals = TextUtils.equals(liveActivityClass.getName(), topActivity.getClass().getName());
        ArrayList arrayList = new ArrayList();
        ILiveRoomService iLiveRoomService = (ILiveRoomService) ServiceManager.getService(IRoomService.class);
        if (iLiveRoomService != null && (currentRoomFromRoomContext = iLiveRoomService.getCurrentRoomFromRoomContext()) != null) {
            iHostApp.showSwitchAccount(topActivity, source, arrayList, new C0VSU() { // from class: X.0AvA
                @Override // X.C0VSU
                public final void onSuccess() {
                    String str;
                    C282310AvC c282310AvC = C282300AvB.LIZIZ;
                    PluginProperty<Boolean> pluginProperty = LivePluginProperties.LJJIIJZLJL;
                    Boolean bool = Boolean.TRUE;
                    pluginProperty.getClass();
                    C289910BHu.LJ(pluginProperty, bool);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("switch account success, isLivePlayActivity=");
                    sb2.append(zEquals);
                    ALogger.i("LiveSwitchAccountHelper", StringBuilderCache.release(sb2));
                    Room room = currentRoomFromRoomContext;
                    String strLIZ = LiveRoomEventParamUtils.LIZ("enter_from_merge");
                    String str2 = "";
                    if (strLIZ == null) {
                        strLIZ = "";
                    }
                    String strLIZ2 = LiveRoomEventParamUtils.LIZ("enter_method");
                    if (strLIZ2 != null) {
                        str2 = strLIZ2;
                    }
                    Bundle bundleLIZJ = ArgumentsBuilder.LIZJ(room);
                    bundleLIZJ.putBoolean("live_reenter_room", true);
                    Object obj = ((IHostFeed) ServiceManager.LJIIJ(IHostFeed.class)).getFeedTab(C282300AvB.LIZ).get("feed_url");
                    if (obj instanceof String) {
                        str = (String) obj;
                    } else {
                        str = null;
                    }
                    bundleLIZJ.putString("live.intent.extra.FEED_URL", str);
                    bundleLIZJ.putBoolean("live.intent.extra.FROM_NEW_STYLE", true);
                    Bundle bundle = new Bundle();
                    bundle.putString("enter_from_merge", strLIZ);
                    bundle.putString("enter_method", str2);
                    bundleLIZJ.putBundle("live.intent.extra.ENTER_LIVE_EXTRA", bundle);
                    C282310AvC c282310AvC2 = C282300AvB.LIZIZ;
                    if (IsNotNullOrEmptyKt.isNotNullOrEmpty(c282310AvC2.LIZJ())) {
                        bundleLIZJ.putString("extra_live_enter_room_handle_schema", c282310AvC2.LIZJ());
                    }
                    ((IHostAction) ServiceManager.LJIIJ(IHostAction.class)).startLive(C1621630sBy.LJI(), room.getRoomId(), bundleLIZJ);
                }
            });
        }
    }
}
