package X;

import com.bytedance.android.livesdkapi.depend.model.live.IToolbarComponentData;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.07Le, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1888707Le {
    public static C1888507Lc LIZ(IToolbarComponentData button) {
        Intrinsics.checkNotNullParameter(button, "button");
        C1888507Lc c1888507Lc = new C1888507Lc();
        c1888507Lc.LIZ = button.getId();
        String name = button.getName();
        String str = "";
        if (name == null) {
            name = "";
        }
        c1888507Lc.LIZIZ = name;
        String scheme = button.getScheme();
        if (scheme == null) {
            scheme = "";
        }
        c1888507Lc.LJ = scheme;
        c1888507Lc.LIZJ = button.getIcon();
        String extraData = button.getExtraData();
        if (extraData != null) {
            str = extraData;
        }
        c1888507Lc.LIZLLL = str;
        c1888507Lc.LJIIJJI.LIZIZ = false;
        c1888507Lc.LJFF = button.getGroupId();
        c1888507Lc.LJI = RangesKt___RangesKt.coerceAtLeast(button.getShowType(), 1);
        return c1888507Lc;
    }
}
