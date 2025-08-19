package X;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.media.projection.MediaProjectionManager;
import android.os.Build;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.live.broadcast.bgbroadcast.game.mirror.BgBrowseMirrorFragment;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0BlA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C301570BlA implements InterfaceC2213791Bdu {
    public final /* synthetic */ BgBrowseMirrorFragment LIZ;

    public static Intent LJIIIIZZ(MediaProjectionManager mediaProjectionManager) {
        if (HeliosOptimize.shouldSkip(102100, mediaProjectionManager)) {
            return mediaProjectionManager.createScreenCaptureIntent();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(102100, mediaProjectionManager, objArr)) {
            return mediaProjectionManager.createScreenCaptureIntent();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()Landroid/content/Intent;");
        extraInfo.setHashTokenValue(382769744);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(102100, "android/media/projection/MediaProjectionManager", "createScreenCaptureIntent", mediaProjectionManager, objArr, "android.content.Intent", extraInfo);
        return resultPreInvoke.isIntercept() ? (Intent) resultPreInvoke.getReturnValue() : mediaProjectionManager.createScreenCaptureIntent();
    }

    @Override // X.InterfaceC2213791Bdu
    public final boolean LIZLLL() {
        return true;
    }

    @Override // X.InterfaceC2213791Bdu
    public final void LJI(Intent targetIntent) {
        Intrinsics.checkNotNullParameter(targetIntent, "targetIntent");
    }

    @Override // X.InterfaceC2213791Bdu
    public final Boolean LJFF() {
        return Boolean.TRUE;
    }

    @Override // X.InterfaceC2213791Bdu
    public final void LIZIZ() {
        ToastUtil.centerToast("请先开启麦克风权限");
        FragmentActivity activity = this.LIZ.getActivity();
        if (activity != null) {
            activity.finish();
        }
    }

    @Override // X.InterfaceC2213791Bdu
    public final boolean LJII() {
        BgBrowseMirrorFragment bgBrowseMirrorFragment = this.LIZ;
        Context context = bgBrowseMirrorFragment.getContext();
        if (context == null) {
            return true;
        }
        return C197309121o.LIZIZ(context, bgBrowseMirrorFragment.j);
    }

    public C301570BlA(BgBrowseMirrorFragment bgBrowseMirrorFragment) {
        this.LIZ = bgBrowseMirrorFragment;
    }

    @Override // X.InterfaceC2213791Bdu
    public final void LIZJ(final int i) {
        if (LJII()) {
            LIZ(i, "com.bytedance.android.livesdk.bytecast.WireCastService");
            return;
        }
        FragmentActivity activity = this.LIZ.getActivity();
        SettingKey<Boolean> settingKey = C0WW3.LIZ;
        new C21244117y8(activity).LIZ(new InterfaceC1774330wAG() { // from class: X.0BlB
            public final /* synthetic */ String LIZJ = "com.bytedance.android.livesdk.bytecast.WireCastService";

            @Override // X.InterfaceC1774330wAG
            public final void LIZ(String... permissions) {
                Intrinsics.checkNotNullParameter(permissions, "permissions");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("permission denied: ");
                sb.append(permissions);
                ALogger.i("LiveBgMirrorActivity", StringBuilderCache.release(sb));
            }

            @Override // X.InterfaceC1774330wAG
            public final void LIZJ(String... permissions) {
                Intrinsics.checkNotNullParameter(permissions, "permissions");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("permission granted: ");
                sb.append(permissions);
                ALogger.i("LiveBgMirrorActivity", StringBuilderCache.release(sb));
                this.LIZ.LIZ(i, this.LIZJ);
            }
        }, C301660BlJ.LIZ, C301660BlJ.LIZIZ(LiveMode.SCREEN_RECORD, this.LIZ.getActivity()));
    }

    @Override // X.InterfaceC2213791Bdu
    public final void LJ(String type) {
        Intrinsics.checkNotNullParameter(type, "type");
        if (Intrinsics.areEqual("connected", type)) {
            RxBus.LIZJ().LIZ(new C301380Bkr(1, null));
            return;
        }
        if (Intrinsics.areEqual("error", type)) {
            RxBus.LIZJ().LIZ(new C301380Bkr(2, null));
            this.LIZ.getClass();
            this.LIZ.getClass();
            return;
        }
        if (Intrinsics.areEqual("error_different_network", type)) {
            RxBus.LIZJ().LIZ(new C301380Bkr(6, null));
            this.LIZ.getClass();
            this.LIZ.getClass();
            return;
        }
        if (Intrinsics.areEqual("deny", type)) {
            RxBus.LIZJ().LIZ(new C301380Bkr(3, null));
            this.LIZ.getClass();
            this.LIZ.getClass();
        } else {
            if (Intrinsics.areEqual("browse", type)) {
                RxBus.LIZJ().LIZ(new C301380Bkr(8, null));
                return;
            }
            if (Intrinsics.areEqual("browse_request", type)) {
                RxBus.LIZJ().LIZ(new C301380Bkr(7, null));
                return;
            }
            if (Intrinsics.areEqual("error_browse", type)) {
                RxBus.LIZJ().LIZ(new C301380Bkr(9, null));
                this.LIZ.getClass();
            } else {
                if (!Intrinsics.areEqual("error_different_network_browse", type)) {
                    return;
                }
                RxBus.LIZJ().LIZ(new C301380Bkr(10, null));
                this.LIZ.getClass();
            }
        }
    }

    @Override // X.InterfaceC2213791Bdu
    public final void LIZ(int i, String serverClZ) {
        Intrinsics.checkNotNullParameter(serverClZ, "serverClZ");
        Context context = this.LIZ.getContext();
        if (context == null) {
            return;
        }
        try {
            Intent intent = new Intent();
            intent.setComponent(new ComponentName(context, serverClZ));
            if (Build.VERSION.SDK_INT >= 26) {
                context.startForegroundService(intent);
            } else {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_StartServiceLancet_startService(context, intent);
            }
            Object systemService = context.getSystemService("media_projection");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.media.projection.MediaProjectionManager");
            Intent intentLJIIIIZZ = LJIIIIZZ((MediaProjectionManager) systemService);
            Intrinsics.checkNotNullExpressionValue(intentLJIIIIZZ, "createScreenCaptureIntent(...)");
            if (C301590BlC.LIZ.getValue().booleanValue()) {
                intentLJIIIIZZ.putExtra("need_mediaprojection", false);
            }
            this.LIZ.startActivityForResult(intentLJIIIIZZ, i);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.bro.bg.gam.mir6.BgBrowseMirrorFragment$livePreviewProxy$2$1", "requestScreenPermission", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
