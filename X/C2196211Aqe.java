package X;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.text.DuxTextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.miniluna.idl.media.Track;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Aqe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2196211Aqe extends RecyclerView.ViewHolder {
    public final C05C6 a;
    public final DuxTextView b;
    public final DuxTextView c;
    public final DuxImageView d;
    public final DuxTextView e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2196211Aqe(View itemView, C05C6 interaction) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(interaction, "interaction");
        this.a = interaction;
        this.b = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._2_q_res_0x7f0abe4e);
        this.c = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._2_t_res_0x7f0abe51);
        this.d = (DuxImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.nt4);
        this.e = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._2_r_res_0x7f0abe4f);
    }

    public final void h2(int i, Track track) {
        int i2;
        DuxTextView duxTextView = this.b;
        if (duxTextView != null) {
            duxTextView.setText(String.valueOf(i));
        }
        DuxTextView duxTextView2 = this.c;
        if (duxTextView2 != null) {
            duxTextView2.setText(C2194571Ao0.LJI(track).toString());
        }
        DuxImageView duxImageView = this.d;
        if (duxImageView != null) {
            Intrinsics.checkNotNullParameter(track, "<this>");
            if (track.getOnlyVipPlayable()) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            duxImageView.setVisibility(i2);
        }
        String strLJFF = C2194571Ao0.LJFF(track);
        if (strLJFF == null || strLJFF.length() <= 0) {
            strLJFF = C1900440zRf.LJFF(R.string.__res_0x7f1160b0);
        }
        DuxTextView duxTextView3 = this.e;
        if (duxTextView3 != null) {
            duxTextView3.setText(strLJFF);
        }
    }
}
