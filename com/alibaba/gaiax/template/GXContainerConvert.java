package com.alibaba.gaiax.template;

import android.graphics.Rect;
import com.alibaba.gaiax.template.GXSize;
import com.xiaomi.mipush.sdk.Constants;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes46.dex */
public final class GXContainerConvert {
    public static final GXContainerConvert INSTANCE = new GXContainerConvert();

    public final int spacing(String str) {
        if (str != null) {
            return GXSize.Companion.create(str).getValueInt();
        }
        return 0;
    }

    public final int direction(String direction) {
        Intrinsics.checkNotNullParameter(direction, "direction");
        int iHashCode = direction.hashCode();
        if (iHashCode != -1984141450) {
            if (iHashCode != 1387629604 || !direction.equals("horizontal")) {
                return 1;
            }
            return 0;
        }
        direction.equals("vertical");
        return 1;
    }

    public final Rect edgeInsets(String str) {
        if (str != null && str.length() > 0) {
            List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) StringsKt__StringsJVMKt.replace$default(StringsKt__StringsJVMKt.replace$default(str, "{", "", false, 4, (Object) null), "}", "", false, 4, (Object) null), new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null);
            GXSize.Companion companion = GXSize.Companion;
            int valueInt = companion.create((String) listSplit$default.get(0)).getValueInt();
            return new Rect(companion.create((String) listSplit$default.get(1)).getValueInt(), valueInt, companion.create((String) listSplit$default.get(3)).getValueInt(), companion.create((String) listSplit$default.get(2)).getValueInt());
        }
        return null;
    }
}
