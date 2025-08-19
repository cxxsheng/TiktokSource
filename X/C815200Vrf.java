package X;

import androidx.lifecycle.DefaultLifecycleObserver;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.ecom.store.EcomStorePresenter;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Vrf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C815200Vrf implements DefaultLifecycleObserver, ByteXGenericLifecycleObserver {
    public final /* synthetic */ EcomStorePresenter a;

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final /* synthetic */ void onCreate(LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "owner");
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final /* synthetic */ void onDestroy(LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "owner");
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final /* synthetic */ void onPause(LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "owner");
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final /* synthetic */ void onStart(LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "owner");
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final /* synthetic */ void onStop(LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "owner");
    }

    public C815200Vrf(EcomStorePresenter ecomStorePresenter) {
        this.a = ecomStorePresenter;
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final void onResume(LifecycleOwner owner) {
        String aid;
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(owner, "owner");
        if (this.a.f9876t > 0) {
            Long lValueOf = Long.valueOf(System.currentTimeMillis() - this.a.f9876t);
            if (lValueOf.longValue() > 0 && 1 != 0) {
                Pair[] pairArr = new Pair[3];
                pairArr[0] = TuplesKt.to("duration", String.valueOf(lValueOf.longValue()));
                String str = this.a.h;
                String str2 = "";
                if (str == null) {
                    str = "";
                }
                pairArr[1] = TuplesKt.to("enter_from", str);
                Aweme aweme = this.a.LJJIZ().getAweme();
                if (aweme != null && (aid = aweme.getAid()) != null) {
                    str2 = aid;
                }
                pairArr[2] = TuplesKt.to("group_id", str2);
                TrackerAttributionWrapper.mobClickHelperOnEventV3("stay_time_store_entrance", (Map<String, String>) MapsKt__MapsKt.mutableMapOf(pairArr), "com.ss.android.ugc.aweme.feed.ecom.store.EcomStorePresenter", "com.ss.android.ugc.aweme.feed.ecom.store.EcomStorePresenter$lifecycleObserver$1", "onResume", "(Landroidx/lifecycle/LifecycleOwner;)V", "0");
                this.a.f9876t = 0L;
            }
        }
    }
}
