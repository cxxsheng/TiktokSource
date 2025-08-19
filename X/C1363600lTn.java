package X;

import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.player.queue.PlayMode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lTn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1363600lTn extends C286360B4d {
    public final TextView c;
    public final ImageView d;
    public C1363620lTp e;
    public long f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1363600lTn(ViewGroup viewGroup) {
        super(R.layout.__res_0x7f0d23e0, viewGroup);
        Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
        this.c = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id._2xt_res_0x7f0abbca);
        this.d = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.tik);
    }

    public final void h2(boolean z) {
        if (z) {
            this.f++;
        } else {
            this.f--;
        }
        if (this.f > 0) {
            TextView textView = this.c;
            StringBuilder sb = StringBuilderCache.get();
            sb.append((char) 65288);
            sb.append(this.f);
            sb.append((char) 65289);
            textView.setText(StringBuilderCache.release(sb));
            this.c.setVisibility(0);
            return;
        }
        this.c.setVisibility(8);
    }

    public final void i2(PlayMode playMode) {
        Intrinsics.checkNotNullParameter(playMode, "playMode");
        C1363620lTp c1363620lTp = this.e;
        if (c1363620lTp != null) {
            if (playMode == c1363620lTp.LIZIZ) {
                return;
            }
            if (c1363620lTp != null) {
                c1363620lTp.LIZIZ = playMode;
            }
        }
        int i = C1363590lTm.LIZ[playMode.ordinal()];
        if (i != 1) {
            if (i != 2) {
                ImageView imageView = this.d;
                if (imageView != null) {
                    imageView.setImageResource(R.drawable.__res_0x7f084570);
                    return;
                }
                return;
            }
            ImageView imageView2 = this.d;
            if (imageView2 == null) {
                return;
            }
            imageView2.setImageResource(R.drawable.__res_0x7f08457c);
            return;
        }
        ImageView imageView3 = this.d;
        if (imageView3 == null) {
            return;
        }
        imageView3.setImageResource(R.drawable.__res_0x7f08458f);
    }
}
