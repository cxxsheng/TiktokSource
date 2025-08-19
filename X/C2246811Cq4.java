package X;

import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.IMError;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.sdk.notification.legacy.opt.pushchecker.evade.IMPushEvadeCheckMsgRules;
import com.ss.android.ugc.aweme.im.sdk.notification.legacy.opt.pushchecker.evade.ImInnerPushEvadeChecker;
import com.ss.android.ugc.aweme.im.sdk.notification.legacy.opt.pushchecker.filter.IMPushFilterCheckConvRules;
import com.ss.android.ugc.aweme.im.sdk.notification.legacy.opt.pushchecker.filter.IMPushFilterCheckMsgRules;
import com.ss.android.ugc.aweme.im.sdk.notification.legacy.opt.pushchecker.filter.ImInnerPushFilterChecker;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.innerpush.api.model.CheckResult;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Cq4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2246811Cq4 {
    public static final /* synthetic */ int LIZ = 0;

    public static CheckResult LIZ(Message message, C2246391CpO checkContext) {
        Intrinsics.checkNotNullParameter(checkContext, "checkContext");
        Lazy lazy = ImInnerPushEvadeChecker.LIZ;
        AbstractC1899150zPa abstractC1899150zPa = (AbstractC1899150zPa) ImInnerPushEvadeChecker.LIZ.getValue();
        abstractC1899150zPa.getClass();
        abstractC1899150zPa.LIZIZ();
        abstractC1899150zPa.LIZ = checkContext;
        CheckResult checkResultLIZ = abstractC1899150zPa.LIZ(checkContext);
        if (checkResultLIZ == null) {
            IMPushEvadeCheckMsgRules iMPushEvadeCheckMsgRules = (IMPushEvadeCheckMsgRules) ImInnerPushEvadeChecker.LIZIZ.getValue();
            iMPushEvadeCheckMsgRules.getClass();
            iMPushEvadeCheckMsgRules.LIZIZ();
            iMPushEvadeCheckMsgRules.LJFF = message;
            iMPushEvadeCheckMsgRules.LIZ = checkContext;
            CheckResult checkResultLIZ2 = iMPushEvadeCheckMsgRules.LIZ(checkContext);
            if (checkResultLIZ2 == null) {
                return new CheckResult(true, "");
            }
            return checkResultLIZ2;
        }
        return checkResultLIZ;
    }

    public static List LIZIZ(List messages, C2246391CpO checkContext) {
        Intrinsics.checkNotNullParameter(messages, "messages");
        Intrinsics.checkNotNullParameter(checkContext, "checkContext");
        Lazy lazy = ImInnerPushFilterChecker.LIZ;
        AbstractC1899150zPa abstractC1899150zPa = (AbstractC1899150zPa) ImInnerPushFilterChecker.LIZJ.getValue();
        abstractC1899150zPa.getClass();
        abstractC1899150zPa.LIZIZ();
        abstractC1899150zPa.LIZ = checkContext;
        CheckResult checkResultLIZ = abstractC1899150zPa.LIZ(checkContext);
        if (checkResultLIZ != null && !checkResultLIZ.getPass()) {
            IMLog2.LJIIJ(IMModuleTag.INNER_PUSH, "ImInnerPushFilterChecker_checkCommon", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("checkResult", checkResultLIZ.toString())));
            return null;
        }
        if (messages.isEmpty()) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        ((AbstractC1899150zPa) ImInnerPushFilterChecker.LIZIZ.getValue()).LIZIZ();
        int i = 0;
        for (Object obj : messages) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            Message message = (Message) obj;
            IMPushFilterCheckMsgRules iMPushFilterCheckMsgRules = (IMPushFilterCheckMsgRules) ImInnerPushFilterChecker.LIZ.getValue();
            iMPushFilterCheckMsgRules.getClass();
            Intrinsics.checkNotNullParameter(message, "message");
            iMPushFilterCheckMsgRules.LIZIZ();
            iMPushFilterCheckMsgRules.LJII = message;
            iMPushFilterCheckMsgRules.LIZ = checkContext;
            CheckResult checkResultLIZ2 = iMPushFilterCheckMsgRules.LIZ(checkContext);
            if (checkResultLIZ2 != null) {
                if (checkResultLIZ2.getPass()) {
                    arrayList.add(message);
                } else {
                    IMLog2.LJIIJ(IMModuleTag.INNER_PUSH, "ImInnerPushFilterChecker_checkMsg", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("checkResult", checkResultLIZ2.toString())));
                }
            } else {
                Conversation conversationLJII = C1723450uqC.LIZ().LJII(message.getConversationId());
                IMPushFilterCheckConvRules iMPushFilterCheckConvRules = (IMPushFilterCheckConvRules) ImInnerPushFilterChecker.LIZIZ.getValue();
                iMPushFilterCheckConvRules.getClass();
                iMPushFilterCheckConvRules.LJII = message;
                iMPushFilterCheckConvRules.LJIIIIZZ = conversationLJII;
                iMPushFilterCheckConvRules.LIZ = checkContext;
                CheckResult checkResultLIZ3 = iMPushFilterCheckConvRules.LIZ(checkContext);
                if (checkResultLIZ3 != null) {
                    if (checkResultLIZ3.getPass()) {
                        arrayList.add(message);
                    } else {
                        IMLog2.LJIIJ(IMModuleTag.INNER_PUSH, "ImInnerPushFilterChecker_checkConv", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("checkResult", checkResultLIZ3.toString())));
                    }
                } else {
                    arrayList.add(message);
                }
            }
            i = i2;
        }
        return arrayList;
    }

    public static void LIZJ(final List messages, final C2246391CpO checkContext, final Function2 callback) {
        Intrinsics.checkNotNullParameter(messages, "messages");
        Intrinsics.checkNotNullParameter(checkContext, "checkContext");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Lazy lazy = ImInnerPushFilterChecker.LIZ;
        AbstractC1899150zPa abstractC1899150zPa = (AbstractC1899150zPa) ImInnerPushFilterChecker.LIZJ.getValue();
        abstractC1899150zPa.getClass();
        abstractC1899150zPa.LIZIZ();
        abstractC1899150zPa.LIZ = checkContext;
        CheckResult checkResultLIZ = abstractC1899150zPa.LIZ(checkContext);
        if (checkResultLIZ != null && !checkResultLIZ.getPass()) {
            IMLog2.LJIIJ(IMModuleTag.INNER_PUSH, "ImInnerPushFilterChecker_checkCommon", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("checkResult", checkResultLIZ.toString())));
            callback.invoke(CollectionsKt__CollectionsKt.emptyList(), checkResultLIZ);
            return;
        }
        final CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
        ((AbstractC1899150zPa) ImInnerPushFilterChecker.LIZIZ.getValue()).LIZIZ();
        final int i = 0;
        for (Object obj : messages) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            final Message message = (Message) obj;
            IMPushFilterCheckMsgRules iMPushFilterCheckMsgRules = (IMPushFilterCheckMsgRules) ImInnerPushFilterChecker.LIZ.getValue();
            iMPushFilterCheckMsgRules.getClass();
            Intrinsics.checkNotNullParameter(message, "message");
            iMPushFilterCheckMsgRules.LIZIZ();
            iMPushFilterCheckMsgRules.LJII = message;
            iMPushFilterCheckMsgRules.LIZ = checkContext;
            CheckResult checkResultLIZ2 = iMPushFilterCheckMsgRules.LIZ(checkContext);
            if (checkResultLIZ2 != null) {
                if (checkResultLIZ2.getPass()) {
                    copyOnWriteArrayList.add(message);
                } else {
                    IMLog2.LJIIJ(IMModuleTag.INNER_PUSH, "ImInnerPushFilterChecker_checkMsg", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("checkResult", checkResultLIZ2.toString())));
                }
                if (i >= messages.size() - 1) {
                    callback.invoke(copyOnWriteArrayList, checkResultLIZ2);
                }
            } else {
                C1723450uqC.LIZ().LJIIIIZZ(message.getConversationId(), new IRequestListener<Conversation>() { // from class: X.1Cq7
                    @Override // com.bytedance.im.core.client.callback.IRequestListener
                    public final void onFailure(IMError iMError) {
                        if (i >= messages.size() - 1) {
                            callback.invoke(copyOnWriteArrayList, new CheckResult(false, "conversation_unmute_state"));
                        }
                    }

                    @Override // com.bytedance.im.core.client.callback.IRequestListener
                    public final void onSuccess(Conversation conversation) {
                        Conversation conversation2 = conversation;
                        if (conversation2 != null) {
                            C2246391CpO checkContext2 = checkContext;
                            Message message2 = message;
                            CopyOnWriteArrayList<Message> copyOnWriteArrayList2 = copyOnWriteArrayList;
                            int i3 = i;
                            List<Message> list = messages;
                            Function2<List<Message>, CheckResult, Unit> function2 = callback;
                            IMPushFilterCheckConvRules iMPushFilterCheckConvRules = (IMPushFilterCheckConvRules) ImInnerPushFilterChecker.LIZIZ.getValue();
                            iMPushFilterCheckConvRules.getClass();
                            Intrinsics.checkNotNullParameter(checkContext2, "checkContext");
                            Intrinsics.checkNotNullParameter(message2, "message");
                            iMPushFilterCheckConvRules.LJII = message2;
                            iMPushFilterCheckConvRules.LJIIIIZZ = conversation2;
                            iMPushFilterCheckConvRules.LIZ = checkContext2;
                            CheckResult checkResultLIZ3 = iMPushFilterCheckConvRules.LIZ(checkContext2);
                            if (checkResultLIZ3 != null) {
                                if (checkResultLIZ3.getPass()) {
                                    copyOnWriteArrayList2.add(message2);
                                } else {
                                    IMLog2.LJIIJ(IMModuleTag.INNER_PUSH, "ImInnerPushFilterChecker_checkConv", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("checkResult", checkResultLIZ3.toString())));
                                }
                            } else {
                                copyOnWriteArrayList2.add(message2);
                                checkResultLIZ3 = null;
                            }
                            if (i3 >= list.size() - 1) {
                                if (checkResultLIZ3 == null) {
                                    checkResultLIZ3 = new CheckResult(true, "");
                                }
                                function2.invoke(copyOnWriteArrayList2, checkResultLIZ3);
                                return;
                            }
                            return;
                        }
                        int i4 = i;
                        List<Message> list2 = messages;
                        Function2<List<Message>, CheckResult, Unit> function22 = callback;
                        CopyOnWriteArrayList<Message> copyOnWriteArrayList3 = copyOnWriteArrayList;
                        if (i4 < list2.size() - 1) {
                            return;
                        }
                        function22.invoke(copyOnWriteArrayList3, new CheckResult(false, "conversation_unmute_state"));
                    }
                });
            }
            i = i2;
        }
    }
}
