package X;

import android.content.Context;
import android.view.ViewGroup;
import com.bytedance.ies.sdk.widgets.DataCenter;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Q20, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0Q20 extends C0Q21 {
    public final ViewGroup LJ;
    public final InterfaceC314510CEk LJFF;
    public final LinkedHashMap<String, C667980Q1x> LJI;

    @Override // X.C0Q21
    public final void LIZJ() {
        super.LIZJ();
        for (C667980Q1x c667980Q1x : this.LJI.values()) {
            Intrinsics.checkNotNullExpressionValue(c667980Q1x, "next(...)");
            c667980Q1x.LIZ("root_widget_destory");
        }
        this.LJI.clear();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0Q20(Context context, DataCenter feedDataCenter, C0Q2G feedInfoProvider, ViewGroup mLinkRootView, InterfaceC314510CEk service) {
        super(context, feedDataCenter, feedInfoProvider);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(feedDataCenter, "feedDataCenter");
        Intrinsics.checkNotNullParameter(feedInfoProvider, "feedInfoProvider");
        Intrinsics.checkNotNullParameter(mLinkRootView, "mLinkRootView");
        Intrinsics.checkNotNullParameter(service, "service");
        this.LJ = mLinkRootView;
        this.LJFF = service;
        this.LJI = new LinkedHashMap<>();
    }
}
