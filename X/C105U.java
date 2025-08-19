package X;

import android.util.TypedValue;
import com.GlobalProxyLancet;
import kotlin.Deprecated;
import kotlin.ReplaceWith;
import kotlin.math.MathKt__MathJVMKt;

@Deprecated(message = "不要直接拿 Builder 构建", replaceWith = @ReplaceWith(expression = "RelationContactViewConfig.build()", imports = {""}))
/* renamed from: X.105U, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C105U {
    public boolean LIZ;
    public int LIZJ;
    public int LJ;
    public int LJFF;
    public boolean LJI;
    public int LIZIZ = -1;
    public int LIZLLL = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 72, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));

    public final C105O LIZ() {
        return new C105O(this);
    }

    public C105U() {
        MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 6, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        this.LJ = -1;
    }
}
