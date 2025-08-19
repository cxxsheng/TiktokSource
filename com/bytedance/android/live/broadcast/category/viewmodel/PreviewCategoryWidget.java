package com.bytedance.android.live.broadcast.category.viewmodel;

import X.C079A;
import X.C1442860nXd;
import X.C1445340nbd;
import X.C1445370nbg;
import X.C1621630sBy;
import X.C289910BHu;
import X.InterfaceC1443210nYC;
import Y.ACListenerS40S0100000_2;
import Y.AObjectS167S0100000_30;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.broadcast.api.model.CategoryNode;
import com.bytedance.android.live.broadcast.api.model.CategoryScene;
import com.bytedance.android.live.broadcast.category.ui.PreviewCategoryDialog;
import com.bytedance.android.live.broadcast.preview.StartLiveEventViewModel;
import com.bytedance.android.live.broadcast.preview.StartLiveViewModel;
import com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget;
import com.bytedance.android.live.broadcast.preview.base.IPreviewWidget;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdkapi.util.InfraKotlinExtsKt;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.jvm.internal.ALambdaS861S0100000_30;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes25.dex */
public abstract class PreviewCategoryWidget extends AbsPreviewWidget {
    public static final /* synthetic */ KProperty<Object>[] w;
    public final CategoryScene p;
    public PreviewCategoryDialog q;
    public final Lazy r;
    public CategoryNode s;

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f5596t;
    public final Lazy u;
    public final Lazy v;

    public void Dh(HashMap<CategoryScene, List<CategoryNode>> map) {
    }

    public abstract void Fh(CategoryNode categoryNode);

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public int getLayoutId() {
        return R.layout.__res_0x7f0d3882;
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public final PreviewCategoryViewModel Ah() {
        return (PreviewCategoryViewModel) this.r.getValue();
    }

    public final StartLiveViewModel Bh() {
        return (StartLiveViewModel) IPreviewWidget.DefaultImpls.LIZLLL(this.f5596t, this, w[0]);
    }

    public final StartLiveEventViewModel Ch() {
        return (StartLiveEventViewModel) IPreviewWidget.DefaultImpls.LIZLLL(this.u, this, w[1]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(PreviewCategoryWidget.class, "mStartLiveViewModel", "getMStartLiveViewModel()Lcom/bytedance/android/live/broadcast/preview/StartLiveViewModel;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(PreviewCategoryWidget.class, "startLiveEventViewModel", "getStartLiveEventViewModel()Lcom/bytedance/android/live/broadcast/preview/StartLiveEventViewModel;", 0);
        Reflection.property1(propertyReference1Impl2);
        w = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public void onCreate() {
        super.onCreate();
        ViewGroup viewGroup = this.containerView;
        if (viewGroup != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewGroup, new ACListenerS40S0100000_2(this, 175));
        }
        Ah().Yk1().observe(this, new AObjectS167S0100000_30(this, 7));
        ((LiveData) Ah().c.getValue()).observe(this, new AObjectS167S0100000_30(this, 8));
        if (C1445370nbg.LIZ.getValue().booleanValue() && this.p == CategoryScene.GAME) {
            Jg().bl1(new ALambdaS914S0100000_30(this, 109));
            return;
        }
        InterfaceC1443210nYC interfaceC1443210nYC = this.d;
        if (interfaceC1443210nYC instanceof C1442860nXd) {
            Intrinsics.checkNotNull(interfaceC1443210nYC, "null cannot be cast to non-null type com.bytedance.android.live.broadcast.widget.config.PreviewLiveTagModel");
            this.s = ((C1442860nXd) interfaceC1443210nYC).LIZJ;
        }
        Fh(this.s);
    }

    public void zh(CategoryScene categoryScene) {
        ((C1445340nbd) this.v.getValue()).LIZIZ(categoryScene);
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget
    public final void Ig(int i) {
        if (i != 0) {
            ViewGroup containerView = this.containerView;
            Intrinsics.checkNotNullExpressionValue(containerView, "containerView");
            UtilityKotlinExtentionsKt.LJIJI(containerView);
        } else {
            ViewGroup containerView2 = this.containerView;
            Intrinsics.checkNotNullExpressionValue(containerView2, "containerView");
            UtilityKotlinExtentionsKt.LJIL(containerView2);
        }
    }

    public PreviewCategoryWidget(CategoryScene mCategoryScene) {
        Intrinsics.checkNotNullParameter(mCategoryScene, "mCategoryScene");
        this.p = mCategoryScene;
        this.r = InfraKotlinExtsKt.mainThreadLazy(new ALambdaS861S0100000_30(this, 108));
        this.f5596t = IPreviewWidget.DefaultImpls.LIZIZ(this, StartLiveViewModel.class);
        this.u = IPreviewWidget.DefaultImpls.LIZIZ(this, StartLiveEventViewModel.class);
        this.v = InfraKotlinExtsKt.mainThreadLazy(new ALambdaS861S0100000_30(this, 109));
    }

    public void Eh(CategoryNode categoryNode) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        if (categoryNode == null) {
            return;
        }
        View view = this.contentView;
        if (view != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.c8i);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        TextView textView = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        if (textView != null) {
            textView.setText(categoryNode.title);
        }
        if ((categoryNode.isOtherCategory && C079A.LIZ()) || Intrinsics.areEqual(Ah().cl1().getValue(), Boolean.FALSE)) {
            return;
        }
        PreviewCategoryDialog previewCategoryDialog = this.q;
        if (previewCategoryDialog != null) {
            previewCategoryDialog.dismiss();
        }
        this.q = null;
    }

    public final void Hh(Integer num) {
        CategoryNode value;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        if (num != null && num.intValue() == 2 && (value = Bh().kl1().getValue()) != null) {
            Bh().ll1().setValue(null);
            View view = this.contentView;
            if (view != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.c8i);
            } else {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
            }
            TextView textView = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
            if (textView != null) {
                textView.setText(C1621630sBy.LJJIII(R.string.__res_0x7f11aed2));
            }
            List<CategoryNode> value2 = Ah().Zk1().getValue();
            ArrayList arrayList = new ArrayList();
            if (value2 != null) {
                for (CategoryNode categoryNode : value2) {
                    if (!Intrinsics.areEqual(categoryNode.categoryId, value.categoryId)) {
                        arrayList.add(categoryNode);
                    }
                }
            }
            PluginProperty<String> pluginProperty = LivePluginProperties.LIVE_BROADCAST_GAME_CATEGORY;
            String json = GsonProtectorUtils.toJson(GsonHelper.get(), arrayList);
            pluginProperty.getClass();
            C289910BHu.LJ(pluginProperty, json);
            Ah().Zk1().postValue(arrayList);
        }
        if (!NetworkUtils.isNetworkAvailable(this.context)) {
            ToastUtil.centerToast(R.string.__res_0x7f119117);
            return;
        }
        if (this.context instanceof FragmentActivity) {
            PreviewCategoryDialog previewCategoryDialog = this.q;
            if (previewCategoryDialog != null) {
                previewCategoryDialog.dismiss();
                this.q = null;
            }
            PreviewCategoryDialog previewCategoryDialog2 = new PreviewCategoryDialog();
            this.q = previewCategoryDialog2;
            Context context = this.context;
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            FragmentManager supportFragmentManager = ((FragmentActivity) context).getSupportFragmentManager();
            Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
            previewCategoryDialog2.show(supportFragmentManager, "GameCategoryDialog");
        }
    }
}
