package X;

import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.ecom.arch.slice.render.context.SlcRenderContext;
import com.bytedance.android.ecom.arch.slice.render.util.keyboard.SlcKeyboardMonitor;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Dls, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C352970Dls {
    public final SlcRenderContext LIZ;
    public final Window LIZIZ;
    public final RecyclerView LIZJ;
    public final ViewGroup LIZLLL;
    public final int LJ;
    public C353050Dm0 LJFF;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [X.0Dm0, com.bytedance.android.ecom.arch.slice.render.util.keyboard.SlcKeyboardMonitor$IKeyboardBehaviorListener] */
    public C352970Dls(SlcRenderContext slcRenderContext, Window window, RecyclerView recyclerView, ViewGroup footerView) {
        int i;
        WindowManager.LayoutParams attributes;
        Intrinsics.checkNotNullParameter(footerView, "footerView");
        this.LIZ = slcRenderContext;
        this.LIZIZ = window;
        this.LIZJ = recyclerView;
        this.LIZLLL = footerView;
        if (window != null && (attributes = window.getAttributes()) != null) {
            i = attributes.softInputMode;
        } else {
            i = 0;
        }
        this.LJ = i;
        if (window != null) {
            window.setSoftInputMode(48);
        }
        ?? r0 = new SlcKeyboardMonitor.IKeyboardBehaviorListener() { // from class: X.0Dm0
            @Override // com.bytedance.android.ecom.arch.slice.render.util.keyboard.SlcKeyboardMonitor.IKeyboardBehaviorListener
            public final void onKeyboardHide() {
                RecyclerView recyclerView2 = this.LIZ.LIZJ;
                if (recyclerView2 != null) {
                    recyclerView2.setPadding(0, 0, 0, 0);
                }
            }

            @Override // com.bytedance.android.ecom.arch.slice.render.util.keyboard.SlcKeyboardMonitor.IKeyboardBehaviorListener
            public final void onKeyboardShow(int i2) {
                C352970Dls c352970Dls = this.LIZ;
                RecyclerView recyclerView2 = c352970Dls.LIZJ;
                if (recyclerView2 != null) {
                    recyclerView2.setPadding(0, 0, 0, i2 - c352970Dls.LIZLLL.getHeight());
                }
            }
        };
        this.LJFF = r0;
        if (slcRenderContext != 0) {
            slcRenderContext.registerKeyboardListener(r0);
        }
    }
}
