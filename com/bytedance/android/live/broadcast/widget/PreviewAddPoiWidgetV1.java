package com.bytedance.android.live.broadcast.widget;

import X.C1442220nWb;
import X.C1442230nWc;
import X.C1621630sBy;
import X.C197309121o;
import X.C289910BHu;
import X.C933930aIm;
import Y.ACListenerS41S0100000_3;
import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.broadcast.preview.StartLiveViewModel;
import com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget;
import com.bytedance.android.live.broadcast.preview.base.IPreviewWidget;
import com.bytedance.android.live.broadcast.view.PreviewAddPoiSelectDialog;
import com.bytedance.android.live.core.utils.kt.DataContextExtensionKt;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IHostBusiness;
import com.bytedance.android.livehostapi.foundation.IHostContext;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS328S0000000_30;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes25.dex */
public class PreviewAddPoiWidgetV1 extends AbsPreviewWidget {
    public static final /* synthetic */ KProperty<Object>[] r;
    public final Lazy p = IPreviewWidget.DefaultImpls.LIZIZ(this, StartLiveViewModel.class);
    public final Lazy q = LazyKt__LazyJVMKt.lazy(AFLambdaS328S0000000_30.get$arr$(189));

    public String LLIZ() {
        return "PreviewLocationWidgetV1";
    }

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public int getLayoutId() {
        return R.layout.__res_0x7f0d38a1;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.android.logsdk.collect.data.ITrackData
    public final String getSpm() {
        return "a100.a100.a174";
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public final StartLiveViewModel Dh() {
        return (StartLiveViewModel) IPreviewWidget.DefaultImpls.LIZLLL(this.p, this, r[0]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(PreviewAddPoiWidgetV1.class, "startLiveViewModel", "getStartLiveViewModel()Lcom/bytedance/android/live/broadcast/preview/StartLiveViewModel;", 0);
        Reflection.property1(propertyReference1Impl);
        r = new KProperty[]{propertyReference1Impl};
    }

    public int Ch() {
        Integer numLIZ = LivePluginProperties.LIVE_PREVIEW_LOCATION_SHOW_STATE.LIZ();
        Intrinsics.checkNotNullExpressionValue(numLIZ, "getValue(...)");
        return numLIZ.intValue();
    }

    public static String Bh() {
        String str;
        C933930aIm currentLocation = ((IHostContext) ServiceManager.LJIIJ(IHostContext.class)).getCurrentLocation();
        if (currentLocation != null && (str = currentLocation.LIZIZ) != null && str.length() > 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append(" | ");
            String strRelease = StringBuilderCache.release(sb);
            if (strRelease != null) {
                return strRelease;
            }
        }
        return "";
    }

    public PreviewAddPoiSelectDialog Ah() {
        C1442230nWc c1442230nWc = PreviewAddPoiSelectDialog.Companion;
        Context context = this.context;
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
        Activity activity = (Activity) context;
        StartLiveViewModel startLiveViewModel = Dh();
        c1442230nWc.getClass();
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(startLiveViewModel, "startLiveViewModel");
        PreviewAddPoiSelectDialog previewAddPoiSelectDialog = new PreviewAddPoiSelectDialog();
        previewAddPoiSelectDialog.setActivity(activity);
        previewAddPoiSelectDialog.setStartLiveViewModel(startLiveViewModel);
        return previewAddPoiSelectDialog;
    }

    public final boolean zh() {
        if (C1442220nWb.LIZ.getValue().booleanValue()) {
            if (Ch() == 1) {
                return true;
            }
            return false;
        }
        if (C197309121o.LJ(this.context, "android.permission.ACCESS_FINE_LOCATION") && Ch() == 1) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onCreate() {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        super.onCreate();
        View view = this.contentView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = null;
        if (view != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.t_q);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        TextView textView = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        if (textView != null) {
            textView.setMaxEms(5);
        }
        PluginProperty<Boolean> pluginProperty = LivePluginProperties.LIVE_PREVIEW_LOCATION_CLOSED_ACTIVELY;
        Boolean bool = Boolean.FALSE;
        pluginProperty.getClass();
        C289910BHu.LJ(pluginProperty, bool);
        Eh(false);
        ((IHostBusiness) ServiceManager.LJIIJ(IHostBusiness.class)).resetPoiMemoryPoiDetailData();
        if (zh()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(Bh());
            sb.append(C1621630sBy.LJJIII(R.string.__res_0x7f11969c));
            String strRelease = StringBuilderCache.release(sb);
            View view2 = this.contentView;
            if (view2 != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.t_q);
            }
            TextView textView2 = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
            if (textView2 != null) {
                textView2.setText(strRelease);
            }
        } else {
            View view3 = this.contentView;
            if (view3 != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.t_q);
            }
            TextView textView3 = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
            if (textView3 != null) {
                textView3.setText((String) this.q.getValue());
            }
        }
        ViewGroup viewGroup = this.containerView;
        if (viewGroup != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewGroup, new ACListenerS41S0100000_3(this, 28));
        }
        Eh(false);
        DataContextExtensionKt.LIZ(Dh().Hl1(), new ALambdaS914S0100000_30(this, 355));
    }

    public void Eh(boolean z) {
        PluginProperty<Boolean> pluginProperty = LivePluginProperties.LIVE_PREVIEW_POI_ADD_STATE;
        Boolean boolValueOf = Boolean.valueOf(z);
        pluginProperty.getClass();
        C289910BHu.LJ(pluginProperty, boolValueOf);
    }
}
