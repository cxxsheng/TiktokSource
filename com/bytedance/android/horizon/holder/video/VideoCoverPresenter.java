package com.bytedance.android.horizon.holder.video;

import X.C1660380tCT;
import X.C1662670tGA;
import X.C1662890tGW;
import X.C1663760tHv;
import X.C1663770tHw;
import X.C1663810tI0;
import X.C1664120tIV;
import X.InterfaceC1662160tFL;
import X.InterfaceC20091213cZ;
import Y.AObserverS263S0100000_33;
import Y.AObserverS397S0200000_33;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.view.View;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import com.bytedance.android.horizon.base.model.HorizonStruct;
import com.bytedance.android.horizon.holder.HorizonVHPresenter;
import com.bytedance.android.horizon.holder.video.VideoCoverPresenter;
import com.bytedance.lighten.core.ImageInfo;
import com.bytedance.lighten.core.ScaleType;
import com.bytedance.lighten.core.listener.DummyImageDisplayListener;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.ALambdaS970S0100000_33;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class VideoCoverPresenter extends HorizonVHPresenter {
    public final SmartImageView k;
    public final C1662670tGA l;

    /* renamed from: m, reason: collision with root package name */
    public final C1660380tCT f5539m;
    public final VideoHolderAbility n;

    @Override // com.bytedance.android.horizon.holder.HorizonVHPresenter, X.InterfaceC1660690tCy
    public final void onViewHolderUnSelected() {
        SmartImageView smartImageView = this.k;
        if (smartImageView != null) {
            smartImageView.setVisibility(0);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VideoCoverPresenter.onViewHolderUnSelected position ");
        sb.append(this.h);
        LJIIIIZZ(StringBuilderCache.release(sb));
    }

    @Override // com.bytedance.android.horizon.holder.HorizonVHPresenter, X.InterfaceC1663700tHp
    public final void LIZLLL(boolean z) {
        this.i = null;
        SmartImageView smartImageView = this.k;
        if (smartImageView != null) {
            smartImageView.setImageBitmap(null);
        }
        SmartImageView smartImageView2 = this.k;
        if (smartImageView2 != null) {
            smartImageView2.setPlaceholderImage((Drawable) null);
        }
        SmartImageView smartImageView3 = this.k;
        if (smartImageView3 != null) {
            smartImageView3.setVisibility(0);
        }
    }

    public final boolean LJI(Object url) {
        Object tag;
        Intrinsics.checkNotNullParameter(url, "url");
        if (this.i != null) {
            SmartImageView smartImageView = this.k;
            if (smartImageView != null) {
                tag = smartImageView.getTag(R.id.kqd);
            } else {
                tag = null;
            }
            if (Intrinsics.areEqual(url, tag)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void LJII(InterfaceC1662160tFL video) {
        SmartImageView smartImageView;
        Intrinsics.checkNotNullParameter(video, "video");
        final Object objLIZIZ = video.LIZIZ();
        if (objLIZIZ == null || (smartImageView = this.k) == null) {
            return;
        }
        smartImageView.setVisibility(0);
        smartImageView.setTag(R.id.kqd, objLIZIZ);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(" VideoCoverPresenter.loadCover coverUrl:");
        sb.append(objLIZIZ);
        LJIIIIZZ(StringBuilderCache.release(sb));
        C1663810tI0 c1663810tI0 = new C1663810tI0();
        C1663770tHw c1663770tHw = c1663810tI0.LIZ;
        c1663770tHw.LIZJ = smartImageView;
        c1663770tHw.LIZIZ = objLIZIZ;
        c1663770tHw.LIZ = this.g;
        c1663770tHw.LJ = ScaleType.FIT_CENTER;
        c1663810tI0.LIZ(new ALambdaS970S0100000_33(this, 2));
        c1663810tI0.LIZ(this.c.LIZIZ().LJJIJL.LJIIIIZZ);
        DummyImageDisplayListener dummyImageDisplayListener = new DummyImageDisplayListener() { // from class: X.0tHx
            @Override // com.bytedance.lighten.core.listener.DummyImageDisplayListener, com.bytedance.lighten.core.listener.ImageDisplayListener
            public final void onStart(Uri uri, View view) {
                if (this.LIZIZ.LJI(objLIZIZ)) {
                    VideoCoverPresenter videoCoverPresenter = this.LIZIZ;
                    C1663950tIE c1663950tIE = new C1663950tIE(view, false);
                    C1662670tGA c1662670tGA = videoCoverPresenter.l;
                    c1662670tGA.getClass();
                    c1662670tGA.b.LJI(c1663950tIE);
                }
            }

            @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
            public final void onFailed(Uri uri, View view, Throwable th) {
                if (this.LIZIZ.LJI(objLIZIZ)) {
                    VideoCoverPresenter videoCoverPresenter = this.LIZIZ;
                    C1663910tIA c1663910tIA = new C1663910tIA(view, th);
                    C1662670tGA c1662670tGA = videoCoverPresenter.l;
                    c1662670tGA.getClass();
                    c1662670tGA.d.LJI(c1663910tIA);
                }
            }

            @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
            public final void onComplete(Uri uri, View view, ImageInfo imageInfo, Animatable animatable) {
                if (this.LIZIZ.LJI(objLIZIZ)) {
                    VideoCoverPresenter videoCoverPresenter = this.LIZIZ;
                    C1663860tI5 c1663860tI5 = new C1663860tI5(uri, view, imageInfo, animatable);
                    videoCoverPresenter.LJIIIIZZ("VideoCoverPresenter.onCoverComplete");
                    C1662670tGA c1662670tGA = videoCoverPresenter.l;
                    c1662670tGA.getClass();
                    c1662670tGA.c.LJI(c1663860tI5);
                }
            }
        };
        C1663770tHw c1663770tHw2 = c1663810tI0.LIZ;
        c1663770tHw2.LJI = dummyImageDisplayListener;
        C1663760tHv.LIZIZ(c1663770tHw2);
    }

    public final void LJIIIIZZ(String str) {
        Integer numValueOf;
        int iHashCode;
        InterfaceC20091213cZ interfaceC20091213cZ;
        C1664120tIV c1664120tIV = C1664120tIV.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VH-");
        WeakReference<InterfaceC20091213cZ> weakReference = this.l.o;
        if (weakReference != null && (interfaceC20091213cZ = weakReference.get()) != null) {
            numValueOf = Integer.valueOf(interfaceC20091213cZ.hashCode());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        sb.append(' ');
        sb.append(str);
        sb.append(" cover-");
        SmartImageView smartImageView = this.k;
        if (smartImageView != null) {
            iHashCode = smartImageView.hashCode();
        } else {
            iHashCode = 0;
        }
        sb.append(iHashCode);
        c1664120tIV.LIZ("horizon_holder", StringBuilderCache.release(sb));
    }

    @Override // X.InterfaceC1663700tHp
    public final /* bridge */ /* synthetic */ void LIZIZ(Object obj, int i) {
        LJ(i, (HorizonStruct) obj);
    }

    @Override // com.bytedance.android.horizon.holder.HorizonVHPresenter
    public final void LJ(int i, HorizonStruct data) {
        Intrinsics.checkNotNullParameter(data, "data");
        super.LJ(i, data);
        InterfaceC1662160tFL videoModel = data.getVideoModel();
        if (videoModel == null) {
            return;
        }
        LJII(videoModel);
        this.l.f3594m.LIZJ(this.d, new AObserverS263S0100000_33(this, 5));
        this.l.a.LIZJ(this.d, new AObserverS263S0100000_33(this, 6));
        this.f5539m.a.LIZJ(this.d, new AObserverS397S0200000_33(this, data, 1));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VideoCoverPresenter(C1662890tGW vhContext, VideoHolderAbility videoHolderAbility) {
        SmartImageView smartImageView;
        super(vhContext);
        Intrinsics.checkNotNullParameter(vhContext, "vhContext");
        this.n = videoHolderAbility;
        if (videoHolderAbility != null && videoHolderAbility.LJIIIZ() != -1) {
            smartImageView = (SmartImageView) this.e.LIZ(videoHolderAbility.LJIIIZ());
        } else {
            smartImageView = null;
        }
        this.k = smartImageView;
        ViewModel viewModel = new ViewModelProvider(this.d).get((Class<ViewModel>) C1662670tGA.class);
        Intrinsics.checkNotNullExpressionValue(viewModel, "ViewModelProvider(this).get(VM::class.java)");
        this.l = (C1662670tGA) viewModel;
        ViewModel viewModel2 = new ViewModelProvider(this.d).get((Class<ViewModel>) C1660380tCT.class);
        Intrinsics.checkNotNullExpressionValue(viewModel2, "ViewModelProvider(this).get(VM::class.java)");
        this.f5539m = (C1660380tCT) viewModel2;
    }
}
