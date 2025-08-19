package X;

import android.content.Context;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIMust;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Cci, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public class C2238531Cci extends QPresenter implements QIMust {
    public boolean a;
    public boolean b;
    public C1656140t5d c;
    public Context d;
    public View e;
    public C2238431CcY f;

    public void initView(View rootView) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QIMust
    public final void mustUnbind() {
    }

    public void observeVM(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
    }

    public void unBind() {
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        super.onUnBind();
        unBind();
        EventBusWrapper.unregister(this);
    }

    public void T(C1656140t5d c1656140t5d) {
        if (hasBind()) {
            unBind();
        }
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        C1656140t5d c1656140t5d;
        C1656140t5d c1656140t5d2;
        Fragment fragment;
        Fragment fragment2;
        if (qModel == null) {
            return;
        }
        if ((qModel instanceof C1656140t5d) && (c1656140t5d = (C1656140t5d) qModel) != null) {
            this.c = c1656140t5d;
            Fragment fragment3 = c1656140t5d.a;
            if (fragment3 != null && fragment3.getActivity() != null && (c1656140t5d2 = this.c) != null && (fragment = c1656140t5d2.a) != null) {
                this.f = (C2238431CcY) ViewModelProviders.of(fragment).get(C2238431CcY.class);
                Intrinsics.checkNotNull(qModel, "null cannot be cast to non-null type com.ss.android.ugc.aweme.forward.editdialog.quick.common.QuickShareItemParam");
                this.c = (C1656140t5d) qModel;
                this.d = getQContext().context();
                this.e = getView();
                if (!this.b) {
                    this.b = true;
                    initView(getView());
                }
                System.currentTimeMillis();
                T(this.c);
                if (!this.a) {
                    this.a = true;
                    C1656140t5d c1656140t5d3 = this.c;
                    if (c1656140t5d3 != null && (fragment2 = c1656140t5d3.a) != null) {
                        observeVM(fragment2);
                        return;
                    }
                    return;
                }
                return;
            }
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Item Type Error ");
        sb.append(qModel);
        CrashlyticsWrapper.log("StoryFlow", StringBuilderCache.release(sb));
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QIMust
    public void mustBind(QModel qModel, QUIManager qUIManager) {
        C1656140t5d c1656140t5d;
        if ((qModel instanceof C1656140t5d) && (c1656140t5d = (C1656140t5d) qModel) != null) {
            this.c = c1656140t5d;
        }
    }
}
