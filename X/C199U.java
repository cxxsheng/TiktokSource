package X;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.ies.android.base.runtime.depend.IAppLogDepend;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.199U, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C199U implements InterfaceC1899660zQP {
    public String a = "";
    public String b = "";
    public String c = "";
    public String d = "";
    public String e;
    public String f;

    @Override // X.InterfaceC1899660zQP
    public final boolean LLILII() {
        return false;
    }

    @Override // X.InterfaceC1899660zQP
    public final void hide() {
    }

    @Override // X.InterfaceC1899660zQP
    public final boolean t2() {
        return false;
    }

    @Override // X.InterfaceC1899660zQP
    public final void LJJJIL() {
        IAppLogDepend iAppLogDepend = C1544500qBZ.LIZIZ;
        if (iAppLogDepend != null) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_from", this.c);
            eventMapBuilderNewBuilder.appendParam("group_id", this.a);
            eventMapBuilderNewBuilder.appendParam("author_id", this.b);
            iAppLogDepend.onEventV3Map("show_egg_ad", eventMapBuilderNewBuilder.builder());
        }
    }

    @Override // X.InterfaceC1899660zQP
    public final void LLIILII() {
        IAppLogDepend iAppLogDepend = C1544500qBZ.LIZIZ;
        if (iAppLogDepend != null) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("fail_type", "load_fail");
            eventMapBuilderNewBuilder.appendParam("enter_from", this.c);
            eventMapBuilderNewBuilder.appendParam("group_id", this.a);
            eventMapBuilderNewBuilder.appendParam("author_id", this.b);
            iAppLogDepend.onEventV3Map("show_egg_ad_fail", eventMapBuilderNewBuilder.builder());
        }
    }

    @Override // X.InterfaceC1899660zQP
    public final void O3(View view, View eggLayout) {
        Intrinsics.checkNotNullParameter(eggLayout, "eggLayout");
    }

    @Override // X.InterfaceC1899660zQP
    public final void LLZZLLIL(View eggView, View eggLayout) {
        Intrinsics.checkNotNullParameter(eggView, "eggView");
        Intrinsics.checkNotNullParameter(eggLayout, "eggLayout");
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams((int) (eggLayout.getContext().getResources().getDisplayMetrics().widthPixels * 0.64d), (int) (eggLayout.getContext().getResources().getDisplayMetrics().heightPixels * 0.64d));
        layoutParams.gravity = 17;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(eggView, layoutParams);
    }

    @Override // X.InterfaceC1899660zQP
    public final void j3(int i, View eggView) {
        Intrinsics.checkNotNullParameter(eggView, "eggView");
        if (!TextUtils.isEmpty(this.d)) {
            InterfaceC215339199a interfaceC215339199aLIZ = C199V.LIZ.LIZ();
            HashMap map = new HashMap();
            map.put("enter_from", "non_ad");
            map.put("bundle_biz_id", this.f);
            if (!TextUtils.isEmpty(this.e)) {
                map.put("compliance_data", this.e);
            }
            Context context = eggView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            interfaceC215339199aLIZ.LJ(context, this.d, map);
            IAppLogDepend iAppLogDepend = C1544500qBZ.LIZIZ;
            if (iAppLogDepend != null) {
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("enter_from", this.c);
                eventMapBuilderNewBuilder.appendParam("group_id", this.a);
                eventMapBuilderNewBuilder.appendParam("author_id", this.b);
                eventMapBuilderNewBuilder.appendParam("duration", i);
                iAppLogDepend.onEventV3Map("click_egg_ad", eventMapBuilderNewBuilder.builder());
            }
        }
    }
}
