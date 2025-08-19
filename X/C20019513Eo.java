package X;

import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.13Eo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20019513Eo extends C20019913Es {
    public static final List<String> LJI = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"==", "!=", "<>", ">=", "<=", ">", "<", "="});
    public static final List<String> LJII = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{">=", "<=", ">", "<"});
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final Number LJFF;

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // X.C20019913Es
    public final boolean LIZ(C19948512ue c19948512ue) {
        Object objLJFF;
        Number numberLIZJ;
        Number numberLIZJ2;
        Number numberLIZJ3;
        Number numberLIZJ4;
        ConcurrentHashMap<String, C20019913Es> concurrentHashMap = C20019713Eq.LIZ;
        String str = this.LIZLLL;
        if (c19948512ue == null || (objLJFF = c19948512ue.LIZIZ(str)) == null) {
            objLJFF = C134Q.b.LJFF(str, null);
        }
        String str2 = this.LIZJ;
        int iHashCode = str2.hashCode();
        if (iHashCode != 1084) {
            if (iHashCode != 1952) {
                if (iHashCode != 1983) {
                    if (iHashCode != 1921) {
                        if (iHashCode != 1922) {
                            switch (iHashCode) {
                                case 60:
                                    if (str2.equals("<") && (numberLIZJ3 = C620002Nf.LIZJ(objLJFF)) != null && this.LJFF != null && numberLIZJ3.doubleValue() < this.LJFF.doubleValue()) {
                                        return true;
                                    }
                                    return false;
                                case 61:
                                    if (!str2.equals("=")) {
                                        return false;
                                    }
                                    break;
                                case BaseNotice.CREATOR /* 62 */:
                                    if (str2.equals(">") && (numberLIZJ4 = C620002Nf.LIZJ(objLJFF)) != null && this.LJFF != null && numberLIZJ4.doubleValue() > this.LJFF.doubleValue()) {
                                        return true;
                                    }
                                    return false;
                                default:
                                    return false;
                            }
                        } else if (!str2.equals("<>")) {
                            return false;
                        }
                    } else {
                        if (str2.equals("<=") && (numberLIZJ2 = C620002Nf.LIZJ(objLJFF)) != null && this.LJFF != null && numberLIZJ2.doubleValue() <= this.LJFF.doubleValue()) {
                            return true;
                        }
                        return false;
                    }
                } else {
                    if (str2.equals(">=") && (numberLIZJ = C620002Nf.LIZJ(objLJFF)) != null && this.LJFF != null && numberLIZJ.doubleValue() >= this.LJFF.doubleValue()) {
                        return true;
                    }
                    return false;
                }
            } else if (!str2.equals("==")) {
                return false;
            }
            String str3 = this.LJ;
            if (objLJFF == null) {
                objLJFF = "null";
            }
            return StringsKt__StringsJVMKt.equals(str3, objLJFF.toString(), true);
        }
        if (!str2.equals("!=")) {
            return false;
        }
        String str4 = this.LJ;
        if (objLJFF == null) {
            objLJFF = "null";
        }
        return true ^ StringsKt__StringsJVMKt.equals(str4, objLJFF.toString(), true);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C20019513Eo(String filter, String op, String name, String value, Number number) {
        super(filter);
        Intrinsics.checkNotNullParameter(filter, "filter");
        Intrinsics.checkNotNullParameter(op, "op");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(value, "value");
        this.LIZJ = op;
        this.LIZLLL = name;
        this.LJ = value;
        this.LJFF = number;
    }
}
