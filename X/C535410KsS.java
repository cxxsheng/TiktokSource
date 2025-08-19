package X;

import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0KsS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C535410KsS {
    public static final Map<String, Boolean> LIZIZ() {
        return MapsKt__MapsJVMKt.mapOf(TuplesKt.to("is_story_publish", Boolean.TRUE));
    }

    public static final Map<String, Object> LIZ(String onlyBizTag) {
        Intrinsics.checkNotNullParameter(onlyBizTag, "onlyBizTag");
        return MapsKt__MapsKt.mapOf(TuplesKt.to("is_story_publish", Boolean.TRUE), TuplesKt.to("only_story_MODIFIER_BIZ_TAG", onlyBizTag));
    }
}
