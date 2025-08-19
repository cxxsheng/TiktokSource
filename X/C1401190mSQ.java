package X;

import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.widget.ImageView;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.drawee.controller.BaseControllerListener;
import com.facebook.drawee.view.DraweeView;
import com.facebook.imagepipeline.image.ImageInfo;
import com.ss.android.ugc.aweme.closefriends.moment.adapter.MomentListAdapter;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.concurrent.ExecutorService;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* renamed from: X.0mSQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1401190mSQ extends BaseControllerListener<ImageInfo> {
    public long LIZ;
    public boolean LIZIZ;
    public final /* synthetic */ Uri LIZJ;
    public final /* synthetic */ MomentListAdapter LIZLLL;
    public final /* synthetic */ int LJ;
    public final /* synthetic */ ImageView LJFF;
    public final /* synthetic */ Function2<Drawable, ImageInfo, Unit> LJI;
    public final /* synthetic */ Function1<Throwable, Unit> LJII;
    public final /* synthetic */ C1402430mUQ LJIIIIZZ;

    @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
    public final void onFailure(String str, Throwable th) {
        Function1<Throwable, Unit> function1 = this.LJII;
        if (function1 != null) {
            function1.invoke(th);
        }
        this.LJIIIIZZ.getClass();
        MomentListAdapter momentListAdapter = this.LIZLLL;
        long j = this.LIZ;
        Uri uri = this.LIZJ;
        boolean z = this.LIZIZ;
        int i = this.LJ;
        momentListAdapter.getClass();
        MomentListAdapter.LLLLIL(j, uri, z, th, i);
    }

    @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
    public final void onSubmit(String str, Object obj) {
        this.LIZ = System.nanoTime();
        ExecutorService iOExecutor = ThreadPoolHelper.getIOExecutor();
        final Uri uri = this.LIZJ;
        iOExecutor.execute(new Runnable() { // from class: X.0mSR
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.LIZIZ = Fresco.getImagePipeline().isInBitmapMemoryCache(uri);
            }
        });
    }

    @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
    public final void onFinalImageSet(String str, Object obj, Animatable animatable) {
        Function2<Drawable, ImageInfo, Unit> function2;
        MomentListAdapter momentListAdapter = this.LIZLLL;
        long j = this.LIZ;
        Uri uri = this.LIZJ;
        boolean z = this.LIZIZ;
        int i = this.LJ;
        momentListAdapter.getClass();
        MomentListAdapter.LLLLIL(j, uri, z, null, i);
        Drawable topLevelDrawable = ((DraweeView) this.LJFF).getTopLevelDrawable();
        if (topLevelDrawable != null && (function2 = this.LJI) != null) {
            function2.invoke(topLevelDrawable, obj);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1401190mSQ(Uri uri, MomentListAdapter momentListAdapter, int i, ImageView imageView, Function2<? super Drawable, ? super ImageInfo, Unit> function2, Function1<? super Throwable, Unit> function1, C1402430mUQ c1402430mUQ) {
        this.LIZJ = uri;
        this.LIZLLL = momentListAdapter;
        this.LJ = i;
        this.LJFF = imageView;
        this.LJI = function2;
        this.LJII = function1;
        this.LJIIIIZZ = c1402430mUQ;
    }
}
