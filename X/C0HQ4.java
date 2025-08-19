package X;

import com.xiaomi.mipush.sdk.Constants;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.io.TextStreamsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0HQ4, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0HQ4 {
    @JvmStatic
    public static Map LIZ(InputStream inputStream) {
        Intrinsics.checkNotNullParameter(inputStream, "inputStream");
        HashMap map = new HashMap();
        Iterator<T> it = TextStreamsKt.readLines(new InputStreamReader(inputStream, Charsets.UTF_8)).iterator();
        while (it.hasNext()) {
            List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) StringsKt__StringsKt.trim((String) it.next(), '\n'), new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null);
            map.put(listSplit$default.get(0), Integer.valueOf(Integer.parseInt((String) listSplit$default.get(1))));
        }
        return map;
    }
}
