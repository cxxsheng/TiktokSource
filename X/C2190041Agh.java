package X;

import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.dsp.collect.ICollectClickListener;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Agh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2190041Agh extends AbstractC1018040cUR<List<? extends Object>> {
    public final ICollectClickListener LIZ;

    public C2190041Agh(ICollectClickListener iCollectClickListener) {
        this.LIZ = iCollectClickListener;
    }

    @Override // X.AbstractC1018040cUR
    public final RecyclerView.ViewHolder LIZJ(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        C2190051Agi c2190051Agi = new C2190051Agi(parent);
        c2190051Agi.b = this.LIZ;
        return c2190051Agi;
    }

    @Override // X.AbstractC1018040cUR
    public final boolean LIZ(int i, Object items) {
        Intrinsics.checkNotNullParameter(items, "items");
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0122  */
    @Override // X.AbstractC1018040cUR
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ(int r10, androidx.recyclerview.widget.RecyclerView.ViewHolder r11, java.lang.Object r12, java.util.List r13) {
        /*
            Method dump skipped, instructions count: 438
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2190041Agh.LIZIZ(int, androidx.recyclerview.widget.RecyclerView$ViewHolder, java.lang.Object, java.util.List):void");
    }
}
