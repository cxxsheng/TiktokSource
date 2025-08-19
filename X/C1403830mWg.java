package X;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.ies.ezdatanode.data.DataNodeMutationType;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0mWg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1403830mWg extends AbstractC1403370mVw implements Observer<Pair<? extends String, ? extends InterfaceC1403920mWp<C1402430mUQ>>> {
    @Override // X.AbstractC1403370mVw, X.AbstractC1970207gv, X.InterfaceC1403770mWa
    public final void onCreate(Bundle bundle) {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1403830mWg(C1405340mZ7 mExtHelper) {
        super(mExtHelper);
        Intrinsics.checkNotNullParameter(mExtHelper, "mExtHelper");
    }

    @Override // X.AbstractC1403370mVw
    public final void LLI(LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        LIZ().LJIJJ().observe(lifecycleOwner, this);
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        InterfaceC1403920mWp interfaceC1403920mWp;
        Context context;
        Pair pair = (Pair) obj;
        if (pair != null && (interfaceC1403920mWp = (InterfaceC1403920mWp) pair.getSecond()) != null && interfaceC1403920mWp.getReason() == DataNodeMutationType.REQUEST && LIZ().LJFF("TopListDataNode") == 1 && (context = getContext()) != null) {
            C1119820f8b.LIZ.getClass();
            C1119820f8b.LIZJ(context, "onRefresh moment feed");
        }
    }

    @Override // X.AbstractC1403370mVw, X.AbstractC1970207gv, X.InterfaceC1403770mWa
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        C1119980f8r.LIZ.onWidgetInstalledEvent(requireContext());
    }
}
