package X;

import com.bytedance.android.ec.core.imagex.ImageExtensionsKt;
import com.bytedance.android.ec.core.utils.StringUtilsKt;
import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.android.ui.ec.widget.ecdraweeview.ECDraweeView;
import com.facebook.imagepipeline.postprocessors.IterativeBoxBlurPostProcessor;
import com.facebook.imagepipeline.request.Postprocessor;
import java.io.File;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0OL7, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0OL7 {
    public static final /* synthetic */ int LJFF = 0;
    public final Object LIZ;
    public final C1886380z4z LIZIZ;
    public Pair<Integer, Integer> LIZJ;
    public Postprocessor LIZLLL;
    public Function1<? super File, Unit> LJ;

    public static void LIZLLL(C0OL7 c0ol7) {
        String firstUrl;
        Integer first;
        String str;
        Integer first2;
        Integer second;
        ECUrlModel eCUrlModel;
        Object obj = c0ol7.LIZ;
        if (obj != null) {
            Integer second2 = null;
            if (!(obj instanceof String)) {
                if (obj instanceof ECUrlModel) {
                    if ((obj instanceof ECUrlModel) && (eCUrlModel = (ECUrlModel) obj) != null) {
                        firstUrl = eCUrlModel.getFirstUrl();
                    } else {
                        return;
                    }
                } else {
                    if (!(obj instanceof List)) {
                        return;
                    }
                    Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.collections.List<*>");
                    for (Object obj2 : (List) obj) {
                        if (obj2 instanceof String) {
                            str = (String) obj2;
                        } else {
                            str = null;
                        }
                        String strTakeIfNotEmpty = StringUtilsKt.takeIfNotEmpty(str);
                        if (strTakeIfNotEmpty != null) {
                            C1886380z4z c1886380z4z = c0ol7.LIZIZ;
                            Pair<Integer, Integer> pair = c0ol7.LIZJ;
                            if (pair != null) {
                                first2 = pair.getFirst();
                            } else {
                                first2 = null;
                            }
                            Pair<Integer, Integer> pair2 = c0ol7.LIZJ;
                            if (pair2 != null) {
                                second = pair2.getSecond();
                            } else {
                                second = null;
                            }
                            ImageExtensionsKt.LJJIFFI(first2, second, c1886380z4z, strTakeIfNotEmpty, c0ol7.LIZLLL, null, null, null, true);
                        }
                    }
                    return;
                }
            } else {
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.String");
                firstUrl = (String) obj;
            }
            if (firstUrl != null && firstUrl.length() != 0) {
                C1886380z4z c1886380z4z2 = c0ol7.LIZIZ;
                Pair<Integer, Integer> pair3 = c0ol7.LIZJ;
                if (pair3 != null) {
                    first = pair3.getFirst();
                } else {
                    first = null;
                }
                Pair<Integer, Integer> pair4 = c0ol7.LIZJ;
                if (pair4 != null) {
                    second2 = pair4.getSecond();
                }
                ImageExtensionsKt.LJJIFFI(first, second2, c1886380z4z2, firstUrl, c0ol7.LIZLLL, null, null, null, true);
            }
        }
    }

    public final void LIZ(ECDraweeView target) {
        List<String> urlList;
        Integer first;
        Integer first2;
        Intrinsics.checkNotNullParameter(target, "target");
        Object obj = this.LIZ;
        if (obj == null) {
            return;
        }
        Integer second = null;
        if (obj instanceof String) {
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.String");
            String str = (String) obj;
            C1886380z4z c1886380z4z = this.LIZIZ;
            Pair<Integer, Integer> pair = this.LIZJ;
            if (pair != null) {
                first2 = pair.getFirst();
            } else {
                first2 = null;
            }
            Pair<Integer, Integer> pair2 = this.LIZJ;
            if (pair2 != null) {
                second = pair2.getSecond();
            }
            ImageExtensionsKt.LJIIZILJ(target, str, null, c1886380z4z, first2, second, null, this.LIZLLL, null, true, null, null, null);
            return;
        }
        boolean z = obj instanceof ECUrlModel;
        if (!z && !(obj instanceof List)) {
            return;
        }
        if (z) {
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.bytedance.android.ec.model.ECUrlModel");
            urlList = ((ECUrlModel) obj).getUrlList();
        } else if (obj instanceof List) {
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.collections.List<*>");
            urlList = (List) obj;
            if (!(!urlList.isEmpty()) || !(CollectionsKt___CollectionsKt.first((List) urlList) instanceof String)) {
                return;
            }
        } else {
            return;
        }
        if (urlList != null && !urlList.isEmpty()) {
            C1886380z4z c1886380z4z2 = this.LIZIZ;
            Pair<Integer, Integer> pair3 = this.LIZJ;
            if (pair3 != null) {
                first = pair3.getFirst();
            } else {
                first = null;
            }
            Pair<Integer, Integer> pair4 = this.LIZJ;
            if (pair4 != null) {
                second = pair4.getSecond();
            }
            ImageExtensionsKt.LJIJ(target, urlList, null, c1886380z4z2, first, second, null, this.LIZLLL, null, true, null, null, null, null);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0077 A[PHI: r2
      0x0077: PHI (r2v2 java.util.List<java.lang.String>) = (r2v1 java.util.List<java.lang.String>), (r2v4 java.util.List<java.lang.String>) binds: [B:50:0x00dd, B:29:0x0075] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.C0OL8 LIZJ(kotlin.jvm.functions.Function1 r13) {
        /*
            Method dump skipped, instructions count: 225
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0OL7.LIZJ(kotlin.jvm.functions.Function1):X.0OL8");
    }

    public C0OL7(Object obj, C1886380z4z c1886380z4z) {
        this.LIZ = obj;
        this.LIZIZ = c1886380z4z;
    }

    public final void LIZIZ(int i, Integer num) {
        IterativeBoxBlurPostProcessor iterativeBoxBlurPostProcessor;
        if (num == null) {
            iterativeBoxBlurPostProcessor = new IterativeBoxBlurPostProcessor(i);
        } else {
            iterativeBoxBlurPostProcessor = new IterativeBoxBlurPostProcessor(num.intValue(), i);
        }
        this.LIZLLL = iterativeBoxBlurPostProcessor;
    }
}
