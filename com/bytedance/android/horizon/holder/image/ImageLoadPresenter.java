package com.bytedance.android.horizon.holder.image;

import X.C1660380tCT;
import X.C1660610tCq;
import X.C1662730tGG;
import X.C1662890tGW;
import X.C1663760tHv;
import X.C1663770tHw;
import X.C1663810tI0;
import X.C1663860tI5;
import X.C1663950tIE;
import X.InterfaceC1663940tID;
import Y.AObserverS397S0200000_33;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.view.View;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import com.GlobalProxyLancet;
import com.bytedance.android.horizon.base.model.HorizonStruct;
import com.bytedance.android.horizon.holder.HorizonVHPresenter;
import com.bytedance.android.horizon.holder.image.ImageLoadPresenter;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.lighten.core.ImageInfo;
import com.bytedance.lighten.core.ScaleType;
import com.bytedance.lighten.core.listener.DummyImageDisplayListener;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.playerkit.utils.ScreenUtils;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.ALambdaS970S0100000_33;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class ImageLoadPresenter extends HorizonVHPresenter {
    public final int k;
    public final Lazy l;

    /* renamed from: m, reason: collision with root package name */
    public final C1662730tGG f5537m;
    public final C1660380tCT n;
    public final C1660610tCq o;
    public boolean p;
    public final ImageHolderAbility q;

    public final SmartImageView LJI() {
        return (SmartImageView) this.l.getValue();
    }

    @Override // com.bytedance.android.horizon.holder.HorizonVHPresenter, X.InterfaceC1663700tHp
    public final void LIZLLL(boolean z) {
        this.i = null;
        LJI().setTag(null);
        LJI().setImageBitmap(null);
        LJI().setPlaceholderImage((Drawable) null);
        this.p = false;
    }

    public final boolean LJII(Object url) {
        Intrinsics.checkNotNullParameter(url, "url");
        if (this.i != null && Intrinsics.areEqual(url, LJI().getTag(R.id.kqd))) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.horizon.holder.HorizonVHPresenter, X.InterfaceC1663610tHg, androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageSelected(int i) {
        HorizonStruct horizonStruct;
        InterfaceC1663940tID photoModel;
        if (i == this.h && this.p && this.o.LJIIIZ && (horizonStruct = this.i) != null && (photoModel = horizonStruct.getPhotoModel()) != null) {
            LJIIIIZZ(photoModel, true);
        }
    }

    @Override // X.InterfaceC1663700tHp
    public final /* bridge */ /* synthetic */ void LIZIZ(Object obj, int i) {
        LJ(i, (HorizonStruct) obj);
    }

    @Override // com.bytedance.android.horizon.holder.HorizonVHPresenter
    public final void LJ(int i, HorizonStruct data) {
        Intrinsics.checkNotNullParameter(data, "data");
        super.LJ(i, data);
        InterfaceC1663940tID photoModel = data.getPhotoModel();
        if (photoModel == null) {
            return;
        }
        LJIIIIZZ(photoModel, false);
        this.n.a.LIZJ(this.d, new AObserverS397S0200000_33(this, data, 0));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ImageLoadPresenter(C1662890tGW vhContext, ImageHolderAbility imageHolderAbility) {
        super(vhContext);
        Intrinsics.checkNotNullParameter(vhContext, "vhContext");
        this.q = imageHolderAbility;
        this.k = R.id.lgv;
        this.l = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 10));
        ViewModel viewModel = new ViewModelProvider(this.d).get((Class<ViewModel>) C1662730tGG.class);
        Intrinsics.checkNotNullExpressionValue(viewModel, "ViewModelProvider(this).get(VM::class.java)");
        this.f5537m = (C1662730tGG) viewModel;
        ViewModel viewModel2 = new ViewModelProvider(this.d).get((Class<ViewModel>) C1660380tCT.class);
        Intrinsics.checkNotNullExpressionValue(viewModel2, "ViewModelProvider(this).get(VM::class.java)");
        this.n = (C1660380tCT) viewModel2;
        this.o = this.c.LIZIZ().LJJIJL;
    }

    public final void LJIIIIZZ(InterfaceC1663940tID interfaceC1663940tID, final boolean z) {
        C1660610tCq c1660610tCq;
        int i;
        C1660610tCq c1660610tCq2;
        Bitmap bitmap;
        Object objCreateFailure;
        this.p = false;
        final Object objLIZ = interfaceC1663940tID.LIZ();
        if (this.h == this.c.LIZIZ().LJIILL) {
            C1660610tCq c1660610tCq3 = this.o;
            Bitmap bitmap2 = c1660610tCq3.LIZ;
            c1660610tCq3.LIZ = null;
            try {
                Context context = this.g;
                Intrinsics.checkNotNullExpressionValue(context, "context");
                if (bitmap2 == null || bitmap2.isRecycled()) {
                    objCreateFailure = null;
                } else {
                    int iLIZ = ScreenUtils.LIZ(context);
                    int width = bitmap2.getWidth();
                    int height = bitmap2.getHeight();
                    float f = iLIZ / width;
                    Matrix matrix = new Matrix();
                    matrix.postScale(f, f);
                    objCreateFailure = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(bitmap2, 0, 0, width, height, matrix, false);
                }
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.hor.hol.ima.ImageLoadPresenter", "gbit", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                objCreateFailure = null;
            }
            Bitmap bitmap3 = (Bitmap) objCreateFailure;
            if (bitmap3 != null) {
                C1663950tIE c1663950tIE = new C1663950tIE(LJI(), z);
                C1662730tGG c1662730tGG = this.f5537m;
                c1662730tGG.getClass();
                c1662730tGG.a.LJI(c1663950tIE);
                LJI().setImageBitmap(bitmap3);
                C1663860tI5 c1663860tI5 = new C1663860tI5(null, LJI(), new ImageInfo(bitmap3.getWidth(), bitmap3.getHeight(), 5), null);
                C1662730tGG c1662730tGG2 = this.f5537m;
                c1662730tGG2.getClass();
                c1662730tGG2.b.LJI(c1663860tI5);
                this.p = false;
                return;
            }
        }
        if (objLIZ == null) {
            return;
        }
        LJI().setTag(R.id.kqd, objLIZ);
        C1663810tI0 c1663810tI0 = new C1663810tI0();
        Context context2 = this.g;
        C1663770tHw c1663770tHw = c1663810tI0.LIZ;
        c1663770tHw.LIZ = context2;
        c1663770tHw.LIZIZ = objLIZ;
        c1663770tHw.LJ = ScaleType.FIT_CENTER;
        c1663770tHw.LIZLLL = this.o.LJFF;
        c1663810tI0.LIZ(new ALambdaS970S0100000_33(this, 1));
        c1663810tI0.LIZ(this.c.LIZIZ().LJJIJL.LJIIIIZZ);
        c1663810tI0.LIZ.LIZJ = LJI();
        c1663810tI0.LIZ.LJI = new DummyImageDisplayListener() { // from class: X.0tHy
            @Override // com.bytedance.lighten.core.listener.DummyImageDisplayListener, com.bytedance.lighten.core.listener.ImageDisplayListener
            public final void onStart(Uri uri, View view) {
                if (this.LIZIZ.LJII(objLIZ)) {
                    ImageLoadPresenter imageLoadPresenter = this.LIZIZ;
                    C1663950tIE c1663950tIE2 = new C1663950tIE(view, z);
                    C1662730tGG c1662730tGG3 = imageLoadPresenter.f5537m;
                    c1662730tGG3.getClass();
                    c1662730tGG3.a.LJI(c1663950tIE2);
                }
            }

            @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
            public final void onFailed(Uri uri, View view, Throwable th2) {
                if (this.LIZIZ.LJII(objLIZ)) {
                    ImageLoadPresenter imageLoadPresenter = this.LIZIZ;
                    C1663910tIA c1663910tIA = new C1663910tIA(view, th2);
                    C1662730tGG c1662730tGG3 = imageLoadPresenter.f5537m;
                    c1662730tGG3.getClass();
                    c1662730tGG3.c.LJI(c1663910tIA);
                    imageLoadPresenter.p = true;
                }
            }

            @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
            public final void onComplete(Uri uri, View view, ImageInfo imageInfo, Animatable animatable) {
                if (this.LIZIZ.LJII(objLIZ)) {
                    ImageLoadPresenter imageLoadPresenter = this.LIZIZ;
                    C1663860tI5 c1663860tI52 = new C1663860tI5(uri, view, imageInfo, animatable);
                    C1662730tGG c1662730tGG3 = imageLoadPresenter.f5537m;
                    c1662730tGG3.getClass();
                    c1662730tGG3.b.LJI(c1663860tI52);
                    imageLoadPresenter.p = false;
                }
            }
        };
        if (this.h == this.c.LIZIZ().LJIILL && (bitmap = (c1660610tCq2 = this.o).LIZJ) != null) {
            c1660610tCq2.LIZJ = null;
            if (!bitmap.isRecycled()) {
                c1663810tI0.LIZ.LJFF = new BitmapDrawable(bitmap);
            }
        }
        if (this.h == this.c.LIZIZ().LJIILL && (i = (c1660610tCq = this.o).LIZIZ) >= 0) {
            c1663810tI0.LIZ.LJIIIIZZ = i;
            c1660610tCq.LIZIZ = -1;
        }
        C1663760tHv.LIZIZ(c1663810tI0.LIZ);
    }
}
