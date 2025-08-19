package com.bytedance.android.gamecp.business.gamedetail.component.layoutcomponent;

import X.C19660911pM;
import X.C19664911q0;
import X.C19665011q1;
import X.C19665511q6;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.base.gamedetail.DetailPageViewItemProps;
import com.bytedance.android.gamecp.base.log.GameCPLogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sve_core.PureWidget;
import com.bytedance.ies.sve_list.RecyclerViewItemWidget;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.AFLambdaS453S0000000_39;
import kotlin.jvm.internal.ALambdaS512S0200000_39;
import kotlin.jvm.internal.ALambdaS923S0100000_39;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;

/* loaded from: classes35.dex */
public abstract class LayoutWidget<P extends DetailPageViewItemProps> extends RecyclerViewItemWidget<C19665511q6<P>> {
    public static final /* synthetic */ int n = 0;
    public final List<PureWidget<DetailPageViewItemProps>> i;
    public final C19660911pM j;
    public final C19664911q0 k;
    public final List<FrameLayout> l;

    /* renamed from: m, reason: collision with root package name */
    public final List<PureWidget<DetailPageViewItemProps>> f5438m;

    public abstract void Ah(List<? extends FrameLayout> list);

    public abstract void Bh(List<? extends FrameLayout> list, List<C19665011q1> list2);

    @Override // com.bytedance.ies.sve_list.RecyclerViewItemWidget, com.bytedance.ies.sve_core.PureWidget, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.ies.sve_list.RecyclerViewItemWidget, com.bytedance.ies.sve_core.PureWidget
    public void onMount() {
        super.onMount();
        Iterator it = ((ArrayList) this.f5438m).iterator();
        while (it.hasNext()) {
            PureWidget pureWidget = (PureWidget) it.next();
            FrameLayout frameLayout = new FrameLayout(this.context);
            ((ArrayList) this.l).add(frameLayout);
            if (pureWidget != null) {
                pureWidget.load(this, null, frameLayout);
            }
        }
        Ah(this.l);
    }

    @Override // X.InterfaceC19672311rC
    /* renamed from: Ch, reason: merged with bridge method [inline-methods] */
    public void J4(C19665511q6<P> props) {
        Intrinsics.checkNotNullParameter(props, "props");
        C19665511q6 c19665511q6 = (C19665511q6) props();
        if (c19665511q6 != null) {
            List<DetailPageViewItemProps> list = c19665511q6.LIZIZ;
            List<DetailPageViewItemProps> list2 = props.LIZIZ;
            try {
                if (list.size() == list2.size()) {
                    int size = list2.size();
                    for (int i = 0; i < size; i++) {
                        int type = list.get(i).getType();
                        int type2 = list2.get(i).getType();
                        if (type != type2) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("do resetChildrenView : oldPropsType=");
                            sb.append(type);
                            sb.append(" newPropsType=");
                            sb.append(type2);
                            GameCPLogger.LIZJ("LayoutWidget", StringBuilderCache.release(sb));
                            PureWidget pureWidget = (PureWidget) ((ArrayList) this.f5438m).get(i);
                            if (pureWidget != null) {
                                pureWidget.unLoad();
                            }
                            FrameLayout frameLayout = (FrameLayout) ((ArrayList) this.l).get(i);
                            if (frameLayout != null) {
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(frameLayout);
                            }
                            PureWidget<DetailPageViewItemProps> pureWidgetLIZIZ = this.j.LIZIZ(list2.get(i).getType(), this.k, null);
                            pureWidgetLIZIZ.load(this, null, (ViewGroup) ((ArrayList) this.l).get(i));
                            ((ArrayList) this.f5438m).set(i, pureWidgetLIZIZ);
                        }
                    }
                }
                Result.m1866constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.g.bu.gam2.com3.lay2.LayoutWidget", "resetChildrenView", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }
        k2(props, new PropertyReference1Impl() { // from class: com.bytedance.android.gamecp.business.gamedetail.component.layoutcomponent.LayoutWidget$onUpdate$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C19665511q6) obj).LIZIZ;
            }
        }, AFLambdaS453S0000000_39.get$arr$(49), new ALambdaS512S0200000_39(props, this, 57));
        k2(props, new PropertyReference1Impl() { // from class: com.bytedance.android.gamecp.business.gamedetail.component.layoutcomponent.LayoutWidget$onUpdate$3
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C19665511q6) obj).LIZJ;
            }
        }, AFLambdaS453S0000000_39.get$arr$(49), new ALambdaS923S0100000_39((LayoutWidget) this, 141));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public LayoutWidget(List<? extends PureWidget<DetailPageViewItemProps>> childWidgetList, C19660911pM componentFactory, C19664911q0 childStyle) {
        super(null, null);
        Intrinsics.checkNotNullParameter(childWidgetList, "childWidgetList");
        Intrinsics.checkNotNullParameter(componentFactory, "componentFactory");
        Intrinsics.checkNotNullParameter(childStyle, "childStyle");
        this.i = childWidgetList;
        this.j = componentFactory;
        this.k = childStyle;
        this.l = new ArrayList();
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(childWidgetList);
        this.f5438m = arrayList;
    }
}
