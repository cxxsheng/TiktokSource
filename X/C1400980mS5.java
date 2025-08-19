package X;

import android.graphics.Bitmap;
import android.net.Uri;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scene.Scene;
import com.facebook.cache.common.CacheKey;
import com.facebook.cache.common.SimpleCacheKey;
import com.facebook.common.references.CloseableReference;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.drawee.backends.pipeline.PipelineDraweeControllerBuilder;
import com.facebook.drawee.controller.AbstractDraweeController;
import com.facebook.drawee.drawable.ScalingUtils;
import com.facebook.drawee.interfaces.DraweeController;
import com.facebook.imagepipeline.bitmaps.PlatformBitmapFactory;
import com.facebook.imagepipeline.listener.BaseRequestListener;
import com.facebook.imagepipeline.request.BasePostprocessor;
import com.facebook.imagepipeline.request.ImageRequest;
import com.facebook.imagepipeline.request.ImageRequestBuilder;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* renamed from: X.0mS5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1400980mS5 {
    public static final /* synthetic */ int LIZ = 0;

    public static int LIZ(C963800b4x c963800b4x) {
        if (Intrinsics.areEqual(c963800b4x.LIZIZ, Boolean.TRUE)) {
            Integer num = c963800b4x.LIZ;
            if (num != null && num.intValue() == 0) {
                return 1;
            }
            return 2;
        }
        Integer num2 = c963800b4x.LIZ;
        if (num2 != null && num2.intValue() == 0) {
            return 3;
        }
        return 4;
    }

    public static String LIZIZ(String str) {
        if (str == null) {
            return "close_friends_moment";
        }
        int iHashCode = str.hashCode();
        if (iHashCode != -815220034) {
            if (iHashCode != 670288772) {
                if (iHashCode != 1883293678 || !str.equals("_scene_homepage_hot")) {
                    return "close_friends_moment";
                }
                return "homepage_hot";
            }
            if (!str.equals("_scene_homepage_familiar")) {
                return "close_friends_moment";
            }
            return "homepage_familiar";
        }
        str.equals("_moment_feed");
        return "close_friends_moment";
    }

    public static void LJ(long j, Uri uri, boolean z, int i, boolean z2, String str, Throwable th, String str2, String str3, InterfaceC1400690mRc interfaceC1400690mRc) {
        Object obj;
        String message;
        String strLIZ;
        String str4 = str3;
        String str5 = str2;
        String str6 = str;
        long j2 = 1000000;
        long jNanoTime = (System.nanoTime() - j) / j2;
        Pair[] pairArr = new Pair[12];
        String str7 = "0";
        if (th == null) {
            obj = "0";
        } else {
            obj = ProfileManager.VERSION;
        }
        pairArr[0] = TuplesKt.to("status", obj);
        pairArr[1] = TuplesKt.to("is_cached", String.valueOf(z));
        String str8 = "";
        if (str6 == null) {
            str6 = "";
        }
        pairArr[2] = TuplesKt.to(Scene.SCENE_SERVICE, str6);
        pairArr[3] = TuplesKt.to("params_moment_index", String.valueOf(i));
        if (th == null || (message = th.getMessage()) == null) {
            message = "";
        }
        pairArr[4] = TuplesKt.to("error", message);
        if (z2) {
            str7 = ProfileManager.VERSION;
        }
        pairArr[5] = TuplesKt.to("is_mask", str7);
        pairArr[6] = TuplesKt.to("url", String.valueOf(uri));
        pairArr[7] = TuplesKt.to("duration", String.valueOf(jNanoTime));
        if (str5 == null) {
            str5 = "";
        }
        pairArr[8] = TuplesKt.to("enter_from", str5);
        if (str4 == null) {
            str4 = "";
        }
        pairArr[9] = TuplesKt.to("dual_image_type", str4);
        pairArr[10] = TuplesKt.to("start_time", String.valueOf(j / j2));
        if (interfaceC1400690mRc != null && (strLIZ = C1402540mUb.LIZ(interfaceC1400690mRc)) != null) {
            str8 = strLIZ;
        }
        pairArr[11] = TuplesKt.to("content_type", str8);
        C1400850mRs.LIZ("close_friends_image_load", MapsKt__MapsKt.mapOf(pairArr));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LIZJ(SmartImageView smartImageView, Uri uri, Uri uri2, int i, final boolean z, String str, final String str2, final String str3, Function2 function2, Function1 function1, final Pair pair, Boolean bool, Function0 function0) {
        final String string;
        final String string2;
        T tLIZ;
        Uri uriLIZ = uri;
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = uri2;
        if (pair != null) {
            if (uriLIZ != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(((Number) pair.getFirst()).intValue());
                sb.append('_');
                sb.append(((Number) pair.getSecond()).intValue());
                uriLIZ = C5793027o.LIZ(uriLIZ, StringBuilderCache.release(sb));
            } else {
                uriLIZ = null;
            }
            if (uri2 != 0) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(((Number) pair.getFirst()).intValue());
                sb2.append('_');
                sb2.append(((Number) pair.getSecond()).intValue());
                tLIZ = C5793027o.LIZ(uri2, StringBuilderCache.release(sb2));
            } else {
                tLIZ = 0;
            }
            objectRef.element = tLIZ;
        }
        PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
        if (uriLIZ != null) {
            ImageRequestBuilder imageRequestBuilderNewBuilderWithSource = ImageRequestBuilder.newBuilderWithSource(uriLIZ);
            final String str4 = "low";
            final String string3 = uriLIZ.toString();
            Intrinsics.checkNotNullExpressionValue(string3, "toString(...)");
            imageRequestBuilderNewBuilderWithSource.setRequestListener(new BaseRequestListener(str4, string3, z, str2, str3) { // from class: X.0mSH
                public final String LIZ;
                public final String LIZIZ;
                public final boolean LIZJ;
                public final String LIZLLL;
                public final String LJ;
                public long LJFF;
                public boolean LJI;

                @Override // com.facebook.imagepipeline.listener.BaseRequestListener, com.facebook.imagepipeline.listener.RequestListener
                public final void onRequestSuccess(ImageRequest imageRequest, String str5, boolean z2) {
                    super.onRequestSuccess(imageRequest, str5, z2);
                    LIZIZ("success", this.LJI, this.LJ, this.LIZLLL, Long.valueOf((System.nanoTime() - this.LJFF) / 1000000), null);
                }

                @Override // com.facebook.imagepipeline.listener.BaseRequestListener, com.facebook.imagepipeline.listener.RequestListener
                public final void onRequestStart(ImageRequest imageRequest, Object obj, String str5, boolean z2) {
                    super.onRequestStart(imageRequest, obj, str5, z2);
                    this.LJFF = System.nanoTime();
                    boolean zIsInBitmapMemoryCache = Fresco.getImagePipeline().isInBitmapMemoryCache(imageRequest);
                    this.LJI = zIsInBitmapMemoryCache;
                    LIZIZ("start", zIsInBitmapMemoryCache, this.LJ, this.LIZLLL, null, null);
                }

                @Override // com.facebook.imagepipeline.listener.BaseRequestListener, com.facebook.imagepipeline.listener.RequestListener
                public final void onRequestFailure(ImageRequest imageRequest, String str5, Throwable th, boolean z2) {
                    super.onRequestFailure(imageRequest, str5, th, z2);
                    LIZIZ("fail", this.LJI, this.LJ, this.LIZLLL, Long.valueOf((System.nanoTime() - this.LJFF) / 1000000), th);
                }

                {
                    Intrinsics.checkNotNullParameter(str4, "imageQuality");
                    Intrinsics.checkNotNullParameter(string3, "url");
                    this.LIZ = str4;
                    this.LIZIZ = string3;
                    this.LIZJ = z;
                    this.LIZLLL = str2;
                    this.LJ = str3;
                }

                public final void LIZIZ(String str5, boolean z2, String str6, String str7, Long l, Throwable th) {
                    String message;
                    String str8;
                    Pair[] pairArr = new Pair[8];
                    if (str7 == null) {
                        str7 = "";
                    }
                    pairArr[0] = TuplesKt.to("enter_from", str7);
                    pairArr[1] = TuplesKt.to("is_cache", String.valueOf(z2));
                    pairArr[2] = TuplesKt.to("load_stage", str5);
                    pairArr[3] = TuplesKt.to("url", this.LIZIZ);
                    if (th == null || (message = th.getMessage()) == null) {
                        message = "";
                    }
                    pairArr[4] = TuplesKt.to("error", message);
                    if (this.LIZJ) {
                        str8 = ProfileManager.VERSION;
                    } else {
                        str8 = "0";
                    }
                    pairArr[5] = TuplesKt.to("is_mask", str8);
                    pairArr[6] = TuplesKt.to("image_quality", this.LIZ);
                    if (str6 == null) {
                        str6 = "";
                    }
                    pairArr[7] = TuplesKt.to("dual_image_type", str6);
                    Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
                    if (l != null) {
                        mapMutableMapOf.put("duration", String.valueOf(l.longValue()));
                        mapMutableMapOf.put("start_time", String.valueOf(this.LJFF / 1000000));
                    }
                    C1400850mRs.LIZ("dual_camera_image_load", mapMutableMapOf);
                }
            });
            final String string4 = uriLIZ.toString();
            if (pair != null) {
                final boolean zAreEqual = Intrinsics.areEqual(bool, Boolean.TRUE);
                imageRequestBuilderNewBuilderWithSource.setPostprocessor(new BasePostprocessor(string4, pair, zAreEqual) { // from class: X.0wED
                    public final String LIZ;
                    public final Pair<Integer, Integer> LIZIZ;
                    public final boolean LIZJ;

                    @Override // com.facebook.imagepipeline.request.BasePostprocessor, com.facebook.imagepipeline.request.Postprocessor
                    public final String getName() {
                        return "MomentImgPostProcessor";
                    }

                    @Override // com.facebook.imagepipeline.request.BasePostprocessor, com.facebook.imagepipeline.request.Postprocessor
                    public final CacheKey getPostprocessorCacheKey() {
                        String str5 = this.LIZ;
                        if (str5 == null) {
                            str5 = "";
                        }
                        return new SimpleCacheKey(str5);
                    }

                    /* JADX WARN: Code restructure failed: missing block: B:31:0x0142, code lost:
                    
                        if (r11 == null) goto L35;
                     */
                    @Override // com.facebook.imagepipeline.request.BasePostprocessor, com.facebook.imagepipeline.request.Postprocessor
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final com.facebook.common.references.CloseableReference<android.graphics.Bitmap> process(android.graphics.Bitmap r14, com.facebook.imagepipeline.bitmaps.PlatformBitmapFactory r15) {
                        /*
                            Method dump skipped, instructions count: 384
                            To view this dump add '--comments-level debug' option
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.C1776780wED.process(android.graphics.Bitmap, com.facebook.imagepipeline.bitmaps.PlatformBitmapFactory):com.facebook.common.references.CloseableReference");
                    }

                    {
                        Intrinsics.checkNotNullParameter(pair, "ratio");
                        this.LIZ = string4;
                        this.LIZIZ = pair;
                        this.LIZJ = zAreEqual;
                    }
                });
            }
            pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setLowResImageRequest(imageRequestBuilderNewBuilderWithSource.build());
        }
        ImageRequestBuilder imageRequestBuilderNewBuilderWithSource2 = ImageRequestBuilder.newBuilderWithSource((Uri) objectRef.element);
        final String str5 = "high";
        Uri uri3 = (Uri) objectRef.element;
        if (uri3 == null || (string = uri3.toString()) == null) {
            string = "";
        }
        imageRequestBuilderNewBuilderWithSource2.setRequestListener(new BaseRequestListener(str5, string, z, str2, str3) { // from class: X.0mSH
            public final String LIZ;
            public final String LIZIZ;
            public final boolean LIZJ;
            public final String LIZLLL;
            public final String LJ;
            public long LJFF;
            public boolean LJI;

            @Override // com.facebook.imagepipeline.listener.BaseRequestListener, com.facebook.imagepipeline.listener.RequestListener
            public final void onRequestSuccess(ImageRequest imageRequest, String str52, boolean z2) {
                super.onRequestSuccess(imageRequest, str52, z2);
                LIZIZ("success", this.LJI, this.LJ, this.LIZLLL, Long.valueOf((System.nanoTime() - this.LJFF) / 1000000), null);
            }

            @Override // com.facebook.imagepipeline.listener.BaseRequestListener, com.facebook.imagepipeline.listener.RequestListener
            public final void onRequestStart(ImageRequest imageRequest, Object obj, String str52, boolean z2) {
                super.onRequestStart(imageRequest, obj, str52, z2);
                this.LJFF = System.nanoTime();
                boolean zIsInBitmapMemoryCache = Fresco.getImagePipeline().isInBitmapMemoryCache(imageRequest);
                this.LJI = zIsInBitmapMemoryCache;
                LIZIZ("start", zIsInBitmapMemoryCache, this.LJ, this.LIZLLL, null, null);
            }

            @Override // com.facebook.imagepipeline.listener.BaseRequestListener, com.facebook.imagepipeline.listener.RequestListener
            public final void onRequestFailure(ImageRequest imageRequest, String str52, Throwable th, boolean z2) {
                super.onRequestFailure(imageRequest, str52, th, z2);
                LIZIZ("fail", this.LJI, this.LJ, this.LIZLLL, Long.valueOf((System.nanoTime() - this.LJFF) / 1000000), th);
            }

            {
                Intrinsics.checkNotNullParameter(str5, "imageQuality");
                Intrinsics.checkNotNullParameter(string, "url");
                this.LIZ = str5;
                this.LIZIZ = string;
                this.LIZJ = z;
                this.LIZLLL = str2;
                this.LJ = str3;
            }

            public final void LIZIZ(String str52, boolean z2, String str6, String str7, Long l, Throwable th) {
                String message;
                String str8;
                Pair[] pairArr = new Pair[8];
                if (str7 == null) {
                    str7 = "";
                }
                pairArr[0] = TuplesKt.to("enter_from", str7);
                pairArr[1] = TuplesKt.to("is_cache", String.valueOf(z2));
                pairArr[2] = TuplesKt.to("load_stage", str52);
                pairArr[3] = TuplesKt.to("url", this.LIZIZ);
                if (th == null || (message = th.getMessage()) == null) {
                    message = "";
                }
                pairArr[4] = TuplesKt.to("error", message);
                if (this.LIZJ) {
                    str8 = ProfileManager.VERSION;
                } else {
                    str8 = "0";
                }
                pairArr[5] = TuplesKt.to("is_mask", str8);
                pairArr[6] = TuplesKt.to("image_quality", this.LIZ);
                if (str6 == null) {
                    str6 = "";
                }
                pairArr[7] = TuplesKt.to("dual_image_type", str6);
                Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
                if (l != null) {
                    mapMutableMapOf.put("duration", String.valueOf(l.longValue()));
                    mapMutableMapOf.put("start_time", String.valueOf(this.LJFF / 1000000));
                }
                C1400850mRs.LIZ("dual_camera_image_load", mapMutableMapOf);
            }
        });
        Uri uri4 = (Uri) objectRef.element;
        if (uri4 != null) {
            string2 = uri4.toString();
        } else {
            string2 = null;
        }
        if (pair != null) {
            final boolean zAreEqual2 = Intrinsics.areEqual(bool, Boolean.TRUE);
            imageRequestBuilderNewBuilderWithSource2.setPostprocessor(new BasePostprocessor(string2, pair, zAreEqual2) { // from class: X.0wED
                public final String LIZ;
                public final Pair<Integer, Integer> LIZIZ;
                public final boolean LIZJ;

                @Override // com.facebook.imagepipeline.request.BasePostprocessor, com.facebook.imagepipeline.request.Postprocessor
                public final String getName() {
                    return "MomentImgPostProcessor";
                }

                @Override // com.facebook.imagepipeline.request.BasePostprocessor, com.facebook.imagepipeline.request.Postprocessor
                public final CacheKey getPostprocessorCacheKey() {
                    String str52 = this.LIZ;
                    if (str52 == null) {
                        str52 = "";
                    }
                    return new SimpleCacheKey(str52);
                }

                @Override // com.facebook.imagepipeline.request.BasePostprocessor, com.facebook.imagepipeline.request.Postprocessor
                public final CloseableReference<Bitmap> process(Bitmap v, PlatformBitmapFactory v2) {
                    /*
                        Method dump skipped, instructions count: 384
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C1776780wED.process(android.graphics.Bitmap, com.facebook.imagepipeline.bitmaps.PlatformBitmapFactory):com.facebook.common.references.CloseableReference");
                }

                {
                    Intrinsics.checkNotNullParameter(pair, "ratio");
                    this.LIZ = string2;
                    this.LIZIZ = pair;
                    this.LIZJ = zAreEqual2;
                }
            });
        }
        pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setImageRequest(imageRequestBuilderNewBuilderWithSource2.build());
        pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setOldController((DraweeController) null);
        pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setControllerListener(new C1401000mS7(smartImageView, objectRef, i, z, str, str2, str3, function0, function2, function1));
        AbstractDraweeController abstractDraweeControllerBuild = pipelineDraweeControllerBuilderNewDraweeControllerBuilder.build();
        if (smartImageView != null) {
            smartImageView.getHierarchy().setActualImageScaleType(ScalingUtils.ScaleType.CENTER_CROP);
            smartImageView.setController(abstractDraweeControllerBuild);
        }
    }
}
