package X;

import Y.ACListenerS18S0200000_4;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.user.IUser;
import com.bytedance.android.live.broadcast.api.model.RoomCreateInfo;
import com.bytedance.android.live.broadcast.preview.PreviewWidgetContext;
import com.bytedance.android.live.broadcast.preview.StartLiveViewModel;
import com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget;
import com.bytedance.android.live.broadcast.preview.base.IPreviewWidget;
import com.bytedance.android.live.broadcast.preview.toolbar.PreviewSimpleToolbarItem;
import com.bytedance.android.live.broadcast.toolbar.PreviewToolbarDataContext;
import com.bytedance.android.live.core.utils.ImageUtil;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.ss.android.ugc.aweme.R;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.0Bmb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C302460Bmb extends AbsPreviewWidget {
    public static final /* synthetic */ KProperty<Object>[] w;
    public final String p;
    public final String q;
    public final PreviewToolbarDataContext r;
    public final Integer s;

    /* renamed from: t, reason: collision with root package name */
    public ImageView f1422t;
    public TextView u;
    public final Lazy v;

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d2030;
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.IPreviewWidget
    public final String LLIZ() {
        return this.p;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C302460Bmb.class, "startLiveViewModel", "getStartLiveViewModel()Lcom/bytedance/android/live/broadcast/preview/StartLiveViewModel;", 0);
        Reflection.property1(propertyReference1Impl);
        w = new KProperty[]{propertyReference1Impl};
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onCreate() {
        RoomCreateInfo.ConfigItem configItem;
        super.onCreate();
        this.f1422t = (ImageView) findViewById(R.id._0t2_res_0x7f0aae9d);
        this.u = (TextView) findViewById(R.id._0t5_res_0x7f0aaea0);
        PreviewSimpleToolbarItem previewSimpleToolbarItem = (PreviewSimpleToolbarItem) ((HashMap) this.r.o).get(this.q);
        if (previewSimpleToolbarItem != null && (configItem = previewSimpleToolbarItem.h) != null) {
            Integer num = this.s;
            if (num == null) {
                ImageUtil.LJ(this.f1422t, configItem.d, 0);
            } else {
                ImageView imageView = this.f1422t;
                if (imageView != null) {
                    imageView.setImageResource(num.intValue());
                }
            }
            TextView textView = this.u;
            if (textView != null) {
                textView.setText(configItem.c);
            }
        }
        View view = this.contentView;
        if (view != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS18S0200000_4(previewSimpleToolbarItem, this, 6));
        }
        zh("livesdk_takepage_first_entrance_show");
    }

    public final void zh(String str) {
        IUser currentUser;
        LiveMode value;
        InterfaceC1162204Zt<LiveMode> interfaceC1162204ZtGl1;
        InterfaceC1485280oe3 interfaceC1485280oe3User;
        String lowerCase = this.q.toLowerCase();
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        LiveMode value2 = Jg().gl1().getValue();
        IUserService iUserService = (IUserService) ServiceManager.getService(IUserService.class);
        String userId = null;
        if (iUserService != null && (interfaceC1485280oe3User = iUserService.user()) != null) {
            currentUser = interfaceC1485280oe3User.getCurrentUser();
        } else {
            currentUser = null;
        }
        Pair[] pairArr = new Pair[7];
        pairArr[0] = TuplesKt.to("shoot_way", C1445270nbW.LIZIZ(value2));
        pairArr[1] = TuplesKt.to("live_take_page_type", ((StartLiveViewModel) IPreviewWidget.DefaultImpls.LIZLLL(this.v, this, w[0])).wl1());
        pairArr[2] = TuplesKt.to("event_page", "live_take_page");
        pairArr[3] = TuplesKt.to("entrance_name", lowerCase);
        pairArr[4] = TuplesKt.to("module_name", "bottom_icon");
        PreviewWidgetContext previewWidgetContextJg = Jg();
        if (previewWidgetContextJg != null && (interfaceC1162204ZtGl1 = previewWidgetContextJg.gl1()) != null) {
            value = interfaceC1162204ZtGl1.getValue();
        } else {
            value = null;
        }
        pairArr[5] = TuplesKt.to("live_type", C1444670naY.LIZJ(value));
        if (currentUser != null) {
            userId = currentUser.getUserId();
        }
        pairArr[6] = TuplesKt.to("anchor_id", userId);
        C2359291HGy.LIZLLL().sendLogAsync(str, MapsKt__MapsKt.hashMapOf(pairArr), new Object[0]);
    }

    public C302460Bmb(String TAG, String toolbarItemName, PreviewToolbarDataContext previewToolbarContext, Integer num) {
        Intrinsics.checkNotNullParameter(TAG, "TAG");
        Intrinsics.checkNotNullParameter(toolbarItemName, "toolbarItemName");
        Intrinsics.checkNotNullParameter(previewToolbarContext, "previewToolbarContext");
        this.p = TAG;
        this.q = toolbarItemName;
        this.r = previewToolbarContext;
        this.s = num;
        this.v = IPreviewWidget.DefaultImpls.LIZIZ(this, StartLiveViewModel.class);
    }
}
