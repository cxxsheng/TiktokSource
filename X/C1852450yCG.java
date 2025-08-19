package X;

import android.content.Context;
import androidx.activity.ComponentActivity;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProvider;
import com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.IconInfo;
import com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.RecommendFriendsInfo;
import com.ss.android.ugc.aweme.im.service.vh.component.SkylightVHComponent;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yCG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1852450yCG extends SkylightVHComponent<InterfaceC1852260yBx> implements InterfaceC1852030yBa {
    @Override // X.AbstractC1852350yC6
    public final boolean LJJLL(C0BII c0bii) {
        return true;
    }

    @Override // X.AbstractC1852350yC6
    public final /* bridge */ /* synthetic */ InterfaceC1852290yC0 LJJZ(C0BII c0bii) {
        return null;
    }

    @Override // X.InterfaceC1852030yBa
    public final int LIZLLL() {
        return C1852470yCI.LIZ();
    }

    @Override // X.AbstractC1852350yC6
    public final void LJJLIIIJJIZ() {
        if (LJJLIIIIJ().getContext() instanceof FragmentActivity) {
            Context context = LJJLIIIIJ().getContext();
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            ComponentActivity activity = (ComponentActivity) context;
            Intrinsics.checkNotNullParameter(activity, "activity");
            new ViewModelProvider(activity).get(C0UGW.class);
        }
    }

    @Override // X.InterfaceC1852030yBa
    public final boolean LJJJJLL(Object obj) {
        if (obj != null && (obj instanceof RecommendFriendsInfo) && obj != null && !((RecommendFriendsInfo) obj).f10812t) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC1852030yBa
    public final boolean LJJIJIL(Object obj) {
        boolean z = C963210b40.LIZ;
        if (!C963210b40.LIZ || C963210b40.LIZIZ) {
            return false;
        }
        if (obj instanceof RecommendFriendsInfo) {
            RecommendFriendsInfo recommendFriendsInfo = (RecommendFriendsInfo) obj;
            if (!recommendFriendsInfo.u && !recommendFriendsInfo.f10812t) {
                return false;
            }
            return true;
        }
        if (!(obj instanceof IconInfo)) {
            return false;
        }
        return ((IconInfo) obj).z;
    }
}
