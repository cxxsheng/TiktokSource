package com.bytedance.android.livesdk.interactivity.comment.newinput;

import X.AbstractC1582200rAN;
import X.C1483580obJ;
import X.C1575360qzL;
import X.C1575450qzU;
import X.C1581520r9H;
import X.C1582040rA7;
import X.C1582170rAK;
import X.C1582750rBG;
import X.C1674706aM;
import X.C1756906nc;
import X.InterfaceC1575530qzc;
import X.InterfaceC1576870r1m;
import X.InterfaceC1583400rCJ;
import X.InterfaceC1702406ep;
import X.InterfaceC1876707Go;
import Y.ACListenerS41S0100000_3;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Outline;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import android.widget.EditText;
import android.widget.LinearLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.common.keyboard.MeasureLinearLayout;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.DataCenterMiddlewareExKt;
import com.bytedance.android.live.core.utils.ImageUtil;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.core.widget.LiveEditText;
import com.bytedance.android.live.profit.privilege.model.danmu.ITabItem;
import com.bytedance.android.livehostapi.business.model.emoji.BaseEmoji;
import com.bytedance.android.livesdk.LiveConfigSettingKeysCollection$LIVE_MERGE_INPUT_PANEL;
import com.bytedance.android.livesdk.event.ISendCommentEvent;
import com.bytedance.android.livesdk.event.SendOGCFixedEmojiEvent;
import com.bytedance.android.livesdk.event.SendSubscribeEmojiEvent;
import com.bytedance.android.livesdk.interactivity.api.comment.plugin.CommentFlowContext;
import com.bytedance.android.livesdk.interactivity.api.quickcomment.EmojiDetail;
import com.bytedance.android.livesdk.interactivity.api.quickcomment.FixedChatInfo;
import com.bytedance.android.livesdk.interactivity.api.quickcomment.IQuickCommentShowWord;
import com.bytedance.android.livesdk.interactivity.comment.newinput.OGCFixedInputDialog;
import com.bytedance.android.livesdk.interactivity.comment.newinput.framework.InputPanelSectionContainer;
import com.bytedance.android.livesdk.interactivity.comment.newinput.framework.InputSectionType;
import com.bytedance.android.livesdk.interactivity.comment.newinput.framework.LiveInputDialogV3;
import com.bytedance.android.livesdk.interactivity.comment.newinput.provider.DanmakuSectionProvider;
import com.bytedance.android.livesdk.interactivity.comment.newinput.provider.OGCFixedCommentSectionProvider;
import com.bytedance.android.livesdk.interactivity.common.business.quickcomment.QuickCommentView;
import com.bytedance.android.livesdk.padutils.PadConfigUtils;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.skin.SkinHelper;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.bytedance.vcloud.vctrace.BuildConfig;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS330S0000000_32;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import t.TimonTransmit;

/* loaded from: classes27.dex */
public final class OGCFixedInputDialog extends LiveInputDialogV3 {
    public static final C1582170rAK Companion = new Object() { // from class: X.0rAK
    };
    public HSImageView bgDialog;
    public HSImageView bgHeader;
    public HSImageView dialogClose;
    public View dialogContent;
    public InputPanelSectionContainer fixedInputPanelContainer;
    public boolean lastSendIsFromQuickCommentView;
    public QuickCommentView quickCommentView;
    public boolean sectionShow;
    public InputPanelSectionContainer shadowSectionContainer;
    public EditText virtualInputEditView;

    @Override // com.bytedance.android.livesdk.interactivity.comment.newinput.framework.LiveInputDialogV3
    public int getLayoutId() {
        return R.layout.__res_0x7f0d3a4b;
    }

    @Override // com.bytedance.android.livesdk.interactivity.comment.newinput.framework.LiveInputDialogV3
    public boolean needDismissDialogAfterSend() {
        return true;
    }

    private final FixedChatInfo getOgcFixedSyncData() {
        InterfaceC1702406ep<InterfaceC1575530qzc> interfaceC1702406epDr;
        InterfaceC1575530qzc value;
        InterfaceC1583400rCJ interfaceC1583400rCJLIZ = C1674706aM.LIZ(getInnerDataCenter(), null);
        if (interfaceC1583400rCJLIZ != null && (interfaceC1702406epDr = interfaceC1583400rCJLIZ.Dr()) != null && (value = interfaceC1702406epDr.getValue()) != null) {
            return value.BZ();
        }
        return null;
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() throws NoSuchMethodException, SecurityException {
        super.onResume();
        this.sectionShow = true;
        InputPanelSectionContainer inputPanelSectionContainer = this.fixedInputPanelContainer;
        if (inputPanelSectionContainer != null) {
            TimonTransmit.android_view_View_post(inputPanelSectionContainer, new Runnable() { // from class: X.0rAF
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.sendLiveInputEvent();
                }
            });
        }
    }

    private final void initQuickComment() {
        C1575360qzL c1575360qzL;
        LinkedList<IQuickCommentShowWord> linkedList;
        InterfaceC1876707Go interfaceC1876707GoLJIIJJI;
        C1575450qzU inputAttrs = getInputAttrs();
        if (inputAttrs == null || (c1575360qzL = inputAttrs.LJI) == null || (linkedList = c1575360qzL.LJIILIIL) == null || linkedList.isEmpty() || ((interfaceC1876707GoLJIIJJI = C1756906nc.LJIIJJI()) != null && interfaceC1876707GoLJIIJJI.LJIIJJI(getInnerDataCenter()))) {
            QuickCommentView quickCommentView = this.quickCommentView;
            if (quickCommentView != null) {
                UtilityKotlinExtentionsKt.LJIJI(quickCommentView);
                return;
            }
            return;
        }
        QuickCommentView quickCommentView2 = this.quickCommentView;
        if (quickCommentView2 != null) {
            UtilityKotlinExtentionsKt.LJIL(quickCommentView2);
        }
        QuickCommentView quickCommentView3 = this.quickCommentView;
        if (quickCommentView3 != null) {
            quickCommentView3.setQuickComment(linkedList);
        }
        QuickCommentView quickCommentView4 = this.quickCommentView;
        if (quickCommentView4 == null) {
            return;
        }
        quickCommentView4.setListener(new InterfaceC1576870r1m() { // from class: X.0r9q
            @Override // X.InterfaceC1576870r1m
            public final void LIZ(QuickCommentView view) {
                Intrinsics.checkNotNullParameter(view, "view");
                this.LIZ.dismissInputDialog();
            }

            @Override // X.InterfaceC1576870r1m
            public final void LIZIZ(IQuickCommentShowWord content) {
                EditText editText;
                Intrinsics.checkNotNullParameter(content, "content");
                OGCFixedInputDialog oGCFixedInputDialog = this.LIZ;
                oGCFixedInputDialog.lastSendIsFromQuickCommentView = true;
                AbstractC1582200rAN inputPanelBridges = oGCFixedInputDialog.getInputPanelBridges();
                if (inputPanelBridges != null && (editText = inputPanelBridges.LJIIIZ) != null) {
                    editText.setText(content.getContent());
                }
                AbstractC1582200rAN inputPanelBridges2 = this.LIZ.getInputPanelBridges();
                if (inputPanelBridges2 != null) {
                    inputPanelBridges2.LJJLIIIJILLIZJL();
                }
                OGCFixedInputDialog oGCFixedInputDialog2 = this.LIZ;
                oGCFixedInputDialog2.lastSendIsFromQuickCommentView = false;
                oGCFixedInputDialog2.dismissInputDialog();
            }
        });
    }

    private final void loadSkin() {
        IRoom iRoomMiddlewareRoom;
        IImageModel iImageModel;
        DataCenter innerDataCenter = getInnerDataCenter();
        if (innerDataCenter != null) {
            iRoomMiddlewareRoom = DataCenterMiddlewareExKt.middlewareRoom(innerDataCenter);
        } else {
            iRoomMiddlewareRoom = null;
        }
        if (SkinHelper.shouldChangeSkinNew(iRoomMiddlewareRoom, 22, true)) {
            HSImageView hSImageView = this.bgDialog;
            if (hSImageView != null) {
                hSImageView.setBackground(null);
            }
            SkinHelper.setIcon(22, iRoomMiddlewareRoom, this.bgDialog, AFLambdaS330S0000000_32.get$arr$(313));
        }
        if (SkinHelper.shouldChangeSkinNew(iRoomMiddlewareRoom, 23, true)) {
            SkinHelper.setIcon(23, iRoomMiddlewareRoom, this.bgHeader, AFLambdaS330S0000000_32.get$arr$(314));
        }
        FixedChatInfo ogcFixedSyncData = getOgcFixedSyncData();
        if (ogcFixedSyncData != null && (iImageModel = ogcFixedSyncData.f) != null) {
            Intrinsics.checkNotNullExpressionValue(iImageModel.getUrls(), "<get-urls>(...)");
            if (!r1.isEmpty()) {
                ImageUtil.LJ(this.dialogClose, iImageModel, 0);
            }
        }
    }

    @Override // com.bytedance.android.livesdk.interactivity.comment.newinput.framework.LiveInputDialogV3
    public void sendLiveInputEvent() {
        int height;
        if (PadConfigUtils.LIZJ()) {
            ALogger.i("OGCFixedInputDialog", "sendLiveInputEvent: pad,skip send sendLiveInputEvent");
            return;
        }
        int iLJIIJ = UtilityKotlinExtentionsKt.LJIIJ(350);
        if (LiveConfigSettingKeysCollection$LIVE_MERGE_INPUT_PANEL.INSTANCE.getValue().booleanValue()) {
            iLJIIJ = UtilityKotlinExtentionsKt.LJIIJ(400);
        }
        QuickCommentView quickCommentView = this.quickCommentView;
        if (quickCommentView != null) {
            int height2 = 0;
            if (quickCommentView.getVisibility() == 0) {
                QuickCommentView quickCommentView2 = this.quickCommentView;
                if (quickCommentView2 != null) {
                    height = quickCommentView2.getHeight();
                } else {
                    height = 0;
                }
                iLJIIJ += height;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("sendLiveInputEvent: height diff add quickCommentView: ");
                QuickCommentView quickCommentView3 = this.quickCommentView;
                if (quickCommentView3 != null) {
                    height2 = quickCommentView3.getHeight();
                }
                sb.append(height2);
                ALogger.i("OGCFixedInputDialog", StringBuilderCache.release(sb));
            }
        }
        AbstractC1582200rAN inputPanelBridges = getInputPanelBridges();
        if (inputPanelBridges != null) {
            inputPanelBridges.LJJLIIIJLLLLLLLZ(iLJIIJ);
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("sendLiveInputEvent: height diff = ");
        sb2.append(iLJIIJ);
        ALogger.i("OGCFixedInputDialog", StringBuilderCache.release(sb2));
        RxBus.LIZJ().LIZ(new C1483580obJ(iLJIIJ, this.sectionShow));
    }

    @Override // com.bytedance.android.livesdk.interactivity.comment.newinput.framework.LiveInputDialogV3, androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        this.sectionShow = false;
        super.onDismiss(dialog);
        sendLiveInputEvent();
    }

    @Override // com.bytedance.android.livesdk.interactivity.comment.newinput.framework.LiveInputDialogV3
    public HashMap<String, Object> getSendMessageArgs(ITabItem iTabItem) {
        Object obj;
        HashMap<String, Object> sendMessageArgs = super.getSendMessageArgs(iTabItem);
        if (sendMessageArgs != null) {
            sendMessageArgs.put(Scene.SCENE_SERVICE, 1);
        }
        String str = "0";
        if (sendMessageArgs != null) {
            if (this.lastSendIsFromQuickCommentView) {
                obj = "0";
            } else {
                obj = ProfileManager.VERSION;
            }
            sendMessageArgs.put("is_settled", obj);
            if (this.lastSendIsFromQuickCommentView) {
                str = ProfileManager.VERSION;
            }
            sendMessageArgs.put("is_shortcut_message", str);
        }
        return sendMessageArgs;
    }

    @Override // com.bytedance.android.livesdk.interactivity.comment.newinput.framework.LiveInputDialogV3
    public void initFramework(ViewGroup layout) {
        Intrinsics.checkNotNullParameter(layout, "layout");
        OGCFixedCommentSectionProvider oGCFixedCommentSectionProvider = new OGCFixedCommentSectionProvider(getInnerDataCenter());
        C1581520r9H c1581520r9H = new C1581520r9H();
        DanmakuSectionProvider danmakuSectionProvider = new DanmakuSectionProvider();
        final C1582750rBG c1582750rBG = c1581520r9H.LIZJ;
        Intrinsics.checkNotNull(c1582750rBG, "null cannot be cast to non-null type com.bytedance.android.livesdk.interactivity.comment.newinput.bridge.EmojiSectionBridge");
        final C1582040rA7 c1582040rA7 = danmakuSectionProvider.LJII;
        setInputPanelBridges(new AbstractC1582200rAN(c1582750rBG, c1582040rA7) { // from class: X.0rAA
            public int LJIILJJIL;

            @Override // X.AbstractC1582200rAN
            public final void LJJII() {
            }

            @Override // X.AbstractC1582200rAN
            public final void LJJIIJZLJL() {
            }

            @Override // X.AbstractC1582200rAN
            public final void LJJIJ(boolean z) {
            }

            @Override // X.AbstractC1582200rAN
            public final InputSectionType LJJIJIL() {
                return null;
            }

            @Override // X.AbstractC1582200rAN
            public final int LJJJIL() {
                return 0;
            }

            @Override // X.AbstractC1582200rAN
            public final boolean LJJJZ() {
                return false;
            }

            @Override // X.AbstractC1582200rAN
            public final boolean LJJL() {
                return false;
            }

            @Override // X.AbstractC1582200rAN
            public final boolean LJJLI() {
                return true;
            }

            @Override // X.AbstractC1582200rAN
            public final void LJJLIIIJ(ITabItem tabItem) {
                Intrinsics.checkNotNullParameter(tabItem, "tabItem");
            }

            @Override // X.AbstractC1582200rAN
            public final void LJJLIIIJJI(InterfaceC1582660rB7 listener) {
                Intrinsics.checkNotNullParameter(listener, "listener");
            }

            @Override // X.AbstractC1582200rAN
            public final void LJJLIIIJJIZ(TokenCert cert) {
                Intrinsics.checkNotNullParameter(cert, "cert");
            }

            @Override // X.AbstractC1582200rAN
            public final void LJJLIIJ() {
            }

            @Override // X.AbstractC1582200rAN
            public final void LJJLJ() {
            }

            @Override // X.AbstractC1582200rAN
            public final void LJJLJLI() {
            }

            @Override // X.AbstractC1582200rAN
            public final void LJJLL() {
            }

            @Override // X.AbstractC1582200rAN
            public final void LJJZZI() {
            }

            @Override // X.AbstractC1582200rAN
            public final void LJJZZIII() {
            }

            @Override // X.AbstractC1582200rAN
            public final void LJL() {
            }

            @Override // X.AbstractC1582200rAN
            public final Fragment LJJIZ() {
                return this;
            }

            @Override // X.AbstractC1582200rAN
            public final int LJJJJ() {
                return this.LJIILJJIL;
            }

            @Override // X.AbstractC1582200rAN
            public final void LJJIII() {
                this.dismissInputDialog();
            }

            @Override // X.AbstractC1582200rAN
            public final void LJJIIJ() {
                this.dismissInputDialogWith(1);
            }

            @Override // X.AbstractC1582200rAN
            public final FragmentActivity LJJIJIIJIL() {
                return this.getActivity();
            }

            @Override // X.AbstractC1582200rAN
            public final Context LJJIJL() {
                return this.getContext();
            }

            @Override // X.AbstractC1582200rAN
            public final DataCenter LJJIJLIJ() {
                return this.getInnerDataCenter();
            }

            @Override // X.AbstractC1582200rAN
            public final CommentFlowContext LJJIL() {
                return this.getCommentFlowContext();
            }

            @Override // X.AbstractC1582200rAN
            public final C1575450qzU LJJJI() {
                return this.getInputAttrs();
            }

            @Override // X.AbstractC1582200rAN
            public final MeasureLinearLayout LJJJJJ() {
                return this.getRootView();
            }

            @Override // X.AbstractC1582200rAN
            public final void LJJLIIIJILLIZJL() throws JSONException {
                this.sendComment();
            }

            @Override // X.AbstractC1582200rAN
            public final void LJJLIIIJLJLI() {
                this.sendLiveInputEvent();
            }

            @Override // X.AbstractC1582200rAN
            public final IBaseUser LJJJJJL() {
                DataCenter dataCenterLJJIJLIJ = LJJIJLIJ();
                if (dataCenterLJJIJLIJ != null) {
                    return (IBaseUser) dataCenterLJJIJLIJ.get("data_user_in_room");
                }
                return null;
            }

            @Override // X.AbstractC1582200rAN
            public final boolean LJJJLZIJ() {
                Boolean bool;
                DataCenter dataCenterLJJIJLIJ = LJJIJLIJ();
                if (dataCenterLJJIJLIJ != null && (bool = (Boolean) dataCenterLJJIJLIJ.get("data_is_anchor", (String) Boolean.FALSE)) != null) {
                    return bool.booleanValue();
                }
                return false;
            }

            @Override // X.AbstractC1582200rAN
            public final void LJJLIIIJLLLLLLLZ(int i) {
                this.LJIILJJIL = i;
            }

            @Override // X.AbstractC1582200rAN, X.InterfaceC1582330rAa
            public final void LIZIZ(BaseEmoji baseEmoji, String str, EditText editText) {
                if (editText != null && baseEmoji != null && (baseEmoji instanceof EmojiDetail)) {
                    this.lastSendIsFromQuickCommentView = false;
                    EmojiDetail emojiDetail = (EmojiDetail) baseEmoji;
                    long j = emojiDetail.a;
                    ISendCommentEvent.Sender sender = ISendCommentEvent.Sender.CommentWidget;
                    if (C1576120r0Z.LIZIZ(new SendSubscribeEmojiEvent(j, 3, 0, false, sender, new LinkedHashMap(), LJJIL(), null))) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("sendEmojiMessage true by flowContext:");
                        sb.append(LJJIL());
                        ALogger.i("OGCFixedInputDialog", StringBuilderCache.release(sb));
                        return;
                    }
                    RxBus.LIZJ().LIZ(new SendOGCFixedEmojiEvent(emojiDetail.a, 3, sender, new LinkedHashMap(), LJJIL()));
                    LJJIII();
                }
            }
        });
        AbstractC1582200rAN inputPanelBridges = getInputPanelBridges();
        if (inputPanelBridges == null) {
            return;
        }
        AbstractC1582200rAN inputPanelBridges2 = getInputPanelBridges();
        if (inputPanelBridges2 != null) {
            inputPanelBridges2.LJIIIZ = this.virtualInputEditView;
        }
        HashSet hashSet = new HashSet();
        InputSectionType inputSectionType = InputSectionType.OGC_FIXED_INPUT;
        hashSet.add(inputSectionType);
        InputPanelSectionContainer inputPanelSectionContainer = this.fixedInputPanelContainer;
        if (inputPanelSectionContainer != null) {
            inputPanelSectionContainer.setSupportSections(hashSet);
        }
        InputPanelSectionContainer inputPanelSectionContainer2 = this.fixedInputPanelContainer;
        if (inputPanelSectionContainer2 != null) {
            inputPanelSectionContainer2.LIZ(inputPanelBridges, oGCFixedCommentSectionProvider);
        }
        InputPanelSectionContainer inputPanelSectionContainer3 = this.fixedInputPanelContainer;
        if (inputPanelSectionContainer3 != null) {
            InputPanelSectionContainer.LJ(inputPanelSectionContainer3, inputSectionType, null, false, 6);
        }
    }

    @Override // com.bytedance.android.livesdk.interactivity.comment.newinput.framework.LiveInputDialogV3
    public void findViewByIds(ViewGroup layout) {
        ViewGroup.LayoutParams layoutParams;
        LinearLayout.LayoutParams layoutParams2;
        LinearLayout.LayoutParams layoutParams3;
        Intrinsics.checkNotNullParameter(layout, "layout");
        this.dialogClose = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(layout, R.id.f2h);
        this.dialogContent = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(layout, R.id.d_f);
        HSImageView hSImageView = this.dialogClose;
        if (hSImageView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(hSImageView, new ACListenerS41S0100000_3(this, 189));
        }
        this.bgDialog = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(layout, R.id.bxm);
        this.bgHeader = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(layout, R.id.bxr);
        this.virtualInputEditView = new LiveEditText(getContext());
        this.quickCommentView = (QuickCommentView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(layout, R.id._4p9_res_0x7f0ac735);
        InputPanelSectionContainer inputPanelSectionContainer = (InputPanelSectionContainer) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(layout, R.id.is__res_0x7f0a3c8d);
        this.fixedInputPanelContainer = inputPanelSectionContainer;
        if (inputPanelSectionContainer != null) {
            getContainerList().add(inputPanelSectionContainer);
        }
        InputPanelSectionContainer inputPanelSectionContainer2 = (InputPanelSectionContainer) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(layout, R.id.lx_);
        this.shadowSectionContainer = inputPanelSectionContainer2;
        if (inputPanelSectionContainer2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(inputPanelSectionContainer2, new ACListenerS41S0100000_3(this, BuildConfig.VERSION_CODE));
        }
        View view = this.dialogContent;
        if (view != null) {
            TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.04EB
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    View view2 = this.a.dialogContent;
                    if (view2 != null) {
                        view2.setOutlineProvider(new ViewOutlineProvider() { // from class: X.04EA
                            @Override // android.view.ViewOutlineProvider
                            public final void getOutline(View view3, Outline outline) {
                                int width;
                                int height;
                                if (view3 != null) {
                                    width = view3.getWidth();
                                    height = view3.getHeight();
                                } else {
                                    width = 0;
                                    height = 0;
                                }
                                Rect rect = new Rect(0, 0, width, height);
                                if (outline != null) {
                                    outline.setRoundRect(rect, UtilityKotlinExtentionsKt.LJIIIZ(12));
                                }
                            }
                        });
                    }
                    View view3 = this.a.dialogContent;
                    if (view3 != null) {
                        view3.setClipToOutline(true);
                    }
                }
            });
        }
        if (PadConfigUtils.LIZJ()) {
            View view2 = this.dialogContent;
            ViewGroup.LayoutParams layoutParams4 = null;
            if (view2 != null) {
                layoutParams = view2.getLayoutParams();
            } else {
                layoutParams = null;
            }
            if (layoutParams instanceof LinearLayout.LayoutParams) {
                layoutParams2 = (LinearLayout.LayoutParams) layoutParams;
            } else {
                layoutParams2 = null;
            }
            if (layoutParams2 != null) {
                layoutParams2.width = UtilityKotlinExtentionsKt.LJIIJ(375);
                layoutParams2.rightMargin = UtilityKotlinExtentionsKt.LJIIJ(20);
                layoutParams2.bottomMargin = UtilityKotlinExtentionsKt.LJIIJ(20);
                layoutParams2.gravity = 8388613;
                View view3 = this.dialogContent;
                if (view3 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view3, layoutParams2);
                }
            }
            QuickCommentView quickCommentView = this.quickCommentView;
            if (quickCommentView != null) {
                layoutParams4 = quickCommentView.getLayoutParams();
            }
            if ((layoutParams4 instanceof LinearLayout.LayoutParams) && (layoutParams3 = (LinearLayout.LayoutParams) layoutParams4) != null) {
                layoutParams3.width = UtilityKotlinExtentionsKt.LJIIJ(375);
                layoutParams3.rightMargin = UtilityKotlinExtentionsKt.LJIIJ(20);
                layoutParams3.gravity = 8388613;
                QuickCommentView quickCommentView2 = this.quickCommentView;
                if (quickCommentView2 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(quickCommentView2, layoutParams3);
                }
            }
            MeasureLinearLayout rootView = getRootView();
            if (rootView != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(rootView, new ACListenerS41S0100000_3(this, 191));
            }
            View view4 = this.dialogContent;
            if (view4 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view4, new View.OnClickListener() { // from class: X.04ex
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view5) {
                        ViewEventTracker.onViewClick(view5);
                        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                            LIZ(this, view5);
                        } else {
                            OperateMonitor.onClick(view5, ViewOnClickListenerC1193604ex.class.getName());
                            LIZ(this, view5);
                        }
                    }

                    public static void LIZ(ViewOnClickListenerC1193604ex viewOnClickListenerC1193604ex, View view5) {
                        String simpleName;
                        viewOnClickListenerC1193604ex.getClass();
                        try {
                            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                String strLIZ = v2.LIZ();
                                StringBuilder sb = new StringBuilder();
                                sb.append(System.currentTimeMillis());
                                sb.append(",2,");
                                sb.append(viewOnClickListenerC1193604ex.toString());
                                sb.append(',');
                                if (view5 == null) {
                                    simpleName = null;
                                } else {
                                    simpleName = view5.getClass().getSimpleName();
                                }
                                sb.append(simpleName);
                                sb.append(',');
                                sb.append(strLIZ);
                                C0XNL.LIZJ.LIZ(sb.toString());
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.b.a.li.int.com4.new18.OGCFixedInputDialog$findViewByIds$8", "com_bytedance_android_livesdk_interactivity_comment_newinput_OGCFixedInputDialog$findViewByIds$8_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                        }
                    }
                });
            }
        }
        loadSkin();
        initQuickComment();
    }

    @JvmStatic
    public static final OGCFixedInputDialog newInstance(C1575450qzU attrs, CommentFlowContext commentFlowContext) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(attrs, "attrs");
        OGCFixedInputDialog oGCFixedInputDialog = new OGCFixedInputDialog();
        oGCFixedInputDialog.setInputAttrs(attrs);
        oGCFixedInputDialog.setCommentFlowContext(commentFlowContext);
        return oGCFixedInputDialog;
    }
}
