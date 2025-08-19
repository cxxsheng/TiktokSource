package X;

import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0tmA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1682510tmA<T> implements Observer {
    public static final C1682510tmA<T> a = new C1682510tmA<>();

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        boolean z;
        Aweme currentAweme;
        Long l = (Long) obj;
        AnonymousClass1477 anonymousClass1477 = AnonymousClass1477.a;
        if (l != null && l.longValue() == 0) {
            z = true;
        } else {
            z = false;
        }
        AnonymousClass1477.v = z;
        Boolean boolValueOf = Boolean.valueOf(AnonymousClass1477.v);
        InterfaceC202552147f interfaceC202552147f = AnonymousClass1477.s;
        if (interfaceC202552147f != null && (currentAweme = interfaceC202552147f.getCurrentAweme()) != null && currentAweme.isLive() && Intrinsics.areEqual(boolValueOf, Boolean.FALSE)) {
            DmtToast.makeNeutralToast(ActivityStack.getTopActivity(), R.string.__res_0x7f113404).show();
        }
    }
}
