package com.bytedance.android.live.broadcast.floatview;

import X.C07RH;
import X.C1408400me3;
import X.C1457660nvV;
import X.C1457720nvb;
import X.C1621630sBy;
import X.C963100b3p;
import X.InterfaceC1162204Zt;
import X.InterfaceC1450060njF;
import android.app.Notification;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import androidx.core.app.NotificationManagerCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.live.broadcast.floatview.datacontext.BroadcastFloatContext;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.foundation.IMiddlewareHostApp;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.floatwindow.LiveFloatWindow;
import com.bytedance.android.livesdk.floatwindow.LiveFloatWindowManager;
import com.bytedance.android.livesdk.floatwindow.PermissionUtil;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS328S0000000_30;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class BroadcastVideoFloatWindowManager implements InterfaceC1450060njF {
    public static final Lazy<BroadcastVideoFloatWindowManager> LIZLLL = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) AFLambdaS328S0000000_30.get$arr$(134));
    public NotificationManagerCompat LIZ;
    public NotificationManager LIZIZ;
    public Notification LIZJ;

    /* loaded from: classes8.dex */
    public static final class Companion {

        /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
        /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
        /* loaded from: classes25.dex */
        public static final class BroadcastAudioFloatViewConfig {
            public static final /* synthetic */ EnumEntries $ENTRIES;
            public static final /* synthetic */ BroadcastAudioFloatViewConfig[] $VALUES;
            public static final BroadcastAudioFloatViewConfig TAG_BROADCAST_VIDEO_FLOAT_VIEW;
            public final int height;
            public final int width;
            public final int x;
            public final String tag = "broadcast_video_v_float_view";
            public final int y = 0;
            public final int moveType = 3;
            public final boolean showEnter = true;

            public static EnumEntries<BroadcastAudioFloatViewConfig> getEntries() {
                return $ENTRIES;
            }

            public final int getHeight() {
                return this.height;
            }

            public final int getMoveType() {
                return this.moveType;
            }

            public final boolean getShowEnter() {
                return this.showEnter;
            }

            public final String getTag() {
                return this.tag;
            }

            public final int getWidth() {
                return this.width;
            }

            public final int getX() {
                return this.x;
            }

            public final int getY() {
                return this.y;
            }

            public static BroadcastAudioFloatViewConfig[] values() {
                return (BroadcastAudioFloatViewConfig[]) $VALUES.clone();
            }

            static {
                BroadcastAudioFloatViewConfig broadcastAudioFloatViewConfig = new BroadcastAudioFloatViewConfig(C1621630sBy.LJJI() - C1621630sBy.LIZJ(137.0f), C1621630sBy.LIZJ(125.0f), C1621630sBy.LIZJ(230.0f));
                TAG_BROADCAST_VIDEO_FLOAT_VIEW = broadcastAudioFloatViewConfig;
                BroadcastAudioFloatViewConfig[] broadcastAudioFloatViewConfigArr = {broadcastAudioFloatViewConfig};
                $VALUES = broadcastAudioFloatViewConfigArr;
                $ENTRIES = EnumEntriesKt.enumEntries(broadcastAudioFloatViewConfigArr);
            }

            public static BroadcastAudioFloatViewConfig valueOf(String str) {
                return (BroadcastAudioFloatViewConfig) Enum.valueOf(BroadcastAudioFloatViewConfig.class, str);
            }

            public BroadcastAudioFloatViewConfig(int i, int i2, int i3) {
                this.x = i;
                this.width = i2;
                this.height = i3;
            }
        }

        public static BroadcastVideoFloatWindowManager LIZ() {
            return BroadcastVideoFloatWindowManager.LIZLLL.getValue();
        }
    }

    @Override // X.InterfaceC1450060njF
    public final boolean LIZ() {
        return PermissionUtil.hasOverlayPermission(C1621630sBy.LJI());
    }

    @Override // X.InterfaceC1450060njF
    public final int LIZJ() {
        InterfaceC1162204Zt<Integer> interfaceC1162204ZtDl1;
        BroadcastFloatContext broadcastFloatContextLIZ = C1457720nvb.LIZ();
        if (broadcastFloatContextLIZ != null && (interfaceC1162204ZtDl1 = broadcastFloatContextLIZ.dl1()) != null) {
            return interfaceC1162204ZtDl1.getValue().intValue();
        }
        return 0;
    }

    @Override // X.InterfaceC1450060njF
    public final long LIZLLL() {
        InterfaceC1162204Zt<Long> interfaceC1162204ZtZk1;
        BroadcastFloatContext broadcastFloatContextLIZ = C1457720nvb.LIZ();
        if (broadcastFloatContextLIZ != null && (interfaceC1162204ZtZk1 = broadcastFloatContextLIZ.Zk1()) != null) {
            return interfaceC1162204ZtZk1.getValue().longValue();
        }
        return 0L;
    }

    public final boolean LJII() {
        LiveFloatWindow liveFloatWindowLJI = LJI(Companion.BroadcastAudioFloatViewConfig.TAG_BROADCAST_VIDEO_FLOAT_VIEW);
        if (liveFloatWindowLJI != null && liveFloatWindowLJI.isShowing() && liveFloatWindowLJI.getView().isAttachedToWindow()) {
            return true;
        }
        return false;
    }

    public static LiveFloatWindow LJI(Companion.BroadcastAudioFloatViewConfig broadcastAudioFloatViewConfig) {
        return (LiveFloatWindow) LiveFloatWindowManager.get(broadcastAudioFloatViewConfig.getTag());
    }

    @Override // X.InterfaceC1450060njF
    public final void LJ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        PermissionUtil.jumpOverlayPermissionPage(context);
    }

    public final PendingIntent LJFF(Context context) {
        Intent intent = new Intent(context, (Class<?>) ((IMiddlewareHostApp) ServiceManager.LJIIJ(IMiddlewareHostApp.class)).getHostActivity(5));
        intent.addFlags(536870912);
        if (C1408400me3.LIZ.getValue().booleanValue()) {
            intent.addFlags(67108864);
        }
        if (Build.VERSION.SDK_INT >= 31) {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PendingIntentLancet_getActivity(context, 0, intent, 67108864);
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PendingIntentLancet_getActivity(context, 0, intent, 0);
    }

    @Override // X.InterfaceC1450060njF
    public final boolean LIZIZ(IRoom iRoom) {
        LiveMode streamType;
        if (iRoom != null) {
            C1457660nvV c1457660nvV = new SSettingKey<C963100b3p>() { // from class: X.0nvV
                {
                    new C963100b3p();
                    new C963100b3p();
                }
            };
            if ((!c1457660nvV.getValue().LIZ() && iRoom.isPaidRoom()) || !c1457660nvV.getValue().LIZIZ().contains(Long.valueOf(iRoom.getLayoutExt())) || !PermissionUtil.hasOverlayPermission(C1621630sBy.LJI()) || !C07RH.LIZ.getValue().booleanValue() || !LivePluginProperties.LIVE_BROADCAST_VIDEO_WINDOW_CLICK.LIZ().booleanValue()) {
                return false;
            }
            if (iRoom != null) {
                streamType = iRoom.getStreamType();
            } else {
                streamType = null;
            }
            if (streamType == LiveMode.VIDEO) {
                return true;
            }
            return false;
        }
        return false;
    }
}
