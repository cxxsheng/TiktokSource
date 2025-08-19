package X;

import androidx.fragment.app.Fragment;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ability.interf.IAbility;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenterKt;
import com.ss.android.ugc.aweme.socialnotice.quick.presenter.BaseNoticePresenter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* renamed from: X.0lVu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1364910lVu<T, V> implements ReadOnlyProperty {
    public final /* synthetic */ BaseNoticePresenter a;

    public C1364910lVu(BaseNoticePresenter baseNoticePresenter) {
        this.a = baseNoticePresenter;
    }

    @Override // kotlin.properties.ReadOnlyProperty
    public final Object getValue(Object obj, KProperty kProperty) {
        IAbility iAbilityLJFF;
        Intrinsics.checkNotNullParameter(obj, "<unused var>");
        Intrinsics.checkNotNullParameter(kProperty, "<unused var>");
        Fragment fragment = QPresenterKt.getFragment(this.a);
        if (fragment != null) {
            C788130Up6.LIZ.getClass();
            iAbilityLJFF = C788130Up6.LJFF(InterfaceC1364890lVs.class, fragment);
            if (iAbilityLJFF == null) {
            }
            return iAbilityLJFF;
        }
        iAbilityLJFF = null;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(InterfaceC1364890lVs.class.getSimpleName());
        sb.append(" must be register before getAbility");
        C0H5C.LIZ(StringBuilderCache.release(sb));
        return iAbilityLJFF;
    }
}
