package X;

import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.im.picker.business.datasource.NoSupportPageDataSource;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xuP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public class C1841380xuP extends NoSupportPageDataSource<IMContact> {
    @Override // X.AbstractC1840950xti
    public final IMContact LJI(Object obj) {
        IMContact item = (IMContact) obj;
        Intrinsics.checkNotNullParameter(item, "item");
        return item;
    }

    @Override // com.ss.android.ugc.aweme.im.picker.business.datasource.NoSupportPageDataSource
    public Object LJIIJJI(Continuation<? super List<? extends IMContact>> continuation) {
        IMContact iMContactLJFF;
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        if (platformAbility.getShare().isSharePanelFlowFollowRecent()) {
            iMContactLJFF = platformAbility.getShare().getSharePanelFlowContact();
        } else {
            iMContactLJFF = platformAbility.getFlowBiz().LJFF();
            if (iMContactLJFF instanceof IMContact) {
            }
            return CollectionsKt__CollectionsKt.emptyList();
        }
        if (iMContactLJFF != null) {
            return CollectionsKt__CollectionsJVMKt.listOf(iMContactLJFF);
        }
        return CollectionsKt__CollectionsKt.emptyList();
    }
}
