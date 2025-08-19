package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.common.frequency.KevaStorageImpl;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.01Yo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C394701Yo {
    public static final KevaStorageImpl LIZ = new KevaStorageImpl("beat_biz_other_profile_login_guide");

    public static List LIZ() {
        boolean z;
        List listListOf;
        Object objCreateFailure;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("did");
        sb.append("_one_day_max_count_");
        String strRelease = StringBuilderCache.release(sb);
        KevaStorageImpl kevaStorageImpl = LIZ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(strRelease);
        sb2.append("trigger_time_list");
        String key = StringBuilderCache.release(sb2);
        Intrinsics.checkNotNullParameter(kevaStorageImpl, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        String string = kevaStorageImpl.getString(key);
        if (string.length() > 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            listListOf = StringsKt__StringsKt.split$default((CharSequence) string, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null);
        } else {
            listListOf = CollectionsKt__CollectionsJVMKt.listOf(string);
        }
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listListOf, 10));
        Iterator it = listListOf.iterator();
        while (it.hasNext()) {
            try {
                objCreateFailure = Long.valueOf(Long.parseLong((String) it.next()));
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.biz1.log4.oth7.oth8", "gtiliinoneday", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                objCreateFailure = null;
            }
            arrayList.add(objCreateFailure);
        }
        return CollectionsKt___CollectionsKt.filterNotNull(arrayList);
    }
}
