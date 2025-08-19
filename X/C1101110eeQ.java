package X;

import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.model.CreateConversationBean;
import com.bytedance.im.core.model.CreateConversationMemberBean;
import com.bytedance.im.core.model.IMError;
import com.ss.android.ecom.pigeon.imcloudproxy.IMProxyCallback;
import com.ss.android.ecom.pigeon.imcloudproxy.IMProxyCreateConversationBean;
import com.ss.android.ecom.pigeon.imcloudproxy.IMProxyCreateConversationMemberBean;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0eeQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1101110eeQ {
    public static final /* synthetic */ int LIZ = 0;

    public static CreateConversationBean LIZ(IMProxyCreateConversationBean bean) {
        Intrinsics.checkNotNullParameter(bean, "bean");
        CreateConversationBean createConversationBean = new CreateConversationBean();
        createConversationBean.inbox = bean.getInbox();
        createConversationBean.conversationType = bean.getConversationType();
        createConversationBean.uniqueId = bean.getUniqueId();
        createConversationBean.ids = bean.getIds();
        createConversationBean.map = bean.getMap();
        createConversationBean.name = bean.getName();
        createConversationBean.avatarUrl = bean.getAvatarUrl();
        createConversationBean.description = bean.getDescription();
        List<IMProxyCreateConversationMemberBean> memberBeanList = bean.getMemberBeanList();
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(memberBeanList, 10));
        for (IMProxyCreateConversationMemberBean proxyCreateModel : memberBeanList) {
            Intrinsics.checkNotNullParameter(proxyCreateModel, "proxyCreateModel");
            arrayList.add(new CreateConversationMemberBean(proxyCreateModel.getUserId(), proxyCreateModel.getBizRole(), proxyCreateModel.getGroupSymbol()));
        }
        createConversationBean.memberBeanList = arrayList;
        return createConversationBean;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.14r3] */
    public static C20435814r3 LIZIZ(final IMProxyCallback callback, final Function1 transformer) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(transformer, "transformer");
        return new IRequestListener<Object>() { // from class: X.14r3
            @Override // com.bytedance.im.core.client.callback.IRequestListener
            public final void onFailure(IMError error) {
                Intrinsics.checkNotNullParameter(error, "error");
                callback.onFailure(new C1867620yaj(error));
            }

            @Override // com.bytedance.im.core.client.callback.IRequestListener
            public final void onSuccess(Object obj) {
                if (obj == null) {
                    return;
                }
                callback.onSuccess(transformer.invoke(obj));
            }
        };
    }
}
