package X;

import Y.ACListenerS43S0100000_6;
import android.text.TextUtils;
import android.widget.TextView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.user.IUser;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.broadcast.preview.StartLiveViewModel;
import com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget;
import com.bytedance.android.live.broadcast.preview.base.IPreviewWidget;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.foundation.IHostContext;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.ss.android.ugc.aweme.R;
import kotlin.Lazy;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.0BVk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C293450BVk extends AbsPreviewWidget {

    /* renamed from: t, reason: collision with root package name */
    public static final /* synthetic */ KProperty<Object>[] f1406t;
    public final Lazy p = IPreviewWidget.DefaultImpls.LIZIZ(this, StartLiveViewModel.class);
    public String q = "";
    public boolean r;
    public boolean s;

    @Override // com.bytedance.android.live.broadcast.preview.base.IPreviewWidget
    public final String LLIZ() {
        return "PreviewLocationWidgetV0";
    }

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d3896;
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C293450BVk.class, "startLiveViewModel", "getStartLiveViewModel()Lcom/bytedance/android/live/broadcast/preview/StartLiveViewModel;", 0);
        Reflection.property1(propertyReference1Impl);
        f1406t = new KProperty[]{propertyReference1Impl};
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onCreate() {
        IUser currentUser;
        Integer numLIZ;
        InterfaceC1485280oe3 interfaceC1485280oe3User;
        String string;
        super.onCreate();
        C933930aIm currentLocation = ((IHostContext) ServiceManager.LJIIJ(IHostContext.class)).getCurrentLocation();
        if (currentLocation != null) {
            boolean zIsEmpty = TextUtils.isEmpty(currentLocation.LIZIZ);
            if (zIsEmpty) {
                string = this.context.getString(R.string.__res_0x7f11947f);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            } else if (!zIsEmpty) {
                string = this.context.getString(R.string.__res_0x7f11969b, currentLocation.LIZIZ);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            } else {
                throw new NoWhenBranchMatchedException();
            }
            this.q = string;
        }
        if (TextUtils.isEmpty(this.q)) {
            String string2 = this.context.getString(R.string.__res_0x7f11947f);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            this.q = string2;
        }
        IUserService iUserService = (IUserService) ServiceManager.getService(IUserService.class);
        if (iUserService != null && (interfaceC1485280oe3User = iUserService.user()) != null) {
            currentUser = interfaceC1485280oe3User.getCurrentUser();
        } else {
            currentUser = null;
        }
        if ((currentUser instanceof User) && ((User) currentUser).getSecret() == 1) {
            this.s = true;
        }
        this.r = false;
        if (C197309121o.LJ(this.context, "android.permission.ACCESS_FINE_LOCATION", "android.permission.ACCESS_COARSE_LOCATION") && (numLIZ = LivePluginProperties.LIVE_PREVIEW_LOCATION_SHOW_STATE.LIZ()) != null && numLIZ.intValue() == 1 && !this.s) {
            zh(true);
            this.r = true;
        } else {
            zh(false);
        }
        if (this.s) {
            this.contentView.setAlpha(0.5f);
        } else {
            this.contentView.setAlpha(1.0f);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.contentView, new ACListenerS43S0100000_6(this, 89));
    }

    public final void zh(boolean z) {
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtXl1;
        if (z) {
            ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id._1h__res_0x7f0ab30b)).setText(this.q);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.pz__res_0x7f0a6a30).setBackgroundResource(R.drawable.__res_0x7f086608);
        } else {
            ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id._1h__res_0x7f0ab30b)).setText(this.context.getResources().getString(R.string.__res_0x7f11969a));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.pz__res_0x7f0a6a30).setBackgroundResource(R.drawable.__res_0x7f086609);
        }
        if (z) {
            PluginProperty<Integer> pluginProperty = LivePluginProperties.LIVE_PREVIEW_LOCATION_SHOW_STATE;
            pluginProperty.getClass();
            C289910BHu.LJ(pluginProperty, 1);
        } else {
            PluginProperty<Integer> pluginProperty2 = LivePluginProperties.LIVE_PREVIEW_LOCATION_SHOW_STATE;
            pluginProperty2.getClass();
            C289910BHu.LJ(pluginProperty2, 0);
        }
        StartLiveViewModel startLiveViewModel = (StartLiveViewModel) IPreviewWidget.DefaultImpls.LIZLLL(this.p, this, f1406t[0]);
        if (startLiveViewModel != null && (interfaceC1162204ZtXl1 = startLiveViewModel.xl1()) != null) {
            interfaceC1162204ZtXl1.setValue(Boolean.valueOf(z));
        }
    }
}
