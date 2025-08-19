package X;

import android.app.Activity;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Build;
import android.support.v4.media.session.MediaSessionCompat;
import androidx.core.app.NotificationCompat;
import androidx.media.app.NotificationCompat$MediaStyle;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.back_ground_play.model.BgPlayAbilityConfig;
import com.ss.android.ugc.aweme.back_ground_play.model.KeepBgPlayModel;
import com.ss.android.ugc.aweme.back_ground_play.notification.NotificationParams;
import com.ss.android.ugc.aweme.back_ground_play.service.AbsKeepBgPlayService;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Az9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2201481Az9 {
    public final AbsKeepBgPlayService LIZ;
    public final MediaSessionCompat.Token LIZIZ;
    public Notification LIZJ;
    public final NotificationManager LIZLLL;
    public final C2201541AzF LJ;
    public final NotificationParams LJFF;
    public final boolean LJI;

    public final void LIZIZ() {
        if (this.LIZ.LIZ() && !this.LJI) {
            this.LIZJ = LIZ();
            CrashlyticsWrapper.log(6, "KeepBgNotificationController", "notifyUpdateNotification");
            try {
                if (Build.VERSION.SDK_INT >= 26 && this.LIZLLL.getNotificationChannel("AWE_KEEP_BG_PLAY_SERVICE") == null) {
                    return;
                }
                NotificationManager notificationManager = this.LIZLLL;
                this.LJ.getClass();
                notificationManager.notify(R.id.nwk, this.LIZJ);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.bac7.no.kee2", "nounot2", "java/lang/Throwable", ProfileManager.VERSION);
                ALog.e("KeepBgNotificationController", "更新通知异常", th);
                EnsureManager.ensureNotReachHere(th, "更新通知异常");
            }
        }
    }

    public final Notification LIZ() {
        PendingIntent pendingIntentLIZ;
        boolean z;
        int i;
        int i2;
        String str;
        int i3;
        int i4;
        String str2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("createNotification notificationParams = ");
        sb.append(this.LJFF);
        CrashlyticsWrapper.log(6, "KeepBgNotificationController", StringBuilderCache.release(sb));
        AbsKeepBgPlayService absKeepBgPlayService = this.LIZ;
        NotificationParams params = this.LJFF;
        MediaSessionCompat.Token mediaSessionToken = this.LIZIZ;
        Class<?> clazz = absKeepBgPlayService.getClass();
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(mediaSessionToken, "mediaSessionToken");
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        try {
            ComponentName componentName = new ComponentName(absKeepBgPlayService, clazz);
            NotificationCompat.Builder builder = new NotificationCompat.Builder(absKeepBgPlayService, "AWE_KEEP_BG_PLAY_SERVICE");
            builder.setAutoCancel(false);
            builder.setSmallIcon(R.drawable.__res_0x7f0800af);
            builder.setSound(null);
            builder.setShowWhen(false);
            builder.setVisibility(1);
            Activity topActivity = ActivityStack.getTopActivity();
            int i5 = Build.VERSION.SDK_INT;
            if (i5 >= 31 && topActivity != null) {
                Intent intent = new Intent(absKeepBgPlayService, topActivity.getClass());
                intent.setFlags(536870912);
                if (C1671290tU4.LJIIJJI()) {
                    str2 = "all_background_play_off";
                } else {
                    str2 = "background_play";
                }
                intent.putExtra("enter_from_background_play", str2);
                pendingIntentLIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PendingIntentLancet_getActivity(absKeepBgPlayService, 4, intent, 201326592);
            } else {
                pendingIntentLIZ = C2201281Ayp.LIZ(componentName, 4, absKeepBgPlayService);
            }
            builder.setContentIntent(pendingIntentLIZ);
            builder.setContentTitle(params.c);
            builder.setContentText(params.d);
            builder.setDeleteIntent(C2201281Ayp.LIZ(componentName, 5, absKeepBgPlayService));
            builder.setGroup("awe_keep_bg_player_service");
            Bitmap bitmap = params.b;
            if (bitmap != null && !bitmap.isRecycled()) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                if (i5 >= 33) {
                    if (params.j) {
                        builder.setLargeIcon(params.b);
                    }
                } else {
                    builder.setLargeIcon(params.b);
                    Intrinsics.checkNotNull(builder);
                }
            }
            builder.setOngoing(true);
            if (params.e) {
                boolean z2 = params.h;
                if (z2) {
                    i2 = R.drawable.__res_0x7f0800b6;
                } else {
                    i2 = R.drawable.__res_0x7f0800b7;
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("上一个视频");
                String str3 = "";
                if (z2) {
                    str = "";
                } else {
                    str = "，不可用";
                }
                sb2.append(str);
                builder.addAction(i2, StringBuilderCache.release(sb2), C2201281Ayp.LIZ(componentName, 7, absKeepBgPlayService));
                if (params.j) {
                    i3 = R.drawable.__res_0x7f0800b4;
                } else {
                    i3 = R.drawable.__res_0x7f0800b5;
                }
                builder.addAction(i3, "PlayOrPause", C2201281Ayp.LIZ(componentName, 2, absKeepBgPlayService));
                boolean z3 = params.i;
                if (z3) {
                    i4 = R.drawable.__res_0x7f0800b2;
                } else {
                    i4 = R.drawable.__res_0x7f0800b3;
                }
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("下一个视频");
                if (!z3) {
                    str3 = "，不可用";
                }
                sb3.append(str3);
                builder.addAction(i4, StringBuilderCache.release(sb3), C2201281Ayp.LIZ(componentName, 6, absKeepBgPlayService));
            } else {
                builder.addAction(R.drawable.__res_0x7f0800b0, "moveBackward", C2201281Ayp.LIZ(componentName, 1, absKeepBgPlayService));
                if (params.j) {
                    i = R.drawable.__res_0x7f0800b4;
                } else {
                    i = R.drawable.__res_0x7f0800b5;
                }
                builder.addAction(i, "PlayOrPause", C2201281Ayp.LIZ(componentName, 2, absKeepBgPlayService));
                builder.addAction(R.drawable.__res_0x7f0800b1, "moveForward", C2201281Ayp.LIZ(componentName, 3, absKeepBgPlayService));
            }
            NotificationCompat$MediaStyle notificationCompat$MediaStyle = new NotificationCompat$MediaStyle();
            notificationCompat$MediaStyle.setShowActionsInCompactView(0, 1, 2);
            notificationCompat$MediaStyle.setMediaSession(mediaSessionToken);
            builder.setStyle(notificationCompat$MediaStyle);
            return builder.build();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.bac7.no.not51", "c", "java/lang/Throwable", ProfileManager.VERSION);
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("create notification failed, params=");
            sb4.append(params);
            EnsureManager.ensureNotReachHere(th, StringBuilderCache.release(sb4));
            return null;
        }
    }

    public final void LIZJ(KeepBgPlayModel bgPlayInfo) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        Intrinsics.checkNotNullParameter(bgPlayInfo, "bgPlayInfo");
        NotificationParams notificationParams = this.LJFF;
        String str = bgPlayInfo.a;
        if (str == null) {
            str = "";
        }
        notificationParams.getClass();
        notificationParams.a = str;
        notificationParams.b = null;
        String str2 = bgPlayInfo.b;
        Intrinsics.checkNotNullParameter(str2, "<set-?>");
        notificationParams.c = str2;
        String str3 = bgPlayInfo.c;
        Intrinsics.checkNotNullParameter(str3, "<set-?>");
        notificationParams.d = str3;
        BgPlayAbilityConfig bgPlayAbilityConfig = bgPlayInfo.g;
        boolean z5 = false;
        if (bgPlayAbilityConfig != null) {
            z = bgPlayAbilityConfig.a;
        } else {
            z = false;
        }
        notificationParams.e = z;
        if (bgPlayAbilityConfig != null) {
            z2 = bgPlayAbilityConfig.e;
        } else {
            z2 = false;
        }
        notificationParams.i = z2;
        if (bgPlayAbilityConfig != null) {
            z3 = bgPlayAbilityConfig.d;
        } else {
            z3 = false;
        }
        notificationParams.h = z3;
        if (bgPlayAbilityConfig != null) {
            z4 = bgPlayAbilityConfig.b;
        } else {
            z4 = false;
        }
        notificationParams.f = z4;
        if (bgPlayAbilityConfig != null) {
            z5 = bgPlayAbilityConfig.c;
        }
        notificationParams.g = z5;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateNotification notificationParams = ");
        sb.append(this.LJFF);
        CrashlyticsWrapper.log(6, "KeepBgNotificationController", StringBuilderCache.release(sb));
    }

    public C2201481Az9(AbsKeepBgPlayService service, MediaSessionCompat.Token mediaSessionToken) {
        Intrinsics.checkNotNullParameter(service, "service");
        Intrinsics.checkNotNullParameter(mediaSessionToken, "mediaSessionToken");
        this.LIZ = service;
        this.LIZIZ = mediaSessionToken;
        Object systemService = service.getSystemService("notification");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.NotificationManager");
        NotificationManager notificationManager = (NotificationManager) systemService;
        this.LIZLLL = notificationManager;
        this.LJ = C2201541AzF.LIZ;
        this.LJFF = new NotificationParams("", null, "视频标题加载失败", "昵称加载失败", false, false, false, false, false, false, 0);
        if (Build.VERSION.SDK_INT >= 26) {
            NotificationChannel notificationChannel = new NotificationChannel("AWE_KEEP_BG_PLAY_SERVICE", "媒体播放服务", 2);
            notificationChannel.setSound(null, null);
            notificationChannel.enableVibration(false);
            notificationChannel.setVibrationPattern(null);
            notificationChannel.setDescription("AWE_KEEP_BG_PLAY_SERVICE");
            notificationChannel.setLockscreenVisibility(1);
            try {
                notificationManager.createNotificationChannel(notificationChannel);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.bac7.no.kee2", "<i", "java/lang/Throwable", ProfileManager.VERSION);
                this.LJI = true;
                EnsureManager.ensureNotReachHere(th, "创建通知渠道错误");
            }
        }
        this.LIZJ = LIZ();
    }
}
