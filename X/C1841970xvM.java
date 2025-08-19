package X;

import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.cache.LIRSCache;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.picker.business.datasource.NoSupportPageDataSource;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.AFLambdaS365S0000000_12;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xvM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public class C1841970xvM extends NoSupportPageDataSource<Conversation> {
    @Override // com.ss.android.ugc.aweme.im.picker.business.datasource.NoSupportPageDataSource
    public Object LJIIJJI(Continuation<? super List<? extends Conversation>> continuation) {
        List arrayList;
        List listLIZIZ = ((LIRSCache) C1723450uqC.LIZ().LJIILIIL()).LIZIZ(AFLambdaS365S0000000_12.get$arr$(385));
        if (listLIZIZ == null || (arrayList = CollectionsKt___CollectionsKt.toMutableList((Collection) listLIZIZ)) == null) {
            arrayList = new ArrayList();
        }
        LJIIIIZZ(arrayList);
        return arrayList;
    }

    @Override // X.AbstractC1840950xti
    public final IMContact LJI(Object obj) {
        String nickname;
        Conversation item = (Conversation) obj;
        Intrinsics.checkNotNullParameter(item, "item");
        if (item.isSingleChat()) {
            IMUser iMUserLJIILIIL = ConversationExtKt.LJIILIIL(item, "ShareContactList-RecentDataSource");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("convert#");
            String uid = null;
            if (iMUserLJIILIIL != null) {
                nickname = iMUserLJIILIIL.getNickname();
            } else {
                nickname = null;
            }
            sb.append(nickname);
            sb.append(",uid:");
            if (iMUserLJIILIIL != null) {
                uid = iMUserLJIILIIL.getUid();
            }
            sb.append(uid);
            sb.append('\n');
            IMLog.e("RecentDataSource", StringBuilderCache.release(sb));
            return iMUserLJIILIIL;
        }
        C1839710xri.LIZ.getClass();
        return C1839710xri.LIZIZ(item, true, false);
    }
}
