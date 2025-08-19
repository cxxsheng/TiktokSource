package X;

import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.ec.core.utils.ECColorUtils;
import com.bytedance.android.livesdk.livecommerce.utils.UtilityKotlinExtentionsKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1GlX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2345921GlX {
    public static final C2345921GlX LIZ = new C2345921GlX();

    public static int LIZ(int i, boolean z, boolean z2) {
        return !z ? (i == 1 || i == 2) ? R.drawable.__res_0x7f0818d2 : i != 3 ? R.drawable.__res_0x7f085ab3 : R.drawable.__res_0x7f085ab4 : z2 ? (i == 1 || i == 2) ? R.drawable.__res_0x7f0818d2 : i != 3 ? R.drawable.__res_0x7f085ab7 : R.drawable.__res_0x7f085ab5 : (i == 1 || i == 2) ? R.drawable.__res_0x7f0818d2 : i != 3 ? R.drawable.__res_0x7f085ab8 : R.drawable.__res_0x7f085ab6;
    }

    public static Drawable LIZJ(int i, String str) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        ECColorUtils.INSTANCE.getClass();
        Integer numLIZIZ = ECColorUtils.LIZIZ(str);
        if (numLIZIZ != null) {
            gradientDrawable.setColor(numLIZIZ.intValue());
        }
        gradientDrawable.setCornerRadius(UtilityKotlinExtentionsKt.LIZIZ(Integer.valueOf(i)));
        return gradientDrawable;
    }

    public static RecyclerView.ItemDecoration LIZIZ(int i, int i2, int i3, boolean z, boolean z2) {
        final int i4 = 2;
        if (i != 2) {
            if (i != 3) {
                if (i != 4) {
                    return new C05TS(i2, i3, null, null, null, null, null, null, 252);
                }
                final int i5 = 10;
                return new RecyclerView.ItemDecoration(i5) { // from class: X.0BNv
                    public final int a;

                    {
                        this.a = i5;
                    }

                    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
                    public final void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
                        int itemCount;
                        Intrinsics.checkNotNullParameter(outRect, "outRect");
                        Intrinsics.checkNotNullParameter(view, "view");
                        Intrinsics.checkNotNullParameter(parent, "parent");
                        Intrinsics.checkNotNullParameter(state, "state");
                        outRect.top = 0;
                        outRect.bottom = 0;
                        int childAdapterPosition = parent.getChildAdapterPosition(view);
                        if (childAdapterPosition == 0) {
                            outRect.left = UtilityKotlinExtentionsKt.LIZJ(Integer.valueOf(this.a));
                            outRect.right = 0;
                            return;
                        }
                        RecyclerView.LayoutManager layoutManager = parent.getLayoutManager();
                        if (layoutManager != null) {
                            itemCount = layoutManager.getItemCount();
                        } else {
                            itemCount = 0;
                        }
                        if (childAdapterPosition == itemCount - 1) {
                            outRect.left = 0;
                            outRect.right = UtilityKotlinExtentionsKt.LIZJ(Integer.valueOf(this.a));
                        } else {
                            outRect.left = 0;
                            outRect.right = 0;
                        }
                    }
                };
            }
            if (z) {
                return new C05TS(i2, UtilityKotlinExtentionsKt.LIZJ(8), null, null, Integer.valueOf(UtilityKotlinExtentionsKt.LIZJ(Float.valueOf(0.0f))), Integer.valueOf(UtilityKotlinExtentionsKt.LIZJ(Float.valueOf(12.0f))), 0, Integer.valueOf(UtilityKotlinExtentionsKt.LIZJ(Float.valueOf(8.0f))), 12);
            }
            if (z2) {
                return new C05TS(i2, UtilityKotlinExtentionsKt.LIZJ(8), Integer.valueOf(UtilityKotlinExtentionsKt.LIZJ(Float.valueOf(0.0f))), Integer.valueOf(UtilityKotlinExtentionsKt.LIZJ(Float.valueOf(50.0f))), null, null, null, null, ReportExperiment.MASK_REPORT);
            }
            return new C05TS(i2, UtilityKotlinExtentionsKt.LIZJ(8), null, null, null, null, null, null, 252);
        }
        return new RecyclerView.ItemDecoration(i4) { // from class: X.0BNv
            public final int a;

            {
                this.a = i4;
            }

            @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
            public final void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
                int itemCount;
                Intrinsics.checkNotNullParameter(outRect, "outRect");
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(parent, "parent");
                Intrinsics.checkNotNullParameter(state, "state");
                outRect.top = 0;
                outRect.bottom = 0;
                int childAdapterPosition = parent.getChildAdapterPosition(view);
                if (childAdapterPosition == 0) {
                    outRect.left = UtilityKotlinExtentionsKt.LIZJ(Integer.valueOf(this.a));
                    outRect.right = 0;
                    return;
                }
                RecyclerView.LayoutManager layoutManager = parent.getLayoutManager();
                if (layoutManager != null) {
                    itemCount = layoutManager.getItemCount();
                } else {
                    itemCount = 0;
                }
                if (childAdapterPosition == itemCount - 1) {
                    outRect.left = 0;
                    outRect.right = UtilityKotlinExtentionsKt.LIZJ(Integer.valueOf(this.a));
                } else {
                    outRect.left = 0;
                    outRect.right = 0;
                }
            }
        };
    }
}
