package X;

import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelProviders;
import androidx.lifecycle.viewmodel.CreationExtras;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.watchlater.network.model.request.FilterType;
import com.ss.android.ugc.aweme.watchlater.vm.dataflow.WatchLaterDataFlow;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;

/* renamed from: X.0Lz9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C565040Lz9 {
    public static WatchLaterDataFlow LIZ(FragmentActivity fragmentActivity, final List list, final int i, final int i2, int i3) {
        final C564890Lyu config;
        if ((i3 & 2) != 0) {
            list = null;
        }
        if ((i3 & 4) != 0) {
            config = new C564890Lyu(0);
        } else {
            config = null;
        }
        if ((i3 & 8) != 0) {
            i = FilterType.ITEM_DURATION.getValue();
        }
        if ((i3 & 16) != 0) {
            i2 = 0;
        }
        Intrinsics.checkNotNullParameter(config, "config");
        if (fragmentActivity == null) {
            return null;
        }
        return (WatchLaterDataFlow) ViewModelProviders.of(fragmentActivity, new ViewModelProvider.Factory(list, config, i, i2) { // from class: X.0LzA
            public final List<Aweme> a;
            public final C564890Lyu b;
            public final int c;
            public final int d;

            @Override // androidx.lifecycle.ViewModelProvider.Factory
            public final /* synthetic */ ViewModel create(Class cls, CreationExtras creationExtras) {
                return ViewModelProvider.Factory.CC.$default$create(this, cls, creationExtras);
            }

            @Override // androidx.lifecycle.ViewModelProvider.Factory
            public final /* synthetic */ ViewModel create(KClass kClass, CreationExtras creationExtras) {
                return ViewModelProvider.Factory.CC.$default$create(this, kClass, creationExtras);
            }

            @Override // androidx.lifecycle.ViewModelProvider.Factory
            public final <T extends ViewModel> T create(Class<T> modelClass) {
                Intrinsics.checkNotNullParameter(modelClass, "modelClass");
                return new WatchLaterDataFlow(this.a, this.b, this.c, this.d);
            }

            /* JADX WARN: Multi-variable type inference failed */
            {
                Intrinsics.checkNotNullParameter(config, "config");
                this.a = list;
                this.b = config;
                this.c = i;
                this.d = i2;
            }
        }).get(WatchLaterDataFlow.class);
    }
}
