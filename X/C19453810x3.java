package X;

import android.graphics.drawable.GradientDrawable;
import bolts.Task;
import com.bytedance.crash.Ensure;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.listener.ImageLoadListener;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS336S0000000_38;
import kotlin.jvm.internal.ALambdaS563S0200000_38;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* renamed from: X.10x3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19453810x3 {
    public static final ConcurrentHashMap<String, int[]> LIZ = new ConcurrentHashMap<>();

    public static void LIZLLL(String str) {
        ALog.i("ImageUrlToBackgroundManager", str);
    }

    public static GradientDrawable LIZJ(Pair pair) {
        if (pair == null) {
            return null;
        }
        String str = (String) pair.getFirst();
        Object second = pair.getSecond();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getBgDrawable: url=");
        sb.append(str);
        sb.append(", scene=");
        sb.append("rec_big_card");
        sb.append(", tag=");
        sb.append(second);
        LIZLLL(StringBuilderCache.release(sb));
        int[] iArr = LIZ.get(str);
        if (iArr == null) {
            LIZLLL("getBgDrawable: colors is null..");
            return null;
        }
        GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, iArr);
        gradientDrawable.setCornerRadius(0.0f);
        return gradientDrawable;
    }

    public static void LIZ(float[] fArr) {
        boolean z;
        if (fArr.length != 3) {
            return;
        }
        float f = fArr[0];
        if (0.0f <= f && f <= 20.0f) {
            f = 20.0f;
        }
        fArr[0] = f;
        float f2 = fArr[1];
        float f3 = 0.4f;
        if (0.0f <= f2 && f2 <= 0.4f) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            f2 = 0.4f;
        } else if ((0.4f > f2 || f2 > 0.9f) && 0.9f <= f2 && f2 <= 1.0f) {
            f2 = 0.9f;
        }
        fArr[1] = f2;
        float f4 = fArr[2];
        if (0.0f > f4 || f4 > 0.4f) {
            f3 = 0.7f;
            if ((0.4f <= f4 && f4 <= 0.7f) || 0.7f > f4 || f4 > 1.0f) {
                f3 = f4;
            }
        }
        fArr[2] = f3;
        if (50.0f <= f && f <= 90.0f) {
            fArr[2] = Math.min(f3, 0.6f);
        }
    }

    public static void LIZIZ(List imageUrlList) {
        AFLambdaS336S0000000_38 onComplete = AFLambdaS336S0000000_38.get$arr$(645);
        Intrinsics.checkNotNullParameter(imageUrlList, "imageUrlList");
        Intrinsics.checkNotNullParameter(onComplete, "onComplete");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("commit: imageUrlList=");
        sb.append(imageUrlList);
        sb.append(", scene=");
        sb.append("rec_big_card");
        LIZLLL(StringBuilderCache.release(sb));
        final float f = 0.1f;
        double d = 0.1f;
        if (d > 0.0d && d <= 0.5d) {
            Ref.IntRef intRef = new Ref.IntRef();
            intRef.element = imageUrlList.size();
            final ALambdaS563S0200000_38 aLambdaS563S0200000_38 = new ALambdaS563S0200000_38(intRef, (Ref.IntRef) onComplete, (Function0<Unit>) 111);
            Iterator it = imageUrlList.iterator();
            while (it.hasNext()) {
                Pair pair = (Pair) it.next();
                final String str = (String) pair.getFirst();
                final Object second = pair.getSecond();
                if (LIZ.keySet().contains(str)) {
                    aLambdaS563S0200000_38.invoke();
                } else {
                    LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(str);
                    if (C014X.LIZ()) {
                        lightenImageRequestBuilderLoad.LJJIIZI = Task.BACKGROUND_EXECUTOR;
                    }
                    lightenImageRequestBuilderLoad.loadBitmap(new ImageLoadListener(str, second, aLambdaS563S0200000_38, f) { // from class: X.10x4
                        public final String a;
                        public final /* synthetic */ String b;
                        public final /* synthetic */ String c = "rec_big_card";
                        public final /* synthetic */ Function0<Unit> d;
                        public final /* synthetic */ float e;

                        @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                        public final void onProgress(float f2) {
                        }

                        @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                        public final void onCanceled() {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("loadBitmap: onCanceled, ");
                            sb2.append(this.a);
                            C19453810x3.LIZLLL(StringBuilderCache.release(sb2));
                            this.d.invoke();
                        }

                        @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                        public final void onFailed(Throwable th) {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("loadBitmap: onFailed, ");
                            sb2.append(this.a);
                            C19453810x3.LIZLLL(StringBuilderCache.release(sb2));
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("loadBitmap: onFailed, ");
                            sb3.append(this.a);
                            Ensure.ensureNotReachHere(StringBuilderCache.release(sb3));
                            this.d.invoke();
                        }

                        /* JADX WARN: Removed duplicated region for block: B:17:0x00e9  */
                        /* JADX WARN: Removed duplicated region for block: B:20:0x00f1 A[Catch: Exception -> 0x0159, all -> 0x016e, TryCatch #0 {Exception -> 0x0159, blocks: (B:8:0x0039, B:12:0x00dc, B:18:0x00ea, B:20:0x00f1, B:21:0x00f7), top: B:31:0x0039, outer: #1 }] */
                        /* JADX WARN: Removed duplicated region for block: B:21:0x00f7 A[Catch: Exception -> 0x0159, all -> 0x016e, TRY_LEAVE, TryCatch #0 {Exception -> 0x0159, blocks: (B:8:0x0039, B:12:0x00dc, B:18:0x00ea, B:20:0x00f1, B:21:0x00f7), top: B:31:0x0039, outer: #1 }] */
                        @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                            To view partially-correct add '--show-bad-code' argument
                        */
                        public final void onCompleted(android.graphics.Bitmap r19) {
                            /*
                                Method dump skipped, instructions count: 382
                                To view this dump add '--comments-level debug' option
                            */
                            throw new UnsupportedOperationException("Method not decompiled: X.C19453910x4.onCompleted(android.graphics.Bitmap):void");
                        }

                        {
                            this.b = str;
                            this.d = aLambdaS563S0200000_38;
                            this.e = f;
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("url=");
                            sb2.append(str);
                            sb2.append(", scene=");
                            sb2.append("rec_big_card");
                            sb2.append(", tag=");
                            sb2.append(second);
                            this.a = StringBuilderCache.release(sb2);
                        }
                    });
                }
            }
            return;
        }
        Ensure.ensureNotReachHere("scale must in (0.0, 0.5]");
        onComplete.invoke();
    }

    public static void LJ(String str, boolean z, float[] fArr, float[] fArr2) {
        float f = 100;
        int[] iArr = {(int) fArr[0], (int) (fArr[1] * f), (int) (fArr[2] * f)};
        int[] iArr2 = {(int) fArr2[0], (int) (fArr2[1] * f), (int) (fArr2[2] * f)};
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", str);
        eventMapBuilderNewBuilder.appendParam("success", !z ? 1 : 0);
        eventMapBuilderNewBuilder.appendParam("topH", iArr[0]);
        eventMapBuilderNewBuilder.appendParam("topS", iArr[1]);
        eventMapBuilderNewBuilder.appendParam("topB", iArr[2]);
        eventMapBuilderNewBuilder.appendParam("bottomH", iArr2[0]);
        eventMapBuilderNewBuilder.appendParam("bottomS", iArr2[1]);
        eventMapBuilderNewBuilder.appendParam("bottomB", iArr2[2]);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("transform_avatar_color_to_background", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.relation.ImageUrlToBackgroundManager", "com.ss.android.ugc.aweme.relation.ImageUrlToBackgroundManager", "mobTransformAvatarColorToBackground", "(Ljava/lang/String;Z[F[F)V", "0");
    }
}
