package X;

import android.graphics.Rect;
import android.util.TypedValue;
import com.bytedance.android.ec.core.plugin.PluginResourcesKt;
import com.bytedance.android.ec.core.utils.DimensUtilKt;
import com.bytedance.commerce.base.context.ApplicationUtil;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.0O1v, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C617000O1v {

    @SerializedName("width")
    public final Integer LIZ;

    @SerializedName("height")
    public final Integer LIZIZ;

    @SerializedName("radius")
    public final Float LIZJ;

    @SerializedName("alpha")
    public final Float LIZLLL;

    @SerializedName("margins")
    public final C1392805Ql LJ;

    @SerializedName("visibility")
    public final String LJFF;

    public C617000O1v() {
        this(null, null, null, null, null, null);
    }

    public final C0O1Z LIZIZ() {
        int iIntValue;
        float dpFloat;
        int i;
        Rect rect;
        Integer num = this.LIZ;
        int iIntValue2 = -2;
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = -2;
        }
        int iLIZ = LIZ(iIntValue);
        Integer num2 = this.LIZIZ;
        if (num2 != null) {
            iIntValue2 = num2.intValue();
        }
        int iLIZ2 = LIZ(iIntValue2);
        Float f = this.LIZJ;
        if (f != null) {
            dpFloat = DimensUtilKt.getDpFloat(f);
        } else {
            dpFloat = 0.0f;
        }
        Float f2 = this.LIZLLL;
        float fCoerceIn = 1.0f;
        if (f2 != null) {
            fCoerceIn = RangesKt___RangesKt.coerceIn(f2.floatValue(), 0.0f, 1.0f);
        }
        String str = this.LJFF;
        if (Intrinsics.areEqual(str, "invisible")) {
            i = 4;
        } else if (Intrinsics.areEqual(str, "gone")) {
            i = 8;
        } else {
            i = 0;
        }
        C1392805Ql c1392805Ql = this.LJ;
        if (c1392805Ql != null) {
            rect = c1392805Ql.LIZ();
        } else {
            rect = new Rect();
        }
        return new C0O1Z(iLIZ, iLIZ2, dpFloat, fCoerceIn, i, rect);
    }

    public static int LIZ(int i) {
        if (i > 0) {
            return (int) Math.ceil(TypedValue.applyDimension(1, Integer.valueOf(i).floatValue(), PluginResourcesKt.pluginResources(ApplicationUtil.INSTANCE.getApplication()).getDisplayMetrics()));
        }
        return i;
    }

    public C617000O1v(Integer num, Integer num2, Float f, Float f2, C1392805Ql c1392805Ql, String str) {
        this.LIZ = num;
        this.LIZIZ = num2;
        this.LIZJ = f;
        this.LIZLLL = f2;
        this.LJ = c1392805Ql;
        this.LJFF = str;
    }
}
