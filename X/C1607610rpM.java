package X;

import android.view.View;
import android.widget.ImageView;
import com.bytedance.android.livesdk.interactivity.interactive.dialog.framework.VSInputSectionType;
import com.ss.android.ugc.aweme.R;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rpM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1607610rpM extends AbstractC1607460rp7 {
    public ImageView LIZJ;
    public View LIZLLL;
    public View LJ;
    public ImageView LJFF;
    public ImageView LJI;
    public ImageView LJII;
    public ImageView LJIIIIZZ;
    public boolean LJIIIZ;
    public boolean LJIIJ;
    public final Map<VSInputSectionType, ImageView> LJIIJJI;
    public final /* synthetic */ C1607600rpL LJIIL;

    public final void LIZIZ(boolean z) {
        if (z && !this.LJIIIZ) {
            ImageView imageView = this.LJII;
            if (imageView != null) {
                imageView.setImageResource(R.drawable.__res_0x7f086d5a);
            }
            ImageView imageView2 = this.LJII;
            if (imageView2 != null) {
                imageView2.setClickable(true);
            }
        } else {
            ImageView imageView3 = this.LJII;
            if (imageView3 != null) {
                imageView3.setImageResource(R.drawable.__res_0x7f086d59);
            }
            ImageView imageView4 = this.LJII;
            if (imageView4 != null) {
                imageView4.setClickable(false);
            }
        }
        this.LJIIJ = z;
    }

    public final void LIZJ(VSInputSectionType vSInputSectionType) {
        boolean z;
        for (Map.Entry entry : ((LinkedHashMap) this.LJIIJJI).entrySet()) {
            ImageView imageView = (ImageView) entry.getValue();
            if (imageView != null) {
                if (entry.getKey() == vSInputSectionType) {
                    z = true;
                } else {
                    z = false;
                }
                imageView.setSelected(z);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1607610rpM(C1607600rpL c1607600rpL, View view, AbstractC1607590rpK panelBridge) {
        super(view, panelBridge);
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(panelBridge, "panelBridge");
        this.LJIIL = c1607600rpL;
        this.LJIIJJI = new LinkedHashMap();
    }
}
