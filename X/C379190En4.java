package X;

import com.ss.android.ugc.aweme.usercenter.internal.model.UCTable;
import com.ss.android.ugc.aweme.usercenter.internal.model.api.MixRowData;
import com.ss.android.ugc.aweme.usercenter.model.BaseIdlModel;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0En4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C379190En4 {
    public final UCTable LIZ;

    public C379190En4(UCTable table) {
        Intrinsics.checkNotNullParameter(table, "table");
        this.LIZ = table;
    }

    public static Map LIZJ(Map map) {
        LinkedHashMap linkedHashMap = new LinkedHashMap(MapsKt__MapsJVMKt.mapCapacity(map.size()));
        for (Map.Entry entry : ((LinkedHashMap) map).entrySet()) {
            linkedHashMap.put(entry.getKey(), ((InterfaceC379220En7) entry.getValue()).transferUserRow());
        }
        return linkedHashMap;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Map<String, InterfaceC379220En7> LIZLLL(List<? extends Object> list) {
        AbstractC380560EpH abstractC380560EpH;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj : list) {
            if ((obj instanceof AbstractC380560EpH) && (abstractC380560EpH = (AbstractC380560EpH) obj) != null) {
                InterfaceC379210En6<InterfaceC379220En7, BaseIdlModel, AbstractC380560EpH> interfaceC379210En6LIZJ = this.LIZ.getDelegate().LIZJ();
                InterfaceC379220En7 interfaceC379220En7 = (InterfaceC379220En7) interfaceC379210En6LIZJ.LIZ(interfaceC379210En6LIZJ.LJ(abstractC380560EpH));
                linkedHashMap.put(interfaceC379220En7.getPrimaryKey(), interfaceC379220En7);
            }
        }
        return linkedHashMap;
    }

    public final C379200En5 LIZIZ(List<? extends Object> originDbEntities, List<MixRowData> newSyncRows) {
        String primaryKey;
        InterfaceC379220En7 interfaceC379220En7LIZ;
        C379630Enm c379630EnmTransferUserRow;
        Intrinsics.checkNotNullParameter(originDbEntities, "originDbEntities");
        Intrinsics.checkNotNullParameter(newSyncRows, "newSyncRows");
        Map<String, InterfaceC379220En7> mapLIZLLL = LIZLLL(originDbEntities);
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (MixRowData mixRowData : newSyncRows) {
            BaseIdlModel baseIdlModelLIZJ = C379880EoB.LIZJ(this.LIZ, mixRowData);
            if (baseIdlModelLIZJ == null || (primaryKey = baseIdlModelLIZJ.getPrimaryKey()) == null) {
                primaryKey = "";
            }
            if (mixRowData.getRowOp() == 2 && primaryKey.length() > 0) {
                arrayList.add(primaryKey);
            } else if (mixRowData.getRowOp() == 1 && baseIdlModelLIZJ != null && (interfaceC379220En7LIZ = this.LIZ.getDelegate().LIZJ().LIZ(baseIdlModelLIZJ)) != null && (c379630EnmTransferUserRow = interfaceC379220En7LIZ.transferUserRow()) != null) {
                arrayList2.add(c379630EnmTransferUserRow);
            }
        }
        return new C379200En5(LIZJ(mapLIZLLL), arrayList2, arrayList);
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0040 A[PHI: r3
      0x0040: PHI (r3v9 com.ss.android.ugc.aweme.usercenter.model.BaseIdlModel) = 
      (r3v0 com.ss.android.ugc.aweme.usercenter.model.BaseIdlModel)
      (r3v6 com.ss.android.ugc.aweme.usercenter.model.BaseIdlModel)
      (r3v6 com.ss.android.ugc.aweme.usercenter.model.BaseIdlModel)
     binds: [B:6:0x003d, B:25:0x008e, B:27:0x0094] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.C379200En5 LIZ(java.util.List<? extends java.lang.Object> r10, java.util.List<com.ss.android.ugc.aweme.usercenter.internal.model.UCRowStruct> r11) {
        /*
            r9 = this;
            java.lang.String r0 = "originDbEntities"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            java.lang.String r0 = "newSyncRows"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r0)
            java.util.Map r8 = r9.LIZLLL(r10)
            java.util.ArrayList r5 = new java.util.ArrayList
            r5.<init>()
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            java.util.Iterator r7 = r11.iterator()
        L1c:
            boolean r0 = r7.hasNext()
            if (r0 == 0) goto L97
            java.lang.Object r6 = r7.next()
            com.ss.android.ugc.aweme.usercenter.internal.model.UCRowStruct r6 = (com.ss.android.ugc.aweme.usercenter.internal.model.UCRowStruct) r6
            com.ss.android.ugc.aweme.usercenter.internal.model.UCTable r2 = r9.LIZ
            java.lang.String r0 = "table"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            java.lang.String r0 = "from"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            int[] r1 = X.C379900EoD.LIZ
            int r0 = r2.ordinal()
            r0 = r1[r0]
            r3 = 0
            switch(r0) {
                case 1: goto L8a;
                case 2: goto L85;
                case 3: goto L80;
                case 4: goto L7b;
                case 5: goto L76;
                case 6: goto L71;
                default: goto L40;
            }
        L40:
            java.lang.String r2 = ""
        L42:
            int r1 = r6.getOperationType()
            r0 = 2
            if (r1 != r0) goto L53
            int r0 = r2.length()
            if (r0 <= 0) goto L53
            r5.add(r2)
            goto L1c
        L53:
            if (r3 == 0) goto L1c
            com.ss.android.ugc.aweme.usercenter.internal.model.UCTable r0 = r9.LIZ
            X.0Enx r0 = r0.getDelegate()
            X.0En6 r0 = r0.LIZJ()
            java.lang.Object r0 = r0.LIZ(r3)
            X.0En7 r0 = (X.InterfaceC379220En7) r0
            if (r0 == 0) goto L1c
            X.0Enm r0 = r0.transferUserRow()
            if (r0 == 0) goto L1c
            r4.add(r0)
            goto L1c
        L71:
            com.ss.android.ugc.aweme.usercenter.model.CloseFriendIdlModel r3 = r6.getCloseFriend()
            goto L8e
        L76:
            com.ss.android.ugc.aweme.usercenter.model.ColorRingIdlModel r3 = r6.getColorRing()
            goto L8e
        L7b:
            com.ss.android.ugc.aweme.usercenter.model.BasicUserIdlModel r3 = r6.getBasicUser()
            goto L8e
        L80:
            com.ss.android.ugc.aweme.usercenter.model.FamiliarIdlModel r3 = r6.getFamiliar()
            goto L8e
        L85:
            com.ss.android.ugc.aweme.usercenter.model.table.follow.FollowIdlModel r3 = r6.getFollow()
            goto L8e
        L8a:
            com.ss.android.ugc.aweme.usercenter.model.FriendIdlModel r3 = r6.getFriend()
        L8e:
            if (r3 == 0) goto L40
            java.lang.String r2 = r3.getPrimaryKey()
            if (r2 != 0) goto L42
            goto L40
        L97:
            X.0En5 r1 = new X.0En5
            java.util.Map r0 = LIZJ(r8)
            r1.<init>(r0, r4, r5)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C379190En4.LIZ(java.util.List, java.util.List):X.0En5");
    }
}
