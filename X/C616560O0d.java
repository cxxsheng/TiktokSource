package X;

import androidx.lifecycle.ViewModelProvider;
import com.ss.android.ugc.aweme.kiwi.presenter.QContext;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0O0d, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C616560O0d {
    public static final <T extends QViewModel> T LIZ(QContext qContext, Class<T> clazz, ViewModelProvider.Factory factory) {
        Intrinsics.checkNotNullParameter(qContext, "<this>");
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        Intrinsics.checkNotNullParameter(factory, "factory");
        return (T) new ViewModelProvider(qContext.activity(), factory).get(clazz);
    }
}
