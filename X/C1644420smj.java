package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.config.SSettingKey;

/* renamed from: X.0smj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1644420smj extends LiveRecyclableWidget {
    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onInit(Object[] objArr) {
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onUnload() {
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onLoad(Object[] objArr) {
        C1644410smi c1644410smi = new SSettingKey<C1644430smk>() { // from class: X.0smi
            {
                new C1644430smk();
                new C1644430smk();
            }
        };
        String str = c1644410smi.getValue().LIZ;
        InterfaceC1604770rkm interfaceC1604770rkm = (InterfaceC1604770rkm) ServiceManager.getService(InterfaceC1604770rkm.class);
        if (interfaceC1604770rkm != null) {
            interfaceC1604770rkm.LJJLIIIJJIZ(str);
        }
        String str2 = c1644410smi.getValue().LIZIZ;
        InterfaceC1604770rkm interfaceC1604770rkm2 = (InterfaceC1604770rkm) ServiceManager.getService(InterfaceC1604770rkm.class);
        if (interfaceC1604770rkm2 != null) {
            interfaceC1604770rkm2.LJJLIIIJJIZ(str2);
        }
        String str3 = c1644410smi.getValue().LIZJ;
        InterfaceC1604770rkm interfaceC1604770rkm3 = (InterfaceC1604770rkm) ServiceManager.getService(InterfaceC1604770rkm.class);
        if (interfaceC1604770rkm3 != null) {
            interfaceC1604770rkm3.LJJLIIIJJIZ(str3);
        }
        String str4 = c1644410smi.getValue().LIZLLL;
        InterfaceC1604770rkm interfaceC1604770rkm4 = (InterfaceC1604770rkm) ServiceManager.getService(InterfaceC1604770rkm.class);
        if (interfaceC1604770rkm4 != null) {
            interfaceC1604770rkm4.LJJLIIIJJIZ(str4);
        }
        String str5 = c1644410smi.getValue().LJ;
        InterfaceC1604770rkm interfaceC1604770rkm5 = (InterfaceC1604770rkm) ServiceManager.getService(InterfaceC1604770rkm.class);
        if (interfaceC1604770rkm5 != null) {
            interfaceC1604770rkm5.LJJLIIIJJIZ(str5);
        }
    }
}
