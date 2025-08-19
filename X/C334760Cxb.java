package X;

import android.widget.ImageView;
import com.bytedance.android.shopping.anchorv3.detail.widget.playerblock.PlayerBlock;

/* renamed from: X.0Cxb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C334760Cxb implements C0CTK {
    public final /* synthetic */ C334740CxZ a;

    @Override // X.C0CTK
    public final void onPlayStatusChange(boolean z) {
    }

    public C334760Cxb(C334740CxZ c334740CxZ) {
        this.a = c334740CxZ;
    }

    @Override // X.C0CTK
    public final void LJIIJJI(boolean z) {
        int i;
        ImageView imageView = this.a.d;
        if (z) {
            i = 0;
        } else {
            i = 4;
        }
        imageView.setVisibility(i);
    }

    @Override // X.C0CTK
    public final void LJIL(boolean z) {
        this.a.d.setSelected(!z);
    }

    @Override // X.C0CTK
    public final void onPlayProgressChange(float f) {
        long jLJIILL;
        float fFloor = (float) Math.floor(f);
        C334740CxZ c334740CxZ = this.a;
        if (!c334740CxZ.i) {
            c334740CxZ.c.setProgress((int) fFloor);
        }
        float f2 = fFloor / 100.0f;
        PlayerBlock playerBlock = this.a.e;
        if (playerBlock != null) {
            jLJIILL = playerBlock.LJIILL();
        } else {
            jLJIILL = 0;
        }
        this.a.a.setText(C347140DcT.LIZJ((long) (f2 * (jLJIILL / 1000))));
    }
}
