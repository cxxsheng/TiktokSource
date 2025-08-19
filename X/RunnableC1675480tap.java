package X;

import androidx.lifecycle.LiveData;
import com.ss.android.ugc.aweme.feed.alien_card.template.AlienCardTemplateViewModel;
import com.ss.android.ugc.aweme.feed.alien_card.template.util.AlienCardDeleteType;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.aweme.FeedEventCardInfo;

/* renamed from: X.0tap, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class RunnableC1675480tap implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ AlienCardTemplateViewModel a;
    public final /* synthetic */ Aweme b;

    public RunnableC1675480tap(AlienCardTemplateViewModel alienCardTemplateViewModel, Aweme aweme, AlienCardDeleteType alienCardDeleteType) {
        this.a = alienCardTemplateViewModel;
        this.b = aweme;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String str;
        FeedEventCardInfo feedEventCardInfo;
        LiveData liveData = (LiveData) this.a.d.getValue();
        C1675320taZ c1675320taZ = new C1675320taZ();
        Aweme aweme = this.b;
        c1675320taZ.LIZIZ = aweme;
        if (aweme != null && (feedEventCardInfo = aweme.feedEventCardInfo) != null) {
            str = feedEventCardInfo.businessId;
        } else {
            str = null;
        }
        c1675320taZ.LIZ = str;
        liveData.setValue(c1675320taZ);
    }
}
