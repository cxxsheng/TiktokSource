package X;

import android.content.res.Configuration;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.tetris.layer.LayerContext;
import com.bytedance.android.live.core.utils.ImageLoader;
import com.bytedance.android.live.core.utils.screen.FoldScreenUtils;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.livesdk.chatroom.event.LinkCrossRoomEvent;
import com.bytedance.android.livesdk.chatroom.widget.MiddlewareRoomWidget;
import com.bytedance.android.livesdk.padutils.PadConfigUtils;
import com.bytedance.android.livesdk.utils.OrientationUtils;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05wt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1559605wt extends MiddlewareRoomWidget implements Observer<KVData>, InterfaceC1560705x4 {
    public InterfaceC1558805wl a;
    public InterfaceC1540405tn b;
    public Configuration d;
    public int c = -1;
    public final String e = "SAMSUNG";
    public final String f = "HUAWEI";
    public final String g = "HONOR";

    @Override // com.bytedance.android.livesdk.chatroom.widget.MiddlewareRoomWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.InterfaceC1445020nb7
    public final /* synthetic */ void qh1() {
    }

    public final HSImageView PD0() {
        InterfaceC1558805wl interfaceC1558805wl = this.a;
        if (interfaceC1558805wl != null) {
            return interfaceC1558805wl.PD0();
        }
        return null;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onDestroy() {
        super.onDestroy();
        C1633706Lc.LIZLLL(this);
        LayerContext componentContext = getComponentContext();
        if (componentContext != null) {
            C1572805z1.LJIILL(componentContext, InterfaceC1560705x4.class);
        }
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null) {
            dataCenter.removeObserver(this);
        }
        this.b = null;
        this.a = null;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onCreate() {
        super.onCreate();
        C1633706Lc.LIZJ(this);
        this.a = C1572805z1.LJI(getComponentContext());
        this.b = C1572805z1.LIZIZ(getComponentContext());
        LayerContext componentContext = getComponentContext();
        if (componentContext != null) {
            C1572805z1.LJIILJJIL(componentContext, InterfaceC1560705x4.class, this);
        }
        this.dataCenter.observe("cmd_adjust_video_interact_stream_bottom", this);
    }

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final void onConfigurationChanged(Configuration configuration) {
        int i;
        super.onConfigurationChanged(configuration);
        if (configuration != null) {
            i = configuration.orientation;
        } else {
            i = 0;
        }
        this.c = i;
        this.d = configuration;
    }

    @Override // X.InterfaceC1560705x4
    public final void Mi0(LinkCrossRoomEvent linkCrossRoomEvent) {
        HSImageView hSImageViewPD0;
        HSImageView hSImageViewPD02;
        int i = linkCrossRoomEvent.LIZ;
        if (i == 0) {
            if (!C0ZL5.LIZ()) {
                ImageLoader.LJIIJ(PD0(), C915140ZoT.LIZ.getValue());
                UIUtils.setViewVisibility(PD0(), 0);
            }
        } else if (i == 1) {
            UIUtils.setViewVisibility(PD0(), 8);
        }
        if (C1503405np.LIZIZ && C1503405np.LIZJ && C1503405np.LIZJ() && PD0() != null && (hSImageViewPD02 = PD0()) != null) {
            hSImageViewPD02.setPadding(-3, -C1503405np.LIZ(getContext()), -3, -3);
        }
        if (PadConfigUtils.LIZJ()) {
            int i2 = this.c;
            if (i2 == -1) {
                if (!OrientationUtils.LJIIL()) {
                    return;
                }
            } else if (!OrientationUtils.LJIILIIL(i2)) {
                return;
            }
            if (PD0() == null || (hSImageViewPD0 = PD0()) == null) {
                return;
            }
            hSImageViewPD0.setPadding(-3, 0, -3, -3);
        }
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        String key;
        Pair pair;
        Configuration configuration;
        InterfaceC1540405tn interfaceC1540405tn;
        KVData kVData = (KVData) obj;
        if (isViewValid()) {
            ViewGroup.LayoutParams layoutParams = null;
            if (kVData != null) {
                key = kVData.getKey();
            } else {
                key = null;
            }
            if (!TextUtils.isEmpty(key) && kVData != null && kVData.getData() != null) {
                String key2 = kVData.getKey();
                if (key2.hashCode() == -81738768 && key2.equals("cmd_adjust_video_interact_stream_bottom") && (pair = (Pair) kVData.getData()) != null && PD0() != null) {
                    HSImageView hSImageViewPD0 = PD0();
                    if (hSImageViewPD0 != null) {
                        layoutParams = hSImageViewPD0.getLayoutParams();
                    }
                    Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
                    FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
                    Object first = pair.getFirst();
                    Intrinsics.checkNotNull(first);
                    layoutParams2.topMargin = ((Number) first).intValue();
                    int iLJJI = C1621630sBy.LJJI();
                    if (FoldScreenUtils.LJFF() && (configuration = this.d) != null && FoldScreenUtils.LIZJ(configuration) == 0) {
                        if (((Number) pair.getSecond()).intValue() >= 0) {
                            iLJJI = ((Number) pair.getSecond()).intValue();
                        } else {
                            float fLJIL = C1621630sBy.LJIL();
                            if (C1503405np.LIZIZ && C1503405np.LIZJ && C1503405np.LIZJ() && ((interfaceC1540405tn = this.b) == null || !interfaceC1540405tn.LP0())) {
                                if (Intrinsics.areEqual(this.e, FoldScreenUtils.LIZLLL())) {
                                    fLJIL += C1621630sBy.LJJII();
                                }
                            } else if (Intrinsics.areEqual(this.f, FoldScreenUtils.LIZLLL()) || Intrinsics.areEqual(this.g, FoldScreenUtils.LIZLLL())) {
                                fLJIL -= C1621630sBy.LJJII();
                            }
                            iLJJI = (int) (fLJIL * 0.5625f);
                        }
                    }
                    layoutParams2.width = iLJJI;
                    layoutParams2.gravity |= 1;
                    HSImageView hSImageViewPD02 = PD0();
                    if (hSImageViewPD02 != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(hSImageViewPD02, layoutParams2);
                    }
                }
            }
        }
    }
}
