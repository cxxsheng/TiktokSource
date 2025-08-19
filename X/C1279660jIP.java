package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import java.util.ArrayList;
import java.util.Set;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0jIP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1279660jIP {
    public final C1279650jIO LIZ = new C1279650jIO(new InterfaceC1279640jIN() { // from class: X.0jIL
        @Override // X.InterfaceC1279640jIN
        public final void LIZ(int i) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("summon_cache_repo");
            sb.append(i);
            Keva repo = Keva.getRepo(StringBuilderCache.release(sb));
            Set<String> stringSet = repo.getStringSet("key_cached_uid_set", SetsKt__SetsKt.emptySet());
            if (stringSet.size() > 2) {
                Intrinsics.checkNotNull(stringSet);
                String str = "";
                long j = Long.MAX_VALUE;
                for (String str2 : stringSet) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("key_cached_uid_prefix_");
                    sb2.append(str2);
                    long j2 = repo.getLong(StringBuilderCache.release(sb2), 0L);
                    if (j2 <= j) {
                        Intrinsics.checkNotNull(str2);
                        str = str2;
                        j = j2;
                    }
                }
                if (!C1020003s3.LIZIZ(str)) {
                    ArrayList arrayList = new ArrayList();
                    for (Object obj : stringSet) {
                        if (!Intrinsics.areEqual(obj, str)) {
                            arrayList.add(obj);
                        }
                    }
                    repo.storeStringSet("key_cached_uid_set", CollectionsKt___CollectionsKt.toSet(arrayList));
                    C1279600jIJ c1279600jIJ = new C1279600jIJ(str, i);
                    if (c1279600jIJ.LIZIZ.exists()) {
                        try {
                            c1279600jIJ.LIZIZ.delete();
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fri.sum.ca.sum1", "cle1cafi", "java/lang/Exception", ProfileManager.VERSION);
                            CrashlyticsWrapper.log(e.getMessage());
                        }
                    }
                }
            }
        }
    });
}
