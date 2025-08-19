package X;

import android.content.Context;
import android.graphics.drawable.Animatable;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.ies.android.base.runtime.depend.IAppLogDepend;
import com.facebook.drawee.interfaces.DraweeController;
import com.facebook.drawee.view.DraweeView;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.199T, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C199T implements InterfaceC1899660zQP {
    public String a = "";
    public String b = "";
    public String c = "";
    public String d = "";
    public String e = "";
    public String f = "";
    public String g = "";
    public String h;
    public String i;

    @Override // X.InterfaceC1899660zQP
    public final boolean LLILII() {
        return true;
    }

    @Override // X.InterfaceC1899660zQP
    public final void hide() {
    }

    @Override // X.InterfaceC1899660zQP
    public final boolean t2() {
        return true;
    }

    @Override // X.InterfaceC1899660zQP
    public final void LJJJIL() {
        IAppLogDepend iAppLogDepend = C1544500qBZ.LIZIZ;
        if (iAppLogDepend != null) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("egg_ad_id", this.a);
            eventMapBuilderNewBuilder.appendParam("comment_text", this.b);
            eventMapBuilderNewBuilder.appendParam("scene_id", "1003");
            eventMapBuilderNewBuilder.appendParam("enter_from", this.g);
            eventMapBuilderNewBuilder.appendParam("group_id", this.e);
            eventMapBuilderNewBuilder.appendParam("author_id", this.f);
            iAppLogDepend.onEventV3Map("show_egg_ad", eventMapBuilderNewBuilder.builder());
        }
    }

    @Override // X.InterfaceC1899660zQP
    public final void LLIILII() {
        IAppLogDepend iAppLogDepend = C1544500qBZ.LIZIZ;
        if (iAppLogDepend != null) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("egg_ad_id", this.a);
            eventMapBuilderNewBuilder.appendParam("comment_text", this.b);
            eventMapBuilderNewBuilder.appendParam("scene_id", "1003");
            eventMapBuilderNewBuilder.appendParam("enter_from", this.g);
            eventMapBuilderNewBuilder.appendParam("group_id", this.e);
            eventMapBuilderNewBuilder.appendParam("author_id", this.f);
            eventMapBuilderNewBuilder.appendParam("fail_type", "load_fail");
            iAppLogDepend.onEventV3Map("show_egg_ad_fail", eventMapBuilderNewBuilder.builder());
        }
    }

    @Override // X.InterfaceC1899660zQP
    public final void LLZZLLIL(View eggView, View eggLayout) {
        Intrinsics.checkNotNullParameter(eggView, "eggView");
        Intrinsics.checkNotNullParameter(eggLayout, "eggLayout");
        int i = (int) (eggLayout.getContext().getResources().getDisplayMetrics().widthPixels * 1.0d);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(i, i);
        layoutParams.gravity = 17;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(eggView, layoutParams);
    }

    @Override // X.InterfaceC1899660zQP
    public final void O3(View view, View eggLayout) {
        DraweeController controller;
        Animatable animatable;
        Intrinsics.checkNotNullParameter(eggLayout, "eggLayout");
        eggLayout.setVisibility(8);
        if (view != null) {
            view.setVisibility(8);
            if ((view instanceof SimpleDraweeView) && (controller = ((DraweeView) view).getController()) != null && (animatable = controller.getAnimatable()) != null && animatable.isRunning()) {
                animatable.stop();
            }
        }
    }

    @Override // X.InterfaceC1899660zQP
    public final void j3(int i, View eggView) {
        Intrinsics.checkNotNullParameter(eggView, "eggView");
        if (!TextUtils.isEmpty(this.c) || !TextUtils.isEmpty(this.d)) {
            InterfaceC215339199a interfaceC215339199aLIZ = C199V.LIZ.LIZ();
            Context context = eggView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            if (!interfaceC215339199aLIZ.LIZIZ(context, this.d)) {
                HashMap map = new HashMap();
                map.put("enter_from", "non_ad");
                map.put("bundle_biz_id", this.i);
                if (!TextUtils.isEmpty(this.h)) {
                    map.put("compliance_data", this.h);
                }
                Context context2 = eggView.getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                interfaceC215339199aLIZ.LJ(context2, this.c, map);
            }
            IAppLogDepend iAppLogDepend = C1544500qBZ.LIZIZ;
            if (iAppLogDepend != null) {
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("egg_ad_id", this.a);
                eventMapBuilderNewBuilder.appendParam("comment_text", this.b);
                eventMapBuilderNewBuilder.appendParam("scene_id", "1003");
                eventMapBuilderNewBuilder.appendParam("enter_from", this.g);
                eventMapBuilderNewBuilder.appendParam("group_id", this.e);
                eventMapBuilderNewBuilder.appendParam("author_id", this.f);
                eventMapBuilderNewBuilder.appendParam("duration", i);
                iAppLogDepend.onEventV3Map("click_egg_ad", eventMapBuilderNewBuilder.builder());
            }
        }
    }
}
