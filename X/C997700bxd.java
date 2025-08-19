package X;

import android.content.Context;
import android.util.Range;
import android.view.View;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.locallife.aweme.groupon.guesslike.contain.play.CardPlayStrategy;
import com.bytedance.locallife.aweme.groupon.guesslike.contain.play.IGuessLikePlayStateListener;
import com.bytedance.locallife.aweme.groupon.guesslike.data.GuessLikeBizData;
import com.bytedance.locallife.aweme.groupon.guesslike.data.GuessLikeCardData;
import com.bytedance.locallife.aweme.groupon.guesslike.data.GuessLikeControlInfo;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.o.oplayer.DPlayerScene;
import com.ss.android.ugc.aweme.o.oplayer.client.player.DPlayerState;
import com.ss.android.ugc.aweme.o.oplayer.config.DClientConfig;
import com.ss.android.ugc.aweme.o.oplayer.modules.container.DVideoContainerModule;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.jvm.internal.AFLambdaS379S0000000_21;
import kotlin.jvm.internal.ALambdaS40S0010000_33;
import kotlin.jvm.internal.ALambdaS917S0100000_33;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* renamed from: X.0bxd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C997700bxd extends AbstractC997640bxX implements InterfaceC991150bn4 {
    public int e;
    public SmartImageView f;
    public FrameLayout g;
    public int h;
    public final C1682240tlj i;
    public Aweme j;
    public final boolean k;
    public volatile boolean l;

    /* renamed from: m, reason: collision with root package name */
    public final QUIManager f2777m;

    @Override // X.InterfaceC991150bn4
    public final boolean LJIL() {
        return this.i.hasBind();
    }

    @Override // X.InterfaceC991150bn4
    public final void stop() {
        this.i.stop();
    }

    @Override // X.InterfaceC991150bn4
    public final int LJ() {
        C996410bvY c996410bvY = this.b;
        if (c996410bvY != null) {
            return c996410bvY.b;
        }
        return 0;
    }

    @Override // X.InterfaceC991150bn4
    public final String getUniqueId() {
        String aid;
        Aweme aweme = this.j;
        if (aweme == null || (aid = aweme.getAid()) == null) {
            return "";
        }
        return aid;
    }

    @Override // X.InterfaceC991150bn4
    public final boolean isPlaying() {
        C09DR player;
        DPlayerState playerState;
        InterfaceC1684230tow interfaceC1684230tow = this.i.a;
        if (interfaceC1684230tow != null && (player = interfaceC1684230tow.getPlayer()) != null && (playerState = player.getPlayerState()) != null && playerState == DPlayerState.STATE_PLAYING) {
            return true;
        }
        return false;
    }

    @Override // X.AbstractC997640bxX, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() throws JSONException {
        super.onUnBind();
        this.a.d.LJFF(this);
        this.f2777m.unbind(DVideoContainerModule.class);
    }

    @Override // X.AbstractC997640bxX, X.InterfaceC997660bxZ
    public final void onViewDetachedFromWindow() throws JSONException {
        stop();
        this.a.d.LJFF(this);
        this.f2777m.unbind(DVideoContainerModule.class);
    }

    @Override // X.InterfaceC991150bn4
    public final int priority() {
        GuessLikeControlInfo controlInfo;
        GuessLikeCardData guessLikeCardData = this.d;
        if (guessLikeCardData != null && (controlInfo = guessLikeCardData.getControlInfo()) != null) {
            return controlInfo.getPlayPriority();
        }
        return 1000;
    }

    public final void U() {
        Aweme aweme = this.j;
        if (aweme != null) {
            QUIManager qUIManager = this.f2777m;
            C1687570tuK c1687570tuK = new C1687570tuK(aweme);
            c1687570tuK.b = TuplesKt.to(Float.valueOf(this.h), Float.valueOf(this.e));
            qUIManager.bind(DVideoContainerModule.class, c1687570tuK);
        }
    }

    @Override // X.InterfaceC991150bn4
    public final boolean LJIIL() {
        GuessLikeCardData guessLikeCardData;
        GuessLikeControlInfo controlInfo;
        GuessLikeCardData guessLikeCardData2;
        GuessLikeBizData bizData;
        C996410bvY c996410bvY;
        C992170boi c992170boi;
        CardPlayStrategy cardPlayStrategy = this.a.d.LJI;
        Intrinsics.checkNotNullParameter(cardPlayStrategy, "<this>");
        if ((cardPlayStrategy != CardPlayStrategy.ALL && cardPlayStrategy != CardPlayStrategy.ONLY_VIDEO) || (guessLikeCardData = this.d) == null || (controlInfo = guessLikeCardData.getControlInfo()) == null || !controlInfo.getAutoPlay() || (guessLikeCardData2 = this.d) == null || (bizData = guessLikeCardData2.getBizData()) == null || bizData.getVideoPlay() == null || ((c996410bvY = this.b) != null && (c992170boi = c996410bvY.a) != null && c992170boi.LJIIJJI)) {
            return false;
        }
        return true;
    }

    public final void V() {
        if (this.l) {
            return;
        }
        FrameLayout frameLayout = this.g;
        if (frameLayout != null) {
            C1682240tlj c1682240tlj = this.i;
            QUIManager uiManager = this.f2777m;
            Context context = frameLayout.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            c1682240tlj.getClass();
            Intrinsics.checkNotNullParameter(uiManager, "uiManager");
            DClientConfig.BuilderDSL builderDSL = new DClientConfig.BuilderDSL(DPlayerScene.NEARBY_DUAL);
            builderDSL.LJFF(AFLambdaS379S0000000_21.get$arr$(2));
            builderDSL.LIZ(new ALambdaS917S0100000_33(c1682240tlj, 125));
            DClientConfig dClientConfigLIZJ = builderDSL.LIZJ();
            uiManager.init(new DVideoContainerModule(dClientConfigLIZJ, dClientConfigLIZJ.LJ, dClientConfigLIZJ.LJFF), context);
            frameLayout.addView(uiManager.rootView(), -1, -1);
            c1682240tlj.e = frameLayout;
        }
        this.l = true;
    }

    @Override // X.AbstractC997640bxX
    public final void initView(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.f = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.r02);
        this.g = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.r1h);
        if (!this.k) {
            V();
        }
    }

    @Override // X.InterfaceC991150bn4
    public final Range<Float> LJIJJLI(Range<Float> curRange) {
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(curRange, "curRange");
        float height = r2[1] / getView().getHeight();
        int i = C1227770hwi.LIZIZ(this.f, getView())[1];
        SmartImageView smartImageView = this.f;
        if (smartImageView != null) {
            numValueOf = Integer.valueOf(smartImageView.getHeight());
        } else {
            numValueOf = null;
        }
        float fLIZIZ = (i + C547560LSt.LIZIZ(0, numValueOf)) / getView().getHeight();
        if (curRange.contains((Range<Float>) Float.valueOf(fLIZIZ))) {
            return new Range<>(Float.valueOf(height + ((fLIZIZ - height) * 0.7f)), Float.valueOf(fLIZIZ));
        }
        return new Range<>(Float.valueOf(height), Float.valueOf(height + ((fLIZIZ - height) * 0.3f)));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0086  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public C997700bxd(X.C991430bnW r8) {
        /*
            r7 = this;
            java.lang.String r0 = "context"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            r7.<init>(r8)
            X.0tlj r1 = new X.0tlj
            com.bytedance.locallife.aweme.groupon.guesslike.contain.play.GuessLikeFeedPlayStrategy r0 = r8.d
            r1.<init>(r7, r0)
            r7.i = r1
            java.lang.String r6 = r8.f2771m
            java.lang.String r0 = "scene"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            X.01dv r0 = X.C422801dv.LIZ
            java.lang.String r5 = "life_mall_video_opt"
            r4 = 0
            X.01dv r0 = X.C422801dv.LIZ     // Catch: java.lang.Throwable -> L6a
            r0.getClass()     // Catch: java.lang.Throwable -> L6a
            java.util.Map<X.01e4, java.lang.Object> r3 = X.C422801dv.LIZJ     // Catch: java.lang.Throwable -> L6a
            X.01e4 r0 = new X.01e4     // Catch: java.lang.Throwable -> L6a
            r0.<init>(r6, r5)     // Catch: java.lang.Throwable -> L6a
            boolean r0 = r3.containsKey(r0)     // Catch: java.lang.Throwable -> L6a
            if (r0 == 0) goto L42
            X.01e4 r0 = new X.01e4     // Catch: java.lang.Throwable -> L6a
            r0.<init>(r6, r5)     // Catch: java.lang.Throwable -> L6a
            java.util.LinkedHashMap r3 = (java.util.LinkedHashMap) r3     // Catch: java.lang.Throwable -> L6a
            java.lang.Object r1 = r3.get(r0)     // Catch: java.lang.Throwable -> L6a
            boolean r0 = r1 instanceof java.lang.Integer     // Catch: java.lang.Throwable -> L6a
            if (r0 != 0) goto L3f
            r1 = r4
        L3f:
            java.lang.Integer r1 = (java.lang.Integer) r1     // Catch: java.lang.Throwable -> L6a
            goto L89
        L42:
            com.google.gson.JsonElement r2 = X.C422801dv.LIZ(r6, r5)     // Catch: java.lang.Throwable -> L6a
            if (r2 == 0) goto L61
            com.google.gson.Gson r1 = X.C021T.LIZIZ()     // Catch: java.lang.Throwable -> L6a
            X.0bxe r0 = new X.0bxe     // Catch: java.lang.Throwable -> L6a
            r0.<init>()     // Catch: java.lang.Throwable -> L6a
            java.lang.reflect.Type r0 = r0.getType()     // Catch: java.lang.Throwable -> L6a
            java.lang.Object r1 = r1.fromJson(r2, r0)     // Catch: java.lang.Throwable -> L6a
            boolean r0 = r1 instanceof java.lang.Integer     // Catch: java.lang.Throwable -> L6a
            if (r0 != 0) goto L5e
            r1 = r4
        L5e:
            r4 = r1
            java.lang.Integer r4 = (java.lang.Integer) r4     // Catch: java.lang.Throwable -> L6a
        L61:
            X.01e4 r0 = new X.01e4     // Catch: java.lang.Throwable -> L6a
            r0.<init>(r6, r5)     // Catch: java.lang.Throwable -> L6a
            r3.put(r0, r4)     // Catch: java.lang.Throwable -> L6a
            goto L88
        L6a:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Throwable"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.b.lo.aw.groupon.gue.per1.exp1.lif34"
            java.lang.String r0 = "ena"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            java.lang.Object r0 = kotlin.ResultKt.createFailure(r4)
            kotlin.Result.m1866constructorimpl(r0)
            java.lang.Throwable r0 = kotlin.Result.m1869exceptionOrNullimpl(r0)
            if (r0 == 0) goto L9c
            com.bytedance.crash.Ensure.ensureNotReachHere(r0)
        L86:
            r0 = 0
            goto L92
        L88:
            r1 = r4
        L89:
            if (r1 == 0) goto L86
            int r1 = r1.intValue()
            r0 = 1
            if (r1 != r0) goto L86
        L92:
            r7.k = r0
            com.ss.android.ugc.aweme.kiwi.ui.QUIManager r0 = new com.ss.android.ugc.aweme.kiwi.ui.QUIManager
            r0.<init>()
            r7.f2777m = r0
            return
        L9c:
            kotlin.KotlinNothingValueException r0 = new kotlin.KotlinNothingValueException
            r0.<init>()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C997700bxd.<init>(X.0bnW):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x00b3  */
    @Override // X.AbstractC997640bxX
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void T(X.C996410bvY r8) {
        /*
            r7 = this;
            java.lang.String r0 = "model"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            X.0bnW r0 = r7.a
            int r1 = r0.LIZ()
            X.0boi r0 = r8.a
            r6 = 0
            if (r0 == 0) goto Le2
            com.bytedance.locallife.aweme.groupon.guesslike.view.component.BaseComponentView<? super X.0boi> r0 = r0.LIZJ
            if (r0 == 0) goto Le2
            int r0 = r0.getCardHorizontalMargin()
        L18:
            int r1 = r1 - r0
            r7.h = r1
            com.bytedance.locallife.aweme.groupon.guesslike.data.GuessLikeCardData r0 = r7.d
            r5 = 0
            if (r0 == 0) goto Ldf
            com.bytedance.locallife.aweme.groupon.guesslike.data.GuessLikeBizData r0 = r0.getBizData()
            if (r0 == 0) goto Ldf
            com.ss.android.ugc.aweme.feed.model.Video r2 = r0.getVideoPlay()
        L2a:
            com.bytedance.locallife.aweme.groupon.guesslike.data.GuessLikeCardData r0 = r7.d
            if (r0 == 0) goto Ldb
            if (r2 == 0) goto Ldb
            com.ss.android.ugc.aweme.feed.model.Aweme r1 = new com.ss.android.ugc.aweme.feed.model.Aweme
            r1.<init>()
            com.bytedance.locallife.aweme.groupon.guesslike.data.GuessLikeCardData r0 = r7.d
            if (r0 == 0) goto Ld8
            com.bytedance.locallife.aweme.groupon.guesslike.data.GuessLikeBizData r0 = r0.getBizData()
            if (r0 == 0) goto Ld8
            java.lang.String r0 = r0.getAid()
        L43:
            r1.setAid(r0)
            r1.setVideo(r2)
            r7.j = r1
        L4b:
            X.0tlj r0 = r7.i
            r0.g = r8
            com.bytedance.locallife.aweme.groupon.guesslike.data.GuessLikeCardData r0 = r7.d
            if (r0 == 0) goto Lb3
            com.bytedance.locallife.aweme.groupon.guesslike.data.GuessLikeControlInfo r0 = r0.getControlInfo()
            if (r0 == 0) goto Lb3
            double r0 = r0.getCoverRatio()
            java.lang.Double r0 = java.lang.Double.valueOf(r0)
            if (r0 == 0) goto Lb3
            com.bytedance.locallife.aweme.groupon.guesslike.data.GuessLikeCardData r0 = r7.d
            if (r0 == 0) goto Lb1
            com.bytedance.locallife.aweme.groupon.guesslike.data.GuessLikeControlInfo r0 = r0.getControlInfo()
            if (r0 == 0) goto Lb1
            double r0 = r0.getCoverRatio()
            java.lang.Double r0 = java.lang.Double.valueOf(r0)
        L75:
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            double r3 = r0.doubleValue()
            r1 = 0
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 <= 0) goto Lb3
            int r0 = r7.h
            double r2 = (double) r0
            com.bytedance.locallife.aweme.groupon.guesslike.data.GuessLikeCardData r0 = r7.d
            if (r0 == 0) goto L97
            com.bytedance.locallife.aweme.groupon.guesslike.data.GuessLikeControlInfo r0 = r0.getControlInfo()
            if (r0 == 0) goto L97
            double r0 = r0.getCoverRatio()
            java.lang.Double r5 = java.lang.Double.valueOf(r0)
        L97:
            kotlin.jvm.internal.Intrinsics.checkNotNull(r5)
            double r0 = r5.doubleValue()
            double r2 = r2 / r0
            int r1 = (int) r2
        La0:
            r7.e = r1
            android.widget.FrameLayout r0 = r7.g
            if (r0 == 0) goto La9
            X.C996820bwD.LJII(r1, r0)
        La9:
            boolean r0 = r7.k
            if (r0 != 0) goto Lb0
            r7.U()
        Lb0:
            return
        Lb1:
            r0 = r5
            goto L75
        Lb3:
            int r2 = r7.h
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r7.j
            if (r0 == 0) goto Ld6
            com.ss.android.ugc.aweme.feed.model.Video r0 = r0.getVideo()
            if (r0 == 0) goto Ld6
            int r1 = r0.getWidth()
        Lc3:
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r7.j
            if (r0 == 0) goto Ld1
            com.ss.android.ugc.aweme.feed.model.Video r0 = r0.getVideo()
            if (r0 == 0) goto Ld1
            int r6 = r0.getHeight()
        Ld1:
            int r1 = X.C994190bry.LIZIZ(r2, r1, r6)
            goto La0
        Ld6:
            r1 = 0
            goto Lc3
        Ld8:
            r0 = r5
            goto L43
        Ldb:
            r7.j = r5
            goto L4b
        Ldf:
            r2 = r5
            goto L2a
        Le2:
            r0 = 0
            goto L18
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C997700bxd.T(X.0bvY):void");
    }

    @Override // X.InterfaceC991150bn4
    public final void play(boolean z) {
        String aid;
        final C992170boi c992170boi;
        Map<String, String> mapLJJIIZ;
        C992170boi c992170boi2;
        C992170boi c992170boi3;
        C09DR player;
        C09DR player2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("play: ");
        Aweme aweme = this.j;
        Map<String, String> mapLJJIJ = null;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        sb.append(aid);
        StringBuilderCache.release(sb);
        if (this.k) {
            V();
            U();
        }
        Aweme aweme2 = this.j;
        if (aweme2 != null) {
            C1682240tlj c1682240tlj = this.i;
            C996410bvY c996410bvY = this.b;
            if (c996410bvY != null) {
                c992170boi = c996410bvY.a;
            } else {
                c992170boi = null;
            }
            c1682240tlj.getClass();
            if (c992170boi != null) {
                FrameLayout frameLayout = c1682240tlj.e;
                if (frameLayout != null) {
                    frameLayout.setVisibility(0);
                }
                if (c1682240tlj.a == null) {
                    IGuessLikePlayStateListener iGuessLikePlayStateListener = c1682240tlj.c;
                    if (iGuessLikePlayStateListener != null) {
                        iGuessLikePlayStateListener.LJ(c1682240tlj.b, IGuessLikePlayStateListener.FailedReason.UNINITIALIZED);
                    }
                    FrameLayout frameLayout2 = c1682240tlj.e;
                    if (frameLayout2 != null) {
                        frameLayout2.setVisibility(4);
                    }
                }
                c1682240tlj.d = false;
                InterfaceC1684230tow interfaceC1684230tow = c1682240tlj.a;
                if (interfaceC1684230tow != null && (player2 = interfaceC1684230tow.getPlayer()) != null) {
                    player2.LJJLIIIJLLLLLLLZ(new InterfaceC1685070tqI(c992170boi) { // from class: X.0bxF
                        public final C992170boi LIZ;

                        @Override // X.InterfaceC1685070tqI
                        public final boolean LIZ() {
                            return true;
                        }

                        @Override // X.InterfaceC1685070tqI
                        public final boolean LIZIZ() {
                            return true;
                        }

                        @Override // X.InterfaceC1685070tqI
                        public final boolean LIZJ() {
                            return false;
                        }

                        @Override // X.InterfaceC1685070tqI
                        public final void LIZLLL() {
                        }

                        @Override // X.InterfaceC1685070tqI
                        public final boolean LJ() {
                            return false;
                        }

                        @Override // X.InterfaceC1685070tqI
                        public final Map<String, Object> onReportVideoPlayEvent() {
                            return null;
                        }

                        @Override // X.InterfaceC1685070tqI
                        public final Map<String, Object> onReportVideoPlayFinishEvent() {
                            return null;
                        }

                        @Override // X.InterfaceC1685070tqI
                        public final Map<String, Object> onReportVideoPlayTimeEvent() {
                            return null;
                        }

                        @Override // X.InterfaceC1685070tqI
                        public final Map<String, Object> commonParams() {
                            C992170boi c992170boi4 = this.LIZ;
                            Map<String, String> mapLIZJ = c992170boi4.LIZ.LIZJ(c992170boi4);
                            mapLIZJ.put("life_fresh_action_type", "fresh_dual_outer");
                            mapLIZJ.put("outer_card_id", this.LIZ.LJJIFFI());
                            return mapLIZJ;
                        }

                        {
                            Intrinsics.checkNotNullParameter(c992170boi, "data");
                            this.LIZ = c992170boi;
                        }
                    });
                }
                C20106213ez c20106213ezLIZIZ = InterfaceC1685040tqF.LIZIZ.LIZIZ(aweme2, new ALambdaS40S0010000_33(z, 1));
                InterfaceC1684230tow interfaceC1684230tow2 = c1682240tlj.a;
                if (interfaceC1684230tow2 != null && (player = interfaceC1684230tow2.getPlayer()) != null) {
                    player.LJJLJ(c20106213ezLIZIZ);
                }
                c1682240tlj.f = System.currentTimeMillis();
                C996080bv1 c996080bv1 = new C996080bv1("life_feed_preview_start_monitor");
                C996410bvY c996410bvY2 = c1682240tlj.g;
                if (c996410bvY2 != null && (c992170boi3 = c996410bvY2.a) != null) {
                    mapLJJIIZ = c992170boi3.LJJIIZ();
                } else {
                    mapLJJIIZ = null;
                }
                c996080bv1.LJIIIIZZ = mapLJJIIZ;
                C996410bvY c996410bvY3 = c1682240tlj.g;
                if (c996410bvY3 != null && (c992170boi2 = c996410bvY3.a) != null) {
                    mapLJJIJ = c992170boi2.LJJIJ();
                }
                c996080bv1.LJII = mapLJJIJ;
                c996080bv1.report();
            }
            InterfaceC985750beM interfaceC985750beM = this.a.h;
            if (interfaceC985750beM != null) {
                interfaceC985750beM.K1(aweme2.getAid());
            }
        }
    }
}
