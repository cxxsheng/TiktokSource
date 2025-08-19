package X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.ViewGroup;
import com.facebook.drawee.generic.GenericDraweeHierarchy;
import com.ss.android.ugc.aweme.shortvideo.widget.ShapedRemoteImageView;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1CQM, reason: invalid class name */
/* loaded from: classes43.dex */
public final class C1CQM {
    public Drawable LIZ;

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final void LIZ(String key, C2234351CQk value, ShapedRemoteImageView view, ViewGroup.LayoutParams layoutParams) {
        int i;
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(layoutParams, "layoutParams");
        Context context = view.getContext();
        String strLJFF = C2234381CQn.LJFF(key);
        switch (strLJFF.hashCode()) {
            case -1571314776:
                if (strLJFF.equals("placeholderImage")) {
                    Intrinsics.checkNotNull(context);
                    this.LIZ = C2234381CQn.LIZLLL(context, value);
                    break;
                }
                break;
            case -828257865:
                if (strLJFF.equals("actualImageScaleType")) {
                    GenericDraweeHierarchy hierarchy = view.getHierarchy();
                    String value2 = value.LIZ;
                    Intrinsics.checkNotNullExpressionValue(value2, "value");
                    hierarchy.setActualImageScaleType(C1CR7.LIZ(value2));
                    break;
                }
                break;
            case 731791233:
                if (strLJFF.equals("shape_mode")) {
                    String value3 = value.LIZ;
                    Intrinsics.checkNotNullExpressionValue(value3, "value");
                    if (!Intrinsics.areEqual(value3, "round_rect") && Intrinsics.areEqual(value3, "circle")) {
                        i = 2;
                    } else {
                        i = 1;
                    }
                    view.setShapeMode(i);
                    break;
                }
                break;
            case 1420917859:
                if (strLJFF.equals("round_radius")) {
                    String value4 = value.LIZ;
                    Intrinsics.checkNotNullExpressionValue(value4, "value");
                    view.setShapeRadius(Float.parseFloat(value4));
                    break;
                }
                break;
        }
    }
}
