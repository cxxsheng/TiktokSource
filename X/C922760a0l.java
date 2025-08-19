package X;

import android.content.Context;
import android.graphics.drawable.Animatable;
import android.net.Uri;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.livesdkapi.depend.model.live.episode.VSWatermark;
import com.bytedance.android.livesdkapi.depend.model.live.episode.VSWatermarkIcon;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.lighten.core.ImageInfo;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.listener.DummyImageDisplayListener;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lancet.ImageStopLossLanect;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import defpackage.v2;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0a0l, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C922760a0l extends SmartImageView {
    public final boolean a;
    public final Integer b;
    public final List<VSWatermarkIcon> c;
    public boolean d;
    public int e;
    public RelativeLayout.LayoutParams f;
    public int g;
    public int h;
    public int i;
    public float j;
    public float k;
    public float l;

    /* renamed from: m, reason: collision with root package name */
    public int f2702m;
    public int n;

    @Override // com.facebook.drawee.view.DraweeView, android.widget.ImageView, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ImageStopLossLanect.clearImage(this);
    }

    @Override // com.bytedance.lighten.loader.SmartImageView, com.facebook.drawee.view.SimpleDraweeView, com.facebook.drawee.view.GenericDraweeView, com.facebook.drawee.view.DraweeView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.l.vs.VSWatermarkView", "com_ss_android_ugc_aweme_live_vs_VSWatermarkView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LJI(int i, boolean z) {
        RelativeLayout.LayoutParams layoutParams;
        final VSWatermarkIcon vSWatermarkIcon;
        IImageModel iImageModel;
        int iIntValue;
        int iIntValue2;
        if (this.c == null) {
            return;
        }
        this.e = i;
        this.d = z;
        ViewGroup.LayoutParams layoutParams2 = getLayoutParams();
        Object obj = null;
        if ((layoutParams2 instanceof RelativeLayout.LayoutParams) && (layoutParams = (RelativeLayout.LayoutParams) layoutParams2) != null) {
            this.f = layoutParams;
            if (this.d) {
                this.j = this.e / 1080.0f;
                if (this.a) {
                    Iterator<T> it = this.c.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        Object next = it.next();
                        Long l = ((VSWatermarkIcon) next).iconType;
                        if (l != null && l.longValue() == 4) {
                            obj = next;
                            break;
                        }
                    }
                    vSWatermarkIcon = (VSWatermarkIcon) obj;
                } else {
                    Iterator<T> it2 = this.c.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            break;
                        }
                        Object next2 = it2.next();
                        Long l2 = ((VSWatermarkIcon) next2).iconType;
                        if (l2 != null && l2.longValue() == 3) {
                            obj = next2;
                            break;
                        }
                    }
                    vSWatermarkIcon = (VSWatermarkIcon) obj;
                }
            } else {
                this.j = this.e / 1920.0f;
                if (this.a) {
                    Iterator<T> it3 = this.c.iterator();
                    while (true) {
                        if (!it3.hasNext()) {
                            break;
                        }
                        Object next3 = it3.next();
                        Long l3 = ((VSWatermarkIcon) next3).iconType;
                        if (l3 != null && l3.longValue() == 4) {
                            obj = next3;
                            break;
                        }
                    }
                    vSWatermarkIcon = (VSWatermarkIcon) obj;
                } else {
                    Iterator<T> it4 = this.c.iterator();
                    while (true) {
                        if (!it4.hasNext()) {
                            break;
                        }
                        Object next4 = it4.next();
                        Long l4 = ((VSWatermarkIcon) next4).iconType;
                        if (l4 != null && l4.longValue() == 1) {
                            obj = next4;
                            break;
                        }
                    }
                    vSWatermarkIcon = (VSWatermarkIcon) obj;
                }
            }
            if (vSWatermarkIcon != null && (iImageModel = vSWatermarkIcon.icon) != null) {
                Integer landscapeMargin = vSWatermarkIcon.getLandscapeMargin();
                if (landscapeMargin != null) {
                    iIntValue = landscapeMargin.intValue();
                } else {
                    iIntValue = 0;
                }
                this.f2702m = iIntValue;
                Integer portraitMargin = vSWatermarkIcon.getPortraitMargin();
                if (portraitMargin != null) {
                    iIntValue2 = portraitMargin.intValue();
                } else {
                    iIntValue2 = 0;
                }
                this.n = iIntValue2;
                List<String> urls = iImageModel.getUrls();
                if (urls != null && !urls.isEmpty()) {
                    LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(iImageModel.getUrls().get(0));
                    lightenImageRequestBuilderLoad.placeholder(R.drawable.__res_0x7f0866bc);
                    lightenImageRequestBuilderLoad.into(this);
                    lightenImageRequestBuilderLoad.display(new DummyImageDisplayListener() { // from class: X.0a0m
                        @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                        public final void onFailed(Uri uri, View view, Throwable th) {
                        }

                        @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                        public final void onComplete(Uri uri, View view, ImageInfo imageInfo, Animatable animatable) {
                            if (imageInfo != null) {
                                VSWatermarkIcon vSWatermarkIcon2 = vSWatermarkIcon;
                                C922760a0l c922760a0l = this;
                                Integer iconWidth = vSWatermarkIcon2.getIconWidth();
                                if (iconWidth != null) {
                                    c922760a0l.i = iconWidth.intValue();
                                }
                                c922760a0l.g = imageInfo.getWidth();
                                int height = imageInfo.getHeight();
                                c922760a0l.h = height;
                                int i2 = c922760a0l.i;
                                int i3 = (height * i2) / c922760a0l.g;
                                float f = i2;
                                float f2 = c922760a0l.j;
                                c922760a0l.k = f * f2;
                                c922760a0l.l = i3 * f2;
                                if (c922760a0l.getLayoutParams() instanceof RelativeLayout.LayoutParams) {
                                    RelativeLayout.LayoutParams layoutParams3 = null;
                                    if (c922760a0l.d) {
                                        Integer num = c922760a0l.b;
                                        if (num != null && num.intValue() == 0) {
                                            RelativeLayout.LayoutParams layoutParams4 = c922760a0l.f;
                                            if (layoutParams4 == null) {
                                                Intrinsics.throwUninitializedPropertyAccessException("imageParams");
                                                layoutParams4 = null;
                                            }
                                            layoutParams4.width = (int) (ReportExperiment.MASK_REPORT * c922760a0l.j);
                                            RelativeLayout.LayoutParams layoutParams5 = c922760a0l.f;
                                            if (layoutParams5 == null) {
                                                Intrinsics.throwUninitializedPropertyAccessException("imageParams");
                                                layoutParams5 = null;
                                            }
                                            layoutParams5.height = (int) (((c922760a0l.h * ReportExperiment.MASK_REPORT) / c922760a0l.g) * c922760a0l.j);
                                            RelativeLayout.LayoutParams layoutParams6 = c922760a0l.f;
                                            if (layoutParams6 == null) {
                                                Intrinsics.throwUninitializedPropertyAccessException("imageParams");
                                                layoutParams6 = null;
                                            }
                                            layoutParams6.addRule(11);
                                            RelativeLayout.LayoutParams layoutParams7 = c922760a0l.f;
                                            if (layoutParams7 == null) {
                                                Intrinsics.throwUninitializedPropertyAccessException("imageParams");
                                                layoutParams7 = null;
                                            }
                                            layoutParams7.addRule(10);
                                            RelativeLayout.LayoutParams layoutParams8 = c922760a0l.f;
                                            if (layoutParams8 == null) {
                                                Intrinsics.throwUninitializedPropertyAccessException("imageParams");
                                                layoutParams8 = null;
                                            }
                                            layoutParams8.rightMargin = (int) (120 * c922760a0l.j);
                                            RelativeLayout.LayoutParams layoutParams9 = c922760a0l.f;
                                            if (layoutParams9 == null) {
                                                Intrinsics.throwUninitializedPropertyAccessException("imageParams");
                                                layoutParams9 = null;
                                            }
                                            layoutParams9.topMargin = (int) (230 * c922760a0l.j);
                                            RelativeLayout.LayoutParams layoutParams10 = c922760a0l.f;
                                            if (layoutParams10 == null) {
                                                Intrinsics.throwUninitializedPropertyAccessException("imageParams");
                                            } else {
                                                layoutParams3 = layoutParams10;
                                            }
                                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c922760a0l, layoutParams3);
                                            return;
                                        }
                                        Integer num2 = c922760a0l.b;
                                        if (num2 == null) {
                                            return;
                                        }
                                        int iIntValue3 = num2.intValue();
                                        int i4 = (int) c922760a0l.k;
                                        int i5 = (int) c922760a0l.l;
                                        float f3 = c922760a0l.f2702m;
                                        float f4 = c922760a0l.j;
                                        c922760a0l.LJIIL(i4, i5, iIntValue3, (int) (f3 * f4), (int) (c922760a0l.n * f4));
                                        return;
                                    }
                                    Integer num3 = c922760a0l.b;
                                    if (num3 != null && num3.intValue() == 0) {
                                        RelativeLayout.LayoutParams layoutParams11 = c922760a0l.f;
                                        if (layoutParams11 == null) {
                                            Intrinsics.throwUninitializedPropertyAccessException("imageParams");
                                            layoutParams11 = null;
                                        }
                                        layoutParams11.width = (int) (352 * c922760a0l.j);
                                        RelativeLayout.LayoutParams layoutParams12 = c922760a0l.f;
                                        if (layoutParams12 == null) {
                                            Intrinsics.throwUninitializedPropertyAccessException("imageParams");
                                            layoutParams12 = null;
                                        }
                                        layoutParams12.height = (int) (((c922760a0l.h * 352) / c922760a0l.g) * c922760a0l.j);
                                        RelativeLayout.LayoutParams layoutParams13 = c922760a0l.f;
                                        if (layoutParams13 == null) {
                                            Intrinsics.throwUninitializedPropertyAccessException("imageParams");
                                            layoutParams13 = null;
                                        }
                                        layoutParams13.addRule(11);
                                        RelativeLayout.LayoutParams layoutParams14 = c922760a0l.f;
                                        if (layoutParams14 == null) {
                                            Intrinsics.throwUninitializedPropertyAccessException("imageParams");
                                            layoutParams14 = null;
                                        }
                                        layoutParams14.addRule(10);
                                        RelativeLayout.LayoutParams layoutParams15 = c922760a0l.f;
                                        if (layoutParams15 == null) {
                                            Intrinsics.throwUninitializedPropertyAccessException("imageParams");
                                            layoutParams15 = null;
                                        }
                                        layoutParams15.rightMargin = (int) (84 * c922760a0l.j);
                                        RelativeLayout.LayoutParams layoutParams16 = c922760a0l.f;
                                        if (layoutParams16 == null) {
                                            Intrinsics.throwUninitializedPropertyAccessException("imageParams");
                                            layoutParams16 = null;
                                        }
                                        layoutParams16.topMargin = (int) (92 * c922760a0l.j);
                                        RelativeLayout.LayoutParams layoutParams17 = c922760a0l.f;
                                        if (layoutParams17 == null) {
                                            Intrinsics.throwUninitializedPropertyAccessException("imageParams");
                                        } else {
                                            layoutParams3 = layoutParams17;
                                        }
                                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c922760a0l, layoutParams3);
                                        return;
                                    }
                                    Integer num4 = c922760a0l.b;
                                    if (num4 == null) {
                                        return;
                                    }
                                    int iIntValue4 = num4.intValue();
                                    int i6 = (int) c922760a0l.k;
                                    int i7 = (int) c922760a0l.l;
                                    float f5 = c922760a0l.f2702m;
                                    float f6 = c922760a0l.j;
                                    c922760a0l.LJIIL(i6, i7, iIntValue4, (int) (f5 * f6), (int) (c922760a0l.n * f6));
                                }
                            }
                        }
                    });
                }
            }
        }
    }

    public final void LJIILIIL(int i, int i2, boolean z, boolean z2) {
        RelativeLayout.LayoutParams layoutParams = null;
        if (z) {
            RelativeLayout.LayoutParams layoutParams2 = this.f;
            if (layoutParams2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("imageParams");
                layoutParams2 = null;
            }
            layoutParams2.addRule(11);
            RelativeLayout.LayoutParams layoutParams3 = this.f;
            if (layoutParams3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("imageParams");
                layoutParams3 = null;
            }
            layoutParams3.rightMargin = i;
        } else {
            RelativeLayout.LayoutParams layoutParams4 = this.f;
            if (layoutParams4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("imageParams");
                layoutParams4 = null;
            }
            layoutParams4.addRule(9);
            RelativeLayout.LayoutParams layoutParams5 = this.f;
            if (layoutParams5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("imageParams");
                layoutParams5 = null;
            }
            layoutParams5.leftMargin = i;
        }
        if (z2) {
            RelativeLayout.LayoutParams layoutParams6 = this.f;
            if (layoutParams6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("imageParams");
                layoutParams6 = null;
            }
            layoutParams6.addRule(10);
            RelativeLayout.LayoutParams layoutParams7 = this.f;
            if (layoutParams7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("imageParams");
            } else {
                layoutParams = layoutParams7;
            }
            layoutParams.topMargin = i2;
            return;
        }
        RelativeLayout.LayoutParams layoutParams8 = this.f;
        if (layoutParams8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("imageParams");
            layoutParams8 = null;
        }
        layoutParams8.addRule(12);
        RelativeLayout.LayoutParams layoutParams9 = this.f;
        if (layoutParams9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("imageParams");
        } else {
            layoutParams = layoutParams9;
        }
        layoutParams.bottomMargin = i2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C922760a0l(Context context, VSWatermark vsWatermark, boolean z, int i, boolean z2) {
        Integer numValueOf;
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(vsWatermark, "vsWatermark");
        this.a = z2;
        Long l = vsWatermark.position;
        if (l != null) {
            numValueOf = Integer.valueOf((int) l.longValue());
        } else {
            numValueOf = null;
        }
        this.b = numValueOf;
        this.c = vsWatermark.vsWatermarkIcon;
        this.d = z;
        this.e = i;
    }

    public final void LJIIL(int i, int i2, int i3, int i4, int i5) {
        RelativeLayout.LayoutParams layoutParams = this.f;
        RelativeLayout.LayoutParams layoutParams2 = null;
        if (layoutParams == null) {
            Intrinsics.throwUninitializedPropertyAccessException("imageParams");
            layoutParams = null;
        }
        layoutParams.width = i;
        RelativeLayout.LayoutParams layoutParams3 = this.f;
        if (layoutParams3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("imageParams");
            layoutParams3 = null;
        }
        layoutParams3.height = i2;
        if (i3 != 1) {
            if (i3 != 2) {
                if (i3 != 3) {
                    if (i3 == 4) {
                        LJIILIIL(i4, i5, true, false);
                    }
                } else {
                    LJIILIIL(i4, i5, false, false);
                }
            } else {
                LJIILIIL(i4, i5, true, true);
            }
        } else {
            LJIILIIL(i4, i5, false, true);
        }
        RelativeLayout.LayoutParams layoutParams4 = this.f;
        if (layoutParams4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("imageParams");
        } else {
            layoutParams2 = layoutParams4;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this, layoutParams2);
    }
}
