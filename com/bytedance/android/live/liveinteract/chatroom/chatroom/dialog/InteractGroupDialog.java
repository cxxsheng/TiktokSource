package com.bytedance.android.live.liveinteract.chatroom.chatroom.dialog;

import X.C0B5J;
import X.C0C7H;
import X.C0XNL;
import X.C1621630sBy;
import X.C286290B3w;
import X.C309360Bxj;
import X.InterfaceC1162204Zt;
import Y.AConsumerS94S0100000_6;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.core.utils.ImageLoader;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IMiddlewareHostSocial;
import com.bytedance.android.livesdk.chatroom.interact.model.LinkMicPlayMode;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.widget.CommonBottomDialog;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.AFLambdaS358S0000000_6;
import kotlin.jvm.internal.ALambdaS890S0100000_6;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class InteractGroupDialog extends CommonBottomDialog {
    public static final String ANCHOR_BG_URL = "https://p6.douyinpic.com/aweme-client-static-resource/ttlive_bg_anchor_group.png~tplv-obj.image";
    public static final C0B5J Companion = new Object() { // from class: X.0B5J
    };
    public static final String EVENT_NAME = "livesdk_group_chat_invite_toast";
    public static final String INVITE_CREATE = "create";
    public static final String INVITE_JOIN = "join";
    public static final String ON_CLICK = "click";
    public static final String ON_SHOW = "show";
    public final String mBodyText;
    public final String mConversationID;
    public final String mConversationShortID;
    public final Context mCtx;
    public final CompositeDisposable mDisposable;
    public final String mHeaderText;
    public final List<IImageModel> mImageModels;
    public final boolean mIsAnchor;

    @Override // com.bytedance.android.livesdk.widget.CommonBottomDialog
    public int getLayoutId() {
        return R.layout.__res_0x7f0d3988;
    }

    @Override // com.bytedance.android.livesdk.widget.CommonBottomDialog, com.bytedance.android.livesdk.widget.LiveBottomSheetDialog, android.app.Dialog, android.view.Window.Callback
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.mDisposable.dispose();
    }

    @Override // com.bytedance.android.livesdk.widget.CommonBottomDialog, com.bytedance.android.livesdk.widget.LiveBottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        IImageModel iImageModel;
        IImageModel iImageModel2;
        super.onCreate(bundle);
        setCanceledOnTouchOutside(true);
        setCancelable(true);
        ((TextView) findViewById(R.id._0lj_res_0x7f0aad37)).setText(this.mHeaderText);
        ((TextView) findViewById(R.id._0lg_res_0x7f0aad34)).setText(this.mBodyText);
        InterfaceC1162204Zt<IRoom> room = C309360Bxj.LJIIJ().getRoom();
        final IRoom value = null;
        if (room != null) {
            value = room.getValue();
        }
        final int currentScene = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getCurrentScene();
        if (this.mIsAnchor) {
            UtilityKotlinExtentionsKt.LJJIFFI(findViewById(R.id.alp), true);
            IImageModel iImageModelGenBy = IImageModel.CC.genBy("https://p6.douyinpic.com/aweme-client-static-resource/ttlive_bg_anchor_group.png~tplv-obj.image");
            TransmitHandler transmitHandler = ImageLoader.LIZ;
            new C286290B3w(iImageModelGenBy).LIZ((HSImageView) findViewById(R.id.alp));
            makeLog("create", "show");
            UtilityKotlinExtentionsKt.LJJIFFI(findViewById(R.id.alo), false);
            UtilityKotlinExtentionsKt.LJJIFFI(findViewById(R.id.kag), false);
            ((TextView) findViewById(R.id.b_0)).setText(C1621630sBy.LJJIII(R.string.__res_0x7f11a2be));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.b_0), new View.OnClickListener() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.dialog.InteractGroupDialog.onCreate.1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ViewEventTracker.onViewClick(view);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view);
                    } else {
                        OperateMonitor.onClick(view, AnonymousClass1.class.getName());
                        LIZ(this, view);
                    }
                }

                public static void LIZ(AnonymousClass1 anonymousClass1, View view) {
                    String simpleName;
                    String ownerUserIdString;
                    IRoom iRoom = value;
                    if (iRoom != null && (ownerUserIdString = iRoom.getOwnerUserIdString()) != null) {
                        InteractGroupDialog interactGroupDialog = this;
                        int i = currentScene;
                        IMiddlewareHostSocial iMiddlewareHostSocial = (IMiddlewareHostSocial) ServiceManager.getService(IMiddlewareHostSocial.class);
                        if (iMiddlewareHostSocial != null) {
                            IMiddlewareHostSocial.CC.createCommonGroup$default(iMiddlewareHostSocial, interactGroupDialog.mCtx, ownerUserIdString, i, null, AFLambdaS358S0000000_6.get$arr$(37), 8, null);
                        }
                    }
                    this.makeLog("create", "click");
                    this.dismiss();
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(anonymousClass1.toString());
                            sb.append(',');
                            if (view == null) {
                                simpleName = null;
                            } else {
                                simpleName = view.getClass().getSimpleName();
                            }
                            sb.append(simpleName);
                            sb.append(',');
                            sb.append(strLIZ);
                            C0XNL.LIZJ.LIZ(sb.toString());
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.l.liv1.ch.ch.di.InteractGroupDialog$onCreate$1", "com_bytedance_android_live_liveinteract_chatroom_chatroom_dialog_InteractGroupDialog$onCreate$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
        } else {
            makeLog("join", "show");
            HSImageView hSImageView = (HSImageView) findViewById(R.id.alo);
            UtilityKotlinExtentionsKt.LJJIFFI(hSImageView, true);
            List<IImageModel> list = this.mImageModels;
            if (list != null && (iImageModel2 = list.get(0)) != null) {
                ImageLoader.LJFF(hSImageView, iImageModel2);
            }
            HSImageView hSImageView2 = (HSImageView) findViewById(R.id.kag);
            UtilityKotlinExtentionsKt.LJJIFFI(hSImageView2, true);
            List<IImageModel> list2 = this.mImageModels;
            if (list2 != null && (iImageModel = list2.get(1)) != null) {
                ImageLoader.LJFF(hSImageView2, iImageModel);
            }
            UtilityKotlinExtentionsKt.LJJIFFI(findViewById(R.id.alp), false);
            ((TextView) findViewById(R.id.b_0)).setText(C1621630sBy.LJJIII(R.string.__res_0x7f11a2c5));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.b_0), new View.OnClickListener() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.dialog.InteractGroupDialog.onCreate.4
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ViewEventTracker.onViewClick(view);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view);
                    } else {
                        OperateMonitor.onClick(view, AnonymousClass4.class.getName());
                        LIZ(this, view);
                    }
                }

                public static void LIZ(AnonymousClass4 anonymousClass4, View view) {
                    String simpleName;
                    String ownerUserIdString;
                    anonymousClass4.getClass();
                    String currentUserIdStr = ((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().getCurrentUserIdStr();
                    IRoom iRoom = value;
                    if (iRoom != null && (ownerUserIdString = iRoom.getOwnerUserIdString()) != null) {
                        InteractGroupDialog interactGroupDialog = this;
                        int i = currentScene;
                        IMiddlewareHostSocial iMiddlewareHostSocial = (IMiddlewareHostSocial) ServiceManager.getService(IMiddlewareHostSocial.class);
                        if (iMiddlewareHostSocial != null) {
                            Context context = interactGroupDialog.mCtx;
                            String str = interactGroupDialog.mConversationID;
                            String str2 = interactGroupDialog.mConversationShortID;
                            Intrinsics.checkNotNull(currentUserIdStr);
                            iMiddlewareHostSocial.joinCommonGroup(context, str, str2, currentUserIdStr, ownerUserIdString, i, null, (InteractGroupDialog$onCreate$4$1$1) new Function4<Integer, Integer, String, Long, Unit>() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.dialog.InteractGroupDialog$onCreate$4$1$1
                                @Override // kotlin.jvm.functions.Function4
                                public /* bridge */ /* synthetic */ Unit invoke(Integer num, Integer num2, String str3, Long l) {
                                    ToastUtil.centerToast(R.string.__res_0x7f11a2c2);
                                    return Unit.INSTANCE;
                                }
                            });
                        }
                    }
                    this.makeLog("join", "click");
                    this.dismiss();
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(anonymousClass4.toString());
                            sb.append(',');
                            if (view == null) {
                                simpleName = null;
                            } else {
                                simpleName = view.getClass().getSimpleName();
                            }
                            sb.append(simpleName);
                            sb.append(',');
                            sb.append(strLIZ);
                            C0XNL.LIZJ.LIZ(sb.toString());
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.l.liv1.ch.ch.di.InteractGroupDialog$onCreate$4", "com_bytedance_android_live_liveinteract_chatroom_chatroom_dialog_InteractGroupDialog$onCreate$4_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
        }
        this.mDisposable.add(Observable.timer(10L, TimeUnit.SECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS890S0100000_6(this, 79), 37)));
    }

    public final void makeLog(String str, String str2) {
        IRoom value;
        String str3;
        String str4;
        String str5;
        InterfaceC1162204Zt<IRoom> room = C309360Bxj.LJIIJ().getRoom();
        if (room != null && (value = room.getValue()) != null) {
            if (value.isLiveTypeAudio()) {
                str3 = "voice_live";
            } else {
                str3 = "video_live";
            }
            int currentScene = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getCurrentScene();
            if (currentScene != 9) {
                str4 = "party";
                if (currentScene != 12 && !LinkMicPlayMode.isEqualOnVoice(value)) {
                    str4 = "radio";
                }
            } else {
                str4 = "ktv";
            }
            String ownerUserIdString = value.getOwnerUserIdString();
            String strValueOf = String.valueOf(value.getId());
            if (this.mIsAnchor) {
                str5 = "anchor";
            } else if (C0C7H.LJIIJ().LJIIL()) {
                str5 = "guest";
            } else {
                str5 = "user";
            }
            MiddlewareLiveLogger.inst().sendLog("livesdk_group_chat_invite_toast", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("live_type", str3), TuplesKt.to("function_type", str4), TuplesKt.to("anchor_id", ownerUserIdString), TuplesKt.to("room_id", strValueOf), TuplesKt.to("user_type", str5), TuplesKt.to("invite_type", str), TuplesKt.to("action_type", str2)), new Object[0]);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public InteractGroupDialog(Context mCtx, boolean z, String mHeaderText, String mBodyText, List<? extends IImageModel> list, String mConversationID, String mConversationShortID) {
        super(mCtx);
        Intrinsics.checkNotNullParameter(mCtx, "mCtx");
        Intrinsics.checkNotNullParameter(mHeaderText, "mHeaderText");
        Intrinsics.checkNotNullParameter(mBodyText, "mBodyText");
        Intrinsics.checkNotNullParameter(mConversationID, "mConversationID");
        Intrinsics.checkNotNullParameter(mConversationShortID, "mConversationShortID");
        this.mCtx = mCtx;
        this.mIsAnchor = z;
        this.mHeaderText = mHeaderText;
        this.mBodyText = mBodyText;
        this.mImageModels = list;
        this.mConversationID = mConversationID;
        this.mConversationShortID = mConversationShortID;
        this.mDisposable = new CompositeDisposable();
    }
}
