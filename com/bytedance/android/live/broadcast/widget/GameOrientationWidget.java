package com.bytedance.android.live.broadcast.widget;

import X.C1441490nVQ;
import X.C1441540nVV;
import X.C2359291HGy;
import Y.AConsumerS117S0100000_30;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.broadcast.preview.StartLiveViewModel;
import com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget;
import com.bytedance.android.live.broadcast.preview.base.IPreviewWidget;
import com.bytedance.android.live.broadcast.preview.tools.ToolAreaItem;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.utils.SPHelper;
import com.ss.android.ugc.aweme.R;
import io.reactivex.disposables.Disposable;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS174S0101000_30;
import kotlin.jvm.internal.ALambdaS861S0100000_30;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

@ToolAreaItem(key = "GAME_ORIENTATION")
/* loaded from: classes25.dex */
public final class GameOrientationWidget extends AbsPreviewWidget {
    public static final /* synthetic */ KProperty<Object>[] r;
    public final Lazy p = IPreviewWidget.DefaultImpls.LIZIZ(this, StartLiveViewModel.class);
    public boolean q = true;

    @Override // com.bytedance.android.live.broadcast.preview.base.IPreviewWidget
    public final String LLIZ() {
        return "GameOrientationWidget";
    }

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d38a3;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.android.logsdk.collect.data.ITrackData
    public final String getSpm() {
        return "a100.a100.a194";
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public final StartLiveViewModel Ah() {
        return (StartLiveViewModel) IPreviewWidget.DefaultImpls.LIZLLL(this.p, this, r[0]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(GameOrientationWidget.class, "startLiveViewModel", "getStartLiveViewModel()Lcom/bytedance/android/live/broadcast/preview/StartLiveViewModel;", 0);
        Reflection.property1(propertyReference1Impl);
        r = new KProperty[]{propertyReference1Impl};
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onCreate() {
        super.onCreate();
        int i = SPHelper.getSp().getInt("xigua_game_live_broadcast_orientation", 1);
        ViewGroup viewGroup = this.containerView;
        if (viewGroup != null) {
            viewGroup.setTag(R.id.s_n_res_0x7f0a7e9e, Integer.valueOf(i));
        }
        Ah().nl1().setValue(Integer.valueOf(i));
        zh(i);
        IPreviewWidget.DefaultImpls.LJ(this, new ALambdaS174S0101000_30(this, i, 11));
        Disposable disposableSubscribe = Ah().kl1().onValueChanged().subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 324), 173));
        if (disposableSubscribe != null) {
            IPreviewWidget.DefaultImpls.LIZ(this, disposableSubscribe);
        }
        wh(new ALambdaS914S0100000_30(this, 325));
        vh(new ALambdaS861S0100000_30(this, 252));
    }

    public final void Bh() {
        Object tag;
        int i;
        String currentUserIdStr;
        if (!this.q) {
            Integer value = Ah().nl1().getValue();
            Intrinsics.checkNotNull(value, "null cannot be cast to non-null type kotlin.Int");
            int iIntValue = value.intValue();
            if (iIntValue != 0) {
                if (iIntValue == 1) {
                    ToastUtil.centerToast(R.string.__res_0x7f11affe);
                    return;
                }
                return;
            }
            ToastUtil.centerToast(R.string.__res_0x7f11b001);
            return;
        }
        ViewGroup viewGroup = this.containerView;
        if (viewGroup != null) {
            tag = viewGroup.getTag(R.id.s_n_res_0x7f0a7e9e);
        } else {
            tag = null;
        }
        Intrinsics.checkNotNull(tag, "null cannot be cast to non-null type kotlin.Int");
        int iIntValue2 = ((Integer) tag).intValue();
        if (iIntValue2 != 0 && iIntValue2 == 1) {
            i = 0;
        } else {
            i = 1;
        }
        Ah().nl1().setValue(Integer.valueOf(i));
        ViewGroup viewGroup2 = this.containerView;
        if (viewGroup2 != null) {
            viewGroup2.setTag(R.id.s_n_res_0x7f0a7e9e, Integer.valueOf(i));
        }
        SPHelper.getEditor().putInt("xigua_game_live_broadcast_orientation", i).apply();
        zh(i);
        if (i != 0) {
            ToastUtil.centerToast(R.string.__res_0x7f11affd);
        } else {
            ToastUtil.centerToast(R.string.__res_0x7f11b000);
        }
        if (C1441540nVV.LIZ().booleanValue()) {
            HashMap map = new HashMap();
            if (((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().isLogin()) {
                currentUserIdStr = ((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().getCurrentUserIdStr();
            } else {
                currentUserIdStr = "0";
            }
            map.put("anchor_id", currentUserIdStr);
            C2359291HGy.LIZLLL().sendLog("livesdk_live_take_transverse_screen", map, new Object[0]);
        }
    }

    public final void zh(int i) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        if (i != 0) {
            if (i == 1) {
                View view = this.contentView;
                if (view != null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ca8);
                } else {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = null;
                }
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.setBackgroundResource(R.drawable.__res_0x7f0860fa);
                View view2 = this.contentView;
                if (view2 != null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.sqc);
                } else {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = null;
                }
                ((TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4).setText(this.context.getString(R.string.__res_0x7f11a4ad));
                C1441490nVQ c1441490nVQ = this.h;
                if (c1441490nVQ != null) {
                    c1441490nVQ.LJIIL(null, R.drawable.__res_0x7f0860fa, null, true);
                    c1441490nVQ.p = this.context.getString(R.string.__res_0x7f11a4ad);
                    c1441490nVQ.LJIJ(false);
                    return;
                }
                return;
            }
            return;
        }
        View view3 = this.contentView;
        if (view3 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.ca8);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setBackgroundResource(R.drawable.__res_0x7f0860fb);
        View view4 = this.contentView;
        if (view4 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view4, R.id.sqc);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = null;
        }
        ((TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2).setText(this.context.getString(R.string.__res_0x7f11a4ae));
        C1441490nVQ c1441490nVQ2 = this.h;
        if (c1441490nVQ2 == null) {
            return;
        }
        c1441490nVQ2.LJIIL(null, R.drawable.__res_0x7f0860fb, null, true);
        c1441490nVQ2.p = this.context.getString(R.string.__res_0x7f11a4ae);
        c1441490nVQ2.LJIJ(false);
    }
}
