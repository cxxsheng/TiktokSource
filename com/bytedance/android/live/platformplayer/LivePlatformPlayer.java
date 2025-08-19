package com.bytedance.android.live.platformplayer;

import X.AbstractC904960ZVj;
import X.C0ZLU;
import X.C0ZP5;
import X.C0ZTC;
import X.C1122604Kn;
import X.C1135404Pl;
import X.C903530ZPw;
import X.C903750ZQs;
import X.C904890ZVc;
import X.C904920ZVf;
import X.InterfaceC903120ZOh;
import X.InterfaceC903780ZQv;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.SurfaceView;
import android.view.View;
import androidx.lifecycle.LiveData;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.platformplayer.api.ILivePlatformPlayer;
import com.bytedance.android.live.platformplayer.api.ILivePlatformPlayerController;
import com.bytedance.android.live.platformplayer.effect.VrEffectDownloader;
import com.bytedance.android.live.platformplayer.service.ILivePlatformPlayerService;
import com.bytedance.android.live.player.api.IPlayerFeature;
import com.bytedance.android.live.strategy.api.IStrategyService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.room.RoomSession;
import com.bytedance.android.livesdk.config.LIVE_DETAIL_SURFACEVIEW;
import com.bytedance.android.livesdk.player.State;
import com.bytedance.android.livesdk.room.data.EndReason;
import com.bytedance.android.livesdk.utils.ab.PlayerTextureRenderConfigHelper;
import com.bytedance.android.livesdk.utils.config.LiveBundleOptUtils;
import com.bytedance.android.livesdkapi.depend.model.live.IBaseStreamUrl;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.StreamUrl;
import com.bytedance.android.livesdkapi.model.LiveUnifyBoxConfig;
import com.bytedance.android.livesdkapi.model.PlayerInnerDrawerConfig;
import com.bytedance.android.livesdkapi.model.PlayerShareConfig;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerService;
import com.bytedance.android.livesdkapi.roomplayer.LivePlayerScene;
import com.bytedance.android.livesdkapi.roomplayer.LivePlayerView;
import com.bytedance.android.livesdkapi.roomplayer.LiveRequest;
import com.bytedance.android.livesdkapi.roomplayer.PlayerClientType;
import com.bytedance.android.livesdkapi.roomplayer.VideoEffectInitConfigBuilder;
import com.bytedance.android.livesdkapi.view.IRenderView;
import com.bytedance.memoryx.StringBuilderCache;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS298S0000000_2;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes16.dex */
public final class LivePlatformPlayer implements ILivePlatformPlayer {
    public final long LIZ;
    public ILivePlayerClient LIZJ;
    public boolean LIZLLL;
    public Context LJ;
    public boolean LJFF;
    public C903750ZQs LJI;
    public WeakReference<LivePlayerView> LJIIIZ;
    public LivePlayerView LJIIJ;
    public AbstractC904960ZVj LJIIL;
    public final C904890ZVc LIZIZ = new C904890ZVc();
    public final Lazy LJII = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(386));
    public final Lazy LJIIIIZZ = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(387));
    public final Lazy LJIIJJI = LazyKt__LazyJVMKt.lazy(AFLambdaS298S0000000_2.get$arr$(41));

    @Override // com.bytedance.android.live.platformplayer.api.ILivePlatformPlayer
    public final AbstractC904960ZVj LJJLIIIJILLIZJL() {
        return this.LJIIL;
    }

    @Override // com.bytedance.android.live.platformplayer.api.ILivePlatformPlayer
    public final C903750ZQs LJLIIIL() {
        return this.LJI;
    }

    @Override // com.bytedance.android.live.platformplayer.api.ILivePlatformPlayer
    public final Context LJLIIL() {
        return this.LJ;
    }

    @Override // com.bytedance.android.live.platformplayer.api.ILivePlatformPlayer, com.bytedance.android.livesdkapi.depend.player.ILivePlatformPlayerProxy
    public final ILivePlayerClient player() {
        return this.LIZJ;
    }

    @Override // com.bytedance.android.live.platformplayer.api.ILivePlatformPlayer
    public final long roomId() {
        return this.LIZ;
    }

    @Override // com.bytedance.android.live.platformplayer.api.ILivePlatformPlayer
    public final LivePlayerView getLivePlayerView() {
        return LIZLLL();
    }

    public final ILivePlayerService LIZJ() {
        return (ILivePlayerService) this.LJII.getValue();
    }

    public final LivePlayerView LIZLLL() {
        LivePlayerView livePlayerView;
        WeakReference<LivePlayerView> weakReference = this.LJIIIZ;
        if (weakReference == null || (livePlayerView = weakReference.get()) == null) {
            return this.LJIIJ;
        }
        return livePlayerView;
    }

    @Override // com.bytedance.android.live.platformplayer.api.ILivePlatformPlayer
    public final void LJJLIIIJ() {
        ILivePlayerClient client;
        LivePlayerView livePlayerViewLIZLLL = LIZLLL();
        if ((livePlayerViewLIZLLL != null && (client = livePlayerViewLIZLLL.getClient()) != null) || (client = this.LIZJ) != null) {
            client.release();
        }
        log("tryStopDirectCurrentPlayer");
    }

    @Override // com.bytedance.android.live.platformplayer.api.ILivePlatformPlayer
    public final boolean LJJLIIIJLJLI() {
        PlayerShareConfig playerShareConfig = (PlayerShareConfig) LIZJ().getConfig(PlayerShareConfig.class);
        if (playerShareConfig != null) {
            return playerShareConfig.getSmoothLeaveRoom();
        }
        return false;
    }

    @Override // com.bytedance.android.live.platformplayer.api.ILivePlatformPlayer
    public final void LJJLIIIJL() {
        if (C1135404Pl.LIZ.getValue().getStopPreviewSharePlayer() && !LJJZZI()) {
            for (ILivePlayerClient iLivePlayerClient : LIZJ().getPreviewClientListWithIdentifier(String.valueOf(this.LIZ))) {
                if (iLivePlayerClient.isPlaying()) {
                    iLivePlayerClient.stop();
                }
            }
        }
    }

    @Override // com.bytedance.android.live.platformplayer.api.ILivePlatformPlayer
    public final boolean LJJZZI() {
        C903530ZPw c903530ZPwContext;
        if (LivePlatformPlayerManager.getModularizationConfig().getEnableV2()) {
            ILivePlayerClient iLivePlayerClient = this.LIZJ;
            if (iLivePlayerClient == null || (c903530ZPwContext = iLivePlayerClient.context()) == null || !c903530ZPwContext.LIZ()) {
                return false;
            }
            return true;
        }
        return this.LIZLLL;
    }

    public final C904920ZVf LJ() {
        int iIntValue;
        LiveData factor$default;
        Integer num;
        LiveData factor$default2;
        Integer num2;
        if (((LiveUnifyBoxConfig) this.LJIIIIZZ.getValue()).getSrMove()) {
            return null;
        }
        IStrategyService iStrategyService = (IStrategyService) ServiceManager.getService(IStrategyService.class);
        int iIntValue2 = 0;
        if (iStrategyService != null && (factor$default2 = IStrategyService.DefaultImpls.getFactor$default(iStrategyService, "sr_scale_init_value", 0, false, false, 8, null)) != null && (num2 = (Integer) factor$default2.getValue()) != null) {
            iIntValue = num2.intValue();
        } else {
            iIntValue = 0;
        }
        IStrategyService iStrategyService2 = (IStrategyService) ServiceManager.getService(IStrategyService.class);
        if (iStrategyService2 != null && (factor$default = IStrategyService.DefaultImpls.getFactor$default(iStrategyService2, "sr_scale_start_value", 0, true, false, 8, null)) != null && (num = (Integer) factor$default.getValue()) != null) {
            iIntValue2 = num.intValue();
        }
        if (iIntValue <= 0 && iIntValue2 <= 0) {
            return null;
        }
        C904920ZVf c904920ZVf = new C904920ZVf();
        c904920ZVf.LIZ = iIntValue;
        c904920ZVf.LIZIZ = iIntValue2;
        return c904920ZVf;
    }

    @Override // com.bytedance.android.live.platformplayer.api.ILivePlatformPlayer
    public final ILivePlayerClient LJJLIIIJJIZ(boolean z) {
        ILivePlayerClient iLivePlayerClient = this.LIZJ;
        if (iLivePlayerClient != null) {
            Intrinsics.checkNotNull(iLivePlayerClient);
            return iLivePlayerClient;
        }
        ILivePlayerClient iLivePlayerClientCreateClient = LIZJ().createClient(LIZ(this.LIZ, z, false));
        this.LIZJ = iLivePlayerClientCreateClient;
        return iLivePlayerClientCreateClient;
    }

    @Override // com.bytedance.android.live.platformplayer.api.ILivePlatformPlayer
    public final void LJLI(Context context) {
        if (!Intrinsics.areEqual(context, this.LJ)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("bind activity context : ");
            sb.append(context);
            log(StringBuilderCache.release(sb));
        }
        this.LJ = context;
    }

    public LivePlatformPlayer(long j) {
        this.LIZ = j;
    }

    public static VideoEffectInitConfigBuilder LJFF(ILivePlayerClient iLivePlayerClient) {
        ILivePlatformPlayerService iLivePlatformPlayerService;
        VrEffectDownloader vrEffectDownloaderQ;
        if (C0ZLU.LIZ.getValue().booleanValue() || iLivePlayerClient == null || (iLivePlatformPlayerService = (ILivePlatformPlayerService) ServiceManager.getService(ILivePlatformPlayerService.class)) == null || (vrEffectDownloaderQ = iLivePlatformPlayerService.q()) == null) {
            return null;
        }
        return vrEffectDownloaderQ.LJ(iLivePlayerClient);
    }

    @Override // com.bytedance.android.live.platformplayer.api.ILivePlatformPlayer
    public final boolean LJJLIIIJLLLLLLLZ(EndReason.USER_CLOSE user_close) {
        ILivePlayerClient iLivePlayerClient;
        if (user_close == null || (iLivePlayerClient = this.LIZJ) == null || !iLivePlayerClient.isPlaying() || !LJJLIIIJLJLI() || !LJJZZI() || !this.LJFF || !Intrinsics.areEqual(user_close, EndReason.USER_CLOSE.INSTANCE)) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.android.live.platformplayer.api.ILivePlatformPlayer
    public final void LJJLIL(C1122604Kn params) {
        Intent intent;
        Intrinsics.checkNotNullParameter(params, "params");
        this.LJ = params.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("init activity context : ");
        sb.append(params.LIZ);
        log(StringBuilderCache.release(sb));
        Activity activity = (Activity) this.LJ;
        if (activity != null && (intent = activity.getIntent()) != null) {
            intent.putExtra("extra_smooth_leave", false);
        }
        this.LJFF = params.LIZIZ;
    }

    @Override // com.bytedance.android.live.platformplayer.api.ILivePlatformPlayer
    public final void log(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[player_context@");
        sb.append(hashCode());
        sb.append("][");
        sb.append(this.LIZ);
        sb.append("]:");
        sb.append(msg);
        ALogger.d("ttlive_logger_player_lifecycle", StringBuilderCache.release(sb));
    }

    @Override // com.bytedance.android.live.platformplayer.api.ILivePlatformPlayer
    public final void setSession(AbstractC904960ZVj session) {
        Intrinsics.checkNotNullParameter(session, "session");
        this.LJIIL = session;
        Iterator<T> it = this.LIZIZ.LIZ.values().iterator();
        while (it.hasNext()) {
            ((ILivePlatformPlayerController) it.next()).setSession(session);
        }
    }

    @Override // com.bytedance.android.live.platformplayer.api.ILivePlatformPlayer
    public final boolean LJJZZIII(Context context) {
        State currentState;
        if (this.LIZJ == null) {
            return true;
        }
        if (context != null && !Intrinsics.areEqual(context, this.LJ)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("remove player context failed! cur activity context : ");
            sb.append(this.LJ);
            sb.append(" ; fragment destroy context : ");
            sb.append(context);
            log(StringBuilderCache.release(sb));
            return false;
        }
        ILivePlayerClient iLivePlayerClient = this.LIZJ;
        if (iLivePlayerClient != null) {
            currentState = iLivePlayerClient.getCurrentState();
        } else {
            currentState = null;
        }
        if (!(currentState instanceof State.Released) && !(currentState instanceof State.Stopped)) {
            ILivePlatformPlayer.DefaultImpls.resetPlayer$default(this, true, true, null, 4, null);
        }
        log("set player client as null on fragment destroy");
        this.LIZJ = null;
        return true;
    }

    @Override // com.bytedance.android.live.platformplayer.api.ILivePlatformPlayer
    public final void LJJLJLI(Bundle bundle) {
        boolean z;
        boolean z2;
        C903530ZPw c903530ZPwContext;
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        boolean z3 = bundle.getBoolean("live.intent.extra.IS_PSEUDO_LIVING", false);
        if (bundle.getInt("live.intent.extra.ITEM_TYPE", 1) != 1) {
            z3 = false;
        }
        if (bundle.getInt("live.intent.extra.ITEM_TYPE", 1) == 15) {
            z = true;
        } else {
            z = false;
        }
        boolean z4 = bundle.getBoolean("live_player_stop_barrier", false);
        boolean z5 = !TextUtils.isEmpty(LiveBundleOptUtils.getStringBinderData(bundle, "live.intent.extra.PULL_SHARE_URL"));
        boolean z6 = bundle.getBoolean("share_player", z5);
        if (z5 && z6) {
            LivePlayerScene.LIZ.getClass();
            C0ZP5 c0zp5 = LivePlayerScene.LIZJ;
            ILivePlayerClient clientWithIdentifier = LIZJ().getClientWithIdentifier(String.valueOf(this.LIZ));
            if (clientWithIdentifier != null && Intrinsics.areEqual(clientWithIdentifier.context().LIZJ, c0zp5) && ((PlayerInnerDrawerConfig) this.LJIIJJI.getValue()).getLynxSharePlayerAdapter()) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (LivePlatformPlayerManager.getModularizationConfig().getEnableV2() && !z2) {
                LJJLIIIJJIZ(z);
                return;
            }
            if (clientWithIdentifier == null) {
                return;
            }
            if (z3) {
                clientWithIdentifier.stop();
                return;
            }
            clientWithIdentifier.setStopBarrier(z4);
            if (LJJZZI() || (!clientWithIdentifier.canShare()) || Intrinsics.areEqual(this.LIZJ, clientWithIdentifier)) {
                return;
            }
            if (!(clientWithIdentifier.getCurrentState() instanceof State.Playing)) {
                clientWithIdentifier.stop();
                return;
            }
            if (this.LIZJ != null) {
                log("cur use share player! release not need player client!");
                ILivePlayerClient iLivePlayerClient = this.LIZJ;
                if (iLivePlayerClient != null) {
                    iLivePlayerClient.stop();
                }
            }
            this.LIZLLL = true;
            this.LIZJ = clientWithIdentifier;
            clientWithIdentifier.setShouldDestroy(false);
            ILivePlayerClient iLivePlayerClient2 = this.LIZJ;
            if (iLivePlayerClient2 != null && (c903530ZPwContext = iLivePlayerClient2.context()) != null) {
                c903530ZPwContext.LIZIZ(LivePlayerScene.LIZIZ);
            }
            log("use shared player client");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:136:0x0288  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x02b5 A[Catch: Exception -> 0x049f, TryCatch #0 {Exception -> 0x049f, blocks: (B:90:0x0188, B:92:0x018e, B:94:0x0194, B:96:0x01c5, B:99:0x01cd, B:101:0x01de, B:104:0x01e6, B:106:0x01f3, B:109:0x01fb, B:111:0x0207, B:114:0x020f, B:116:0x0218, B:118:0x0222, B:121:0x022a, B:123:0x0235, B:125:0x023f, B:128:0x0247, B:132:0x0267, B:134:0x027b, B:135:0x0284, B:143:0x02af, B:145:0x02b5, B:146:0x02b8, B:151:0x02c2, B:154:0x02ce, B:155:0x02d4, B:142:0x029d), top: B:250:0x0188 }] */
    /* JADX WARN: Removed duplicated region for block: B:148:0x02be  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x02bf  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x02cc  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x02d4 A[Catch: Exception -> 0x049f, TRY_LEAVE, TryCatch #0 {Exception -> 0x049f, blocks: (B:90:0x0188, B:92:0x018e, B:94:0x0194, B:96:0x01c5, B:99:0x01cd, B:101:0x01de, B:104:0x01e6, B:106:0x01f3, B:109:0x01fb, B:111:0x0207, B:114:0x020f, B:116:0x0218, B:118:0x0222, B:121:0x022a, B:123:0x0235, B:125:0x023f, B:128:0x0247, B:132:0x0267, B:134:0x027b, B:135:0x0284, B:143:0x02af, B:145:0x02b5, B:146:0x02b8, B:151:0x02c2, B:154:0x02ce, B:155:0x02d4, B:142:0x029d), top: B:250:0x0188 }] */
    /* JADX WARN: Removed duplicated region for block: B:158:0x02dd A[Catch: Exception -> 0x049d, TryCatch #1 {Exception -> 0x049d, blocks: (B:71:0x0137, B:79:0x0152, B:81:0x015e, B:86:0x017c, B:156:0x02d9, B:158:0x02dd, B:159:0x02e0, B:161:0x02e4, B:165:0x02f1, B:169:0x02fb, B:171:0x034d, B:83:0x0164, B:85:0x0174), top: B:251:0x0137 }] */
    /* JADX WARN: Removed duplicated region for block: B:161:0x02e4 A[Catch: Exception -> 0x049d, TryCatch #1 {Exception -> 0x049d, blocks: (B:71:0x0137, B:79:0x0152, B:81:0x015e, B:86:0x017c, B:156:0x02d9, B:158:0x02dd, B:159:0x02e0, B:161:0x02e4, B:165:0x02f1, B:169:0x02fb, B:171:0x034d, B:83:0x0164, B:85:0x0174), top: B:251:0x0137 }] */
    /* JADX WARN: Removed duplicated region for block: B:172:0x0356  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x0377  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x041b A[Catch: Exception -> 0x049b, TryCatch #2 {Exception -> 0x049b, blocks: (B:173:0x0358, B:175:0x035e, B:177:0x0366, B:178:0x036a, B:182:0x0379, B:183:0x037b, B:185:0x038f, B:187:0x0399, B:189:0x03aa, B:191:0x03b2, B:192:0x03b6, B:194:0x03c6, B:196:0x03d0, B:198:0x03e2, B:200:0x03ea, B:201:0x03ee, B:202:0x03f4, B:204:0x03fa, B:206:0x0408, B:208:0x040e, B:210:0x041b, B:211:0x042b, B:213:0x0433, B:215:0x043b, B:217:0x0443, B:231:0x046a, B:233:0x0476, B:219:0x044b, B:221:0x0453, B:234:0x0479), top: B:253:0x0358 }] */
    /* JADX WARN: Removed duplicated region for block: B:224:0x045c  */
    /* JADX WARN: Removed duplicated region for block: B:230:0x0468 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:237:0x0494  */
    /* JADX WARN: Removed duplicated region for block: B:239:0x0499 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00ac A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00ad  */
    @Override // com.bytedance.android.live.platformplayer.api.ILivePlatformPlayer
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJL(android.os.Bundle r33) {
        /*
            Method dump skipped, instructions count: 1225
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.platformplayer.LivePlatformPlayer.LJL(android.os.Bundle):boolean");
    }

    public final int LIZIZ(Bundle bundle, IBaseStreamUrl iBaseStreamUrl) {
        String string;
        if (iBaseStreamUrl != null && iBaseStreamUrl.isCompoundScene()) {
            return 1;
        }
        if (iBaseStreamUrl == null && bundle != null && (string = bundle.getString("live.intent.extra.PULL_ORIGIN_STREAM_URL_JSON")) != null && PlayerTextureRenderConfigHelper.canDisableInnerPrePull() && StringsKt__StringsKt.contains$default((CharSequence) string, (CharSequence) "\"kind\":2", false, 2, (Object) null)) {
            return 1;
        }
        if ((LJJZZI() && !PlayerTextureRenderConfigHelper.INSTANCE.canDisableInShared()) || !PlayerTextureRenderConfigHelper.canDisableInnerPrePull()) {
            return 0;
        }
        return 2;
    }

    @Override // com.bytedance.android.live.platformplayer.api.ILivePlatformPlayer
    public final boolean LJJLJ(String resolution, RoomSession session) {
        int i;
        Intrinsics.checkNotNullParameter(resolution, "resolution");
        Intrinsics.checkNotNullParameter(session, "session");
        LiveRequest.Builder builder = new LiveRequest.Builder();
        builder.streamData(session.LJFF());
        builder.getClass();
        builder.LIZIZ = resolution;
        builder.LJIILJJIL = LIZIZ(session.LIZIZ, session.LJJJJZ);
        builder.LIZJ(C0ZTC.LIZ(session.LJIILLIIL));
        LiveRequest liveRequestBuild = builder.build();
        StreamUrl streamUrl = session.LJJJJZ;
        if (streamUrl != null) {
            i = streamUrl.vrType;
        } else {
            i = session.LIZIZ.getInt("live.intent.extra.VR_ROOM_TYPE", 0);
        }
        liveRequestBuild.LJJIFFI = i;
        liveRequestBuild.LJJIII = LJFF(this.LIZJ);
        ILivePlayerClient iLivePlayerClient = this.LIZJ;
        if (iLivePlayerClient == null) {
            return false;
        }
        return iLivePlayerClient.prePrepare(liveRequestBuild);
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x0079 A[PHI: r0
      0x0079: PHI (r0v11 java.lang.String) = (r0v10 java.lang.String), (r0v25 java.lang.String) binds: [B:37:0x0076, B:34:0x006f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0089  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJI(android.os.Bundle r14, java.lang.String r15) {
        /*
            Method dump skipped, instructions count: 255
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.platformplayer.LivePlatformPlayer.LJI(android.os.Bundle, java.lang.String):void");
    }

    @Override // com.bytedance.android.live.platformplayer.api.ILivePlatformPlayer
    public final boolean LJJLIIIJJI(Context context, Bundle bundle) {
        Context contextLJLIIL;
        ILivePlayerClient iLivePlayerClient;
        Intrinsics.checkNotNullParameter(context, "context");
        ILivePlatformPlayer iLivePlatformPlayerCurRoomPlayer = LivePlatformPlayerManager.INSTANCE.curRoomPlayer();
        if (iLivePlatformPlayerCurRoomPlayer != null) {
            contextLJLIIL = iLivePlatformPlayerCurRoomPlayer.LJLIIL();
        } else {
            contextLJLIIL = null;
        }
        boolean zAreEqual = Intrinsics.areEqual(contextLJLIIL, context);
        boolean zPreCreateSurface = false;
        if (bundle != null && this.LIZ > 0) {
            if (!zAreEqual) {
                int i = bundle.getInt("live.intent.extra.ITEM_TYPE", -1);
                if (14 != i && 15 != i && 16 != i) {
                    LJJLJLI(bundle);
                    if (LJJZZI()) {
                        return false;
                    }
                    if (!Intrinsics.areEqual("type_with_feed", bundle.getString("live.intent.extra.EXTRA_USER_ACTION_ENTER_ROOM_TYPE")) && !Intrinsics.areEqual("type_no_feed", bundle.getString("live.intent.extra.EXTRA_USER_ACTION_ENTER_ROOM_TYPE"))) {
                        return false;
                    }
                    log("pre create surface");
                    boolean z = true;
                    if (bundle.getInt("live.intent.extra.ITEM_TYPE", 1) != 15) {
                        z = false;
                    }
                    LJJLIIIJJIZ(z);
                    ILivePlayerClient iLivePlayerClient2 = this.LIZJ;
                    if (iLivePlayerClient2 != null && (zPreCreateSurface = iLivePlayerClient2.preCreateSurface(context)) && (iLivePlayerClient = this.LIZJ) != null) {
                        IPlayerFeature.LIZ.getClass();
                        iLivePlayerClient.registerPlayerFeature(IPlayerFeature.Companion.LIZIZ("pre_create_surface"));
                    }
                    if (!bundle.getBoolean("live.intent.extra.EXTRA_LIVE_PRE_PULL_STREAM")) {
                        bundle.putBoolean("live.intent.extra.EXTRA_LIVE_PRE_PULL_STREAM", zPreCreateSurface);
                    }
                }
                return zPreCreateSurface;
            }
        } else {
            if (zAreEqual) {
            }
            return false;
        }
        log("same context !skip pre create surface!");
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0071  */
    @Override // com.bytedance.android.live.platformplayer.api.ILivePlatformPlayer
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJZ(com.bytedance.android.livesdk.room.data.EndReason r5, boolean r6) {
        /*
            Method dump skipped, instructions count: 315
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.platformplayer.LivePlatformPlayer.LJJZ(com.bytedance.android.livesdk.room.data.EndReason, boolean):void");
    }

    public final C903750ZQs LIZ(long j, boolean z, boolean z2) {
        PlayerClientType playerClientType;
        IRenderView.RenderViewType renderViewType;
        if (z) {
            playerClientType = PlayerClientType.FIRST_SHOW;
        } else {
            playerClientType = PlayerClientType.NORMAL;
        }
        if (this.LJI == null) {
            LivePlayerScene.LIZ.getClass();
            this.LJI = new C903750ZQs(LivePlayerScene.LIZIZ, String.valueOf(j), playerClientType, true, true, false, null, false, 976);
        }
        if (z2) {
            renderViewType = IRenderView.RenderViewType.SURFACE_VIEW;
        } else {
            renderViewType = IRenderView.RenderViewType.TEXTURE_VIEW;
        }
        C903750ZQs c903750ZQs = this.LJI;
        if (c903750ZQs != null) {
            Intrinsics.checkNotNullParameter(renderViewType, "<set-?>");
            c903750ZQs.LJII = renderViewType;
        }
        C903750ZQs c903750ZQs2 = this.LJI;
        if (c903750ZQs2 == null) {
            LivePlayerScene.LIZ.getClass();
            return new C903750ZQs(LivePlayerScene.LIZIZ, String.valueOf(j), playerClientType, true, true, false, renderViewType, false, 848);
        }
        return c903750ZQs2;
    }

    @Override // com.bytedance.android.live.platformplayer.api.ILivePlatformPlayer
    public final boolean LJJLL(LiveMode streamType, boolean z, boolean z2, boolean z3, boolean z4) {
        boolean z5;
        boolean z6;
        ILivePlayerClient iLivePlayerClient;
        Intrinsics.checkNotNullParameter(streamType, "streamType");
        if (!LIVE_DETAIL_SURFACEVIEW.INSTANCE.getValue().booleanValue() ? !(!LJJZZI() || streamType == LiveMode.AUDIO || !z || !z2 || z4) : !(!LJJZZI() || streamType == LiveMode.AUDIO || !z || !z2)) {
            z5 = true;
        } else {
            z5 = false;
        }
        if (z3 || ((iLivePlayerClient = this.LIZJ) != null && !iLivePlayerClient.isRtsStream())) {
            z6 = true;
        } else {
            z6 = false;
        }
        if (z5 && z6) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.live.platformplayer.api.ILivePlatformPlayer
    public final LivePlayerView LJJLIIJ(Context context, long j, boolean z, boolean z2, boolean z3, boolean z4) {
        IRenderView renderView;
        InterfaceC903120ZOh interfaceC903120ZOhMultiRenderController;
        ILivePlayerClient iLivePlayerClient;
        InterfaceC903780ZQv extraRenderView;
        IRenderView renderView2;
        View selfView;
        Intrinsics.checkNotNullParameter(context, "context");
        if (z2) {
            ILivePlayerClient iLivePlayerClient2 = this.LIZJ;
            if (iLivePlayerClient2 != null) {
                renderView = iLivePlayerClient2.getRenderView();
            } else {
                renderView = null;
            }
            if (!(renderView instanceof SurfaceView) && !z3) {
                ILivePlayerClient iLivePlayerClient3 = this.LIZJ;
                if (iLivePlayerClient3 != null && (renderView2 = iLivePlayerClient3.getRenderView()) != null && (selfView = renderView2.getSelfView()) != null) {
                    selfView.setVisibility(8);
                }
                ILivePlayerClient iLivePlayerClient4 = this.LIZJ;
                if (iLivePlayerClient4 != null && (interfaceC903120ZOhMultiRenderController = iLivePlayerClient4.multiRenderController()) != null && interfaceC903120ZOhMultiRenderController.isEnable() && (iLivePlayerClient = this.LIZJ) != null && (extraRenderView = iLivePlayerClient.getExtraRenderView()) != null) {
                    extraRenderView.setVisibility(8);
                }
            }
        }
        C903750ZQs c903750ZQsLIZ = LIZ(j, false, z);
        if (LJJZZI() && z && !z2) {
            IRenderView.RenderViewType renderViewType = IRenderView.RenderViewType.TEXTURE_VIEW;
            Intrinsics.checkNotNullParameter(renderViewType, "<set-?>");
            c903750ZQsLIZ.LJII = renderViewType;
        }
        c903750ZQsLIZ.LJ = LJJLIIIJJIZ(false);
        c903750ZQsLIZ.LJI = z4;
        LivePlayerView livePlayerView = new LivePlayerView(context, c903750ZQsLIZ);
        if (((PlayerInnerDrawerConfig) this.LJIIJJI.getValue()).getPlatformLeakOptimize()) {
            this.LJIIIZ = new WeakReference<>(livePlayerView);
            return livePlayerView;
        }
        this.LJIIJ = livePlayerView;
        return livePlayerView;
    }
}
