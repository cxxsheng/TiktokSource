package X;

import Y.AComparatorS56S0000000_2;
import android.text.TextUtils;
import bolts.Continuation;
import bolts.Task;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.im.core.sdk.SDKManager;
import com.bytedance.im.core.client.IMEnum;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.utils.recycle.IMDiskCleanOrRestore;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.im.abtest.ImCleanStorageTimeoutSetting;
import com.ss.android.ugc.aweme.im.business.cleanstoragepage.model.AttachmentType;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__MutableCollectionsJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.ALambdaS886S0100000_2;
import kotlin.jvm.internal.ALambdaS991S0100000_2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MjE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C580650MjE {
    public final List<C1433305cW> LIZ = new ArrayList();
    public long LIZIZ;

    public final void LIZ(Function1 errorCallback, Function3 successCallback) {
        Intrinsics.checkNotNullParameter(successCallback, "successCallback");
        Intrinsics.checkNotNullParameter(errorCallback, "errorCallback");
        this.LIZIZ = System.currentTimeMillis();
        ((ArrayList) this.LIZ).clear();
        LIZIZ(Long.MAX_VALUE, errorCallback, successCallback);
    }

    public static void LIZLLL(Conversation conversation, Function3 function3) {
        Pair pair;
        if (!C568800MCl.LJFF()) {
            if (conversation == null) {
                return;
            }
            for (AttachmentType attachmentType : CollectionsKt__CollectionsKt.mutableListOf(AttachmentType.VOICE)) {
                Intrinsics.checkNotNullParameter(attachmentType, "attachmentType");
                if (attachmentType.ordinal() == AttachmentType.VOICE.ordinal() && new Object() { // from class: X.0MjG
                } != null) {
                    String strValueOf = String.valueOf(conversation.getConversationShortId());
                    StringBuilder sb = new StringBuilder(C1900090zR6.LJIILIIL().toString());
                    sb.append("/im/audio/download/");
                    sb.append(C0FQE.LIZ());
                    sb.append("/");
                    if (!TextUtils.isEmpty(strValueOf)) {
                        sb.append(strValueOf);
                    }
                    File file = new File(sb.toString());
                    if (file.exists()) {
                        pair = new Pair(file, Long.valueOf(C473780IbF.LIZIZ(file)));
                    } else {
                        pair = new Pair(null, 0L);
                    }
                    Object first = pair.getFirst();
                    long jLongValue = ((Number) pair.getSecond()).longValue();
                    if (jLongValue > 0) {
                        function3.invoke(attachmentType, first, Long.valueOf(jLongValue));
                    }
                }
            }
            return;
        }
        throw new IllegalStateException("queryMessageAttachmentInfo must not be called in main thread");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1, types: [X.05kK] */
    public final void LIZIZ(final long j, final Function1 function1, final Function3 function3) {
        IMModuleTag iMModuleTag = IMModuleTag.CLEAR_CHAT_STORAGE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("do query conversation cursor ");
        sb.append(j);
        sb.append(' ');
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        ((IMDiskCleanOrRestore) C1723450uqC.LIZ().LJIIZILJ()).h3(new int[0], j, new InterfaceC20414814nf() { // from class: X.05kK
            @Override // X.InterfaceC20414814nf
            public final void LIZ(final List list, final boolean z, final long j2) {
                IMModuleTag iMModuleTag2 = IMModuleTag.CLEAR_CHAT_STORAGE;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("the size is ");
                sb2.append(list.size());
                sb2.append(" hasMore is ");
                sb2.append(z);
                sb2.append(" nextCursor is ");
                sb2.append(j2);
                IMLog2.LJIIJ(iMModuleTag2, StringBuilderCache.release(sb2), null);
                final C580650MjE c580650MjE = this.LIZ;
                final long j3 = j;
                Task taskCallInBackground = Task.callInBackground(new Callable() { // from class: X.05k6
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        boolean z2;
                        List<Conversation> list2 = list;
                        Intrinsics.checkNotNull(list2);
                        C580650MjE c580650MjE2 = c580650MjE;
                        for (Conversation conversation : list2) {
                            IMModuleTag iMModuleTag3 = IMModuleTag.CLEAR_CHAT_STORAGE;
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("start query msg the conversationId ");
                            sb3.append(conversation.getConversationId());
                            sb3.append(' ');
                            IMLog2.LJIIJ(iMModuleTag3, StringBuilderCache.release(sb3), null);
                            Intrinsics.checkNotNull(conversation);
                            c580650MjE2.getClass();
                            if (conversation.getConversationType() != IMEnum.ConversationType.THREAD_CHAT) {
                                String conversationId = conversation.getConversationId();
                                Intrinsics.checkNotNullExpressionValue(conversationId, "getConversationId(...)");
                                C1433305cW c1433305cW = new C1433305cW(conversationId);
                                C1725930uuC.LIZ(c1433305cW, conversation);
                                C20433414qf c20433414qfLIZ = C1723450uqC.LIZ();
                                String conversationId2 = conversation.getConversationId();
                                Intrinsics.checkNotNullExpressionValue(conversationId2, "getConversationId(...)");
                                c20433414qfLIZ.getClass();
                                c1433305cW.LJI = C20433614qh.LJ().LLLZL(conversationId2);
                                String conversationId3 = conversation.getConversationId();
                                Intrinsics.checkNotNullExpressionValue(conversationId3, "getConversationId(...)");
                                C580650MjE.LIZJ(conversationId3, AttachmentType.ALL, new ALambdaS886S0100000_2(c1433305cW, 237));
                                C580650MjE.LIZLLL(conversation, new ALambdaS991S0100000_2(c1433305cW, 3));
                                ((ArrayList) c580650MjE2.LIZ).add(c1433305cW);
                            }
                        }
                        ArrayList arrayList = (ArrayList) c580650MjE.LIZ;
                        if (arrayList.size() > 1) {
                            CollectionsKt__MutableCollectionsJVMKt.sortWith(arrayList, new AComparatorS56S0000000_2(9));
                        }
                        C580650MjE c580650MjE3 = c580650MjE;
                        c580650MjE3.getClass();
                        if (((Boolean) ImCleanStorageTimeoutSetting.LIZ.getValue()).booleanValue() && System.currentTimeMillis() - c580650MjE3.LIZIZ > ((Number) ImCleanStorageTimeoutSetting.LIZIZ.getValue()).longValue()) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        IMModuleTag iMModuleTag4 = IMModuleTag.CLEAR_CHAT_STORAGE;
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("the overTime is ");
                        sb4.append(z2);
                        IMLog2.LJIIJ(iMModuleTag4, StringBuilderCache.release(sb4), null);
                        if (z && !z2) {
                            return new Pair(0L, 0L);
                        }
                        StringBuilder sb5 = StringBuilderCache.get();
                        sb5.append("do query conversation cursor ");
                        sb5.append(j3);
                        sb5.append(' ');
                        IMLog2.LJIIJ(iMModuleTag4, StringBuilderCache.release(sb5), null);
                        Iterator it = ((ArrayList) c580650MjE.LIZ).iterator();
                        long jLIZ = 0;
                        long j4 = 0;
                        while (it.hasNext()) {
                            C1433305cW c1433305cW2 = (C1433305cW) it.next();
                            jLIZ += c1433305cW2.LIZ(AttachmentType.ALL, true);
                            Iterator it2 = ((LinkedHashMap) c1433305cW2.LJIIIIZZ).entrySet().iterator();
                            long jLongValue = 0;
                            while (it2.hasNext()) {
                                jLongValue += ((Number) ((Map.Entry) it2.next()).getValue()).longValue();
                            }
                            Iterator it3 = ((LinkedHashMap) c1433305cW2.LJII).entrySet().iterator();
                            while (it3.hasNext()) {
                                jLongValue += ((Number) ((Map.Entry) it3.next()).getValue()).longValue();
                            }
                            j4 += jLongValue;
                        }
                        return new Pair(Long.valueOf(jLIZ), Long.valueOf(j4));
                    }
                });
                final Function1<Exception, Unit> function12 = function1;
                final C580650MjE c580650MjE2 = this.LIZ;
                final Function3<List<C1433305cW>, Long, Long, Unit> function32 = function3;
                taskCallInBackground.continueWith(new Continuation() { // from class: X.05kJ
                    @Override // bolts.Continuation
                    public final Object then(Task task) {
                        if (!task.isFaulted() && task.getError() == null) {
                            if (z) {
                                c580650MjE2.LIZIZ(j2, function12, function32);
                            } else {
                                Pair pair = (Pair) task.getResult();
                                function32.invoke(c580650MjE2.LIZ, Long.valueOf(((Number) pair.getFirst()).longValue()), Long.valueOf(((Number) pair.getSecond()).longValue()));
                            }
                        } else {
                            IMModuleTag iMModuleTag3 = IMModuleTag.CLEAR_CHAT_STORAGE;
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("the error is ");
                            sb3.append(task.getError());
                            IMLog2.LJIIJ(iMModuleTag3, StringBuilderCache.release(sb3), null);
                            Function1<Exception, Unit> function13 = function12;
                            Exception error = task.getError();
                            Intrinsics.checkNotNullExpressionValue(error, "getError(...)");
                            function13.invoke(error);
                        }
                        return Unit.INSTANCE;
                    }
                }, Task.UI_THREAD_EXECUTOR);
            }
        });
    }

    public static void LIZJ(String str, AttachmentType attachmentType, Function1 function1) {
        int[] iArr;
        boolean z;
        long orderIndex;
        boolean zBooleanValue;
        if (!C568800MCl.LJFF()) {
            Intrinsics.checkNotNullParameter(attachmentType, "attachmentType");
            int iOrdinal = attachmentType.ordinal();
            if (iOrdinal == AttachmentType.ALL.ordinal()) {
                iArr = C580620MjB.LIZ;
            } else if (iOrdinal == AttachmentType.IMAGE.ordinal()) {
                iArr = C580620MjB.LIZIZ;
            } else if (iOrdinal == AttachmentType.VIDEO.ordinal()) {
                iArr = C580620MjB.LIZJ;
            } else if (iOrdinal == AttachmentType.FILE.ordinal()) {
                iArr = C580620MjB.LIZLLL;
            } else {
                iArr = new int[0];
            }
            long jLongValue = Long.MAX_VALUE;
            do {
                IMModuleTag iMModuleTag = IMModuleTag.CLEAR_CHAT_STORAGE;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("do query message startOrderIndex ");
                sb.append(jLongValue);
                IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
                C1745320vPT.LIZ().getClass();
                List<Message> listQueryOlderMessageListForClean = SDKManager.o.getIIMSdkModelService().queryOlderMessageListForClean(str, jLongValue, 0L, 100, iArr);
                Intrinsics.checkNotNullExpressionValue(listQueryOlderMessageListForClean, "queryOlderMessageListForClean(...)");
                for (Message message : listQueryOlderMessageListForClean) {
                    InterfaceC536180Kth interfaceC536180KthLIZ = C580620MjB.LIZ(message);
                    if (interfaceC536180KthLIZ != null) {
                        try {
                            function1.invoke(interfaceC536180KthLIZ.LIZ(message, iArr));
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cleanstoragepage.ChatStorageCalculator", "queryMessageAttachmentInfoInner", "java/lang/Exception", ProfileManager.VERSION);
                            IMModuleTag iMModuleTag2 = IMModuleTag.CLEAR_CHAT_STORAGE;
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("queryMessage error ");
                            sb2.append(e);
                            IMLog2.LIZJ(iMModuleTag2, StringBuilderCache.release(sb2));
                        }
                    }
                }
                if (listQueryOlderMessageListForClean.size() >= 100) {
                    z = true;
                } else {
                    z = false;
                }
                IMModuleTag iMModuleTag3 = IMModuleTag.CLEAR_CHAT_STORAGE;
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("the msg list ");
                sb3.append(listQueryOlderMessageListForClean.size());
                sb3.append(" hasMore is ");
                sb3.append(z);
                IMLog2.LJIIJ(iMModuleTag3, StringBuilderCache.release(sb3), null);
                System.gc();
                Boolean boolValueOf = Boolean.valueOf(z);
                Message message2 = (Message) CollectionsKt___CollectionsKt.lastOrNull((List) listQueryOlderMessageListForClean);
                if (message2 != null) {
                    orderIndex = message2.getOrderIndex();
                } else {
                    orderIndex = 0;
                }
                Pair pair = new Pair(boolValueOf, Long.valueOf(orderIndex));
                zBooleanValue = ((Boolean) pair.getFirst()).booleanValue();
                jLongValue = ((Number) pair.getSecond()).longValue();
            } while (zBooleanValue);
            return;
        }
        throw new IllegalStateException("queryMessageAttachmentInfo must not be called in main thread");
    }
}
