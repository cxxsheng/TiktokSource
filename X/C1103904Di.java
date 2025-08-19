package X;

import android.graphics.drawable.GradientDrawable;
import com.GlobalProxyLancet;
import java.util.ArrayList;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.04Di, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C1103904Di {
    public static final GradientDrawable LIZ(GradientDrawable.Orientation orientation, String... colors) {
        Intrinsics.checkNotNullParameter(orientation, "orientation");
        Intrinsics.checkNotNullParameter(colors, "colors");
        ArrayList arrayList = new ArrayList(colors.length);
        for (String str : colors) {
            arrayList.add(Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str)));
        }
        return new GradientDrawable(orientation, CollectionsKt___CollectionsKt.toIntArray(arrayList));
    }
}
