package X;

import android.graphics.Bitmap;
import com.facebook.cache.common.CacheKey;
import com.facebook.cache.common.MultiCacheKey;
import com.facebook.common.references.CloseableReference;
import com.facebook.imagepipeline.bitmaps.PlatformBitmapFactory;
import com.facebook.imagepipeline.request.BasePostprocessor;
import com.facebook.imagepipeline.request.Postprocessor;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.0wE9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1776740wE9 {
    public static Postprocessor LIZ(final List postprocessors) {
        Intrinsics.checkNotNullParameter(postprocessors, "postprocessors");
        int size = postprocessors.size();
        if (size != 0) {
            if (size != 1) {
                return new BasePostprocessor(postprocessors) { // from class: X.0wE8
                    public static final /* synthetic */ int LIZIZ = 0;
                    public final List<Postprocessor> LIZ;

                    @Override // com.facebook.imagepipeline.request.BasePostprocessor, com.facebook.imagepipeline.request.Postprocessor
                    public final String getName() {
                        return "SRPostProcessor";
                    }

                    @Override // com.facebook.imagepipeline.request.BasePostprocessor, com.facebook.imagepipeline.request.Postprocessor
                    public final CacheKey getPostprocessorCacheKey() {
                        LinkedList linkedList = new LinkedList();
                        Iterator<Postprocessor> it = this.LIZ.iterator();
                        while (it.hasNext()) {
                            linkedList.push(it.next().getPostprocessorCacheKey());
                        }
                        return new MultiCacheKey(linkedList);
                    }

                    {
                        this.LIZ = new LinkedList(postprocessors);
                    }

                    @Override // com.facebook.imagepipeline.request.BasePostprocessor, com.facebook.imagepipeline.request.Postprocessor
                    public final CloseableReference<Bitmap> process(Bitmap sourceBitmap, PlatformBitmapFactory bitmapFactory) {
                        Bitmap bitmap;
                        Intrinsics.checkNotNullParameter(sourceBitmap, "sourceBitmap");
                        Intrinsics.checkNotNullParameter(bitmapFactory, "bitmapFactory");
                        CloseableReference<Bitmap> closeableReferenceProcess = null;
                        try {
                            CloseableReference closeableReferenceCloneOrNull = null;
                            for (Postprocessor postprocessor : this.LIZ) {
                                if (closeableReferenceCloneOrNull != null) {
                                    bitmap = (Bitmap) closeableReferenceCloneOrNull.get();
                                } else {
                                    bitmap = sourceBitmap;
                                }
                                closeableReferenceProcess = postprocessor.process(bitmap, bitmapFactory);
                                CloseableReference.closeSafely((CloseableReference<?>) closeableReferenceCloneOrNull);
                                closeableReferenceCloneOrNull = CloseableReference.cloneOrNull(closeableReferenceProcess);
                            }
                            return CloseableReference.cloneOrNull(closeableReferenceProcess);
                        } finally {
                            CloseableReference.closeSafely(closeableReferenceProcess);
                        }
                    }

                    @Override // com.facebook.imagepipeline.request.BasePostprocessor
                    public final CloseableReference<Bitmap> process(Bitmap bitmap, PlatformBitmapFactory platformBitmapFactory, Map<String, String> map) {
                        Bitmap bitmap2;
                        CloseableReference<Bitmap> closeableReferenceProcess = null;
                        try {
                            CloseableReference closeableReferenceCloneOrNull = null;
                            for (Postprocessor postprocessor : this.LIZ) {
                                if (closeableReferenceCloneOrNull != null) {
                                    bitmap2 = (Bitmap) closeableReferenceCloneOrNull.get();
                                } else {
                                    bitmap2 = bitmap;
                                }
                                if ((postprocessor instanceof BasePostprocessor) && StringsKt__StringsJVMKt.equals("SRPostProcessor", ((BasePostprocessor) postprocessor).getName(), true)) {
                                    closeableReferenceProcess = ((BasePostprocessor) postprocessor).process(bitmap2, platformBitmapFactory, map);
                                } else {
                                    closeableReferenceProcess = postprocessor.process(bitmap2, platformBitmapFactory);
                                }
                                CloseableReference.closeSafely((CloseableReference<?>) closeableReferenceCloneOrNull);
                                closeableReferenceCloneOrNull = CloseableReference.cloneOrNull(closeableReferenceProcess);
                            }
                            return CloseableReference.cloneOrNull(closeableReferenceProcess);
                        } finally {
                            CloseableReference.closeSafely(closeableReferenceProcess);
                        }
                    }
                };
            }
            return (Postprocessor) postprocessors.get(0);
        }
        return null;
    }
}
