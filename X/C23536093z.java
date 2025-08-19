package X;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.pdf.PdfRenderer;
import android.util.LruCache;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.classroom.material.preview.pdf.PdfAdapter$onBindViewHolder$2$1;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import java.util.concurrent.ExecutorService;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.ExecutorCoroutineDispatcher;
import kotlinx.coroutines.ExecutorsKt;

/* renamed from: X.093z, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C23536093z extends RecyclerView.Adapter<C23535093y> {
    public final PdfRenderer a;
    public final int b;
    public final CoroutineScope c;
    public final ExecutorCoroutineDispatcher d;
    public final C09FB e;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.a.getPageCount();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewRecycled(RecyclerView.ViewHolder viewHolder) {
        C23535093y holder = (C23535093y) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewRecycled(holder);
        holder.a.setImageBitmap(null);
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [X.09FB] */
    public C23536093z(PdfRenderer renderer, int i) {
        Intrinsics.checkNotNullParameter(renderer, "renderer");
        this.a = renderer;
        this.b = i;
        this.c = CoroutineScopeKt.MainScope();
        ExecutorService executorServiceCom_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadExecutor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadExecutor();
        Intrinsics.checkNotNullExpressionValue(executorServiceCom_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadExecutor, "newSingleThreadExecutor(...)");
        this.d = ExecutorsKt.from(executorServiceCom_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadExecutor);
        this.e = new LruCache<Integer, Bitmap>() { // from class: X.09FB
            @Override // android.util.LruCache
            public final Bitmap create(Integer num) {
                return null;
            }

            @Override // android.util.LruCache
            public final int sizeOf(Integer num, Bitmap bitmap) {
                return 1;
            }

            @Override // android.util.LruCache
            public final void entryRemoved(boolean z, Integer num, Bitmap bitmap, Bitmap bitmap2) {
                Bitmap bitmap3 = bitmap;
                num.intValue();
                if (z) {
                    bitmap3.recycle();
                }
            }
        };
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        C23535093y holder = (C23535093y) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        Bitmap bitmap = get(Integer.valueOf(i));
        if (bitmap != null) {
            holder.h2(bitmap);
        } else {
            BuildersKt__Builders_commonKt.launch$default(this.c, null, null, new PdfAdapter$onBindViewHolder$2$1(this, i, holder, null), 3, null);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d06be, parent, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.widget.ImageView");
        return new C23535093y((ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
    }

    public static Bitmap LLLLIL(PdfRenderer.Page page, int i) throws Exception {
        Throwable th = null;
        try {
            Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(i, (int) ((i / page.getWidth()) * page.getHeight()), Bitmap.Config.ARGB_8888);
            Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(...)");
            Canvas canvas = new Canvas(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
            canvas.drawColor(-1);
            canvas.drawBitmap(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, 0.0f, 0.0f, (Paint) null);
            page.render(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, null, null, 1);
            AutoCloseableKt.closeFinally(page, null);
            return bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
        } catch (Throwable th2) {
            try {
                CatcherTrace.reportThrowable(th2, "c.b.ie.u.aw.cla.mat.pre2.pdf.pdf2", "renandclo", "java/lang/Throwable", ProfileManager.VERSION);
                try {
                    throw th2;
                } catch (Throwable th3) {
                    th = th3;
                    th = th2;
                    AutoCloseableKt.closeFinally(page, th);
                    throw th;
                }
            } catch (Throwable th4) {
                th = th4;
            }
        }
    }
}
