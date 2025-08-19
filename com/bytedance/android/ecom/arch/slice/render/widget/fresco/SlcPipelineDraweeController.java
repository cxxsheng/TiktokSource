package com.bytedance.android.ecom.arch.slice.render.widget.fresco;

import X.C1883830z0s;
import X.C1883900z0z;
import X.C1884660z2D;
import X.C1884780z2P;
import android.graphics.drawable.Drawable;
import com.bytedance.android.ecom.arch.slice.debug.SlcDebug;
import com.bytedance.android.ecom.arch.slice.render.util.SlcOsUtils;
import com.bytedance.android.ecom.arch.slice.render.widget.fresco.SlcPipelineDraweeController;
import com.facebook.common.executors.UiThreadImmediateExecutorService;
import com.facebook.common.internal.Objects;
import com.facebook.common.internal.Supplier;
import com.facebook.common.references.CloseableReference;
import com.facebook.datasource.DataSource;
import com.facebook.drawee.components.DeferredReleaser;
import com.facebook.drawee.controller.BaseControllerListener;
import com.facebook.drawee.interfaces.DraweeHierarchy;
import com.facebook.drawee.interfaces.SettableDraweeHierarchy;
import com.facebook.imagepipeline.drawable.DrawableFactory;
import com.facebook.imagepipeline.image.CloseableImage;
import com.facebook.imagepipeline.image.ImageInfo;
import com.facebook.imagepipeline.request.ImageRequest;
import java.util.ArrayList;
import java.util.concurrent.Executor;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes32.dex */
public class SlcPipelineDraweeController implements DeferredReleaser.Releasable {
    public final AsyncDeferredReleaser a;
    public Executor b;
    public BaseControllerListener<ImageInfo> c;
    public SettableDraweeHierarchy d;
    public String e;
    public Object f;
    public volatile boolean g;
    public volatile boolean h;
    public DataSource<CloseableReference<CloseableImage>> i;
    public CloseableReference<CloseableImage> j;
    public Drawable k;
    public boolean l = true;

    /* renamed from: m, reason: collision with root package name */
    public ImageRequest f5353m;
    public C1884660z2D n;
    public final DrawableFactory o;
    public Supplier<DataSource<CloseableReference<CloseableImage>>> p;

    @Override // com.facebook.drawee.components.DeferredReleaser.Releasable
    public final void release() {
        LJFF();
    }

    public final BaseControllerListener<ImageInfo> LIZIZ() {
        BaseControllerListener<ImageInfo> baseControllerListener = this.c;
        if (baseControllerListener == null) {
            return new BaseControllerListener<>();
        }
        return baseControllerListener;
    }

    public final void LJFF() {
        boolean z = this.h;
        this.h = false;
        final DataSource<CloseableReference<CloseableImage>> dataSource = this.i;
        this.i = null;
        SlcOsUtils.postOnUIThread(new Function0() { // from class: X.0z1y
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                SlcPipelineDraweeController slcPipelineDraweeController = this.a;
                DataSource dataSource2 = dataSource;
                if (dataSource2 != null) {
                    slcPipelineDraweeController.getClass();
                    dataSource2.close();
                }
                CloseableReference<CloseableImage> closeableReference = slcPipelineDraweeController.j;
                slcPipelineDraweeController.j = null;
                Object obj = slcPipelineDraweeController.k;
                slcPipelineDraweeController.k = null;
                if (obj != null && (obj instanceof InterfaceC1331420kdt)) {
                    ((InterfaceC1331420kdt) obj).dropCaches();
                }
                if (closeableReference != null) {
                    CloseableReference.closeSafely(closeableReference);
                }
                return Unit.INSTANCE;
            }
        });
        if (z) {
            LIZIZ().onRelease(this.e);
        }
    }

    public final String toString() {
        int valueHash;
        Objects.ToStringHelper stringHelper = Objects.toStringHelper(this);
        stringHelper.add("isAttached", this.g);
        stringHelper.add("isRequestSubmitted", this.h);
        CloseableReference<CloseableImage> closeableReference = this.j;
        if (closeableReference != null) {
            valueHash = closeableReference.getValueHash();
        } else {
            valueHash = 0;
        }
        stringHelper.add("fetchedImage", valueHash);
        stringHelper.add("dataSourceSupplier", this.p);
        return stringHelper.toString();
    }

    public void setUiThreadImmediateExecutor(Executor executor) {
        if (executor != null) {
            this.b = executor;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LIZ(BaseControllerListener<? super ImageInfo> baseControllerListener) {
        boolean z;
        if (baseControllerListener != 0) {
            z = true;
        } else {
            z = false;
        }
        SlcDebug.LIZ(z, null, null);
        BaseControllerListener<ImageInfo> baseControllerListener2 = this.c;
        if (baseControllerListener2 instanceof C1883900z0z) {
            C1883830z0s c1883830z0s = (C1883830z0s) baseControllerListener2;
            synchronized (c1883830z0s) {
                ((ArrayList) c1883830z0s.LIZ).add(baseControllerListener);
            }
        } else {
            if (baseControllerListener2 != null) {
                C1883830z0s<ImageInfo> c1883830z0s2 = new C1883830z0s<ImageInfo>() { // from class: X.0z0z
                };
                c1883830z0s2.addListener(baseControllerListener2);
                c1883830z0s2.addListener(baseControllerListener);
                this.c = c1883830z0s2;
                return;
            }
            this.c = baseControllerListener;
        }
    }

    public final void LJI(DraweeHierarchy draweeHierarchy) {
        if (this.h) {
            this.a.cancelDeferredRelease(this);
            release();
        }
        if (this.d != null) {
            this.d = null;
        }
        if (draweeHierarchy != null) {
            if (draweeHierarchy instanceof SettableDraweeHierarchy) {
                this.d = (SettableDraweeHierarchy) draweeHierarchy;
            } else {
                this.d = null;
                SlcDebug.assertNotPossible(null, null);
            }
        }
    }

    public final synchronized void LIZJ(String str, Object obj) {
        AsyncDeferredReleaser asyncDeferredReleaser;
        if (!this.l && (asyncDeferredReleaser = this.a) != null) {
            asyncDeferredReleaser.cancelDeferredRelease(this);
        }
        this.g = false;
        LJFF();
        BaseControllerListener<ImageInfo> baseControllerListener = this.c;
        if (baseControllerListener instanceof C1883900z0z) {
            ((C1883900z0z) baseControllerListener).clearListeners();
        } else {
            this.c = null;
        }
        this.d = null;
        this.e = str;
        this.f = obj;
    }

    public final boolean LIZLLL(String str, DataSource<CloseableReference<CloseableImage>> dataSource) {
        Boolean bool;
        C1884660z2D c1884660z2D = this.n;
        if (c1884660z2D == null) {
            bool = Boolean.TRUE;
        } else {
            SlcDebug.assertMainThread();
            if (c1884660z2D.LIZ) {
                bool = Boolean.TRUE;
            } else {
                bool = Boolean.FALSE;
            }
        }
        if (bool.booleanValue()) {
            return false;
        }
        DataSource<CloseableReference<CloseableImage>> dataSource2 = this.i;
        if (dataSource == null && dataSource2 == null) {
            return true;
        }
        if (!str.equals(this.e) || dataSource != dataSource2 || !this.h) {
            return false;
        }
        return true;
    }

    public SlcPipelineDraweeController(AsyncDeferredReleaser asyncDeferredReleaser, C1884780z2P c1884780z2P, UiThreadImmediateExecutorService uiThreadImmediateExecutorService) {
        this.a = asyncDeferredReleaser;
        this.b = uiThreadImmediateExecutorService;
        LIZJ(null, null);
        this.o = c1884780z2P;
    }

    public final void LJ(String str, DataSource<CloseableReference<CloseableImage>> dataSource, Throwable th, boolean z) {
        if (!LIZLLL(str, dataSource)) {
            dataSource.close();
        } else if (z) {
            this.i = null;
            LIZIZ().onFailure(this.e, th);
        } else {
            LIZIZ().onIntermediateImageFailed(this.e, th);
        }
    }
}
