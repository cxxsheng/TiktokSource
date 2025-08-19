package X;

import com.bytedance.android.livesdkapi.view.IVideoFloatManager;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ajt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C950740ajt {
    public static C950750aju LIZ;
    public static InterfaceC950760ajv LIZIZ;

    /* JADX WARN: Type inference failed for: r0v3, types: [X.0aju] */
    public static C950750aju LIZ(C1916950zsI c1916950zsI) {
        if (c1916950zsI != null && (!Intrinsics.areEqual(LIZIZ, c1916950zsI) || LIZ == null)) {
            LIZIZ = c1916950zsI;
            LIZ = new IVideoFloatManager.VideoFloatManagerListener() { // from class: X.0aju
                @Override // com.bytedance.android.livesdkapi.view.IVideoFloatManager.VideoFloatManagerListener
                public final void onReturnClick() {
                }

                @Override // com.bytedance.android.livesdkapi.view.IVideoFloatManager.VideoFloatManagerListener
                public final void LJI() {
                    IVideoFloatManager.VideoFloatManagerListener.DefaultImpls.onViewReleased(this);
                }

                @Override // com.bytedance.android.livesdkapi.view.IVideoFloatManager.VideoFloatManagerListener
                public final void onClick() {
                    InterfaceC950760ajv interfaceC950760ajv = C950740ajt.LIZIZ;
                    if (interfaceC950760ajv != null) {
                        interfaceC950760ajv.onClick();
                    }
                }

                @Override // com.bytedance.android.livesdkapi.view.IVideoFloatManager.VideoFloatManagerListener
                public final void onShow() {
                    InterfaceC950760ajv interfaceC950760ajv = C950740ajt.LIZIZ;
                    if (interfaceC950760ajv != null) {
                        interfaceC950760ajv.onShow();
                    }
                }

                @Override // com.bytedance.android.livesdkapi.view.IVideoFloatManager.VideoFloatManagerListener
                public final void onClose(boolean z) {
                    InterfaceC950760ajv interfaceC950760ajv = C950740ajt.LIZIZ;
                    if (interfaceC950760ajv != null) {
                        interfaceC950760ajv.onClose(z);
                    }
                }

                @Override // com.bytedance.android.livesdkapi.view.IVideoFloatManager.VideoFloatManagerListener
                public final void onMuteButtonClick(boolean z) {
                    InterfaceC950760ajv interfaceC950760ajv = C950740ajt.LIZIZ;
                    if (interfaceC950760ajv != null) {
                        interfaceC950760ajv.onMuteButtonClick(z);
                    }
                }

                @Override // com.bytedance.android.livesdkapi.view.IVideoFloatManager.VideoFloatManagerListener
                public final void LIZIZ(int i, int i2, int i3, int i4) {
                    IVideoFloatManager.VideoFloatManagerListener.DefaultImpls.onShow(this, i, i2, i3, i4);
                }

                @Override // com.bytedance.android.livesdkapi.view.IVideoFloatManager.VideoFloatManagerListener
                public final void LJJIJLIJ(int i, int i2, int i3, int i4) {
                    IVideoFloatManager.VideoFloatManagerListener.DefaultImpls.onViewPositionChanged(this, i, i2, i3, i4);
                }
            };
        }
        return LIZ;
    }
}
