package X;

import com.ss.android.ugc.aweme.localize.service.integrate.database.LocalizeColumnType;

/* renamed from: X.0ElT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C378200ElT {
    public static final /* synthetic */ int LIZJ = 0;
    public final Object LIZ;
    public final LocalizeColumnType LIZIZ;

    public final Integer LIZ() {
        Long l;
        Object obj = this.LIZ;
        if (!(obj instanceof Long) || (l = (Long) obj) == null) {
            return null;
        }
        return Integer.valueOf((int) l.longValue());
    }

    public final String LIZIZ() {
        String str;
        Object obj = this.LIZ;
        if (obj == null) {
            return null;
        }
        if (!(obj instanceof String) || (str = (String) obj) == null) {
            return obj.toString();
        }
        return str;
    }

    public C378200ElT(Object obj, LocalizeColumnType localizeColumnType) {
        this.LIZ = obj;
        this.LIZIZ = localizeColumnType;
    }
}
