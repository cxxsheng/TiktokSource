package X;

import java.util.Map;

/* renamed from: X.1Dq6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2272311Dq6 implements Map.Entry<String, String>, Cloneable {
    public final String a;
    public String b;
    public final C2272321Dq7 c;

    @Override // java.util.Map.Entry
    public final String getKey() {
        return this.a;
    }

    @Override // java.util.Map.Entry
    public final String getValue() {
        return this.b;
    }

    public final Object clone() {
        try {
            return super.clone();
        } catch (CloneNotSupportedException e) {
            throw new RuntimeException(e);
        }
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        int iHashCode;
        String str = this.a;
        int iHashCode2 = 0;
        if (str != null) {
            iHashCode = str.hashCode();
        } else {
            iHashCode = 0;
        }
        int i = iHashCode * 31;
        String str2 = this.b;
        if (str2 != null) {
            iHashCode2 = str2.hashCode();
        }
        return i + iHashCode2;
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C2272311Dq6.class != obj.getClass()) {
            return false;
        }
        C2272311Dq6 c2272311Dq6 = (C2272311Dq6) obj;
        String str = this.a;
        if (str != null) {
            if (!str.equals(c2272311Dq6.a)) {
                return false;
            }
        } else if (c2272311Dq6.a != null) {
            return false;
        }
        String str2 = this.b;
        String str3 = c2272311Dq6.b;
        if (str2 != null) {
            return str2.equals(str3);
        }
        if (str3 == null) {
            return true;
        }
        return false;
    }

    @Override // java.util.Map.Entry
    public final String setValue(String str) {
        String str2;
        int iLIZ;
        String str3 = str;
        C2272321Dq7 c2272321Dq7 = this.c;
        int iLIZ2 = c2272321Dq7.LIZ(this.a);
        if (iLIZ2 == -1 || (str2 = c2272321Dq7.c[iLIZ2]) == null) {
            str2 = "";
        }
        C2272321Dq7 c2272321Dq72 = this.c;
        if (c2272321Dq72 != null && (iLIZ = c2272321Dq72.LIZ(this.a)) != -1) {
            this.c.c[iLIZ] = str3;
        }
        this.b = str3;
        return str2;
    }

    public C2272311Dq6(String str, String str2, C2272321Dq7 c2272321Dq7) {
        if (str != null) {
            this.a = str.trim();
            if (str.length() != 0) {
                this.b = str2;
                this.c = c2272321Dq7;
                return;
            }
            throw new IllegalArgumentException("String must not be empty");
        }
        throw new IllegalArgumentException("Object must not be null");
    }
}
