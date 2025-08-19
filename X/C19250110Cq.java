package X;

import android.app.Application;
import android.content.Context;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.viewmodel.CreationExtras;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.pad_impl.channel.common.page.BasePadGridTabFragment;
import com.ss.android.ugc.aweme.pad_impl.channel.viewmodel.ChannelDataViewModel;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;

/* renamed from: X.10Cq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19250110Cq {
    public static ChannelDataViewModel LIZ(BasePadGridTabFragment fragment, final String pageKey, final String str, final boolean z) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(pageKey, "pageKey");
        Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
        Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type android.app.Application");
        final Application application = (Application) applicationContext;
        ChannelDataViewModel channelDataViewModel = (ChannelDataViewModel) new ViewModelProvider(fragment, new ViewModelProvider.Factory(pageKey, str, application, z) { // from class: X.10FY
            public final Application a;
            public final String b;
            public final boolean c;
            public final String d;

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
                Application application2 = this.a;
                return new ChannelDataViewModel(this.b, this.d, application2, this.c);
            }

            {
                Intrinsics.checkNotNullParameter(application, "mApplication");
                Intrinsics.checkNotNullParameter(pageKey, "mParam");
                this.a = application;
                this.b = pageKey;
                this.c = z;
                this.d = str;
            }
        }).get(ChannelDataViewModel.class);
        channelDataViewModel.Zk1(fragment);
        return channelDataViewModel;
    }
}
