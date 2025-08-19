package X;

import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import com.bytedance.scx.engine.sc.ipc.SCXRenderProcessIpcProvider;
import com.bytedance.scx.engine.sc.unity.unity2021.SoftInputDialog;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.12SD, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C12SD {
    public final Context LIZ;
    public final View LIZIZ;
    public final SCXRenderProcessIpcProvider LIZJ;
    public SoftInputDialog LIZLLL;
    public final C12SC LJ;

    /* JADX WARN: Type inference failed for: r0v3, types: [X.12SC] */
    public C12SD(Context context, View unityView, SCXRenderProcessIpcProvider ipcProvider) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(unityView, "unityView");
        Intrinsics.checkNotNullParameter(ipcProvider, "ipcProvider");
        this.LIZ = context;
        this.LIZIZ = unityView;
        this.LIZJ = ipcProvider;
        this.LJ = new InterfaceC818300Vwf() { // from class: X.12SC
            @Override // X.InterfaceC818300Vwf
            public final View getView() {
                return this.LIZ.LIZIZ;
            }

            @Override // X.InterfaceC818300Vwf
            public final void reportSoftInputIsVisible(boolean z) {
                this.LIZ.LIZJ.reportSoftInputIsVisible(z);
            }

            @Override // X.InterfaceC818300Vwf
            public final void reportSoftInputArea(Rect area) {
                Intrinsics.checkNotNullParameter(area, "area");
                this.LIZ.LIZJ.reportSoftInputArea(area);
            }

            @Override // X.InterfaceC818300Vwf
            public final void reportSoftInputSelection(int i, int i2) {
                this.LIZ.LIZJ.reportSoftInputSelection(i, i2);
            }

            @Override // X.InterfaceC818300Vwf
            public final void reportSoftInputStr(String str, int i, boolean z) {
                this.LIZ.LIZJ.reportSoftInputStr(str, i, z);
            }
        };
    }
}
