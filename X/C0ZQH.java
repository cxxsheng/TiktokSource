package X;

import android.graphics.Outline;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewOutlineProvider;
import com.bytedance.android.livesdk.player.extrarender.ExtraRenderView;

/* renamed from: X.0ZQH, reason: invalid class name */
/* loaded from: classes16.dex */
public final class C0ZQH extends ViewOutlineProvider {
    public final /* synthetic */ ExtraRenderView LIZ;

    public C0ZQH(ExtraRenderView extraRenderView) {
        this.LIZ = extraRenderView;
    }

    @Override // android.view.ViewOutlineProvider
    public final void getOutline(View view, Outline outline) {
        Rect rect = new Rect(0, 0, this.LIZ.getRenderViewWrapper().getWidth(), this.LIZ.getRenderViewWrapper().getHeight());
        if (outline != null) {
            outline.setRoundRect(rect, 12.0f);
        }
    }
}
