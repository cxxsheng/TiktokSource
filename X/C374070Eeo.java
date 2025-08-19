package X;

import X.InterfaceC374080Eep;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import com.ss.android.ugc.aweme.kiwi.state.StateRepository$observePartOfState$1;
import com.ss.android.ugc.aweme.kiwi.state.StateRepository$observePartOfState$2;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

/* renamed from: X.0Eeo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C374070Eeo<S extends InterfaceC374080Eep> {
    public final C374090Eeq<S> LIZ;

    public C374070Eeo(S initialState, CoroutineScope coroutinesScope) {
        Intrinsics.checkNotNullParameter(initialState, "initialState");
        Intrinsics.checkNotNullParameter(coroutinesScope, "coroutinesScope");
        this.LIZ = new C374090Eeq<>(initialState, coroutinesScope);
    }

    public final void LIZ(LifecycleOwner lifecycleOwner, Lifecycle.State repeatOnLifecycleState, PropertyReference1Impl prop1, Function2 action) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(repeatOnLifecycleState, "repeatOnLifecycleState");
        Intrinsics.checkNotNullParameter(prop1, "prop1");
        Intrinsics.checkNotNullParameter(action, "action");
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(lifecycleOwner), null, null, new StateRepository$observePartOfState$1(lifecycleOwner, repeatOnLifecycleState, this, prop1, action, null), 3, null);
    }

    public final void LIZIZ(LifecycleOwner lifecycleOwner, Lifecycle.State repeatOnLifecycleState, PropertyReference1Impl prop1, PropertyReference1Impl prop2, Function3 action) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(repeatOnLifecycleState, "repeatOnLifecycleState");
        Intrinsics.checkNotNullParameter(prop1, "prop1");
        Intrinsics.checkNotNullParameter(prop2, "prop2");
        Intrinsics.checkNotNullParameter(action, "action");
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(lifecycleOwner), null, null, new StateRepository$observePartOfState$2(lifecycleOwner, repeatOnLifecycleState, this, prop1, prop2, action, null), 3, null);
    }
}
