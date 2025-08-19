package X;

import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.im.service.model.IMConversation;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* renamed from: X.0xld, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1835940xld {
    public static IMConversation LIZ(C1034400cup item) {
        long jLongValue;
        Intrinsics.checkNotNullParameter(item, "item");
        IMConversation iMConversation = new IMConversation();
        iMConversation.setConversationId(item.LIZ);
        Long longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(item.LIZ);
        if (longOrNull != null) {
            jLongValue = longOrNull.longValue();
        } else {
            jLongValue = 0;
        }
        iMConversation.setConversationShortId(jLongValue);
        iMConversation.setConversationName(item.LIZJ);
        UrlModel urlModel = new UrlModel();
        urlModel.setUrlList(CollectionsKt__CollectionsKt.mutableListOf(item.LIZIZ));
        iMConversation.setConversationAvatar(urlModel);
        long j = item.LJ;
        if (j == null) {
            j = 0L;
        }
        iMConversation.setSelectTime(j);
        return iMConversation;
    }
}
