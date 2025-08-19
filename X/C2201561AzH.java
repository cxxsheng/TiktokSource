package X;

import android.app.Activity;
import android.app.Notification;
import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.support.v4.media.MediaMetadataCompat;
import android.support.v4.media.session.MediaSessionCompat;
import android.support.v4.media.session.PlaybackStateCompat;
import androidx.core.app.NotificationCompat;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.drawable.DrawableKt;
import androidx.media.app.NotificationCompat$MediaStyle;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.classroom.background.audio.BackgroundAudioConfig;
import com.bytedance.ies.ugc.aweme.classroom.background.audio.BackgroundAudioService;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1AzH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2201561AzH {
    public PlaybackStateCompat LIZ;
    public MediaMetadataCompat LIZIZ;
    public MediaSessionCompat.Token LIZJ;
    public BackgroundAudioConfig.MediaNotificationConfig LIZLLL;
    public Class<? extends Activity> LJ;
    public final Context LJFF;

    public final Notification LIZ() {
        Bitmap bitmap;
        String string;
        Long lValueOf;
        int i;
        int state;
        boolean z;
        Long lValueOf2;
        int i2;
        int i3;
        Long lValueOf3;
        int i4;
        try {
            Class<? extends Activity> cls = this.LJ;
            if (cls == null || this.LIZJ == null) {
                return null;
            }
            ComponentName componentName = new ComponentName(this.LJFF, (Class<?>) BackgroundAudioService.class);
            MediaMetadataCompat mediaMetadataCompat = this.LIZIZ;
            if (mediaMetadataCompat == null || (bitmap = mediaMetadataCompat.getBitmap("android.media.metadata.ART")) == null) {
                Drawable drawable = ContextCompat.getDrawable(this.LJFF, this.LIZLLL.LIZJ);
                if (drawable != null) {
                    bitmap = DrawableKt.toBitmap(drawable, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight(), null);
                } else {
                    bitmap = null;
                }
            }
            MediaMetadataCompat mediaMetadataCompat2 = this.LIZIZ;
            if (mediaMetadataCompat2 == null || (string = mediaMetadataCompat2.getString("android.media.metadata.TITLE")) == null) {
                string = "标题加载失败";
            }
            NotificationCompat.Builder builder = new NotificationCompat.Builder(this.LJFF, this.LIZLLL.LJI);
            builder.setAutoCancel(false);
            builder.setSmallIcon(this.LIZLLL.LIZIZ);
            builder.setSound(null);
            builder.setShowWhen(false);
            builder.setVisibility(1);
            Context context = this.LJFF;
            Intent intent = new Intent();
            intent.setComponent(new ComponentName(context, cls));
            intent.addFlags(603979776);
            intent.putExtra("EXTRA_KEY_COMMAND_FROM_NOTIFICATION", 2);
            PendingIntent pendingIntentCom_ss_android_ugc_aweme_lancet_PendingIntentLancet_getActivity = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PendingIntentLancet_getActivity(context, 2, intent, 201326592);
            Intrinsics.checkNotNullExpressionValue(pendingIntentCom_ss_android_ugc_aweme_lancet_PendingIntentLancet_getActivity, "PendingIntent.getActivit…UPDATE_CURRENT)\n        )");
            builder.setContentIntent(pendingIntentCom_ss_android_ugc_aweme_lancet_PendingIntentLancet_getActivity);
            builder.setContentTitle(string);
            builder.setDeleteIntent(LIZJ(componentName, 1, this.LJFF));
            builder.setGroup(this.LIZLLL.LIZLLL);
            if (bitmap != null && !bitmap.isRecycled()) {
                builder.setLargeIcon(bitmap);
            }
            PlaybackStateCompat playbackStateCompat = this.LIZ;
            if (playbackStateCompat != null) {
                lValueOf = Long.valueOf(playbackStateCompat.getActions());
            } else {
                lValueOf = null;
            }
            if (LIZIZ(16L, lValueOf)) {
                i = R.drawable.__res_0x7f08006f;
            } else {
                i = R.drawable.__res_0x7f080070;
            }
            NotificationCompat.Action actionLIZ = new C1C9S(i, "SkipToPrevious", LIZJ(componentName, 3, this.LJFF)).LIZ();
            Intrinsics.checkNotNullExpressionValue(actionLIZ, "NotificationCompat.Actio…\", pendingIntent).build()");
            builder.addAction(actionLIZ);
            PlaybackStateCompat playbackStateCompat2 = this.LIZ;
            if (playbackStateCompat2 != null) {
                state = playbackStateCompat2.getState();
            } else {
                state = 3;
            }
            if (state != 3 && state != 6) {
                z = false;
            } else {
                z = true;
            }
            PlaybackStateCompat playbackStateCompat3 = this.LIZ;
            if (playbackStateCompat3 != null) {
                lValueOf2 = Long.valueOf(playbackStateCompat3.getActions());
            } else {
                lValueOf2 = null;
            }
            boolean zLIZIZ = LIZIZ(512L, lValueOf2);
            if (!z) {
                if (zLIZIZ) {
                    i2 = R.drawable.__res_0x7f08006d;
                } else {
                    i2 = R.drawable.__res_0x7f08006e;
                }
            } else if (zLIZIZ) {
                i2 = R.drawable.__res_0x7f08006b;
            } else {
                i2 = R.drawable.__res_0x7f08006c;
            }
            if (z) {
                i3 = 5;
            } else {
                i3 = 4;
            }
            NotificationCompat.Action actionLIZ2 = new C1C9S(i2, "PlayOrPause", LIZJ(componentName, i3, this.LJFF)).LIZ();
            Intrinsics.checkNotNullExpressionValue(actionLIZ2, "NotificationCompat.Actio…\", pendingIntent).build()");
            builder.addAction(actionLIZ2);
            PlaybackStateCompat playbackStateCompat4 = this.LIZ;
            if (playbackStateCompat4 != null) {
                lValueOf3 = Long.valueOf(playbackStateCompat4.getActions());
            } else {
                lValueOf3 = null;
            }
            if (LIZIZ(32L, lValueOf3)) {
                i4 = R.drawable.__res_0x7f080069;
            } else {
                i4 = R.drawable.__res_0x7f08006a;
            }
            NotificationCompat.Action actionLIZ3 = new C1C9S(i4, "SkipToNext", LIZJ(componentName, 6, this.LJFF)).LIZ();
            Intrinsics.checkNotNullExpressionValue(actionLIZ3, "NotificationCompat.Actio…\", pendingIntent).build()");
            builder.addAction(actionLIZ3);
            NotificationCompat$MediaStyle notificationCompat$MediaStyle = new NotificationCompat$MediaStyle();
            notificationCompat$MediaStyle.setShowActionsInCompactView(0, 1, 2);
            notificationCompat$MediaStyle.setMediaSession(this.LIZJ);
            builder.setStyle(notificationCompat$MediaStyle);
            return builder.build();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.cla.bac2.au.MediaNotificationBuilder", "bu", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    public C2201561AzH(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LJFF = context;
        this.LIZLLL = new BackgroundAudioConfig.MediaNotificationConfig(0);
    }

    public static boolean LIZIZ(long j, Long l) {
        long jLongValue;
        if (l != null) {
            jLongValue = l.longValue();
        } else {
            jLongValue = 0;
        }
        if ((j & jLongValue) != 0) {
            return true;
        }
        return false;
    }

    public static PendingIntent LIZJ(ComponentName componentName, int i, Context context) {
        Intent intent = new Intent();
        intent.setComponent(componentName);
        intent.putExtra("EXTRA_KEY_COMMAND_FROM_NOTIFICATION", i);
        return PendingIntent.getService(context, i, intent, 201326592);
    }
}
