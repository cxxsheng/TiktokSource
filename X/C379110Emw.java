package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.usercenter.internal.logic.UCReportManager;
import com.ss.android.ugc.aweme.usercenter.internal.model.UCTable;
import com.ss.android.ugc.aweme.usercenter.internal.sync.UCDataSyncManager;
import com.ss.android.ugc.aweme.usercenter.internal.sync.UCMultiSyncManager;
import com.ss.android.ugc.aweme.usercenter.internal.utils.UserCenterUtils;
import com.ss.android.ugc.aweme.usercenter.model.RequestSource;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Emw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C379110Emw {
    public static void LIZ(String str) {
        List<String> listLIZ;
        Intrinsics.checkNotNullParameter(str, "str");
        C378490Elw.LIZIZ.initService().LJ(str);
        if (!UserCenterUtils.LIZ()) {
            C379350EnK.LIZIZ("onReceive wsData, skip");
            return;
        }
        C379130Emy c379130Emy = (C379130Emy) GsonUtil.fromJson(str, C379130Emy.class);
        C379120Emx c379120EmxLIZIZ = c379130Emy.LIZIZ();
        if (c379120EmxLIZIZ != null) {
            listLIZ = c379120EmxLIZIZ.LIZ();
        } else {
            listLIZ = null;
        }
        if (c379130Emy.LIZ() == 1) {
            if (listLIZ != null && !listLIZ.isEmpty()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onReceive wsData, sync command, ");
                sb.append(listLIZ);
                UserCenterUtils.LJFF(StringBuilderCache.release(sb));
                boolean z = UCDataSyncManager.LIZ;
                UCDataSyncManager.LIZLLL(RequestSource.FRONTIER, listLIZ, null);
                return;
            }
            return;
        }
        if (c379130Emy.LIZ() == 2) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("onReceive wsData, report command, ");
            sb2.append(listLIZ);
            UserCenterUtils.LJFF(StringBuilderCache.release(sb2));
            if (listLIZ == null || listLIZ.isEmpty()) {
                return;
            }
            ArrayList arrayList = new ArrayList();
            for (String str2 : listLIZ) {
                UCTable.Companion.getClass();
                UCTable uCTableLIZIZ = C376460Eif.LIZIZ(str2);
                if (uCTableLIZIZ != null) {
                    arrayList.add(uCTableLIZIZ);
                }
            }
            ArrayList arrayList2 = new ArrayList();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                Object next = it.next();
                if (((UCTable) next).isSyncEnable()) {
                    arrayList2.add(next);
                }
            }
            UCReportManager.LIZ.getClass();
            UCReportManager.LJ(arrayList2);
            return;
        }
        if (c379130Emy.LIZ() == 3) {
            C379350EnK.LIZIZ("onReceive wsData, sync mix");
            boolean z2 = UCDataSyncManager.LIZ;
            RequestSource source = RequestSource.FRONTIER;
            Intrinsics.checkNotNullParameter(source, "source");
            UCMultiSyncManager.LIZ(new C379280EnD(source));
            return;
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("onReceive wsData, not supported command: ");
        sb3.append(c379130Emy.LIZ());
        UserCenterUtils.LJFF(StringBuilderCache.release(sb3));
    }
}
