package X;

import com.ss.android.ugc.aweme.localize.common.utils.LocalizeUtils;
import com.ss.android.ugc.aweme.localize.core.access.TableConfigHelper;
import com.ss.android.ugc.aweme.localize.service.tabledefine.ILocalizeTableDefineService;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0EjI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C376850EjI {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZIZ(String tableName) {
        Intrinsics.checkNotNullParameter(tableName, "tableName");
        return C376790EjC.LJFF(tableName);
    }

    public static boolean LIZJ(String tableName) {
        ILocalizeTableDefineService iLocalizeTableDefineServiceLIZ;
        Intrinsics.checkNotNullParameter(tableName, "tableName");
        if (!LocalizeUtils.LIZJ() || (iLocalizeTableDefineServiceLIZ = TableConfigHelper.LIZ(tableName)) == null || !iLocalizeTableDefineServiceLIZ.isEnable()) {
            return false;
        }
        return true;
    }

    public static boolean LIZ(String str, boolean z) {
        if (z && !LocalizeUtils.LIZJ()) {
            return false;
        }
        Lazy lazy = TableConfigHelper.LIZ;
        if (str == null) {
            str = "";
        }
        ILocalizeTableDefineService iLocalizeTableDefineServiceLIZ = TableConfigHelper.LIZ(str);
        if (iLocalizeTableDefineServiceLIZ == null || !iLocalizeTableDefineServiceLIZ.isEnable()) {
            return false;
        }
        return true;
    }
}
