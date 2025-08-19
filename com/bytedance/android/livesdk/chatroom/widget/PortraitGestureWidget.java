package com.bytedance.android.livesdk.chatroom.widget;

import X.C04YG;
import X.C06XK;
import X.C1621630sBy;
import X.InterfaceC1162204Zt;
import X.ViewOnTouchListenerC1628806Jf;
import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.LiveAccessibilityHelper;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.vsplayer.api.IVSPlayerService;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS299S0000000_3;

/* loaded from: classes34.dex */
public final class PortraitGestureWidget extends LiveRecyclableWidget implements Observer<KVData> {
    public C06XK b;
    public long c;
    public boolean d;
    public boolean e;
    public final Lazy a = LazyKt__LazyJVMKt.lazy(AFLambdaS299S0000000_3.get$arr$(248));
    public final ViewOnTouchListenerC1628806Jf f = new View.OnTouchListener() { // from class: X.06Jf
        public float a;
        public float b;

        /* JADX WARN: Removed duplicated region for block: B:34:0x00ad  */
        @Override // android.view.View.OnTouchListener
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final boolean onTouch(android.view.View r10, android.view.MotionEvent r11) {
            /*
                Method dump skipped, instructions count: 299
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: X.ViewOnTouchListenerC1628806Jf.onTouch(android.view.View, android.view.MotionEvent):boolean");
        }
    };

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d3c1d;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onInit(Object[] objArr) {
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onUnload() {
        InterfaceC1162204Zt<List<View.OnTouchListener>> interfaceC1162204ZtZl1;
        List<View.OnTouchListener> value;
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, this.dataCenter, 0L, 2);
        if (roomContextLIZLLL != null && (interfaceC1162204ZtZl1 = roomContextLIZLLL.Zl1()) != null && (value = interfaceC1162204ZtZl1.getValue()) != null) {
            value.remove(this.f);
        }
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        String key;
        boolean zBooleanValue;
        C06XK c06xk;
        C06XK c06xk2;
        Boolean bool;
        KVData kVData = (KVData) obj;
        if (kVData != null && (key = kVData.getKey()) != null) {
            int iHashCode = key.hashCode();
            if (iHashCode != -1122045708) {
                if (iHashCode == 309908432 && key.equals("data_media_introduction_showing")) {
                    if (kVData != null && (bool = (Boolean) kVData.getData(Boolean.FALSE)) != null && bool.booleanValue()) {
                        View view = this.contentView;
                        if (view != null) {
                            view.setImportantForAccessibility(4);
                            return;
                        }
                        return;
                    }
                    View view2 = this.contentView;
                    if (view2 == null) {
                        return;
                    }
                    view2.setImportantForAccessibility(0);
                    return;
                }
                return;
            }
            if (!key.equals("data_hide_screen")) {
                return;
            }
            Boolean bool2 = (Boolean) kVData.getData();
            if (bool2 != null) {
                zBooleanValue = bool2.booleanValue();
            } else {
                zBooleanValue = false;
            }
            this.e = zBooleanValue;
            if (!zBooleanValue || (c06xk = this.b) == null || !c06xk.getVisibilityStatus() || (c06xk2 = this.b) == null) {
                return;
            }
            c06xk2.setVisibilityStatus(false);
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onLoad(Object[] objArr) {
        C06XK c06xkProvideVSPlayerViewControlService;
        InterfaceC1162204Zt<List<View.OnTouchListener>> interfaceC1162204ZtZl1;
        List<View.OnTouchListener> value;
        IVSPlayerService iVSPlayerService = (IVSPlayerService) ServiceManager.getService(IVSPlayerService.class);
        if (iVSPlayerService != null) {
            c06xkProvideVSPlayerViewControlService = iVSPlayerService.provideVSPlayerViewControlService(this.dataCenter);
        } else {
            c06xkProvideVSPlayerViewControlService = null;
        }
        this.b = c06xkProvideVSPlayerViewControlService;
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, this.dataCenter, 0L, 2);
        if (roomContextLIZLLL != null && (interfaceC1162204ZtZl1 = roomContextLIZLLL.Zl1()) != null && (value = interfaceC1162204ZtZl1.getValue()) != null) {
            value.add(this.f);
        }
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null) {
            dataCenter.observe("data_hide_screen", this);
            dataCenter.observe("data_media_introduction_showing", this);
        }
        if (LiveAccessibilityHelper.LJIIIZ(this.context)) {
            View view = this.contentView;
            if (view != null) {
                view.setFocusable(true);
            }
            LiveAccessibilityHelper.LIZIZ(this.contentView, C1621630sBy.LJJIII(R.string.__res_0x7f11ab26), true);
        }
    }
}
