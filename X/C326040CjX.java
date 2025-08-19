package X;

import android.content.Context;
import android.widget.LinearLayout;
import com.bytedance.android.ecom.arch.slice.SlcContext;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CjX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C326040CjX {
    public final LinearLayout LIZ;
    public final C326000CjT LIZIZ;
    public final Map<String, Boolean> LIZJ;

    public C326040CjX(Context context, SlcContext slcContext) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(slcContext, "slcContext");
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        this.LIZ = linearLayout;
        this.LIZIZ = new C326000CjT(linearLayout, slcContext, null);
        this.LIZJ = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("is_android", Boolean.TRUE));
    }
}
