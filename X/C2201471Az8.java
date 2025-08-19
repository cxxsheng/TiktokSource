package X;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.content.ComponentName;
import android.graphics.Bitmap;
import android.os.Build;
import android.support.v4.media.session.MediaSessionCompat;
import android.text.TextUtils;
import androidx.core.app.NotificationCompat;
import androidx.media.app.NotificationCompat$MediaStyle;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.listener.DummyImageLoadListener;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.listen.service.ListenAwemeAudioService;
import com.ss.android.ugc.aweme.listen.v2.player.ListenAwemeNewPlayer;
import com.ss.android.ugc.aweme.o.oplayer.client.player.DPlayerState;
import com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.player.sdk.model.ManualResolution;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.userservice.api.UserNameUtils;
import com.ss.android.ugc.playerkit.model.BarrageMaskData;
import com.ss.android.ugc.playerkit.model.MediaError;
import com.ss.android.ugc.playerkit.model.PlayerEvent;
import com.ss.android.ugc.playerkit.model.PlayerFirstFrameEvent;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.1Az8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2201471Az8 {
    public final ListenAwemeAudioService LIZ;
    public final MediaSessionCompat.Token LIZIZ;
    public ListenAwemeNewPlayer LIZJ;
    public final NotificationManager LIZLLL;
    public final C20207213vH LJ;
    public Notification LJFF;
    public final C2201511AzC LJI;
    public Bitmap LJII;
    public final C870980XzR LJIIIIZZ;

    public final void LIZIZ() {
        if (!this.LIZ.e) {
            return;
        }
        this.LJFF = LIZ();
        ALog.v("NotificationController2", "更新通知");
        try {
            if (Build.VERSION.SDK_INT >= 26 && this.LIZLLL.getNotificationChannel("AWE_FEED_PLAY_SERVICE") == null) {
                return;
            }
            NotificationManager notificationManager = this.LIZLLL;
            this.LJ.getClass();
            notificationManager.notify(R.id.oy5, this.LJFF);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.lis1.se.no.not13", "nounot2", "java/lang/Throwable", ProfileManager.VERSION);
            ALog.e("NotificationController2", "更新通知异常", th);
            EnsureManager.ensureNotReachHere(th, "更新通知异常");
        }
    }

    public final Notification LIZ() {
        boolean z;
        int i;
        String str;
        int i2;
        String str2;
        int i3;
        ListenAwemeAudioService context = this.LIZ;
        C2201511AzC params = this.LJI;
        MediaSessionCompat.Token mediaSessionToken = this.LIZIZ;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(mediaSessionToken, "mediaSessionToken");
        Notification notificationBuild = null;
        try {
            ComponentName componentName = new ComponentName(context, (Class<?>) ListenAwemeAudioService.class);
            NotificationCompat.Builder builder = new NotificationCompat.Builder(context, "AWE_FEED_PLAY_SERVICE");
            builder.setAutoCancel(false);
            builder.setSmallIcon(R.drawable.__res_0x7f0800c0);
            builder.setSound(null);
            builder.setShowWhen(false);
            builder.setVisibility(1);
            builder.setContentIntent(C2201521AzD.LIZ(componentName, context));
            builder.setContentTitle(params.LIZJ);
            builder.setContentText(params.LIZLLL);
            builder.setDeleteIntent(C2201521AzD.LIZIZ(componentName, 1, context));
            builder.setGroup("awe_feed_player_service");
            Bitmap bitmap = params.LIZIZ;
            if (bitmap != null && !bitmap.isRecycled()) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                builder.setLargeIcon(params.LIZIZ);
            }
            boolean z2 = params.LJ;
            if (z2) {
                i = R.drawable.__res_0x7f0800be;
            } else {
                i = R.drawable.__res_0x7f0800bf;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("上一个视频");
            String str3 = "";
            if (z2) {
                str = "";
            } else {
                str = "，不可用";
            }
            sb.append(str);
            builder.addAction(i, StringBuilderCache.release(sb), C2201521AzD.LIZIZ(componentName, 6, context));
            boolean z3 = params.LJI;
            if (z3) {
                i2 = R.drawable.__res_0x7f0800bc;
            } else {
                i2 = R.drawable.__res_0x7f0800bd;
            }
            if (z3) {
                str2 = "暂停";
            } else {
                str2 = "播放";
            }
            builder.addAction(i2, str2, C2201521AzD.LIZIZ(componentName, 4, context));
            boolean z4 = params.LJFF;
            if (z4) {
                i3 = R.drawable.__res_0x7f0800ba;
            } else {
                i3 = R.drawable.__res_0x7f0800bb;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("下一个视频");
            if (!z4) {
                str3 = "，不可用";
            }
            sb2.append(str3);
            builder.addAction(i3, StringBuilderCache.release(sb2), C2201521AzD.LIZIZ(componentName, 5, context));
            NotificationCompat$MediaStyle notificationCompat$MediaStyle = new NotificationCompat$MediaStyle();
            notificationCompat$MediaStyle.setShowActionsInCompactView(0, 1, 2);
            notificationCompat$MediaStyle.setMediaSession(mediaSessionToken);
            builder.setStyle(notificationCompat$MediaStyle);
            notificationBuild = builder.build();
            return notificationBuild;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.lis1.se.no.not51", "createV2", "java/lang/Throwable", ProfileManager.VERSION);
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("create notification failed, params=");
            sb3.append(params);
            EnsureManager.ensureNotReachHere(th, StringBuilderCache.release(sb3));
            return notificationBuild;
        }
    }

    public final void LIZJ(C20140813kZ c20140813kZ) {
        boolean zLJ;
        if (c20140813kZ == null) {
            return;
        }
        Aweme aweme = c20140813kZ.getAweme();
        C2201511AzC c2201511AzC = this.LJI;
        String aid = aweme.getAid();
        if (aid == null) {
            aid = "";
        }
        c2201511AzC.getClass();
        c2201511AzC.LIZ = aid;
        c2201511AzC.LIZIZ = this.LJII;
        String desc = aweme.getDesc();
        if (desc == null) {
            desc = "";
        }
        c2201511AzC.LIZJ = desc;
        User author = aweme.getAuthor();
        if (author != null) {
            String strLIZIZ = UserNameUtils.LIZIZ(author, "");
            Intrinsics.checkNotNullParameter(strLIZIZ, "<set-?>");
            c2201511AzC.LIZLLL = strLIZIZ;
        }
        c2201511AzC.LJFF = true;
        ListenAwemeNewPlayer listenAwemeNewPlayer = this.LIZJ;
        boolean zLJII = false;
        if (listenAwemeNewPlayer != null) {
            zLJ = listenAwemeNewPlayer.LJ();
        } else {
            zLJ = false;
        }
        c2201511AzC.LJ = zLJ;
        ListenAwemeNewPlayer listenAwemeNewPlayer2 = this.LIZJ;
        if (listenAwemeNewPlayer2 != null) {
            zLJII = listenAwemeNewPlayer2.LJII();
        }
        c2201511AzC.LJI = zLJII;
        LIZIZ();
    }

    /* JADX WARN: Type inference failed for: r0v7, types: [X.0XzR] */
    public C2201471Az8(ListenAwemeAudioService context, MediaSessionCompat.Token mediaSessionToken) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(mediaSessionToken, "mediaSessionToken");
        this.LIZ = context;
        this.LIZIZ = mediaSessionToken;
        new LinkedHashMap();
        Object systemService = context.getSystemService("notification");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.NotificationManager");
        NotificationManager notificationManager = (NotificationManager) systemService;
        this.LIZLLL = notificationManager;
        this.LJ = C20207213vH.LIZ;
        this.LJI = new C2201511AzC();
        this.LJIIIIZZ = new InterfaceC1324110kS6() { // from class: X.0XzR
            @Override // X.InterfaceC1324110kS6
            public final void Ii(C20140813kZ c20140813kZ, C20140813kZ c20140813kZ2) {
            }

            @Override // X.InterfaceC1689750txq
            public final void LJIILL() {
            }

            @Override // X.InterfaceC1689750txq
            public final void LJIJ() {
            }

            @Override // X.InterfaceC1689750txq
            public final void LJJZZIII(boolean z) {
            }

            @Override // X.InterfaceC1689750txq
            public final void LJLLJ(float f) {
            }

            @Override // X.InterfaceC1689750txq
            public final void LJLLLLLL(float f, int i) {
            }

            @Override // X.InterfaceC1689750txq
            public final void LLILZ(long j, long j2) {
            }

            @Override // X.InterfaceC1689750txq
            public final void O0(BarrageMaskData barrageMaskData) {
            }

            @Override // X.InterfaceC1689750txq
            public final void X0() {
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ OnUIPlayListener getWrapperedListener() {
                return OnUIPlayListener.CC.$default$getWrapperedListener(this);
            }

            @Override // X.InterfaceC1689750txq
            public final void j1() {
            }

            @Override // X.InterfaceC1324110kS6
            public final void jo(String str, PlayerFirstFrameEvent playerFirstFrameEvent, boolean z) {
            }

            @Override // X.InterfaceC1689750txq
            public final void jr(int i, long j) {
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onBufferedPercent(String str, long j, int i) {
                OnUIPlayListener.CC.$default$onBufferedPercent(this, str, j, i);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onBufferedTimeMs(String str, long j) {
                OnUIPlayListener.CC.$default$onBufferedTimeMs(this, str, j);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onBuffering(String str, boolean z) {
                OnUIPlayListener.CC.$default$onBuffering(this, str, z);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onBuffering(String str, boolean z, PlayerEvent playerEvent) {
                OnUIPlayListener.CC.$default$onBuffering(this, str, z, playerEvent);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onBuffering(boolean z) {
                OnUIPlayListener.CC.$default$onBuffering(this, z);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onCompleteLoaded(String str, boolean z) {
                OnUIPlayListener.CC.$default$onCompleteLoaded(this, str, z);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onDecoderBuffering(String str, boolean z) {
                OnUIPlayListener.CC.$default$onDecoderBuffering(this, str, z);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onDecoderBuffering(String str, boolean z, PlayerEvent playerEvent) {
                OnUIPlayListener.CC.$default$onDecoderBuffering(this, str, z, playerEvent);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onDecoderBuffering(boolean z) {
                OnUIPlayListener.CC.$default$onDecoderBuffering(this, z);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onFrameAboutToBeRendered(int i, long j, long j2, Map map) {
                OnUIPlayListener.CC.$default$onFrameAboutToBeRendered(this, i, j, j2, map);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onManualResolutionChanged(String str, ManualResolution manualResolution, int i) {
                OnUIPlayListener.CC.$default$onManualResolutionChanged(this, str, manualResolution, i);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onMaskInfoCallback(String str, BarrageMaskData barrageMaskData) {
                OnUIPlayListener.CC.$default$onMaskInfoCallback(this, str, barrageMaskData);
            }

            @Override // X.InterfaceC1689750txq
            public final void onPause() {
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPausePlay(String str, PlayerEvent playerEvent) {
                OnUIPlayListener.CC.$default$onPausePlay(this, str, playerEvent);
            }

            @Override // X.InterfaceC1689750txq
            public final void onPlayCompleted() {
            }

            @Override // X.InterfaceC1324110kS6, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onPlayCompleted(String str) {
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayCompleted(String str, int i) {
                OnUIPlayListener.CC.$default$onPlayCompleted(this, str, i);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayCompletedFirstTime(String str) {
                OnUIPlayListener.CC.$default$onPlayCompletedFirstTime(this, str);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayCompletedFirstTime(String str, PlayerEvent playerEvent) {
                OnUIPlayListener.CC.$default$onPlayCompletedFirstTime(this, str, playerEvent);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayFailed(MediaError mediaError) {
                OnUIPlayListener.CC.$default$onPlayFailed(this, mediaError);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayFailed(String str, MediaError mediaError, PlayerEvent playerEvent) {
                OnUIPlayListener.CC.$default$onPlayFailed(this, str, mediaError, playerEvent);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayPause(String str) {
                OnUIPlayListener.CC.$default$onPlayPause(this, str);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayPrepare(String str) {
                OnUIPlayListener.CC.$default$onPlayPrepare(this, str);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayPrepared(String str) {
                OnUIPlayListener.CC.$default$onPlayPrepared(this, str);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayProgressChange(float f) {
                OnUIPlayListener.CC.$default$onPlayProgressChange(this, f);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayProgressChange(String str, long j, long j2) {
                OnUIPlayListener.CC.$default$onPlayProgressChange(this, str, j, j2);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayProgressChange(String str, long j, long j2, boolean z) {
                OnUIPlayListener.CC.$default$onPlayProgressChange(this, str, j, j2, z);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayRelease(String str) {
                OnUIPlayListener.CC.$default$onPlayRelease(this, str);
            }

            @Override // X.InterfaceC1689750txq
            public final void onPlayStop() {
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayStop(String str, JSONObject jSONObject) {
                OnUIPlayListener.CC.$default$onPlayStop(this, str, jSONObject);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayStop(String str, JSONObject jSONObject, PlayerEvent playerEvent) {
                OnUIPlayListener.CC.$default$onPlayStop(this, str, jSONObject, playerEvent);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayStop(String str, boolean z) {
                OnUIPlayListener.CC.$default$onPlayStop(this, str, z);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayerInternalEvent(String str, int i, JSONObject jSONObject) {
                OnUIPlayListener.CC.$default$onPlayerInternalEvent(this, str, i, jSONObject);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlaying(String str, PlayerEvent playerEvent) {
                OnUIPlayListener.CC.$default$onPlaying(this, str, playerEvent);
            }

            @Override // X.InterfaceC1689750txq
            public final void onPreRenderReady(String str) {
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPreRenderSessionMissed(String str) {
                OnUIPlayListener.CC.$default$onPreRenderSessionMissed(this, str);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPreparePlay(String str) {
                OnUIPlayListener.CC.$default$onPreparePlay(this, str);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPreparePlay(String str, PlayerEvent playerEvent) {
                OnUIPlayListener.CC.$default$onPreparePlay(this, str, playerEvent);
            }

            @Override // X.InterfaceC1689750txq
            public final void onPrepared() {
            }

            @Override // X.InterfaceC1689750txq
            public final void onPreparing() {
            }

            @Override // X.InterfaceC1689750txq
            public final void onRenderFirstFrame() {
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onRenderFirstFrame(PlayerFirstFrameEvent playerFirstFrameEvent) {
                OnUIPlayListener.CC.$default$onRenderFirstFrame(this, playerFirstFrameEvent);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onRenderFirstFrame(String str, PlayerFirstFrameEvent playerFirstFrameEvent) {
                OnUIPlayListener.CC.$default$onRenderFirstFrame(this, str, playerFirstFrameEvent);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onRenderFirstFrameFromResume(String str) {
                OnUIPlayListener.CC.$default$onRenderFirstFrameFromResume(this, str);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onRenderReady(PlayerEvent playerEvent) {
                OnUIPlayListener.CC.$default$onRenderReady(this, playerEvent);
            }

            @Override // X.InterfaceC1689750txq
            public final void onReplay() {
            }

            @Override // X.InterfaceC1689750txq
            public final void onResume() {
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onResumePlay(String str, PlayerEvent playerEvent) {
                OnUIPlayListener.CC.$default$onResumePlay(this, str, playerEvent);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onRetryOnError(MediaError mediaError) {
                OnUIPlayListener.CC.$default$onRetryOnError(this, mediaError);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onRetryOnError(String str, MediaError mediaError) {
                OnUIPlayListener.CC.$default$onRetryOnError(this, str, mediaError);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onRetryOnError(String str, MediaError mediaError, PlayerEvent playerEvent) {
                OnUIPlayListener.CC.$default$onRetryOnError(this, str, mediaError, playerEvent);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onSeekEnd(String str, boolean z) {
                OnUIPlayListener.CC.$default$onSeekEnd(this, str, z);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onSeekStart(String str, int i, float f) {
                OnUIPlayListener.CC.$default$onSeekStart(this, str, i, f);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onSpeedChanged(String str, float f) {
                OnUIPlayListener.CC.$default$onSpeedChanged(this, str, f);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onVideoBitrateChanged(String str, IResolution iResolution, int i) {
                OnUIPlayListener.CC.$default$onVideoBitrateChanged(this, str, iResolution, i);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onVideoSizeChanged(String str, int i, int i2) {
                OnUIPlayListener.CC.$default$onVideoSizeChanged(this, str, i, i2);
            }

            @Override // X.InterfaceC1689750txq
            public final void Ya(DPlayerState newState) {
                Intrinsics.checkNotNullParameter(newState, "newState");
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onPausePlay(String str) {
                OnUIPlayListener.CC.$default$onPausePlay(this, str);
                if (!TextUtils.equals(this.a.LJI.LIZ, str)) {
                    return;
                }
                C2201471Az8 c2201471Az8 = this.a;
                c2201471Az8.LJI.LJI = false;
                c2201471Az8.LIZIZ();
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onPlayStop(String str) {
                OnUIPlayListener.CC.$default$onPlayStop(this, str);
                if (!TextUtils.equals(this.a.LJI.LIZ, str)) {
                    return;
                }
                C2201471Az8 c2201471Az8 = this.a;
                c2201471Az8.LJI.LJI = false;
                c2201471Az8.LIZIZ();
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onPlaying(String str) {
                OnUIPlayListener.CC.$default$onPlaying(this, str);
                if (!TextUtils.equals(this.a.LJI.LIZ, str)) {
                    return;
                }
                C2201471Az8 c2201471Az8 = this.a;
                c2201471Az8.LJI.LJI = true;
                c2201471Az8.LIZIZ();
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onResumePlay(String str) {
                OnUIPlayListener.CC.$default$onResumePlay(this, str);
                if (!TextUtils.equals(this.a.LJI.LIZ, str)) {
                    return;
                }
                C2201471Az8 c2201471Az8 = this.a;
                c2201471Az8.LJI.LJI = true;
                c2201471Az8.LIZIZ();
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onPlayFailed(String str, MediaError mediaError) {
                OnUIPlayListener.CC.$default$onPlayFailed(this, str, mediaError);
                if (!TextUtils.equals(this.a.LJI.LIZ, str)) {
                    return;
                }
                C2201471Az8 c2201471Az8 = this.a;
                c2201471Az8.LJI.LJI = false;
                c2201471Az8.LIZIZ();
            }
        };
        if (Build.VERSION.SDK_INT >= 26) {
            NotificationChannel notificationChannel = new NotificationChannel("AWE_FEED_PLAY_SERVICE", "媒体播放服务", 2);
            notificationChannel.setSound(null, null);
            notificationChannel.enableVibration(false);
            notificationChannel.setVibrationPattern(null);
            notificationChannel.setDescription("AWE_FEED_PLAY_SERVICE");
            notificationChannel.setLockscreenVisibility(1);
            try {
                notificationManager.createNotificationChannel(notificationChannel);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.lis1.se.no.not13", "<i", "java/lang/Throwable", ProfileManager.VERSION);
                EnsureManager.ensureNotReachHere(th, "创建通知渠道错误");
            }
        }
        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(R.drawable.__res_0x7f0842c2);
        lightenImageRequestBuilderLoad.with(this.LIZ);
        lightenImageRequestBuilderLoad.callerId("NotificationController2");
        lightenImageRequestBuilderLoad.loadBitmap(new DummyImageLoadListener() { // from class: X.13vz
            @Override // com.bytedance.lighten.core.listener.ImageLoadListener
            public final void onFailed(Throwable th2) {
            }

            @Override // com.bytedance.lighten.core.listener.ImageLoadListener
            public final void onCompleted(Bitmap bitmap) {
                C2201471Az8 c2201471Az8 = this.a;
                c2201471Az8.LJII = bitmap;
                c2201471Az8.LJI.LIZIZ = bitmap;
                c2201471Az8.LIZIZ();
            }
        });
    }
}
