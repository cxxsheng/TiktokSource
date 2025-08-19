package X;

import android.graphics.Bitmap;
import android.graphics.drawable.Animatable;
import android.view.View;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.facebook.common.references.CloseableReference;
import com.facebook.drawee.controller.BaseControllerListener;
import com.facebook.drawee.view.SimpleDraweeView;
import com.facebook.imagepipeline.bitmaps.PlatformBitmapFactory;
import com.facebook.imagepipeline.image.ImageInfo;
import com.facebook.imagepipeline.request.BasePostprocessor;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MpO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C584470MpO {
    public View LIZ;
    public SimpleDraweeView LIZIZ;
    public final String LIZJ;
    public final C0N36 LIZLLL;
    public final C1776540wDp LJ;

    /* JADX WARN: Type inference failed for: r0v1, types: [X.0N36] */
    /* JADX WARN: Type inference failed for: r0v2, types: [X.0wDp] */
    public C584470MpO(View view, SimpleDraweeView simpleDraweeView, String pageName) {
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        this.LIZ = view;
        this.LIZIZ = simpleDraweeView;
        this.LIZJ = pageName;
        this.LIZLLL = new BaseControllerListener<ImageInfo>() { // from class: X.0N36
            @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
            public final void onFinalImageSet(String str, Object obj, Animatable animatable) {
                ImageInfo imageInfo = (ImageInfo) obj;
                SimpleDraweeView simpleDraweeView2 = this.LIZ.LIZIZ;
                if (simpleDraweeView2 != null && imageInfo != null && imageInfo.getHeight() > 0) {
                    simpleDraweeView2.setAspectRatio(imageInfo.getWidth() / imageInfo.getHeight());
                }
            }
        };
        this.LJ = new BasePostprocessor() { // from class: X.0wDp
            @Override // com.facebook.imagepipeline.request.BasePostprocessor, com.facebook.imagepipeline.request.Postprocessor
            public final CloseableReference<Bitmap> process(Bitmap sourceBitmap, PlatformBitmapFactory bitmapFactory) throws Throwable {
                CloseableReference<Bitmap> closeableReferenceCreateBitmap;
                int screenWidth;
                float statusBarHeight;
                float fDip2Px;
                float statusBarHeight2;
                Intrinsics.checkNotNullParameter(sourceBitmap, "sourceBitmap");
                Intrinsics.checkNotNullParameter(bitmapFactory, "bitmapFactory");
                CloseableReference<Bitmap> closeableReference = null;
                try {
                    View view2 = this.LIZ.LIZ;
                    if (view2 == null) {
                        CloseableReference.closeSafely((CloseableReference<?>) null);
                        return null;
                    }
                    if (view2.getWidth() > 0) {
                        screenWidth = view2.getWidth();
                    } else {
                        screenWidth = UIUtils.getScreenWidth(view2.getContext());
                    }
                    try {
                        if (!Intrinsics.areEqual(this.LIZ.LIZJ, "popup_mall_homepage")) {
                            if (view2.getHeight() > 0) {
                                statusBarHeight = view2.getY();
                                fDip2Px = view2.getHeight();
                            } else {
                                statusBarHeight = view2.getY();
                                fDip2Px = UIUtils.dip2Px(view2.getContext(), 42.0f);
                            }
                        } else {
                            if (view2.getHeight() > 0) {
                                statusBarHeight2 = UIUtils.getStatusBarHeight(view2.getContext()) + view2.getHeight();
                                closeableReferenceCreateBitmap = bitmapFactory.createBitmap(sourceBitmap, 0, 0, sourceBitmap.getWidth(), (int) Math.ceil(sourceBitmap.getHeight() * (statusBarHeight2 / ((screenWidth * sourceBitmap.getHeight()) / sourceBitmap.getWidth()))));
                                CloseableReference<Bitmap> closeableReferenceCloneOrNull = CloseableReference.cloneOrNull(closeableReferenceCreateBitmap);
                                CloseableReference.closeSafely(closeableReferenceCreateBitmap);
                                return closeableReferenceCloneOrNull;
                            }
                            statusBarHeight = UIUtils.getStatusBarHeight(view2.getContext());
                            fDip2Px = UIUtils.dip2Px(view2.getContext(), 42.0f);
                        }
                        CloseableReference<Bitmap> closeableReferenceCloneOrNull2 = CloseableReference.cloneOrNull(closeableReferenceCreateBitmap);
                        CloseableReference.closeSafely(closeableReferenceCreateBitmap);
                        return closeableReferenceCloneOrNull2;
                    } catch (Exception e) {
                        e = e;
                        try {
                            CatcherTrace.reportThrowable(e, "c.b.a.sh.ma.bac2.ShortBgBitmapProcessor$postprocessor$1", "pr", "java/lang/Exception", ProfileManager.VERSION);
                            EnsureManager.ensureNotReachHere(e, "ECMall ShortBgPostprocessor");
                            CloseableReference.closeSafely(closeableReferenceCreateBitmap);
                            return null;
                        } catch (Throwable th) {
                            th = th;
                            closeableReference = closeableReferenceCreateBitmap;
                            CloseableReference.closeSafely(closeableReference);
                            throw th;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        closeableReference = closeableReferenceCreateBitmap;
                        CloseableReference.closeSafely(closeableReference);
                        throw th;
                    }
                    statusBarHeight2 = statusBarHeight + fDip2Px;
                    closeableReferenceCreateBitmap = bitmapFactory.createBitmap(sourceBitmap, 0, 0, sourceBitmap.getWidth(), (int) Math.ceil(sourceBitmap.getHeight() * (statusBarHeight2 / ((screenWidth * sourceBitmap.getHeight()) / sourceBitmap.getWidth()))));
                } catch (Exception e2) {
                    e = e2;
                    closeableReferenceCreateBitmap = null;
                } catch (Throwable th3) {
                    th = th3;
                }
            }
        };
    }
}
