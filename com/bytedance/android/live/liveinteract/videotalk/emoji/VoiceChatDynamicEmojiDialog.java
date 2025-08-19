package com.bytedance.android.live.liveinteract.videotalk.emoji;

import X.AbstractC311190C1q;
import X.C0BVB;
import X.C0C1L;
import X.C0C2K;
import X.C0C7H;
import X.C293030BTu;
import X.C294920BaR;
import X.C300510BjS;
import X.C306630BtK;
import X.C307100Bu5;
import X.C307110Bu6;
import X.C307120Bu7;
import X.C307130Bu8;
import X.C308510BwM;
import X.C309300Bxd;
import X.C309360Bxj;
import X.C309430Bxq;
import X.C309490Bxw;
import X.C309620By9;
import X.C309650ByC;
import X.C309670ByE;
import X.C309700ByH;
import X.C309720ByJ;
import X.C309730ByK;
import X.C309740ByL;
import X.C309770ByO;
import X.C309780ByP;
import X.C310040Byp;
import X.C310240Bz9;
import X.C310600Bzj;
import X.C311630C3i;
import X.C313810CBs;
import X.C313820CBt;
import X.C313830CBu;
import X.InterfaceC1162204Zt;
import X.InterfaceC287750B9m;
import X.InterfaceC306620BtJ;
import X.InterfaceC309640ByB;
import X.InterfaceC309820ByT;
import X.InterfaceC311130C1k;
import Y.ACListenerS43S0100000_6;
import android.content.Context;
import android.view.View;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.digitavatar.ktvavatar.KtvSingMode;
import com.bytedance.android.live.liveinteract.plantform.base.ILinkUserInfoCenter;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge;
import com.bytedance.android.live.liveinteract.revenue.fight.TeamFightContext;
import com.bytedance.android.live.liveinteract.videotalk.utils.EnlargeCPositionHelper;
import com.bytedance.android.live.liveinteract.voicechat.IVoiceChatAdminService;
import com.bytedance.android.live.liveinteract.voicechat.IVoiceChatGuestService;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.interact.model.LinkMicPlayMode;
import com.bytedance.android.livesdk.chatroom.interact.model.LinkMicUILayout;
import com.bytedance.android.livesdk.chatroom.model.interact.EnlargeGuestInfo;
import com.bytedance.android.livesdk.chatroom.model.interact.ThemedCompetitionRole;
import com.bytedance.android.livesdk.ktvapi.IKtvService;
import com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkUserBridge;
import com.bytedance.android.livesdk.link.model.bridge.ISilenceResponseBridge;
import com.bytedance.android.livesdk.link.model.bridge.IUnSilenceResponseBridge;
import com.bytedance.android.livesdk.user.IMiddlewareUserCenter;
import com.bytedance.android.livesdk.utils.TimeUtil;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public class VoiceChatDynamicEmojiDialog extends BaseDynamicEmojiDialog {
    public static final C309700ByH Companion = new Object() { // from class: X.0ByH
    };
    public C309650ByC mRemainingTimeListener;
    public C0C2K mVoiceChatPresenter;
    public final boolean showPreOnlineApplyBtn;

    @Override // com.bytedance.android.live.liveinteract.videotalk.emoji.BaseDynamicEmojiDialog, X.C0CEO
    public /* bridge */ /* synthetic */ void setVideoOtherPanelTargetPosition(int i) {
    }

    @Override // com.bytedance.android.live.liveinteract.videotalk.emoji.BaseDynamicEmojiDialog
    public void initExtraView() {
        initPreOnlineApplyButton();
    }

    @Override // com.bytedance.android.live.liveinteract.videotalk.emoji.BaseDynamicEmojiDialog
    public void addExtraOperationFrontItems() {
        addTeamFightCampItemIfNeed();
        addSetPerformerItemIfNeed();
    }

    @Override // com.bytedance.android.live.liveinteract.videotalk.emoji.BaseDynamicEmojiDialog
    public void leaveChannelAndShowLinkResult() {
        C293030BTu.LIZIZ(getRequestPage());
    }

    private final void initPreOnlineApplyButton() {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.uen), new ACListenerS43S0100000_6(this, 178));
        updatePreOnlineApplyBtn();
    }

    @Override // com.bytedance.android.live.liveinteract.videotalk.emoji.BaseDynamicEmojiDialog
    public void realDisconnect() {
        DataCenter dataCenter = getDataCenter();
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        C293030BTu.LIZJ(context, dataCenter, getRequestPage());
    }

    private final void addEnlargeCPositionPanelItemIfNeed() {
        boolean z;
        if (!EnlargeCPositionHelper.LIZ(getRoom(), C309430Bxq.LJJJJZI(), getMIsAnchor())) {
            return;
        }
        List<C0C1L> panelItems = getPanelItems();
        Integer numLJI = C309430Bxq.LJI();
        if (numLJI != null && numLJI.intValue() == 27) {
            z = true;
        } else {
            z = false;
        }
        panelItems.add(new C309730ByK(this, z));
    }

    private final void addKTVSingModeItem() {
        if (!C310600Bzj.LIZ() && C309430Bxq.LJ() == 9 && C0C7H.LJIIJ().LJIIL()) {
            getPanelItems().add(new C0C1L(this) { // from class: X.0Bzr
                @Override // X.C0C1L
                public final String LJIIIZ() {
                    String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f119f0e);
                    Intrinsics.checkNotNullExpressionValue(strLJJIII, "getString(...)");
                    return strLJJIII;
                }

                @Override // X.C0C1L
                public final int LIZLLL() {
                    InterfaceC1162204Zt<KtvSingMode> interfaceC1162204ZtHl1;
                    KtvSingMode value;
                    C311320C2d.q.getClass();
                    C311320C2d c311320C2dLIZ = C310650Bzo.LIZ();
                    if (c311320C2dLIZ != null && (interfaceC1162204ZtHl1 = c311320C2dLIZ.hl1()) != null && (value = interfaceC1162204ZtHl1.getValue()) != null && C310690Bzs.LIZ[value.ordinal()] == 1) {
                        return R.drawable.__res_0x7f086cef;
                    }
                    return R.drawable.__res_0x7f086cee;
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(this);
                    Intrinsics.checkNotNullParameter(this, "action");
                }

                @Override // X.C0C1L
                public final void LJIIJ(View v) {
                    Intrinsics.checkNotNullParameter(v, "v");
                    this.LIZ.openKtvSingModePanel();
                }
            });
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0038  */
    @Override // com.bytedance.android.live.liveinteract.videotalk.emoji.BaseDynamicEmojiDialog
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void addExtraOperationItems() {
        /*
            r2 = this;
            java.lang.Class<com.bytedance.android.live.liveinteract.api.IInteractService> r0 = com.bytedance.android.live.liveinteract.api.IInteractService.class
            com.bytedance.android.live.base.IService r1 = com.bytedance.android.live.utility.ServiceManager.getService(r0)
            com.bytedance.android.live.liveinteract.api.IMiddlewareBaseInteractService r1 = (com.bytedance.android.live.liveinteract.api.IMiddlewareBaseInteractService) r1
            if (r1 == 0) goto L38
            java.lang.Class<com.bytedance.android.live.user.IMiddlewareUserService> r0 = com.bytedance.android.live.user.IMiddlewareUserService.class
            com.bytedance.android.live.base.IService r0 = com.bytedance.android.live.utility.ServiceManager.getService(r0)
            com.bytedance.android.live.user.IMiddlewareUserService r0 = (com.bytedance.android.live.user.IMiddlewareUserService) r0
            if (r0 == 0) goto L36
            com.bytedance.android.livesdk.user.IMiddlewareUserCenter r0 = r0.user()
            if (r0 == 0) goto L36
            java.lang.String r0 = r0.getCurrentUserIdStr()
        L1e:
            boolean r1 = r1.isAnonymousUser(r0)
            r0 = 1
            if (r1 != r0) goto L38
            java.lang.String r1 = "VoiceChatDynamicEmojiDialog"
            java.lang.String r0 = "anonymous guest click own seat switch the connection method (voice, video, avatar) to be hidden"
            com.bytedance.android.live.core.log.ALogger.i(r1, r0)
        L2c:
            r2.initPaidLinkView()
            r2.addEnlargeCPositionPanelItemIfNeed()
            r2.addCPositionItemIfNeeded()
            return
        L36:
            r0 = 0
            goto L1e
        L38:
            r2.addKTVSingModeItem()
            goto L2c
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.liveinteract.videotalk.emoji.VoiceChatDynamicEmojiDialog.addExtraOperationItems():void");
    }

    @Override // com.bytedance.android.live.liveinteract.videotalk.emoji.BaseDynamicEmojiDialog
    public void addSilenceItem() {
        C0C1L c309770ByO;
        if (getMIsSilenced()) {
            c309770ByO = new C309780ByP(this);
        } else {
            c309770ByO = new C309770ByO(this);
        }
        setSilenceItem(c309770ByO);
        C0C1L silenceItem = getSilenceItem();
        if (silenceItem != null) {
            getPanelItems().add(silenceItem);
        }
    }

    @Override // com.bytedance.android.live.liveinteract.videotalk.emoji.BaseDynamicEmojiDialog
    public boolean canSilence() {
        if (C310600Bzj.LIZ()) {
            IKtvService iKtvService = (IKtvService) ServiceManager.getService(IKtvService.class);
            if (iKtvService == null) {
                return false;
            }
            return iKtvService.canSilenceSelf();
        }
        IVoiceChatAdminService.Companion.getClass();
        IVoiceChatAdminService iVoiceChatAdminServiceLIZ = C313810CBs.LIZ();
        if (iVoiceChatAdminServiceLIZ == null) {
            return false;
        }
        return iVoiceChatAdminServiceLIZ.canSilenceSelf();
    }

    @Override // com.bytedance.android.live.liveinteract.videotalk.emoji.BaseDynamicEmojiDialog, com.bytedance.android.livesdk.widget.CommonBottomDialog, com.bytedance.android.livesdk.widget.LiveBottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        C309620By9 c309620By9LIZ = C309670ByE.LIZ();
        if (c309620By9LIZ != null) {
            C309650ByC listener = this.mRemainingTimeListener;
            Intrinsics.checkNotNullParameter(listener, "listener");
            if (((ArrayList) c309620By9LIZ.e).contains(listener)) {
                ((ArrayList) c309620By9LIZ.e).remove(listener);
            }
        }
        super.dismiss();
    }

    @Override // com.bytedance.android.live.liveinteract.videotalk.emoji.BaseDynamicEmojiDialog
    public void initPresenter() {
        C0C2K c0c2k;
        final boolean mIsAnchor = getMIsAnchor();
        final DataCenter dataCenter = getDataCenter();
        setMPresenter(new AbstractC311190C1q(mIsAnchor, dataCenter) { // from class: X.0C2K
            @Override // X.AbstractC311190C1q
            public final void LJJJJLI(ISilenceResponseBridge data) {
                List<IAnchorLinkUserBridge> arrayList;
                Intrinsics.checkNotNullParameter(data, "data");
                ToastUtil.centerToast(R.string.__res_0x7f11a20f);
                if (this.b) {
                    InterfaceC309820ByT.LJJJJL.getClass();
                    InterfaceC309820ByT interfaceC309820ByTLIZ = C313830CBu.LIZ();
                    if (interfaceC309820ByTLIZ != null) {
                        interfaceC309820ByTLIZ.switchAudioByClient(true, data.getLinkedUsers(), data.getClientUiInfo(), data.getVersion(), data.getLinkerContentMap(), "self_panel");
                    }
                } else {
                    IVoiceChatGuestService.Companion.getClass();
                    IVoiceChatGuestService iVoiceChatGuestServiceLIZ = C313820CBt.LIZ();
                    if (iVoiceChatGuestServiceLIZ != null) {
                        iVoiceChatGuestServiceLIZ.switchAudioByClient(true, data.getLinkedUsers(), data.getClientUiInfo(), data.getVersion(), data.getLinkerContentMap(), "self_panel");
                    }
                }
                IKtvService iKtvService = (IKtvService) ServiceManager.getService(IKtvService.class);
                if (iKtvService != null) {
                    List<IAnchorLinkUserBridge> linkedUsers = data.getLinkedUsers();
                    if (linkedUsers == null || (arrayList = CollectionsKt___CollectionsKt.toMutableList((Collection) linkedUsers)) == null) {
                        arrayList = new ArrayList<>();
                    }
                    iKtvService.switchAudioByClient(true, arrayList, data.getClientUiInfo(), data.getVersion(), data.getLinkerContentMap(), "self_panel");
                }
            }

            @Override // X.AbstractC311190C1q
            public final void LJJJJLL(IUnSilenceResponseBridge data) {
                List<IAnchorLinkUserBridge> arrayList;
                Intrinsics.checkNotNullParameter(data, "data");
                ToastUtil.centerToast(C1621630sBy.LJJIII(R.string.__res_0x7f11b25e));
                if (this.b) {
                    InterfaceC309820ByT.LJJJJL.getClass();
                    InterfaceC309820ByT interfaceC309820ByTLIZ = C313830CBu.LIZ();
                    if (interfaceC309820ByTLIZ != null) {
                        interfaceC309820ByTLIZ.switchAudioByClient(false, data.getLinkedUsers(), data.getClientUiInfo(), data.getVersion(), data.getLinkerContentMap(), "self_panel");
                    }
                } else {
                    IVoiceChatGuestService.Companion.getClass();
                    IVoiceChatGuestService iVoiceChatGuestServiceLIZ = C313820CBt.LIZ();
                    if (iVoiceChatGuestServiceLIZ != null) {
                        iVoiceChatGuestServiceLIZ.switchAudioByClient(false, data.getLinkedUsers(), data.getClientUiInfo(), data.getVersion(), data.getLinkerContentMap(), "self_panel");
                    }
                }
                IKtvService iKtvService = (IKtvService) ServiceManager.getService(IKtvService.class);
                if (iKtvService != null) {
                    List<IAnchorLinkUserBridge> linkedUsers = data.getLinkedUsers();
                    if (linkedUsers == null || (arrayList = CollectionsKt___CollectionsKt.toMutableList((Collection) linkedUsers)) == null) {
                        arrayList = new ArrayList<>();
                    }
                    iKtvService.switchAudioByClient(false, arrayList, data.getClientUiInfo(), data.getVersion(), data.getLinkerContentMap(), "self_panel");
                }
            }

            {
                Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
            }
        });
        AbstractC311190C1q mPresenter = getMPresenter();
        if (mPresenter != null) {
            mPresenter.attachView(this);
        }
        AbstractC311190C1q mPresenter2 = getMPresenter();
        if (mPresenter2 instanceof C0C2K) {
            c0c2k = (C0C2K) mPresenter2;
        } else {
            c0c2k = null;
        }
        this.mVoiceChatPresenter = c0c2k;
    }

    @Override // com.bytedance.android.live.liveinteract.videotalk.emoji.BaseDynamicEmojiDialog
    public boolean isSelfEnlarged() {
        if (getMIsAnchor()) {
            InterfaceC309820ByT.LJJJJL.getClass();
            InterfaceC309820ByT interfaceC309820ByTLIZ = C313830CBu.LIZ();
            if (interfaceC309820ByTLIZ != null) {
                return interfaceC309820ByTLIZ.userIsCPosition(C309430Bxq.LJJJJZI());
            }
            return false;
        }
        IVoiceChatGuestService.Companion.getClass();
        IVoiceChatGuestService iVoiceChatGuestServiceLIZ = C313820CBt.LIZ();
        if (iVoiceChatGuestServiceLIZ != null) {
            return iVoiceChatGuestServiceLIZ.userIsCPosition(C309430Bxq.LJJJJZI());
        }
        return false;
    }

    private final void addTeamFightCampItemIfNeed() {
        String currentUserIdStr;
        IMiddlewareUserCenter iMiddlewareUserCenterUser;
        if (!C308510BwM.LJI(null)) {
            return;
        }
        IMiddlewareUserService iMiddlewareUserService = (IMiddlewareUserService) ServiceManager.getService(IMiddlewareUserService.class);
        if (iMiddlewareUserService == null || (iMiddlewareUserCenterUser = iMiddlewareUserService.user()) == null || (currentUserIdStr = iMiddlewareUserCenterUser.getCurrentUserIdStr()) == null) {
            currentUserIdStr = "";
        }
        int iLIZJ = C308510BwM.LIZJ(currentUserIdStr);
        if (C309430Bxq.LJIIL() || C309490Bxw.LJI()) {
            TeamFightContext.j.getClass();
            if (C306630BtK.LJIIIIZZ() && iLIZJ != -1) {
                getPanelItems().add(new C309720ByJ(this, currentUserIdStr));
            }
        }
    }

    private final void initPaidLinkView() {
        Long lValueOf;
        String strLIZ;
        if (!getMIsAnchor() && C294920BaR.LIZ().LIZJ) {
            C309620By9 c309620By9LIZ = C309670ByE.LIZ();
            if ((c309620By9LIZ != null && c309620By9LIZ.c == 0) || !C309430Bxq.LJIILL()) {
                return;
            }
            C309620By9 c309620By9LIZ2 = C309670ByE.LIZ();
            if (c309620By9LIZ2 != null) {
                lValueOf = Long.valueOf(c309620By9LIZ2.c);
            } else {
                lValueOf = null;
            }
            findViewById(R.id._2up_res_0x7f0abb4e).setVisibility(0);
            C309620By9 c309620By9LIZ3 = C309670ByE.LIZ();
            if (c309620By9LIZ3 != null) {
                C309650ByC listener = this.mRemainingTimeListener;
                Intrinsics.checkNotNullParameter(listener, "listener");
                if (!((ArrayList) c309620By9LIZ3.e).contains(listener)) {
                    ((ArrayList) c309620By9LIZ3.e).add(listener);
                }
            }
            TextView textView = (TextView) findViewById(R.id._2up_res_0x7f0abb4e);
            if (lValueOf == null) {
                strLIZ = "--:--";
            } else {
                strLIZ = TimeUtil.LIZ(lValueOf.longValue());
            }
            textView.setText(strLIZ);
        }
    }

    private final void updatePreOnlineApplyBtn() {
        if (this.showPreOnlineApplyBtn) {
            UtilityKotlinExtentionsKt.LJIL(findViewById(R.id.uen));
            if (C0C7H.LJIIJ().LJIILJJIL()) {
                ((TextView) findViewById(R.id.uen)).setSelected(true);
                ((TextView) findViewById(R.id.uen)).setText(R.string.__res_0x7f11b281);
                return;
            } else {
                ((TextView) findViewById(R.id.uen)).setSelected(false);
                ((TextView) findViewById(R.id.uen)).setText(R.string.__res_0x7f11b280);
                return;
            }
        }
        UtilityKotlinExtentionsKt.LJIJI(findViewById(R.id.uen));
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0028  */
    @Override // com.bytedance.android.live.liveinteract.videotalk.emoji.BaseDynamicEmojiDialog
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void addSingImageItem() {
        /*
            r6 = this;
            com.bytedance.ies.sdk.widgets.DataCenter r2 = r6.getDataCenter()
            java.lang.String r1 = "data_hamlet_avatar_status"
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            java.lang.Object r2 = r2.get(r1, r0)
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            r0 = 0
            boolean r0 = X.C302690Bmy.LJI(r0)
            r1 = 30
            if (r0 == 0) goto L28
            X.0CID r0 = com.bytedance.android.live.liveinteract.interactivesong.impl.InteractiveSongContext.x
            r0.getClass()
            boolean r0 = X.C0CID.LJFF()
            if (r0 == 0) goto L28
            boolean r0 = r2.booleanValue()
            if (r0 == 0) goto L42
        L28:
            X.0ByF r0 = new com.bytedance.android.livesdk.config.SSettingKey<java.lang.Boolean>() { // from class: X.0ByF
                static {
                    /*
                        X.0ByF r0 = new X.0ByF
                        r0.<init>()
                        
                        // error: 0x0005: SPUT (r0 I:X.0ByF) X.0ByF.LIZ X.0ByF
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C309680ByF.<clinit>():void");
                }

                {
                    /*
                        r3 = this;
                        java.lang.String r2 = "舞台放大布局互动面板是否展示形象切换入口"
                        java.lang.Boolean r1 = java.lang.Boolean.FALSE
                        java.lang.String r0 = "live_audio_enlarge_stage_show_singer_image_upload_entrance"
                        r3.<init>(r0, r2, r1, r1)
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C309680ByF.<init>():void");
                }
            }
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L79
            java.lang.Integer r0 = X.C309430Bxq.LJI()
            if (r0 == 0) goto L79
            int r0 = r0.intValue()
            if (r0 != r1) goto L79
        L42:
            java.lang.Integer r0 = X.C309430Bxq.LJI()
            if (r0 == 0) goto L6d
            int r0 = r0.intValue()
            if (r0 != r1) goto L6d
            com.bytedance.android.livesdk.sharedpref.PluginProperty<java.lang.Long> r5 = X.C0C07.LJLZ
            java.lang.Object r0 = r5.LIZ()
            java.lang.Long r0 = (java.lang.Long) r0
            if (r0 == 0) goto L6d
            long r3 = r0.longValue()
            r1 = 0
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 != 0) goto L6d
            long r0 = java.lang.System.currentTimeMillis()
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
            X.C289910BHu.LJ(r5, r0)
        L6d:
            java.util.List r1 = r6.getPanelItems()
            X.0ByI r0 = new X.0ByI
            r0.<init>(r6)
            r1.add(r0)
        L79:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.liveinteract.videotalk.emoji.VoiceChatDynamicEmojiDialog.addSingImageItem():void");
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0051  */
    @Override // com.bytedance.android.live.liveinteract.videotalk.emoji.BaseDynamicEmojiDialog
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void handleExceptionScene() {
        /*
            r2 = this;
            boolean r0 = r2.getMIsAnchor()
            if (r0 == 0) goto L4e
            boolean r0 = X.C309430Bxq.LJIJI()
            if (r0 == 0) goto L4e
            java.lang.String r1 = r2.getRequestPage()
            java.lang.String r0 = "interact_icon"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L4e
            java.util.List r0 = r2.getPanelItems()
            r0.clear()
            java.lang.Class<com.bytedance.android.live.liveinteract.api.IInteractService> r0 = com.bytedance.android.live.liveinteract.api.IInteractService.class
            com.bytedance.android.live.base.IService r1 = com.bytedance.android.live.utility.ServiceManager.getService(r0)
            com.bytedance.android.live.liveinteract.api.IMiddlewareBaseInteractService r1 = (com.bytedance.android.live.liveinteract.api.IMiddlewareBaseInteractService) r1
            if (r1 == 0) goto L51
            java.lang.Class<com.bytedance.android.live.user.IMiddlewareUserService> r0 = com.bytedance.android.live.user.IMiddlewareUserService.class
            com.bytedance.android.live.base.IService r0 = com.bytedance.android.live.utility.ServiceManager.getService(r0)
            com.bytedance.android.live.user.IMiddlewareUserService r0 = (com.bytedance.android.live.user.IMiddlewareUserService) r0
            if (r0 == 0) goto L4f
            com.bytedance.android.livesdk.user.IMiddlewareUserCenter r0 = r0.user()
            if (r0 == 0) goto L4f
            java.lang.String r0 = r0.getCurrentUserIdStr()
        L3d:
            boolean r1 = r1.isAnonymousUser(r0)
            r0 = 1
            if (r1 != r0) goto L51
            java.lang.String r1 = "VoiceChatDynamicEmojiDialog"
            java.lang.String r0 = "anonymous guest click own seat switch the connection method (voice, video, avatar) to be hidden"
            com.bytedance.android.live.core.log.ALogger.i(r1, r0)
        L4b:
            r2.initHorizontalList()
        L4e:
            return
        L4f:
            r0 = 0
            goto L3d
        L51:
            r2.addKTVSingModeItem()
            goto L4b
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.liveinteract.videotalk.emoji.VoiceChatDynamicEmojiDialog.handleExceptionScene():void");
    }

    private final void addSetPerformerItemIfNeed() {
        ILinkUserInfoCenter<ILinkPlayerInfoBridge> linkUserInfoCenter;
        Collection onlineUserList;
        String idString;
        C307130Bu8.e.getClass();
        if (C307120Bu7.LJII() && C307120Bu7.LJFF() && C309430Bxq.LJIILL()) {
            IInteractService iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class);
            Object obj = null;
            if (iInteractService != null && (linkUserInfoCenter = iInteractService.getLinkUserInfoCenter()) != null && (onlineUserList = linkUserInfoCenter.getOnlineUserList()) != null) {
                Iterator it = onlineUserList.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    Object next = it.next();
                    IBaseUser user = ((ILinkPlayerInfoBridge) next).getUser();
                    if (user != null) {
                        idString = user.getIdString();
                    } else {
                        idString = null;
                    }
                    if (Intrinsics.areEqual(idString, C309430Bxq.LJJJJZI())) {
                        obj = next;
                        break;
                    }
                }
                ILinkPlayerInfoBridge iLinkPlayerInfoBridge = (ILinkPlayerInfoBridge) obj;
                if (iLinkPlayerInfoBridge != null) {
                    if (iLinkPlayerInfoBridge.getThemedCompetitionRole() == ThemedCompetitionRole.CONTESTANT.getValue() || iLinkPlayerInfoBridge.getThemedCompetitionRole() == ThemedCompetitionRole.PERFORMER.getValue()) {
                        getPanelItems().add(new C309740ByL(this, iLinkPlayerInfoBridge.getThemedCompetitionRole()));
                        C307110Bu6 c307110Bu6 = C307100Bu5.LIZ;
                        C307100Bu5.LIZIZ(iLinkPlayerInfoBridge.getThemedCompetitionRole(), false);
                    }
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0055  */
    @Override // com.bytedance.android.live.liveinteract.videotalk.emoji.BaseDynamicEmojiDialog, X.InterfaceC310990C0w
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void openOrderSongSingImagePanel() {
        /*
            r5 = this;
            android.content.Context r4 = r5.getContext()
            kotlin.properties.ReadOnlyProperty r3 = X.C668970Q5s.Y0
            kotlin.reflect.KProperty<java.lang.Object>[] r1 = X.C668970Q5s.LIZ
            r0 = 335(0x14f, float:4.7E-43)
            r0 = r1[r0]
            r2 = 0
            java.lang.Object r1 = r3.getValue(r2, r0)
            java.lang.String r1 = (java.lang.String) r1
            X.07Y1 r0 = new X.07Y1
            r0.<init>(r1)
            android.net.Uri r1 = r0.LIZJ()
            java.lang.Class<com.bytedance.android.live.browser.IBaseBrowserService> r0 = com.bytedance.android.live.browser.IBaseBrowserService.class
            com.bytedance.android.live.base.IService r0 = com.bytedance.android.live.utility.ServiceManager.getService(r0)
            if (r0 == 0) goto L33
            if (r4 == 0) goto L33
            java.lang.Class<com.bytedance.android.live.browser.IBaseBrowserService> r0 = com.bytedance.android.live.browser.IBaseBrowserService.class
            com.bytedance.android.live.base.IService r0 = com.bytedance.android.live.utility.ServiceManager.getService(r0)
            com.bytedance.android.live.browser.IBaseBrowserService r0 = (com.bytedance.android.live.browser.IBaseBrowserService) r0
            if (r0 == 0) goto L33
            r0.showHybridDialog(r4, r1, r2)
        L33:
            X.0CBu r0 = X.InterfaceC309820ByT.LJJJJL
            r0.getClass()
            X.0ByT r0 = X.C313830CBu.LIZ()
            if (r0 == 0) goto L44
            X.0BzE r0 = r0.getLogger()
            if (r0 != 0) goto L55
        L44:
            X.0CBt r0 = com.bytedance.android.live.liveinteract.voicechat.IVoiceChatGuestService.Companion
            r0.getClass()
            com.bytedance.android.live.liveinteract.voicechat.IVoiceChatGuestService r0 = X.C313820CBt.LIZ()
            if (r0 == 0) goto L87
            X.0BzE r0 = r0.getLogger()
            if (r0 == 0) goto L87
        L55:
            java.util.LinkedHashMap r4 = new java.util.LinkedHashMap
            r4.<init>()
            X.0rPs r0 = X.C309360Bxj.LJIIJ()
            java.lang.Boolean r1 = r0.isAnchor()
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L8b
            java.lang.String r1 = "anchor"
        L6c:
            java.lang.String r0 = "user_type"
            r4.put(r0, r1)
            com.bytedance.android.livesdk.log.MiddlewareLiveLogger r3 = com.bytedance.android.livesdk.log.MiddlewareLiveLogger.inst()
            r0 = 2
            java.lang.Object[] r2 = new java.lang.Object[r0]
            r1 = 0
            java.lang.Class<com.bytedance.android.livesdkapi.depend.model.live.IRoom> r0 = com.bytedance.android.livesdkapi.depend.model.live.IRoom.class
            r2[r1] = r0
            r1 = 1
            java.lang.Class<X.0Aj3> r0 = X.C274780Aj3.class
            r2[r1] = r0
            java.lang.String r0 = "livesdk_anchor_ksong_singing_image_entrance_click"
            r3.sendLog(r0, r4, r2)
        L87:
            r5.dismiss()
            return
        L8b:
            java.lang.String r1 = "guest"
            goto L6c
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.liveinteract.videotalk.emoji.VoiceChatDynamicEmojiDialog.openOrderSongSingImagePanel():void");
    }

    private final void addCPositionItemIfNeeded() {
        String ownerUserIdString;
        int iIntValue;
        String idString;
        Integer numLJI;
        ILinkPlayerInfoBridge iLinkPlayerInfoBridgeCurrentCPositionUser;
        IBaseUser user;
        IRoom value;
        InterfaceC1162204Zt<IRoom> room = C309360Bxj.LJIIJ().getRoom();
        if (room != null && (value = room.getValue()) != null) {
            ownerUserIdString = value.getOwnerUserIdString();
        } else {
            ownerUserIdString = null;
        }
        if (C309430Bxq.LJ() == 5 && C0C7H.LJIIJ().LJIIL()) {
            TeamFightContext.j.getClass();
            if ((!C306630BtK.LJIIIIZZ() || C308510BwM.LJI(null)) && C309430Bxq.LJJIIZ(getMIsAnchor(), ((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().supportAdminSetCPosition())) {
                int anchorManualUiLayout = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getAnchorManualUiLayout();
                C300510BjS.d.getClass();
                if (!C309300Bxd.LIZ("") && Intrinsics.areEqual(C309430Bxq.LJJJJZI(), ownerUserIdString) && (LinkMicUILayout.isVoiceChat1v8(anchorManualUiLayout) || anchorManualUiLayout == 30)) {
                    InterfaceC309820ByT.LJJJJL.getClass();
                    InterfaceC309820ByT interfaceC309820ByTLIZ = C313830CBu.LIZ();
                    if (interfaceC309820ByTLIZ != null && (iLinkPlayerInfoBridgeCurrentCPositionUser = interfaceC309820ByTLIZ.currentCPositionUser()) != null && (user = iLinkPlayerInfoBridgeCurrentCPositionUser.getUser()) != null) {
                        idString = user.getIdString();
                    } else {
                        idString = null;
                    }
                    if (!Intrinsics.areEqual(idString, ownerUserIdString) && ((numLJI = C309430Bxq.LJI()) == null || numLJI.intValue() != 28)) {
                        return;
                    }
                }
                boolean zUserIsCPosition = false;
                if (C309300Bxd.LIZ("") && Intrinsics.areEqual(C309430Bxq.LJJJJZI(), ownerUserIdString) && C309300Bxd.LJ() == EnlargeGuestInfo.EnlargeGuestType.EnlargeGuestType_Unkown.ordinal()) {
                    Integer numLJI2 = C309430Bxq.LJI();
                    if (numLJI2 != null) {
                        iIntValue = numLJI2.intValue();
                    } else {
                        iIntValue = 0;
                    }
                    if (LinkMicUILayout.isVoiceChat1v8(iIntValue)) {
                        return;
                    }
                }
                if ((C309300Bxd.LIZ("") && ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getAnchorManualUiLayout() == 26 && Intrinsics.areEqual(C309430Bxq.LJJJJZI(), ownerUserIdString) && C309300Bxd.LJFF().contains(C309430Bxq.LJJJJZI())) || C0BVB.LIZ()) {
                    return;
                }
                if (C311630C3i.LIZJ() && !C311630C3i.LIZ(getRoom())) {
                    return;
                }
                Integer numLJI3 = C309430Bxq.LJI();
                if (numLJI3 != null && numLJI3.intValue() == 22 && C306630BtK.LJIIIIZZ() && C308510BwM.LJI(null)) {
                    return;
                }
                if (getMIsAnchor()) {
                    InterfaceC309820ByT.LJJJJL.getClass();
                    InterfaceC309820ByT interfaceC309820ByTLIZ2 = C313830CBu.LIZ();
                    if (interfaceC309820ByTLIZ2 != null) {
                        zUserIsCPosition = interfaceC309820ByTLIZ2.userIsCPosition(C309430Bxq.LJJJJZI());
                    }
                } else {
                    IVoiceChatGuestService.Companion.getClass();
                    IVoiceChatGuestService iVoiceChatGuestServiceLIZ = C313820CBt.LIZ();
                    if (iVoiceChatGuestServiceLIZ != null) {
                        zUserIsCPosition = iVoiceChatGuestServiceLIZ.userIsCPosition(C309430Bxq.LJJJJZI());
                    }
                }
                Integer numLJI4 = C309430Bxq.LJI();
                if (numLJI4 != null && numLJI4.intValue() == 24) {
                    return;
                }
                Integer numLJI5 = C309430Bxq.LJI();
                if (numLJI5 != null && numLJI5.intValue() == 29) {
                    return;
                }
                getPanelItems().add(new C310240Bz9(this, !zUserIsCPosition));
            }
        }
    }

    @Override // com.bytedance.android.live.liveinteract.videotalk.emoji.BaseDynamicEmojiDialog, X.InterfaceC310990C0w
    public void cPosition(boolean z) {
        IRoom room;
        if (C0C7H.LJIIJ().LJIIL() && (room = getRoom()) != null) {
            long id = room.getId();
            String strLJJJJZI = C309430Bxq.LJJJJZI();
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            C310040Byp.LIZIZ(context, id, z, strLJJJJZI);
            dismiss();
        }
    }

    @Override // com.bytedance.android.live.liveinteract.videotalk.emoji.BaseDynamicEmojiDialog
    public int getFixPosition(int i) {
        Integer numLJI;
        boolean zIsEqualOnVoice = LinkMicPlayMode.isEqualOnVoice(getRoom());
        if (!zIsEqualOnVoice) {
            TeamFightContext.j.getClass();
            if (C306630BtK.LJIIIIZZ() && (numLJI = C309430Bxq.LJI()) != null && numLJI.intValue() == 22 && C308510BwM.LJI(null)) {
                zIsEqualOnVoice = true;
            }
        }
        if (C309430Bxq.LJIILL() && !zIsEqualOnVoice && i == 0) {
            return -1;
        }
        return i;
    }

    @Override // com.bytedance.android.live.liveinteract.videotalk.emoji.BaseDynamicEmojiDialog, X.InterfaceC310990C0w
    public void showEnlargeCPositionDialog(boolean z) {
        if (getContext() == null) {
            return;
        }
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        EnlargeCPositionHelper.LIZIZ(context, z, getRoom(), C309430Bxq.LJJJJZI(), getDisposables(), new InterfaceC287750B9m() { // from class: X.0ByG
            @Override // X.InterfaceC287750B9m
            public final void onFinish() {
                this.LIZ.dismiss();
            }
        });
    }

    @Override // com.bytedance.android.live.liveinteract.videotalk.emoji.BaseDynamicEmojiDialog, X.InterfaceC310990C0w
    public void updatePerformer(boolean z) {
        IRoom room;
        if (C0C7H.LJIIJ().LJIIL() && (room = getRoom()) != null) {
            long id = room.getId();
            C307130Bu8.e.getClass();
            InterfaceC311130C1k interfaceC311130C1kLIZLLL = C307120Bu7.LIZLLL();
            if (interfaceC311130C1kLIZLLL != null) {
                interfaceC311130C1kLIZLLL.U7(id, C309430Bxq.LJJJJZI(), z);
            }
            dismiss();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v2, types: [X.0ByC] */
    public VoiceChatDynamicEmojiDialog(Context context, DataCenter dataCenter, boolean z, boolean z2) {
        super(context, dataCenter, z);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        this.showPreOnlineApplyBtn = z2;
        this.mRemainingTimeListener = new InterfaceC309640ByB() { // from class: X.0ByC
            @Override // X.InterfaceC309640ByB
            public final void LJJLI(long j) {
                String strLIZ;
                TextView textView = (TextView) this.LIZ.findViewById(R.id._2up_res_0x7f0abb4e);
                if (j > 0) {
                    strLIZ = TimeUtil.LIZ(j);
                } else {
                    strLIZ = "--:--";
                }
                textView.setText(strLIZ);
            }
        };
    }

    @Override // com.bytedance.android.live.liveinteract.videotalk.emoji.BaseDynamicEmojiDialog, X.InterfaceC310990C0w
    public void updateTeamFightCamp(int i, int i2, long j, String str) {
        TeamFightContext.j.getClass();
        InterfaceC306620BtJ interfaceC306620BtJLIZLLL = C306630BtK.LIZLLL();
        if (interfaceC306620BtJLIZLLL != null) {
            interfaceC306620BtJLIZLLL.updateTeamFightCamp(i, i2, j, str);
        }
        dismiss();
    }
}
