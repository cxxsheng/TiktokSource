package X;

import android.widget.ImageView;
import com.bytedance.android.shopping.anchorv3.detail.widget.playerblock.PlayerBlock;
import com.bytedance.android.shopping.anchorv4.voavhs.head.gallery.AnchorV4VideoPlayerCompatVH;

/* renamed from: X.0CvP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C333400CvP implements C0CTK {
    public final /* synthetic */ AnchorV4VideoPlayerCompatVH a;

    @Override // X.C0CTK
    public final void onPlayStatusChange(boolean z) {
    }

    public C333400CvP(AnchorV4VideoPlayerCompatVH anchorV4VideoPlayerCompatVH) {
        this.a = anchorV4VideoPlayerCompatVH;
    }

    @Override // X.C0CTK
    public final void LJIIJJI(boolean z) {
        int i;
        ImageView imageView = this.a.g;
        if (z) {
            i = 0;
        } else {
            i = 4;
        }
        imageView.setVisibility(i);
    }

    @Override // X.C0CTK
    public final void LJIL(boolean z) {
        this.a.g.setSelected(!z);
    }

    @Override // X.C0CTK
    public final void onPlayProgressChange(float f) {
        long jLJIILL;
        float fFloor = (float) Math.floor(f);
        AnchorV4VideoPlayerCompatVH anchorV4VideoPlayerCompatVH = this.a;
        if (!anchorV4VideoPlayerCompatVH.f7063m) {
            anchorV4VideoPlayerCompatVH.f.setProgress((int) fFloor);
        }
        float f2 = fFloor / 100.0f;
        PlayerBlock playerBlock = this.a.h;
        if (playerBlock != null) {
            jLJIILL = playerBlock.LJIILL();
        } else {
            jLJIILL = 0;
        }
        this.a.d.setText(C347140DcT.LIZJ((long) (f2 * (jLJIILL / 1000))));
    }
}
