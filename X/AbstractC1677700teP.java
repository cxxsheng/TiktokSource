package X;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.familiar.friends_story.card.holder.Story2FeedBaseHolder;
import com.ss.android.ugc.aweme.familiar.friends_story.card.quick.Story2ContentRootModule;
import com.ss.android.ugc.aweme.feed.bean.FamiliarFeed;
import com.ss.android.ugc.aweme.feed.quick.common.LegacyParams;
import com.ss.android.ugc.aweme.kiwi.extension.QIManagerBindListener;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* renamed from: X.0teP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public abstract class AbstractC1677700teP extends Story2FeedBaseHolder {
    public QUIManager p;

    public abstract Story2ContentRootModule k2(View view, LegacyParams legacyParams);

    public abstract Class<? extends QUIModule> l2();

    @Override // X.AbstractC1677870teg
    public final void onViewRecycled() throws JSONException {
        Lifecycle lifecycle;
        Fragment fragment = this.b;
        if (fragment != null && (lifecycle = fragment.getLifecycle()) != null) {
            lifecycle.removeObserver(this);
        }
        C1677710teQ c1677710teQ = this.n;
        if (c1677710teQ != null) {
            c1677710teQ.d.setValue(Boolean.TRUE);
        }
        C1677710teQ c1677710teQ2 = this.n;
        if (c1677710teQ2 != null) {
            c1677710teQ2.i = null;
        }
        QUIManager qUIManager = this.p;
        if (qUIManager != null) {
            qUIManager.unbind(l2());
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC1677700teP(InterfaceC972203kL context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.ss.android.ugc.aweme.familiar.friends_story.card.holder.Story2FeedBaseHolder, X.AbstractC1677870teg
    public void i2(int i, FamiliarFeed item) {
        Intrinsics.checkNotNullParameter(item, "item");
        super.i2(i, item);
        System.currentTimeMillis();
        QUIManager qUIManager = this.p;
        if (qUIManager != null) {
            qUIManager.bind(l2(), this.k);
        }
    }

    @Override // X.AbstractC1677870teg
    public final View createView(Context context, LayoutInflater layoutInflater, ViewGroup parent) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(layoutInflater, "layoutInflater");
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflater, R.layout.__res_0x7f0d10df, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        if (this.p == null) {
            this.p = new QUIManager();
        }
        Story2ContentRootModule story2ContentRootModuleK2 = k2(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, new LegacyParams());
        if (story2ContentRootModuleK2 != null) {
            QUIManager qUIManager = this.p;
            if (qUIManager != null) {
                qUIManager.setBindListener(new QIManagerBindListener() { // from class: X.0teS
                    @Override // com.ss.android.ugc.aweme.kiwi.extension.QIManagerBindListener
                    public final void onBindInnerFinish() {
                    }
                });
            }
            QUIManager qUIManager2 = this.p;
            if (qUIManager2 != null) {
                qUIManager2.init((QUIModule) story2ContentRootModuleK2, context, true);
            }
            QUIManager qUIManager3 = this.p;
            if (qUIManager3 != null) {
                qUIManager3.setFragment(this.l);
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
