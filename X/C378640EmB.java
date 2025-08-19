package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.bizlogic.imcontact.exp.UCContactForceFullSyncVersion;
import com.ss.android.ugc.aweme.localize.biz.imbizinfo.IMContactMigrateUCExperiments;
import com.ss.android.ugc.aweme.localize.model.LocalizeNetRequestType;
import com.ss.android.ugc.aweme.usercenter.internal.model.UCTable;
import com.ss.android.ugc.aweme.usercenter.model.ApiTable;
import com.ss.android.ugc.aweme.usercenter.model.RequestType;
import com.ss.android.ugc.aweme.usercenter.model.UserCenterResponse;
import com.ss.android.ugc.aweme.usercenter.service.IUCBusinessService;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0EmB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C378640EmB {
    public static final C378640EmB LIZ = new C378640EmB();

    public final Map<String, String> LIZIZ() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        UCTable[] uCTableArrValues = UCTable.values();
        ArrayList arrayList = new ArrayList();
        for (UCTable uCTable : uCTableArrValues) {
            if (uCTable.isSyncEnable() && !uCTable.isMultiSync()) {
                arrayList.add(uCTable);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            UCTable uCTable2 = (UCTable) it.next();
            linkedHashMap.put(uCTable2.getIdlTableName(), C378670EmE.LJ(uCTable2));
        }
        return linkedHashMap;
    }

    public final void LIZ() {
        if (!((Boolean) IMContactMigrateUCExperiments.LIZ.getValue()).booleanValue()) {
            C378330Elg.LIZ("skip clear tableMeta, not hit exp");
            return;
        }
        String value = (String) UCContactForceFullSyncVersion.LIZ.getValue();
        Intrinsics.checkNotNull(value);
        if (StringsKt__StringsKt.isBlank(value)) {
            C378330Elg.LIZ("skip clear tableMeta, version empty");
            return;
        }
        String string = C378250ElY.LIZ().getString("last_force_full_sync_version", "");
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        if (Intrinsics.areEqual(value, string)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("skip clear tableMeta, version:");
            sb.append(value);
            sb.append(" already deal");
            C378330Elg.LIZ(StringBuilderCache.release(sb));
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("hit exp, clear tableMeta, version:");
        sb2.append(value);
        C378330Elg.LIZ(StringBuilderCache.release(sb2));
        Iterator it = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"follow", "user", "im_biz_info"}).iterator();
        while (it.hasNext()) {
            C378490Elw.LIZIZ.LIZIZ().LIZ((String) it.next());
        }
        Intrinsics.checkNotNullParameter(value, "value");
        C378250ElY.LIZ().storeString("last_force_full_sync_version", value);
    }

    public final void LIZLLL(LocalizeNetRequestType type, Map<String, Object> params) {
        RequestType requestType;
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(params, "params");
        int i = C377250Ejw.LIZ[type.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i == 4) {
                        requestType = RequestType.Report;
                    } else {
                        throw new NoWhenBranchMatchedException();
                    }
                } else {
                    requestType = RequestType.Sync;
                }
            } else {
                requestType = RequestType.Plan;
            }
        } else {
            requestType = RequestType.Get;
        }
        UCTable.Companion.getClass();
        Iterator it = ((ArrayList) C376460Eif.LIZ()).iterator();
        while (it.hasNext()) {
            IUCBusinessService iUCBusinessServiceLIZ = C379000Eml.LIZ((UCTable) it.next());
            if (iUCBusinessServiceLIZ != null) {
                iUCBusinessServiceLIZ.LIZ(requestType, params);
            }
        }
    }

    public final Object LIZJ(Class<?> entityClass, String table) {
        InterfaceC377530EkO interfaceC377530EkOLIZ;
        Intrinsics.checkNotNullParameter(entityClass, "entityClass");
        Intrinsics.checkNotNullParameter(table, "table");
        C381700Er7 c381700Er7 = C381700Er7.LIZIZ;
        ApiTable apiTableLJIJJ = c381700Er7.LJIJJ(table);
        if (apiTableLJIJJ == null) {
            Object objCreateFailure = ResultKt.createFailure(new RuntimeException("table not found"));
            Result.m1866constructorimpl(objCreateFailure);
            return objCreateFailure;
        }
        if (!c381700Er7.LJIIJJI(apiTableLJIJJ)) {
            Object objCreateFailure2 = ResultKt.createFailure(new RuntimeException(table.concat(" not sync")));
            Result.m1866constructorimpl(objCreateFailure2);
            return objCreateFailure2;
        }
        C379460EnV c379460EnVLIZ = C379470EnW.LIZ();
        c379460EnVLIZ.LJ = true;
        UserCenterResponse<List<C379630Enm>> userCenterResponse = c381700Er7.LIZJ(apiTableLJIJJ, c379460EnVLIZ).get();
        if (userCenterResponse.isSuccess()) {
            try {
                List<C379630Enm> result = userCenterResponse.getResult();
                if (result == null) {
                    result = CollectionsKt__CollectionsKt.emptyList();
                }
                InterfaceC378530Em0 interfaceC378530Em0LIZ = C378500Elx.LIZ(entityClass);
                if (interfaceC378530Em0LIZ != null) {
                    ArrayList arrayList = new ArrayList();
                    for (C379630Enm c379630Enm : result) {
                        InterfaceC378660EmD interfaceC378660EmDLIZIZ = interfaceC378530Em0LIZ.LIZIZ();
                        if (interfaceC378660EmDLIZIZ != null) {
                            interfaceC377530EkOLIZ = interfaceC378660EmDLIZIZ.LIZ(c379630Enm);
                        } else {
                            interfaceC377530EkOLIZ = null;
                        }
                        if (interfaceC377530EkOLIZ != null) {
                            arrayList.add(interfaceC377530EkOLIZ);
                        }
                    }
                    String str = "";
                    if (!arrayList.isEmpty()) {
                        Keva kevaLIZ = C378670EmE.LIZ();
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("meta_");
                        sb.append(table);
                        String string = kevaLIZ.getString(StringBuilderCache.release(sb), "");
                        if (string != null) {
                            str = string;
                        }
                    }
                    C376700Ej3 c376700Ej3 = new C376700Ej3(str, arrayList);
                    Result.m1866constructorimpl(c376700Ej3);
                    return c376700Ej3;
                }
                throw new RuntimeException(table.concat(" service not found"));
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.localize.LocalizeCompatServiceImpl", "loadTableDataForMigrate-gIAlu-s", "java/lang/Throwable", ProfileManager.VERSION);
                Object objCreateFailure3 = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure3);
                return objCreateFailure3;
            }
        }
        Object objCreateFailure4 = ResultKt.createFailure(new RuntimeException("query old data failed"));
        Result.m1866constructorimpl(objCreateFailure4);
        return objCreateFailure4;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0109  */
    /* JADX WARN: Type inference failed for: r0v38, types: [X.0Eo0] */
    /* JADX WARN: Type inference failed for: r3v0, types: [java.util.List<java.lang.String>] */
    /* JADX WARN: Type inference failed for: r3v1, types: [java.util.Collection, java.util.List] */
    /* JADX WARN: Type inference failed for: r3v4, types: [java.util.ArrayList] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.Map<java.lang.String, java.lang.Boolean> LJ(java.util.Map<java.lang.String, X.C377330Ek4> r17, X.C377860Ekv r18) {
        /*
            Method dump skipped, instructions count: 389
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C378640EmB.LJ(java.util.Map, X.0Ekv):java.util.Map");
    }
}
