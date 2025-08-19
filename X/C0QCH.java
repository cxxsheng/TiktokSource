package X;

import com.byted.mgl.merge.local.BuildConfig;
import com.bytedance.android.live.platformplayer.LivePlatformPlayerManager;
import com.bytedance.android.live.platformplayer.layout.ILivePlayerLayoutManager;
import com.bytedance.android.live.platformplayer.layout.ILivePlayerPosition;
import com.bytedance.android.live.platformplayer.layout.LivePlayerLayoutContext;
import com.bytedance.android.live.player.api.LivePlayer;
import com.bytedance.android.livesdk.chatroom.utils.VrUtils;
import com.bytedance.android.livesdk.player.game.layout.GameMultiRenderLayout;
import com.bytedance.android.livesdk.player.layout.DefaultLivePlayerLayoutManager;
import com.bytedance.android.livesdk.player.layout.GameExtraLivePlayerLayoutManager;
import com.bytedance.android.livesdk.player.layout.GameLivePlayerLayoutManager;
import com.bytedance.android.livesdk.player.layout.MiniPlayPlayerLayoutManager;
import com.bytedance.android.livesdk.player.layout.MultiLinkLivePlayerLayoutManager;
import com.bytedance.android.livesdk.player.layout.RevenuePlayerLayoutManager;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.model.PlayerMainApplyConfig;
import com.bytedance.android.livesdkapi.model.PlayerVrConfig;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0QCH, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0QCH {
    public static List LIZ() {
        return CollectionsKt__CollectionsKt.mutableListOf(new RevenuePlayerLayoutManager(), new MultiLinkLivePlayerLayoutManager(), new MiniPlayPlayerLayoutManager(), new ILivePlayerLayoutManager() { // from class: X.0QBf
            public ILivePlayerPosition a;
            public boolean b;

            @Override // com.bytedance.android.live.platformplayer.layout.ILivePlayerLayoutManager
            public final void LIZ() {
            }

            @Override // com.bytedance.android.live.platformplayer.layout.ILivePlayerLayoutManager
            public final String getLayoutName() {
                return "mini_game";
            }

            @Override // com.bytedance.android.live.platformplayer.layout.ILivePlayerLayoutManager
            public final void onLayout(ByteBuffer byteBuffer, LivePlayerLayoutContext layoutContext, String from) {
                Intrinsics.checkNotNullParameter(layoutContext, "layoutContext");
                Intrinsics.checkNotNullParameter(from, "from");
            }

            @Override // com.bytedance.android.live.platformplayer.layout.ILivePlayerLayoutManager
            public final void reset() {
                this.a = null;
            }

            @Override // com.bytedance.android.live.platformplayer.layout.ILivePlayerLayoutManager
            public final boolean shouldDeal(ByteBuffer byteBuffer, LivePlayerLayoutContext layoutContext) {
                Intrinsics.checkNotNullParameter(layoutContext, "layoutContext");
                return false;
            }

            @Override // com.bytedance.android.live.platformplayer.layout.ILivePlayerLayoutManager
            public final void init(ILivePlayerPosition playPosition) {
                Intrinsics.checkNotNullParameter(playPosition, "playPosition");
                this.a = playPosition;
            }

            /* JADX WARN: Removed duplicated region for block: B:34:0x008b  */
            /* JADX WARN: Removed duplicated region for block: B:40:0x0099  */
            @Override // com.bytedance.android.live.platformplayer.layout.ILivePlayerLayoutManager
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final boolean shouldDeal(java.lang.String r8, com.bytedance.android.live.platformplayer.layout.LivePlayerLayoutContext r9) {
                /*
                    r7 = this;
                    java.lang.String r0 = "layoutContext"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
                    r5 = 0
                    if (r8 != 0) goto L9
                    return r5
                L9:
                    int r0 = r9.getVideoWidth()
                    if (r0 == 0) goto L9b
                    int r0 = r9.getVideoHeight()
                    if (r0 == 0) goto L9b
                    boolean r0 = r9.isFoldScreen()
                    if (r0 == 0) goto L1c
                    return r5
                L1c:
                    int r1 = r9.getVideoWidth()
                    int r0 = r9.getVideoHeight()
                    if (r1 <= r0) goto L27
                    return r5
                L27:
                    com.bytedance.android.livesdk.config.LIVE_MG_AUDIENCE_LAYOUT_OPT r0 = com.bytedance.android.livesdk.config.LIVE_MG_AUDIENCE_LAYOUT_OPT.INSTANCE
                    java.lang.Object r0 = r0.getValue()
                    java.lang.Boolean r0 = (java.lang.Boolean) r0
                    boolean r0 = r0.booleanValue()
                    if (r0 != 0) goto L36
                    return r5
                L36:
                    java.lang.String r2 = "key_game_in_cast"
                    r0 = 2
                    r6 = 0
                    boolean r0 = kotlin.text.StringsKt.contains$default(r8, r2, r5, r0, r6)
                    if (r0 == 0) goto L65
                    org.json.JSONObject r0 = new org.json.JSONObject     // Catch: java.lang.Throwable -> L59
                    r0.<init>(r8)     // Catch: java.lang.Throwable -> L59
                    org.json.JSONObject r1 = new org.json.JSONObject     // Catch: java.lang.Throwable -> L59
                    java.lang.String r0 = com.bytedance.mt.protector.impl.JSONObjectProtectorUtils.getString(r0, r2)     // Catch: java.lang.Throwable -> L59
                    r1.<init>(r0)     // Catch: java.lang.Throwable -> L59
                    java.lang.String r0 = "key_mg_in_cast"
                    boolean r0 = com.bytedance.mt.protector.impl.JSONObjectProtectorUtils.getBoolean(r1, r0)     // Catch: java.lang.Throwable -> L59
                    java.lang.Boolean r4 = java.lang.Boolean.valueOf(r0)     // Catch: java.lang.Throwable -> L59
                    goto L66
                L59:
                    r4 = move-exception
                    java.lang.String r3 = "java/lang/Throwable"
                    java.lang.String r2 = "1"
                    java.lang.String r1 = "c.b.a.li.pl.lay.MiniGameLivePlayerLayoutManager"
                    java.lang.String r0 = "isincas"
                    com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
                L65:
                    r4 = r6
                L66:
                    X.04YG r3 = com.bytedance.android.livesdk.chatroom.RoomContext.R9
                    r1 = 0
                    r0 = 3
                    com.bytedance.android.livesdk.chatroom.RoomContext r0 = X.C04YG.LIZLLL(r3, r6, r1, r0)
                    if (r0 == 0) goto L7d
                    X.06ep r0 = r0.nl1()
                    if (r0 == 0) goto L7d
                    java.lang.Object r6 = r0.getValue()
                    X.0s7D r6 = (X.InterfaceC1618680s7D) r6
                L7d:
                    boolean r0 = r6 instanceof X.InterfaceC1618680s7D
                    if (r0 == 0) goto L99
                    if (r6 == 0) goto L99
                    r0 = 9
                    boolean r1 = r6.oe(r0)
                L89:
                    if (r4 == 0) goto L91
                    boolean r0 = r4.booleanValue()
                    r7.b = r0
                L91:
                    boolean r0 = r7.b
                    if (r0 != 0) goto L97
                    if (r1 == 0) goto L9b
                L97:
                    r5 = 1
                    return r5
                L99:
                    r1 = 0
                    goto L89
                L9b:
                    return r5
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C670400QBf.shouldDeal(java.lang.String, com.bytedance.android.live.platformplayer.layout.LivePlayerLayoutContext):boolean");
            }

            @Override // com.bytedance.android.live.platformplayer.layout.ILivePlayerLayoutManager
            public final void onLayout(String str, LivePlayerLayoutContext layoutContext, String from) {
                ILivePlayerPosition iLivePlayerPosition;
                Intrinsics.checkNotNullParameter(layoutContext, "layoutContext");
                Intrinsics.checkNotNullParameter(from, "from");
                if (this.b && (iLivePlayerPosition = this.a) != null && layoutContext.getVideoWidth() != 0 && layoutContext.getVideoHeight() != 0) {
                    Pair pair = TuplesKt.to(Float.valueOf(layoutContext.getVideoHeight() / layoutContext.getVideoWidth()), Float.valueOf(layoutContext.getContainerHeight() / layoutContext.getContainerWidth()));
                    float fFloatValue = ((Number) pair.getFirst()).floatValue();
                    float fFloatValue2 = ((Number) pair.getSecond()).floatValue();
                    if (!layoutContext.isPad() && fFloatValue > fFloatValue2) {
                        iLivePlayerPosition.setScaleType(2);
                        iLivePlayerPosition.setGravity(17);
                    } else {
                        iLivePlayerPosition.setScaleType(0);
                        iLivePlayerPosition.setGravity(17);
                    }
                    iLivePlayerPosition.requestLayout(from);
                }
            }
        }, new ILivePlayerLayoutManager() { // from class: X.0ZOW
            public ILivePlayerPosition a;

            @Override // com.bytedance.android.live.platformplayer.layout.ILivePlayerLayoutManager
            public final void LIZ() {
            }

            @Override // com.bytedance.android.live.platformplayer.layout.ILivePlayerLayoutManager
            public final String getLayoutName() {
                return "vr";
            }

            @Override // com.bytedance.android.live.platformplayer.layout.ILivePlayerLayoutManager
            public final void onLayout(ByteBuffer byteBuffer, LivePlayerLayoutContext layoutContext, String from) {
                Intrinsics.checkNotNullParameter(layoutContext, "layoutContext");
                Intrinsics.checkNotNullParameter(from, "from");
            }

            @Override // com.bytedance.android.live.platformplayer.layout.ILivePlayerLayoutManager
            public final void reset() {
            }

            @Override // com.bytedance.android.live.platformplayer.layout.ILivePlayerLayoutManager
            public final boolean shouldDeal(ByteBuffer byteBuffer, LivePlayerLayoutContext layoutContext) {
                Intrinsics.checkNotNullParameter(layoutContext, "layoutContext");
                return false;
            }

            @Override // com.bytedance.android.live.platformplayer.layout.ILivePlayerLayoutManager
            public final void init(ILivePlayerPosition playPosition) {
                Intrinsics.checkNotNullParameter(playPosition, "playPosition");
                this.a = playPosition;
            }

            @Override // com.bytedance.android.live.platformplayer.layout.ILivePlayerLayoutManager
            public final boolean shouldDeal(String str, LivePlayerLayoutContext layoutContext) {
                ILivePlayerClient playerClient;
                Intrinsics.checkNotNullParameter(layoutContext, "layoutContext");
                if (!((PlayerVrConfig) LivePlayer.playerService().getConfig(PlayerVrConfig.class)).LJFF() || (playerClient = layoutContext.getPlayerClient()) == null || !playerClient.isVrLive()) {
                    return false;
                }
                return true;
            }

            @Override // com.bytedance.android.live.platformplayer.layout.ILivePlayerLayoutManager
            public final void onLayout(String str, LivePlayerLayoutContext layoutContext, String from) {
                int i;
                Intrinsics.checkNotNullParameter(layoutContext, "layoutContext");
                Intrinsics.checkNotNullParameter(from, "from");
                ILivePlayerPosition iLivePlayerPosition = this.a;
                if (iLivePlayerPosition != null) {
                    ILivePlayerClient currentClient = LivePlatformPlayerManager.getCurrentClient();
                    if (currentClient != null && currentClient.isVrLive() && VrUtils.LJ()) {
                        i = BuildConfig.VERSION_CODE;
                    } else {
                        i = 5;
                    }
                    iLivePlayerPosition.setScaleType(i);
                    iLivePlayerPosition.requestLayout(from);
                }
            }
        }, new ILivePlayerLayoutManager() { // from class: X.0ZOc
            public final C903080ZOd a;
            public ILivePlayerPosition b;

            @Override // com.bytedance.android.live.platformplayer.layout.ILivePlayerLayoutManager
            public final String getLayoutName() {
                return "game_universal";
            }

            @Override // com.bytedance.android.live.platformplayer.layout.ILivePlayerLayoutManager
            public final void onLayout(ByteBuffer byteBuffer, LivePlayerLayoutContext layoutContext, String from) {
                Intrinsics.checkNotNullParameter(layoutContext, "layoutContext");
                Intrinsics.checkNotNullParameter(from, "from");
            }

            @Override // com.bytedance.android.live.platformplayer.layout.ILivePlayerLayoutManager
            public final void reset() {
                this.b = null;
            }

            @Override // com.bytedance.android.live.platformplayer.layout.ILivePlayerLayoutManager
            public final boolean shouldDeal(ByteBuffer byteBuffer, LivePlayerLayoutContext layoutContext) {
                Intrinsics.checkNotNullParameter(layoutContext, "layoutContext");
                return false;
            }

            {
                C903080ZOd c903080ZOd = new C903080ZOd();
                GameMultiRenderLayout gameMultiRenderLayout = new GameMultiRenderLayout();
                ((ArrayList) c903080ZOd.LIZ).add(new C903100ZOf(gameMultiRenderLayout));
                this.a = c903080ZOd;
            }

            @Override // com.bytedance.android.live.platformplayer.layout.ILivePlayerLayoutManager
            public final void LIZ() {
                if (C2083107z8.LIZ.getValue().LIZ()) {
                    this.a.LIZ();
                }
            }

            @Override // com.bytedance.android.live.platformplayer.layout.ILivePlayerLayoutManager
            public final void init(ILivePlayerPosition playPosition) {
                Intrinsics.checkNotNullParameter(playPosition, "playPosition");
                this.b = playPosition;
            }

            @Override // com.bytedance.android.live.platformplayer.layout.ILivePlayerLayoutManager
            public final boolean shouldDeal(String str, LivePlayerLayoutContext layoutContext) {
                Intrinsics.checkNotNullParameter(layoutContext, "layoutContext");
                return this.a.LIZJ(str, layoutContext);
            }

            @Override // com.bytedance.android.live.platformplayer.layout.ILivePlayerLayoutManager
            public final void onLayout(String str, LivePlayerLayoutContext layoutContext, String from) {
                PlayerMainApplyConfig playerMainApplyConfigLIZIZ;
                ILivePlayerPosition iLivePlayerPosition;
                Intrinsics.checkNotNullParameter(layoutContext, "layoutContext");
                Intrinsics.checkNotNullParameter(from, "from");
                if ((!layoutContext.isFoldScreenFullType() || !C0ZLH.LIZ.getValue().booleanValue() || !Intrinsics.areEqual(from, "onConfigurationChanged")) && (playerMainApplyConfigLIZIZ = this.a.LIZIZ(str, layoutContext, null, from)) != null && (iLivePlayerPosition = this.b) != null) {
                    iLivePlayerPosition.setScaleType(1);
                    iLivePlayerPosition.setGravity(51);
                    iLivePlayerPosition.setWidth(playerMainApplyConfigLIZIZ.getContainerVideoWidth());
                    iLivePlayerPosition.setHeight(playerMainApplyConfigLIZIZ.getContainerVideoHeight());
                    iLivePlayerPosition.setLeft(playerMainApplyConfigLIZIZ.getContainerLeftMargin());
                    iLivePlayerPosition.setTop(playerMainApplyConfigLIZIZ.LJI);
                    iLivePlayerPosition.requestLayout(from);
                }
            }
        }, new GameExtraLivePlayerLayoutManager(), new GameLivePlayerLayoutManager(), new ILivePlayerLayoutManager() { // from class: X.0QCI
            public ILivePlayerPosition a;

            @Override // com.bytedance.android.live.platformplayer.layout.ILivePlayerLayoutManager
            public final void LIZ() {
            }

            @Override // com.bytedance.android.live.platformplayer.layout.ILivePlayerLayoutManager
            public final String getLayoutName() {
                return "vs_room";
            }

            @Override // com.bytedance.android.live.platformplayer.layout.ILivePlayerLayoutManager
            public final void onLayout(ByteBuffer byteBuffer, LivePlayerLayoutContext layoutContext, String from) {
                Intrinsics.checkNotNullParameter(layoutContext, "layoutContext");
                Intrinsics.checkNotNullParameter(from, "from");
            }

            @Override // com.bytedance.android.live.platformplayer.layout.ILivePlayerLayoutManager
            public final void reset() {
                this.a = null;
            }

            @Override // com.bytedance.android.live.platformplayer.layout.ILivePlayerLayoutManager
            public final boolean shouldDeal(ByteBuffer byteBuffer, LivePlayerLayoutContext layoutContext) {
                Intrinsics.checkNotNullParameter(layoutContext, "layoutContext");
                return false;
            }

            @Override // com.bytedance.android.live.platformplayer.layout.ILivePlayerLayoutManager
            public final void init(ILivePlayerPosition playPosition) {
                Intrinsics.checkNotNullParameter(playPosition, "playPosition");
                this.a = playPosition;
            }

            @Override // com.bytedance.android.live.platformplayer.layout.ILivePlayerLayoutManager
            public final boolean shouldDeal(String str, LivePlayerLayoutContext layoutContext) {
                Intrinsics.checkNotNullParameter(layoutContext, "layoutContext");
                IRoom iRoom = layoutContext.LJIIJJI;
                if (iRoom != null) {
                    return iRoom.isMergeVSRoom();
                }
                return false;
            }

            /* JADX WARN: Removed duplicated region for block: B:20:0x0053  */
            @Override // com.bytedance.android.live.platformplayer.layout.ILivePlayerLayoutManager
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void onLayout(java.lang.String r9, com.bytedance.android.live.platformplayer.layout.LivePlayerLayoutContext r10, java.lang.String r11) {
                /*
                    r8 = this;
                    java.lang.String r0 = "layoutContext"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
                    java.lang.String r0 = "from"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r0)
                    com.bytedance.android.live.platformplayer.layout.ILivePlayerPosition r7 = r8.a
                    if (r7 == 0) goto L47
                    r1 = -1
                    r7.setWidth(r1)
                    r7.setHeight(r1)
                    int r0 = r10.getVideoWidth()
                    r6 = 1
                    r5 = 0
                    if (r0 == r1) goto L48
                    int r0 = r10.getVideoHeight()
                    if (r0 == r1) goto L48
                    boolean r0 = r10.isPortrait()
                    if (r0 == 0) goto L4f
                    int r0 = r10.getVideoWidth()
                    double r3 = (double) r0
                    int r0 = r10.getVideoHeight()
                    double r1 = (double) r0
                    int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
                    if (r0 <= 0) goto L53
                    int r0 = r10.getTopViewHeightPx()
                L3b:
                    r7.setScaleType(r5)
                    r7.setGravity(r6)
                    r7.setTop(r0)
                    r7.requestLayout(r11)
                L47:
                    return
                L48:
                    boolean r0 = r10.isPortrait()
                    if (r0 != 0) goto L53
                    goto L51
                L4f:
                    r6 = 17
                L51:
                    r0 = 0
                    goto L3b
                L53:
                    r6 = 17
                    r5 = 2
                    r0 = 0
                    goto L3b
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C0QCI.onLayout(java.lang.String, com.bytedance.android.live.platformplayer.layout.LivePlayerLayoutContext, java.lang.String):void");
            }
        }, new ILivePlayerLayoutManager() { // from class: X.0QCG
            public ILivePlayerPosition a;

            @Override // com.bytedance.android.live.platformplayer.layout.ILivePlayerLayoutManager
            public final void LIZ() {
            }

            @Override // com.bytedance.android.live.platformplayer.layout.ILivePlayerLayoutManager
            public final String getLayoutName() {
                return "fold_screen default";
            }

            @Override // com.bytedance.android.live.platformplayer.layout.ILivePlayerLayoutManager
            public final void reset() {
                this.a = null;
            }

            @Override // com.bytedance.android.live.platformplayer.layout.ILivePlayerLayoutManager
            public final void init(ILivePlayerPosition playPosition) {
                Intrinsics.checkNotNullParameter(playPosition, "playPosition");
                this.a = playPosition;
            }

            @Override // com.bytedance.android.live.platformplayer.layout.ILivePlayerLayoutManager
            public final boolean shouldDeal(ByteBuffer byteBuffer, LivePlayerLayoutContext layoutContext) {
                Intrinsics.checkNotNullParameter(layoutContext, "layoutContext");
                if (layoutContext.isFoldScreen() && layoutContext.isFoldScreenFullType()) {
                    return true;
                }
                return false;
            }

            @Override // com.bytedance.android.live.platformplayer.layout.ILivePlayerLayoutManager
            public final boolean shouldDeal(String str, LivePlayerLayoutContext layoutContext) {
                Intrinsics.checkNotNullParameter(layoutContext, "layoutContext");
                if (layoutContext.isFoldScreen() && layoutContext.isFoldScreenFullType()) {
                    return true;
                }
                return false;
            }

            public final void LIZIZ(String str, LivePlayerLayoutContext livePlayerLayoutContext) {
                int topViewHeightPx;
                ILivePlayerPosition iLivePlayerPosition = this.a;
                if (iLivePlayerPosition != null) {
                    int i = 1;
                    if (livePlayerLayoutContext.getVideoWidth() != -1 && livePlayerLayoutContext.getVideoHeight() != -1) {
                        if (livePlayerLayoutContext.isPortrait() && livePlayerLayoutContext.getVideoWidth() > livePlayerLayoutContext.getVideoHeight()) {
                            topViewHeightPx = livePlayerLayoutContext.getTopViewHeightPx();
                            iLivePlayerPosition.setWidth(-1);
                            iLivePlayerPosition.setHeight(-1);
                            iLivePlayerPosition.setGravity(i);
                            iLivePlayerPosition.setScaleType(0);
                            iLivePlayerPosition.setTop(topViewHeightPx);
                            iLivePlayerPosition.requestLayout(str);
                        }
                    } else {
                        if (livePlayerLayoutContext.isPortrait()) {
                        }
                        topViewHeightPx = 0;
                        iLivePlayerPosition.setWidth(-1);
                        iLivePlayerPosition.setHeight(-1);
                        iLivePlayerPosition.setGravity(i);
                        iLivePlayerPosition.setScaleType(0);
                        iLivePlayerPosition.setTop(topViewHeightPx);
                        iLivePlayerPosition.requestLayout(str);
                    }
                    i = 17;
                    topViewHeightPx = 0;
                    iLivePlayerPosition.setWidth(-1);
                    iLivePlayerPosition.setHeight(-1);
                    iLivePlayerPosition.setGravity(i);
                    iLivePlayerPosition.setScaleType(0);
                    iLivePlayerPosition.setTop(topViewHeightPx);
                    iLivePlayerPosition.requestLayout(str);
                }
            }

            @Override // com.bytedance.android.live.platformplayer.layout.ILivePlayerLayoutManager
            public final void onLayout(String str, LivePlayerLayoutContext layoutContext, String from) {
                Intrinsics.checkNotNullParameter(layoutContext, "layoutContext");
                Intrinsics.checkNotNullParameter(from, "from");
                LIZIZ(from, layoutContext);
            }

            @Override // com.bytedance.android.live.platformplayer.layout.ILivePlayerLayoutManager
            public final void onLayout(ByteBuffer byteBuffer, LivePlayerLayoutContext layoutContext, String from) {
                Intrinsics.checkNotNullParameter(layoutContext, "layoutContext");
                Intrinsics.checkNotNullParameter(from, "from");
                LIZIZ(from, layoutContext);
            }
        }, new ILivePlayerLayoutManager() { // from class: X.0QCF
            public ILivePlayerPosition a;

            @Override // com.bytedance.android.live.platformplayer.layout.ILivePlayerLayoutManager
            public final void LIZ() {
            }

            @Override // com.bytedance.android.live.platformplayer.layout.ILivePlayerLayoutManager
            public final String getLayoutName() {
                return "pad default";
            }

            @Override // com.bytedance.android.live.platformplayer.layout.ILivePlayerLayoutManager
            public final void reset() {
                this.a = null;
            }

            @Override // com.bytedance.android.live.platformplayer.layout.ILivePlayerLayoutManager
            public final void init(ILivePlayerPosition playPosition) {
                Intrinsics.checkNotNullParameter(playPosition, "playPosition");
                this.a = playPosition;
            }

            @Override // com.bytedance.android.live.platformplayer.layout.ILivePlayerLayoutManager
            public final boolean shouldDeal(String str, LivePlayerLayoutContext layoutContext) {
                Intrinsics.checkNotNullParameter(layoutContext, "layoutContext");
                return layoutContext.isPad();
            }

            @Override // com.bytedance.android.live.platformplayer.layout.ILivePlayerLayoutManager
            public final boolean shouldDeal(ByteBuffer byteBuffer, LivePlayerLayoutContext layoutContext) {
                Intrinsics.checkNotNullParameter(layoutContext, "layoutContext");
                return layoutContext.isPad();
            }

            public final void LIZIZ(String str, LivePlayerLayoutContext livePlayerLayoutContext) {
                int i;
                int topViewHeightPx;
                ILivePlayerPosition iLivePlayerPosition = this.a;
                if (iLivePlayerPosition != null) {
                    int i2 = 1;
                    if (livePlayerLayoutContext.getVideoWidth() != -1 && livePlayerLayoutContext.getVideoHeight() != -1) {
                        if (livePlayerLayoutContext.isPortrait()) {
                            if (livePlayerLayoutContext.getVideoWidth() > livePlayerLayoutContext.getVideoHeight()) {
                                topViewHeightPx = livePlayerLayoutContext.getTopViewHeightPx();
                                i = 0;
                                iLivePlayerPosition.setWidth(-1);
                                iLivePlayerPosition.setHeight(-1);
                                iLivePlayerPosition.setScaleType(i);
                                iLivePlayerPosition.setGravity(i2);
                                iLivePlayerPosition.setLeft(0);
                                iLivePlayerPosition.setTop(topViewHeightPx);
                                iLivePlayerPosition.requestLayout(str);
                            }
                            i = 2;
                            topViewHeightPx = 0;
                        } else {
                            i = 0;
                            topViewHeightPx = 0;
                        }
                    } else {
                        if (!livePlayerLayoutContext.isPortrait()) {
                            i = 0;
                            topViewHeightPx = 0;
                            iLivePlayerPosition.setWidth(-1);
                            iLivePlayerPosition.setHeight(-1);
                            iLivePlayerPosition.setScaleType(i);
                            iLivePlayerPosition.setGravity(i2);
                            iLivePlayerPosition.setLeft(0);
                            iLivePlayerPosition.setTop(topViewHeightPx);
                            iLivePlayerPosition.requestLayout(str);
                        }
                        i = 2;
                        topViewHeightPx = 0;
                    }
                    i2 = 17;
                    iLivePlayerPosition.setWidth(-1);
                    iLivePlayerPosition.setHeight(-1);
                    iLivePlayerPosition.setScaleType(i);
                    iLivePlayerPosition.setGravity(i2);
                    iLivePlayerPosition.setLeft(0);
                    iLivePlayerPosition.setTop(topViewHeightPx);
                    iLivePlayerPosition.requestLayout(str);
                }
            }

            @Override // com.bytedance.android.live.platformplayer.layout.ILivePlayerLayoutManager
            public final void onLayout(ByteBuffer byteBuffer, LivePlayerLayoutContext layoutContext, String from) {
                Intrinsics.checkNotNullParameter(layoutContext, "layoutContext");
                Intrinsics.checkNotNullParameter(from, "from");
                LIZIZ(from, layoutContext);
            }

            @Override // com.bytedance.android.live.platformplayer.layout.ILivePlayerLayoutManager
            public final void onLayout(String str, LivePlayerLayoutContext layoutContext, String from) {
                Intrinsics.checkNotNullParameter(layoutContext, "layoutContext");
                Intrinsics.checkNotNullParameter(from, "from");
                LIZIZ(from, layoutContext);
            }
        }, new DefaultLivePlayerLayoutManager());
    }
}
