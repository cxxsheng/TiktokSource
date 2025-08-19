package com.bytedance.android.gamecp.business.gamedetail.component.securityinfo;

import X.C19626511jo;
import X.C19626811jr;
import android.net.Uri;
import android.widget.TextView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.gamecp.base.gamedetail.DetailPageViewItemProps;
import com.bytedance.android.gamecp.base.log.GameCPLogger;
import com.bytedance.android.gamecp.business.gamedetail.component.BaseGameDetailWidget;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS453S0000000_39;
import kotlin.jvm.internal.ALambdaS512S0200000_39;
import kotlin.jvm.internal.ALambdaS870S0100000_39;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes35.dex */
public final class GameDetailSecurityInfoWidget extends BaseGameDetailWidget<C19626511jo> {
    public final boolean n;
    public final Lazy o;
    public C19626811jr p;

    @Override // com.bytedance.android.gamecp.business.gamedetail.component.BaseGameDetailWidget, com.bytedance.android.gamecp.business.monitor.widget.BaseMonitorRecyclerItemWidget, com.bytedance.ies.sve_list.RecyclerViewItemWidget, com.bytedance.ies.sve_core.PureWidget, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.gamecp.business.gamedetail.component.BaseGameDetailWidget, com.bytedance.ies.sve_list.RecyclerViewItemWidget, com.bytedance.ies.sve_core.PureWidget
    public final void onMount() {
        super.onMount();
    }

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final void onResume() {
        super.onResume();
    }

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        if (this.n) {
            return R.layout.__res_0x7f0d13df;
        }
        return R.layout.__res_0x7f0d13de;
    }

    public GameDetailSecurityInfoWidget(boolean z) {
        super(null, null, null, 4);
        this.n = z;
        this.o = LazyKt__LazyJVMKt.lazy(new ALambdaS870S0100000_39(this, 116));
    }

    @Override // com.bytedance.android.gamecp.business.gamedetail.component.BaseGameDetailWidget, com.bytedance.android.gamecp.business.monitor.widget.BaseMonitorRecyclerItemWidget, X.InterfaceC19672311rC
    /* renamed from: Kh, reason: merged with bridge method [inline-methods] */
    public final void J4(C19626511jo props) {
        String strLIZIZ;
        Intrinsics.checkNotNullParameter(props, "props");
        super.J4(props);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GameDetailSecurityInfoWidget.onUpdate() id: ");
        sb.append(props.LIZ);
        sb.append(", securityData（");
        sb.append(props.LIZJ.hashCode());
        sb.append("）: ");
        sb.append(props.LIZJ);
        GameCPLogger.LIZ("GameSecurityInfoComponent", StringBuilderCache.release(sb));
        String strLIZIZ2 = props.LIZJ.LIZIZ();
        if (strLIZIZ2 != null && strLIZIZ2.length() != 0 && !StringsKt__StringsKt.isBlank(props.LIZJ.LIZIZ())) {
            strLIZIZ = props.LIZJ.LIZIZ();
        } else {
            strLIZIZ = "反馈与投诉";
        }
        Object value = this.o.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        ((TextView) value).setText(strLIZIZ);
        k2(props, new PropertyReference1Impl() { // from class: com.bytedance.android.gamecp.business.gamedetail.component.securityinfo.GameDetailSecurityInfoWidget$onUpdate$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C19626511jo) obj).LIZJ;
            }
        }, AFLambdaS453S0000000_39.get$arr$(49), new ALambdaS512S0200000_39(this, props, 88));
    }

    @Override // com.bytedance.android.gamecp.business.gamedetail.component.BaseGameDetailWidget
    public final void Ih(boolean z, DetailPageViewItemProps data) {
        Intrinsics.checkNotNullParameter(data, "data");
    }

    public static void Jh(Uri.Builder builder, String str, String str2) {
        if (str2 != null && str2.length() != 0) {
            builder.appendQueryParameter(str, str2);
        }
    }
}
