package X;

import android.view.View;
import android.widget.TextView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.setting.LIVE_ONLINE_PUBLISH_PROGRESS_WIDGET_WITH_OPT;
import com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ExtendedToolbarButton;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.bytedance.android.livesdkapi.depend.live.ILiveRecordService;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06QT, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C06QT extends LiveRecyclableWidget implements InterfaceC1766906pE, AnonymousClass0681 {
    public TextView a;

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d42cf;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.android.logsdk.collect.data.ITrackData
    public final String getSpm() {
        return "a100.a100.a228";
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public static boolean Ig() {
        Boolean value = LIVE_ONLINE_PUBLISH_PROGRESS_WIDGET_WITH_OPT.INSTANCE.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return value.booleanValue();
    }

    public final void Jg() {
        this.contentView.setVisibility(8);
        TextView textView = this.a;
        if (textView != null) {
            textView.setText(C1621630sBy.LJJIIJ(R.string.__res_0x7f11ac63, 0));
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onUnload() {
        C1713006gX.LIZLLL().LJ().LJII(this);
        C1713006gX.LIZLLL().LJ().removeRecordStatsChangeListener(this);
        this.contentView.setVisibility(8);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onInit(Object[] objArr) {
        this.a = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.tv_content);
    }

    @Override // X.AnonymousClass0681
    public final void onChange(ILiveRecordService.RecordStatus status) {
        TextView textView;
        Intrinsics.checkNotNullParameter(status, "status");
        if (C06QU.LIZIZ[status.ordinal()] == 1) {
            TextView textView2 = this.a;
            if (textView2 != null) {
                textView2.setVisibility(8);
                return;
            }
            return;
        }
        if (Ig() || (textView = this.a) == null) {
            return;
        }
        textView.setVisibility(0);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onLoad(Object[] objArr) {
        TextView textView = this.a;
        if (textView != null) {
            textView.setVisibility(0);
        }
        Jg();
        C1713006gX.LIZLLL().LJ().addRecordStatsChangeListener(this);
        C1713006gX.LIZLLL().LJ().LJIIIZ(this);
    }

    @Override // X.InterfaceC1766906pE
    public final void TO(ILiveRecordService.PublishStatus status, int i) {
        int width;
        Map<ExtendedToolbarButton, View> map;
        TextView textView;
        Intrinsics.checkNotNullParameter(status, "status");
        int i2 = C06QU.LIZ[status.ordinal()];
        if (i2 != 1) {
            if (i2 != 2 && i2 != 3) {
                if (i2 != 4) {
                    if (i2 == 5 && !Ig() && (textView = this.a) != null) {
                        textView.setText(C1621630sBy.LJJIIJ(R.string.__res_0x7f11ac63, Integer.valueOf(i)));
                    }
                } else {
                    ToastUtil.centerToast(R.string.__res_0x7f11a440);
                    Jg();
                }
            } else {
                Jg();
            }
        } else if (!Ig()) {
            C078V c078vLJFF = C1673506aA.LJFF();
            View view = null;
            if ((c078vLJFF instanceof C078V) && c078vLJFF != null && (map = c078vLJFF.LIZJ) != null) {
                C1673706aC c1673706aC = ExtendedToolbarButton.g;
                ToolbarButton toolbarButton = ToolbarButton.MORE;
                c1673706aC.getClass();
                view = (View) ((HashMap) map).get(C1673706aC.LIZ(toolbarButton));
            }
            int[] iArr = new int[2];
            if (view != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(view, iArr);
            }
            int iLJIIJ = UtilityKotlinExtentionsKt.LJIIJ(122);
            if (view != null) {
                width = view.getWidth();
            } else {
                width = 0;
            }
            UIUtils.updateLayoutMargin(this.contentView, (iArr[0] - (iLJIIJ / 2)) + (width / 2), -3, -3, -3);
            this.contentView.setVisibility(0);
            TextView textView2 = this.a;
            if (textView2 != null) {
                textView2.setText(C1621630sBy.LJJIIJ(R.string.__res_0x7f11ac63, 0));
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("publish video status:");
        sb.append(status.name());
        sb.append(" progress:");
        sb.append(i);
        ALogger.e("LiveRecordPublishProgressWidget", StringBuilderCache.release(sb));
    }
}
