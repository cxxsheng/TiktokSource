package X;

import com.ss.android.ugc.aweme.im.business.huolongguo.settings.HuolongguoTaskEnterGroupConfig;
import com.ss.android.ugc.aweme.im.business.huolongguo.settings.HuolongguoTaskGroupPanelConfig;
import com.ss.android.ugc.aweme.im.business.huolongguo.settings.IMTaskEnterGroupSettings;
import com.ss.android.ugc.aweme.im.sdk.searchshare.viewmodel.SearchShareListViewModel;
import com.ss.android.ugc.aweme.im.service.model.EnterRelationParams;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.IMConversation;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xwM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1842590xwM extends SearchShareListViewModel {
    @Override // com.ss.android.ugc.aweme.im.sdk.searchshare.viewmodel.SearchShareListViewModel
    public final List<IMContact> ql1(List<IMContact> list) {
        Long lValueOf;
        long jLongValue;
        Intrinsics.checkNotNullParameter(list, "list");
        List<IMContact> listQl1 = super.ql1(list);
        EnterRelationParams enterRelationParams = this.r;
        if (enterRelationParams != null) {
            lValueOf = Long.valueOf(enterRelationParams.M);
        } else {
            lValueOf = null;
        }
        HuolongguoTaskEnterGroupConfig huolongguoTaskEnterGroupConfig = IMTaskEnterGroupSettings.LIZ;
        if (lValueOf != null) {
            jLongValue = lValueOf.longValue();
        } else {
            jLongValue = -1;
        }
        HuolongguoTaskGroupPanelConfig huolongguoTaskGroupPanelConfigLIZJ = IMTaskEnterGroupSettings.LIZJ(Long.valueOf(jLongValue));
        ArrayList arrayList = new ArrayList();
        for (Object obj : listQl1) {
            IMContact iMContact = (IMContact) obj;
            if (!(iMContact instanceof IMConversation) || huolongguoTaskGroupPanelConfigLIZJ.enableByTaskTypeConfig(C1723450uqC.LIZ().LJII(((IMConversation) iMContact).getConversationId()))) {
                arrayList.add(obj);
            }
        }
        return CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList);
    }
}
