package com.bytedance.android.livesdk.interactivity.api;

import X.AbstractC1587520rIx;
import X.AbstractC1592620rRB;
import X.C1295704vQ;
import X.C1414560mnz;
import X.C1442740nXR;
import X.C1447220nef;
import X.C1578470r4M;
import X.C1586990rI6;
import X.C1587660rJB;
import X.C1588090rJs;
import X.C1588220rK5;
import X.C1588320rKF;
import X.C1588370rKK;
import X.C1588930rLE;
import X.C1589080rLT;
import X.C1589180rLd;
import X.C1589280rLn;
import X.C1589400rLz;
import X.C1590080rN5;
import X.C1593250rSC;
import X.C1595730rWC;
import X.C1917407Wf;
import X.C269430AaQ;
import X.C285220Azt;
import X.InterfaceC1162204Zt;
import X.InterfaceC1548805v9;
import X.InterfaceC1548905vA;
import X.InterfaceC1585630rFu;
import X.InterfaceC1587000rI7;
import X.InterfaceC1588860rL7;
import X.InterfaceC1589170rLc;
import X.InterfaceC1591810rPs;
import X.InterfaceC1593430rSU;
import X.InterfaceC1594660rUT;
import X.InterfaceC1595700rW9;
import android.app.Activity;
import android.content.Context;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.bytedance.android.live.base.model.message.IBaseLiveMessage;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget;
import com.bytedance.android.live.core.utils.ActivityUtil;
import com.bytedance.android.live.core.utils.DataCenterMiddlewareExKt;
import com.bytedance.android.live.core.utils.screen.FoldScreenUtils;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.MiddlewareRoomContext;
import com.bytedance.android.livesdk.chatroom.ui.NoMoreSpaceTextView;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.highlight.AbsPSHighlightComp;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.highlight.FailReason;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.highlight.InterruptReason;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.utils.PsMsgAggregateABUtils;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.utils.PublicScreenStyleHelper;
import com.bytedance.android.livesdk.interactivity.common.adjuster.delegates.InteractUIContextDelegate;
import com.bytedance.android.livesdk.interactivity.publicscreen.plugin.AIAutoReplyPublicScreenPlugin;
import com.bytedance.android.livesdk.interactivity.publicscreen.plugin.EmojiChatPublicScreenPluginV2;
import com.bytedance.android.livesdk.interactivity.publicscreen.plugin.LiteInteractionPlugin;
import com.bytedance.android.livesdk.interactivity.publicscreen.plugin.PublicScreenStatisticsPlugin;
import com.bytedance.android.livesdk.interactivity.publicscreen.plugin.RoomIntroV2PublicScreenPlugin;
import com.bytedance.android.livesdk.interactivity.publicscreen.plugin.SecretChatPublicScreenPlugin;
import com.bytedance.android.livesdk.interactivity.publicscreen.plugin.TopAggregateMsgPlugin;
import com.bytedance.android.livesdk.interactivity.publicscreen.plugin.mention.MentionChatPlugin;
import com.bytedance.android.livesdk.interactivity.publicscreen.preview.PhotoViewerDialogFragment;
import com.bytedance.android.livesdk.interactivity.publicscreen.stylesetting.ui.PublicScreenStyleSettingDialog;
import com.bytedance.android.livesdk.interactivity.publicscreen.ui.AnchorPublicScreenConfigDialog;
import com.bytedance.android.livesdk.interactivity.publicscreen.widget.FloatTextMessageView;
import com.bytedance.android.livesdk.interactivity.publicscreen.widget.TextMessageWidget;
import com.bytedance.android.livesdk.interactivity.service.richcontent.LiveRichContentEngine;
import com.bytedance.android.livesdk.interactivity.service.richcontent.config.LiveRichContentConfig;
import com.bytedance.android.livesdk.interactivity.service.richcontent.resourceloader.LiveImageResourceLoader;
import com.bytedance.android.livesdk.interactivity.service.richcontent.resourceloader.LiveNinePatchResourceLoader;
import com.bytedance.android.livesdk.padutils.PadConfigUtils;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdk.user.IMiddlewareUserCenter;
import com.bytedance.android.livesdkapi.depend.live.MessageSceneType;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatus;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2;
import java.lang.ref.WeakReference;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public class PublicScreenService implements IPublicScreenService {
    @Override // com.bytedance.android.livesdk.interactivity.api.IPublicScreenService
    public Class<? extends LiveRecyclableWidget> getLandscapePublicScreenService() {
        return C1590080rN5.class;
    }

    public PublicScreenService() {
        ServiceManager.registerService(IPublicScreenService.class, this);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x001b A[PHI: r2
      0x001b: PHI (r2v4 boolean) = (r2v2 boolean), (r2v5 boolean) binds: [B:13:0x0031, B:8:0x0019] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.bytedance.android.livesdk.interactivity.api.IPublicScreenService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public X.InterfaceC1588860rL7<X.AbstractC1587520rIx<?>> createPublicScreenProcessor() {
        /*
            r5 = this;
            java.lang.Class<com.bytedance.android.livesdk.chatroom.IRoomContextService> r0 = com.bytedance.android.livesdk.chatroom.IRoomContextService.class
            com.bytedance.android.live.base.IService r2 = com.bytedance.android.live.utility.ServiceManager.getService(r0)
            com.bytedance.android.livesdk.chatroom.IRoomContextService r2 = (com.bytedance.android.livesdk.chatroom.IRoomContextService) r2
            r4 = 0
            if (r2 == 0) goto L34
            r0 = 0
            X.0rPs r1 = r2.getRoomDataContext(r4, r0)
        L11:
            r3 = 0
            if (r1 == 0) goto L30
            boolean r0 = r1.isMediaRoom()
            r2 = 1
            if (r0 != r2) goto L30
        L1b:
            java.lang.Boolean r1 = r1.isAnchor()
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            boolean r3 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
        L25:
            X.0rLC r1 = new X.0rLC
            X.0rLO r0 = new X.0rLO
            r0.<init>(r4, r2, r3)
            r1.<init>(r0)
            return r1
        L30:
            r2 = 0
            if (r1 == 0) goto L25
            goto L1b
        L34:
            r1 = r4
            goto L11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.interactivity.api.PublicScreenService.createPublicScreenProcessor():X.0rL7");
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0036  */
    @Override // com.bytedance.android.livesdk.interactivity.api.IPublicScreenService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Integer getVSMessageBackgroundColor() {
        /*
            r6 = this;
            java.lang.Class<com.bytedance.android.livesdk.chatroom.IRoomContextService> r0 = com.bytedance.android.livesdk.chatroom.IRoomContextService.class
            com.bytedance.android.live.base.IService r2 = com.bytedance.android.live.utility.ServiceManager.getService(r0)
            com.bytedance.android.livesdk.chatroom.IRoomContextService r2 = (com.bytedance.android.livesdk.chatroom.IRoomContextService) r2
            r5 = 0
            if (r2 == 0) goto L52
            r0 = 0
            X.0rPs r0 = r2.getRoomDataContext(r5, r0)
            if (r0 == 0) goto L52
            X.04Zt r0 = r0.getRoom()
            if (r0 == 0) goto L52
            java.lang.Object r2 = r0.getValue()
            com.bytedance.android.livesdkapi.depend.model.live.IRoom r2 = (com.bytedance.android.livesdkapi.depend.model.live.IRoom) r2
        L1f:
            r1 = 1
            r3 = 0
            if (r2 == 0) goto L50
            boolean r0 = r2.isVsLive()
            if (r0 != r1) goto L50
            r0 = 1
        L2a:
            if (r0 != 0) goto L36
            if (r2 == 0) goto L4e
            boolean r0 = r2.isMergeVSRoom()
            if (r0 != r1) goto L4e
        L34:
            if (r1 == 0) goto L7d
        L36:
            com.bytedance.android.livesdkapi.depend.model.live.episode.IEpisodeExtraInfo r0 = r2.getEpisodeExtra()
            if (r0 == 0) goto L4c
            java.lang.String r2 = r0.getPublicScreenColor()
        L40:
            if (r2 == 0) goto L7d
            boolean r0 = android.text.TextUtils.isEmpty(r2)
            if (r0 != 0) goto L7d
            r0 = 2
            r1 = 35
            goto L54
        L4c:
            r2 = r5
            goto L40
        L4e:
            r1 = 0
            goto L34
        L50:
            r0 = 0
            goto L2a
        L52:
            r2 = r5
            goto L1f
        L54:
            boolean r0 = kotlin.text.StringsKt.startsWith$default(r2, r1, r3, r0, r5)     // Catch: java.lang.Exception -> L71
            if (r0 != 0) goto L68
            java.lang.StringBuilder r0 = com.bytedance.memoryx.StringBuilderCache.get()     // Catch: java.lang.Exception -> L71
            r0.append(r1)     // Catch: java.lang.Exception -> L71
            r0.append(r2)     // Catch: java.lang.Exception -> L71
            java.lang.String r2 = com.bytedance.memoryx.StringBuilderCache.release(r0)     // Catch: java.lang.Exception -> L71
        L68:
            int r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(r2)     // Catch: java.lang.Exception -> L71
            java.lang.Integer r5 = java.lang.Integer.valueOf(r0)     // Catch: java.lang.Exception -> L71
            return r5
        L71:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.b.a.li.int.tex6.ut.mat25"
            java.lang.String r0 = "gvsmebacol"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
        L7d:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.interactivity.api.PublicScreenService.getVSMessageBackgroundColor():java.lang.Integer");
    }

    @Override // com.bytedance.android.livesdk.interactivity.api.IPublicScreenService
    public void destroyAll() {
        LiveRichContentConfig liveRichContentConfig;
        PthreadHandlerThreadV2 pthreadHandlerThreadV2 = C1593250rSC.LIZ;
        if (pthreadHandlerThreadV2 != null) {
            pthreadHandlerThreadV2.quit();
        }
        InterfaceC1595700rW9 interfaceC1595700rW9Config = LiveRichContentEngine.LIZ().config();
        if ((interfaceC1595700rW9Config instanceof LiveRichContentConfig) && (liveRichContentConfig = (LiveRichContentConfig) interfaceC1595700rW9Config) != null) {
            LiveImageResourceLoader liveImageResourceLoader = liveRichContentConfig.LIZIZ;
            C1595730rWC logger = liveRichContentConfig.LIZ;
            liveImageResourceLoader.getClass();
            Intrinsics.checkNotNullParameter(logger, "logger");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("LiveImageResourceLoader params: ");
            sb.append(liveImageResourceLoader.LIZ.LIZ);
            logger.LIZ(StringBuilderCache.release(sb));
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("LiveImageResourceLoader state: ");
            sb2.append(liveImageResourceLoader.LIZ.LIZ());
            logger.LIZ(StringBuilderCache.release(sb2));
            liveRichContentConfig.LIZIZ.LIZ.LIZLLL.LJIIJ(-1);
            LiveNinePatchResourceLoader liveNinePatchResourceLoader = liveRichContentConfig.LIZJ;
            C1595730rWC logger2 = liveRichContentConfig.LIZ;
            liveNinePatchResourceLoader.getClass();
            Intrinsics.checkNotNullParameter(logger2, "logger");
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("LiveNinePatchResourceLoader params: ");
            sb3.append(liveNinePatchResourceLoader.LIZ.LIZ);
            logger2.LIZ(StringBuilderCache.release(sb3));
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("LiveNinePatchResourceLoader state: ");
            sb4.append(liveNinePatchResourceLoader.LIZ.LIZ());
            logger2.LIZ(StringBuilderCache.release(sb4));
            liveRichContentConfig.LIZJ.LIZ.LIZLLL.LJIIJ(-1);
        }
    }

    @Override // com.bytedance.android.livesdk.interactivity.api.IPublicScreenService
    public Class<? extends LiveRecyclableWidget> getTextWidget(DataCenter dataCenter) {
        C1593250rSC.LIZ();
        return TextMessageWidget.class;
    }

    @Override // com.bytedance.android.livesdk.interactivity.api.IPublicScreenService
    public InterfaceC1587000rI7 createPSAudienceOperateManager(MiddlewareRoomContext roomContext) {
        Intrinsics.checkNotNullParameter(roomContext, "roomContext");
        C1588090rJs c1588090rJs = new C1588090rJs();
        c1588090rJs.LIZJ = roomContext;
        return c1588090rJs;
    }

    @Override // com.bytedance.android.livesdk.interactivity.api.IPublicScreenService
    public InterfaceC1548805v9 createAnchorPublicScreenConfigDialog(boolean z, Integer num) {
        return new AnchorPublicScreenConfigDialog(z, num);
    }

    @Override // com.bytedance.android.livesdk.interactivity.api.IPublicScreenService
    public InterfaceC1593430rSU createIInteractUIDelegate(InterfaceC1591810rPs roomContext, DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(roomContext, "roomContext");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        return new InteractUIContextDelegate(roomContext, dataCenter);
    }

    @Override // com.bytedance.android.livesdk.interactivity.api.IPublicScreenService
    public InterfaceC1548905vA createPublicScreenStyleSettingDialog(final DataCenter dataCenter, final String source) {
        Intrinsics.checkNotNullParameter(source, "source");
        return new PublicScreenStyleSettingDialog(dataCenter, new AbstractC1592620rRB(source, dataCenter) { // from class: X.0rRE
            public final String LIZJ;
            public final String LIZLLL;
            public final C1592690rRI LJ;
            public final AbstractC1592670rRG LJFF;
            public final float LJI;
            public final float LJII;
            public AbstractC1592780rRR LJIIIIZZ;
            public AbstractC1592790rRS LJIIIZ;

            @Override // X.AbstractC1592620rRB
            public final String LJ() {
                return this.LIZLLL;
            }

            @Override // X.AbstractC1592620rRB
            public final void LJI() {
                C1592660rRF.LIZJ(this.LIZJ, C1592680rRH.LIZIZ.LIZIZ(), C1592700rRJ.LIZIZ.LIZIZ());
            }

            @Override // X.AbstractC1592620rRB
            public final void LJFF() {
                AbstractC1592670rRG strategy = this.LJFF;
                Class valueType = Integer.TYPE;
                Intrinsics.checkNotNullParameter(strategy, "strategy");
                Intrinsics.checkNotNullParameter(valueType, "valueType");
                this.LIZIZ.put(AbstractC1592790rRS.class, strategy);
                C1592690rRI strategy2 = this.LJ;
                Class valueType2 = Float.TYPE;
                Intrinsics.checkNotNullParameter(strategy2, "strategy");
                Intrinsics.checkNotNullParameter(valueType2, "valueType");
                this.LIZIZ.put(AbstractC1592780rRR.class, strategy2);
            }

            @Override // X.AbstractC1592620rRB
            public final void LJII() {
                C289910BHu.LJ(new PluginProperty("audience_public_screen_setting_saved", Boolean.FALSE), Boolean.TRUE);
                C1592660rRF.LIZJ(this.LIZJ, this.LJIIIZ, this.LJIIIIZZ);
                AbstractC1592780rRR abstractC1592780rRR = this.LJIIIIZZ;
                this.LJ.getClass();
                C1592700rRJ c1592700rRJ = C1592700rRJ.LIZIZ;
                if (!Intrinsics.areEqual(abstractC1592780rRR, c1592700rRJ.LIZIZ())) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Font Size From ");
                    this.LJ.getClass();
                    sb.append(c1592700rRJ.LIZIZ().LIZ());
                    sb.append(" to ");
                    sb.append(this.LJIIIIZZ.LIZ());
                    String string = StringBuilderCache.release(sb);
                    Intrinsics.checkNotNullParameter(string, "string");
                    ALogger.i("PublicScreenStyleSetting", string);
                    this.LJ.getClass();
                    AbstractC1592780rRR style = this.LJIIIIZZ;
                    Intrinsics.checkNotNullParameter(style, "style");
                    C289860BHp c289860BHp = (C289860BHp) c1592700rRJ.LIZ.getValue();
                    Integer numValueOf = Integer.valueOf(style.LIZ());
                    c289860BHp.getClass();
                    C289910BHu.LJ(c289860BHp, numValueOf);
                    RxBus.LIZJ().LIZ(new C1549205vD("PublicScreenConfigDialog"));
                }
                AbstractC1592790rRS abstractC1592790rRS = this.LJIIIZ;
                this.LJFF.getClass();
                C1592680rRH c1592680rRH = C1592680rRH.LIZIZ;
                if (!Intrinsics.areEqual(abstractC1592790rRS, c1592680rRH.LIZIZ())) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("Height Level From ");
                    this.LJFF.getClass();
                    sb2.append(c1592680rRH.LIZIZ().LIZ());
                    sb2.append(" to ");
                    sb2.append(this.LJIIIZ.LIZ());
                    String string2 = StringBuilderCache.release(sb2);
                    Intrinsics.checkNotNullParameter(string2, "string");
                    ALogger.i("PublicScreenStyleSetting", string2);
                    this.LJFF.getClass();
                    AbstractC1592790rRS style2 = this.LJIIIZ;
                    Intrinsics.checkNotNullParameter(style2, "style");
                    C289860BHp c289860BHp2 = (C289860BHp) c1592680rRH.LIZ.getValue();
                    Integer numValueOf2 = Integer.valueOf(style2.LIZ());
                    c289860BHp2.getClass();
                    C289910BHu.LJ(c289860BHp2, numValueOf2);
                    RxBus.LIZJ().LIZ(new C1587250rIW(false, true, "PublicScreenConfigDialog"));
                }
            }

            @Override // X.AbstractC1592620rRB
            public final float LIZJ(float f) {
                return ((1 + (this.LJII * f)) / this.LJI) * C1592520rR1.LIZLLL(true, false);
            }

            @Override // X.AbstractC1592620rRB
            public final int LIZLLL(float f) {
                int iIntValue = this.LJFF.LIZIZ(C1592890rRc.LIZ).intValue();
                int iIntValue2 = this.LJFF.LIZIZ(C1592900rRd.LIZ).intValue();
                int iIntValue3 = this.LJFF.LIZIZ(C1592880rRb.LIZ).intValue();
                if (f >= 0.0f) {
                    double d = f;
                    if (d <= 0.5d) {
                        return iIntValue + ((int) (2 * f * (iIntValue2 - iIntValue)));
                    }
                    if (f <= 1.0f) {
                        return iIntValue2 + ((int) (2 * (d - 0.5d) * (iIntValue3 - iIntValue2)));
                    }
                    return iIntValue3;
                }
                return iIntValue;
            }

            /* JADX WARN: Removed duplicated region for block: B:32:0x006a  */
            @Override // X.AbstractC1592620rRB
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LJIIIZ(com.bytedance.ies.sdk.widgets.DataCenter r10) {
                /*
                    Method dump skipped, instructions count: 316
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1592650rRE.LJIIIZ(com.bytedance.ies.sdk.widgets.DataCenter):void");
            }

            @Override // X.AbstractC1592620rRB
            public final void LJIIIIZZ(int i, Class styleType) {
                AbstractC1592790rRS abstractC1592790rRS;
                Intrinsics.checkNotNullParameter(styleType, "styleType");
                if (Intrinsics.areEqual(styleType, AbstractC1592790rRS.class)) {
                    this.LJFF.getClass();
                    C1592680rRH.LIZIZ.getClass();
                    if (i != 1) {
                        if (i != 2) {
                            abstractC1592790rRS = C1592890rRc.LIZ;
                        } else {
                            abstractC1592790rRS = C1592880rRb.LIZ;
                        }
                    } else {
                        abstractC1592790rRS = C1592900rRd.LIZ;
                    }
                    this.LJIIIZ = abstractC1592790rRS;
                    return;
                }
                if (!Intrinsics.areEqual(styleType, AbstractC1592780rRR.class)) {
                    return;
                }
                this.LJ.getClass();
                this.LJIIIIZZ = C1592700rRJ.LIZIZ.LIZLLL(i);
            }

            {
                AbstractC1592670rRG abstractC1592670rRG;
                Object obj;
                Intrinsics.checkNotNullParameter(source, "source");
                this.LIZJ = source;
                this.LIZLLL = "AudienceVideoStyleSettingPresenter";
                C1592690rRI c1592690rRI = C1592690rRI.LIZ;
                this.LJ = c1592690rRI;
                if (PadConfigUtils.LIZJ()) {
                    if (dataCenter != null) {
                        obj = dataCenter.get("data_live_mode", (String) LiveMode.VIDEO);
                    } else {
                        obj = null;
                    }
                    if (obj == LiveMode.THIRD_PARTY) {
                        abstractC1592670rRG = C1592720rRL.LJ;
                    } else {
                        abstractC1592670rRG = C1592730rRM.LJ;
                    }
                } else {
                    abstractC1592670rRG = C1592740rRN.LJ;
                }
                this.LJFF = abstractC1592670rRG;
                this.LJI = C1592520rR1.LJIIIIZZ();
                C1592860rRZ c1592860rRZ = C1592860rRZ.LIZ;
                c1592690rRI.getClass();
                this.LJII = C1592690rRI.LIZJ(c1592860rRZ).floatValue() - C1592690rRI.LIZJ(C1592870rRa.LIZ).floatValue();
                this.LJIIIIZZ = C1592700rRJ.LIZIZ.LIZIZ();
                abstractC1592670rRG.getClass();
                this.LJIIIZ = C1592680rRH.LIZIZ.LIZIZ();
            }
        });
    }

    @Override // com.bytedance.android.livesdk.interactivity.api.IPublicScreenService
    public AbstractC1587520rIx<?> getTextMessage(IBaseLiveMessage liveMessage, MessageSceneType sceneType) {
        Intrinsics.checkNotNullParameter(liveMessage, "liveMessage");
        Intrinsics.checkNotNullParameter(sceneType, "sceneType");
        return C1587660rJB.LJI(liveMessage, sceneType, null);
    }

    @Override // com.bytedance.android.livesdk.interactivity.api.IPublicScreenService
    public View createMessageViewInPSOperatePanel(Context context, C1578470r4M event) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(event, "event");
        View itemView = new C1588930rLE(context, event).LIZ;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        return itemView;
    }

    @Override // com.bytedance.android.livesdk.interactivity.api.IPublicScreenService
    public void showPicPreviewDialogFragment(String url, Context context) {
        FragmentManager supportFragmentManager;
        Intrinsics.checkNotNullParameter(url, "url");
        if (context != null) {
            FragmentActivity fragmentActivityLIZIZ = C1295704vQ.LIZIZ(context);
            Activity activity = null;
            if (fragmentActivityLIZIZ == null || (supportFragmentManager = fragmentActivityLIZIZ.getSupportFragmentManager()) == null) {
                WeakReference<Activity> weakReference = ActivityUtil.LIZIZ;
                if (weakReference != null) {
                    activity = weakReference.get();
                }
                FragmentActivity fragmentActivityLIZIZ2 = C1295704vQ.LIZIZ(activity);
                if (fragmentActivityLIZIZ2 == null || (supportFragmentManager = fragmentActivityLIZIZ2.getSupportFragmentManager()) == null) {
                    return;
                }
            }
            PhotoViewerDialogFragment.Companion.getClass();
            PhotoViewerDialogFragment photoViewerDialogFragment = new PhotoViewerDialogFragment();
            photoViewerDialogFragment.setUrl(url);
            photoViewerDialogFragment.show(supportFragmentManager, "PhotoViewerDialogFragment");
        }
    }

    @Override // com.bytedance.android.livesdk.interactivity.api.IPublicScreenService
    public View createFloatTextMessageView(DataCenter dataCenter, Context context, boolean z) {
        Intrinsics.checkNotNullParameter(context, "context");
        return createFloatTextMessageView(dataCenter, context, z, false, null);
    }

    @Override // com.bytedance.android.livesdk.interactivity.api.IPublicScreenService
    public void renderLiveMessageWithPublicScreenProcessor(IBaseLiveMessage message, final NoMoreSpaceTextView renderTextView, InterfaceC1588860rL7<AbstractC1587520rIx<?>> textMessageRenderTextProcessor) {
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(renderTextView, "renderTextView");
        Intrinsics.checkNotNullParameter(textMessageRenderTextProcessor, "textMessageRenderTextProcessor");
        AbstractC1587520rIx<?> abstractC1587520rIxLJI = C1587660rJB.LJI(message, MessageSceneType.PUBLIC_SCREEN, null);
        if (abstractC1587520rIxLJI != null) {
            C1589280rLn c1589280rLnLIZ = textMessageRenderTextProcessor.LIZ(abstractC1587520rIxLJI, new C1589400rLz(false), new InterfaceC1589170rLc<AbstractC1587520rIx<?>>() { // from class: X.0rLV
                @Override // X.InterfaceC1589170rLc
                public final void LIZ(AbstractC1587520rIx<?> message2, C1589280rLn rendResult) {
                    Intrinsics.checkNotNullParameter(message2, "message");
                    Intrinsics.checkNotNullParameter(rendResult, "rendResult");
                    renderTextView.setText(rendResult.LIZ);
                }
            });
            C1586990rI6 c1586990rI6 = c1589280rLnLIZ.LIZIZ;
            if (c1586990rI6 != null && c1586990rI6.LIZ) {
                renderTextView.setAlwaysInvalidate(true);
            }
            renderTextView.setText(c1589280rLnLIZ.LIZ);
        }
    }

    @Override // com.bytedance.android.livesdk.interactivity.api.IPublicScreenService
    public void loadPubicScreenPlugins(InterfaceC1585630rFu publicScreenContext, DataCenter dataCenter, InterfaceC1591810rPs dataContext, Context context) {
        IRoom value;
        String currentUserIdStr;
        IRoomAuthStatus roomAuthStatus;
        List<String> listLIZIZ;
        List<String> listLIZ;
        IRoomAuthStatus roomAuthStatus2;
        IMiddlewareUserCenter iMiddlewareUserCenterUser;
        Intrinsics.checkNotNullParameter(publicScreenContext, "publicScreenContext");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        Intrinsics.checkNotNullParameter(dataContext, "dataContext");
        Intrinsics.checkNotNullParameter(context, "context");
        if (PublicScreenStyleHelper.LJIILJJIL) {
            publicScreenContext.OD0(new C1588220rK5());
        }
        if (C1447220nef.LIZ.getValue().booleanValue()) {
            publicScreenContext.OD0(new EmojiChatPublicScreenPluginV2(dataContext, dataCenter));
        }
        Boolean bool = C285220Azt.LIZ;
        InterfaceC1162204Zt<IRoom> room = dataContext.getRoom();
        String anchorId = null;
        if (room != null) {
            value = room.getValue();
        } else {
            value = null;
        }
        IMiddlewareUserService iMiddlewareUserService = (IMiddlewareUserService) ServiceManager.getService(IMiddlewareUserService.class);
        if (iMiddlewareUserService != null && (iMiddlewareUserCenterUser = iMiddlewareUserService.user()) != null) {
            currentUserIdStr = iMiddlewareUserCenterUser.getCurrentUserIdStr();
        } else {
            currentUserIdStr = null;
        }
        if (value != null) {
            anchorId = value.getAnchorId();
        }
        boolean zAreEqual = Intrinsics.areEqual(currentUserIdStr, anchorId);
        boolean zLIZJ = PadConfigUtils.LIZJ();
        boolean zLJFF = FoldScreenUtils.LJFF();
        if (!zAreEqual ? !(zLIZJ || zLJFF || !C285220Azt.LIZ.booleanValue() || value == null || (roomAuthStatus = value.getRoomAuthStatus()) == null || !roomAuthStatus.isEnableAIClone()) : !(!C285220Azt.LIZ.booleanValue() || value == null || (roomAuthStatus2 = value.getRoomAuthStatus()) == null || !roomAuthStatus2.isEnableAIClone())) {
            publicScreenContext.OD0(new AIAutoReplyPublicScreenPlugin(dataContext, dataCenter));
        }
        if (C1917407Wf.LIZIZ) {
            publicScreenContext.OD0(new SecretChatPublicScreenPlugin(dataContext, dataCenter));
        }
        publicScreenContext.OD0(new MentionChatPlugin(dataCenter));
        if (C1589180rLd.LIZ && !DataCenterMiddlewareExKt.isMiddlewareMergeVSRoom(dataCenter)) {
            publicScreenContext.OD0(new C1588370rKK(dataCenter));
        }
        C1588320rKF value2 = new SettingKey<C1588320rKF>() { // from class: X.0rKG
            {
                new C1588320rKF();
                new C1588320rKF();
            }
        }.getValue();
        if (!DataCenterMiddlewareExKt.isMiddlewareAnchor(dataCenter, false) ? !value2.LJFF() || (listLIZIZ = value2.LIZIZ()) == null || listLIZIZ.isEmpty() : !value2.LJ() || (listLIZ = value2.LIZ()) == null || listLIZ.isEmpty()) {
            ALogger.i("PublicScreenStatisticsPlugin", "disabled");
        } else {
            Intrinsics.checkNotNull(value2);
            publicScreenContext.OD0(new PublicScreenStatisticsPlugin(value2, dataCenter));
        }
        if (C1442740nXR.LIZ.getValue().LIZIZ()) {
            ALogger.i("RoomIntroV2PublicScreenPlugin", "load RoomIntroV2PublicScreenPlugin");
            publicScreenContext.OD0(new RoomIntroV2PublicScreenPlugin(dataCenter, dataContext, new WeakReference(context)));
        }
        if (PsMsgAggregateABUtils.LJ(dataCenter) && PsMsgAggregateABUtils.LIZIZ().LIZLLL()) {
            publicScreenContext.OD0(new TopAggregateMsgPlugin(dataContext, dataCenter));
        }
        Boolean value3 = C1414560mnz.LIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value3, "getValue(...)");
        if (value3.booleanValue()) {
            C269430AaQ.LIZ("register LiteInteractionPlugin");
            publicScreenContext.OD0(new LiteInteractionPlugin(dataContext, dataCenter));
        }
    }

    @Override // com.bytedance.android.livesdk.interactivity.api.IPublicScreenService
    public View createFloatTextMessageView(DataCenter dataCenter, Context context, boolean z, boolean z2, Function1<? super List<? extends AbstractC1587520rIx<?>>, Unit> function1) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new FloatTextMessageView(dataCenter, context, z, z2, function1);
    }

    @Override // com.bytedance.android.livesdk.interactivity.api.IPublicScreenService
    public AbsPSHighlightComp createFastHighlightComp(String id, InterfaceC1594660rUT type, Context context, DataCenter dataCenter, Function1<? super C1589080rLT, Unit> builder) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(builder, "builder");
        final C1589080rLT c1589080rLT = new C1589080rLT(id, type, context, dataCenter);
        builder.invoke(c1589080rLT);
        final String str = c1589080rLT.LIZ;
        final InterfaceC1594660rUT interfaceC1594660rUT = c1589080rLT.LIZIZ;
        final Context context2 = c1589080rLT.LIZJ;
        final DataCenter dataCenter2 = c1589080rLT.LIZLLL;
        return new AbsPSHighlightComp(str, interfaceC1594660rUT, context2, dataCenter2, c1589080rLT) { // from class: X.0rQA
            public static final /* synthetic */ int LJIIIIZZ = 0;
            public final C1589080rLT LJFF;
            public final View LJI;
            public final C1592000rQB LJII;

            @Override // com.bytedance.android.livesdk.interactivity.api.publicscreen.highlight.AbsPSHighlightComp
            public final void LJIIJJI() {
            }

            @Override // com.bytedance.android.livesdk.interactivity.api.publicscreen.highlight.AbsPSHighlightComp
            public final void LJIILIIL(FailReason reason) {
                Intrinsics.checkNotNullParameter(reason, "reason");
            }

            @Override // com.bytedance.android.livesdk.interactivity.api.publicscreen.highlight.AbsPSHighlightComp
            public final void LJIILJJIL(InterruptReason reason) {
                Intrinsics.checkNotNullParameter(reason, "reason");
            }

            @Override // com.bytedance.android.livesdk.interactivity.api.publicscreen.highlight.AbsPSHighlightComp
            public final void LJIIL() {
                Function0<Unit> function0;
                C1592000rQB c1592000rQB = this.LJII;
                if (c1592000rQB != null && (function0 = c1592000rQB.LIZJ) != null) {
                    function0.invoke();
                }
            }

            @Override // com.bytedance.android.livesdk.interactivity.api.publicscreen.highlight.AbsPSHighlightComp
            public final void LJIILL() {
                Function0<Unit> function0;
                C1592000rQB c1592000rQB = this.LJII;
                if (c1592000rQB != null && (function0 = c1592000rQB.LIZIZ) != null) {
                    function0.invoke();
                }
            }

            @Override // com.bytedance.android.livesdk.interactivity.api.publicscreen.highlight.AbsPSHighlightComp
            public final void LJIIJ() {
                Function0<Unit> function0;
                C1592000rQB c1592000rQB = this.LJII;
                if (c1592000rQB != null && (function0 = c1592000rQB.LIZLLL) != null) {
                    function0.invoke();
                }
                ((Map) this.LIZLLL.getValue()).clear();
            }

            @Override // X.InterfaceC1594730rUa
            public final View getView() {
                View viewInvoke;
                Function0<? extends View> function0 = this.LJFF.LJ;
                if (function0 == null || (viewInvoke = function0.invoke()) == null) {
                    return this.LJI;
                }
                return viewInvoke;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                C1592000rQB c1592000rQB;
                super(str, interfaceC1594660rUT, dataCenter2);
                Intrinsics.checkNotNullParameter(str, "id");
                Intrinsics.checkNotNullParameter(interfaceC1594660rUT, "type");
                Intrinsics.checkNotNullParameter(c1589080rLT, "builder");
                this.LJFF = c1589080rLT;
                this.LJI = new View(context2);
                Function1<? super C1592000rQB, Unit> function1 = c1589080rLT.LJFF;
                if (function1 != null) {
                    c1592000rQB = new C1592000rQB(this);
                    function1.invoke(c1592000rQB);
                } else {
                    c1592000rQB = null;
                }
                this.LJII = c1592000rQB;
            }
        };
    }
}
