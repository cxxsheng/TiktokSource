package X;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ExtendedToolbarButton;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.bytedance.android.livesdk.view.LivePlaceHolderView;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06a8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1673306a8 extends LiveRecyclableWidget {
    public ViewGroup a;
    public ViewGroup b;
    public C078V c;
    public final List<ToolbarButton> d = new ArrayList();
    public final List<ToolbarButton> e = new ArrayList();
    public final Map<ToolbarButton, View> f = new LinkedHashMap();

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d4292;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.android.logsdk.collect.data.ITrackData
    public final String getSpm() {
        return "a100.a100.a204";
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onUnload() {
        ViewGroup viewGroup = this.a;
        C078V c078v = null;
        if (viewGroup == null) {
            Intrinsics.throwUninitializedPropertyAccessException("leftActionContainer");
            viewGroup = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroup);
        ViewGroup viewGroup2 = this.b;
        if (viewGroup2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rightActionContainer");
            viewGroup2 = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroup2);
        ((ArrayList) this.d).clear();
        ((ArrayList) this.e).clear();
        ((LinkedHashMap) this.f).clear();
        C078V c078v2 = this.c;
        if (c078v2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("toolbarManager");
        } else {
            c078v = c078v2;
        }
        c078v.LJJIIZI(true);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onInit(Object[] objArr) {
        this.a = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.t_);
        this.b = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.ej);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onLoad(Object[] objArr) throws Throwable {
        if (C1673506aA.LJ == null) {
            synchronized (C1673506aA.class) {
                if (C1673506aA.LJ == null) {
                    C1673506aA.LJ = new C078V(true);
                }
            }
        }
        C078V c078v = C1673506aA.LJ;
        Intrinsics.checkNotNull(c078v, "null cannot be cast to non-null type com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarManager");
        this.c = c078v;
        ViewGroup viewGroup = null;
        if (c078v == null) {
            Intrinsics.throwUninitializedPropertyAccessException("toolbarManager");
            c078v = null;
        }
        c078v.LJJIII(this.dataCenter);
        C078V c078v2 = this.c;
        if (c078v2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("toolbarManager");
            c078v2 = null;
        }
        c078v2.getClass();
        C1713006gX.LIZLLL().getClass();
        InterfaceC1673406a9 interfaceC1673406a9 = (InterfaceC1673406a9) C19845312e0.LIZIZ(InterfaceC1673406a9.class);
        interfaceC1673406a9.LIZJ(this.d);
        interfaceC1673406a9.LIZ(this.e);
        List<ToolbarButton> list = this.d;
        ViewGroup viewGroup2 = this.a;
        if (viewGroup2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("leftActionContainer");
            viewGroup2 = null;
        }
        Ig(list, viewGroup2);
        List<ToolbarButton> list2 = this.e;
        ViewGroup viewGroup3 = this.b;
        if (viewGroup3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rightActionContainer");
        } else {
            viewGroup = viewGroup3;
        }
        Ig(list2, viewGroup);
        C1713006gX.LIZLLL().getClass();
        InterfaceC1673406a9 interfaceC1673406a92 = (InterfaceC1673406a9) C19845312e0.LIZIZ(InterfaceC1673406a9.class);
        DataCenter dataCenter = this.dataCenter;
        Intrinsics.checkNotNullExpressionValue(dataCenter, "dataCenter");
        Context context = this.context;
        Intrinsics.checkNotNullExpressionValue(context, "context");
        interfaceC1673406a92.LIZIZ(context, dataCenter);
    }

    public final void Ig(List<? extends ToolbarButton> list, ViewGroup viewGroup) throws Throwable {
        LayoutInflater layoutInflaterLIZ = LivePlaceHolderView.LIZ(LayoutInflater.from(this.context));
        if (layoutInflaterLIZ == null) {
            return;
        }
        for (ToolbarButton toolbarButton : list) {
            C1673606aB c1673606aB = new C1673606aB(toolbarButton);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = (View) ((LinkedHashMap) this.f).get(toolbarButton);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate == null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflaterLIZ, toolbarButton.getLayoutId(), viewGroup, false);
            }
            if (toolbarButton.getLayoutId() == R.layout.__res_0x7f0d42ef) {
                this.f.put(toolbarButton, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.setBackgroundResource(toolbarButton.getDrawableUnfolded());
            }
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.setTag(toolbarButton);
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.setVisibility(8);
            UIUtils.updateLayoutMargin(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, (int) UtilityKotlinExtentionsKt.LJIIIZ(14.0f), -3, -3, -3);
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
            C078V c078v = this.c;
            C078V c078v2 = null;
            if (c078v == null) {
                Intrinsics.throwUninitializedPropertyAccessException("toolbarManager");
                c078v = null;
            }
            Map<ExtendedToolbarButton, View> map = c078v.LIZJ;
            Intrinsics.checkNotNullExpressionValue(map, "getViewMap(...)");
            ((HashMap) map).put(c1673606aB, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
            ViewParent parent = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.getParent();
            if (parent instanceof ViewGroup) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView((ViewGroup) parent, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
            }
            viewGroup.addView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
            C078V c078v3 = this.c;
            if (c078v3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("toolbarManager");
            } else {
                c078v2 = c078v3;
            }
            c078v2.LJJII(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, c1673606aB);
        }
    }
}
