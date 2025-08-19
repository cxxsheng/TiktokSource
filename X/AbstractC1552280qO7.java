package X;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0qO7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public abstract class AbstractC1552280qO7 {
    public final int LIZ = 10;
    public final int LIZIZ = 3;
    public final HashSet<String> LIZJ = SetsKt__SetsKt.hashSetOf("js", "css");
    public final List<String> LIZLLL = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"fetch", "x.request", "__prefetch"});
    public C1552340qOD LJ;
    public final List<C1552340qOD> LJFF;
    public final Object LJI;

    public abstract boolean LIZ(C1103410ei8 c1103410ei8);

    public abstract void LIZLLL(C1103410ei8 c1103410ei8);

    public abstract void LJ(long j, JSONObject jSONObject);

    public AbstractC1552280qO7() {
        List<C1552340qOD> listSynchronizedList = Collections.synchronizedList(new ArrayList());
        Intrinsics.checkNotNullExpressionValue(listSynchronizedList, "synchronizedList(ArrayList<SubPerf>())");
        this.LJFF = listSynchronizedList;
        this.LJI = new Object();
    }

    public final void LIZJ(C1552340qOD data) {
        Intrinsics.checkNotNullParameter(data, "data");
        if (this.LJ == null) {
            this.LJ = data;
        }
        if (this.LJFF.size() < this.LIZ) {
            this.LJFF.add(data);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0156  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static org.json.JSONObject LIZIZ(java.lang.String r17, org.json.JSONObject r18) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 357
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.AbstractC1552280qO7.LIZIZ(java.lang.String, org.json.JSONObject):org.json.JSONObject");
    }
}
