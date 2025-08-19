package com.bytedance.android.live.broadcast.widget;

import X.AnonymousClass0671;
import X.C06RT;
import X.C078W;
import X.C07S3;
import X.C07S6;
import X.C07S8;
import X.C07SB;
import X.C1586890rHw;
import X.C1596210rWy;
import X.C1596240rX1;
import X.C1596260rX3;
import X.C1596330rXA;
import X.C1596420rXJ;
import X.C1621630sBy;
import X.C1633706Lc;
import X.C1673506aA;
import X.C1807906vq;
import X.C1808006vr;
import X.C18567078w;
import X.C1887107Ko;
import X.InterfaceC1596500rXR;
import Y.AConsumerS91S0100000_3;
import Y.ADListenerS697S0100000_3;
import android.app.Dialog;
import android.content.Context;
import android.net.Uri;
import android.text.SpannableString;
import android.util.DisplayMetrics;
import android.view.View;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.annie.api.AnnieHelper;
import com.bytedance.android.annie.api.container.HybridDialog;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.message.ITextPieceImage;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.broadcast.widget.AnchorFansGroupManagerWidget;
import com.bytedance.android.live.browser.IBaseBrowserService;
import com.bytedance.android.live.browser.IBrowserService;
import com.bytedance.android.live.browser.webview.fragment.BaseWebDialogFragment;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget;
import com.bytedance.android.live.core.utils.UriUtils;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.widget.BaseDialogFragment;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livehostapi.platform.IMiddlewareHostAction;
import com.bytedance.android.livesdk.HostAppMonitorService;
import com.bytedance.android.livesdk.chatroom.event.AnchorFansGroupPopEvent;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ExtendedToolbarButton;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.IToolbarManager$IToolbarBehavior$CC;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.bytedance.android.livesdk.interactivity.service.textrender.data.RenderPiece;
import com.bytedance.android.livesdk.message.model.FansGroupGuideMessage;
import com.bytedance.android.livesdk.reddot.RedDot;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.schema.interfaces.IBaseLiveActionHandler;
import com.bytedance.android.livesdk.schema.interfaces.ILiveActionHandler;
import com.bytedance.android.livesdk.utils.AnchorFansGroupUtil;
import com.bytedance.android.livesdk.utils.SettingKeyUtils;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.message.Text;
import com.bytedance.android.livesdkapi.util.InfraKotlinExtsKt;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import defpackage.v2;
import io.reactivex.disposables.Disposable;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS355S0000000_3;
import kotlin.jvm.internal.ALambdaS834S0100000_3;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class AnchorFansGroupManagerWidget extends LiveRecyclableWidget implements OnMessageListener {
    public Room a;
    public IMessageManager b;
    public BaseWebDialogFragment c;
    public HybridDialog d;
    public Disposable e;
    public DialogFragment f;
    public String g;
    public boolean h;
    public final Lazy i = InfraKotlinExtsKt.mainThreadLazy(new ALambdaS834S0100000_3(this, 11));
    public final C1807906vq j = new IMiddlewareHostAction.IMFansGroupManagerCallback() { // from class: X.06vq
        @Override // com.bytedance.android.livehostapi.platform.IMiddlewareHostAction.IMFansGroupManagerCallback
        public final void onBackPressed(Object obj) {
            if (!SettingKeyUtils.LIZIZ()) {
                BaseWebDialogFragment baseWebDialogFragment = this.LIZ.c;
                if (baseWebDialogFragment != null) {
                    baseWebDialogFragment.dismiss();
                    return;
                }
                return;
            }
            HybridDialog hybridDialog = this.LIZ.d;
            if (hybridDialog == null) {
                return;
            }
            hybridDialog.dismiss();
        }
    };
    public final C07S6 k = new IMiddlewareHostAction.IMFansGroupManagerClickCallback() { // from class: X.07S6
        @Override // com.bytedance.android.livehostapi.platform.IMiddlewareHostAction.IMFansGroupManagerClickCallback
        public final void onLeftTitleClick(Object obj) {
            AnchorFansGroupManagerWidget anchorFansGroupManagerWidget = this.LIZ;
            String str = anchorFansGroupManagerWidget.g;
            if (str != null) {
                ((IBaseLiveActionHandler) ServiceManager.LJIIJ(ILiveActionHandler.class)).handle(anchorFansGroupManagerWidget.getContext(), str);
            }
        }
    };

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onInit(Object[] objArr) {
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onUnload() {
        C1633706Lc.LIZLLL(this);
        IMessageManager iMessageManager = this.b;
        if (iMessageManager != null) {
            iMessageManager.removeMessageListener(MessageType.FANS_GROUP_GUIDE_MESSAGE.getIntType(), this);
        }
        Disposable disposable = this.e;
        if (disposable != null) {
            disposable.dispose();
        }
        this.e = null;
        AnchorFansGroupUtil.IMManagePageState iMManagePageState = AnchorFansGroupUtil.LIZ;
        AnchorFansGroupUtil.LIZ = AnchorFansGroupUtil.IMManagePageState.STATE_UNKNOWN;
        this.h = false;
        Lazy<HostAppMonitorService> lazy = HostAppMonitorService.LIZLLL;
        C1887107Ko.LIZ().LIZIZ((C18567078w) this.i.getValue());
    }

    public final Map<String, String> Ig(int i) {
        String string;
        String str;
        String ownerUserIdString;
        Pair[] pairArr = new Pair[3];
        Room room = this.a;
        String str2 = "0";
        if (room == null || (string = Long.valueOf(room.getId()).toString()) == null) {
            string = "0";
        }
        pairArr[0] = TuplesKt.to("room_id", string);
        Room room2 = this.a;
        if (room2 != null && (ownerUserIdString = room2.getOwnerUserIdString()) != null) {
            str2 = ownerUserIdString;
        }
        pairArr[1] = TuplesKt.to("anchor_id", str2);
        if (i == 4) {
            str = "look";
        } else {
            str = "open";
        }
        pairArr[2] = TuplesKt.to("message_name", str);
        return MapsKt__MapsKt.mutableMapOf(pairArr);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onLoad(Object[] objArr) {
        IMessageManager iMessageManager;
        C1633706Lc.LIZJ(this);
        DataCenter dataCenter = this.dataCenter;
        Room room = null;
        if (dataCenter != null) {
            iMessageManager = (IMessageManager) dataCenter.get("data_message_manager", (String) null);
        } else {
            iMessageManager = null;
        }
        this.b = iMessageManager;
        if (iMessageManager != null) {
            iMessageManager.addMessageListener(MessageType.FANS_GROUP_GUIDE_MESSAGE.getIntType(), this);
        }
        DataCenter dataCenter2 = this.dataCenter;
        if (dataCenter2 != null) {
            room = (Room) dataCenter2.get("data_room", (String) null);
        }
        this.a = room;
        if (AnchorFansGroupUtil.LIZ()) {
            C06RT c06rtLIZJ = C1673506aA.LIZJ();
            ExtendedToolbarButton extendedToolbarButtonExtended = ToolbarButton.FAN_GROUP_MANAGE.extended();
            Intrinsics.checkNotNullExpressionValue(extendedToolbarButtonExtended, "extended(...)");
            c06rtLIZJ.LIZIZ(extendedToolbarButtonExtended, new C078W() { // from class: X.06Pt
                @Override // X.C078W
                public final /* synthetic */ void Fq(C1888507Lc c1888507Lc) {
                    IToolbarManager$IToolbarBehavior$CC.$default$onShow(c1888507Lc, this);
                }

                @Override // X.C078W
                public final /* synthetic */ void KC(C1888507Lc c1888507Lc) {
                    IToolbarManager$IToolbarBehavior$CC.$default$onBehaviorUpdate(c1888507Lc, this);
                }

                @Override // X.C078W
                public final /* synthetic */ void LLLLLLIL(View view, DataCenter dataCenter3) {
                    IToolbarManager$IToolbarBehavior$CC.$default$onLoad(this, view, dataCenter3);
                }

                @Override // X.C078W
                public final /* synthetic */ void j0(View view, DataCenter dataCenter3) {
                    IToolbarManager$IToolbarBehavior$CC.$default$onUnload(this, view, dataCenter3);
                }

                @Override // X.C078W
                public final /* synthetic */ void onDialogClose() {
                    IToolbarManager$IToolbarBehavior$CC.$default$onDialogClose(this);
                }

                @Override // X.C078W
                public final /* synthetic */ void onHide(boolean z) {
                    IToolbarManager$IToolbarBehavior$CC.$default$onHide(this, z);
                }

                @Override // X.C078W
                public final /* synthetic */ RedDot q() {
                    return IToolbarManager$IToolbarBehavior$CC.$default$configRedDot(this);
                }

                @Override // X.C078W
                public final /* synthetic */ void qd(AbstractC1128204Mr abstractC1128204Mr) {
                    IToolbarManager$IToolbarBehavior$CC.$default$onCommand(this, abstractC1128204Mr);
                }

                @Override // X.C078W
                public final /* synthetic */ void ry(ToolbarButton toolbarButton) {
                    IToolbarManager$IToolbarBehavior$CC.$default$setCurToolbarButton(this, toolbarButton);
                }

                @Override // X.C078W
                public final /* synthetic */ void setAlpha(float f) {
                    IToolbarManager$IToolbarBehavior$CC.$default$setAlpha(this, f);
                }

                @Override // X.C078W
                public final /* synthetic */ boolean showRedDot() {
                    return IToolbarManager$IToolbarBehavior$CC.$default$showRedDot(this);
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view);
                    } else {
                        OperateMonitor.onClick(view, C1645806Pt.class.getName());
                        LIZ(this, view);
                    }
                }

                public static void LIZ(C1645806Pt c1645806Pt, View v) {
                    c1645806Pt.getClass();
                    Intrinsics.checkNotNullParameter(v, "v");
                    C2359291HGy.LIZLLL().sendLog("livesdk_anchor_group_manage_button_click", new HashMap(), Room.class, C274780Aj3.class);
                    AnchorFansGroupManagerWidget anchorFansGroupManagerWidget = c1645806Pt.a;
                    anchorFansGroupManagerWidget.getClass();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("show im fans group manage page, needRedstore=");
                    sb.append(anchorFansGroupManagerWidget.h);
                    ALogger.i("AnchorFansGroupManagerWidget", StringBuilderCache.release(sb));
                    UtilityKotlinExtentionsKt.LJJI(new ALambdaS834S0100000_3(anchorFansGroupManagerWidget, 12)).invoke();
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            C0XNL.LIZJ.LIZ(System.currentTimeMillis() + ",2," + c1645806Pt.toString() + ',' + v.getClass().getSimpleName() + ',' + v2.LIZ());
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.l.bro.w.AnchorFansGroupManagerWidget$ToolbarAnchorFanGroupManageBehavior", "com_bytedance_android_live_broadcast_widget_AnchorFansGroupManagerWidget$ToolbarAnchorFanGroupManageBehavior_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
        } else {
            C06RT c06rtLIZJ2 = C1673506aA.LIZJ();
            ExtendedToolbarButton extendedToolbarButtonExtended2 = ToolbarButton.FNA_GROUP.extended();
            Intrinsics.checkNotNullExpressionValue(extendedToolbarButtonExtended2, "extended(...)");
            c06rtLIZJ2.LIZIZ(extendedToolbarButtonExtended2, new C078W() { // from class: X.06vp
                @Override // X.C078W
                public final /* synthetic */ void Fq(C1888507Lc c1888507Lc) {
                    IToolbarManager$IToolbarBehavior$CC.$default$onShow(c1888507Lc, this);
                }

                @Override // X.C078W
                public final /* synthetic */ void KC(C1888507Lc c1888507Lc) {
                    IToolbarManager$IToolbarBehavior$CC.$default$onBehaviorUpdate(c1888507Lc, this);
                }

                @Override // X.C078W
                public final /* synthetic */ void LLLLLLIL(View view, DataCenter dataCenter3) {
                    IToolbarManager$IToolbarBehavior$CC.$default$onLoad(this, view, dataCenter3);
                }

                @Override // X.C078W
                public final /* synthetic */ void j0(View view, DataCenter dataCenter3) {
                    IToolbarManager$IToolbarBehavior$CC.$default$onUnload(this, view, dataCenter3);
                }

                @Override // X.C078W
                public final /* synthetic */ void onDialogClose() {
                    IToolbarManager$IToolbarBehavior$CC.$default$onDialogClose(this);
                }

                @Override // X.C078W
                public final /* synthetic */ void onHide(boolean z) {
                    IToolbarManager$IToolbarBehavior$CC.$default$onHide(this, z);
                }

                @Override // X.C078W
                public final /* synthetic */ RedDot q() {
                    return IToolbarManager$IToolbarBehavior$CC.$default$configRedDot(this);
                }

                @Override // X.C078W
                public final /* synthetic */ void qd(AbstractC1128204Mr abstractC1128204Mr) {
                    IToolbarManager$IToolbarBehavior$CC.$default$onCommand(this, abstractC1128204Mr);
                }

                @Override // X.C078W
                public final /* synthetic */ void ry(ToolbarButton toolbarButton) {
                    IToolbarManager$IToolbarBehavior$CC.$default$setCurToolbarButton(this, toolbarButton);
                }

                @Override // X.C078W
                public final /* synthetic */ void setAlpha(float f) {
                    IToolbarManager$IToolbarBehavior$CC.$default$setAlpha(this, f);
                }

                @Override // X.C078W
                public final /* synthetic */ boolean showRedDot() {
                    return IToolbarManager$IToolbarBehavior$CC.$default$showRedDot(this);
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view);
                    } else {
                        OperateMonitor.onClick(view, C1807806vp.class.getName());
                        LIZ(this, view);
                    }
                }

                public static void LIZ(C1807806vp c1807806vp, View v) {
                    String secUid;
                    String secUid2;
                    Dialog dialog;
                    c1807806vp.getClass();
                    Intrinsics.checkNotNullParameter(v, "v");
                    C2359291HGy.LIZLLL().sendLog("anchor_fan_group_button_click", new HashMap(), Room.class, C274780Aj3.class);
                    AnchorFansGroupManagerWidget anchorFansGroupManagerWidget = c1807806vp.a;
                    Room room2 = anchorFansGroupManagerWidget.a;
                    if (room2 != null) {
                        Uri uri = Uri.parse(C1808006vr.LIZ.getValue());
                        Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
                        Uri.Builder builderAppendQueryParameter = Uri.parse(uri.getQueryParameter("url")).buildUpon().appendQueryParameter("room_id", String.valueOf(room2.getId())).appendQueryParameter("anchor_id", room2.getOwnerUserIdString()).appendQueryParameter("user_id", room2.getOwnerUserIdString());
                        User owner = room2.getOwner();
                        if (owner != null) {
                            secUid = owner.getSecUid();
                        } else {
                            secUid = null;
                        }
                        Uri.Builder builderAppendQueryParameter2 = builderAppendQueryParameter.appendQueryParameter("sec_user_id", String.valueOf(secUid));
                        User owner2 = room2.getOwner();
                        if (owner2 != null) {
                            secUid2 = owner2.getSecUid();
                        } else {
                            secUid2 = null;
                        }
                        String string = builderAppendQueryParameter2.appendQueryParameter("sec_anchor_id", String.valueOf(secUid2)).appendQueryParameter("enter_from", "management_panel").toString();
                        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                        String queryParameter = uri.getQueryParameter("fallback_url");
                        DisplayMetrics displayMetrics = anchorFansGroupManagerWidget.context.getResources().getDisplayMetrics();
                        int i = (int) (displayMetrics.widthPixels / displayMetrics.density);
                        int iOptInteger = UriUtils.optInteger(uri, "height", (int) ((displayMetrics.heightPixels / r1) * 0.78d));
                        if (!SettingKeyUtils.LIZIZ()) {
                            BaseWebDialogFragment baseWebDialogFragment = anchorFansGroupManagerWidget.c;
                            if (baseWebDialogFragment != null && baseWebDialogFragment.isShowing()) {
                                baseWebDialogFragment.dismissAllowingStateLoss();
                            }
                            anchorFansGroupManagerWidget.c = ((IBrowserService) ServiceManager.LJIIJ(IBrowserService.class)).buildLynxDialog(string, queryParameter, null).setWidth(i).setHeight(iOptInteger).setShowDim(false).setLandScapeCustomHeight(false).setGravity(80).build();
                            C07F3.LIZLLL().LIZ();
                            BaseDialogFragment.show(C1295704vQ.LIZIZ(anchorFansGroupManagerWidget.context), anchorFansGroupManagerWidget.c);
                            BaseWebDialogFragment baseWebDialogFragment2 = anchorFansGroupManagerWidget.c;
                            Intrinsics.checkNotNull(baseWebDialogFragment2, "null cannot be cast to non-null type com.bytedance.android.live.browser.webview.fragment.BaseWebDialogFragment");
                            baseWebDialogFragment2.setOnDismissListener(new ADListenerS697S0100000_3(anchorFansGroupManagerWidget, 0));
                        } else {
                            HybridDialog hybridDialog = anchorFansGroupManagerWidget.d;
                            if (hybridDialog != null && (dialog = hybridDialog.getDialog()) != null && dialog.isShowing()) {
                                hybridDialog.dismissAllowingStateLoss();
                            }
                            String renderUrlByH5Service = ((IBaseBrowserService) ServiceManager.LJIIJ(IBrowserService.class)).getRenderUrlByH5Service(string);
                            IBaseBrowserService iBaseBrowserService = (IBaseBrowserService) ServiceManager.LJIIJ(IBrowserService.class);
                            Context context = anchorFansGroupManagerWidget.context;
                            Intrinsics.checkNotNullExpressionValue(context, "context");
                            Uri uriBuild = AnnieHelper.createLynxSchemeBuilderByUrl(renderUrlByH5Service).appendQueryParameter("type", "popup").appendQueryParameter("width", String.valueOf(i)).appendQueryParameter("height", String.valueOf(iOptInteger)).appendQueryParameter("show_dim", "0").appendQueryParameter("landscape_custom_height", "0").appendQueryParameter("gravity", "bottom").appendQueryParameter("fallback_url", queryParameter).build();
                            Intrinsics.checkNotNullExpressionValue(uriBuild, "build(...)");
                            HybridDialog hybridDialogShowHybridDialogWithListener = iBaseBrowserService.showHybridDialogWithListener(context, uriBuild, null, new ADListenerS697S0100000_3(anchorFansGroupManagerWidget, 1));
                            anchorFansGroupManagerWidget.d = hybridDialogShowHybridDialogWithListener;
                            if (hybridDialogShowHybridDialogWithListener != null) {
                                C07F3.LIZLLL().LIZ();
                            }
                        }
                    }
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            C0XNL.LIZJ.LIZ(System.currentTimeMillis() + ",2," + c1807806vp.toString() + ',' + v.getClass().getSimpleName() + ',' + v2.LIZ());
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.l.bro.w.AnchorFansGroupManagerWidget$ToolbarAnchorFanGroupBehavior", "com_bytedance_android_live_broadcast_widget_AnchorFansGroupManagerWidget$ToolbarAnchorFanGroupBehavior_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
        }
        this.e = RxBus.LIZJ().LIZIZ(C07S3.class).subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(this, 28), 19), new AConsumerS91S0100000_3((Function1) AFLambdaS355S0000000_3.get$arr$(18), 19));
        Lazy<HostAppMonitorService> lazy = HostAppMonitorService.LIZLLL;
        C1887107Ko.LIZ().LIZ((C18567078w) this.i.getValue());
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
    public final void onMessage(IMessage iMessage) {
        final String value;
        C07S8 c07s8;
        DataCenter dataCenter;
        if (iMessage != null && (iMessage instanceof FansGroupGuideMessage)) {
            final FansGroupGuideMessage fansGroupGuideMessage = (FansGroupGuideMessage) iMessage;
            int i = fansGroupGuideMessage.guideType;
            if (i != 4 && i != 5) {
                return;
            }
            String str = fansGroupGuideMessage.schemeUrl;
            if ((str == null || str.length() == 0) && fansGroupGuideMessage.guideType == 5) {
                value = C1808006vr.LIZ.getValue();
            } else {
                value = fansGroupGuideMessage.schemeUrl;
            }
            AnonymousClass0671.LIZ.getClass();
            C1596210rWy c1596210rWy = C1596210rWy.LIZIZ;
            Text richText = fansGroupGuideMessage.richText;
            Intrinsics.checkNotNullExpressionValue(richText, "richText");
            C1586890rHw c1586890rHwLIZIZ = C1596210rWy.LIZIZ(richText, null);
            Iterator<T> it = c1586890rHwLIZIZ.LIZ.iterator();
            while (it.hasNext()) {
                ITextPieceImage imageValue = ((RenderPiece) it.next()).getImageValue();
                if (imageValue != null) {
                    imageValue.setWidth(C1621630sBy.LIZJ(8.0f));
                    imageValue.setHeight(C1621630sBy.LIZJ(11.0f));
                }
            }
            AnonymousClass0671.LIZ.getClass();
            C1596210rWy c1596210rWy2 = C1596210rWy.LIZIZ;
            InterfaceC1596500rXR interfaceC1596500rXR = new InterfaceC1596500rXR() { // from class: X.07S4
                @Override // X.InterfaceC1596500rXR
                public final void LIZ(IImageModel iImageModel) {
                }

                @Override // X.InterfaceC1596500rXR
                public final void LIZIZ(SpannableString updated) {
                    Intrinsics.checkNotNullParameter(updated, "updated");
                    AnchorFansGroupManagerWidget anchorFansGroupManagerWidget = this.LIZ;
                    DataCenter dataCenter2 = anchorFansGroupManagerWidget.dataCenter;
                    if (dataCenter2 != null) {
                        dataCenter2.lambda$put$1("cmd_anchor_fans_group_tip", new AnchorFansGroupPopEvent(updated, value, anchorFansGroupManagerWidget.Ig(fansGroupGuideMessage.guideType)));
                    }
                }
            };
            C1596420rXJ c1596420rXJLIZ = C1596210rWy.LIZ(c1586890rHwLIZIZ, null, false);
            if (!c1596420rXJLIZ.LIZIZ.isEmpty()) {
                C1596240rX1 c1596240rX1 = new C1596240rX1(c1596420rXJLIZ, interfaceC1596500rXR, null);
                C07SB c07sb = C1596210rWy.LJ;
                List<C1596330rXA> asyncInfo = c1596420rXJLIZ.LIZIZ;
                c07sb.getClass();
                Intrinsics.checkNotNullParameter(asyncInfo, "asyncInfo");
                new C1596260rX3(asyncInfo).LIZ(c1596240rX1);
                c07s8 = new C07S8(c1596420rXJLIZ.LIZ, 1);
            } else {
                c07s8 = new C07S8(c1596420rXJLIZ.LIZ, 0);
            }
            if (c07s8.LIZIZ != 0 || (dataCenter = this.dataCenter) == null) {
                return;
            }
            dataCenter.lambda$put$1("cmd_anchor_fans_group_tip", new AnchorFansGroupPopEvent(c07s8.LIZ, value, Ig(fansGroupGuideMessage.guideType)));
        }
    }

    public final void Jg(String str, String str2, String str3, WeakReference<Context> weakReference) {
        FragmentManager supportFragmentManager;
        DialogFragment dialogFragment;
        Context context = weakReference.get();
        if (context == null) {
            context = this.context;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("startGroupManagerFragment conversationId : ");
        sb.append(str);
        sb.append(", enterFrom: ");
        sb.append(str2);
        sb.append(" , context: ");
        sb.append(this.context);
        ALogger.e("AnchorFansGroupManagerWidget", StringBuilderCache.release(sb));
        if (context != null && (context instanceof FragmentActivity)) {
            this.g = str3;
            this.f = ((IMiddlewareHostAction) ServiceManager.LJIIJ(IHostAction.class)).startGroupManagerFragment(str, str2, this.j, this.k);
            FragmentActivity fragmentActivity = (FragmentActivity) context;
            if (fragmentActivity != null && (supportFragmentManager = fragmentActivity.getSupportFragmentManager()) != null && (!supportFragmentManager.isStateSaved()) && (dialogFragment = this.f) != null) {
                dialogFragment.show(supportFragmentManager, AnchorFansGroupManagerWidget.class.getCanonicalName());
            }
        }
    }
}
