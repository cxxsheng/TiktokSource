package X;

import android.graphics.Bitmap;
import android.graphics.NinePatch;
import android.graphics.drawable.NinePatchDrawable;
import android.widget.ImageView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.bizmodule.fullfeed.feedCard.utils.gecko.GeckoResourceLoader;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0fs6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class RunnableC1148030fs6 implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ Bitmap a;
    public final /* synthetic */ int b;
    public final /* synthetic */ ImageView c;
    public final /* synthetic */ GeckoResourceLoader d;
    public final /* synthetic */ int e;
    public final /* synthetic */ String f;
    public final /* synthetic */ Long g;

    public RunnableC1148030fs6(Bitmap bitmap, int i, ImageView imageView, GeckoResourceLoader geckoResourceLoader, int i2, String str, Long l) {
        this.a = bitmap;
        this.b = i;
        this.c = imageView;
        this.d = geckoResourceLoader;
        this.e = i2;
        this.f = str;
        this.g = l;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte[] ninePatchChunk;
        Bitmap bitmap = this.a;
        if (bitmap == null || bitmap.getWidth() == 0 || this.a.getHeight() == 0) {
            int i = this.b;
            if (i > 0) {
                this.c.setImageResource(i);
            }
            GeckoResourceLoader geckoResourceLoader = this.d;
            GeckoResourceLoader.LJIIJJI(geckoResourceLoader, this.e, geckoResourceLoader.LIZ, this.f, "null_image", 32);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("use holder file: ");
            sb.append(this.f);
            CrashlyticsWrapper.log("GeckoResourceLoader", StringBuilderCache.release(sb));
        }
        try {
            Bitmap bitmap2 = this.a;
            if (bitmap2 != null && (ninePatchChunk = bitmap2.getNinePatchChunk()) != null && NinePatch.isNinePatchChunk(ninePatchChunk)) {
                this.c.setImageDrawable(new NinePatchDrawable(this.c.getContext().getResources(), new NinePatch(this.a, ninePatchChunk)));
                GeckoResourceLoader geckoResourceLoader2 = this.d;
                GeckoResourceLoader.LJIIL(geckoResourceLoader2, 1, this.e, geckoResourceLoader2.LIZ, this.f, null, this.g, 16);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("load .9 success type: ");
                sb2.append(this.e);
                sb2.append(", file ");
                sb2.append(this.f);
                CrashlyticsWrapper.log("GeckoResourceLoader", StringBuilderCache.release(sb2));
                return;
            }
            int i2 = this.b;
            if (i2 > 0) {
                this.c.setImageResource(i2);
            }
            GeckoResourceLoader geckoResourceLoader3 = this.d;
            GeckoResourceLoader.LJIIJJI(geckoResourceLoader3, this.e, geckoResourceLoader3.LIZ, this.f, "invalidate_nine_patch", 32);
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("use holder for file: ");
            sb3.append(this.f);
            CrashlyticsWrapper.log("GeckoResourceLoader", StringBuilderCache.release(sb3));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.bi.fu.fee3.ut.ge.GeckoResourceLoader$loadNinePatchResource$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
            int i3 = this.b;
            if (i3 > 0) {
                this.c.setImageResource(i3);
            }
            GeckoResourceLoader geckoResourceLoader4 = this.d;
            GeckoResourceLoader.LJIIJJI(geckoResourceLoader4, this.e, geckoResourceLoader4.LIZ, this.f, th.getMessage(), 32);
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("use holder for file: ");
            sb4.append(this.f);
            CrashlyticsWrapper.log("GeckoResourceLoader", StringBuilderCache.release(sb4));
        }
    }
}
