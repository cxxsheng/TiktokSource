package X;

import com.ss.android.ecom.pigeon.base.api.IOperationCallback;
import com.ss.android.ecom.pigeon.base.api.PigeonError;
import com.ss.android.ecom.pigeon.base.api.conversation.IMConversationCreateModel;
import com.ss.android.ecom.pigeon.conv.model.IConversationBCModel;
import com.ss.android.ecom.pigeon.conv.model.IConversationModel;
import com.ss.android.ecom.pigeon.imcloudproxy.IMProxyCallback;
import com.ss.android.ecom.pigeon.imcloudproxy.IMProxyConversation;
import com.ss.android.ecom.pigeon.imcloudproxy.IMProxyConversationListModel;
import com.ss.android.ecom.pigeon.imcloudproxy.IMProxyCreateConversationBean;
import com.ss.android.ecom.pigeon.imcloudproxy.IMProxyCreateConversationMemberBean;
import com.ss.android.ecom.pigeon.imcloudproxy.IMProxyError;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* renamed from: X.0edT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1100520edT<CONV_TYPE extends IConversationBCModel> extends AbstractC1100590eda<CONV_TYPE> {
    public final InterfaceC1100530edU<CONV_TYPE, ?> LIZLLL;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1100520edT(InterfaceC1100530edU<CONV_TYPE, ?> pigeonChannelBC) {
        super(pigeonChannelBC);
        Intrinsics.checkNotNullParameter(pigeonChannelBC, "pigeonChannelBC");
        this.LIZLLL = pigeonChannelBC;
    }

    @Override // com.ss.android.ecom.pigeon.conv.datasource.IConvDataSource
    public final void createConversation(IMConversationCreateModel createModel, final IOperationCallback<? super CONV_TYPE> iOperationCallback) {
        Object obj;
        Object next;
        Intrinsics.checkNotNullParameter(createModel, "createModel");
        List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) createModel.LIZ);
        Iterator it = mutableList.iterator();
        while (true) {
            obj = null;
            if (it.hasNext()) {
                next = it.next();
                if (Intrinsics.areEqual(((IMConversationCreateModel.PigeonCreateParticipant) next).LIZIZ, "Shop")) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        IMConversationCreateModel.PigeonCreateParticipant pigeonCreateParticipant = (IMConversationCreateModel.PigeonCreateParticipant) next;
        if (pigeonCreateParticipant == null) {
            if (createModel.LIZLLL.length() > 0) {
                pigeonCreateParticipant = new IMConversationCreateModel.PigeonCreateParticipant();
                pigeonCreateParticipant.setUserId(createModel.LIZLLL);
                pigeonCreateParticipant.setBizRole("Shop");
                mutableList.add(pigeonCreateParticipant);
            } else {
                pigeonCreateParticipant = null;
            }
        }
        Iterator<T> it2 = createModel.LIZ.iterator();
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            Object next2 = it2.next();
            if (Intrinsics.areEqual(((IMConversationCreateModel.PigeonCreateParticipant) next2).LIZIZ, "Buyer")) {
                obj = next2;
                break;
            }
        }
        IMConversationCreateModel.PigeonCreateParticipant pigeonCreateParticipant2 = (IMConversationCreateModel.PigeonCreateParticipant) obj;
        if (pigeonCreateParticipant2 != null && StringsKt__StringNumberConversionsKt.toLongOrNull(pigeonCreateParticipant2.LIZ) != null && pigeonCreateParticipant != null && StringsKt__StringNumberConversionsKt.toLongOrNull(pigeonCreateParticipant.LIZ) != null) {
            String strLIZ = new C1100350edC(pigeonCreateParticipant2.LIZ, pigeonCreateParticipant.LIZ, createModel.LJ, createModel.LIZJ).LIZ();
            IMProxyConversationListModel conversationListModel = this.LIZLLL.getProxyClient().getConversationListModel();
            IMProxyCreateConversationBean iMProxyCreateConversationBean = new IMProxyCreateConversationBean();
            iMProxyCreateConversationBean.setInbox(this.LIZLLL.getInboxType());
            iMProxyCreateConversationBean.setConversationType(10);
            iMProxyCreateConversationBean.setUniqueId(strLIZ);
            iMProxyCreateConversationBean.setMap(createModel.LJFF);
            List<IMConversationCreateModel.PigeonCreateParticipant> list = createModel.LIZ;
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            for (IMConversationCreateModel.PigeonCreateParticipant pigeonCreateParticipant3 : list) {
                arrayList.add(new IMProxyCreateConversationMemberBean(Long.parseLong(pigeonCreateParticipant3.LIZ), pigeonCreateParticipant3.LIZIZ, createModel.LJ));
            }
            iMProxyCreateConversationBean.setMemberBeanList(arrayList);
            List<IMProxyCreateConversationMemberBean> memberBeanList = iMProxyCreateConversationBean.getMemberBeanList();
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(memberBeanList, 10));
            Iterator<T> it3 = memberBeanList.iterator();
            while (it3.hasNext()) {
                arrayList2.add(Long.valueOf(((IMProxyCreateConversationMemberBean) it3.next()).getUserId()));
            }
            iMProxyCreateConversationBean.setIds(arrayList2);
            conversationListModel.createConversation(iMProxyCreateConversationBean, new IMProxyCallback<IMProxyConversation>(this) { // from class: X.0edV
                public final /* synthetic */ C1100520edT<CONV_TYPE> LIZ;

                @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyCallback
                public final void onFailure(IMProxyError error) {
                    Intrinsics.checkNotNullParameter(error, "error");
                    IOperationCallback<CONV_TYPE> iOperationCallback2 = iOperationCallback;
                    if (iOperationCallback2 != 0) {
                        PigeonError.Companion.getClass();
                        iOperationCallback2.onFail(PigeonError.Companion.LIZJ(error));
                    }
                }

                @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyCallback
                public final void onSuccess(IMProxyConversation iMProxyConversation) {
                    IMProxyConversation result = iMProxyConversation;
                    Intrinsics.checkNotNullParameter(result, "result");
                    IConversationModel iConversationModelLIZLLL = this.LIZ.LIZLLL.getConvStore().LIZLLL(result);
                    if (iConversationModelLIZLLL == null) {
                        IOperationCallback<CONV_TYPE> iOperationCallback2 = iOperationCallback;
                        if (iOperationCallback2 != 0) {
                            iOperationCallback2.onFail(PigeonError.Companion.createFromErrorMsg$default(PigeonError.Companion, 10504, "conv uid is not equal current uid", null, 4, null));
                            return;
                        }
                        return;
                    }
                    IOperationCallback<CONV_TYPE> iOperationCallback3 = iOperationCallback;
                    if (iOperationCallback3 == 0) {
                        return;
                    }
                    iOperationCallback3.onSuccess(iConversationModelLIZLLL);
                }

                /* JADX WARN: Multi-variable type inference failed */
                {
                    this.LIZ = this;
                }
            });
            return;
        }
        if (iOperationCallback != null) {
            PigeonError pigeonError = new PigeonError(10501);
            pigeonError.LIZJ = "发起会话的UID非法";
            iOperationCallback.onFail(pigeonError);
        }
    }

    @Override // com.ss.android.ecom.pigeon.conv.datasource.IConvDataSource
    public final void fetchConversationInfo(String bizConversationId, String conversationShortId, final IOperationCallback<? super CONV_TYPE> callback) {
        Intrinsics.checkNotNullParameter(bizConversationId, "bizConversationId");
        Intrinsics.checkNotNullParameter(conversationShortId, "conversationShortId");
        Intrinsics.checkNotNullParameter(callback, "callback");
        int inboxType = this.LIZLLL.getInboxType();
        Long longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(conversationShortId);
        if (longOrNull == null) {
            callback.onFail(PigeonError.Companion.createFromErrorMsg$default(PigeonError.Companion, 10500, "conversationShortId is null", null, 4, null));
        } else {
            this.LIZLLL.getProxyClient().createConversationModel(bizConversationId).getConversationInfoFromHandler(inboxType, longOrNull.longValue(), 10, new IMProxyCallback<IMProxyConversation>(this) { // from class: X.0edX
                public final /* synthetic */ C1100520edT<CONV_TYPE> LIZ;

                @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyCallback
                public final void onFailure(IMProxyError error) {
                    Intrinsics.checkNotNullParameter(error, "error");
                    IOperationCallback<CONV_TYPE> iOperationCallback = callback;
                    PigeonError.Companion.getClass();
                    iOperationCallback.onFail(PigeonError.Companion.LIZJ(error));
                }

                @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyCallback
                public final void onSuccess(IMProxyConversation iMProxyConversation) {
                    IMProxyConversation result = iMProxyConversation;
                    Intrinsics.checkNotNullParameter(result, "result");
                    IConversationModel iConversationModelMapConversation = this.LIZ.LIZLLL.mapConversation(result);
                    if (iConversationModelMapConversation != null) {
                        callback.onSuccess(iConversationModelMapConversation);
                        if (Unit.INSTANCE != null) {
                            return;
                        }
                    }
                    callback.onFail(PigeonError.Companion.createFromErrorMsg$default(PigeonError.Companion, 10500, "map Conversation return null", null, 4, null));
                }

                /* JADX WARN: Multi-variable type inference failed */
                {
                    this.LIZ = this;
                }
            });
        }
    }
}
