package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0arO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C955390arO {
    public static final String LIZ(C946090acO c946090acO) {
        Intrinsics.checkNotNullParameter(c946090acO, "<this>");
        int i = c946090acO.LIZ;
        if (i != 15) {
            if (i != 16) {
                switch (i) {
                    case 0:
                        return "follow";
                    case 1:
                        return "fans_group";
                    case 2:
                        return "at";
                    case 3:
                        return "report";
                    case 4:
                        return "manage";
                    case 5:
                        return "mute";
                    case 6:
                        return "to_other_anchor";
                    case 7:
                        return "secondary_follow";
                    case 8:
                        return "flash_sale";
                    case 9:
                        return "block";
                    case 10:
                        return "profile_setting";
                    case 11:
                        return "personal_center";
                    default:
                        return null;
                }
            }
            return "group_manage";
        }
        return "create_group";
    }
}
