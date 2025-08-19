package com.airbnb.lottie.model.content;

import X.AbstractC2366621Hdp;
import X.C1HXO;
import com.airbnb.lottie.L;
import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.animation.content.Content;
import com.airbnb.lottie.animation.content.MergePathsContent;
import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes49.dex */
public final class MergePaths implements C1HXO {
    public final String LIZ;
    public final MergePathsMode LIZIZ;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MergePaths{mode=");
        sb.append(this.LIZIZ);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public enum MergePathsMode {
        Merge,
        Add,
        Subtract,
        Intersect,
        ExcludeIntersections;

        public static MergePathsMode forId(int i) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            if (i != 5) {
                                return Merge;
                            }
                            return ExcludeIntersections;
                        }
                        return Intersect;
                    }
                    return Subtract;
                }
                return Add;
            }
            return Merge;
        }
    }

    public MergePaths(String str, MergePathsMode mergePathsMode) {
        this.LIZ = str;
        this.LIZIZ = mergePathsMode;
    }

    @Override // X.C1HXO
    public final Content LIZ(LottieDrawable lottieDrawable, AbstractC2366621Hdp abstractC2366621Hdp) {
        if (!lottieDrawable.enableMergePathsForKitKatAndAbove()) {
            L.warn("Animation contains merge paths but they are disabled.");
            return null;
        }
        return new MergePathsContent(this);
    }
}
