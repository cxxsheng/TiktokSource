package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.broadcast.api.model.RoomCreateInfo;
import com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget;
import com.bytedance.android.live.broadcast.preview.base.IPreviewWidget;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.ss.android.ugc.aweme.R;
import java.util.HashMap;
import kotlin.jvm.internal.ALambdaS890S0100000_6;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0BAD, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0BAD extends AbsPreviewWidget {
    @Override // com.bytedance.android.live.broadcast.preview.base.IPreviewWidget
    public final String LLIZ() {
        return "PreviewActivityBannerWidget";
    }

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d3866;
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onCreate() {
        super.onCreate();
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onResume() {
        super.onResume();
        IPreviewWidget.DefaultImpls.LIZ(this, Jg().bl1(new ALambdaS890S0100000_6(this, 41)));
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget
    public final void th(LiveMode liveMode) {
        Boolean boolValueOf;
        RoomCreateInfo value = Jg().kl1().getValue();
        if (value != null) {
            boolValueOf = Boolean.valueOf(C1445770ncK.LIZJ(value, Jg().gl1().getValue()));
        } else {
            boolValueOf = null;
        }
        if (liveMode != LiveMode.THIRD_PARTY && Intrinsics.areEqual(boolValueOf, Boolean.TRUE)) {
            IPreviewWidget.DefaultImpls.LIZ(this, Jg().bl1(new ALambdaS890S0100000_6(this, 41)));
        } else {
            dc();
        }
    }

    public static void zh(String str, RoomCreateInfo roomCreateInfo, LiveMode liveMode) {
        String str2;
        C1463550o50 c1463550o50LIZ;
        HashMap map = new HashMap();
        map.put("event_page", "live_takepage");
        RoomCreateInfo.ActivityBanner activityBanner = roomCreateInfo.H;
        if (activityBanner == null || (c1463550o50LIZ = activityBanner.LIZ(liveMode)) == null || (str2 = c1463550o50LIZ.c) == null) {
            str2 = "'";
        }
        map.put("banner_id", str2);
        C2359291HGy.LIZLLL().sendLog(str, map, new Object[0]);
    }
}
