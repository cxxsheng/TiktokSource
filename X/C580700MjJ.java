package X;

import com.bytedance.ies.im.core.sdk.SDKManager;
import com.bytedance.im.core.internal.task.ITaskCallback;
import com.bytedance.im.core.internal.task.ITaskRunnable;
import com.bytedance.im.core.model.IMError;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.model.ShareMergeMsgDbModel;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MjJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C580700MjJ extends AbstractC574950Ma2 {
    public static final C580700MjJ LIZIZ = new C580700MjJ();

    @Override // X.AbstractC574950Ma2
    public final void LIZ(ShareMergeMsgDbModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        if (model.LJFF == 0) {
            return;
        }
        InterfaceC580710MjK copyShareMergeOperatorModel = SDKManager.o.getIIMSdkModelService().getCopyShareMergeOperatorModel();
        Intrinsics.checkNotNullExpressionValue(copyShareMergeOperatorModel, "getCopyShareMergeOperatorModel(...)");
        copyShareMergeOperatorModel.insertOrUpdate(model);
    }

    @Override // X.AbstractC574950Ma2
    public final List LIZIZ(Long l, String cardConversationId, List msgId) {
        Intrinsics.checkNotNullParameter(cardConversationId, "cardConversationId");
        Intrinsics.checkNotNullParameter(msgId, "msgId");
        if (l != null && l.longValue() != 0 && !msgId.isEmpty()) {
            InterfaceC580710MjK copyShareMergeOperatorModel = SDKManager.o.getIIMSdkModelService().getCopyShareMergeOperatorModel();
            Intrinsics.checkNotNullExpressionValue(copyShareMergeOperatorModel, "getCopyShareMergeOperatorModel(...)");
            return copyShareMergeOperatorModel.LJ(l.longValue(), cardConversationId, msgId);
        }
        return CollectionsKt__CollectionsKt.emptyList();
    }

    @Override // X.AbstractC574950Ma2
    public final void LIZJ(final String cardConversationId, final List msgId, final C574940Ma1 listener, final Long l) {
        Intrinsics.checkNotNullParameter(cardConversationId, "cardConversationId");
        Intrinsics.checkNotNullParameter(msgId, "msgId");
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (l != null && l.longValue() != 0) {
            C20433614qh.LIZ("ShareMergeOperatorImpl_queryMsg", new ITaskRunnable() { // from class: X.0MPI
                @Override // com.bytedance.im.core.internal.task.ITaskRunnable
                public final Object LJLJLLL() {
                    List listLIZIZ = C580700MjJ.LIZIZ.LIZIZ(l, cardConversationId, msgId);
                    ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLIZIZ, 10));
                    Iterator<T> it = listLIZIZ.iterator();
                    while (it.hasNext()) {
                        arrayList.add(((ShareMergeMsgDbModel) it.next()).getMsg());
                    }
                    return CollectionsKt___CollectionsKt.filterNotNull(arrayList);
                }
            }, new ITaskCallback() { // from class: X.0Mjk
                @Override // com.bytedance.im.core.internal.task.ITaskCallback
                public final void LLIIJI(Object obj) {
                    List<Message> list = (List) obj;
                    if (listener != null) {
                        if (C1748690vUu.LIZIZ(list)) {
                            listener.onSuccess(list);
                            return;
                        }
                        IMError iMError = IMError.LIZIZ().LIZ;
                        iMError.LIZ = -9999;
                        listener.onFailure(iMError);
                    }
                }
            });
            return;
        }
        IMError iMError = IMError.LIZIZ().LIZ;
        iMError.LIZJ = "origin share merge msg is fake, not query db";
        listener.onFailure(iMError);
    }
}
