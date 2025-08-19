package X;

import com.ss.android.ugc.aweme.discover.model.SearchAwemeResult;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Fwi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C410650Fwi extends AbstractC1023460cdB<Aweme, SearchAwemeResult> {
    public final List<Aweme> a;

    @Override // X.C0G80
    public final boolean checkParams(Object... params) {
        Intrinsics.checkNotNullParameter(params, "params");
        return true;
    }

    @Override // X.AbstractC1023460cdB
    public final boolean isHasMore() {
        return false;
    }

    @Override // X.AbstractC1023460cdB
    public final void loadMoreList(Object... params) {
        Intrinsics.checkNotNullParameter(params, "params");
    }

    @Override // X.AbstractC1023460cdB
    public final void refreshList(Object... params) {
        Intrinsics.checkNotNullParameter(params, "params");
    }

    @Override // X.AbstractC1023460cdB
    public final List<Aweme> getItems() {
        return this.a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0056  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public C410650Fwi(com.ss.android.ugc.aweme.discover.model.SearchAwemeResult r6) {
        /*
            r5 = this;
            java.lang.String r0 = "searchAwemeResult"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            r5.<init>()
            java.util.List r1 = r6.LIZ()
            if (r1 == 0) goto L56
            java.util.ArrayList r4 = new java.util.ArrayList
            r0 = 10
            int r0 = kotlin.collections.CollectionsKt.collectionSizeOrDefault(r1, r0)
            r4.<init>(r0)
            java.util.Iterator r3 = r1.iterator()
        L1d:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L50
            java.lang.Object r0 = r3.next()
            com.ss.android.ugc.aweme.discover.model.SearchAwemeList r0 = (com.ss.android.ugc.aweme.discover.model.SearchAwemeList) r0
            com.ss.android.ugc.aweme.feed.model.Aweme r2 = r0.LIZ()
            if (r2 == 0) goto L4a
            com.bytedance.android.livesdkapi.depend.model.live.Room r0 = com.ss.android.ugc.aweme.live.utils.AwemeUtilsKt.LIZ(r2)
            if (r0 == 0) goto L48
            long r0 = r0.getId()
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
        L3d:
            java.lang.String r0 = java.lang.String.valueOf(r0)
            r2.setAid(r0)
        L44:
            r4.add(r2)
            goto L1d
        L48:
            r0 = 0
            goto L3d
        L4a:
            com.ss.android.ugc.aweme.feed.model.Aweme r2 = new com.ss.android.ugc.aweme.feed.model.Aweme
            r2.<init>()
            goto L44
        L50:
            java.util.List r0 = kotlin.collections.CollectionsKt.toMutableList(r4)
            if (r0 != 0) goto L5b
        L56:
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
        L5b:
            r5.a = r0
            r5.mData = r6
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C410650Fwi.<init>(com.ss.android.ugc.aweme.discover.model.SearchAwemeResult):void");
    }
}
