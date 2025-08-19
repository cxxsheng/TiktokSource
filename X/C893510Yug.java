package X;

import android.text.TextUtils;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.Observer;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.services.IExternalService;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Yug, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C893510Yug extends C1318760kJT {
    public static final /* synthetic */ int i = 0;

    public final C1318760kJT el1(LifecycleOwner lifecycleOwner, Observer observer) {
        fl1(IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).singleCreationService().getLifecycleOwnerCompat(lifecycleOwner), observer);
        return this;
    }

    public final C1318760kJT fl1(LifecycleOwner lifecycleOwner, Observer observer) {
        LifecycleOwner lifecycleOwnerCompat = IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).singleCreationService().getLifecycleOwnerCompat(lifecycleOwner);
        if (!TextUtils.isEmpty("search_fragment_status") && observer != null) {
            NextLiveData<C09BC> nextLiveDataZk1 = Zk1("search_fragment_status");
            if (!this.f || lifecycleOwnerCompat != null) {
                nextLiveDataZk1.observe(lifecycleOwnerCompat, observer, false);
            }
        }
        Intrinsics.checkNotNullExpressionValue(this, "observe(...)");
        return this;
    }
}
