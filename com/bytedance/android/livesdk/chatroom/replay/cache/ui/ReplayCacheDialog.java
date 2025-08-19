package com.bytedance.android.livesdk.chatroom.replay.cache.ui;

import X.C1737806kX;
import X.C1738506ke;
import X.InterfaceC1384605Nh;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.live.matchroom.MatchRoomLandScapeAnimUtil;
import com.bytedance.android.livesdk.chatroom.replay.cache.ui.ReplayCacheDialog;
import com.bytedance.android.livesdk.chatroom.vs_base.view.ReplayAdaptiveDialogFragment;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.Widget;
import com.bytedance.ies.sdk.widgets.WidgetManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class ReplayCacheDialog extends ReplayAdaptiveDialogFragment {
    public static final C1738506ke Companion = new Object() { // from class: X.06ke
    };
    public View mCacheContainer;
    public View mContentView;
    public Context mContext;
    public DataCenter mDataCenter;
    public Integer mPanelHeight;

    @Override // com.bytedance.android.livesdk.chatroom.vs_base.view.ReplayAdaptiveDialogFragment
    public DataCenter getDataCenter() {
        return this.mDataCenter;
    }

    public final Context getMContext() {
        return this.mContext;
    }

    public final DataCenter getMDataCenter() {
        return this.mDataCenter;
    }

    public final Integer getMPanelHeight() {
        return this.mPanelHeight;
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [X.06kd] */
    private final Widget createWidget() {
        return new C1737806kX(new InterfaceC1384605Nh() { // from class: X.06kd
            @Override // X.InterfaceC1384605Nh
            public final void LIZ() {
                this.LIZ.dismiss();
            }

            @Override // X.InterfaceC1384605Nh
            public final void LIZIZ() {
                MatchRoomLandScapeAnimUtil.LIZ.LJI(this.LIZ.getDialogTag());
            }

            @Override // X.InterfaceC1384605Nh
            public final void LIZJ() {
                MatchRoomLandScapeAnimUtil matchRoomLandScapeAnimUtil = MatchRoomLandScapeAnimUtil.LIZ;
                String dialogTag = this.LIZ.getDialogTag();
                ReplayCacheDialog replayCacheDialog = this.LIZ;
                matchRoomLandScapeAnimUtil.getClass();
                MatchRoomLandScapeAnimUtil.LJIJJ(dialogTag, replayCacheDialog, -1);
            }
        }, isVertical(), this.mPanelHeight);
    }

    @Override // com.bytedance.android.livesdk.chatroom.vs_base.view.ReplayAdaptiveDialogFragment
    public String getDialogTag() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ReplayCacheDialog[");
        sb.append(hashCode());
        sb.append(']');
        return StringBuilderCache.release(sb);
    }

    public final void setMContext(Context context) {
        this.mContext = context;
    }

    public final void setMDataCenter(DataCenter dataCenter) {
        this.mDataCenter = dataCenter;
    }

    public final void setMPanelHeight(Integer num) {
        this.mPanelHeight = num;
    }

    private final void loadWidget(Widget widget) {
        WidgetManager widgetManagerOf = WidgetManager.of(this, getView());
        widgetManagerOf.setDataCenter(this.mDataCenter);
        widgetManagerOf.load(R.id._43y_res_0x7f0ac95d, widget);
    }

    @Override // com.bytedance.android.livesdk.chatroom.vs_base.view.ReplayAdaptiveDialogFragment, com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        Context context = this.mContext;
        if (context != null && (context instanceof FragmentActivity)) {
            loadWidget(createWidget());
        } else {
            dismissAllowingStateLoss();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d40c9, viewGroup, false);
        this.mContentView = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._43y_res_0x7f0ac95d);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        this.mCacheContainer = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        return this.mContentView;
    }
}
