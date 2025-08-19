package X;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdkapi.room.handler.viewinterface.Rect;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.19Gc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21552319Gc extends AbstractC19830312ba {
    public InterfaceC21553719Gq a;
    public View b;

    @Override // com.bytedance.android.livesdkapi.room.handler.viewinterface.IBaseExternalButton
    public final String getTargetButtonName() {
        return "COMMERCE_LIVE_AD";
    }

    @Override // com.bytedance.android.livesdkapi.room.handler.viewinterface.IExternalButton, X.InterfaceC1447650nfM
    public final void onUnload() {
    }

    @Override // com.bytedance.android.livesdkapi.room.handler.viewinterface.IExternalButton, X.InterfaceC1447650nfM
    public final View getView() {
        View view = this.b;
        if (view == null) {
            return this.a.getView();
        }
        return view;
    }

    @Override // com.bytedance.android.livesdkapi.room.handler.viewinterface.IExternalButton, X.InterfaceC1447650nfM
    public final void onLoad() {
        this.b = this.a.getView();
    }

    @Override // com.bytedance.android.livesdkapi.room.handler.viewinterface.IExternalButton
    public final boolean onTriggerAnimation(long j) {
        InterfaceC21553119Gk interfaceC21553119GkLIZ;
        InterfaceC21553719Gq interfaceC21553719Gq = this.a;
        if (interfaceC21553719Gq != null && (interfaceC21553119GkLIZ = interfaceC21553719Gq.LIZ()) != null) {
            return interfaceC21553119GkLIZ.onTriggerAnimation(j);
        }
        return false;
    }

    @Override // X.AbstractC19830312ba, com.bytedance.android.livesdkapi.room.handler.viewinterface.IExternalButton, X.InterfaceC1447650nfM
    public final void onViewWillAttach(Rect viewContainerLayoutParam) {
        ViewGroup viewGroup;
        Intrinsics.checkNotNullParameter(viewContainerLayoutParam, "viewContainerLayoutParam");
        View view = getView();
        int i = C672070QHq.LIZ;
        Intrinsics.checkNotNullParameter(view, "<this>");
        ViewParent parent = view.getParent();
        if ((parent instanceof ViewGroup) && (viewGroup = (ViewGroup) parent) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, view);
        }
    }

    public C21552319Gc(Context context, C19GV view) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(view, "view");
        this.a = view;
    }
}
