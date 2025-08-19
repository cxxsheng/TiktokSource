package Y;

import X.C0M4O;
import X.C2226908hE;
import X.C468750IJq;
import android.content.Context;
import android.graphics.Bitmap;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.lighten.core.BlurOptions;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.converter.BaseImageUrlModel;
import com.bytedance.lighten.core.listener.DummyImageLoadListener;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public class AOSubscribeS0S0600003_13 implements ObservableOnSubscribe {
    public final int $t;
    public float f6;
    public float f7;
    public float f8;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;
    public Object l4;
    public Object l5;

    @Override // io.reactivex.ObservableOnSubscribe
    public final void subscribe(ObservableEmitter<Bitmap> observableEmitter) {
        switch (this.$t) {
            case 0:
                subscribe$0(this, observableEmitter);
                break;
            case 1:
                subscribe$1(this, observableEmitter);
                break;
        }
    }

    public static final void subscribe$0(AOSubscribeS0S0600003_13 aOSubscribeS0S0600003_13, final ObservableEmitter it) {
        List<String> list;
        Intrinsics.checkNotNullParameter(it, "it");
        C2226908hE c2226908hE = (C2226908hE) aOSubscribeS0S0600003_13.l0;
        if (c2226908hE != null && (list = c2226908hE.LIZIZ) != null && list.size() > 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("createLoadImageObservable().");
            sb.append(((C2226908hE) aOSubscribeS0S0600003_13.l0).LIZIZ.get(0));
            ALog.d("PublishGuideWidgetAction", StringBuilderCache.release(sb));
            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(new BaseImageUrlModel(((C2226908hE) aOSubscribeS0S0600003_13.l0).LIZIZ));
            lightenImageRequestBuilderLoad.with((Context) aOSubscribeS0S0600003_13.l1);
            lightenImageRequestBuilderLoad.bitmapConfig((Bitmap.Config) aOSubscribeS0S0600003_13.l3);
            BlurOptions blurOptions = (BlurOptions) aOSubscribeS0S0600003_13.l4;
            Boolean bool = (Boolean) aOSubscribeS0S0600003_13.l5;
            if (blurOptions != null) {
                lightenImageRequestBuilderLoad.blur(blurOptions);
            }
            if (bool != null) {
                lightenImageRequestBuilderLoad.LJJJJL = bool.booleanValue();
            }
            final Context context = (Context) aOSubscribeS0S0600003_13.l1;
            final Bitmap bitmap = (Bitmap) aOSubscribeS0S0600003_13.l2;
            final float f = aOSubscribeS0S0600003_13.f6;
            final float f2 = aOSubscribeS0S0600003_13.f7;
            final float f3 = aOSubscribeS0S0600003_13.f8;
            lightenImageRequestBuilderLoad.loadBitmap(new DummyImageLoadListener() { // from class: X.0M4Q
                @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                public final void onCompleted(Bitmap bitmap2) {
                    if (bitmap2 != null && !bitmap2.isRecycled()) {
                        it.onNext(C468750IJq.LIZ(f, f2, f3, context, bitmap2));
                        return;
                    }
                    try {
                        it.onNext(C468750IJq.LIZ(f, f2, f3, context, bitmap));
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pla2.pus.PlayletPushImageUtil$createLoadImageObservable$1$2", "ocom21", "java/lang/Throwable", ProfileManager.VERSION);
                    }
                }

                @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                public final void onFailed(Throwable th) {
                    try {
                        it.onNext(C468750IJq.LIZ(f, f2, f3, context, bitmap));
                    } catch (Throwable th2) {
                        CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.pla2.pus.PlayletPushImageUtil$createLoadImageObservable$1$2", "ofai", "java/lang/Throwable", ProfileManager.VERSION);
                    }
                }
            });
            return;
        }
        it.onNext(C468750IJq.LIZ(aOSubscribeS0S0600003_13.f6, aOSubscribeS0S0600003_13.f7, aOSubscribeS0S0600003_13.f8, (Context) aOSubscribeS0S0600003_13.l1, (Bitmap) aOSubscribeS0S0600003_13.l2));
    }

    public static final void subscribe$1(AOSubscribeS0S0600003_13 aOSubscribeS0S0600003_13, final ObservableEmitter it) {
        List<String> list;
        Intrinsics.checkNotNullParameter(it, "it");
        C2226908hE c2226908hE = (C2226908hE) aOSubscribeS0S0600003_13.l0;
        if (c2226908hE != null && (list = c2226908hE.LIZIZ) != null && list.size() > 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("createLoadImageObservable().");
            sb.append(((C2226908hE) aOSubscribeS0S0600003_13.l0).LIZIZ.get(0));
            ALog.d("PublishGuideWidgetAction", StringBuilderCache.release(sb));
            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(new BaseImageUrlModel(((C2226908hE) aOSubscribeS0S0600003_13.l0).LIZIZ));
            lightenImageRequestBuilderLoad.with((Context) aOSubscribeS0S0600003_13.l1);
            lightenImageRequestBuilderLoad.bitmapConfig((Bitmap.Config) aOSubscribeS0S0600003_13.l3);
            BlurOptions blurOptions = (BlurOptions) aOSubscribeS0S0600003_13.l4;
            Boolean bool = (Boolean) aOSubscribeS0S0600003_13.l5;
            if (blurOptions != null) {
                lightenImageRequestBuilderLoad.blur(blurOptions);
            }
            if (bool != null) {
                lightenImageRequestBuilderLoad.LJJJJL = bool.booleanValue();
            }
            final Context context = (Context) aOSubscribeS0S0600003_13.l1;
            final Bitmap bitmap = (Bitmap) aOSubscribeS0S0600003_13.l2;
            final float f = aOSubscribeS0S0600003_13.f6;
            final float f2 = aOSubscribeS0S0600003_13.f7;
            final float f3 = aOSubscribeS0S0600003_13.f8;
            lightenImageRequestBuilderLoad.loadBitmap(new DummyImageLoadListener() { // from class: X.0M4P
                @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                public final void onCompleted(Bitmap bitmap2) {
                    if (bitmap2 != null && !bitmap2.isRecycled()) {
                        it.onNext(C0M4O.LIZ(f, f2, f3, context, bitmap2));
                        return;
                    }
                    try {
                        it.onNext(C0M4O.LIZ(f, f2, f3, context, bitmap));
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.a.ug.exp.w.uti.PublishGuideWidgetUtils$createLoadImageObservable$1$2", "ocom21", "java/lang/Throwable", ProfileManager.VERSION);
                    }
                }

                @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                public final void onFailed(Throwable th) {
                    try {
                        it.onNext(C0M4O.LIZ(f, f2, f3, context, bitmap));
                    } catch (Throwable th2) {
                        CatcherTrace.reportThrowable(th2, "c.b.a.ug.exp.w.uti.PublishGuideWidgetUtils$createLoadImageObservable$1$2", "ofai", "java/lang/Throwable", ProfileManager.VERSION);
                    }
                }
            });
            return;
        }
        it.onNext(C0M4O.LIZ(aOSubscribeS0S0600003_13.f6, aOSubscribeS0S0600003_13.f7, aOSubscribeS0S0600003_13.f8, (Context) aOSubscribeS0S0600003_13.l1, (Bitmap) aOSubscribeS0S0600003_13.l2));
    }

    public AOSubscribeS0S0600003_13(float f, float f2, float f3, Context context, Bitmap.Config config, Bitmap bitmap, BlurOptions blurOptions, C2226908hE c2226908hE, Boolean bool, int i) {
        this.$t = i;
        this.l0 = c2226908hE;
        this.l1 = context;
        this.l2 = bitmap;
        this.f6 = f;
        this.f7 = f2;
        this.f8 = f3;
        this.l3 = config;
        this.l4 = blurOptions;
        this.l5 = bool;
    }
}
