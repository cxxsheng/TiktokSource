package com.bytedance.android.live.liveinteract.videotalk.emoji;

import X.AbstractC311190C1q;
import X.C0B5N;
import X.C0BP5;
import X.C0BVB;
import X.C0C1A;
import X.C0C1B;
import X.C0C1K;
import X.C0C1L;
import X.C0C1Q;
import X.C0C1Y;
import X.C0C2L;
import X.C0C2Q;
import X.C0C2Z;
import X.C0C34;
import X.C0C5M;
import X.C0C77;
import X.C0C7H;
import X.C0CB7;
import X.C0CCE;
import X.C0CGH;
import X.C0Q6W;
import X.C1295704vQ;
import X.C270180Abd;
import X.C293030BTu;
import X.C300510BjS;
import X.C306630BtK;
import X.C307040Btz;
import X.C307100Bu5;
import X.C307110Bu6;
import X.C307120Bu7;
import X.C307130Bu8;
import X.C307380BuX;
import X.C307980BvV;
import X.C308300Bw1;
import X.C308510BwM;
import X.C309360Bxj;
import X.C309430Bxq;
import X.C309490Bxw;
import X.C309720ByJ;
import X.C309740ByL;
import X.C309770ByO;
import X.C309780ByP;
import X.C310040Byp;
import X.C310240Bz9;
import X.C310650Bzo;
import X.C310700Bzt;
import X.C310720Bzv;
import X.C310800C0d;
import X.C310970C0u;
import X.C311060C1d;
import X.C311230C1u;
import X.C311240C1v;
import X.C311320C2d;
import X.C311330C2e;
import X.C311340C2f;
import X.C311350C2g;
import X.C311630C3i;
import X.C312800C7v;
import X.C313420CAf;
import X.C651620PaP;
import X.C651630PaQ;
import X.InterfaceC1162204Zt;
import X.InterfaceC1162304Zu;
import X.InterfaceC1702406ep;
import X.InterfaceC306620BtJ;
import X.InterfaceC307300BuP;
import X.InterfaceC309610By8;
import X.InterfaceC309910Byc;
import X.InterfaceC309940Byf;
import X.InterfaceC311130C1k;
import X.InterfaceC311380C2j;
import X.InterfaceC312730C7o;
import X.InterfaceC313390CAc;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.broadcastgame.api.interactgame.IGameDataService;
import com.bytedance.android.live.core.setting.LiveInfraPluginProperties;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.effect.api.LiveEffectContextFactoryType;
import com.bytedance.android.live.effect.base.sharedpref.IEffectPluginProperty;
import com.bytedance.android.live.effect.base.sharedpref.IEffectPluginPropertyService;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.api.fulllink.TalkRoomBusinessFullLinkMonitor;
import com.bytedance.android.live.liveinteract.digitavatar.DigitAvatarAuditStatus;
import com.bytedance.android.live.liveinteract.digitavatar.videoavatar.VideoShowMode;
import com.bytedance.android.live.liveinteract.model.LinkScreenCastType;
import com.bytedance.android.live.liveinteract.plantform.base.ILinkUserInfoCenter;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge;
import com.bytedance.android.live.liveinteract.plantform.model.IPairUser;
import com.bytedance.android.live.liveinteract.plantform.utils.TalkRoomLogUtils;
import com.bytedance.android.live.liveinteract.revenue.fight.TeamFightContext;
import com.bytedance.android.live.liveinteract.videotalk.selfdiscipline.SelfDisciplineContext;
import com.bytedance.android.live.liveinteract.voicechat.emoji.panel.CleanScreenEntranceItem;
import com.bytedance.android.live.liveinteract.widget.widget.VideoFriendPairDialog;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.model.interact.ThemedCompetitionRole;
import com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkUserBridge;
import com.bytedance.android.livesdk.link.model.bridge.ISilenceResponseBridge;
import com.bytedance.android.livesdk.link.model.bridge.IUnSilenceResponseBridge;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdk.user.IMiddlewareUserCenter;
import com.bytedance.android.livesdk.utils.TimeUtil;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes52.dex */
public final class VideoTalkDynamicEmojiDialog extends BaseDynamicEmojiDialog {
    public static final C311240C1v Companion = new Object() { // from class: X.0C1v
    };
    public C310800C0d beautyEmojiPanelItem;
    public String connectType;
    public C0C1B digitAvatarRecgItem;
    public C0C1L digitAvatarShowModePanelItem;
    public final boolean excludeAvatarEmoji;
    public C0C2L mVideoTalkPresenter;
    public TextView paidCountDownText;
    public final C307380BuX paidLinkListener;
    public C0C1L switchCameraPanelItem;

    @Override // com.bytedance.android.live.liveinteract.videotalk.emoji.BaseDynamicEmojiDialog
    public void addSingImageItem() {
    }

    @Override // com.bytedance.android.live.liveinteract.videotalk.emoji.BaseDynamicEmojiDialog
    public boolean canSilence() {
        return true;
    }

    @Override // com.bytedance.android.live.liveinteract.videotalk.emoji.BaseDynamicEmojiDialog
    public void handleExceptionScene() {
    }

    @Override // com.bytedance.android.live.liveinteract.videotalk.emoji.BaseDynamicEmojiDialog, X.C0CEO
    public /* bridge */ /* synthetic */ void setVideoOtherPanelTargetPosition(int i) {
    }

    public final String getConnectType() {
        return this.connectType;
    }

    @Override // com.bytedance.android.live.liveinteract.videotalk.emoji.BaseDynamicEmojiDialog
    public void leaveChannelAndShowLinkResult() {
        C293030BTu.LIZIZ(getRequestPage());
    }

    @Override // com.bytedance.android.live.liveinteract.videotalk.emoji.BaseDynamicEmojiDialog
    public void addExtraOperationFrontItems() {
        addTeamFightCampItemIfNeed();
        addSetPerformerItemIfNeed();
        addCleanScreenItemIfNeed();
    }

    @Override // com.bytedance.android.live.liveinteract.videotalk.emoji.BaseDynamicEmojiDialog, com.bytedance.android.livesdk.widget.CommonBottomDialog, com.bytedance.android.livesdk.widget.LiveBottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        InterfaceC307300BuP interfaceC307300BuPLIZ = C307040Btz.LIZ();
        if (interfaceC307300BuPLIZ != null) {
            interfaceC307300BuPLIZ.LIZIZ(this.paidLinkListener);
        }
        super.dismiss();
    }

    @Override // com.bytedance.android.live.liveinteract.videotalk.emoji.BaseDynamicEmojiDialog
    public void initExtraView() {
        UtilityKotlinExtentionsKt.LJIJI(findViewById(R.id.uen));
    }

    private final void addContributionItemIfNeeded() {
        SelfDisciplineContext.i.getClass();
        C0C1Y c0c1yLJFF = C311330C2e.LJFF();
        if (c0c1yLJFF != null && c0c1yLJFF.canShowContributionPanelItem()) {
            getPanelItems().add(new C0C1A(this));
        }
    }

    @Override // com.bytedance.android.live.liveinteract.videotalk.emoji.BaseDynamicEmojiDialog
    public boolean canShowTVSetting() {
        if (getMIsAnchor() || C310720Bzv.LIZ() == 0) {
            return false;
        }
        if (C310720Bzv.LIZ() == 1 && C309430Bxq.LJ() == 10) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.android.live.liveinteract.videotalk.emoji.BaseDynamicEmojiDialog
    public void realDisconnect() {
        DataCenter dataCenter = getDataCenter();
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        C293030BTu.LIZJ(context, dataCenter, getRequestPage());
    }

    private final void addCleanScreenItemIfNeed() {
        IGameDataService iGameDataServiceLIZ;
        InterfaceC1162204Zt<Boolean> xplayRunning;
        C307980BvV c307980BvV = C311230C1u.LIZ;
        if (c307980BvV != null && c307980BvV.LIZIZ() && (iGameDataServiceLIZ = C309360Bxj.LIZ()) != null && (xplayRunning = iGameDataServiceLIZ.getXplayRunning()) != null && xplayRunning.getValue().booleanValue()) {
            getPanelItems().add(new CleanScreenEntranceItem(getDataCenter(), this));
        }
    }

    private final void addPairEmojiItem() {
        if (getMIsAnchor()) {
            if (C309430Bxq.LJJIJ() || C309430Bxq.LJIIZILJ() || C309430Bxq.LJJIJIIJIL()) {
                TeamFightContext.j.getClass();
                if (!C306630BtK.LJIIIIZZ() || C308510BwM.LJI(null)) {
                    getPanelItems().add(new C0C1L(this) { // from class: X.07cV
                        @Override // X.C0C1L
                        public final int LIZLLL() {
                            return R.drawable.__res_0x7f086c86;
                        }

                        @Override // X.C0C1L
                        public final String LJIIIZ() {
                            String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11a23e);
                            Intrinsics.checkNotNullExpressionValue(strLJJIII, "getString(...)");
                            return strLJJIII;
                        }

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(this);
                            Intrinsics.checkNotNullParameter(this, "action");
                        }

                        /* JADX WARN: Removed duplicated region for block: B:13:0x0032  */
                        @Override // X.C0C1L
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                            To view partially-correct add '--show-bad-code' argument
                        */
                        public final void LJIIJ(android.view.View r6) {
                            /*
                                r5 = this;
                                java.lang.String r0 = "v"
                                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
                                java.util.HashMap r3 = new java.util.HashMap
                                r3.<init>()
                                X.0rPs r0 = X.C309360Bxj.LJIIJ()
                                X.04Zt r0 = r0.getRoom()
                                r4 = 0
                                if (r0 == 0) goto L66
                                java.lang.Object r2 = r0.getValue()
                                com.bytedance.android.livesdkapi.depend.model.live.IRoom r2 = (com.bytedance.android.livesdkapi.depend.model.live.IRoom) r2
                                if (r2 == 0) goto L29
                                com.bytedance.android.live.base.model.user.IBaseUser r0 = r2.getOwner()
                                if (r0 == 0) goto L29
                                java.lang.String r1 = r0.getIdString()
                                if (r1 != 0) goto L2b
                            L29:
                                java.lang.String r1 = ""
                            L2b:
                                java.lang.String r0 = "anchor_id"
                                r3.put(r0, r1)
                                if (r2 == 0) goto L3a
                                long r0 = r2.getId()
                                java.lang.Long r4 = java.lang.Long.valueOf(r0)
                            L3a:
                                java.lang.String r1 = java.lang.String.valueOf(r4)
                                java.lang.String r0 = "room_id"
                                r3.put(r0, r1)
                                java.lang.String r1 = "live_type"
                                java.lang.String r0 = "video_live"
                                r3.put(r1, r0)
                                java.lang.String r1 = "function_type"
                                java.lang.String r0 = "party"
                                r3.put(r1, r0)
                                com.bytedance.android.live.liveinteract.plantform.utils.TalkRoomLogUtils.LJLZ(r3)
                                com.bytedance.android.livesdk.log.MiddlewareLiveLogger r2 = com.bytedance.android.livesdk.log.MiddlewareLiveLogger.inst()
                                r0 = 0
                                java.lang.Object[] r1 = new java.lang.Object[r0]
                                java.lang.String r0 = "livesdk_date_pairing_icon_click"
                                r2.sendLog(r0, r3, r1)
                                X.0C0w r0 = r5.LIZ
                                r0.showPairDialog()
                                return
                            L66:
                                r2 = r4
                                goto L29
                            */
                            throw new UnsupportedOperationException("Method not decompiled: X.C1942807cV.LJIIJ(android.view.View):void");
                        }
                    });
                }
            }
        }
    }

    @Override // com.bytedance.android.live.liveinteract.videotalk.emoji.BaseDynamicEmojiDialog
    public void addSilenceItem() {
        C0C1L c309770ByO;
        if (getMIsAnchor() && !C0Q6W.LJJIIZI()) {
            return;
        }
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

    @Override // com.bytedance.android.live.liveinteract.videotalk.emoji.BaseDynamicEmojiDialog, X.InterfaceC310990C0w
    public void doDigitAvatarRecognition() {
        C310700Bzt.LIZLLL("emoji_panel", getMIsAnchor());
        FragmentActivity fragmentActivityLIZIZ = C1295704vQ.LIZIZ(getContext());
        if (fragmentActivityLIZIZ != null) {
            C0CGH.LIZ(getContext(), fragmentActivityLIZIZ.getSupportFragmentManager(), getDataCenter(), true, null);
            dismiss();
        }
    }

    @Override // com.bytedance.android.live.liveinteract.videotalk.emoji.BaseDynamicEmojiDialog
    public int getEmojiCategory() {
        InterfaceC1162304Zu interfaceC1162304Zu;
        int i = 1;
        if (!this.excludeAvatarEmoji) {
            C311320C2d.q.getClass();
            C311320C2d c311320C2dLIZ = C310650Bzo.LIZ();
            if (c311320C2dLIZ != null && (interfaceC1162304Zu = (InterfaceC1162304Zu) c311320C2dLIZ.l.LIZ(c311320C2dLIZ, C311320C2d.r[10])) != null && ((Boolean) interfaceC1162304Zu.getValue()).booleanValue()) {
                i = 3;
            }
        }
        InterfaceC311380C2j.LJJJJJL.getClass();
        if (C0C2Z.LIZIZ()) {
            return i | 4;
        }
        return i;
    }

    @Override // com.bytedance.android.live.liveinteract.videotalk.emoji.BaseDynamicEmojiDialog
    public void initPresenter() {
        C0C2L c0c2l;
        final boolean mIsAnchor = getMIsAnchor();
        final DataCenter dataCenter = getDataCenter();
        setMPresenter(new AbstractC311190C1q(mIsAnchor, dataCenter) { // from class: X.0C2L
            @Override // X.AbstractC311190C1q
            public final void LJJJJLI(ISilenceResponseBridge data) {
                Intrinsics.checkNotNullParameter(data, "data");
                ToastUtil.centerToast(R.string.__res_0x7f11a20f);
                if (this.b) {
                    InterfaceC309910Byc.n2.getClass();
                    InterfaceC309910Byc interfaceC309910BycLIZ = C313420CAf.LIZ();
                    if (interfaceC309910BycLIZ != null) {
                        List<IAnchorLinkUserBridge> linkedUsers = data.getLinkedUsers();
                        if (linkedUsers == null) {
                            linkedUsers = new ArrayList<>();
                        }
                        interfaceC309910BycLIZ.LLLLZ(true, linkedUsers, data.getClientUiInfo(), data.getVersion(), data.getLinkerContentMap());
                        return;
                    }
                    return;
                }
                InterfaceC309940Byf.o2.getClass();
                InterfaceC309940Byf interfaceC309940ByfLIZ = C312800C7v.LIZ();
                if (interfaceC309940ByfLIZ == null) {
                    return;
                }
                List<IAnchorLinkUserBridge> linkedUsers2 = data.getLinkedUsers();
                if (linkedUsers2 == null) {
                    linkedUsers2 = new ArrayList<>();
                }
                interfaceC309940ByfLIZ.LLLLZ(true, linkedUsers2, data.getClientUiInfo(), data.getVersion(), data.getLinkerContentMap());
            }

            @Override // X.AbstractC311190C1q
            public final void LJJJJLL(IUnSilenceResponseBridge data) {
                Intrinsics.checkNotNullParameter(data, "data");
                ToastUtil.centerToast(C1621630sBy.LJJIII(R.string.__res_0x7f11b25e));
                if (this.b) {
                    InterfaceC309910Byc.n2.getClass();
                    InterfaceC309910Byc interfaceC309910BycLIZ = C313420CAf.LIZ();
                    if (interfaceC309910BycLIZ != null) {
                        List<IAnchorLinkUserBridge> linkedUsers = data.getLinkedUsers();
                        if (linkedUsers == null) {
                            linkedUsers = new ArrayList<>();
                        }
                        interfaceC309910BycLIZ.LLLLZ(false, linkedUsers, data.getClientUiInfo(), data.getVersion(), data.getLinkerContentMap());
                        return;
                    }
                    return;
                }
                InterfaceC309940Byf.o2.getClass();
                InterfaceC309940Byf interfaceC309940ByfLIZ = C312800C7v.LIZ();
                if (interfaceC309940ByfLIZ == null) {
                    return;
                }
                List<IAnchorLinkUserBridge> linkedUsers2 = data.getLinkedUsers();
                if (linkedUsers2 == null) {
                    linkedUsers2 = new ArrayList<>();
                }
                interfaceC309940ByfLIZ.LLLLZ(false, linkedUsers2, data.getClientUiInfo(), data.getVersion(), data.getLinkerContentMap());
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
        if (mPresenter2 instanceof C0C2L) {
            c0c2l = (C0C2L) mPresenter2;
        } else {
            c0c2l = null;
        }
        this.mVideoTalkPresenter = c0c2l;
    }

    @Override // com.bytedance.android.live.liveinteract.videotalk.emoji.BaseDynamicEmojiDialog
    public boolean isSelfEnlarged() {
        if (C309430Bxq.LJIIL()) {
            InterfaceC309910Byc.n2.getClass();
            InterfaceC309910Byc interfaceC309910BycLIZ = C313420CAf.LIZ();
            if (interfaceC309910BycLIZ != null) {
                return interfaceC309910BycLIZ.userIsCPosition(C309430Bxq.LJJJJZI());
            }
            return false;
        }
        InterfaceC309940Byf.o2.getClass();
        InterfaceC309940Byf interfaceC309940ByfLIZ = C312800C7v.LIZ();
        if (interfaceC309940ByfLIZ != null) {
            return interfaceC309940ByfLIZ.userIsCPosition(C309430Bxq.LJJJJZI());
        }
        return false;
    }

    @Override // com.bytedance.android.live.liveinteract.videotalk.emoji.BaseDynamicEmojiDialog, X.InterfaceC310990C0w
    public void openContributionList() {
        IBaseUser currentUser = ((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().getCurrentUser();
        Intrinsics.checkNotNullExpressionValue(currentUser, "getCurrentUser(...)");
        IRoom room = getRoom();
        if (room != null) {
            C308300Bw1 c308300Bw1 = C308300Bw1.LIZ;
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            HashMap map = new HashMap();
            c308300Bw1.getClass();
            C308300Bw1.LIZ(context, currentUser, room, false, map);
            dismiss();
        }
    }

    @Override // com.bytedance.android.live.liveinteract.videotalk.emoji.BaseDynamicEmojiDialog, X.InterfaceC310990C0w
    public void showPairDialog() {
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(new VideoFriendPairDialog(context, getDataCenter(), getShowExtraButton(), getRequestPage(), 1, new C0B5N() { // from class: X.0B5P
            @Override // X.C0B5N
            public final void LIZ(IPairUser pairUser) {
                Intrinsics.checkNotNullParameter(pairUser, "pairUser");
                this.LIZ.dismiss();
            }
        }));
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
        this.paidCountDownText = (TextView) findViewById(R.id._2up_res_0x7f0abb4e);
        InterfaceC307300BuP interfaceC307300BuPLIZ = C307040Btz.LIZ();
        if (!getMIsAnchor() && C309430Bxq.LJJIJIL() && interfaceC307300BuPLIZ != null && interfaceC307300BuPLIZ.LIZLLL()) {
            long jLIZJ = interfaceC307300BuPLIZ.LIZJ() / 1000;
            TextView textView = this.paidCountDownText;
            if (textView != null) {
                if (jLIZJ < 0) {
                    jLIZJ = 0;
                }
                textView.setText(TimeUtil.LIZLLL(jLIZJ));
            }
            TextView textView2 = this.paidCountDownText;
            if (textView2 != null) {
                textView2.setVisibility(0);
            }
            interfaceC307300BuPLIZ.LIZ(this.paidLinkListener);
        }
    }

    private final void addDigitAvatarShowModeItem() throws JSONException {
        VideoShowMode videoShowModeBl1;
        InterfaceC1162204Zt<C311340C2f> interfaceC1162204ZtCl1;
        C311340C2f value;
        if (C0C7H.LJIIJ().LJIIL()) {
            List listLIZIZ = C311350C2g.LIZIZ(getRoom(), getMIsAnchor(), true);
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLIZIZ, 10));
            ArrayList arrayList2 = (ArrayList) listLIZIZ;
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                arrayList.add(((VideoShowMode) it.next()).name());
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("modes", arrayList.toString());
            C0CB7.LJLJJL("digit_avatar_supported_video_show_mode", linkedHashMap);
            TalkRoomBusinessFullLinkMonitor talkRoomBusinessFullLinkMonitor = TalkRoomBusinessFullLinkMonitor.LIZ;
            ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLIZIZ, 10));
            Iterator it2 = arrayList2.iterator();
            while (it2.hasNext()) {
                arrayList3.add(((VideoShowMode) it2.next()).name());
            }
            talkRoomBusinessFullLinkMonitor.getClass();
            TalkRoomBusinessFullLinkMonitor.LJIILL(arrayList3);
            if (arrayList2.size() > 1) {
                C311320C2d.q.getClass();
                C311320C2d c311320C2dLIZ = C310650Bzo.LIZ();
                if (c311320C2dLIZ == null || (videoShowModeBl1 = c311320C2dLIZ.bl1()) == null) {
                    videoShowModeBl1 = VideoShowMode.AUDIO;
                }
                DigitAvatarAuditStatus digitAvatarAuditStatus = DigitAvatarAuditStatus.PASS;
                C311320C2d c311320C2dLIZ2 = C310650Bzo.LIZ();
                if (c311320C2dLIZ2 != null && (interfaceC1162204ZtCl1 = c311320C2dLIZ2.cl1()) != null && (value = interfaceC1162204ZtCl1.getValue()) != null && !value.LIZ) {
                    if (!value.LJ) {
                        digitAvatarAuditStatus = DigitAvatarAuditStatus.AUDITING;
                    } else if (value.LJ && !value.LIZJ) {
                        digitAvatarAuditStatus = DigitAvatarAuditStatus.NOT_PASS;
                    }
                }
                final C311060C1d c311060C1d = new C311060C1d((VideoShowMode[]) arrayList2.toArray(new VideoShowMode[0]), videoShowModeBl1, digitAvatarAuditStatus);
                C0C1L c0c1l = new C0C1L(this, c311060C1d) { // from class: X.0C10
                    public final C311060C1d LJFF;

                    @Override // X.C0C1L
                    public final int LIZIZ() {
                        return 1;
                    }

                    @Override // X.C0C1L
                    public final int LIZLLL() {
                        return 0;
                    }

                    @Override // X.C0C1L
                    public final String LJIIIZ() {
                        return "";
                    }

                    @Override // X.C0C1L
                    public final Object LIZJ() {
                        return this.LJFF;
                    }

                    @Override // X.C0C1L
                    public final void LJIIJ(View v) {
                        Intrinsics.checkNotNullParameter(v, "v");
                        Object tag = v.getTag();
                        Intrinsics.checkNotNull(tag, "null cannot be cast to non-null type com.bytedance.android.live.liveinteract.digitavatar.videoavatar.VideoShowMode");
                        VideoShowMode videoShowMode = (VideoShowMode) tag;
                        if (videoShowMode != this.LJFF.LIZIZ) {
                            this.LIZ.switchShowMode(this, videoShowMode);
                        }
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(this);
                        Intrinsics.checkNotNullParameter(this, "action");
                        Intrinsics.checkNotNullParameter(c311060C1d, "extra");
                        this.LJFF = c311060C1d;
                    }
                };
                this.digitAvatarShowModePanelItem = c0c1l;
                getPanelItems().add(0, c0c1l);
                onVideoShowModeSwitched(c0c1l, videoShowModeBl1);
            }
        }
    }

    private final void addSetPerformerItemIfNeed() {
        ILinkUserInfoCenter<ILinkPlayerInfoBridge> linkUserInfoCenter;
        Collection onlineUserList;
        String idString;
        C307130Bu8.e.getClass();
        if (C307120Bu7.LJII() && C307120Bu7.LJFF()) {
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

    /* JADX WARN: Removed duplicated region for block: B:34:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00b2  */
    @Override // com.bytedance.android.live.liveinteract.videotalk.emoji.BaseDynamicEmojiDialog
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void addExtraOperationItems() throws org.json.JSONException {
        /*
            r5 = this;
            r5.initPaidLinkView()
            java.lang.Class<com.bytedance.android.live.liveinteract.api.IInteractService> r0 = com.bytedance.android.live.liveinteract.api.IInteractService.class
            com.bytedance.android.live.base.IService r2 = com.bytedance.android.live.utility.ServiceManager.getService(r0)
            com.bytedance.android.live.liveinteract.api.IMiddlewareBaseInteractService r2 = (com.bytedance.android.live.liveinteract.api.IMiddlewareBaseInteractService) r2
            r4 = 1
            r0 = 0
            r3 = 0
            if (r2 == 0) goto Lb2
            java.lang.Class<com.bytedance.android.live.user.IMiddlewareUserService> r1 = com.bytedance.android.live.user.IMiddlewareUserService.class
            com.bytedance.android.live.base.IService r1 = com.bytedance.android.live.utility.ServiceManager.getService(r1)
            com.bytedance.android.live.user.IMiddlewareUserService r1 = (com.bytedance.android.live.user.IMiddlewareUserService) r1
            if (r1 == 0) goto Laf
            com.bytedance.android.livesdk.user.IMiddlewareUserCenter r1 = r1.user()
            if (r1 == 0) goto Laf
            java.lang.String r1 = r1.getCurrentUserIdStr()
        L24:
            boolean r1 = r2.isAnonymousUser(r1)
            if (r1 != r4) goto Lb2
            r1 = 1
        L2b:
            java.lang.String r2 = "DynamicEmojiDialog Refactor VideoTalk"
            if (r1 == 0) goto L3b
            java.lang.String r0 = "anonymous guest click own seat switch the connection method (voice, video, avatar) to be hidden"
            com.bytedance.android.live.core.log.ALogger.i(r2, r0)
        L34:
            r5.addCPositionItemIfNeeded()
            r5.addContributionItemIfNeeded()
            return
        L3b:
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            java.lang.Integer r1 = X.C309430Bxq.LJI()
            boolean r1 = X.C0BP5.LIZ(r3, r1)
            if (r1 == 0) goto L4f
            java.lang.String r0 = "pc landscape guest click own seat switch the connection method (voice, video, avatar) to be hidden"
            com.bytedance.android.live.core.log.ALogger.i(r2, r0)
            goto L34
        L4f:
            boolean r1 = r5.getMIsAnchor()
            if (r1 == 0) goto L87
            X.0C26 r1 = X.C0C24.d
            r1.getClass()
            X.0C24 r1 = X.C0C26.LIZ()
            if (r1 == 0) goto L87
            X.04Zy r1 = r1.Zk1()
            if (r1 == 0) goto L87
            java.lang.Object r1 = r1.getValue()
            if (r1 == 0) goto L87
            java.lang.String r1 = "in link cast anchor click own seat switch the connection method (voice, video, avatar) to be hidden"
            com.bytedance.android.live.core.log.ALogger.i(r2, r1)
            X.0C24 r1 = X.C0C26.LIZ()
            if (r1 == 0) goto L83
            X.04Zy r1 = r1.Zk1()
            if (r1 == 0) goto L83
            java.lang.Object r0 = r1.getValue()
            com.bytedance.android.livesdk.chatroom.model.interact.ILinkScreenCastInfo r0 = (com.bytedance.android.livesdk.chatroom.model.interact.ILinkScreenCastInfo) r0
        L83:
            r5.addCastEntranceItem(r0)
            goto L34
        L87:
            boolean r0 = X.C311630C3i.LJI()
            if (r0 != 0) goto L9f
            boolean r0 = X.C311630C3i.LIZJ()
            if (r0 == 0) goto Lab
            com.bytedance.android.livesdkapi.depend.model.live.IRoom r0 = r5.getRoom()
            if (r0 == 0) goto Lab
            boolean r0 = r0.isLiveTypeAudio()
            if (r0 != r4) goto Lab
        L9f:
            boolean r0 = r5.isSelfEnlarged()
            if (r0 != 0) goto Lab
            java.lang.String r0 = "room fight hidden guest click seat switch the connection method (voice, video, avatar) to be hidden"
            com.bytedance.android.live.core.log.ALogger.i(r2, r0)
            goto L34
        Lab:
            r5.addDigitAvatarShowModeItem()
            goto L34
        Laf:
            r1 = r0
            goto L24
        Lb2:
            r1 = 0
            goto L2b
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.liveinteract.videotalk.emoji.VideoTalkDynamicEmojiDialog.addExtraOperationItems():void");
    }

    private final void addCPositionItemIfNeeded() {
        Integer numValueOf;
        int i;
        String ownerUserIdString;
        IRoom value;
        C0CCE value2;
        C0C5M c0c5mLJJIII;
        C0CCE value3;
        C0C5M c0c5mLJJIII2;
        boolean zUserIsCPosition = false;
        Integer num = (Integer) getDataCenter().get("data_link_state", (String) 0);
        Intrinsics.checkNotNull(num);
        boolean zLIZ = C270180Abd.LIZ(num.intValue(), 32);
        InterfaceC1702406ep<C0CCE> interfaceC1702406epLLIIZ = C309360Bxj.LJFF().LLIIZ();
        if (interfaceC1702406epLLIIZ != null && (value3 = interfaceC1702406epLLIIZ.getValue()) != null && (c0c5mLJJIII2 = value3.LJJIII()) != null) {
            numValueOf = Integer.valueOf(c0c5mLJJIII2.LIZ);
        } else {
            numValueOf = null;
        }
        InterfaceC1702406ep<C0CCE> interfaceC1702406epLLIIZ2 = C309360Bxj.LJFF().LLIIZ();
        if (interfaceC1702406epLLIIZ2 != null && (value2 = interfaceC1702406epLLIIZ2.getValue()) != null && (c0c5mLJJIII = value2.LJJIII()) != null) {
            i = c0c5mLJJIII.LIZJ;
        } else {
            i = 0;
        }
        InterfaceC1162204Zt<IRoom> room = C309360Bxj.LJIIJ().getRoom();
        if (room != null && (value = room.getValue()) != null) {
            ownerUserIdString = value.getOwnerUserIdString();
        } else {
            ownerUserIdString = null;
        }
        if ((zLIZ || C311630C3i.LIZJ()) && C0C7H.LJIIJ().LJIIL()) {
            TeamFightContext.j.getClass();
            if ((!C306630BtK.LJIIIIZZ() || C308510BwM.LJI(null)) && C309430Bxq.LJJIIJZLJL(getMIsAnchor(), ((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().supportAdminSetCPosition())) {
                if ((numValueOf != null && numValueOf.intValue() == 8 && !C300510BjS.d.LIZJ() && Intrinsics.areEqual(C309430Bxq.LJJJJZI(), ownerUserIdString)) || C0BVB.LIZ()) {
                    return;
                }
                C651630PaQ.f.getClass();
                if (C651620PaP.LJ()) {
                    return;
                }
                if ((C311630C3i.LIZJ() && !C311630C3i.LIZ(getRoom())) || ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).isPCLandscape(0, i)) {
                    return;
                }
                if (getMIsAnchor()) {
                    InterfaceC309910Byc.n2.getClass();
                    InterfaceC309910Byc interfaceC309910BycLIZ = C313420CAf.LIZ();
                    if (interfaceC309910BycLIZ != null) {
                        zUserIsCPosition = interfaceC309910BycLIZ.userIsCPosition(C309430Bxq.LJJJJZI());
                    }
                } else {
                    InterfaceC309940Byf.o2.getClass();
                    InterfaceC309940Byf interfaceC309940ByfLIZ = C312800C7v.LIZ();
                    if (interfaceC309940ByfLIZ != null) {
                        zUserIsCPosition = interfaceC309940ByfLIZ.userIsCPosition(C309430Bxq.LJJJJZI());
                    }
                }
                getPanelItems().add(new C310240Bz9(this, !zUserIsCPosition));
            }
        }
    }

    public final void setConnectType(String str) {
        this.connectType = str;
    }

    @Override // com.bytedance.android.live.liveinteract.videotalk.emoji.BaseDynamicEmojiDialog, com.bytedance.android.livesdk.widget.CommonBottomDialog, com.bytedance.android.livesdk.widget.LiveBottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        C0BP5.LIZIZ(getWindow(), 0, 14);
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

    @Override // com.bytedance.android.live.liveinteract.videotalk.emoji.BaseDynamicEmojiDialog, X.InterfaceC310990C0w
    public void switchCamera(boolean z) {
        super.switchCamera(z);
        if (((Boolean) C0Q6W.k.getValue(null, C0Q6W.LIZ[242])).booleanValue()) {
            C0C1Q.LJJJJJ.getClass();
            C0C1Q c0c1qLIZ = C0C34.LIZ();
            if (c0c1qLIZ != null && !c0c1qLIZ.LIZ()) {
                if (c0c1qLIZ.LJ()) {
                    ToastUtil.centerToast(R.string.__res_0x7f119b0c);
                    return;
                } else {
                    ToastUtil.centerToast(R.string.__res_0x7f119aa3);
                    return;
                }
            }
        }
        showProgressDialog(R.string.__res_0x7f115414);
        C0C1Q.LJJJJJ.getClass();
        C0C1Q c0c1qLIZ2 = C0C34.LIZ();
        if (c0c1qLIZ2 != null) {
            c0c1qLIZ2.LJFF(z, false, false, false, new InterfaceC312730C7o() { // from class: X.0C0S
                @Override // X.InterfaceC312730C7o
                public final void onSuccess() {
                    this.LIZ.hideProgressDialog();
                    this.LIZ.dismissDialog();
                }

                @Override // X.InterfaceC312730C7o
                public final void onError(Exception error) {
                    Intrinsics.checkNotNullParameter(error, "error");
                    this.LIZ.hideProgressDialog();
                }
            });
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x003b A[PHI: r1
      0x003b: PHI (r1v4 java.lang.Object) = (r1v1 java.lang.Object), (r1v7 java.lang.Object) binds: [B:28:0x0081, B:16:0x0039] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Type inference failed for: r2v1, types: [X.0C0p] */
    @Override // com.bytedance.android.live.liveinteract.videotalk.emoji.BaseDynamicEmojiDialog, X.InterfaceC310990C0w
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void showBeautyDialog(final java.lang.String r4) {
        /*
            r3 = this;
            java.lang.String r0 = "eventPage"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            boolean r0 = r3.getMIsAnchor()
            if (r0 == 0) goto L1a
            X.0CAf r0 = X.InterfaceC309910Byc.n2
            r0.getClass()
            X.0Byc r0 = X.C313420CAf.LIZ()
            if (r0 == 0) goto L19
            r0.showBeautyDialog()
        L19:
            return
        L1a:
            com.bytedance.ies.sdk.widgets.DataCenter r0 = r3.getDataCenter()
            androidx.lifecycle.LifecycleOwner r2 = r0.lifecycleOwner
            boolean r0 = r2 instanceof androidx.fragment.app.Fragment
            r1 = 0
            if (r0 == 0) goto L75
            com.bytedance.ies.sdk.widgets.DataCenter r0 = r3.getDataCenter()
            androidx.lifecycle.LifecycleOwner r2 = r0.lifecycleOwner
            boolean r0 = r2 instanceof androidx.fragment.app.Fragment
            if (r0 == 0) goto L37
            androidx.fragment.app.Fragment r2 = (androidx.fragment.app.Fragment) r2
            if (r2 == 0) goto L37
            android.content.Context r1 = r2.getContext()
        L37:
            boolean r0 = r1 instanceof androidx.fragment.app.FragmentActivity
            if (r0 == 0) goto L84
        L3b:
            if (r1 == 0) goto L84
            r3.dismissDialog()
            X.0Bzo r0 = X.C311320C2d.q
            r0.getClass()
            X.0C2d r0 = X.C310650Bzo.LIZ()
            if (r0 == 0) goto L51
            com.bytedance.android.live.liveinteract.digitavatar.videoavatar.VideoShowMode r0 = r0.bl1()
            if (r0 != 0) goto L53
        L51:
            com.bytedance.android.live.liveinteract.digitavatar.videoavatar.VideoShowMode r0 = com.bytedance.android.live.liveinteract.digitavatar.videoavatar.VideoShowMode.AUDIO
        L53:
            X.0C0p r2 = new X.0C0p
            r2.<init>()
            com.bytedance.android.live.plugin_api.LivePluginSPIManager r0 = com.bytedance.android.live.plugin_api.LivePluginSPIManager.LJFF
            r0.getClass()
            X.0Q7O r1 = com.bytedance.android.live.plugin_api.LivePluginSPIManager.LIZ()
            X.0C0o r0 = new X.0C0o
            r0.<init>()
            X.1Fle r1 = (X.C2320511Fle) r1
            r1.LJ(r0)
            r1.LIZ()
            r1.LIZIZ()
            r1.LIZJ()
            return
        L75:
            boolean r0 = r2 instanceof androidx.fragment.app.FragmentActivity
            if (r0 == 0) goto L84
            com.bytedance.ies.sdk.widgets.DataCenter r0 = r3.getDataCenter()
            androidx.lifecycle.LifecycleOwner r1 = r0.lifecycleOwner
            boolean r0 = r1 instanceof androidx.fragment.app.FragmentActivity
            if (r0 == 0) goto L84
            goto L3b
        L84:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "fragmentActivity is null context:"
            r1.append(r0)
            com.bytedance.ies.sdk.widgets.DataCenter r0 = r3.getDataCenter()
            androidx.lifecycle.LifecycleOwner r0 = r0.lifecycleOwner
            java.lang.Class r0 = r0.getClass()
            r1.append(r0)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r0 = ""
            com.bytedance.android.live.core.log.ALogger.e(r0, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.liveinteract.videotalk.emoji.VideoTalkDynamicEmojiDialog.showBeautyDialog(java.lang.String):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x003c A[PHI: r3
      0x003c: PHI (r3v8 java.lang.String) = (r3v0 java.lang.String), (r3v9 java.lang.String) binds: [B:18:0x003a, B:16:0x0037] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0040 A[PHI: r3
      0x0040: PHI (r3v7 java.lang.String) = (r3v0 java.lang.String), (r3v8 java.lang.String) binds: [B:18:0x003a, B:20:0x003e] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void addCastEntranceItem(com.bytedance.android.livesdk.chatroom.model.interact.ILinkScreenCastInfo r12) {
        /*
            Method dump skipped, instructions count: 345
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.liveinteract.videotalk.emoji.VideoTalkDynamicEmojiDialog.addCastEntranceItem(com.bytedance.android.livesdk.chatroom.model.interact.ILinkScreenCastInfo):void");
    }

    public final void showBeautyPreviewDialog(final VideoShowMode videoShowMode, final VideoShowMode videoShowMode2) {
        final InterfaceC313390CAc interfaceC313390CAcR3;
        InterfaceC309940Byf.o2.getClass();
        InterfaceC309940Byf interfaceC309940ByfLIZ = C312800C7v.LIZ();
        if (interfaceC309940ByfLIZ != null) {
            interfaceC313390CAcR3 = interfaceC309940ByfLIZ.R3();
        } else {
            interfaceC313390CAcR3 = null;
        }
        InterfaceC309940Byf interfaceC309940ByfLIZ2 = C312800C7v.LIZ();
        if (interfaceC309940ByfLIZ2 != null) {
            interfaceC309940ByfLIZ2.R0(videoShowMode.getType(), new C0C77() { // from class: X.0C0q
                @Override // X.C0C77
                public final boolean LIZ() {
                    return true;
                }

                @Override // X.C0C77
                public final boolean LIZIZ() {
                    return false;
                }

                @Override // X.C0C77
                public final void LIZJ() {
                }

                @Override // X.C0C77
                public final String getCancelText() {
                    return "";
                }

                @Override // X.C0C77
                public final String getConfirmText() {
                    String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11a812);
                    Intrinsics.checkNotNullExpressionValue(strLJJIII, "getString(...)");
                    return strLJJIII;
                }

                @Override // X.C0C77
                public final C20993716yq getSurfaceView() {
                    InterfaceC313390CAc interfaceC313390CAc = interfaceC313390CAcR3;
                    if (interfaceC313390CAc != null) {
                        return new C20993716yq(interfaceC313390CAc);
                    }
                    return null;
                }

                @Override // X.C0C77
                public final void onConfirm() {
                    C311320C2d.q.getClass();
                    C311320C2d c311320C2dLIZ = C310650Bzo.LIZ();
                    if (c311320C2dLIZ != null) {
                        c311320C2dLIZ.ll1(videoShowMode);
                    }
                }

                @Override // X.C0C77
                public final void onCancel() {
                    InterfaceC1162304Zu interfaceC1162304Zu;
                    if (videoShowMode2 == VideoShowMode.DIGIT_AVATAR) {
                        C311320C2d.q.getClass();
                        C311320C2d c311320C2dLIZ = C310650Bzo.LIZ();
                        if (c311320C2dLIZ != null && (interfaceC1162304Zu = (InterfaceC1162304Zu) c311320C2dLIZ.b.LIZ(c311320C2dLIZ, C311320C2d.r[0])) != null) {
                            interfaceC1162304Zu.setValue(Boolean.TRUE);
                        }
                    }
                    C311320C2d.q.getClass();
                    C311320C2d c311320C2dLIZ2 = C310650Bzo.LIZ();
                    if (c311320C2dLIZ2 != null) {
                        c311320C2dLIZ2.ll1(videoShowMode2);
                    }
                }
            }, "link_interaction_panel_video", false);
        }
    }

    /* JADX WARN: Type inference failed for: r0v15, types: [X.0C0d] */
    /* JADX WARN: Type inference failed for: r0v24, types: [X.0C1B] */
    private final void onVideoShowModeSwitched(C0C1L c0c1l, VideoShowMode videoShowMode) {
        C0C1L silenceItem;
        Object objLIZJ = c0c1l.LIZJ();
        Intrinsics.checkNotNull(objLIZJ, "null cannot be cast to non-null type com.bytedance.android.live.liveinteract.voicechat.emoji.panel.DigitShowModeData");
        C311060C1d c311060C1d = (C311060C1d) objLIZJ;
        c311060C1d.getClass();
        Intrinsics.checkNotNullParameter(videoShowMode, "<set-?>");
        c311060C1d.LIZIZ = videoShowMode;
        C0C1L c0c1l2 = this.switchCameraPanelItem;
        if (c0c1l2 != null) {
            getPanelItems().remove(c0c1l2);
        }
        C310800C0d c310800C0d = this.beautyEmojiPanelItem;
        if (c310800C0d != null) {
            getPanelItems().remove(c310800C0d);
        }
        C0C1B c0c1b = this.digitAvatarRecgItem;
        if (c0c1b != null) {
            getPanelItems().remove(c0c1b);
        }
        int i = C310970C0u.LIZ[videoShowMode.ordinal()];
        if (i != 1) {
            if (i == 2) {
                if (this.digitAvatarRecgItem == null) {
                    this.digitAvatarRecgItem = new C0C1L(this) { // from class: X.0C1B
                        @Override // X.C0C1L
                        public final int LIZLLL() {
                            return R.drawable.__res_0x7f086c6a;
                        }

                        @Override // X.C0C1L
                        public final String LJIIIZ() {
                            String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f119d87);
                            Intrinsics.checkNotNullExpressionValue(strLJJIII, "getString(...)");
                            return strLJJIII;
                        }

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(this);
                            Intrinsics.checkNotNullParameter(this, "action");
                        }

                        @Override // X.C0C1L
                        public final void LJIIJ(View v) {
                            Intrinsics.checkNotNullParameter(v, "v");
                            this.LIZ.doDigitAvatarRecognition();
                        }
                    };
                }
                if (getSilenceItem() != null) {
                    c0c1l = getSilenceItem();
                }
                int iIndexOf = CollectionsKt___CollectionsKt.indexOf((List<? extends C0C1L>) getPanelItems(), c0c1l);
                List<C0C1L> panelItems = getPanelItems();
                int i2 = iIndexOf + 1;
                C0C1B c0c1b2 = this.digitAvatarRecgItem;
                Intrinsics.checkNotNull(c0c1b2);
                panelItems.add(i2, c0c1b2);
            }
        } else if (!getMIsAnchor()) {
            if (this.switchCameraPanelItem == null) {
                this.switchCameraPanelItem = new C0C1L(this) { // from class: X.0C0A
                    @Override // X.C0C1L
                    public final int LIZLLL() {
                        return R.drawable.__res_0x7f086cf9;
                    }

                    @Override // X.C0C1L
                    public final String LJIIIZ() {
                        String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f119cc5);
                        Intrinsics.checkNotNullExpressionValue(strLJJIII, "getString(...)");
                        return strLJJIII;
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(this);
                        Intrinsics.checkNotNullParameter(this, "action");
                    }

                    @Override // X.C0C1L
                    public final void LJIIJ(View v) {
                        Boolean boolValueOf;
                        String str;
                        int i3;
                        C0CCE value;
                        C0C5M c0c5mLJJIII;
                        Intrinsics.checkNotNullParameter(v, "v");
                        InterfaceC309940Byf.o2.getClass();
                        InterfaceC309940Byf interfaceC309940ByfLIZ = C312800C7v.LIZ();
                        if (interfaceC309940ByfLIZ != null) {
                            boolValueOf = Boolean.valueOf(interfaceC309940ByfLIZ.LLZILL());
                        } else {
                            boolValueOf = null;
                        }
                        HashMap map = new HashMap();
                        map.put("live_type", "video_live");
                        InterfaceC1702406ep<C0CCE> interfaceC1702406epLLIIZ = C309360Bxj.LJFF().LLIIZ();
                        if (interfaceC1702406epLLIIZ != null && (value = interfaceC1702406epLLIIZ.getValue()) != null && (c0c5mLJJIII = value.LJJIII()) != null) {
                            TalkRoomLogUtils.LJLIIL(Integer.valueOf(c0c5mLJJIII.LIZ), null, map);
                        }
                        TalkRoomLogUtils.LJLZ(map);
                        map.put("user_type", "guest");
                        if (Intrinsics.areEqual(boolValueOf, Boolean.FALSE)) {
                            str = "before";
                        } else {
                            str = "after";
                        }
                        map.put("filp_status", str);
                        map.put("request_page", "connection_interact_panel");
                        MiddlewareLiveLogger.inst().sendLog("livesdk_connection_camera_flip", map, C274780Aj3.class, IRoom.class);
                        this.LIZ.dismissDialog();
                        if (((Boolean) C668970Q5s.a2.getValue(null, C668970Q5s.LIZ[389])).booleanValue()) {
                            PluginProperty<Integer> pluginProperty = LiveInfraPluginProperties.LIZ;
                            if (Intrinsics.areEqual(boolValueOf, Boolean.TRUE)) {
                                i3 = 2;
                            } else {
                                i3 = 1;
                            }
                            pluginProperty.getClass();
                            C289910BHu.LJ(pluginProperty, i3);
                        }
                        C0C1Q.LJJJJJ.getClass();
                        C0C1Q c0c1qLIZ = C0C34.LIZ();
                        if (c0c1qLIZ != null) {
                            c0c1qLIZ.LJFF(true, true, true, true, null);
                        }
                    }
                };
            }
            if (this.beautyEmojiPanelItem == null) {
                this.beautyEmojiPanelItem = new C0C1L(this) { // from class: X.0C0d
                    @Override // X.C0C1L
                    public final int LIZLLL() {
                        return R.drawable.__res_0x7f086c83;
                    }

                    @Override // X.C0C1L
                    public final String LJIIIZ() {
                        String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11a1dd);
                        Intrinsics.checkNotNullExpressionValue(strLJJIII, "getString(...)");
                        return strLJJIII;
                    }

                    @Override // X.C0C1L
                    public final boolean LJIIJJI() {
                        IEffectPluginProperty<Boolean> live_beauty_sticker_tab_dot_show = ((IEffectPluginPropertyService) ServiceManager.LJIIJ(IEffectPluginPropertyService.class)).getLIVE_BEAUTY_STICKER_TAB_DOT_SHOW();
                        if (live_beauty_sticker_tab_dot_show != null) {
                            return live_beauty_sticker_tab_dot_show.getValue(LiveEffectContextFactoryType.LINK).booleanValue();
                        }
                        return false;
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(this);
                        Intrinsics.checkNotNullParameter(this, "action");
                    }

                    @Override // X.C0C1L
                    public final void LJIIJ(View v) {
                        Intrinsics.checkNotNullParameter(v, "v");
                        IEffectPluginProperty<Boolean> live_beauty_sticker_tab_dot_show = ((IEffectPluginPropertyService) ServiceManager.LJIIJ(IEffectPluginPropertyService.class)).getLIVE_BEAUTY_STICKER_TAB_DOT_SHOW();
                        if (live_beauty_sticker_tab_dot_show != null) {
                            live_beauty_sticker_tab_dot_show.setValue(LiveEffectContextFactoryType.LINK, Boolean.FALSE);
                        }
                        this.LIZ.showBeautyDialog("link_interaction_panel_beauty");
                        HashMap map = new HashMap();
                        int currentScene = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getCurrentScene();
                        TalkRoomLogUtils.LJLIIL(Integer.valueOf(currentScene), null, map);
                        TalkRoomLogUtils.LJLZ(map);
                        TalkRoomLogUtils.LJLJLLL(currentScene, map);
                        map.put("click_source", "emoji_panel");
                        MiddlewareLiveLogger.inst().sendLog("livesdk_guest_connection_user_beauty_click", map, IRoom.class, C274780Aj3.class);
                    }
                };
            }
            if (getSilenceItem() != null) {
                silenceItem = getSilenceItem();
            } else {
                silenceItem = c0c1l;
            }
            int iIndexOf2 = CollectionsKt___CollectionsKt.indexOf((List<? extends C0C1L>) getPanelItems(), silenceItem);
            List<C0C1L> panelItems2 = getPanelItems();
            int i3 = iIndexOf2 + 1;
            C310800C0d c310800C0d2 = this.beautyEmojiPanelItem;
            Intrinsics.checkNotNull(c310800C0d2);
            panelItems2.add(i3, c310800C0d2);
            C0C1L c0c1l3 = this.digitAvatarShowModePanelItem;
            if (c0c1l3 != null) {
                c0c1l = c0c1l3;
            }
            int iIndexOf3 = CollectionsKt___CollectionsKt.indexOf((List<? extends C0C1L>) getPanelItems(), c0c1l);
            List<C0C1L> panelItems3 = getPanelItems();
            int i4 = iIndexOf3 + 1;
            C0C1L c0c1l4 = this.switchCameraPanelItem;
            Intrinsics.checkNotNull(c0c1l4);
            panelItems3.add(i4, c0c1l4);
        }
        C0C1K panelItemAdapter = getPanelItemAdapter();
        if (panelItemAdapter != null) {
            panelItemAdapter.notifyDataSetChanged();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x0130  */
    @Override // com.bytedance.android.live.liveinteract.videotalk.emoji.BaseDynamicEmojiDialog, X.InterfaceC310990C0w
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void switchShowMode(X.C0C1L r8, final com.bytedance.android.live.liveinteract.digitavatar.videoavatar.VideoShowMode r9) {
        /*
            Method dump skipped, instructions count: 334
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.liveinteract.videotalk.emoji.VideoTalkDynamicEmojiDialog.switchShowMode(X.0C1L, com.bytedance.android.live.liveinteract.digitavatar.videoavatar.VideoShowMode):void");
    }

    @Override // com.bytedance.android.live.liveinteract.videotalk.emoji.BaseDynamicEmojiDialog, X.InterfaceC310990C0w
    public void openProgramPanel(LinkScreenCastType castType, String appId, String appName) {
        Intrinsics.checkNotNullParameter(castType, "castType");
        Intrinsics.checkNotNullParameter(appId, "appId");
        Intrinsics.checkNotNullParameter(appName, "appName");
        super.openProgramPanel(castType, appId, appName);
        C0C2Q.LJ(castType.getTypeValue(), appId, appName, true);
        if (castType.getTypeValue() == LinkScreenCastType.CAST_TYPE_MINI_APP.getTypeValue()) {
            C0C2Q.LIZLLL(appId, true);
        }
        dismiss();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0BuX] */
    public VideoTalkDynamicEmojiDialog(Context context, DataCenter dataCenter, boolean z, boolean z2) {
        super(context, dataCenter, z);
        this.excludeAvatarEmoji = z2;
        this.paidLinkListener = new InterfaceC309610By8() { // from class: X.0BuX
            @Override // X.InterfaceC309610By8
            public final void LLZZZIL(Map<String, Long> guestTimeRemaining) {
                Intrinsics.checkNotNullParameter(guestTimeRemaining, "guestTimeRemaining");
            }

            @Override // X.InterfaceC309610By8
            public final void LJJLI(long j) {
                long j2 = 0;
                if (j >= 0) {
                    j2 = j / 1000;
                }
                TextView textView = this.a.paidCountDownText;
                if (textView != null) {
                    textView.setText(TimeUtil.LIZLLL(j2));
                }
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
