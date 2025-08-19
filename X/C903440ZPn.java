package X;

import android.view.ViewParent;
import com.bytedance.android.livesdk.player.extrarender.multirender.MultiRenderController;
import com.bytedance.android.livesdk.player.extrarender.multirender.MultiRenderView;
import com.bytedance.android.livesdkapi.roomplayer.LivePlayerView;
import com.bytedance.android.livesdkapi.view.IRenderView;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ZPn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C903440ZPn {
    public final MultiRenderController LIZ;

    public final LivePlayerView LIZ() {
        ViewParent parent;
        IRenderView renderView = this.LIZ.LIZIZ.getRenderView();
        if (renderView != null) {
            parent = renderView.getParent();
        } else {
            parent = null;
        }
        if (!(parent instanceof LivePlayerView)) {
            return null;
        }
        return (LivePlayerView) parent;
    }

    public final MultiRenderView LIZIZ() {
        InterfaceC903780ZQv extraRenderView;
        LivePlayerView livePlayerViewLIZ = LIZ();
        if (livePlayerViewLIZ != null) {
            extraRenderView = livePlayerViewLIZ.getExtraRenderView();
        } else {
            extraRenderView = null;
        }
        if (!(extraRenderView instanceof MultiRenderView)) {
            return null;
        }
        return (MultiRenderView) extraRenderView;
    }

    public final void LIZJ() {
        Integer value;
        Map<Integer, C0ZP7> map = this.LIZ.LJ.LIZIZ;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<Integer, C0ZP7> entry : map.entrySet()) {
            if (true ^ entry.getValue().LJI) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        int i = 0;
        boolean z = false;
        for (Map.Entry entry2 : linkedHashMap.entrySet()) {
            int iIntValue = ((Number) entry2.getKey()).intValue();
            C0ZP7 c0zp7 = (C0ZP7) entry2.getValue();
            int i2 = c0zp7.LIZJ + c0zp7.LJFF.top;
            if (i2 > i) {
                i = i2;
            }
            if (iIntValue != 0) {
                z = true;
            }
        }
        if (i > 0 && ((value = this.LIZ.LJIIIIZZ().LIZIZ.getValue()) == null || value.intValue() != i)) {
            this.LIZ.LJIIIIZZ().LIZIZ.setValue(Integer.valueOf(i));
        }
        if (!Intrinsics.areEqual(this.LIZ.LJIIIIZZ().LIZ.getValue(), Boolean.valueOf(z))) {
            this.LIZ.LJIIIIZZ().LIZ.setValue(Boolean.valueOf(z));
        }
    }

    public C903440ZPn(MultiRenderController controller) {
        Intrinsics.checkNotNullParameter(controller, "controller");
        this.LIZ = controller;
    }
}
