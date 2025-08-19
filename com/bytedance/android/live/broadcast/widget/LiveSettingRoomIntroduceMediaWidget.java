package com.bytedance.android.live.broadcast.widget;

import X.C1441490nVQ;
import X.C1621630sBy;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.broadcast.api.IBroadcastService;
import com.bytedance.android.live.broadcast.preview.base.AbsRecyclablePreviewWidget;
import com.bytedance.android.live.broadcast.preview.base.IPreviewWidget;
import com.bytedance.android.live.broadcast.preview.tools.ToolAreaItem;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.ss.android.ugc.aweme.R;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS861S0100000_30;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.Intrinsics;

@ToolAreaItem(key = "ROOM_INTRO_MEDIA")
/* loaded from: classes25.dex */
public final class LiveSettingRoomIntroduceMediaWidget extends AbsRecyclablePreviewWidget {
    public final Function0<Unit> o;
    public View p;
    public View q;
    public TextView r;

    @Override // com.bytedance.android.live.broadcast.preview.base.IPreviewWidget
    public final String LLIZ() {
        return "LiveSettingRoomIntroduceWidget";
    }

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d3e6e;
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.AbsRecyclablePreviewWidget, com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onUnload() {
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onResume() {
        super.onResume();
        TextView textView = this.r;
        if (textView != null) {
            textView.setText(uh());
        }
    }

    public final String uh() {
        if (!TextUtils.isEmpty(LivePluginProperties.LIVE_PREVIEW_MEDEA_INTRODUCTION.LIZ())) {
            String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11974b);
            Intrinsics.checkNotNull(strLJJIII);
            return strLJJIII;
        }
        String strLJJIII2 = C1621630sBy.LJJIII(R.string.__res_0x7f11974a);
        Intrinsics.checkNotNull(strLJJIII2);
        return strLJJIII2;
    }

    public final void vh() {
        this.o.invoke();
        if (this.context instanceof FragmentActivity) {
            LiveMode value = Ig().gl1().getValue();
            IBroadcastService iBroadcastService = (IBroadcastService) ServiceManager.LJIIJ(IBroadcastService.class);
            Context context = this.context;
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            iBroadcastService.openRoomIntroMediaDialog((FragmentActivity) context, null, value);
            C1441490nVQ c1441490nVQ = this.j;
            if (c1441490nVQ != null) {
                c1441490nVQ.LJIIJ(uh(), false);
            }
        }
    }

    public LiveSettingRoomIntroduceMediaWidget(Function0<Unit> onShowPicker) {
        Intrinsics.checkNotNullParameter(onShowPicker, "onShowPicker");
        this.o = onShowPicker;
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.AbsRecyclablePreviewWidget, com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onLoad(Object[] objArr) {
        super.onLoad(objArr);
        Lg(new ALambdaS914S0100000_30(this, 341));
        Kg(new ALambdaS861S0100000_30(this, 261));
        th();
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.AbsRecyclablePreviewWidget, com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onInit(Object[] objArr) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        ViewGroup viewGroup = this.containerView;
        TextView textView = null;
        if (viewGroup != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.wgb);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        this.p = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        ViewGroup viewGroup2 = this.containerView;
        if (viewGroup2 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup2, R.id.wf4);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = null;
        }
        this.q = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        ViewGroup viewGroup3 = this.containerView;
        if (viewGroup3 != null) {
            textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup3, R.id.wf8);
        }
        this.r = textView;
        IPreviewWidget.DefaultImpls.LJ(this, new ALambdaS861S0100000_30(this, 260));
    }
}
