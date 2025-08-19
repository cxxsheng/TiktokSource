package X;

import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenterKt;
import com.ss.android.ugc.aweme.socialnotice.quick.presenter.BaseNoticePresenter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* renamed from: X.0lVx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1364940lVx<T, V> implements ReadOnlyProperty {
    public final /* synthetic */ BaseNoticePresenter a;

    public C1364940lVx(BaseNoticePresenter baseNoticePresenter) {
        this.a = baseNoticePresenter;
    }

    @Override // kotlin.properties.ReadOnlyProperty
    public final Object getValue(Object obj, KProperty kProperty) {
        Intrinsics.checkNotNullParameter(obj, "<unused var>");
        Intrinsics.checkNotNullParameter(kProperty, "<unused var>");
        Fragment fragment = QPresenterKt.getFragment(this.a);
        if (fragment != null) {
            C788130Up6.LIZ.getClass();
            return C788130Up6.LJFF(InterfaceC2241531ChY.class, fragment);
        }
        return null;
    }
}
