package X;

import Y.ACallableS404S0100000_17;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.RectF;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.BitmapUtils;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.listener.ImageLoadListener;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.images.ImageEditBean;
import com.ss.android.ugc.aweme.images.performance.ImagesProcessMonitor;
import com.ss.android.ugc.tools.utils.FileAdapterUtils;
import defpackage.v2;
import java.io.File;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SCb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C721580SCb extends FrameLayout {
    public static float k = C706770RhA.LJIIIZ(C2268221DjV.LIZIZ());
    public static float l = (C706770RhA.LJI(C2268221DjV.LIZIZ()) - C706770RhA.LJFF(C2268221DjV.LIZIZ())) - C427150GiE.LIZ(55.0d);
    public View a;
    public ImageEditBean b;
    public ImageView c;
    public boolean d;
    public C0SCV e;
    public Bitmap f;
    public boolean g;
    public int h;
    public int i;
    public RectF j;

    public final ImageEditBean getData() {
        return this.b;
    }

    public final C0SCV getImageLoadSuccessListener() {
        return this.e;
    }

    public final int getImageRenderHeight() {
        return this.i;
    }

    public final int getImageRenderWidth() {
        return this.h;
    }

    public final ImageView getImg() {
        return this.c;
    }

    public final Bitmap getLastBmp() {
        return this.f;
    }

    public final View getMRootView() {
        return this.a;
    }

    public final RectF getRenderRect() {
        return this.j;
    }

    public final void LIZ() {
        Bitmap bitmap = this.f;
        if (bitmap != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("recycleLastBmp:");
            sb.append(bitmap.isRecycled());
            StringBuilderCache.release(sb);
        }
        Bitmap bitmap2 = this.f;
        if (bitmap2 != null) {
            bitmap2.recycle();
        }
        this.f = null;
    }

    public final void LIZIZ() {
        final String editPath;
        Task.callInBackground(new ACallableS404S0100000_17(this, 22));
        ImageEditBean imageEditBean = this.b;
        if (imageEditBean != null) {
            ImageView imageView = this.c;
            if (imageView != null) {
                imageView.setScaleType(ImageView.ScaleType.MATRIX);
            }
            if (imageEditBean.getPreviewInfo().getTempBmp() != null) {
                ImageView imageView2 = this.c;
                if (imageView2 != null) {
                    imageView2.setImageBitmap(imageEditBean.getPreviewInfo().getTempBmp());
                    Matrix matrix = new Matrix();
                    Bitmap tempBmp = imageEditBean.getPreviewInfo().getTempBmp();
                    Intrinsics.checkNotNull(tempBmp);
                    LIZJ(matrix, tempBmp, l, k, 0.0f);
                    imageView2.setImageMatrix(matrix);
                }
                LIZ();
                return;
            }
            if (!TextUtils.isEmpty(imageEditBean.getPreviewInfo().getPreviewPath())) {
                editPath = imageEditBean.getPreviewInfo().getPreviewPath();
            } else {
                editPath = imageEditBean.getEditPath();
            }
            final long jCurrentTimeMillis = System.currentTimeMillis();
            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(new File(editPath));
            lightenImageRequestBuilderLoad.LJJJ = true;
            lightenImageRequestBuilderLoad.LJFF = false;
            lightenImageRequestBuilderLoad.LJJJJIZL = true;
            lightenImageRequestBuilderLoad.loadBitmap(new ImageLoadListener() { // from class: X.0SCc
                @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                public final void onCanceled() {
                }

                @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                public final void onProgress(float f) {
                }

                @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                public final void onFailed(Throwable th) {
                    ImagesProcessMonitor.LIZLLL(FileAdapterUtils.LJIILIIL(editPath, false), false);
                }

                @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                public final void onCompleted(Bitmap bitmap) {
                    Bitmap bitmapRotateBitmap;
                    Integer numValueOf;
                    C1275970jCS.LIZ(bitmap);
                    C721580SCb c721580SCb = this.a;
                    if (c721580SCb.g) {
                        if (bitmap != null) {
                            bitmap.recycle();
                            return;
                        }
                        return;
                    }
                    ImageView img = c721580SCb.getImg();
                    Integer numValueOf2 = null;
                    if (img != null) {
                        String str = editPath;
                        C721580SCb c721580SCb2 = this.a;
                        int pictureDegree = BitmapUtils.readPictureDegree(str);
                        if (pictureDegree != 0) {
                            bitmapRotateBitmap = BitmapUtils.rotateBitmap(bitmap, pictureDegree);
                            if (!Intrinsics.areEqual(bitmapRotateBitmap, bitmap) && bitmap != null) {
                                bitmap.recycle();
                            }
                        } else {
                            bitmapRotateBitmap = bitmap;
                        }
                        img.setImageBitmap(bitmapRotateBitmap);
                        Matrix matrix2 = new Matrix();
                        Intrinsics.checkNotNull(bitmap);
                        c721580SCb2.LIZJ(matrix2, bitmap, C721580SCb.l, C721580SCb.k, pictureDegree);
                        img.setImageMatrix(matrix2);
                        ImagesProcessMonitor.LIZLLL(FileAdapterUtils.LJIILIIL(str, false), true);
                    } else {
                        bitmapRotateBitmap = null;
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onCompleted:");
                    sb.append(editPath);
                    sb.append(": ");
                    sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
                    sb.append(':');
                    if (bitmap != null) {
                        numValueOf = Integer.valueOf(bitmap.getWidth());
                    } else {
                        numValueOf = null;
                    }
                    sb.append(numValueOf);
                    sb.append("* ");
                    if (bitmap != null) {
                        numValueOf2 = Integer.valueOf(bitmap.getHeight());
                    }
                    sb.append(numValueOf2);
                    sb.append(' ');
                    StringBuilderCache.release(sb);
                    this.a.LIZ();
                    this.a.setLastBmp(bitmapRotateBitmap);
                }
            });
        }
    }

    public final void setImageLoadSuccessListener(C0SCV c0scv) {
        this.e = c0scv;
    }

    public final void setImageRenderHeight(int i) {
        this.i = i;
    }

    public final void setImageRenderWidth(int i) {
        this.h = i;
    }

    public final void setImg(ImageView imageView) {
        this.c = imageView;
    }

    public final void setLastBmp(Bitmap bitmap) {
        this.f = bitmap;
    }

    public final void setRelease(boolean z) {
        this.g = z;
    }

    public final void setData(ImageEditBean imageEditBean) {
        this.b = imageEditBean;
        LIZIZ();
    }

    public final void setMRootView(View view) {
        Intrinsics.checkNotNullParameter(view, "<set-?>");
        this.a = view;
    }

    public final void setRenderRect(RectF rectF) {
        Intrinsics.checkNotNullParameter(rectF, "<set-?>");
        this.j = rectF;
    }

    public final void setPreview(boolean z) {
        int i;
        this.d = z;
        ImageView imageView = this.c;
        if (imageView != null) {
            if (z) {
                i = 0;
            } else {
                i = 4;
            }
            imageView.setVisibility(i);
        }
    }

    @Override // android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pri2.ui.PreviewItemView", "com_ss_android_ugc_aweme_privewedit_ui_PreviewItemView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C721580SCb(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.d = true;
        this.j = new RectF();
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d1df3, (ViewGroup) null);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        this.a = viewInflate;
        addView(viewInflate);
        ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id.liz);
        this.c = imageView;
        if (imageView != null) {
            imageView.setVisibility(this.d ? 0 : 4);
        }
    }

    public final void LIZJ(Matrix matrix, Bitmap bitmap, float f, float f2, float f3) {
        RectF rectF = new RectF(0.0f, 0.0f, bitmap.getWidth(), bitmap.getHeight());
        float width = f2 / bitmap.getWidth();
        float height = bitmap.getHeight() * width;
        if (f3 == 90.0f || f3 == 270.0f) {
            width = f2 / bitmap.getHeight();
            height = width * bitmap.getWidth();
        }
        matrix.postScale(width, width, 0.0f, 0.0f);
        this.j.set(0.0f, 0.0f, f2, height);
        float f4 = (f - height) / 2;
        this.j.offsetTo(0.0f, f4);
        matrix.postTranslate(0.0f, f4);
        C0SCV c0scv = this.e;
        if (c0scv != null) {
            c0scv.LIZ(this.j, rectF);
        }
    }
}
