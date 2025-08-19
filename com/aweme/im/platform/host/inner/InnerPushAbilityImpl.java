package com.aweme.im.platform.host.inner;

import X.C1233930i6e;
import X.C158B;
import X.C1743890vNA;
import X.C1836680xmp;
import X.C1848030y58;
import X.C1848050y5A;
import X.C1848140y5J;
import X.C1867440yaR;
import X.C2246031Coo;
import X.C2246051Coq;
import X.C2246251CpA;
import X.C2246341CpJ;
import X.C853210XSi;
import X.CallableC2246061Cor;
import X.CallableC2246071Cos;
import X.InterfaceC1754340ve1;
import X.InterfaceC1754360ve3;
import android.content.Context;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import bolts.Task;
import com.bd.im.model.IIMContact;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.IMError;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.model.ReceiveMsgExtra;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.familiar.service.FamiliarTabService;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.homepage.touch.IMsgReachService;
import com.ss.android.ugc.aweme.homepage.touch.IMsgReachSideBarEntranceService;
import com.ss.android.ugc.aweme.homepage.touch.ab.MsgReachLeftSideBarAB;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.sdk.abtest.ABSplitImToInteractiveExp;
import com.ss.android.ugc.aweme.im.sdk.notification.legacy.ImInnerPushInitHelper;
import com.ss.android.ugc.aweme.im.sdk.notification.legacy.inputpanel.fastreply.ImFastReplyFragment;
import com.ss.android.ugc.aweme.im.sdk.notification.legacy.inputpanel.fastreply.MomentNotesFastReplyAdapter;
import com.ss.android.ugc.aweme.im.sdk.notification.legacy.opt.ImInnerPushManager;
import com.ss.android.ugc.aweme.im.sdk.notification.legacy.opt.InnerPushManagerWrapper;
import com.ss.android.ugc.aweme.im.sdk.notification.legacy.opt.pushProcessor.ImInnerPushCacheMsgProcessor;
import com.ss.android.ugc.aweme.im.sdk.notification.legacy.opt.shoottogether.STFinishNoticeHelper;
import com.ss.android.ugc.aweme.im.sdk.notification.reform.NotificationManager;
import com.ss.android.ugc.aweme.im.sdk.notification.vibrate.VibrateManager;
import com.ss.android.ugc.aweme.im.sdk.providedservices.ExternalIMServiceImpl;
import com.ss.android.ugc.aweme.im.service.IIMService;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.NoticePushMessage;
import com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.innerpush.api.IInnerPushPortingService;
import com.ss.android.ugc.aweme.innerpush.api.IInnerPushService;
import com.ss.android.ugc.aweme.innerpush.api.ab.InnerPushIMRefactorOpt;
import com.ss.android.ugc.aweme.innerpush.api.callback.OnInnerPushStateChangeListener;
import com.ss.android.ugc.aweme.innerpush.services.InnerPushPortingService;
import com.ss.android.ugc.aweme.innerpush.services.InnerPushService;
import com.ss.android.ugc.aweme.notice.NoticeCountServiceImpl;
import com.ss.android.ugc.aweme.notice.api.ISideBarNoticeService;
import com.ss.android.ugc.aweme.notice.api.NoticeManager;
import com.ss.android.ugc.aweme.notification.sidebar.SideBarNoticeServiceImpl;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.awemepushapi.IPushApi;
import com.ss.android.ugc.awemepushapi.IPushPermissionRequestCallback;
import com.ss.android.ugc.awemepushlib.interaction.PushService;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS879S0100000_48;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class InnerPushAbilityImpl implements InterfaceC1754340ve1 {
    public static final InnerPushAbilityImpl LIZ = new InnerPushAbilityImpl();
    public static final C1233930i6e<OnInnerPushStateChangeListener> LIZIZ = new C1233930i6e<>();

    @Override // X.InterfaceC1754340ve1
    public final void LJIIL() {
    }

    @Override // X.InterfaceC1754340ve1
    public final void LJJI() {
        ImInnerPushInitHelper.LIZ();
    }

    @Override // X.InterfaceC1754340ve1
    public final boolean LIZIZ() {
        return C2246051Coq.LIZ.LIZIZ();
    }

    @Override // X.InterfaceC1754340ve1
    public final boolean LJII() {
        return NotificationManager.LIZLLL(true);
    }

    @Override // X.InterfaceC1754340ve1
    public final void LJFF() {
        IMProxy.get().getInnerPushService().LJFF();
    }

    @Override // X.InterfaceC1754340ve1
    public final void removeAllInnerPushByForce() {
        InnerPushService.createIInnerPushServicebyMonsterPlugin(false).removeAllInnerPushByForce();
    }

    @Override // X.InterfaceC1754340ve1
    public final void LJIILIIL() {
        C2246051Coq.LIZ.getClass();
        InnerPushManagerWrapper.LIZ();
        STFinishNoticeHelper.a.getClass();
        STFinishNoticeHelper.e.hideShowingInnerPush();
    }

    @Override // X.InterfaceC1754340ve1
    public final C158B LJIJI() {
        IIMService iIMServiceCreateIIMServicebyMonsterPlugin = ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false);
        if (iIMServiceCreateIIMServicebyMonsterPlugin != null) {
            return iIMServiceCreateIIMServicebyMonsterPlugin.getUtilService().LIZIZ();
        }
        return new C158B() { // from class: X.159c
            @Override // X.C158B
            public final Object LIZ(C155W c155w) {
                return null;
            }
        };
    }

    @Override // X.InterfaceC1754340ve1
    public final void LJJIII() {
        IMLog2.LJIIJ(IMModuleTag.INIT, "ImInnerPush nativePullOnColdLaunch", null);
        IInnerPushPortingService iInnerPushPortingServiceCreateIInnerPushPortingServicebyMonsterPlugin = InnerPushPortingService.createIInnerPushPortingServicebyMonsterPlugin(false);
        if (iInnerPushPortingServiceCreateIInnerPushPortingServicebyMonsterPlugin != null) {
            iInnerPushPortingServiceCreateIInnerPushPortingServicebyMonsterPlugin.delayTriggerByNative();
        }
    }

    @Override // X.InterfaceC1754340ve1
    public final void LJIILJJIL() {
        if (InnerPushIMRefactorOpt.INSTANCE.enable()) {
            C2246251CpA.a.getClass();
            IMLog2.LIZ(IMModuleTag.INNER_PUSH, "clear", null);
            Task.call(CallableC2246061Cor.a, Task.UI_THREAD_EXECUTOR);
        } else {
            ImInnerPushManager.INSTANCE.clear();
        }
        STFinishNoticeHelper sTFinishNoticeHelper = STFinishNoticeHelper.a;
        sTFinishNoticeHelper.getClass();
        IMLog2.LJIIJ(IMModuleTag.INNER_PUSH, "clear", null);
        Task.call(CallableC2246071Cos.a, Task.UI_THREAD_EXECUTOR);
        EventBusWrapper.unregister(sTFinishNoticeHelper);
    }

    @Override // X.InterfaceC1754340ve1
    public final int LJIIIZ() {
        int noticeUnReadCount;
        ISideBarNoticeService iSideBarNoticeServiceLJJI;
        int iLJIJI;
        int i = 0;
        if (!ComplianceServiceProvider.teenModeService().isTeenModeON()) {
            if (C1867440yaR.LIZ()) {
                noticeUnReadCount = IMsgReachService.l1.LJIIJJI();
            } else {
                noticeUnReadCount = NoticeCountServiceImpl.LIZIZ().getNoticeUnReadCount("RedBadgeSyncHelper#getNoticeCount");
            }
            int i2 = noticeUnReadCount;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("unread count is ");
            sb.append(noticeUnReadCount);
            CrashlyticsWrapper.log(4, "RedBadgeSyncHelper", StringBuilderCache.release(sb));
            if (((Number) ABSplitImToInteractiveExp.LIZ.getValue()).intValue() == 1) {
                int iS0 = PlatformAbility.LIZIZ.getAwemeMain().s0();
                i2 += iS0;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("profile count is ");
                sb2.append(iS0);
                CrashlyticsWrapper.log(4, "RedBadgeSyncHelper", StringBuilderCache.release(sb2));
            }
            if (MsgReachLeftSideBarAB.LIZ()) {
                C853210XSi c853210XSiLIZ = IMsgReachSideBarEntranceService.LIZ.LIZ();
                if (c853210XSiLIZ != null && c853210XSiLIZ.LIZ) {
                    iLJIJI = c853210XSiLIZ.LIZIZ;
                } else {
                    iLJIJI = 0;
                }
            } else {
                Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ISideBarNoticeService.class, false);
                if (serviceFromMap != null) {
                    iSideBarNoticeServiceLJJI = (ISideBarNoticeService) serviceFromMap;
                } else {
                    iSideBarNoticeServiceLJJI = SideBarNoticeServiceImpl.LJJI();
                }
                iLJIJI = iSideBarNoticeServiceLJJI.LJIJI();
            }
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("sidebar count is ");
            sb3.append(iLJIJI);
            CrashlyticsWrapper.log(4, "RedBadgeSyncHelper", StringBuilderCache.release(sb3));
            int i3 = i2 + iLJIJI;
            if (FamiliarTabService.INSTANCE.dotService().LJIJ()) {
                int familiarNewFriendCount = NoticeManager.LIZJ().getFamiliarNewFriendCount(53);
                i3 += familiarNewFriendCount;
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("new friend count is ");
                sb4.append(familiarNewFriendCount);
                CrashlyticsWrapper.log(4, "RedBadgeSyncHelper", StringBuilderCache.release(sb4));
            }
            if (ABManager.getInstance().getBooleanValue(true, "redbadge_only_from_message_tab", 31744, false)) {
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("only message tab ");
                sb5.append(noticeUnReadCount);
                CrashlyticsWrapper.log(4, "RedBadgeSyncHelper", StringBuilderCache.release(sb5));
                i = noticeUnReadCount;
            } else {
                i = i3;
            }
        }
        CrashlyticsWrapper.log(4, "RedBadgeSyncHelper", "redbadge count is " + i);
        return i;
    }

    @Override // X.InterfaceC1754340ve1
    public final void LIZJ(boolean z) {
        C2246051Coq.LIZ.LIZJ(z);
    }

    @Override // X.InterfaceC1754340ve1
    public final void LJJII(Message message) {
        C2246031Coo.LIZIZ(0, message);
    }

    @Override // X.InterfaceC1754340ve1
    public final boolean LJI(String str) {
        return IMProxy.get().getInnerPushService().LJI(str);
    }

    @Override // X.InterfaceC1754340ve1
    public final void LIZLLL(String pushType) {
        Intrinsics.checkNotNullParameter(pushType, "pushType");
        IMProxy.get().getInnerPushService().LIZLLL(pushType);
    }

    @Override // X.InterfaceC1754340ve1
    public final void LJIIJ(final Function1<? super Boolean, Unit> function1) {
        C2246051Coq.LIZ.getClass();
        IPushApi iPushApiCreateIPushApibyMonsterPlugin = PushService.createIPushApibyMonsterPlugin(false);
        if (iPushApiCreateIPushApibyMonsterPlugin != null) {
            iPushApiCreateIPushApibyMonsterPlugin.openSystemNotificationSettings("im_inner", new IPushPermissionRequestCallback() { // from class: X.0JjX
                @Override // com.ss.android.ugc.awemepushapi.IPushPermissionRequestCallback
                public final void onPermissionDenied() {
                    Function1<Boolean, Unit> function12 = function1;
                    if (function12 != null) {
                        function12.invoke(Boolean.FALSE);
                    }
                }

                @Override // com.ss.android.ugc.awemepushapi.IPushPermissionRequestCallback
                public final void onPermissionGranted() {
                    Function1<Boolean, Unit> function12 = function1;
                    if (function12 != null) {
                        function12.invoke(Boolean.TRUE);
                    }
                }
            });
        }
    }

    @Override // X.InterfaceC1754340ve1
    public final void LJIIJJI(C1836680xmp listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        C1233930i6e<OnInnerPushStateChangeListener> c1233930i6e = LIZIZ;
        c1233930i6e.getClass();
        Object objRemove = c1233930i6e.LIZ.remove(listener);
        if (objRemove == null) {
            objRemove = null;
        }
        OnInnerPushStateChangeListener onInnerPushStateChangeListener = (OnInnerPushStateChangeListener) objRemove;
        if (onInnerPushStateChangeListener != null) {
            InnerPushService.createIInnerPushServicebyMonsterPlugin(false).unregisterOnInnerPushStateChangeListener(onInnerPushStateChangeListener);
        }
    }

    @Override // X.InterfaceC1754340ve1
    public final void LJIJJ(Object obj) {
        if (obj instanceof NoticePushMessage) {
            IMProxy.get().getInnerPushService().LJJI((NoticePushMessage) obj);
        }
    }

    @Override // X.InterfaceC1754340ve1
    public final void LJIJJLI(List<Message> listUpdate) {
        Intrinsics.checkNotNullParameter(listUpdate, "listUpdate");
        if (InnerPushIMRefactorOpt.INSTANCE.enable()) {
            C2246251CpA.a.getClass();
            C2246251CpA.c.LIZ(listUpdate);
        } else {
            ImInnerPushManager.INSTANCE.onUpdateMsg(listUpdate);
        }
    }

    @Override // X.InterfaceC1754340ve1
    public final void LJIIZILJ(C1836680xmp listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        IInnerPushService iInnerPushServiceCreateIInnerPushServicebyMonsterPlugin = InnerPushService.createIInnerPushServicebyMonsterPlugin(false);
        C1233930i6e<OnInnerPushStateChangeListener> c1233930i6e = LIZIZ;
        ALambdaS879S0100000_48 aLambdaS879S0100000_48 = new ALambdaS879S0100000_48(listener, 3);
        c1233930i6e.getClass();
        Object objInvoke = aLambdaS879S0100000_48.invoke();
        c1233930i6e.LIZ.put(listener, objInvoke);
        iInnerPushServiceCreateIInnerPushServicebyMonsterPlugin.registerOnInnerPushStateChangeListener((OnInnerPushStateChangeListener) objInvoke);
    }

    @Override // X.InterfaceC1754340ve1
    public final void LJIL(Conversation conversation) {
        if (InnerPushIMRefactorOpt.INSTANCE.enable()) {
            C2246251CpA.a.getClass();
            if (conversation != null) {
                ImInnerPushCacheMsgProcessor imInnerPushCacheMsgProcessor = C2246251CpA.c;
                if (!imInnerPushCacheMsgProcessor.LIZIZ.isEmpty()) {
                    Iterator<C2246341CpJ> it = imInnerPushCacheMsgProcessor.LIZIZ.iterator();
                    Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
                    LinkedHashSet linkedHashSet = new LinkedHashSet();
                    while (it.hasNext()) {
                        C2246341CpJ next = it.next();
                        if (next != null && Intrinsics.areEqual(conversation.getConversationId(), next.a.getConversationId()) && next.a.getIndex() <= conversation.getReadIndex()) {
                            linkedHashSet.add(next);
                        }
                    }
                    if (linkedHashSet.size() > 0) {
                        C2246251CpA.c.LIZIZ.removeAll(linkedHashSet);
                    }
                }
            }
        } else {
            ImInnerPushManager.INSTANCE.checkWaitPushMsgRead(conversation);
        }
        STFinishNoticeHelper.a.getClass();
        if (conversation != null) {
            try {
                CopyOnWriteArrayList<C2246341CpJ> copyOnWriteArrayList = STFinishNoticeHelper.b;
                if (!copyOnWriteArrayList.isEmpty()) {
                    Iterator<C2246341CpJ> it2 = copyOnWriteArrayList.iterator();
                    Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
                    LinkedHashSet linkedHashSet2 = new LinkedHashSet();
                    while (it2.hasNext()) {
                        C2246341CpJ next2 = it2.next();
                        if (next2 != null && Intrinsics.areEqual(conversation.getConversationId(), next2.a.getConversationId()) && next2.a.getIndex() <= conversation.getReadIndex()) {
                            linkedHashSet2.add(next2);
                        }
                    }
                    if (linkedHashSet2.size() > 0) {
                        STFinishNoticeHelper.b.removeAll(linkedHashSet2);
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.no.leg.op.sho19.STFinishNoticeHelper", "checkWaitPushMsgRead", "java/lang/Exception", ProfileManager.VERSION);
                IMLog2.LIZJ(IMModuleTag.INNER_PUSH, "checkWaitPushMsgRead, error: e=" + e);
            }
        }
    }

    @Override // X.InterfaceC1754340ve1
    public final void LJJ(int i, List msgList) {
        Intrinsics.checkNotNullParameter(msgList, "msgList");
        if (!msgList.isEmpty()) {
            C2246031Coo.LIZIZ(i, (Message) msgList.get(0));
        }
    }

    @Override // X.InterfaceC1754340ve1
    public final void LJJIFFI(Message message, C1743890vNA pairPropertyDiff) {
        Intrinsics.checkNotNullParameter(pairPropertyDiff, "pairPropertyDiff");
        if (InnerPushIMRefactorOpt.INSTANCE.enable()) {
            C2246251CpA.a.getClass();
            C2246251CpA.b.LIZIZ(message, pairPropertyDiff);
        } else {
            ImInnerPushManager.INSTANCE.onGetModifyPropertyMsg(message, pairPropertyDiff);
        }
    }

    @Override // X.InterfaceC1754340ve1
    public final void LJIILLIIL(String pushGuideParamsStr, HashMap map, final Function1 function1) {
        Intrinsics.checkNotNullParameter(pushGuideParamsStr, "pushGuideParamsStr");
        C2246051Coq.LIZ.getClass();
        try {
            IPushApi iPushApiCreateIPushApibyMonsterPlugin = PushService.createIPushApibyMonsterPlugin(false);
            if (iPushApiCreateIPushApibyMonsterPlugin != null) {
                iPushApiCreateIPushApibyMonsterPlugin.tryOpenNotificationPermission(pushGuideParamsStr, "banner", "default", (HashMap<String, Object>) map, new IPushPermissionRequestCallback() { // from class: X.0JjY
                    @Override // com.ss.android.ugc.awemepushapi.IPushPermissionRequestCallback
                    public final void onPermissionDenied() {
                        Function1<Boolean, Unit> function12 = function1;
                        if (function12 != null) {
                            function12.invoke(Boolean.FALSE);
                        }
                    }

                    @Override // com.ss.android.ugc.awemepushapi.IPushPermissionRequestCallback
                    public final void onPermissionGranted() {
                        Function1<Boolean, Unit> function12 = function1;
                        if (function12 != null) {
                            function12.invoke(Boolean.TRUE);
                        }
                    }
                });
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.se.imi4", "tropnot2pe", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // X.InterfaceC1754340ve1
    public final void LJIJ(List<Message> listOrigin, int i, ReceiveMsgExtra extra) {
        Intrinsics.checkNotNullParameter(listOrigin, "listOrigin");
        Intrinsics.checkNotNullParameter(extra, "extra");
        if (InnerPushIMRefactorOpt.INSTANCE.enable()) {
            C2246251CpA.a.getClass();
            C2246251CpA.b.LIZJ(listOrigin, i, extra);
        } else {
            ImInnerPushManager.INSTANCE.onGetNewMsg(listOrigin, i, extra);
        }
        VibrateManager.LIZJ(listOrigin);
    }

    @Override // X.InterfaceC1754340ve1
    public final void LJIILL(FragmentActivity activity, IIMContact receiver, C1848030y58 fastReplyParams, IImShareCallback iImShareCallback) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(receiver, "receiver");
        Intrinsics.checkNotNullParameter(fastReplyParams, "fastReplyParams");
        if (!(iImShareCallback instanceof IImShareCallback) || iImShareCallback == null) {
            iImShareCallback = new IImShareCallback() { // from class: com.aweme.im.platform.host.inner.InnerPushAbilityImpl$showDirectFastReplyFragment$cb$1
                @Override // com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
                public void onContactSelect(IMContact iMContact) {
                    IImShareCallback.DefaultImpls.onContactSelect(this, iMContact);
                }

                @Override // com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
                public void onShareResult(boolean z) {
                    IImShareCallback.DefaultImpls.onShareResult(this, z);
                }

                @Override // com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
                public boolean onPreShare(SharePackage sharePackage) {
                    return IImShareCallback.DefaultImpls.onPreShare(this, sharePackage);
                }

                @Override // com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
                public void onShareCancel(SharePackage sharePackage) {
                    Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
                }

                @Override // com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
                public void onShareFailed(SharePackage sharePackage) {
                    Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
                }

                @Override // com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
                public void onChannelShare(String str, SharePackage sharePackage) {
                    IImShareCallback.DefaultImpls.onChannelShare(this, str, sharePackage);
                }

                @Override // com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
                public void onDataNotReady(SharePackage sharePackage, Function1<? super SharePackage, Unit> function1) {
                    IImShareCallback.DefaultImpls.onDataNotReady(this, sharePackage, function1);
                }

                @Override // com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
                public void onShareComplete(SharePackage sharePackage, List<? extends IMContact> list) {
                    IImShareCallback.DefaultImpls.onShareComplete(this, sharePackage, list);
                }

                @Override // com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
                public void onShareStart(SharePackage sharePackage, List<? extends IMContact> list) {
                    IImShareCallback.DefaultImpls.onShareStart(this, sharePackage, list);
                }

                @Override // com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
                public void onShareSuccessWithSingleUser(SharePackage sharePackage, IMContact iMContact) {
                    IImShareCallback.DefaultImpls.onShareSuccessWithSingleUser(this, sharePackage, iMContact);
                }

                @Override // com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
                public void onShareSuccessWithUser(SharePackage sharePackage, List<? extends IMContact> list) {
                    IImShareCallback.DefaultImpls.onShareSuccessWithUser(this, sharePackage, list);
                }

                @Override // com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
                public void onShareSuccess(SharePackage sharePackage, boolean z) {
                    Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
                }

                @Override // com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
                public void onDismiss(Long l, SharePackage sharePackage, Context context) {
                    IImShareCallback.DefaultImpls.onDismiss(this, l, sharePackage, context);
                }

                @Override // com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
                public void onPanelHeadClick(boolean z, IMContact iMContact, String str) {
                    IImShareCallback.DefaultImpls.onPanelHeadClick(this, z, iMContact, str);
                }

                @Override // com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
                public void onSendMessageSuccess(Conversation conversation, Message message, SharePackage sharePackage) {
                    IImShareCallback.DefaultImpls.onSendMessageSuccess(this, conversation, message, sharePackage);
                }

                @Override // com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
                public void onShareFailedWithUser(SharePackage sharePackage, List<? extends IMContact> list, IMError iMError) {
                    IImShareCallback.DefaultImpls.onShareFailedWithUser(this, sharePackage, list, iMError);
                }

                @Override // com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
                public void onSendMessageFailed(Conversation conversation, Message message, IMError iMError, SharePackage sharePackage) {
                    IImShareCallback.DefaultImpls.onSendMessageFailed(this, conversation, message, iMError, sharePackage);
                }

                @Override // com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
                public void onChannelShare(String str, boolean z, SharePackage sharePackage, Context context) {
                    IImShareCallback.DefaultImpls.onChannelShare(this, str, z, sharePackage, context);
                }

                @Override // com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
                public void onDismiss(Long l, SharePackage sharePackage, Context context, Bundle bundle) {
                    IImShareCallback.DefaultImpls.onDismiss(this, l, sharePackage, context, bundle);
                }
            };
        }
        C1848140y5J c1848140y5J = ImFastReplyFragment.Companion;
        C1848050y5A c1848050y5A = new C1848050y5A(fastReplyParams, (IMContact) receiver, iImShareCallback);
        c1848140y5J.getClass();
        C1848140y5J.LIZ(activity, c1848050y5A);
    }

    @Override // X.InterfaceC1754340ve1
    public final void LJIIIIZZ(FragmentActivity activity, IIMContact receiver, InterfaceC1754360ve3 fastReplyParams, Object obj) {
        IImShareCallback iImShareCallback;
        Bundle bundle;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(receiver, "receiver");
        Intrinsics.checkNotNullParameter(fastReplyParams, "fastReplyParams");
        if (!(obj instanceof IImShareCallback) || (iImShareCallback = (IImShareCallback) obj) == null) {
            iImShareCallback = new IImShareCallback() { // from class: com.aweme.im.platform.host.inner.InnerPushAbilityImpl$showDirectFastReplyWrapperFragment$cb$1
                @Override // com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
                public void onContactSelect(IMContact iMContact) {
                    IImShareCallback.DefaultImpls.onContactSelect(this, iMContact);
                }

                @Override // com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
                public void onShareResult(boolean z) {
                    IImShareCallback.DefaultImpls.onShareResult(this, z);
                }

                @Override // com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
                public boolean onPreShare(SharePackage sharePackage) {
                    return IImShareCallback.DefaultImpls.onPreShare(this, sharePackage);
                }

                @Override // com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
                public void onShareCancel(SharePackage sharePackage) {
                    Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
                }

                @Override // com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
                public void onShareFailed(SharePackage sharePackage) {
                    Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
                }

                @Override // com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
                public void onChannelShare(String str, SharePackage sharePackage) {
                    IImShareCallback.DefaultImpls.onChannelShare(this, str, sharePackage);
                }

                @Override // com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
                public void onDataNotReady(SharePackage sharePackage, Function1<? super SharePackage, Unit> function1) {
                    IImShareCallback.DefaultImpls.onDataNotReady(this, sharePackage, function1);
                }

                @Override // com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
                public void onShareComplete(SharePackage sharePackage, List<? extends IMContact> list) {
                    IImShareCallback.DefaultImpls.onShareComplete(this, sharePackage, list);
                }

                @Override // com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
                public void onShareStart(SharePackage sharePackage, List<? extends IMContact> list) {
                    IImShareCallback.DefaultImpls.onShareStart(this, sharePackage, list);
                }

                @Override // com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
                public void onShareSuccessWithSingleUser(SharePackage sharePackage, IMContact iMContact) {
                    IImShareCallback.DefaultImpls.onShareSuccessWithSingleUser(this, sharePackage, iMContact);
                }

                @Override // com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
                public void onShareSuccessWithUser(SharePackage sharePackage, List<? extends IMContact> list) {
                    IImShareCallback.DefaultImpls.onShareSuccessWithUser(this, sharePackage, list);
                }

                @Override // com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
                public void onShareSuccess(SharePackage sharePackage, boolean z) {
                    Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
                }

                @Override // com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
                public void onDismiss(Long l, SharePackage sharePackage, Context context) {
                    IImShareCallback.DefaultImpls.onDismiss(this, l, sharePackage, context);
                }

                @Override // com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
                public void onPanelHeadClick(boolean z, IMContact iMContact, String str) {
                    IImShareCallback.DefaultImpls.onPanelHeadClick(this, z, iMContact, str);
                }

                @Override // com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
                public void onSendMessageSuccess(Conversation conversation, Message message, SharePackage sharePackage) {
                    IImShareCallback.DefaultImpls.onSendMessageSuccess(this, conversation, message, sharePackage);
                }

                @Override // com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
                public void onShareFailedWithUser(SharePackage sharePackage, List<? extends IMContact> list, IMError iMError) {
                    IImShareCallback.DefaultImpls.onShareFailedWithUser(this, sharePackage, list, iMError);
                }

                @Override // com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
                public void onSendMessageFailed(Conversation conversation, Message message, IMError iMError, SharePackage sharePackage) {
                    IImShareCallback.DefaultImpls.onSendMessageFailed(this, conversation, message, iMError, sharePackage);
                }

                @Override // com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
                public void onChannelShare(String str, boolean z, SharePackage sharePackage, Context context) {
                    IImShareCallback.DefaultImpls.onChannelShare(this, str, z, sharePackage, context);
                }

                @Override // com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
                public void onDismiss(Long l, SharePackage sharePackage, Context context, Bundle bundle2) {
                    IImShareCallback.DefaultImpls.onDismiss(this, l, sharePackage, context, bundle2);
                }
            };
        }
        C1848030y58 params = (C1848030y58) fastReplyParams;
        IMContact receiver2 = (IMContact) receiver;
        new Object() { // from class: X.1Cp5
        }.getClass();
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(receiver2, "receiver");
        if (params.LIZJ.LIZJ == 1 && (bundle = params.LJ) != null && bundle.getBoolean("is_moment_notes_from_message_tab", false)) {
            C1848140y5J c1848140y5J = ImFastReplyFragment.Companion;
            MomentNotesFastReplyAdapter momentNotesFastReplyAdapter = new MomentNotesFastReplyAdapter(params, receiver2, iImShareCallback);
            c1848140y5J.getClass();
            C1848140y5J.LIZ(activity, momentNotesFastReplyAdapter);
            return;
        }
        C1848140y5J c1848140y5J2 = ImFastReplyFragment.Companion;
        C1848050y5A c1848050y5A = new C1848050y5A(params, receiver2, iImShareCallback);
        c1848140y5J2.getClass();
        C1848140y5J.LIZ(activity, c1848050y5A);
    }
}
