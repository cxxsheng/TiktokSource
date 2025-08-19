package X;

import android.app.Activity;
import android.content.Context;
import bolts.Task;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Message;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.RipsScene;
import com.ss.android.ugc.aweme.feed.model.AnchorInfo;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.im.abtest.ABIMExperienceOptPart1;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.InputPanelParams;
import com.ss.android.ugc.aweme.im.sdk.abtest.ABIMSendMessageResponseMobRefactor;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.input.effect.ImSocialEffectFetcher;
import com.ss.android.ugc.aweme.im.sdk.chat.lightcamera.LightCameraInteractiveHelper;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.EffectInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareAwemeContent;
import com.ss.android.ugc.aweme.im.sdk.chat.rips.service.AbsEnterChatRequestServiceLogic;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.model.EnterChatResponse;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.model.InputMenuStyle;
import com.ss.android.ugc.aweme.im.sdk.utils.IMKevaConfig;
import com.ss.android.ugc.aweme.im.service.utils.IMExtensionsKt;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.im.zoom.ZoomUtils;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.rips.RipsDslKt;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.external.IIMService;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.aweme.tools.external.ToolsExternalBusinessServiceImpl;
import com.ss.android.ugc.aweme.utils.ToolsServiceHelper;
import java.io.Serializable;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0v5L, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1732840v5L implements InterfaceC1721870une {
    public static final C1732840v5L LIZ = new C1732840v5L();

    @Override // X.InterfaceC1721870une
    public final void LJI() {
    }

    @Override // X.InterfaceC1721870une
    public final void LJIIIIZZ() {
    }

    @Override // X.InterfaceC1721870une
    public final void LJIILL() {
    }

    @Override // X.InterfaceC1721870une
    public final void LJIIIZ() {
        if (!C500660JdV.LIZ) {
            C500660JdV.LIZ = true;
            Task.delay(2000L).continueWith(new C500650JdU("onEnterSessionListPage"), ThreadPoolHelper.getIOExecutor());
        }
    }

    @Override // X.InterfaceC1721870une
    public final void LJIIJ() {
        if (!C500660JdV.LIZ) {
            C500660JdV.LIZ = true;
            Task.delay(2000L).continueWith(new C500650JdU("onEnterMessageListPage"), ThreadPoolHelper.getIOExecutor());
        }
    }

    @Override // X.InterfaceC1721870une
    public final boolean LJIILIIL(InterfaceC1718620uiP interfaceC1718620uiP) {
        return interfaceC1718620uiP instanceof C1732880v5P;
    }

    @Override // X.InterfaceC1721870une
    public final boolean LIZIZ(String schema) {
        Intrinsics.checkNotNullParameter(schema, "schema");
        return StringsKt__StringsKt.contains$default((CharSequence) schema, (CharSequence) "//im/invoke_camera", false, 2, (Object) null);
    }

    @Override // X.InterfaceC1721870une
    public final C1732880v5P LJII(InputPanelParams inputPanelParams) {
        Intrinsics.checkNotNullParameter(inputPanelParams, "inputPanelParams");
        C1732880v5P c1732880v5P = new C1732880v5P(inputPanelParams);
        c1732880v5P.LJ = "in";
        return c1732880v5P;
    }

    @Override // X.InterfaceC1721870une
    public final String getMediaPropList(String str) {
        boolean z;
        IIMService iIMServiceImService;
        String mediaPropList;
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            IMLog.LIZJ("??ylq getMediaPropList filePath is null");
        } else {
            IExternalService iExternalServiceLIZ = ToolsServiceHelper.LIZ();
            if (iExternalServiceLIZ != null && (iIMServiceImService = iExternalServiceLIZ.imService()) != null && (mediaPropList = iIMServiceImService.getMediaPropList(str)) != null) {
                return mediaPropList;
            }
        }
        return "";
    }

    @Override // X.InterfaceC1721870une
    public final void infiniCompile(Serializable creationData, Function1<? super String, Unit> compileCallBack) {
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        Intrinsics.checkNotNullParameter(compileCallBack, "compileCallBack");
        Lazy lazy = ToolsServiceHelper.LIZ;
        ToolsServiceHelper.LIZIZ(creationData, compileCallBack);
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [X.0uih] */
    @Override // X.InterfaceC1721870une
    public final C1718800uih LJIIJJI(final InputPanelParams inputPanelParams, Function1 callback) {
        Intrinsics.checkNotNullParameter(inputPanelParams, "inputPanelParams");
        Intrinsics.checkNotNullParameter(callback, "callback");
        ?? r1 = new C1732880v5P(inputPanelParams) { // from class: X.0uih
            /* JADX WARN: Removed duplicated region for block: B:12:0x003a  */
            @Override // X.C1732880v5P, X.AbstractC1718440ui7
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final int LJIIJ() {
                /*
                    r4 = this;
                    kotlin.Lazy r0 = com.ss.android.ugc.aweme.im.sdk.abtest.ImStoryChangeForCameraIconExperiment.LIZ
                    com.ss.android.ugc.aweme.im.business.chat.feature.input.InputPanelParams r0 = r4.LIZ
                    com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo r0 = r0.LIZ
                    java.lang.String r3 = r0.getConversationId()
                    kotlin.Lazy r0 = com.ss.android.ugc.aweme.im.sdk.abtest.ImStoryChangeForCameraIconExperiment.LIZ
                    java.lang.Object r0 = r0.getValue()
                    java.lang.Number r0 = (java.lang.Number) r0
                    int r0 = r0.intValue()
                    r2 = 2
                    r1 = 1
                    if (r0 != r1) goto L54
                    boolean r0 = com.ss.android.ugc.aweme.im.sdk.abtest.ImStoryChangeShowExperiment.LIZ(r3, r2)
                    if (r0 == 0) goto L54
                    com.ss.android.ugc.aweme.im.business.chat.feature.input.InputPanelParams r0 = r4.LIZ
                    com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo r0 = r0.LIZ
                    boolean r0 = r0.isSingleChat()
                    if (r0 == 0) goto L5e
                    com.ss.android.ugc.aweme.im.business.chat.feature.input.InputPanelParams r0 = r4.LIZ
                    com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo r0 = r0.LIZ
                    com.ss.android.ugc.aweme.im.service.model.IMUser r0 = r0.getSingleChatFromUser()
                    if (r0 == 0) goto L5e
                    int r0 = r0.getFollowStatus()
                    if (r0 != r2) goto L5e
                L3a:
                    com.ss.android.ugc.aweme.profile.model.User r0 = X.C0FQE.LIZIZ()
                    boolean r0 = r0.isUserEnterprise()
                    if (r0 != 0) goto L54
                    com.ss.android.ugc.aweme.im.business.chat.feature.input.InputPanelParams r0 = r4.LIZ
                    com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo r0 = r0.LIZ
                    com.ss.android.ugc.aweme.im.service.model.IMUser r0 = r0.getSingleChatFromUser()
                    if (r0 == 0) goto L6f
                    boolean r0 = r0.isEnterprise()
                    if (r0 != r1) goto L6f
                L54:
                    boolean r0 = com.ss.android.ugc.aweme.im.abtest.ABIMExperienceOptPart1.LJFF()
                    if (r0 == 0) goto L6b
                    r0 = 2131245651(0x7f083a53, float:1.8107784E38)
                    return r0
                L5e:
                    java.lang.Object r0 = X.C581660Mkr.LIZ
                    com.ss.android.ugc.aweme.im.business.chat.feature.input.InputPanelParams r0 = r4.LIZ
                    com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo r0 = r0.LIZ
                    boolean r0 = X.C581660Mkr.LIZIZ(r0)
                    if (r0 == 0) goto L54
                    goto L3a
                L6b:
                    r0 = 2131245845(0x7f083b15, float:1.8108178E38)
                    return r0
                L6f:
                    r0 = 2131245666(0x7f083a62, float:1.8107815E38)
                    return r0
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1718800uih.LJIIJ():int");
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(inputPanelParams);
                Intrinsics.checkNotNullParameter(inputPanelParams, "params");
                this.LJIIIIZZ = false;
            }

            @Override // X.AbstractC1718440ui7
            public final C1718500uiD LJIIIZ(Context context) {
                int i;
                Intrinsics.checkNotNullParameter(context, "context");
                int iLJI = ZoomUtils.LJI(context, 44);
                int iLJI2 = ZoomUtils.LJI(context, 44);
                if (ABIMExperienceOptPart1.LJFF()) {
                    i = 7;
                } else {
                    i = 5;
                }
                return new C1718500uiD(iLJI, iLJI2, ZoomUtils.LJI(context, i));
            }

            public final boolean LJIILLIIL(Activity activity) throws NumberFormatException {
                AbsEnterChatRequestServiceLogic absEnterChatRequestServiceLogic;
                int i;
                Integer numValueOf;
                Map<Integer, EnterChatResponse> mapLJIILLIIL;
                EnterChatResponse enterChatResponse;
                C1718600uiN c1718600uiNLJJLJ;
                String localKV;
                if (activity != null) {
                    absEnterChatRequestServiceLogic = (AbsEnterChatRequestServiceLogic) RipsDslKt.getRipsService(activity, AbsEnterChatRequestServiceLogic.class, RipsScene.ChatRoom);
                } else {
                    absEnterChatRequestServiceLogic = null;
                }
                Conversation conversationLJII = C1723450uqC.LIZ().LJII(this.LIZ.LIZ.getConversationId());
                if (conversationLJII != null && (localKV = conversationLJII.getLocalKV("menu_input_style")) != null) {
                    i = Integer.parseInt(localKV);
                } else {
                    i = -1;
                }
                IMModuleTag iMModuleTag = IMModuleTag.CHAT_MENU;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("show camera last_input_style = ");
                sb.append(i);
                IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
                if (absEnterChatRequestServiceLogic != null && (mapLJIILLIIL = absEnterChatRequestServiceLogic.LJIILLIIL()) != null && (enterChatResponse = mapLJIILLIIL.get(1)) != null && (c1718600uiNLJJLJ = enterChatResponse.LJJLJ()) != null) {
                    numValueOf = Integer.valueOf(c1718600uiNLJJLJ.LIZ());
                } else {
                    numValueOf = null;
                }
                InputMenuStyle inputMenuStyle = InputMenuStyle.SHOW_INPUT_NOT_USE_MENU;
                int style = inputMenuStyle.getStyle();
                if ((numValueOf == null || numValueOf.intValue() != style) && i != inputMenuStyle.getStyle()) {
                    IMKevaConfig.Companion.getClass();
                    Keva uidKeva = C1750190vXK.LIZ().getUidKeva();
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("has_menu_data_");
                    sb2.append(this.LIZ.LIZ.getConversationId());
                    boolean z = uidKeva.getBoolean(StringBuilderCache.release(sb2), false);
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("show camera ");
                    boolean z2 = !z;
                    sb3.append(z2);
                    sb3.append(" camera because menu_data");
                    IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb3), null);
                    return z2;
                }
                IMLog2.LJIIJ(iMModuleTag, "show camera  true because input_style = 4", null);
                return true;
            }

            @Override // X.AbstractC1718440ui7
            public final boolean LJIIIIZZ(String str, Activity activity) {
                return LJIILLIIL(activity);
            }

            /* JADX WARN: Removed duplicated region for block: B:10:0x003c  */
            @Override // X.C1732880v5P, X.AbstractC1722200uoB
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final boolean LJII(android.content.Context r5, androidx.fragment.app.Fragment r6) throws android.content.res.Resources.NotFoundException {
                /*
                    r4 = this;
                    java.lang.String r0 = "context"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
                    kotlin.Lazy r0 = com.ss.android.ugc.aweme.im.sdk.abtest.ImStoryChangeForCameraIconExperiment.LIZ
                    com.ss.android.ugc.aweme.im.business.chat.feature.input.InputPanelParams r0 = r4.LIZ
                    com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo r0 = r0.LIZ
                    java.lang.String r1 = r0.getConversationId()
                    kotlin.Lazy r0 = com.ss.android.ugc.aweme.im.sdk.abtest.ImStoryChangeForCameraIconExperiment.LIZ
                    java.lang.Object r0 = r0.getValue()
                    java.lang.Number r0 = (java.lang.Number) r0
                    int r0 = r0.intValue()
                    r2 = 0
                    r3 = 1
                    if (r0 != r3) goto Lb7
                    r0 = 2
                    boolean r0 = com.ss.android.ugc.aweme.im.sdk.abtest.ImStoryChangeShowExperiment.LIZ(r1, r0)
                    if (r0 == 0) goto Lb7
                    com.ss.android.ugc.aweme.im.business.chat.feature.input.InputPanelParams r0 = r4.LIZ
                    com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo r0 = r0.LIZ
                    boolean r0 = r0.isSingleChat()
                    if (r0 != 0) goto L3c
                    java.lang.Object r0 = X.C581660Mkr.LIZ
                    com.ss.android.ugc.aweme.im.business.chat.feature.input.InputPanelParams r0 = r4.LIZ
                    com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo r0 = r0.LIZ
                    boolean r0 = X.C581660Mkr.LIZIZ(r0)
                    if (r0 == 0) goto Lb7
                L3c:
                    int r1 = r4.LJIIJ()
                    r0 = 2131245666(0x7f083a62, float:1.8107815E38)
                    if (r1 != r0) goto Lb7
                    com.im.platform.PlatformAbility r1 = com.im.platform.PlatformAbility.LIZIZ
                    X.0uoq r0 = r1.getXrtcAwemeService()
                    boolean r0 = r0.LIZ()
                    if (r0 != 0) goto Lb0
                    X.0uoq r0 = r1.getXrtcAwemeService()
                    boolean r0 = r0.LJIIJJI()
                    if (r0 != 0) goto Lb0
                    com.ss.android.ugc.aweme.im.business.chat.feature.input.InputPanelParams r0 = r4.LIZ
                    com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo r0 = r0.LIZ
                    boolean r0 = X.C1712670uYo.LIZ(r0)
                    if (r0 == 0) goto L7d
                    android.content.res.Resources r1 = r5.getResources()
                    r0 = 2131838423(0x7f1145d7, float:1.9310069E38)
                    java.lang.String r1 = r1.getString(r0)
                    java.lang.String r0 = "getString(...)"
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
                    com.bytedance.ies.dmt.ui.toast.DmtToast r0 = com.bytedance.ies.dmt.ui.toast.DmtToast.makeNeutralToast(r5, r1)
                    r0.show()
                    return r2
                L7d:
                    com.ss.android.ugc.aweme.im.business.chat.feature.input.InputPanelParams r0 = r4.LIZ
                    com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo r0 = r0.LIZ
                    java.lang.String r1 = r0.getConversationId()
                    if (r1 != 0) goto L89
                    java.lang.String r1 = ""
                L89:
                    java.lang.StringBuilder r2 = com.bytedance.memoryx.StringBuilderCache.get()
                    java.lang.String r0 = "aweme://im/pic4pic?conversation_id="
                    r2.append(r0)
                    r2.append(r1)
                    java.lang.String r0 = "&entrance=chat_icon&msg_id="
                    r2.append(r0)
                    r0 = 0
                    r2.append(r0)
                    java.lang.String r0 = "&from_class=new_style_camera_channel"
                    r2.append(r0)
                    java.lang.String r2 = com.bytedance.memoryx.StringBuilderCache.release(r2)
                    java.lang.String r1 = "top_window"
                    java.lang.String r0 = "smart_router"
                    X.C1726060uuP.LIZJ(r2, r1, r0)
                    return r3
                Lb0:
                    r0 = 2131868347(0x7f11babb, float:1.9370762E38)
                    com.bytedance.common.utility.UIUtils.displayToast(r5, r0)
                    return r2
                Lb7:
                    com.ss.android.ugc.aweme.im.business.chat.feature.input.InputPanelParams r1 = r4.LIZ
                    java.lang.String r0 = "chat_icon"
                    r1.LJIILLIIL = r0
                    java.lang.String r0 = "im_shoot"
                    r1.LJIILL = r0
                    r0 = 0
                    boolean r0 = super.LJII(r5, r0)
                    return r0
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1718800uih.LJII(android.content.Context, androidx.fragment.app.Fragment):boolean");
            }
        };
        callback.invoke(Boolean.valueOf(r1.LJIILLIIL(null)));
        return r1;
    }

    @Override // X.InterfaceC1721870une
    public final void LJ(Context context, InterfaceC1705040uMV sessionInfo) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
        InputPanelParams inputPanelParams = new InputPanelParams((SessionInfo) sessionInfo);
        inputPanelParams.LJIILLIIL = "cell_shortcut";
        inputPanelParams.LJIILL = "im_shoot";
        C1732880v5P c1732880v5P = new C1732880v5P(inputPanelParams);
        c1732880v5P.LJ = "cell_shortcut";
        c1732880v5P.LJII(context, null);
    }

    @Override // X.InterfaceC1721870une
    public final void LIZJ(InterfaceC1721680unL actionBarData, InterfaceC1721960unn inputPanelParams, InterfaceC1721950unm interfaceC1721950unm) {
        String strRelease;
        Intrinsics.checkNotNullParameter(actionBarData, "actionBarData");
        Intrinsics.checkNotNullParameter(inputPanelParams, "inputPanelParams");
        C1721670unK c1721670unK = (C1721670unK) actionBarData;
        InputPanelParams inputPanelParams2 = (InputPanelParams) inputPanelParams;
        C1721850unc c1721850unc = (C1721850unc) interfaceC1721950unm;
        inputPanelParams2.getClass();
        if (C1722460uob.LIZ(inputPanelParams2.LIZ)) {
            c1721670unK.LJ = R.drawable.im_ic_actionbar_camera;
            c1721670unK.LIZJ(C0FEA.LIZ(R.string.__res_0x7f113abb));
            C1722440uoZ c1722440uoZ = new C1722440uoZ(inputPanelParams2);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("action_bar");
            if (ABIMSendMessageResponseMobRefactor.LIZ()) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append('_');
                sb2.append(c1721850unc.LJ);
                strRelease = StringBuilderCache.release(sb2);
            } else {
                strRelease = "";
            }
            sb.append(strRelease);
            String strRelease2 = StringBuilderCache.release(sb);
            Intrinsics.checkNotNullParameter(strRelease2, "<set-?>");
            c1722440uoZ.LJ = strRelease2;
            c1721670unK.LJIILL = "shoot";
            c1722440uoZ.LJIJI = c1721850unc.LJIJJLI;
            c1721670unK.LJIIIIZZ = c1722440uoZ;
        }
    }

    @Override // X.InterfaceC1721870une
    public final void LIZ(boolean z, boolean z2, boolean z3, Function1<Object, Unit> function) {
        Intrinsics.checkNotNullParameter(function, "function");
        ImSocialEffectFetcher.LIZIZ(z, z2, z3, function);
    }

    @Override // X.InterfaceC1721870une
    public final boolean LJFF(Message message, Context context, InterfaceC1705040uMV interfaceC1705040uMV, String str) {
        SessionInfo sessionInfo = (SessionInfo) interfaceC1705040uMV;
        new Object() { // from class: X.0v5M
        }.getClass();
        if (sessionInfo != null) {
            LightCameraInteractiveHelper.LIZ = message;
            InputPanelParams inputPanelParams = new InputPanelParams(sessionInfo);
            inputPanelParams.LJIILLIIL = str;
            inputPanelParams.LJIILL = "im_shoot";
            C1732880v5P c1732880v5P = new C1732880v5P(inputPanelParams);
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            c1732880v5P.LJ = str;
            if (context != null) {
                c1732880v5P.LJII(context, null);
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // X.InterfaceC1721870une
    public final void LJIIL(Context context, SessionInfo sessionInfo, Message message, ShareAwemeContent shareAwemeContent) {
        ShareAwemeContent.ContentAnchorInfo anchorInfo;
        String str;
        Integer numValueOf;
        long jLongValue;
        String effectSocialData;
        String customId;
        ShareAwemeContent.ContentAnchorInfo anchorInfo2;
        String musicId;
        Long longOrNull;
        String[] anchorId;
        ShareAwemeContent.ContentAnchorInfo anchorInfo3;
        String[] anchorId2;
        String str2;
        String str3;
        ShareAwemeContent.ContentAnchorInfo anchorInfo4;
        String[] anchorId3;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
        InputPanelParams inputPanelParams = new InputPanelParams(sessionInfo);
        inputPanelParams.LJIILLIIL = "chat_sticker_shoot";
        inputPanelParams.LJIILL = "sticker_shoot";
        if (C19XH.LIZ.LJIIJJI(shareAwemeContent, "share_bottom") && shareAwemeContent != null && (anchorInfo3 = shareAwemeContent.getAnchorInfo()) != null && (anchorId2 = anchorInfo3.getAnchorId()) != null && (str2 = (String) ArraysKt___ArraysKt.firstOrNull(anchorId2)) != null && C1027510cji.LIZ(str2)) {
            C1343360kx9 c1343360kx9LJIILL = ToolsExternalBusinessServiceImpl.LJJJJZI().LJIILL(context, "sticker_shoot", null);
            if (shareAwemeContent != null && (anchorInfo4 = shareAwemeContent.getAnchorInfo()) != null && (anchorId3 = anchorInfo4.getAnchorId()) != null) {
                str3 = (String) ArraysKt___ArraysKt.firstOrNull(anchorId3);
            } else {
                str3 = null;
                if (shareAwemeContent != null) {
                }
                c1343360kx9LJIILL.LJJIL(str3, "chat_sticker_shoot", null);
                return;
            }
            ShareAwemeContent.ContentAnchorInfo anchorInfo5 = shareAwemeContent.getAnchorInfo();
            if (anchorInfo5 != null) {
                anchorInfo5.getMusicId();
            }
            c1343360kx9LJIILL.LJJIL(str3, "chat_sticker_shoot", null);
            return;
        }
        if (shareAwemeContent != null) {
            anchorInfo = shareAwemeContent.getAnchorInfo();
        } else {
            anchorInfo = null;
        }
        Aweme aweme = new Aweme();
        AnchorInfo anchorInfo6 = new AnchorInfo();
        if (anchorInfo != null && (anchorId = anchorInfo.getAnchorId()) != null) {
            str = (String) ArraysKt___ArraysKt.firstOrNull(anchorId);
        } else {
            str = null;
        }
        anchorInfo6.setId(str);
        if (anchorInfo != null) {
            numValueOf = Integer.valueOf(anchorInfo.getAnchorType());
        } else {
            numValueOf = null;
        }
        anchorInfo6.setType(numValueOf);
        aweme.setAnchorInfo(anchorInfo6);
        Music music = new Music();
        if (anchorInfo != null && (musicId = anchorInfo.getMusicId()) != null && (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(musicId)) != null) {
            jLongValue = longOrNull.longValue();
        } else {
            jLongValue = 0;
        }
        music.setId(jLongValue);
        aweme.setMusic(music);
        if (anchorInfo != null) {
            effectSocialData = anchorInfo.getEffectSocialData();
        } else {
            effectSocialData = null;
        }
        aweme.effectSocialData = effectSocialData;
        if (shareAwemeContent != null && (anchorInfo2 = shareAwemeContent.getAnchorInfo()) != null) {
            customId = anchorInfo2.getCustomId();
        } else {
            customId = null;
        }
        C1732880v5P c1732880v5P = new C1732880v5P(inputPanelParams);
        c1732880v5P.LJIIL = aweme;
        c1732880v5P.LJIILIIL = customId;
        c1732880v5P.LJIILJJIL = 1;
        c1732880v5P.LJIIJ = message;
        c1732880v5P.LJ = "chat_sticker_shoot";
        c1732880v5P.LJII(context, null);
    }

    @Override // X.InterfaceC1721870une
    public final void LIZLLL(Context context, SessionInfo params, Aweme aweme, Message message, boolean z) {
        BaseContent baseContent;
        boolean z2;
        AnchorInfo anchorInfo;
        String id;
        String id2;
        AnchorInfo anchorInfo2;
        EffectInfo effectInfoLIZJ;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(params, "params");
        if (message != null) {
            Object contentObj = message.getContentObj();
            if (contentObj == null) {
                contentObj = C1754270vdu.LIZIZ().LJLIL(message, true);
            }
            if (!(contentObj instanceof BaseContent)) {
                contentObj = null;
            }
            baseContent = (BaseContent) contentObj;
        } else {
            baseContent = null;
        }
        if (baseContent != null && (effectInfoLIZJ = C0MZZ.LIZJ(baseContent)) != null && effectInfoLIZJ.isSocialEffect()) {
            z2 = true;
        } else {
            z2 = false;
        }
        String strLIZIZ = C0MZW.LIZIZ(baseContent, false);
        if (z2) {
            C1738940vFB c1738940vFB = C1738940vFB.LIZ;
            Intrinsics.checkNotNull(message);
            c1738940vFB.LIZ(strLIZIZ, context, message, params, baseContent, "im_item_play_page", "detail_page_sticker_shoot");
            return;
        }
        InputPanelParams inputPanelParams = new InputPanelParams(params);
        inputPanelParams.LJIILLIIL = strLIZIZ;
        inputPanelParams.LJIILL = "detail_page_sticker_shoot";
        if (z && aweme != null && (anchorInfo = aweme.getAnchorInfo()) != null && (id = anchorInfo.getId()) != null && C1027510cji.LIZ(id)) {
            C1343360kx9 c1343360kx9LJIILL = ToolsExternalBusinessServiceImpl.LJJJJZI().LJIILL(context, "detail_page_sticker_shoot", null);
            if (aweme != null && (anchorInfo2 = aweme.getAnchorInfo()) != null) {
                id2 = anchorInfo2.getId();
            } else {
                id2 = null;
            }
            c1343360kx9LJIILL.LJJIL(id2, "im_item_play_page", null);
            return;
        }
        Aweme awemeLIZ = C1340330ksG.LIZ(aweme);
        if (!(awemeLIZ instanceof Aweme)) {
            awemeLIZ = null;
        }
        C1732880v5P c1732880v5P = new C1732880v5P(inputPanelParams, awemeLIZ);
        c1732880v5P.LJIIJ = message;
        Intrinsics.checkNotNullParameter(strLIZIZ, "<set-?>");
        c1732880v5P.LJ = strLIZIZ;
        c1732880v5P.LJII(context, null);
    }

    @Override // X.InterfaceC1721870une
    public final void LJIILJJIL(Context context, Function0 buildSessionParams, String entranceMob, String str, String str2, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(buildSessionParams, "buildSessionParams");
        Intrinsics.checkNotNullParameter(entranceMob, "entranceMob");
        InterfaceC1705040uMV interfaceC1705040uMV = (InterfaceC1705040uMV) buildSessionParams.invoke();
        if (interfaceC1705040uMV == null) {
            return;
        }
        InputPanelParams inputPanelParams = new InputPanelParams((SessionInfo) interfaceC1705040uMV);
        inputPanelParams.LJIILLIIL = entranceMob;
        inputPanelParams.LJIIZILJ = str2;
        if (z && str != null) {
            ToolsExternalBusinessServiceImpl.LJJJJZI().LJIILL(context, "detail_page_sticker_shoot", null).LJJIL(str, "im_item_play_page", null);
            return;
        }
        C1732880v5P c1732880v5P = new C1732880v5P(inputPanelParams);
        c1732880v5P.LJ = entranceMob;
        c1732880v5P.LJIILL = "im_item_play_page";
        c1732880v5P.LJIIZILJ = str;
        c1732880v5P.LJIILLIIL = z2;
        c1732880v5P.LJII(context, null);
    }

    @Override // X.InterfaceC1721870une
    public final void LJIILLIIL(Context context, SessionInfo sessionInfo, String str, String str2, String str3, String str4, Message message, C1732900v5R c1732900v5R, String str5) {
        String str6;
        String strLJFF;
        C1732880v5P c1732880v5P;
        String str7 = str5;
        Intrinsics.checkNotNullParameter(context, "context");
        if (sessionInfo == null) {
            return;
        }
        InputPanelParams inputPanelParams = new InputPanelParams(sessionInfo);
        if (str2 == null) {
            str6 = "";
        } else {
            str6 = str2;
        }
        inputPanelParams.LJIILLIIL = str6;
        inputPanelParams.LJIILL = str3;
        inputPanelParams.LJIIZILJ = str4;
        if (message != null) {
            strLJFF = C1731290v2q.LJFF(message);
        } else {
            strLJFF = null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Effect_UGC, openCamera, get effectSocialData = ");
        sb.append(strLJFF);
        IMLog.LIZJ(StringBuilderCache.release(sb));
        if (IMExtensionsKt.isNonNullOrEmpty(str)) {
            Aweme aweme = new Aweme();
            AnchorInfo anchorInfo = new AnchorInfo();
            anchorInfo.setId(str);
            aweme.setAnchorInfo(anchorInfo);
            if (strLJFF != null) {
                aweme.effectSocialData = strLJFF;
            }
            c1732880v5P = new C1732880v5P(inputPanelParams, aweme);
        } else {
            c1732880v5P = new C1732880v5P(inputPanelParams);
        }
        c1732880v5P.LJIJ = c1732900v5R;
        c1732880v5P.LJIIJ = message;
        if (str2 == null) {
            str2 = "";
        }
        c1732880v5P.LJ = str2;
        if (str7 == null) {
            if (sessionInfo.getFromHalfScreen()) {
                str7 = "chat_half";
            } else {
                str7 = "chat";
            }
        }
        c1732880v5P.LJIILL = str7;
        c1732880v5P.LJII(context, null);
    }
}
