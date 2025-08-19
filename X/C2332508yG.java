package X;

import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.privacy.model.DataSource;
import com.ss.android.ugc.aweme.privacy.story.data.FriendsDataSource$loadData$2;
import java.util.List;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.BuildersKt;

/* renamed from: X.08yG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public class C2332508yG implements DataSource {
    @Override // com.ss.android.ugc.aweme.privacy.model.DataSource
    public Object loadData(Continuation<? super List<? extends IMUser>> continuation) {
        return BuildersKt.withContext(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), new FriendsDataSource$loadData$2(null), continuation);
    }
}
