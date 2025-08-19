package X;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.content.ComponentName;
import android.graphics.Bitmap;
import android.os.Build;
import android.support.v4.media.session.MediaSessionCompat;
import androidx.core.app.NotificationCompat;
import androidx.media.app.NotificationCompat$MediaStyle;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.back_ground_play.helper.BgPlaybackModeHelper;
import com.ss.android.ugc.aweme.back_ground_play.settings.BgAudioPlaybackModeConfig;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.pinch.bgplay.service.PinchBgPlayService;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.userservice.api.UserNameUtils;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1AzA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2201491AzA {
    public final PinchBgPlayService LIZ;
    public final MediaSessionCompat.Token LIZIZ;
    public Notification LIZJ;
    public final C2201501AzB LIZLLL;
    public final C2201551AzG LJ;
    public final NotificationManager LJFF;
    public final boolean LJI;
    public InterfaceC1659530tB6 LJII;

    public final void LIZIZ() {
        if (this.LIZ.e && !this.LJI) {
            this.LIZJ = LIZ();
            ALog.v("NotificationController", "更新通知");
            try {
                if (Build.VERSION.SDK_INT >= 26) {
                    NotificationManager notificationManager = this.LJFF;
                    String str = null;
                    if (notificationManager != null) {
                        if (this.LJ != null) {
                            str = "AWE_FEED_BG_PLAY_SERVICE";
                        }
                        if (notificationManager.getNotificationChannel(str) == null) {
                            return;
                        }
                    } else {
                        return;
                    }
                }
                NotificationManager notificationManager2 = this.LJFF;
                this.LJ.getClass();
                notificationManager2.notify(R.id.td0, this.LIZJ);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pin.bgp.se.no.not13", "nounot2", "java/lang/Throwable", ProfileManager.VERSION);
                ALog.e("NotificationController", "更新通知异常", th);
                EnsureManager.ensureNotReachHere(th, "更新通知异常");
            }
        }
    }

    public final Notification LIZ() {
        boolean z;
        int i;
        String str;
        int i2;
        int i3;
        PinchBgPlayService context = this.LIZ;
        C2201501AzB params = this.LIZLLL;
        MediaSessionCompat.Token mediaSessionToken = this.LIZIZ;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(mediaSessionToken, "mediaSessionToken");
        try {
            ComponentName componentName = new ComponentName(context, (Class<?>) PinchBgPlayService.class);
            NotificationCompat.Builder builder = new NotificationCompat.Builder(context, "AWE_FEED_BG_PLAY_SERVICE");
            builder.setAutoCancel(false);
            builder.setSmallIcon(R.drawable.__res_0x7f080112);
            builder.setSound(null);
            builder.setShowWhen(false);
            builder.setVisibility(1);
            builder.setContentIntent(C2201531AzE.LIZ(componentName, context));
            builder.setContentTitle(params.LIZIZ);
            builder.setContentText(params.LIZJ);
            builder.setDeleteIntent(C2201531AzE.LIZIZ(componentName, 5, context));
            builder.setGroup("awe_feed_bg_player_service");
            Bitmap bitmap = params.LIZ;
            if (bitmap != null && !bitmap.isRecycled()) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                if (Build.VERSION.SDK_INT >= 33) {
                    if (params.LJII) {
                        builder.setLargeIcon(params.LIZ);
                    }
                } else {
                    builder.setLargeIcon(params.LIZ);
                    Intrinsics.checkNotNull(builder);
                }
            }
            builder.setOngoing(true);
            boolean z2 = params.LJI;
            int i4 = R.drawable.__res_0x7f080116;
            if (!z2 && !params.LJFF) {
                builder.addAction(R.drawable.__res_0x7f080113, "moveBackward", C2201531AzE.LIZIZ(componentName, 1, context));
                if (params.LJII) {
                    i3 = R.drawable.__res_0x7f080115;
                } else {
                    i3 = R.drawable.__res_0x7f080116;
                }
                builder.addAction(i3, "PlayOrPause", C2201531AzE.LIZIZ(componentName, 2, context));
                builder.addAction(R.drawable.__res_0x7f080114, "moveForward", C2201531AzE.LIZIZ(componentName, 3, context));
            } else {
                boolean z3 = params.LJFF;
                if (z3) {
                    i = R.drawable.__res_0x7f0800b6;
                } else {
                    i = R.drawable.__res_0x7f0800b7;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("上一个视频");
                String str2 = "";
                if (z3) {
                    str = "";
                } else {
                    str = "，不可用";
                }
                sb.append(str);
                builder.addAction(i, StringBuilderCache.release(sb), C2201531AzE.LIZIZ(componentName, 7, context));
                if (params.LJII) {
                    i4 = R.drawable.__res_0x7f080115;
                }
                builder.addAction(i4, "PlayOrPause", C2201531AzE.LIZIZ(componentName, 2, context));
                boolean z4 = params.LJI;
                if (z4) {
                    i2 = R.drawable.__res_0x7f0800b2;
                } else {
                    i2 = R.drawable.__res_0x7f0800b3;
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("下一个视频");
                if (!z4) {
                    str2 = "，不可用";
                }
                sb2.append(str2);
                builder.addAction(i2, StringBuilderCache.release(sb2), C2201531AzE.LIZIZ(componentName, 6, context));
            }
            NotificationCompat$MediaStyle notificationCompat$MediaStyle = new NotificationCompat$MediaStyle();
            notificationCompat$MediaStyle.setShowActionsInCompactView(0, 1, 2);
            notificationCompat$MediaStyle.setMediaSession(mediaSessionToken);
            builder.setStyle(notificationCompat$MediaStyle);
            return builder.build();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pin.bgp.se.no.not51", "c", "java/lang/Throwable", ProfileManager.VERSION);
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("create notification failed, params=");
            sb3.append(params);
            EnsureManager.ensureNotReachHere(th, StringBuilderCache.release(sb3));
            return null;
        }
    }

    public final void LIZJ(Aweme aweme) {
        InterfaceC1659530tB6 interfaceC1659530tB6;
        InterfaceC1658440t9L interfaceC1658440t9LFeedStoryContext;
        if (aweme == null) {
            return;
        }
        C2201501AzB c2201501AzB = this.LIZLLL;
        aweme.getAid();
        c2201501AzB.getClass();
        c2201501AzB.LIZ = null;
        String desc = aweme.getDesc();
        if (desc == null) {
            desc = "";
        }
        c2201501AzB.LIZIZ = desc;
        User author = aweme.getAuthor();
        if (author != null) {
            String strLIZIZ = UserNameUtils.LIZIZ(author, "");
            Intrinsics.checkNotNullParameter(strLIZIZ, "<set-?>");
            c2201501AzB.LIZJ = strLIZIZ;
        }
        if (((BgAudioPlaybackModeConfig.LIZLLL() && BgPlaybackModeHelper.LIZ()) || BgAudioPlaybackModeConfig.LIZJ()) && (interfaceC1659530tB6 = this.LJII) != null && (interfaceC1658440t9LFeedStoryContext = interfaceC1659530tB6.feedStoryContext()) != null && interfaceC1658440t9LFeedStoryContext.LJII() && C1671290tU4.LJFF() && !C1671290tU4.LJIILJJIL()) {
            c2201501AzB.LJ = false;
            c2201501AzB.LIZLLL = false;
            c2201501AzB.LJI = true;
            c2201501AzB.LJFF = true;
        } else {
            c2201501AzB.LJ = true;
            c2201501AzB.LIZLLL = true;
            c2201501AzB.LJI = false;
            c2201501AzB.LJFF = false;
        }
        c2201501AzB.LJII = C1664560tJD.LIZ.LJIIIIZZ();
        LIZIZ();
    }

    public C2201491AzA(PinchBgPlayService context, MediaSessionCompat.Token mediaSessionToken) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(mediaSessionToken, "mediaSessionToken");
        this.LIZ = context;
        this.LIZIZ = mediaSessionToken;
        this.LIZLLL = new C2201501AzB();
        this.LJ = C2201551AzG.LIZ;
        Object systemService = context.getSystemService("notification");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.NotificationManager");
        NotificationManager notificationManager = (NotificationManager) systemService;
        this.LJFF = notificationManager;
        if (Build.VERSION.SDK_INT >= 26) {
            NotificationChannel notificationChannel = new NotificationChannel("AWE_FEED_BG_PLAY_SERVICE", "媒体播放服务", 2);
            notificationChannel.setSound(null, null);
            notificationChannel.enableVibration(false);
            notificationChannel.setVibrationPattern(null);
            notificationChannel.setDescription("AWE_FEED_BG_PLAY_SERVICE");
            notificationChannel.setLockscreenVisibility(1);
            try {
                notificationManager.createNotificationChannel(notificationChannel);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pin.bgp.se.no.not13", "<i", "java/lang/Throwable", ProfileManager.VERSION);
                this.LJI = true;
                EnsureManager.ensureNotReachHere(th, "创建通知渠道错误");
            }
        }
        this.LIZJ = LIZ();
    }
}
