package X;

import android.app.Activity;
import android.content.Context;
import com.ss.ugc.aweme.large_font_mode_api.enums.FontMode;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.10Yp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19307210Yp {
    public static final List<InterfaceC19307510Ys> LIZ = CollectionsKt__CollectionsKt.listOf((Object[]) new InterfaceC19307510Ys[]{new InterfaceC19307510Ys() { // from class: X.10Yo
        public final List<String> LIZ = CollectionsKt__CollectionsJVMKt.listOf("com.android.ttcjpaysdk");

        @Override // X.InterfaceC19307510Ys
        public final FontMode LIZ(Context context, FontMode originFont) {
            Intrinsics.checkNotNullParameter(originFont, "originFont");
            if (C19307010Yn.LIZ[originFont.ordinal()] == 1 && context != null && (context instanceof Activity)) {
                for (String str : this.LIZ) {
                    String canonicalName = context.getClass().getCanonicalName();
                    if (canonicalName != null && StringsKt__StringsJVMKt.startsWith$default(canonicalName, str, false, 2, null)) {
                        return FontMode.LargeFont115V2;
                    }
                }
                return originFont;
            }
            return originFont;
        }
    }, new InterfaceC19307510Ys() { // from class: X.10Yq
        /* JADX WARN: Multi-variable type inference failed */
        @Override // X.InterfaceC19307510Ys
        public final FontMode LIZ(Context context, FontMode originFont) {
            Intrinsics.checkNotNullParameter(originFont, "originFont");
            if (context != 0 && (context instanceof InterfaceC19307410Yr) && (context instanceof Activity) && ((InterfaceC19307410Yr) context).c0()) {
                return FontMode.Uninitialized;
            }
            return originFont;
        }
    }});
}
