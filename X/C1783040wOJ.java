package X;

import android.content.Context;
import android.graphics.Bitmap;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shortvideo.cut.model.VideoSegment;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0wOJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1783040wOJ extends RecyclerView.Adapter<C1783050wOK> {
    public final Context a;
    public final C1295840jiV b;
    public final int c;
    public float d;
    public final List<Pair<Integer, Integer>> e;
    public List<VideoSegment> f;
    public final int g;
    public int h;
    public int i;
    public float j;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        if (this.f.isEmpty()) {
            return 0;
        }
        return this.i;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewRecycled(RecyclerView.ViewHolder viewHolder) {
        C1783050wOK holder = (C1783050wOK) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewRecycled(holder);
        holder.a.setImageBitmap(null);
        Bitmap bitmap = holder.b;
        if (bitmap != null) {
            bitmap.recycle();
        }
        holder.b = null;
    }

    public final void setData(List<? extends VideoSegment> data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.f = new ArrayList(data);
        this.i = LLLLJI(0.0f);
        this.b.LIZ();
        notifyDataSetChanged();
    }

    public final int LLLLJI(float f) {
        int iRoundToInt;
        int iRoundToInt2;
        ((ArrayList) this.e).clear();
        if (this.c == 1) {
            Iterator it = ((ArrayList) this.f).iterator();
            iRoundToInt = 0;
            while (it.hasNext()) {
                VideoSegment videoSegment = (VideoSegment) it.next();
                float fCeil = (float) Math.ceil(((videoSegment.LJ() - videoSegment.LJIIIIZZ()) / videoSegment.LJII()) / this.d);
                if (Float.isNaN(fCeil)) {
                    iRoundToInt2 = 0;
                } else {
                    iRoundToInt2 = MathKt__MathJVMKt.roundToInt(fCeil);
                }
                List<Pair<Integer, Integer>> list = this.e;
                Integer numValueOf = Integer.valueOf(iRoundToInt);
                iRoundToInt += iRoundToInt2;
                ((ArrayList) list).add(new Pair(numValueOf, Integer.valueOf(iRoundToInt - 1)));
            }
        } else {
            this.j = ((VideoSegment) ((ArrayList) this.f).get(0)).LJII();
            if (f != 0.0f) {
                this.j = f;
            }
            float fCeil2 = (float) Math.ceil((r1.c / this.j) / this.d);
            if (Float.isNaN(fCeil2)) {
                iRoundToInt = 0;
            } else {
                iRoundToInt = MathKt__MathJVMKt.roundToInt(fCeil2);
            }
            ((ArrayList) this.e).add(new Pair(0, Integer.valueOf(iRoundToInt - 1)));
        }
        return iRoundToInt;
    }

    public final void LLLLIL(float f, float f2) {
        this.d = f * this.g;
        this.i = LLLLJI(f2);
        this.b.LIZ();
        notifyDataSetChanged();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(this.a), R.layout.__res_0x7f0d1e3c, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return new C1783050wOK(this, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        float fMin;
        float fFloatValue;
        final C1783050wOK holder = (C1783050wOK) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        holder.getClass();
        int size = ((ArrayList) holder.c.e).size();
        for (int i2 = 0; i2 < size; i2++) {
            Pair pair = (Pair) ((ArrayList) holder.c.e).get(i2);
            if (i >= ((Number) pair.getFirst()).intValue() && i <= ((Number) pair.getSecond()).intValue()) {
                Pair pair2 = (Pair) ((ArrayList) holder.c.e).get(i2);
                VideoSegment videoSegment = (VideoSegment) ((ArrayList) holder.c.f).get(i2);
                if (holder.c.c == 1) {
                    fMin = Math.min(((i - ((Number) pair2.getFirst()).intValue()) * holder.c.d * videoSegment.LJII()) + videoSegment.LJIIIIZZ(), videoSegment.LJ());
                } else {
                    float fIntValue = i - ((Number) pair2.getFirst()).intValue();
                    C1783040wOJ c1783040wOJ = holder.c;
                    fMin = Math.min(fIntValue * c1783040wOJ.d * c1783040wOJ.j, videoSegment.c);
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append(i2);
                sb.append('-');
                sb.append(fMin);
                final String strRelease = StringBuilderCache.release(sb);
                holder.a.setTag(strRelease);
                ViewGroup.LayoutParams layoutParams = holder.itemView.getLayoutParams();
                Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView.LayoutParams");
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                C1783040wOJ c1783040wOJ2 = holder.c;
                marginLayoutParams.height = c1783040wOJ2.h;
                marginLayoutParams.width = c1783040wOJ2.g;
                if (i == ((Number) pair2.getSecond()).intValue()) {
                    C1783040wOJ c1783040wOJ3 = holder.c;
                    if (c1783040wOJ3.c == 1) {
                        fFloatValue = ((videoSegment.LJ() - videoSegment.LJIIIIZZ()) / videoSegment.LJII()) - (holder.c.d * (((Number) pair2.getSecond()).intValue() - ((Number) pair2.getFirst()).intValue()));
                    } else {
                        fFloatValue = (videoSegment.c / c1783040wOJ3.j) - (c1783040wOJ3.d * ((Number) pair2.getSecond()).floatValue());
                    }
                    if (fFloatValue >= 0.0f) {
                        marginLayoutParams.width = MathKt__MathJVMKt.roundToInt((fFloatValue / holder.c.d) * r1.g);
                    }
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(holder.itemView, marginLayoutParams);
                Bitmap bitmap = holder.b;
                if (bitmap != null && bitmap.isRecycled()) {
                    ImageView imageView = holder.a;
                    C1783040wOJ c1783040wOJ4 = holder.c;
                    if (c1783040wOJ4.c == 1) {
                        imageView.setBackground(c1783040wOJ4.a.getResources().getDrawable(R.drawable.__res_0x7f0806c2));
                    } else {
                        imageView.setBackground(c1783040wOJ4.a.getResources().getDrawable(R.drawable.__res_0x7f0806cc));
                    }
                }
                String path = ((VideoSegment) ((ArrayList) holder.c.f).get(i2)).LJI(false);
                C1295840jiV c1295840jiV = holder.c.b;
                Intrinsics.checkNotNull(path);
                InterfaceC1295860jiX interfaceC1295860jiX = new InterfaceC1295860jiX() { // from class: X.0wOL
                    @Override // X.InterfaceC1295860jiX
                    public final void LIZ(Bitmap bitmap2) {
                        Intrinsics.checkNotNullParameter(bitmap2, "bitmap");
                        if (Intrinsics.areEqual(holder.a.getTag(), strRelease)) {
                            holder.a.setImageBitmap(bitmap2);
                            Bitmap bitmap3 = holder.b;
                            if (bitmap3 != null) {
                                bitmap3.recycle();
                            }
                            holder.b = bitmap2;
                        }
                    }
                };
                c1295840jiV.getClass();
                Intrinsics.checkNotNullParameter(path, "path");
                c1295840jiV.LIZIZ(i, path, (int) fMin, interfaceC1295860jiX, true);
                return;
            }
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("unknow pos = ");
        sb2.append(i);
        throw new IllegalArgumentException(StringBuilderCache.release(sb2));
    }

    public C1783040wOJ(FragmentActivity context, int[] frameSize, float f, C1295840jiV mBitmapCache, int i) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(frameSize, "frameSize");
        Intrinsics.checkNotNullParameter(mBitmapCache, "mBitmapCache");
        this.a = context;
        this.b = mBitmapCache;
        this.c = i;
        this.e = new ArrayList();
        this.f = new ArrayList();
        int i2 = frameSize[0];
        this.g = i2;
        this.h = frameSize[1];
        this.d = f * i2;
    }
}
