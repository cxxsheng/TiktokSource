package X;

import android.view.View;
import com.ss.android.ugc.aweme.base.SearchCardParams;
import com.ss.android.ugc.aweme.base.experiment.SearchQuickLiveDataOpt;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Y5K, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0Y5K {
    public static final <T> QLiveData<T> LIZ() {
        if (SearchQuickLiveDataOpt.LIZIZ) {
            return new C1184770gpM();
        }
        return new QLiveData<>();
    }

    public static final void LIZIZ(QUIManager uiManager, QUIModule uiModule, SearchCardParams searchCardParams) {
        Intrinsics.checkNotNullParameter(uiModule, "uiModule");
        Intrinsics.checkNotNullParameter(uiManager, "uiManager");
        if (QUIModule.visibility$default(uiModule, null, 1, null) != 8) {
            QIPresenter qIPresenterPresenter = uiModule.presenter();
            if (qIPresenterPresenter != null) {
                View view = uiModule.getView();
                Intrinsics.checkNotNull(view);
                qIPresenterPresenter.bind(searchCardParams, view, uiManager);
            }
            if (uiModule.getSubModules() != null) {
                List<QUIModule> subModules = uiModule.getSubModules();
                Intrinsics.checkNotNull(subModules);
                Iterator<QUIModule> it = subModules.iterator();
                while (it.hasNext()) {
                    LIZIZ(uiManager, it.next(), searchCardParams);
                }
            }
        }
    }
}
