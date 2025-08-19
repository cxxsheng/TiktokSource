package X;

import com.bd.im.model.group.tag.TagItem;
import com.bd.im.model.group.tag.UserTagModel;
import com.ss.android.ugc.aweme.im.sdk.chat.group.model.IMMember;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/* renamed from: X.0vVl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1749220vVl {
    public boolean LIZ;
    public List<IMMember> LIZIZ;
    public Map<String, Map<String, UserTagModel>> LIZJ;
    public Map<String, TagItem> LIZLLL;

    public C1749220vVl() {
        this(0);
    }

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), this.LIZIZ, this.LIZJ, this.LIZLLL};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1749220vVl) {
            return CheckNpe.checkEqual(((C1749220vVl) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("DataResult:%s,%s,%s,%s", LIZ());
    }

    public C1749220vVl(int i) {
        ArrayList arrayList = new ArrayList();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        this.LIZ = true;
        this.LIZIZ = arrayList;
        this.LIZJ = linkedHashMap;
        this.LIZLLL = linkedHashMap2;
    }
}
