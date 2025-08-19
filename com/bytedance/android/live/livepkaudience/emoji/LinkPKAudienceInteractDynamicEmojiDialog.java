package com.bytedance.android.live.livepkaudience.emoji;

import X.C05F1;
import X.C05F2;
import X.C05F4;
import X.C0C58;
import X.C0C77;
import X.C0C7H;
import X.C0CN8;
import X.C0CNC;
import X.C0CND;
import X.C0CNF;
import X.C0CNG;
import X.C0CNT;
import X.C0CNW;
import X.C0CNY;
import X.C0COR;
import X.C2320511Fle;
import X.C2359291HGy;
import X.C274780Aj3;
import X.C297250BeC;
import X.C310310BzG;
import X.C316600CMl;
import X.C316620CMn;
import X.InterfaceC2320531Flg;
import X.InterfaceC313390CAc;
import X.InterfaceC316610CMm;
import android.content.Context;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.setting.LiveInfraPluginProperties;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.link.ILinkServiceExternal;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.multianchor.model.AnchorLinkUser;
import com.bytedance.android.live.liveinteract.videotalk.dialog.InteractBeautyPreviewDialog;
import com.bytedance.android.live.plugin_api.LivePluginSPIManager;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.MiddlewareRoomContext;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.model.interact.SilenceResponse;
import com.bytedance.android.livesdk.chatroom.model.interact.UnSilenceResponse;
import com.bytedance.android.livesdk.config.INTERACT_AUDIENCE_SWITCH_CAMERA;
import com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkUserBridge;
import com.bytedance.android.livesdk.message.linker.utils.ModelXCastToKt;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes52.dex */
public final class LinkPKAudienceInteractDynamicEmojiDialog extends BaseAudienceInteractDynamicEmojiDialog {
    public static final C0CN8 Companion = new C0CN8();
    public C0CNC beautyEmojiPanelItem;
    public C05F4 digitAvatarShowModePanelItem;
    public C0CND mLinkPKAudienceInteractPresenter;
    public C05F4 switchCameraPanelItem;

    @JvmStatic
    public static final LinkPKAudienceInteractDynamicEmojiDialog newInstance(Context context, DataCenter dataCenter, boolean z, String str, boolean z2) {
        Companion.getClass();
        return C0CN8.LIZ(context, dataCenter, z, str, z2);
    }

    @Override // com.bytedance.android.live.livepkaudience.emoji.BaseAudienceInteractDynamicEmojiDialog
    public boolean canSilence() {
        return true;
    }

    @Override // com.bytedance.android.live.livepkaudience.emoji.BaseAudienceInteractDynamicEmojiDialog
    public int getEmojiCategory() {
        return 1;
    }

    @Override // com.bytedance.android.live.livepkaudience.emoji.BaseAudienceInteractDynamicEmojiDialog
    public void addExtraOperationItems() {
        addDigitAvatarShowModeItem();
    }

    public final C0CND getMLinkPKAudienceInteractPresenter() {
        C0CND c0cnd = this.mLinkPKAudienceInteractPresenter;
        if (c0cnd != null) {
            return c0cnd;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mLinkPKAudienceInteractPresenter");
        return null;
    }

    @Override // com.bytedance.android.live.livepkaudience.emoji.BaseAudienceInteractDynamicEmojiDialog
    public void addSilenceItem() {
        C05F4 c0cnw;
        if (getMIsAnchor()) {
            return;
        }
        if (getMIsSilenced()) {
            c0cnw = new C0CNY(this);
        } else {
            c0cnw = new C0CNW(this);
        }
        setSilenceItem(c0cnw);
        C05F4 silenceItem = getSilenceItem();
        if (silenceItem != null) {
            getPanelItems().add(silenceItem);
        }
    }

    @Override // com.bytedance.android.live.livepkaudience.emoji.BaseAudienceInteractDynamicEmojiDialog
    public void initPresenter() {
        final boolean mIsAnchor = getMIsAnchor();
        final DataCenter dataCenter = getDataCenter();
        setMPresenter(new C0CNF(mIsAnchor, dataCenter) { // from class: X.0CND
            @Override // X.C0CNF
            public final void LJJJJL(SilenceResponse data) {
                List<? extends AnchorLinkUser> listEmptyList;
                List<? extends AnchorLinkUser> listEmptyList2;
                Intrinsics.checkNotNullParameter(data, "data");
                ToastUtil.centerToast(R.string.__res_0x7f11a20f);
                if (this.b) {
                    InterfaceC316670CMs.r2.getClass();
                    InterfaceC316670CMs interfaceC316670CMsLIZ = C316590CMk.LIZ();
                    if (interfaceC316670CMsLIZ != null) {
                        List<IAnchorLinkUserBridge> list = data.linkedUsers;
                        if (list == null || (listEmptyList2 = ModelXCastToKt.castToRealModelMutableList(list)) == null) {
                            listEmptyList2 = CollectionsKt__CollectionsKt.emptyList();
                        }
                        interfaceC316670CMsLIZ.switchAudioByClient(true, listEmptyList2, data.version, data.linkerContentMap);
                        return;
                    }
                    return;
                }
                InterfaceC316610CMm.t2.getClass();
                InterfaceC316610CMm interfaceC316610CMmLIZ = C316600CMl.LIZ();
                if (interfaceC316610CMmLIZ == null) {
                    return;
                }
                List<IAnchorLinkUserBridge> list2 = data.linkedUsers;
                if (list2 == null || (listEmptyList = ModelXCastToKt.castToRealModelMutableList(list2)) == null) {
                    listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                }
                interfaceC316610CMmLIZ.switchAudioByClient(true, listEmptyList, data.version, data.linkerContentMap);
            }

            @Override // X.C0CNF
            public final void LJJJJLI(UnSilenceResponse data) {
                Intrinsics.checkNotNullParameter(data, "data");
                ToastUtil.centerToast(C1621630sBy.LJJIII(R.string.__res_0x7f11b25e));
                if (this.b) {
                    InterfaceC316670CMs.r2.getClass();
                    InterfaceC316670CMs interfaceC316670CMsLIZ = C316590CMk.LIZ();
                    if (interfaceC316670CMsLIZ != null) {
                        List<AnchorLinkUser> listEmptyList = data.linkedUsers;
                        if (listEmptyList == null) {
                            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                        }
                        interfaceC316670CMsLIZ.switchAudioByClient(false, listEmptyList, data.version, data.linkerContentMap);
                        return;
                    }
                    return;
                }
                InterfaceC316610CMm.t2.getClass();
                InterfaceC316610CMm interfaceC316610CMmLIZ = C316600CMl.LIZ();
                if (interfaceC316610CMmLIZ == null) {
                    return;
                }
                List<AnchorLinkUser> listEmptyList2 = data.linkedUsers;
                if (listEmptyList2 == null) {
                    listEmptyList2 = CollectionsKt__CollectionsKt.emptyList();
                }
                interfaceC316610CMmLIZ.switchAudioByClient(false, listEmptyList2, data.version, data.linkerContentMap);
            }

            {
                Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
            }
        });
        getMPresenter().attachView(this);
        C0CNF mPresenter = getMPresenter();
        Intrinsics.checkNotNull(mPresenter, "null cannot be cast to non-null type com.bytedance.android.live.livepkaudience.emoji.LinkPKAudienceInteractDynamicEmojiPresenter");
        setMLinkPKAudienceInteractPresenter((C0CND) mPresenter);
    }

    public final void logOpenCameraSuccess() {
        HashMap map = new HashMap();
        map.put("user_type", "guest");
        map.put("filp_status", "before");
        map.put("scene_type", LiveAudienceAvatarConfig.DEFAULT);
        C297250BeC.LJIIJ(map);
        C297250BeC.LJIIL(map);
        C297250BeC.LJIILIIL(1, map);
        C2359291HGy.LIZLLL().sendLog("livesdk_audience_connection_user_camera_open_success", map, C274780Aj3.class, Room.class);
    }

    @Override // com.bytedance.android.live.livepkaudience.emoji.BaseAudienceInteractDynamicEmojiDialog
    public void realDisconnect() {
        String requestPage = getRequestPage();
        if (!Intrinsics.areEqual(requestPage, "bottom")) {
            Intrinsics.areEqual(requestPage, "seat");
        }
        InterfaceC316610CMm.t2.getClass();
        InterfaceC316610CMm interfaceC316610CMmLIZ = C316600CMl.LIZ();
        if (interfaceC316610CMmLIZ != null) {
            interfaceC316610CMmLIZ.disconnect("leave_normally");
        }
        String str = C0C58.LJIIL().LJJIJ;
        if (str == null) {
            str = "";
        }
        C310310BzG.LIZJ(str);
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [X.0CNH] */
    public final void realShowBeautyDialog() {
        final InterfaceC313390CAc interfaceC313390CAcPf;
        InterfaceC316610CMm.t2.getClass();
        InterfaceC316610CMm interfaceC316610CMmLIZ = C316600CMl.LIZ();
        if (interfaceC316610CMmLIZ != null) {
            interfaceC313390CAcPf = interfaceC316610CMmLIZ.Pf();
        } else {
            interfaceC313390CAcPf = null;
        }
        final ?? r2 = new C0C77() { // from class: X.0CNH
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
                InterfaceC313390CAc interfaceC313390CAc = interfaceC313390CAcPf;
                if (interfaceC313390CAc != null) {
                    return new C20993716yq(interfaceC313390CAc);
                }
                return null;
            }

            @Override // X.C0C77
            public final void onCancel() {
                InterfaceC313390CAc interfaceC313390CAc = interfaceC313390CAcPf;
                if (interfaceC313390CAc != null) {
                    interfaceC313390CAc.release();
                }
                this.switchShowMode(1, true);
            }

            @Override // X.C0C77
            public final void onConfirm() {
                InterfaceC313390CAc interfaceC313390CAc = interfaceC313390CAcPf;
                if (interfaceC313390CAc != null) {
                    interfaceC313390CAc.release();
                }
                this.switchShowMode(1, true);
            }
        };
        LivePluginSPIManager.LJFF.getClass();
        C2320511Fle c2320511Fle = (C2320511Fle) LivePluginSPIManager.LIZ();
        c2320511Fle.LJ(new InterfaceC2320531Flg() { // from class: X.0C36
            @Override // X.InterfaceC2320531Flg
            public final void onSuccess(String track) {
                InteractBeautyPreviewDialog interactBeautyPreviewDialogNewInstance;
                FragmentActivity fragmentActivityLIZIZ;
                Intrinsics.checkNotNullParameter(track, "track");
                if (((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getInteractAudienceService() != null && (interactBeautyPreviewDialogNewInstance = InteractBeautyPreviewDialog.newInstance(r2, "")) != null && (fragmentActivityLIZIZ = C1295704vQ.LIZIZ(this.getContext())) != null) {
                    FragmentManager supportFragmentManager = fragmentActivityLIZIZ.getSupportFragmentManager();
                    Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
                    interactBeautyPreviewDialogNewInstance.show(supportFragmentManager, "InteractBeautyPreviewDialog");
                }
            }
        });
        c2320511Fle.LIZ();
        c2320511Fle.LIZIZ();
        c2320511Fle.LIZJ();
    }

    private final void addDigitAvatarShowModeItem() {
        if (C0C7H.LJIIJ().LJIIL()) {
            boolean mIsAnchor = getMIsAnchor();
            ArrayList arrayList = new ArrayList();
            if (mIsAnchor) {
                arrayList.add(1);
            } else {
                arrayList.add(2);
                if (INTERACT_AUDIENCE_SWITCH_CAMERA.INSTANCE.getValue().booleanValue() && LiveInfraPluginProperties.LINK_MIC_SUPPORT_CAMERA.LIZ().booleanValue()) {
                    arrayList.add(1);
                }
            }
            if (arrayList.size() > 1) {
                final C05F1 c05f1 = new C05F1(CollectionsKt___CollectionsKt.toIntArray(arrayList), getCurrentVideoMode());
                C05F4 c05f4 = new C05F4(this, c05f1) { // from class: X.05F6
                    public final C05F1 LIZIZ;

                    @Override // X.C05F4
                    public final int LIZ() {
                        return 1;
                    }

                    @Override // X.C05F4
                    public final int LIZJ() {
                        return 0;
                    }

                    @Override // X.C05F4
                    public final String LIZLLL() {
                        return "";
                    }

                    @Override // X.C05F4
                    public final Object LIZIZ() {
                        return this.LIZIZ;
                    }

                    @Override // X.C05F4
                    public final void LJ(View v) {
                        Intrinsics.checkNotNullParameter(v, "v");
                        Object tag = v.getTag();
                        Intrinsics.checkNotNull(tag, "null cannot be cast to non-null type kotlin.Int");
                        int iIntValue = ((Integer) tag).intValue();
                        if (iIntValue != this.LIZIZ.LIZIZ) {
                            this.LIZ.switchShowMode(iIntValue, false);
                        }
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(this);
                        Intrinsics.checkNotNullParameter(this, "action");
                        Intrinsics.checkNotNullParameter(c05f1, "extra");
                        this.LIZIZ = c05f1;
                    }
                };
                this.digitAvatarShowModePanelItem = c05f4;
                getPanelItems().add(0, c05f4);
                onVideoShowModeSwitched(c05f4, getCurrentVideoMode());
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0021 A[PHI: r1
      0x0021: PHI (r1v4 java.lang.Object) = (r1v1 java.lang.Object), (r1v6 java.lang.Object) binds: [B:17:0x0038, B:10:0x001f] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.bytedance.android.live.livepkaudience.emoji.BaseAudienceInteractDynamicEmojiDialog, X.InterfaceC316800CNf
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void showBeautyDialog() {
        /*
            r3 = this;
            com.bytedance.ies.sdk.widgets.DataCenter r0 = r3.getDataCenter()
            androidx.lifecycle.LifecycleOwner r2 = r0.lifecycleOwner
            boolean r0 = r2 instanceof androidx.fragment.app.Fragment
            r1 = 0
            if (r0 == 0) goto L2c
            com.bytedance.ies.sdk.widgets.DataCenter r0 = r3.getDataCenter()
            androidx.lifecycle.LifecycleOwner r2 = r0.lifecycleOwner
            boolean r0 = r2 instanceof androidx.fragment.app.Fragment
            if (r0 == 0) goto L1d
            androidx.fragment.app.Fragment r2 = (androidx.fragment.app.Fragment) r2
            if (r2 == 0) goto L1d
            android.content.Context r1 = r2.getContext()
        L1d:
            boolean r0 = r1 instanceof androidx.fragment.app.FragmentActivity
            if (r0 == 0) goto L3b
        L21:
            if (r1 == 0) goto L3b
            r3.dismissDialog()
            r1 = 2
            r0 = 1
            r3.switchShowMode(r1, r0)
            return
        L2c:
            boolean r0 = r2 instanceof androidx.fragment.app.FragmentActivity
            if (r0 == 0) goto L3b
            com.bytedance.ies.sdk.widgets.DataCenter r0 = r3.getDataCenter()
            androidx.lifecycle.LifecycleOwner r1 = r0.lifecycleOwner
            boolean r0 = r1 instanceof androidx.fragment.app.FragmentActivity
            if (r0 == 0) goto L3b
            goto L21
        L3b:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "fragmentActivity is null context:"
            r1.append(r0)
            com.bytedance.ies.sdk.widgets.DataCenter r0 = r3.getDataCenter()
            androidx.lifecycle.LifecycleOwner r0 = r0.lifecycleOwner
            java.lang.Class r0 = r0.getClass()
            r1.append(r0)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r0 = "LinkPKAudienceInteractDynamicEmojiDialog"
            com.bytedance.android.live.core.log.ALogger.e(r0, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.livepkaudience.emoji.LinkPKAudienceInteractDynamicEmojiDialog.showBeautyDialog():void");
    }

    public final void setMLinkPKAudienceInteractPresenter(C0CND c0cnd) {
        Intrinsics.checkNotNullParameter(c0cnd, "<set-?>");
        this.mLinkPKAudienceInteractPresenter = c0cnd;
    }

    @Override // com.bytedance.android.live.livepkaudience.emoji.BaseAudienceInteractDynamicEmojiDialog, X.InterfaceC316800CNf
    public void switchCamera(final boolean z, final boolean z2) {
        super.switchCamera(z, false);
        C0CNT.LJJJJLL.getClass();
        C0CNT c0cntLIZ = C0CNG.LIZ();
        if (c0cntLIZ != null) {
            c0cntLIZ.LJFF(z, false, false, false, z2, false, new C0COR() { // from class: X.0CMb
                @Override // X.C0COR
                public final void onSuccess() throws JSONException {
                    this.LIZ.dismissDialog();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("switchCamera onSuccess openCamera : ");
                    sb.append(z);
                    sb.append(", skipShowBeauty: ");
                    sb.append(z2);
                    String strRelease = StringBuilderCache.release(sb);
                    ALogger.e("LinkPKAudienceInteractDynamicEmojiDialog", strRelease);
                    C316620CMn.LJJIJIIJIL("LinkPKAudienceInteractDynamicEmojiDialog_switchCamera", strRelease);
                    if (z) {
                        this.LIZ.logOpenCameraSuccess();
                    } else {
                        C0CMZ c0cmz = C0CMZ.LIZJ;
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        InterfaceC1448940nhR.LIZ.getClass();
                        C1448910nhO callback = C1448920nhP.LIZIZ;
                        C1451820nm5 config = C1451820nm5.LIZLLL;
                        c0cmz.getClass();
                        Intrinsics.checkNotNullParameter(callback, "callback");
                        Intrinsics.checkNotNullParameter(config, "config");
                        c0cmz.LJ("close_camera_by_self", linkedHashMap, callback, config);
                    }
                    if (!z && z2) {
                        this.LIZ.realShowBeautyDialog();
                    }
                }

                @Override // X.C0COR
                public final void onError(String msg) {
                    Intrinsics.checkNotNullParameter(msg, "msg");
                    this.LIZ.dismissDialog();
                }
            });
        }
    }

    /* JADX WARN: Type inference failed for: r0v11, types: [X.0CNC] */
    private final void onVideoShowModeSwitched(C05F4 c05f4, int i) {
        Object objLIZIZ = c05f4.LIZIZ();
        Intrinsics.checkNotNull(objLIZIZ, "null cannot be cast to non-null type com.bytedance.android.live.livepkaudience.emoji.panel.DigitShowModeData");
        ((C05F1) objLIZIZ).LIZIZ = i;
        C05F4 c05f42 = this.switchCameraPanelItem;
        if (c05f42 != null) {
            getPanelItems().remove(c05f42);
        }
        C0CNC c0cnc = this.beautyEmojiPanelItem;
        if (c0cnc != null) {
            getPanelItems().remove(c0cnc);
        }
        if (i == 1 && !getMIsAnchor()) {
            if (this.switchCameraPanelItem == null) {
                this.switchCameraPanelItem = new C05F4(this) { // from class: X.0CNA
                    @Override // X.C05F4
                    public final int LIZJ() {
                        return R.drawable.__res_0x7f086cf9;
                    }

                    @Override // X.C05F4
                    public final String LIZLLL() {
                        String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f119cc5);
                        Intrinsics.checkNotNullExpressionValue(strLJJIII, "getString(...)");
                        return strLJJIII;
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(this);
                        Intrinsics.checkNotNullParameter(this, "action");
                    }

                    @Override // X.C05F4
                    public final void LJ(View v) {
                        Boolean boolValueOf;
                        String str;
                        InterfaceC1702406ep<C0CCE> interfaceC1702406epHn1;
                        C0CCE value;
                        C0C5M c0c5mLJJIII;
                        Intrinsics.checkNotNullParameter(v, "v");
                        InterfaceC316610CMm.t2.getClass();
                        InterfaceC316610CMm interfaceC316610CMmLIZ = C316600CMl.LIZ();
                        if (interfaceC316610CMmLIZ != null) {
                            boolValueOf = Boolean.valueOf(interfaceC316610CMmLIZ.LLZILL());
                        } else {
                            boolValueOf = null;
                        }
                        HashMap map = new HashMap();
                        map.put("live_type", "video_live");
                        MiddlewareRoomContext middlewareRoomContext = (MiddlewareRoomContext) C183P.LJFF(RoomContext.class);
                        if (middlewareRoomContext != null && (interfaceC1702406epHn1 = middlewareRoomContext.hn1()) != null && (value = interfaceC1702406epHn1.getValue()) != null && (c0c5mLJJIII = value.LJJIII()) != null) {
                            C297250BeC.LJIIIZ(Integer.valueOf(c0c5mLJJIII.LIZ), map);
                        }
                        C297250BeC.LJIILJJIL(map);
                        map.put("user_type", "guest");
                        if (Intrinsics.areEqual(boolValueOf, Boolean.FALSE)) {
                            str = "before";
                        } else {
                            str = "after";
                        }
                        map.put("filp_status", str);
                        map.put("pk_id", String.valueOf(((ILinkServiceExternal) ServiceManager.LJIIJ(ILinkServiceExternal.class)).getMultiDataHolder().LJJJJLL()));
                        map.put("is_in_pk", ProfileManager.VERSION);
                        C2359291HGy.LIZLLL().sendLog("livesdk_connection_camera_flip", map, C274780Aj3.class, Room.class);
                        this.LIZ.dismissDialog();
                        C0CNT.LJJJJLL.getClass();
                        C0CNT c0cntLIZ = C0CNG.LIZ();
                        if (c0cntLIZ != null) {
                            c0cntLIZ.LJFF(true, true, true, true, false, false, null);
                        }
                    }
                };
            }
            if (this.beautyEmojiPanelItem == null) {
                this.beautyEmojiPanelItem = new C05F4(this) { // from class: X.0CNC
                    @Override // X.C05F4
                    public final int LIZJ() {
                        return R.drawable.__res_0x7f086c83;
                    }

                    @Override // X.C05F4
                    public final String LIZLLL() {
                        String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11a1dd);
                        Intrinsics.checkNotNullExpressionValue(strLJJIII, "getString(...)");
                        return strLJJIII;
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(this);
                        Intrinsics.checkNotNullParameter(this, "action");
                    }

                    @Override // X.C05F4
                    public final void LJ(View v) {
                        Intrinsics.checkNotNullParameter(v, "v");
                        this.LIZ.showBeautyDialog();
                        HashMap map = new HashMap();
                        int currentScene = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getCurrentScene();
                        C297250BeC.LJIIIZ(Integer.valueOf(currentScene), map);
                        C297250BeC.LJIILJJIL(map);
                        C297250BeC.LJIIJJI(currentScene, map);
                        map.put("click_source", "emoji_panel");
                        C2359291HGy.LIZLLL().sendLog("livesdk_guest_connection_user_beauty_click", map, Room.class, C274780Aj3.class);
                    }
                };
            }
            if (getSilenceItem() != null) {
                c05f4 = getSilenceItem();
            }
            int iIndexOf = CollectionsKt___CollectionsKt.indexOf((List<? extends C05F4>) getPanelItems(), c05f4);
            List<C05F4> panelItems = getPanelItems();
            int i2 = iIndexOf + 1;
            C0CNC c0cnc2 = this.beautyEmojiPanelItem;
            Intrinsics.checkNotNull(c0cnc2);
            panelItems.add(i2, c0cnc2);
            List<C05F4> panelItems2 = getPanelItems();
            C05F4 c05f43 = this.switchCameraPanelItem;
            Intrinsics.checkNotNull(c05f43);
            panelItems2.add(i2, c05f43);
        }
        C05F2 panelItemAdapter = getPanelItemAdapter();
        if (panelItemAdapter != null) {
            panelItemAdapter.notifyDataSetChanged();
        }
    }

    @Override // com.bytedance.android.live.livepkaudience.emoji.BaseAudienceInteractDynamicEmojiDialog, X.InterfaceC316800CNf
    public void switchShowMode(int i, boolean z) throws JSONException {
        int videoMode = getVideoMode();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("switchShowMode selectMode: ");
        sb.append(i);
        sb.append(", videoMode: ");
        sb.append(videoMode);
        String strRelease = StringBuilderCache.release(sb);
        ALogger.e("LinkPKAudienceInteractDynamicEmojiDialog", strRelease);
        C316620CMn.LJJIJIIJIL("LinkPKAudienceInteractDynamicEmojiDialog_switchShowMode", strRelease);
        if (videoMode != i) {
            boolean z2 = false;
            if (i == 1) {
                if (!getMIsAnchor()) {
                    C0CNT.LJJJJLL.getClass();
                    C0CNT c0cntLIZ = C0CNG.LIZ();
                    if (c0cntLIZ != null && !c0cntLIZ.LIZ()) {
                        C0CNT c0cntLIZ2 = C0CNG.LIZ();
                        if (c0cntLIZ2 != null && c0cntLIZ2.LJ()) {
                            ToastUtil.centerToast(R.string.__res_0x7f119b0c);
                            return;
                        } else {
                            ToastUtil.centerToast(R.string.__res_0x7f119aa3);
                            return;
                        }
                    }
                }
            } else {
                if (i == 1) {
                }
                switchCamera(z2, z);
            }
            z2 = true;
            switchCamera(z2, z);
        }
        dismiss();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LinkPKAudienceInteractDynamicEmojiDialog(Context context, DataCenter dataCenter, boolean z, boolean z2) {
        super(context, dataCenter, z, z2);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
    }
}
