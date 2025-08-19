package X;

import X.C1743790vN0;
import X.C1743890vNA;
import X.C1745570vPs;
import X.C2246261CpB;
import Y.ACallableS12S2100000_48;
import Y.ACallableS434S0100000_48;
import Y.ACallableS72S0300000_48;
import bolts.Continuation;
import bolts.Task;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.model.ReceiveMsgExtra;
import com.bytedance.im.core.model.metrics.TraceLog;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.experiment.AppLogOptAB;
import com.ss.android.ugc.aweme.im.sdk.notification.legacy.DiffAction;
import com.ss.android.ugc.aweme.im.sdk.notification.legacy.NotificationContent;
import com.ss.android.ugc.aweme.im.sdk.notification.legacy.NotificationContentBuilder;
import com.ss.android.ugc.aweme.im.sdk.notification.legacy.opt.pushchecker.ImPushCheckStage;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.im.thread.ImTask;
import com.ss.android.ugc.aweme.innerpush.api.IInnerPushService;
import com.ss.android.ugc.aweme.innerpush.api.ab.InnerPushOptExp;
import com.ss.android.ugc.aweme.innerpush.api.model.CheckResult;
import com.ss.android.ugc.aweme.innerpush.services.InnerPushService;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS11S0400100_48;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1CpB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2246261CpB {
    public final InterfaceC2246311CpG LIZ;
    public final IInnerPushService LIZIZ;

    public C2246261CpB(C2246251CpA manager) {
        Intrinsics.checkNotNullParameter(manager, "manager");
        this.LIZ = manager;
        this.LIZIZ = InnerPushService.createIInnerPushServicebyMonsterPlugin(false);
    }

    public final void LIZIZ(final Message message, final C1743890vNA pairPropertyDiff) {
        Intrinsics.checkNotNullParameter(pairPropertyDiff, "pairPropertyDiff");
        if (message == null || this.LIZ.LJI()) {
            return;
        }
        if (InnerPushOptExp.INSTANCE.optImPushThread()) {
            AhaUtil.Companion.getClass();
            if (UIUtils.isInUIThread()) {
                ImTask.callInBackground("ImInnerPushNewMsgProcessor_onGetModifyPropertyMsg", new ACallableS72S0300000_48(this, message, pairPropertyDiff, 1));
                return;
            }
        }
        List<C1743830vN4> list = pairPropertyDiff.LIZ;
        if (list != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                if (((C1743830vN4) obj).LIZIZ == DiffAction.ADD) {
                    arrayList.add(obj);
                }
            }
            final ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                arrayList2.add(((C1743830vN4) it.next()).LIZ);
            }
            if (!arrayList2.isEmpty()) {
                final TraceLog traceLog = new TraceLog(System.currentTimeMillis());
                traceLog.LIZIZ("ImInnerPushNewMsgProcessor_onGetModifyPropertyMsg", true);
                IMLog2.LJIIJ(IMModuleTag.INNER_PUSH, "ImInnerPushNewMsgProcessor_onGetModifyPropertyMsg start", MapsKt__MapsKt.mapOf(TuplesKt.to("opID", Long.valueOf(traceLog.LIZ)), TuplesKt.to("msg.msgId", Long.valueOf(message.getMsgId()))));
                if (this.LIZ.LJI()) {
                    LIZ(message, "aggregation", "message_fetch_type_push");
                } else {
                    LIZ(message, null, "message_fetch_type_push");
                }
                final long jCurrentTimeMillis = System.currentTimeMillis();
                C2246811Cq4.LIZJ(CollectionsKt__CollectionsJVMKt.listOf(message), new C2246391CpO(ImPushCheckStage.EVADE_BEFORE_CACHE, null, true, 2), new Function2<List<? extends Message>, CheckResult, Unit>() { // from class: com.ss.android.ugc.aweme.im.sdk.notification.legacy.opt.pushProcessor.ImInnerPushNewMsgProcessor$filterModifyPropertyMsg$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(List<? extends Message> list2, CheckResult checkResult) {
                        List<? extends Message> list3 = list2;
                        CheckResult checkResult2 = checkResult;
                        Intrinsics.checkNotNullParameter(list3, "list");
                        Intrinsics.checkNotNullParameter(checkResult2, "checkResult");
                        if (list3.isEmpty()) {
                            IInnerPushService.DefaultImpls.reportImChatPushPerformance$default(this.this$0.LIZIZ, message, "stage_pre_request", System.currentTimeMillis() - jCurrentTimeMillis, checkResult2, null, 16, null);
                            C2246261CpB c2246261CpB = this.this$0;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("过滤，");
                            sb.append(checkResult2.getReason());
                            StringBuilderCache.release(sb);
                            c2246261CpB.getClass();
                            IMLog2.LJIIJ(IMModuleTag.INNER_PUSH, "can not show propertyDiff push: filter need hide messages", null);
                        } else {
                            List<C1743790vN0> list4 = arrayList2;
                            final C2246261CpB c2246261CpB2 = this.this$0;
                            final Message message2 = message;
                            final C1743890vNA c1743890vNA = pairPropertyDiff;
                            final long j = jCurrentTimeMillis;
                            final TraceLog traceLog2 = traceLog;
                            for (final C1743790vN0 c1743790vN0 : list4) {
                                if (InnerPushOptExp.INSTANCE.optImPushThread()) {
                                    c2246261CpB2.LIZLLL(C1745570vPs.LIZ(message2, c1743790vN0, c1743890vNA.LIZIZ, null, 0, 8), j, traceLog2);
                                } else {
                                    ThreadUtils.runOnUiThread(new Runnable() { // from class: X.1CpM
                                        public CallbackRunnable _d_p;

                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            c2246261CpB2.LIZLLL(C1745570vPs.LIZ(message2, c1743790vN0, c1743890vNA.LIZIZ, null, 0, 8), j, traceLog2);
                                        }
                                    });
                                }
                            }
                        }
                        return Unit.INSTANCE;
                    }
                });
            }
        }
    }

    public final void LIZ(Message message, String str, String str2) {
        if (message != null) {
            IInnerPushService.DefaultImpls.reportImChatPushPerformance$default(this.LIZIZ, message, "arrive", 0L, null, null, 24, null);
        }
        AppLogOptAB.LIZJ.getClass();
        if (AppLogOptAB.LJI()) {
            return;
        }
        ImTask.callInBackground("ImInnerPushNewMsgProcessor_logMsgReach", new ACallableS12S2100000_48(message, str, str2, 1));
    }

    public final void LIZJ(final List<Message> listOrigin, final int i, final ReceiveMsgExtra extra) {
        Intrinsics.checkNotNullParameter(listOrigin, "listOrigin");
        Intrinsics.checkNotNullParameter(extra, "extra");
        if (listOrigin.isEmpty()) {
            IMLog2.LJIIJ(IMModuleTag.INNER_PUSH, "ImInnerPushManager_onGetNewMsg, listOrigin is empty", null);
            return;
        }
        if (InnerPushOptExp.INSTANCE.optImPushThread()) {
            AhaUtil.Companion.getClass();
            if (UIUtils.isInUIThread()) {
                ImTask.callInBackground("ImInnerPushNewMsgProcessor_onGetNewMsg", new Callable() { // from class: X.1Cp8
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        this.a.LIZJ(listOrigin, i, extra);
                        return Unit.INSTANCE;
                    }
                });
                return;
            }
        }
        final TraceLog traceLog = new TraceLog(System.currentTimeMillis());
        traceLog.LIZIZ("ImInnerPushNewMsgProcessor_onGetNewMsg", true);
        IMLog2.LJIIJ(IMModuleTag.INNER_PUSH, "ImInnerPushNewMsgProcessor_onGetNewMsg, before preCheck", MapsKt__MapsKt.mapOf(TuplesKt.to("opID", Long.valueOf(traceLog.LIZ)), TuplesKt.to("listOrigin.size", String.valueOf(listOrigin.size())), TuplesKt.to("msgSource", String.valueOf(i)), TuplesKt.to(MiPushMessage.KEY_EXTRA, extra.toString())));
        final long jCurrentTimeMillis = System.currentTimeMillis();
        C2246811Cq4.LIZJ(listOrigin, new C2246391CpO(ImPushCheckStage.FILTER_INITIAL, null, false, 6), new Function2<List<? extends Message>, CheckResult, Unit>() { // from class: com.ss.android.ugc.aweme.im.sdk.notification.legacy.opt.pushProcessor.ImInnerPushNewMsgProcessor$filterNewMsg$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            /* JADX WARN: Removed duplicated region for block: B:27:0x00da  */
            /* JADX WARN: Removed duplicated region for block: B:34:0x0108  */
            /* JADX WARN: Removed duplicated region for block: B:45:0x018b  */
            /* JADX WARN: Removed duplicated region for block: B:49:0x019f  */
            /* JADX WARN: Removed duplicated region for block: B:52:0x01b4  */
            /* JADX WARN: Removed duplicated region for block: B:56:0x01bf  */
            /* JADX WARN: Removed duplicated region for block: B:59:0x01e2  */
            /* JADX WARN: Removed duplicated region for block: B:60:0x01e4  */
            /* JADX WARN: Removed duplicated region for block: B:61:0x01e9  */
            @Override // kotlin.jvm.functions.Function2
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public /* bridge */ /* synthetic */ kotlin.Unit invoke(java.util.List<? extends com.bytedance.im.core.model.Message> r19, com.ss.android.ugc.aweme.innerpush.api.model.CheckResult r20) {
                /*
                    Method dump skipped, instructions count: 617
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.notification.legacy.opt.pushProcessor.ImInnerPushNewMsgProcessor$filterNewMsg$1.invoke(java.lang.Object, java.lang.Object):java.lang.Object");
            }
        });
    }

    public final void LIZLLL(final C1745560vPr c1745560vPr, long j, final TraceLog traceLog) {
        boolean z;
        Message message = c1745560vPr.LIZ;
        ImPushCheckStage imPushCheckStage = ImPushCheckStage.EVADE_BEFORE_CACHE;
        if (c1745560vPr.LIZIZ != null) {
            z = true;
        } else {
            z = false;
        }
        CheckResult checkResultLIZ = C2246811Cq4.LIZ(message, new C2246391CpO(imPushCheckStage, null, z, 2));
        if (checkResultLIZ.getPass()) {
            IMLog2.LJIIJ(IMModuleTag.INNER_PUSH, "ImInnerPushNewMsgProcessor_tryShowImPush evade pass", MapsKt__MapsKt.mapOf(TuplesKt.to("opID", Long.valueOf(traceLog.LIZ)), TuplesKt.to(MiPushCommandMessage.KEY_REASON, checkResultLIZ.getReason())));
            IInnerPushService.DefaultImpls.reportImChatPushPerformance$default(this.LIZIZ, c1745560vPr.LIZ, "stage_pre_request", System.currentTimeMillis() - j, new CheckResult(true, ""), null, 16, null);
            final long jCurrentTimeMillis = System.currentTimeMillis();
            if (InnerPushOptExp.INSTANCE.optImPushThread()) {
                NotificationContent notificationContentLIZ = ((C1745550vPq) NotificationContentBuilder.LIZ.getValue()).LIZ(c1745560vPr);
                if (notificationContentLIZ != null) {
                    this.LIZ.LJ(notificationContentLIZ, new ALambdaS11S0400100_48(this, notificationContentLIZ, jCurrentTimeMillis, c1745560vPr, traceLog, 0));
                    return;
                }
                return;
            }
            ImTask.callInBackground("ImInnerPushNewMsgProcessor_showImPushInner", new ACallableS434S0100000_48(c1745560vPr, 12)).continueWith(new Continuation() { // from class: X.1CpH
                @Override // bolts.Continuation
                public final Object then(Task task) {
                    NotificationContent notificationContent = (NotificationContent) task.getResult();
                    if (notificationContent != null) {
                        C2246261CpB c2246261CpB = this.a;
                        C1745560vPr c1745560vPr2 = c1745560vPr;
                        c2246261CpB.LIZ.LJ(notificationContent, new ALambdaS11S0400100_48(c2246261CpB, notificationContent, jCurrentTimeMillis, c1745560vPr2, traceLog, 0));
                    }
                    return Unit.INSTANCE;
                }
            }, Task.UI_THREAD_EXECUTOR);
            return;
        }
        IMLog2.LJIIJ(IMModuleTag.INNER_PUSH, "ImInnerPushNewMsgProcessor_tryShowImPush failed", MapsKt__MapsKt.mapOf(TuplesKt.to("opID", Long.valueOf(traceLog.LIZ)), TuplesKt.to(MiPushCommandMessage.KEY_REASON, checkResultLIZ.getReason())));
        StringBuilder sb = StringBuilderCache.get();
        sb.append("规避，");
        sb.append(checkResultLIZ.getReason());
        StringBuilderCache.release(sb);
        IInnerPushService.DefaultImpls.reportImChatPushPerformance$default(this.LIZIZ, c1745560vPr.LIZ, "stage_pre_request", System.currentTimeMillis() - j, checkResultLIZ, null, 16, null);
        this.LIZ.LJFF(new C2246341CpJ(c1745560vPr.LIZ, c1745560vPr.LJ));
    }
}
