package X;

import Y.AConsumerS133S0100000_46;
import android.graphics.Bitmap;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shortvideo.widget.VideoCoverDataSource;
import com.ss.android.ugc.tools.CukaieManifest;
import com.xiaomi.camera.sdk.BuildConfig;
import io.reactivex.disposables.Disposable;
import kotlin.Pair;

/* renamed from: X.1AN8, reason: invalid class name */
/* loaded from: classes42.dex */
public class C1AN8 extends RecyclerView.Adapter<C1AN9> {
    public final VideoCoverDataSource a;
    public final int b;
    public final int c;
    public final Pair[] d;
    public boolean e = true;
    public boolean f;
    public Disposable g;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.a.LIZLLL;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) throws Throwable {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(viewGroup.getContext()), R.layout.__res_0x7f0d36ff, viewGroup, false);
        ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.getLayoutParams();
        layoutParams.height = this.c;
        layoutParams.width = this.b;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, layoutParams);
        return new C1AN9(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        int i2;
        Pair pair;
        Bitmap bitmap;
        C1AN9 c1an9 = (C1AN9) viewHolder;
        int i3 = this.a.LIZLLL;
        if (!this.f || (i3 - i) - 1 < 0 || i2 >= i3) {
            i2 = i;
        }
        Pair pair2 = this.d[i2];
        if ((pair2 == null || (bitmap = (Bitmap) pair2.getSecond()) == null || bitmap.isRecycled()) && ((pair = this.d[0]) == null || (bitmap = (Bitmap) pair.getSecond()) == null || bitmap.isRecycled())) {
            bitmap = null;
        }
        c1an9.a.setImageBitmap(bitmap);
        if (i == 0) {
            c1an9.a.setPadding(0, 0, 0, 0);
        } else if (i == i3 - 1) {
            c1an9.a.setPadding(0, 0, 0, 0);
        } else {
            c1an9.a.setPadding(0, 0, 0, 0);
        }
    }

    public C1AN8(VideoCoverDataSource videoCoverDataSource, int i, int i2, boolean z) {
        this.a = videoCoverDataSource;
        this.b = i;
        this.c = i2;
        this.f = z;
        InterfaceC699930RQu interfaceC699930RQuLJFF = CukaieManifest.LJFF();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VEEffectHelper->Adapter.<init>: ");
        sb.append(videoCoverDataSource.LIZLLL);
        interfaceC699930RQuLJFF.d(StringBuilderCache.release(sb));
        this.d = new Pair[videoCoverDataSource.LIZLLL];
        this.g = videoCoverDataSource.LIZ().subscribe(new AConsumerS133S0100000_46(this, BuildConfig.VERSION_CODE));
    }
}
