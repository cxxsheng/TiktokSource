package X;

import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MhP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C579520MhP<T extends BaseContent> {
    public final T LIZ;
    public final Map<String, String> LIZIZ;
    public final Map<String, String> LIZJ;
    public final List<BaseContent> LIZLLL;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C579520MhP) {
            return CheckNpe.checkEqual(((C579520MhP) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ShareContent:%s,%s,%s,%s", LIZ());
    }

    public C579520MhP(T content, Map<String, String> ext, Map<String, String> localExt, List<BaseContent> appendContent) {
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(ext, "ext");
        Intrinsics.checkNotNullParameter(localExt, "localExt");
        Intrinsics.checkNotNullParameter(appendContent, "appendContent");
        this.LIZ = content;
        this.LIZIZ = ext;
        this.LIZJ = localExt;
        this.LIZLLL = appendContent;
    }

    public /* synthetic */ C579520MhP(BaseContent baseContent, Map map, List list, int i) {
        LinkedHashMap linkedHashMap;
        map = (i & 2) != 0 ? new LinkedHashMap() : map;
        if ((i & 4) != 0) {
            linkedHashMap = new LinkedHashMap();
        } else {
            linkedHashMap = null;
        }
        this(baseContent, (Map<String, String>) map, linkedHashMap, (List<BaseContent>) ((i & 8) != 0 ? new ArrayList() : list));
    }
}
