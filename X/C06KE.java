package X;

import android.text.TextUtils;
import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.core.utils.ImageUtil;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.livesdk.padutils.PadConfigUtils;
import com.bytedance.android.livesdk.utils.OrientationUtils;
import com.bytedance.android.livesdk.vscore_api.tab.MultiTabType;
import com.bytedance.common.utility.Lists;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;

/* renamed from: X.06KE, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C06KE extends C06KC implements Observer<KVData> {
    public SimpleDraweeView e;

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d3f34;
    }

    @Override // X.C06KC, com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.C06A0
    public final MultiTabType Ta() {
        return MultiTabType.CHANNEL_CHAT_TAB;
    }

    @Override // X.C06KC, com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onUnload() {
        super.onUnload();
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null) {
            dataCenter.removeObserver(this);
        }
    }

    @Override // X.C06KC
    public final void Jg(boolean z) {
        int i;
        SimpleDraweeView simpleDraweeView = this.e;
        if (simpleDraweeView != null) {
            if (z) {
                i = 0;
            } else {
                i = 8;
            }
            simpleDraweeView.setVisibility(i);
        }
    }

    @Override // X.C06KC, com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onLoad(Object[] objArr) {
        this.a = false;
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null) {
            dataCenter.observe("data_mulititab_widget_tab_bg_imagedata", this);
        }
        super.onLoad(objArr);
    }

    @Override // X.C06KC, com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onInit(Object[] objArr) {
        SimpleDraweeView simpleDraweeView;
        View view = this.contentView;
        if (view != null) {
            simpleDraweeView = (SimpleDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.apg);
        } else {
            simpleDraweeView = null;
        }
        this.e = simpleDraweeView;
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        KVData kVData = (KVData) obj;
        if (this.isViewValid && kVData != null && !TextUtils.isEmpty(kVData.getKey())) {
            String key = kVData.getKey();
            if (key.hashCode() == 1967780983 && key.equals("data_mulititab_widget_tab_bg_imagedata")) {
                IImageModel iImageModel = (IImageModel) kVData.getData();
                if (!UtilityKotlinExtentionsKt.LJIILJJIL(iImageModel) && (!PadConfigUtils.LIZJ() || !OrientationUtils.LJIIL())) {
                    if (iImageModel != null && !Lists.isEmpty(iImageModel.getUrls())) {
                        SimpleDraweeView simpleDraweeView = this.e;
                        if (simpleDraweeView != null) {
                            simpleDraweeView.setVisibility(0);
                        }
                        ImageUtil.LJ(this.e, iImageModel, 0);
                        return;
                    }
                    return;
                }
                SimpleDraweeView simpleDraweeView2 = this.e;
                if (simpleDraweeView2 != null) {
                    simpleDraweeView2.setImageResource(R.color.transparent);
                }
                SimpleDraweeView simpleDraweeView3 = this.e;
                if (simpleDraweeView3 == null) {
                    return;
                }
                simpleDraweeView3.setVisibility(8);
            }
        }
    }
}
