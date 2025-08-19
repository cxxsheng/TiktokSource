package X;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.LveWaterMaskConfig;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.livesdk.preview.viewmodel.VHPreviewContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.common.ServiceCache;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.comment.CommentWatermarkServiceImpl;
import com.ss.android.ugc.aweme.comment.services.WatermarkVersion;
import java.util.List;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt___CollectionsKt;

/* renamed from: X.0a7f, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C927040a7f extends AbstractC925730a5Y {
    public View o;
    public View p;
    public final LveWaterMaskConfig q;

    @Override // com.bytedance.livesdk.preview.base.VHWidget, com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d226f;
    }

    @Override // X.AbstractC925730a5Y, com.bytedance.livesdk.preview.base.VHWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void ti() {
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final int zh() {
        return R.id.o_4_res_0x7f0a659a;
    }

    public C927040a7f() {
        Lazy lazy = ServiceCache.LIZ;
        this.q = (LveWaterMaskConfig) ((InterfaceC925600a5L) ServiceCache.LIZIZ(InterfaceC925600a5L.class)).getLiveSettingValue("live_water_mask_config", new LveWaterMaskConfig());
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void Qh(Room room) throws Resources.NotFoundException {
        Long lValueOf;
        Long lValueOf2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        LifecycleOwner lifecycleOwner;
        ViewGroup.LayoutParams layoutParams;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        Resources resources;
        int iHashCode;
        ViewGroup.LayoutParams layoutParams2;
        ViewGroup.MarginLayoutParams marginLayoutParams2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onbind  ");
        sb.append(hashCode());
        sb.append("   ");
        LifecycleOwner lifecycleOwner2 = null;
        if (room != null) {
            lValueOf = Long.valueOf(room.getId());
        } else {
            lValueOf = null;
        }
        sb.append(lValueOf);
        C1EWD.LIZJ(4, "LivePreviewWaterMaskWidget_", StringBuilderCache.release(sb));
        if (this.o != null && this.p != null) {
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("onbind  add watermask   ");
        sb2.append(hashCode());
        sb2.append("  ");
        if (room != null) {
            lValueOf2 = Long.valueOf(room.getId());
        } else {
            lValueOf2 = null;
        }
        sb2.append(lValueOf2);
        sb2.append(' ');
        C1EWD.LIZJ(4, "LivePreviewWaterMaskWidget_", StringBuilderCache.release(sb2));
        ViewGroup viewGroup = this.containerView;
        int dimensionPixelSize = 0;
        if (viewGroup != null) {
            viewGroup.setVisibility(0);
        }
        ViewGroup viewGroup2 = this.containerView;
        if (viewGroup2 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup2, R.id.o_3_res_0x7f0a6599);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        this.o = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        ViewGroup viewGroup3 = this.containerView;
        if (viewGroup3 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup3, R.id.o_2_res_0x7f0a6598);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = null;
        }
        this.p = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        String str = C14HE.LJIILL;
        if (str != null && ((iHashCode = str.hashCode()) == -1085510111 ? str.equals("Default") : !(iHashCode == 66 ? !str.equals("B") : !(iHashCode == 69 ? str.equals("E") : iHashCode == 71 && str.equals("G"))))) {
            View view = this.o;
            if (view != null) {
                layoutParams2 = view.getLayoutParams();
            } else {
                layoutParams2 = null;
            }
            if (layoutParams2 instanceof ViewGroup.MarginLayoutParams) {
                marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams2;
                if (marginLayoutParams2 != null) {
                    marginLayoutParams2.topMargin += ScreenUtils.getStatusBarHeight();
                }
            } else {
                marginLayoutParams2 = null;
            }
            View view2 = this.o;
            if (view2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view2, marginLayoutParams2);
            }
        }
        if (!C920003bv.LIZ.LJIIIIZZ) {
            Context context = this.context;
            if (context != null && (resources = context.getResources()) != null) {
                dimensionPixelSize = resources.getDimensionPixelSize(R.dimen.__res_0x7f07072c);
            }
            View view3 = this.p;
            if (view3 != null) {
                layoutParams = view3.getLayoutParams();
            } else {
                layoutParams = null;
            }
            if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                if (marginLayoutParams != null) {
                    marginLayoutParams.bottomMargin += dimensionPixelSize;
                }
            } else {
                marginLayoutParams = null;
            }
            View view4 = this.p;
            if (view4 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view4, marginLayoutParams);
            }
        }
        Object obj = this.context;
        if (obj instanceof LifecycleOwner) {
            lifecycleOwner = (LifecycleOwner) obj;
        } else {
            lifecycleOwner = null;
        }
        View view5 = this.o;
        if (lifecycleOwner != null && view5 != null) {
            CommentWatermarkServiceImpl.LIZIZ().LIZ(WatermarkVersion.texture_watermark, lifecycleOwner, view5);
        }
        Object obj2 = this.context;
        if (obj2 instanceof LifecycleOwner) {
            lifecycleOwner2 = (LifecycleOwner) obj2;
        }
        View view6 = this.p;
        if (lifecycleOwner2 != null && view6 != null) {
            CommentWatermarkServiceImpl.LIZIZ().LIZ(WatermarkVersion.texture_watermark, lifecycleOwner2, view6);
        }
    }

    @Override // X.InterfaceC925810a5g
    public final boolean r2(Room room, VHPreviewContext vHPreviewContext) {
        List<String> listLIZIZ;
        String str;
        if (!this.q.LIZ() || (listLIZIZ = this.q.LIZIZ()) == null) {
            return false;
        }
        if (vHPreviewContext != null) {
            str = vHPreviewContext.j;
        } else {
            str = null;
        }
        if (!CollectionsKt___CollectionsKt.contains(listLIZIZ, str)) {
            return false;
        }
        return true;
    }
}
