package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.material.VideoCutDetailApi;
import com.ss.android.ugc.aweme.material.VideoCutDetailUtils;
import com.ss.android.ugc.aweme.material.model.MaterialStruct;
import com.ss.android.ugc.aweme.utils.DateUtils;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Objects;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kTX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1325000kTX extends AbstractC1325470kUI<C427501eg> {
    public final int c;

    public C1325000kTX() {
        super(0, 0);
        this.c = 20;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC1023460cdB
    public final boolean isHasMore() {
        T t2 = this.mData;
        if (t2 == 0) {
            return false;
        }
        return ((C427501eg) t2).LIZIZ();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC1023460cdB
    public final List<MaterialStruct> getItems() {
        List<C1325190kTq> listLIZJ;
        C427501eg c427501eg = (C427501eg) this.mData;
        if (c427501eg != null && (listLIZJ = c427501eg.LIZJ()) != null) {
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLIZJ, 10));
            for (C1325190kTq c1325190kTq : listLIZJ) {
                Intrinsics.checkNotNullParameter(c1325190kTq, "<this>");
                arrayList.add(new MaterialStruct(String.valueOf(c1325190kTq.LJIIIZ()), Long.valueOf(c1325190kTq.LJI()), Long.valueOf(c1325190kTq.LJIJJLI()), c1325190kTq.LJIL(), c1325190kTq.LJIJJ(), c1325190kTq.LIZ(), c1325190kTq.LIZJ(), null, Long.valueOf(c1325190kTq.LJIIJ()), 0, false, -1, null, null, c1325190kTq.LJIJ(), c1325190kTq.LIZLLL()));
            }
            List<MaterialStruct> mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList);
            if (mutableList != null) {
                return mutableList;
            }
        }
        return new ArrayList();
    }

    @Override // X.AbstractC1325470kUI
    public final boolean LJIIJJI(Object obj) {
        return obj instanceof C1325020kTZ;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v5, types: [X.0kTd] */
    @Override // X.AbstractC1325470kUI
    public final C427501eg LJIILL(C1325110kTi param) {
        Intrinsics.checkNotNullParameter(param, "param");
        C1325020kTZ c1325020kTZ = (C1325020kTZ) param;
        C1325050kTc c1325050kTc = VideoCutDetailApi.LIZ;
        final String activityName = c1325020kTZ.LJI;
        final String cursor = c1325020kTZ.LJ;
        final int i = c1325020kTZ.LJFF;
        final String cutSameSdkVersion = param.LIZ;
        c1325050kTc.getClass();
        Intrinsics.checkNotNullParameter(activityName, "activityName");
        Intrinsics.checkNotNullParameter(cursor, "cursor");
        Intrinsics.checkNotNullParameter(cutSameSdkVersion, "cutSameSdkVersion");
        return C1325050kTc.LIZIZ.getLVTaskTemplates(new Object(activityName, cursor, i, cutSameSdkVersion) { // from class: X.0kTd

            @SerializedName("activity_name")
            public final String LIZ;

            @SerializedName("cursor")
            public final String LIZIZ;

            @SerializedName("limit")
            public final int LIZJ;

            @SerializedName("cut_same_sdk_version")
            public final String LIZLLL;

            public final Object[] LIZ() {
                return new Object[]{this.LIZ, this.LIZIZ, Integer.valueOf(this.LIZJ), this.LIZLLL};
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (obj instanceof C1325060kTd) {
                    return CheckNpe.checkEqual(((C1325060kTd) obj).LIZ(), LIZ());
                }
                return false;
            }

            public final int hashCode() {
                return Objects.hash(LIZ());
            }

            public final String toString() {
                return CheckNpe.toStringFormat("LVTaskRequest:%s,%s,%s,%s", LIZ());
            }

            {
                Intrinsics.checkNotNullParameter(activityName, "activityName");
                Intrinsics.checkNotNullParameter(cursor, "cursor");
                Intrinsics.checkNotNullParameter(cutSameSdkVersion, "cutSameSdkVersion");
                this.LIZ = activityName;
                this.LIZIZ = cursor;
                this.LIZJ = i;
                this.LIZLLL = cutSameSdkVersion;
            }
        }).get().LIZ();
    }

    public final C1325020kTZ LJIIZILJ(String activityName) {
        Intrinsics.checkNotNullParameter(activityName, "activityName");
        String strLIZIZ = C1324910kTO.LIZIZ();
        Lazy lazy = VideoCutDetailUtils.LIZIZ;
        String string = "0";
        if (DateUtils.isSameDay(VideoCutDetailUtils.LJIIIIZZ().getLong("key_cursor_time", 0L))) {
            string = VideoCutDetailUtils.LJIIIIZZ().getString("key_cursor", "0");
            Intrinsics.checkNotNull(string);
        }
        return new C1325020kTZ(strLIZIZ, string, this.c, activityName);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00a0  */
    /* JADX WARN: Type inference failed for: r11v1, types: [T, X.01eg, java.lang.Object] */
    @Override // X.C0G80
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void handleData(java.lang.Object r11) {
        /*
            r10 = this;
            X.01eg r11 = (X.C427501eg) r11
            if (r11 == 0) goto L41
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "handleData "
            r1.append(r0)
            r1.append(r11)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r2 = 4
            java.lang.String r0 = "LvTaskMaterialDetailModel"
            com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper.log(r2, r0, r1)
            int r1 = r10.mListQueryType
            r0 = 1
            if (r1 != r0) goto L42
            r10.mData = r11
        L21:
            java.lang.String r2 = r11.LIZ()
            if (r2 != 0) goto L29
            java.lang.String r2 = "0"
        L29:
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.material.VideoCutDetailUtils.LIZIZ
            com.bytedance.keva.Keva r1 = com.ss.android.ugc.aweme.material.VideoCutDetailUtils.LJIIIIZZ()
            java.lang.String r0 = "key_cursor"
            r1.storeString(r0, r2)
            com.bytedance.keva.Keva r3 = com.ss.android.ugc.aweme.material.VideoCutDetailUtils.LJIIIIZZ()
            java.lang.String r2 = "key_cursor_time"
            long r0 = java.lang.System.currentTimeMillis()
            r3.storeLong(r2, r0)
        L41:
            return
        L42:
            if (r1 != r2) goto L21
            java.util.List r0 = r11.LIZJ()
            if (r0 == 0) goto La0
            java.util.ArrayList r8 = new java.util.ArrayList
            r8.<init>()
            java.util.Iterator r9 = r0.iterator()
        L53:
            boolean r0 = r9.hasNext()
            if (r0 == 0) goto L9a
            java.lang.Object r7 = r9.next()
            r6 = r7
            X.0kTq r6 = (X.C1325190kTq) r6
            T r0 = r10.mData
            X.01eg r0 = (X.C427501eg) r0
            if (r0 == 0) goto L79
            java.util.List r1 = r0.LIZJ()
            if (r1 == 0) goto L79
            boolean r0 = r1 instanceof java.util.Collection
            if (r0 == 0) goto L7d
            r0 = r1
            java.util.Collection r0 = (java.util.Collection) r0
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L7d
        L79:
            r8.add(r7)
            goto L53
        L7d:
            java.util.Iterator r5 = r1.iterator()
        L81:
            boolean r0 = r5.hasNext()
            if (r0 == 0) goto L79
            java.lang.Object r0 = r5.next()
            X.0kTq r0 = (X.C1325190kTq) r0
            long r3 = r0.LJIIIZ()
            long r1 = r6.LJIIIZ()
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 != 0) goto L81
            goto L53
        L9a:
            java.util.List r0 = kotlin.collections.CollectionsKt.toMutableList(r8)
            if (r0 != 0) goto La5
        La0:
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
        La5:
            r11.LJ(r0)
            T r1 = r10.mData
            X.01eg r1 = (X.C427501eg) r1
            boolean r0 = r11.LIZIZ()
            r1.LIZLLL(r0)
            java.util.List r0 = r1.LIZJ()
            if (r0 != 0) goto Lbe
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
        Lbe:
            r1.LJ(r0)
            java.util.List r1 = r1.LIZJ()
            if (r1 == 0) goto L21
            java.util.List r0 = r11.LIZJ()
            if (r0 != 0) goto Ld1
            java.util.List r0 = kotlin.collections.CollectionsKt.emptyList()
        Ld1:
            r1.addAll(r0)
            goto L21
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1325000kTX.handleData(java.lang.Object):void");
    }
}
