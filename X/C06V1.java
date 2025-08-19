package X;

import android.animation.AnimatorSet;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget;
import com.bytedance.android.live.core.utils.LayoutParamExtensionsKt;
import com.bytedance.android.live.room.api.INavigationService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.info.WidgetInfo;
import com.ss.android.ugc.aweme.R;
import io.reactivex.disposables.Disposable;

/* renamed from: X.06V1, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C06V1 extends LiveRecyclableWidget {
    public LinearLayout a;
    public ImageView b;
    public TextView c;
    public TextView d;
    public boolean e;
    public Disposable f;
    public Disposable g;
    public int h;
    public AnimatorSet i;
    public AnimatorSet j;
    public boolean k;

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d4396;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public final void Ig() {
        AnimatorSet animatorSet = this.i;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        AnimatorSet animatorSet2 = this.j;
        if (animatorSet2 != null) {
            animatorSet2.cancel();
        }
        this.i = null;
        this.j = null;
    }

    public final void Jg() {
        Kg();
        LinearLayout linearLayout = this.a;
        if (linearLayout != null) {
            linearLayout.setAlpha(0.0f);
        }
        LinearLayout linearLayout2 = this.a;
        if (linearLayout2 != null) {
            linearLayout2.setVisibility(8);
        }
        this.k = false;
        this.e = false;
        Ig();
        this.dataCenter.lambda$put$1("cmd_official_inspector", new C06V5(2, null));
    }

    public final void Kg() {
        ViewGroup.LayoutParams layoutParams;
        TextView textView = this.c;
        if (textView != null) {
            layoutParams = textView.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.width = -2;
                layoutParams.height = -2;
            }
        } else {
            layoutParams = null;
        }
        TextView textView2 = this.c;
        if (textView2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView2, layoutParams);
        }
        TextView textView3 = this.c;
        if (textView3 != null) {
            textView3.setText("");
        }
        TextView textView4 = this.c;
        if (textView4 != null) {
            textView4.setAlpha(1.0f);
        }
        TextView textView5 = this.c;
        if (textView5 != null) {
            textView5.clearAnimation();
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onUnload() {
        Disposable disposable;
        Disposable disposable2;
        Disposable disposable3 = this.f;
        if ((disposable3 == null || !disposable3.isDisposed()) && (disposable = this.f) != null) {
            disposable.dispose();
        }
        Disposable disposable4 = this.g;
        if ((disposable4 == null || !disposable4.isDisposed()) && (disposable2 = this.g) != null) {
            disposable2.dispose();
        }
        this.e = false;
        this.k = false;
        Ig();
        LinearLayout linearLayout = this.a;
        if (linearLayout != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(linearLayout, null);
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onInit(Object[] objArr) {
        this.a = (LinearLayout) findViewById(R.id.lzk);
        this.b = (ImageView) findViewById(R.id.lzl);
        this.c = (TextView) findViewById(R.id.lzj);
        this.d = (TextView) findViewById(R.id.lzm);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onLoad(Object[] objArr) {
        int contentViewHeight;
        ViewGroup viewGroup = this.containerView;
        if (viewGroup != null) {
            WidgetInfo widgetInfo = getWidgetInfo(((INavigationService) ServiceManager.LJIIJ(INavigationService.class)).getUserInfoWidget());
            if (widgetInfo != null) {
                contentViewHeight = widgetInfo.getContentViewHeight();
            } else {
                contentViewHeight = 156;
            }
            LayoutParamExtensionsKt.LJIILJJIL(contentViewHeight, viewGroup);
        }
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null) {
            dataCenter.observe("cmd_official_inspector", new C06V2(this));
        }
    }
}
