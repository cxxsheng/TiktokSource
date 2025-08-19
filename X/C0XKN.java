package X;

import androidx.fragment.app.FragmentActivity;
import com.bytedance.ies.ezlist.EzListConfig;
import com.bytedance.ies.ezlist.adapter.EzListAdapter;
import com.ss.android.ugc.aweme.setting.newprivacylist.PrivacyListFooterViewHolder;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XKN, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0XKN extends EzListAdapter<Long, C0XKL> {

    /* renamed from: m, reason: collision with root package name */
    public final C0XKK f2437m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0XKN(C0XKK vm, FragmentActivity activity) {
        super(new EzListConfig(new C847730X7g(3), null, PrivacyListFooterViewHolder.class, null, null, null, null, 122), activity);
        Intrinsics.checkNotNullParameter(vm, "vm");
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.f2437m = vm;
    }
}
