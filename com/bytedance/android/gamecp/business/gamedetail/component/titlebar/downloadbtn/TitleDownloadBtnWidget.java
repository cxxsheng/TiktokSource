package com.bytedance.android.gamecp.business.gamedetail.component.titlebar.downloadbtn;

import X.C19623911jO;
import X.C19624111jQ;
import X.C19626811jr;
import X.C19630511kS;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.ies.sve_list.RecyclerViewItemWidget;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS453S0000000_39;
import kotlin.jvm.internal.ALambdaS923S0100000_39;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;

/* loaded from: classes35.dex */
public final class TitleDownloadBtnWidget extends BaseTitleDownloadBtnWidget<C19630511kS> {
    public final Function1<? super RecyclerViewItemWidget<C19630511kS>, ? extends Object> u;

    @Override // com.bytedance.android.gamecp.business.gamedetail.component.titlebar.downloadbtn.BaseTitleDownloadBtnWidget, com.bytedance.android.gamecp.business.gamedetail.component.BaseGameDetailWidget, com.bytedance.android.gamecp.business.monitor.widget.BaseMonitorRecyclerItemWidget, com.bytedance.ies.sve_list.RecyclerViewItemWidget, com.bytedance.ies.sve_core.PureWidget, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.gamecp.business.gamedetail.component.titlebar.downloadbtn.BaseTitleDownloadBtnWidget
    /* renamed from: Kh, reason: merged with bridge method [inline-methods] */
    public final void vh(C19630511kS props) {
        Intrinsics.checkNotNullParameter(props, "props");
        super.vh(props);
        k2(props, new PropertyReference1Impl() { // from class: com.bytedance.android.gamecp.business.gamedetail.component.titlebar.downloadbtn.TitleDownloadBtnWidget$onUpdate$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C19624111jQ) obj).LIZJ;
            }
        }, AFLambdaS453S0000000_39.get$arr$(49), new ALambdaS923S0100000_39(this, 241));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TitleDownloadBtnWidget(C19623911jO uiStyle, C19626811jr c19626811jr, boolean z, Function1<? super RecyclerViewItemWidget<C19630511kS>, ? extends Object> function1) {
        super(uiStyle, c19626811jr, z, function1);
        Intrinsics.checkNotNullParameter(uiStyle, "uiStyle");
        this.u = function1;
    }
}
