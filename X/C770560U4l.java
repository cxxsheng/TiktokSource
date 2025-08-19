package X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.LruCache;
import androidx.core.content.ContextCompat;
import com.ss.android.ugc.aweme.R;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0U4l, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C770560U4l {
    public static final Map<Integer, List<Integer>> LIZ;
    public static final List<Integer> LIZIZ;
    public static final LruCache<Integer, Drawable> LIZJ;

    static {
        Integer numValueOf = Integer.valueOf(R.drawable.im_bg_share_video_desc_no_radius);
        Integer numValueOf2 = Integer.valueOf(R.drawable.im_emoji_loading);
        LIZ = MapsKt__MapsKt.mapOf(TuplesKt.to(8, CollectionsKt__CollectionsJVMKt.listOf(numValueOf)), TuplesKt.to(5, CollectionsKt__CollectionsJVMKt.listOf(numValueOf2)));
        LIZIZ = CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{numValueOf, numValueOf2});
        LIZJ = new LruCache<>(4);
    }

    public static Drawable LIZ(int i, Context context) {
        Drawable.ConstantState constantState;
        Drawable drawableNewDrawable;
        Drawable drawableMutate;
        Intrinsics.checkNotNullParameter(context, "context");
        Drawable drawable = LIZJ.get(Integer.valueOf(i));
        if (drawable == null || (constantState = drawable.getConstantState()) == null || (drawableNewDrawable = constantState.newDrawable()) == null || (drawableMutate = drawableNewDrawable.mutate()) == null) {
            return ContextCompat.getDrawable(context, i);
        }
        return drawableMutate;
    }
}
