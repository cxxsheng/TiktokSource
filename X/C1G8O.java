package X;

import com.bytedance.multi.rpc.annotation.ContentType;
import com.bytedance.multi.rpc.annotation.HttpMethod;
import com.bytedance.multi.rpc.annotation.SerializeType;
import java.util.Locale;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.1G8O, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1G8O<RT> {
    public final String LIZ;
    public final SerializeType LIZIZ;
    public final RT LIZJ;

    public final RT LIZIZ() {
        return this.LIZJ;
    }

    public final SerializeType LIZJ() {
        return this.LIZIZ;
    }

    public final ContentType LIZ() {
        int i = C1G8N.LIZ[this.LIZIZ.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    return ContentType.UNKNOWN;
                }
                return ContentType.FORM;
            }
            return ContentType.PB;
        }
        return ContentType.JSON;
    }

    public final String LJ() {
        return StringsKt__StringsKt.trim((CharSequence) CollectionsKt___CollectionsKt.last(StringsKt__StringsKt.split$default((CharSequence) this.LIZ, new String[]{" "}, false, 0, 6, (Object) null))).toString();
    }

    public final HttpMethod LIZLLL() {
        String string = StringsKt__StringsKt.trim((CharSequence) CollectionsKt___CollectionsKt.first(StringsKt__StringsKt.split$default((CharSequence) this.LIZ, new String[]{" "}, false, 0, 6, (Object) null))).toString();
        Locale locale = Locale.ROOT;
        String lowerCase = string.toLowerCase(locale);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        if (Intrinsics.areEqual(lowerCase, "$post")) {
            return HttpMethod.POST;
        }
        String lowerCase2 = string.toLowerCase(locale);
        Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
        if (Intrinsics.areEqual(lowerCase2, "$get")) {
            return HttpMethod.GET;
        }
        String lowerCase3 = string.toLowerCase(locale);
        Intrinsics.checkNotNullExpressionValue(lowerCase3, "toLowerCase(...)");
        if (Intrinsics.areEqual(lowerCase3, "$form")) {
            return HttpMethod.FORM;
        }
        return HttpMethod.UNKNOWN;
    }

    public C1G8O(String operation, SerializeType serialize, RT rt) {
        Intrinsics.checkNotNullParameter(operation, "operation");
        Intrinsics.checkNotNullParameter(serialize, "serialize");
        this.LIZ = operation;
        this.LIZIZ = serialize;
        this.LIZJ = rt;
    }
}
