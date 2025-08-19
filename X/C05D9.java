package X;

import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.ss.android.ugc.aweme.R;

/* renamed from: X.05D9, reason: invalid class name */
/* loaded from: classes23.dex */
public final class C05D9 extends LiveRecyclableWidget {
    public HSImageView a;
    public HSImageView b;
    public final boolean c = C1503405np.LIZJ();
    public int d;

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d4370;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onUnload() {
    }

    public C05D9() {
        new SettingKey<Boolean>() { // from class: X.05DA
            {
                Boolean bool = Boolean.FALSE;
            }
        }.getValue();
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onInit(Object[] objArr) {
        this.a = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.wg0);
        this.b = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.we8);
        this.d = C1503405np.LIZ(this.context);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onLoad(Object[] objArr) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        int iLJIIJ;
        int iLJIIJ2;
        LifecycleOwner lifecycleOwner;
        IHostAction iHostAction;
        ViewGroup.LayoutParams layoutParams;
        ViewGroup.MarginLayoutParams marginLayoutParams2;
        int iLJIIJ3;
        ViewGroup.MarginLayoutParams marginLayoutParams3;
        LifecycleOwner lifecycleOwner2;
        IHostAction iHostAction2;
        ViewGroup.LayoutParams layoutParams2 = null;
        if (isScreenPortrait()) {
            HSImageView hSImageView = this.b;
            if (hSImageView != null) {
                UtilityKotlinExtentionsKt.LJIL(hSImageView);
            }
            HSImageView hSImageView2 = this.a;
            if (hSImageView2 != null) {
                layoutParams = hSImageView2.getLayoutParams();
            } else {
                layoutParams = null;
            }
            if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                marginLayoutParams2.height = UtilityKotlinExtentionsKt.LJIIJ(72);
                if (this.c) {
                    iLJIIJ3 = this.d;
                } else {
                    iLJIIJ3 = UtilityKotlinExtentionsKt.LJIIJ(2);
                }
                marginLayoutParams2.topMargin = iLJIIJ3;
                marginLayoutParams2.leftMargin = UtilityKotlinExtentionsKt.LJIIJ(9);
                marginLayoutParams2.rightMargin = UtilityKotlinExtentionsKt.LJIIJ(9);
                HSImageView hSImageView3 = this.a;
                if (hSImageView3 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(hSImageView3, marginLayoutParams2);
                }
                HSImageView hSImageView4 = this.b;
                if (hSImageView4 != null) {
                    layoutParams2 = hSImageView4.getLayoutParams();
                }
                if ((layoutParams2 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams3 = (ViewGroup.MarginLayoutParams) layoutParams2) != null) {
                    marginLayoutParams3.height = UtilityKotlinExtentionsKt.LJIIJ(144);
                    marginLayoutParams3.leftMargin = UtilityKotlinExtentionsKt.LJIIJ(9);
                    marginLayoutParams3.rightMargin = UtilityKotlinExtentionsKt.LJIIJ(6);
                    marginLayoutParams3.bottomMargin = UtilityKotlinExtentionsKt.LJIIJ(52);
                    HSImageView hSImageView5 = this.b;
                    if (hSImageView5 != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(hSImageView5, marginLayoutParams3);
                    }
                    HSImageView hSImageView6 = this.b;
                    if (hSImageView6 != null) {
                        Object obj = this.context;
                        if ((obj instanceof LifecycleOwner) && (lifecycleOwner2 = (LifecycleOwner) obj) != null && (iHostAction2 = (IHostAction) ServiceManager.getService(IHostAction.class)) != null) {
                            iHostAction2.putWatermarkInView(lifecycleOwner2, hSImageView6);
                        }
                    }
                } else {
                    return;
                }
            } else {
                return;
            }
        } else {
            HSImageView hSImageView7 = this.b;
            if (hSImageView7 != null) {
                UtilityKotlinExtentionsKt.LJIJI(hSImageView7);
            }
            HSImageView hSImageView8 = this.a;
            if (hSImageView8 != null) {
                layoutParams2 = hSImageView8.getLayoutParams();
            }
            if ((layoutParams2 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams2) != null) {
                marginLayoutParams.height = UtilityKotlinExtentionsKt.LJIIJ(72);
                marginLayoutParams.topMargin = UtilityKotlinExtentionsKt.LJIIJ(9);
                if (this.c) {
                    iLJIIJ = UtilityKotlinExtentionsKt.LJIIJ(46);
                } else {
                    iLJIIJ = UtilityKotlinExtentionsKt.LJIIJ(56) - this.d;
                }
                marginLayoutParams.leftMargin = iLJIIJ;
                if (this.c) {
                    iLJIIJ2 = UtilityKotlinExtentionsKt.LJIIJ(46);
                } else {
                    iLJIIJ2 = UtilityKotlinExtentionsKt.LJIIJ(56) - this.d;
                }
                marginLayoutParams.rightMargin = iLJIIJ2;
                HSImageView hSImageView9 = this.a;
                if (hSImageView9 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(hSImageView9, marginLayoutParams);
                }
            } else {
                return;
            }
        }
        HSImageView hSImageView10 = this.a;
        if (hSImageView10 != null) {
            Object obj2 = this.context;
            if ((obj2 instanceof LifecycleOwner) && (lifecycleOwner = (LifecycleOwner) obj2) != null && (iHostAction = (IHostAction) ServiceManager.getService(IHostAction.class)) != null) {
                iHostAction.putWatermarkInView(lifecycleOwner, hSImageView10);
            }
        }
    }
}
