package X;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.feed.model.MaskLayerOption;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lTy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1363710lTy extends AbstractC1363490lTc implements InterfaceC1341470ku6 {
    public final Context a;
    public final List<MaskLayerOption> b = new ArrayList();
    public InterfaceC2166308Ty c;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final long getItemId(int i) {
        return i;
    }

    @Override // X.InterfaceC1341470ku6
    public final void onCollectFailed(Exception exc) {
    }

    @Override // X.InterfaceC1341470ku6
    public final void onCollectSuccess(BaseResponse baseResponse) {
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return ((ArrayList) this.b).size();
    }

    public C1363710lTy(Context context) {
        this.a = context;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        int i2;
        int i3 = C1363720lTz.c;
        Intrinsics.checkNotNullParameter(parent, "parent");
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(parent.getContext());
        if (C1363470lTa.LIZJ) {
            i2 = R.layout.__res_0x7f0d05d7;
        } else {
            i2 = R.layout.__res_0x7f0d05d6;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflaterFrom, i2, parent, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return new C1363720lTz(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x00f8 A[PHI: r5
      0x00f8: PHI (r5v2 double) = (r5v1 double), (r5v3 double) binds: [B:22:0x00ed, B:24:0x00f6] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onBindViewHolder(androidx.recyclerview.widget.RecyclerView.ViewHolder r11, int r12) {
        /*
            Method dump skipped, instructions count: 343
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1363710lTy.onBindViewHolder(androidx.recyclerview.widget.RecyclerView$ViewHolder, int):void");
    }

    public static void LLLLIL(View view, float f, int i) {
        view.animate().setDuration(i).scaleX(f).scaleY(f).setInterpolator(new C1383480lzr()).start();
    }
}
