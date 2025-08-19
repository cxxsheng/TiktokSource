package X;

import O.O;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.specact.utils.SpecActUtilImpl;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0eqj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1108740eqj {
    public static final Map<String, C1108740eqj> LIZJ = new ConcurrentHashMap();
    public final String LIZ;
    public final List<C1108700eqf> LIZIZ;

    public static long LIZ() {
        long serverTime = SpecActUtilImpl.LIZIZ().getServerTime() * 1000;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getCurrentServerTime() called, currentMills = ");
        sb.append(serverTime);
        CrashlyticsWrapper.log(4, "UndertakeBizFreqController", StringBuilderCache.release(sb));
        return serverTime;
    }

    public C1108740eqj(String bizId) {
        Collection<? extends C1108700eqf> arrayList;
        Intrinsics.checkNotNullParameter(bizId, "bizId");
        this.LIZ = bizId;
        List<C1108700eqf> listSynchronizedList = Collections.synchronizedList(new ArrayList());
        Intrinsics.checkNotNullExpressionValue(listSynchronizedList, "synchronizedList(...)");
        this.LIZIZ = listSynchronizedList;
        C1108620eqX c1108620eqX = C1108620eqX.LIZ;
        String str = String.format("%s_undertake_shown_record", Arrays.copyOf(new Object[]{bizId}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        String string = C1108620eqX.LIZJ.getString(str, "[]");
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        CrashlyticsWrapper.log(4, "UndertakeBizFreqController", O.C("getUndertakeShownRecordList() called with: bizId = ", bizId, ", undertakeShownRecordListStr=", string));
        try {
            arrayList = (List) new Gson().fromJson(string, new TypeToken<List<? extends C1108700eqf>>() { // from class: X.0eqk
            }.getType());
            if (arrayList == null) {
                arrayList = new ArrayList<>();
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.ug.leg.und1.ugu1", "gundsho7recli", "java/lang/Throwable", ProfileManager.VERSION);
            arrayList = new ArrayList<>();
        }
        listSynchronizedList.addAll(arrayList);
    }
}
