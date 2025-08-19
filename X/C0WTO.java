package X;

import com.bytedance.keva.Keva;
import java.text.SimpleDateFormat;
import java.util.Date;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0WTO, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0WTO {
    public static final Keva LIZ = Keva.getRepo("poi_feed_goods_card_cache");

    public static String LIZ() {
        String str = new SimpleDateFormat("yyyy-MM-dd").format(new Date(System.currentTimeMillis()));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }
}
