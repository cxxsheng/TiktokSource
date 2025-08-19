package X;

import android.content.res.Resources;
import android.graphics.Bitmap;
import androidx.core.view.ViewCompat;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.bytedance.GamoraAlsExtKt;
import com.bytedance.als.LogicComponent;
import com.bytedance.als.dsl.AlsComponentBuilder;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.images.AsyncTask;
import com.ss.android.ugc.aweme.images.ImageEditBean;
import com.ss.android.ugc.aweme.privewedit.PreviewImageItemScene;
import com.ss.android.ugc.aweme.privewedit.adapter.ImagesEditPagerSceneAdapter;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS954S0100000_17;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SBq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C721470SBq extends LogicComponent<C0S5Q> implements C0S5Q, InterfaceC680210QfQ {
    public final ObjectContainer a;
    public final AbstractC2274651Dts b;
    public final InterfaceC726790SWc c;
    public final C0SCW d;
    public final C0SCS e;
    public final Function2<AlsComponentBuilder, AbstractC2274651Dts, Unit> f;
    public final Lazy g;
    public ViewPager h;
    public List<ImageEditBean> i;
    public VideoPublishEditModel j;
    public boolean k;

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this;
    }

    public final void z0() {
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.C0S5Q
    public final void Ta() {
        x0(null);
        this.k = false;
    }

    @Override // X.C0S5Q
    public final void Pj() {
        if (!this.k) {
            u0(t0().getCurrentItem());
        }
    }

    public final ImagesEditPagerSceneAdapter s0() {
        PagerAdapter adapter = t0().getAdapter();
        Intrinsics.checkNotNull(adapter, "null cannot be cast to non-null type com.ss.android.ugc.aweme.privewedit.adapter.ImagesEditPagerSceneAdapter");
        return (ImagesEditPagerSceneAdapter) adapter;
    }

    public final ViewPager t0() {
        ViewPager viewPager = this.h;
        if (viewPager != null) {
            return viewPager;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewPager");
        return null;
    }

    @Override // X.C0S5Q
    public final PreviewImageItemScene getCurrentScene() {
        return (PreviewImageItemScene) ((LinkedHashMap) s0().j).get(Integer.valueOf(t0().getCurrentItem()));
    }

    @Override // X.C0S5Q
    public final void d11() {
        if (t0().getAdapter() instanceof ImagesEditPagerSceneAdapter) {
            PagerAdapter adapter = t0().getAdapter();
            Intrinsics.checkNotNull(adapter, "null cannot be cast to non-null type com.ss.android.ugc.aweme.privewedit.adapter.ImagesEditPagerSceneAdapter");
            ImagesEditPagerSceneAdapter imagesEditPagerSceneAdapter = (ImagesEditPagerSceneAdapter) adapter;
            imagesEditPagerSceneAdapter.k = false;
            imagesEditPagerSceneAdapter.LJJI();
        }
        t0().setBackgroundColor(0);
    }

    @Override // X.C0S5Q
    public final void sN0() {
        if (t0().getAdapter() instanceof ImagesEditPagerSceneAdapter) {
            PagerAdapter adapter = t0().getAdapter();
            Intrinsics.checkNotNull(adapter, "null cannot be cast to non-null type com.ss.android.ugc.aweme.privewedit.adapter.ImagesEditPagerSceneAdapter");
            ImagesEditPagerSceneAdapter imagesEditPagerSceneAdapter = (ImagesEditPagerSceneAdapter) adapter;
            imagesEditPagerSceneAdapter.k = true;
            imagesEditPagerSceneAdapter.LJJI();
        }
        t0().setBackgroundColor(ViewCompat.MEASURED_STATE_MASK);
    }

    @Override // X.C0S5Q
    public final void be0() {
        C721580SCb c721580SCb;
        List<ImageEditBean> list = this.i;
        Bitmap tempBmp = null;
        if (list == null) {
            Intrinsics.throwUninitializedPropertyAccessException("data");
            list = null;
        }
        ImageEditBean imageEditBean = list.get(t0().getCurrentItem());
        Bitmap bitmapFn0 = ((C0S7H) this.g.getValue()).fn0(imageEditBean.getPreviewInfo().getTempBmp());
        if (bitmapFn0 != null) {
            if (imageEditBean.getPreviewInfo().getTempBmp() != null && !Intrinsics.areEqual(imageEditBean.getPreviewInfo().getTempBmp(), bitmapFn0)) {
                tempBmp = imageEditBean.getPreviewInfo().getTempBmp();
            }
            imageEditBean.getPreviewInfo().setTempBmp(bitmapFn0);
            imageEditBean.getPreviewInfo().setAsyncTask(AsyncTask.TEMP_BITMAP_TO_FILE);
            PreviewImageItemScene previewImageItemScene = (PreviewImageItemScene) ((LinkedHashMap) s0().j).get(Integer.valueOf(t0().getCurrentItem()));
            if (previewImageItemScene != null && (c721580SCb = previewImageItemScene.n) != null && Intrinsics.areEqual(c721580SCb.getData(), imageEditBean)) {
                c721580SCb.LIZIZ();
            }
            if (tempBmp != null) {
                tempBmp.recycle();
            }
        }
    }

    @Override // X.C0S5Q
    public final void cH(ViewPager viewPager) {
        Intrinsics.checkNotNullParameter(viewPager, "viewPager");
        this.h = viewPager;
        ViewPager.OnPageChangeListener onPageChangeListener = new ViewPager.OnPageChangeListener() { // from class: X.0SBr
            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageScrolled(int i, float f, int i2) {
            }

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageScrollStateChanged(int i) {
                if (i == 1) {
                    this.a.sN0();
                }
            }

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageSelected(int i) {
                this.a.s0().h = i;
                this.a.x0(Integer.valueOf(i));
                this.a.u0(i);
                List<ImageEditBean> list = this.a.i;
                if (list == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("data");
                    list = null;
                }
                C721470SBq c721470SBq = this.a;
                int i2 = 0;
                for (Object obj : list) {
                    int i3 = i2 + 1;
                    if (i2 < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    c721470SBq.p80((ImageEditBean) obj);
                    i2 = i3;
                }
                this.a.getClass();
            }
        };
        Intrinsics.checkNotNull(onPageChangeListener);
        viewPager.addOnPageChangeListener(onPageChangeListener);
    }

    public final void u0(int i) {
        for (PreviewImageItemScene previewImageItemScene : ((LinkedHashMap) s0().j).values()) {
            if (previewImageItemScene.e == i && !previewImageItemScene.a) {
                previewImageItemScene.LLJJIJIIJIL(true);
            }
        }
    }

    public final void x0(Integer num) {
        for (PreviewImageItemScene previewImageItemScene : ((LinkedHashMap) s0().j).values()) {
            int i = previewImageItemScene.e;
            if (num == null || i != num.intValue()) {
                if (previewImageItemScene.a) {
                    previewImageItemScene.LLJJIJIIJIL(false);
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x008f  */
    @Override // X.C0S5Q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final io.reactivex.Observable<java.lang.Boolean> p80(final com.ss.android.ugc.aweme.images.ImageEditBean r5) {
        /*
            r4 = this;
            java.lang.String r0 = "imageEditBean"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            io.reactivex.subjects.BehaviorSubject r3 = io.reactivex.subjects.BehaviorSubject.create()
            java.lang.String r0 = "create(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r0)
            com.ss.android.ugc.aweme.images.PreviewImageInfo r0 = r5.getPreviewInfo()
            com.ss.android.ugc.aweme.images.AsyncTask r0 = r0.getAsyncTask()
            if (r0 == 0) goto L8f
            int[] r1 = X.C721490SBs.LIZ
            int r0 = r0.ordinal()
            r1 = r1[r0]
            r2 = 1
            if (r1 == r2) goto L5d
            r0 = 2
            if (r1 == r0) goto L4c
            r0 = 3
            if (r1 != r0) goto L8f
            kotlin.Lazy r0 = r4.g
            java.lang.Object r2 = r0.getValue()
            X.0S7H r2 = (X.C0S7H) r2
            com.ss.android.ugc.aweme.privewedit.ImagesPreviewComponent$exportNewestBitmapToFile$1 r1 = new com.ss.android.ugc.aweme.privewedit.ImagesPreviewComponent$exportNewestBitmapToFile$1
            r1.<init>()
            r0 = 0
            r2.Gr0(r5, r0, r1)
        L3a:
            com.ss.android.ugc.aweme.images.PreviewImageInfo r1 = r5.getPreviewInfo()
            r0 = 0
            r1.setAsyncTask(r0)
            io.reactivex.Observable r1 = r3.hide()
            java.lang.String r0 = "hide(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            return r1
        L4c:
            kotlin.Lazy r0 = r4.g
            java.lang.Object r1 = r0.getValue()
            X.0S7H r1 = (X.C0S7H) r1
            com.ss.android.ugc.aweme.privewedit.ImagesPreviewComponent$exportNewestBitmapToFile$1 r0 = new com.ss.android.ugc.aweme.privewedit.ImagesPreviewComponent$exportNewestBitmapToFile$1
            r0.<init>()
            r1.Gr0(r5, r2, r0)
            goto L3a
        L5d:
            com.ss.android.ugc.aweme.images.PreviewImageInfo r0 = r5.getPreviewInfo()
            android.graphics.Bitmap r0 = r0.getTempBmp()
            if (r0 == 0) goto L3a
            com.ss.android.ugc.aweme.images.PreviewImageInfo r0 = r5.getPreviewInfo()
            boolean r0 = r0.isTempBmpSaving()
            if (r0 != 0) goto L3a
            com.ss.android.ugc.aweme.images.PreviewImageInfo r0 = r5.getPreviewInfo()
            r0.setTempBmpSaving(r2)
            Y.ACallableS110S0200000_13 r1 = new Y.ACallableS110S0200000_13
            r0 = 16
            r1.<init>(r4, r5, r0)
            bolts.Task r2 = bolts.Task.callInBackground(r1)
            Y.AContinuationS184S0300000_17 r1 = new Y.AContinuationS184S0300000_17
            r0 = 0
            r1.<init>(r5, r4, r3, r0)
            java.util.concurrent.Executor r0 = bolts.Task.UI_THREAD_EXECUTOR
            r2.continueWith(r1, r0)
            goto L3a
        L8f:
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            r3.onNext(r0)
            goto L3a
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C721470SBq.p80(com.ss.android.ugc.aweme.images.ImageEditBean):io.reactivex.Observable");
    }

    @Override // X.C0S5Q
    public final void El(VideoPublishEditModel model, List images) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(images, "images");
        Intrinsics.checkNotNullParameter(model, "model");
        this.i = images;
        this.j = model;
        Lighten.LIZ().LJIIIZ();
        Lighten.LIZ().LJIILL();
        ViewPager viewPagerT0 = t0();
        viewPagerT0.setAdapter(new ImagesEditPagerSceneAdapter(CollectionsKt___CollectionsKt.toMutableList((Collection) images), this.b, this.c, this.d, new ALambdaS954S0100000_17(this, 30), this.e, this.f));
        viewPagerT0.setOffscreenPageLimit(1);
    }

    public C721470SBq(ObjectContainer diContainer, AbstractC2274651Dts parentScene, C732490ShY gestureService, C0SCW callback, C0SCS config, Function2 registerExternalComponents) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        Intrinsics.checkNotNullParameter(gestureService, "gestureService");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(registerExternalComponents, "registerExternalComponents");
        this.a = diContainer;
        this.b = parentScene;
        this.c = gestureService;
        this.d = callback;
        this.e = config;
        this.f = registerExternalComponents;
        this.g = GamoraAlsExtKt.LIZ(this, C0S7H.class);
        this.k = true;
    }
}
