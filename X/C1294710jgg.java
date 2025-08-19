package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Locale;

/* renamed from: X.0jgg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1294710jgg implements InterfaceC2219881Bnj {
    public static final Locale[] LIZIZ = new Locale[0];
    public final Locale[] LIZ;

    @Override // X.InterfaceC2219881Bnj
    public final Object LIZ() {
        return null;
    }

    @Override // X.InterfaceC2219881Bnj
    public final Locale get() {
        Locale[] localeArr = this.LIZ;
        if (localeArr.length > 0) {
            return localeArr[0];
        }
        return null;
    }

    @Override // X.InterfaceC2219881Bnj
    public final boolean isEmpty() {
        if (this.LIZ.length == 0) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = 1;
        for (Locale locale : this.LIZ) {
            iHashCode = (iHashCode * 31) + locale.hashCode();
        }
        return iHashCode;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("[");
        int i = 0;
        while (true) {
            Locale[] localeArr = this.LIZ;
            if (i < localeArr.length) {
                sb.append(localeArr[i]);
                if (i < this.LIZ.length - 1) {
                    sb.append(',');
                }
                i++;
            } else {
                sb.append("]");
                return sb.toString();
            }
        }
    }

    static {
        new Locale("en", "XA");
        new Locale("ar", "XB");
        String[] strArrSplit = "en-Latn".split(Constants.ACCEPT_TIME_SEPARATOR_SERVER, -1);
        if (strArrSplit.length > 2) {
            new Locale(strArrSplit[0], strArrSplit[1], strArrSplit[2]);
            return;
        }
        if (strArrSplit.length > 1) {
            new Locale(strArrSplit[0], strArrSplit[1]);
            return;
        }
        if (strArrSplit.length == 1) {
            new Locale(strArrSplit[0]);
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Can not parse language tag: [");
        sb.append("en-Latn");
        sb.append("]");
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C1294710jgg)) {
            return false;
        }
        Locale[] localeArr = ((C1294710jgg) obj).LIZ;
        if (this.LIZ.length != localeArr.length) {
            return false;
        }
        int i = 0;
        while (true) {
            Locale[] localeArr2 = this.LIZ;
            if (i >= localeArr2.length) {
                return true;
            }
            if (!localeArr2[i].equals(localeArr[i])) {
                return false;
            }
            i++;
        }
    }

    public C1294710jgg(Locale... localeArr) {
        if (localeArr.length == 0) {
            this.LIZ = LIZIZ;
            return;
        }
        ArrayList arrayList = new ArrayList();
        HashSet hashSet = new HashSet();
        for (int i = 0; i < localeArr.length; i++) {
            Locale locale = localeArr[i];
            if (locale != null) {
                if (!hashSet.contains(locale)) {
                    Locale locale2 = (Locale) locale.clone();
                    arrayList.add(locale2);
                    locale2.getLanguage();
                    String country = locale2.getCountry();
                    if (country != null && !country.isEmpty()) {
                        locale2.getCountry();
                    }
                    hashSet.add(locale2);
                }
            } else {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("list[");
                sb.append(i);
                sb.append("] is null");
                throw new NullPointerException(StringBuilderCache.release(sb));
            }
        }
        this.LIZ = (Locale[]) arrayList.toArray(new Locale[0]);
    }
}
