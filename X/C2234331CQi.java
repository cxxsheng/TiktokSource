package X;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.view.ViewGroup;
import com.bytedance.ies.dmt.ui.widget.setting.checkable.DmtSettingSwitch;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1CQi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2234331CQi {
    public static ColorStateList LIZ(Context context, C2234351CQk c2234351CQk) {
        String value = c2234351CQk.LIZ;
        Intrinsics.checkNotNullExpressionValue(value, "value");
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(new int[]{Integer.parseInt(value)});
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        ColorStateList colorStateList = typedArrayObtainStyledAttributes.getColorStateList(0);
        typedArrayObtainStyledAttributes.recycle();
        return colorStateList;
    }

    public static void LIZIZ(String key, C2234351CQk value, DmtSettingSwitch view, ViewGroup.LayoutParams layoutParams) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(layoutParams, "layoutParams");
        Context context = view.getContext();
        String strLJFF = C2234381CQn.LJFF(key);
        if (Intrinsics.areEqual(strLJFF, "thumb")) {
            Intrinsics.checkNotNull(context);
            view.setThumbDrawable(C2234381CQn.LIZLLL(context, value));
            return;
        }
        if (Intrinsics.areEqual(strLJFF, "track_tint")) {
            Intrinsics.checkNotNull(context);
            view.setTrackTintList(LIZ(context, value));
            return;
        }
        if (Intrinsics.areEqual(strLJFF, "track_padding")) {
            Intrinsics.checkNotNull(context);
            view.setTrackPadding((int) C2234381CQn.LIZJ(context, value));
            return;
        }
        if (Intrinsics.areEqual(strLJFF, "track_radius")) {
            Intrinsics.checkNotNull(context);
            view.setTrackRadius((int) C2234381CQn.LIZJ(context, value));
        } else if (Intrinsics.areEqual(strLJFF, "backgroundTint")) {
            Intrinsics.checkNotNull(context);
            view.setBackgroundTintList(LIZ(context, value));
        } else {
            Context context2 = view.getContext();
            String simpleName = C2234331CQi.class.getSimpleName();
            Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
            C2234381CQn.LJI(context2, simpleName, key);
            throw null;
        }
    }
}
