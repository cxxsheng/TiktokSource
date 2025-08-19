package com.bytedance.android.gamecp.business.gamedetail.component.bottombar;

import X.C19622511jA;
import X.C19626811jr;
import X.C19634111l2;
import X.C19660911pM;
import X.C19669511qk;
import X.C19669711qm;
import X.C19669911qo;
import X.InterfaceC19673611rP;
import X.InterfaceC19675511ri;
import X.InterfaceC673990QPa;
import X.ViewTreeObserverOnGlobalLayoutListenerC19669611ql;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.base.gamedetail.DetailPageViewItemProps;
import com.bytedance.android.gamecp.business.gamedetail.component.bottombar.BottomContainerWidget;
import com.bytedance.android.gamecp.business.gamedetail.component.lynx.GameDetailLynxWidget;
import com.bytedance.ies.sve_core.PureWidget;
import com.bytedance.ies.sve_core.Store;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS453S0000000_39;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes35.dex */
public final class BottomContainerWidget extends PureWidget<C19669711qm> {
    public final C19660911pM c;
    public final Function1<InterfaceC19675511ri, Unit> d;
    public final ViewGroup.LayoutParams e;
    public final Map<String, View> f;
    public String g;
    public final ViewTreeObserverOnGlobalLayoutListenerC19669611ql h;

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d1356;
    }

    @Override // com.bytedance.ies.sve_core.PureWidget, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.ies.sve_core.PureWidget
    public final void onUnMount() {
        super.onUnMount();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(this.contentView.getViewTreeObserver(), this.h);
        ((LinkedHashMap) this.f).clear();
    }

    @Override // com.bytedance.ies.sve_core.PureWidget
    public final void onMount() {
        super.onMount();
        ViewGroup.LayoutParams layoutParams = this.e;
        if (layoutParams != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.contentView, layoutParams);
        }
        C19669911qo c19669911qo = C19669911qo.LIZIZ;
        Ig(c19669911qo, BottomContainerWidgetKt.LIZ, new C19669511qk(false, null, null, false, null, new LinkedHashMap()));
        connectStore(c19669911qo, null, AFLambdaS453S0000000_39.get$arr$(7));
        TimonTransmit.android_view_View_post(this.contentView, new Runnable() { // from class: X.11qn
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.obtainStore().Yk1(C19669911qo.LIZIZ, new C19670311qs(this.a.contentView.getHeight()));
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(this.contentView.getViewTreeObserver(), this.h);
    }

    @Override // X.InterfaceC19672311rC
    public final void J4(InterfaceC673990QPa interfaceC673990QPa) {
        ViewGroup viewGroup;
        JSONObject jSONObject;
        InterfaceC19673611rP<P> interfaceC19673611rPLoad;
        GameDetailLynxWidget gameDetailLynxWidget;
        C19669711qm props = (C19669711qm) interfaceC673990QPa;
        Intrinsics.checkNotNullParameter(props, "props");
        View view = this.contentView;
        if ((view instanceof ViewGroup) && (viewGroup = (ViewGroup) view) != null) {
            boolean zAreEqual = Intrinsics.areEqual(this.g, props.LIZIZ);
            String str = props.LIZIZ;
            this.g = str;
            if (props.LIZ && props.LIZLLL) {
                if (!zAreEqual) {
                    if (str != null && (jSONObject = props.LIZJ) != null) {
                        if (viewGroup.getChildCount() > 0) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroup);
                        }
                        if (this.f.containsKey(str)) {
                            viewGroup.addView((View) ((LinkedHashMap) this.f).get(str));
                            return;
                        }
                        DetailPageViewItemProps detailPageViewItemPropsLJFF = this.c.LJFF(str, jSONObject, null, (C19626811jr) C19622511jA.LIZ(this, C19634111l2.LIZIZ), false, 0);
                        if (detailPageViewItemPropsLJFF == null) {
                            return;
                        }
                        PureWidget<DetailPageViewItemProps> pureWidgetLIZJ = this.c.LIZJ(str);
                        if ((pureWidgetLIZJ instanceof GameDetailLynxWidget) && (gameDetailLynxWidget = (GameDetailLynxWidget) pureWidgetLIZJ) != null) {
                            gameDetailLynxWidget.r = 0;
                        }
                        if (pureWidgetLIZJ != null && (interfaceC19673611rPLoad = pureWidgetLIZJ.load(this, null, viewGroup)) != 0) {
                            interfaceC19673611rPLoad.update(detailPageViewItemPropsLJFF);
                        }
                        if (viewGroup.getChildCount() < 1) {
                            return;
                        }
                        this.f.put(str, viewGroup.getChildAt(0));
                        return;
                    }
                    if (viewGroup.getChildCount() > 0) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroup);
                    }
                    this.g = null;
                    return;
                }
                return;
            }
            if (viewGroup.getChildCount() > 0) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroup);
            }
            this.g = null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v4, types: [X.11ql] */
    public BottomContainerWidget(C19660911pM componentFactory, Function1<? super InterfaceC19675511ri, Unit> notifyHeightEvent, ViewGroup.LayoutParams layoutParams) {
        super(null);
        Intrinsics.checkNotNullParameter(componentFactory, "componentFactory");
        Intrinsics.checkNotNullParameter(notifyHeightEvent, "notifyHeightEvent");
        this.c = componentFactory;
        this.d = notifyHeightEvent;
        this.e = layoutParams;
        this.f = new LinkedHashMap();
        this.h = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.11ql
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public final void onGlobalLayout() {
                Integer num;
                Store storeObtainStore = this.a.obtainStore();
                C19669911qo c19669911qo = C19669911qo.LIZIZ;
                C19669511qk c19669511qk = (C19669511qk) storeObtainStore.Zk1();
                if (c19669511qk != null && (num = c19669511qk.LJ) != null) {
                    int iIntValue = num.intValue();
                    int height = this.a.contentView.getHeight();
                    this.a.obtainStore().Yk1(c19669911qo, new C19670311qs(height));
                    if (this.a.props() != null) {
                        BottomContainerWidget bottomContainerWidget = this.a;
                        if (iIntValue != height) {
                            bottomContainerWidget.d.invoke(new C1758350vkU(height));
                        }
                    }
                }
            }
        };
    }
}
