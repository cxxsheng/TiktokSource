package X;

import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.IMConversation;
import com.ss.android.ugc.aweme.im.share.api.data.source.ExternalContactData;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* renamed from: X.0FEv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C391060FEv extends AbstractC391050FEu {
    public final List<IMContact> LIZIZ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C391060FEv(List dataList) {
        super("aweme_rec_share");
        Intrinsics.checkNotNullParameter(dataList, "dataList");
        this.LIZIZ = dataList;
    }

    @Override // X.AbstractC391050FEu
    public final List<ExternalContactData> LIZ(boolean z) {
        Long lValueOf;
        IMConversation iMConversation;
        List<IMContact> list = this.LIZIZ;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        for (IMContact iMContact : list) {
            String uidS = iMContact.getUidS();
            Intrinsics.checkNotNullExpressionValue(uidS, "getUidS(...)");
            Long longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(uidS);
            String secUid = iMContact.getSecUid();
            if ((iMContact instanceof IMConversation) && (iMConversation = (IMConversation) iMContact) != null) {
                lValueOf = Long.valueOf(iMConversation.getConversationShortId());
            } else {
                lValueOf = null;
            }
            arrayList.add(new ExternalContactData(null, longOrNull, secUid, lValueOf));
        }
        return arrayList;
    }
}
