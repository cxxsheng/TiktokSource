package X;

import com.bd.im.model.group.tag.UserTagModel;
import com.ss.android.ugc.aweme.im.sdk.chat.group.model.IMMember;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/* renamed from: X.0Ehf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C375840Ehf {
    public List<? extends IMMember> LIZ;
    public final Map<String, Map<String, UserTagModel>> LIZIZ;

    public C375840Ehf() {
        this(null);
    }

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C375840Ehf) {
            return CheckNpe.checkEqual(((C375840Ehf) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("GroupMemberTagRequestParams$Result:%s,%s", LIZ());
    }

    public C375840Ehf(Object obj) {
        ArrayList arrayList = new ArrayList();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        this.LIZ = arrayList;
        this.LIZIZ = linkedHashMap;
    }
}
