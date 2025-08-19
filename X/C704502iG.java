package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.02iG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C704502iG {
    public static final /* synthetic */ KProperty<Object>[] LIZLLL;
    public final int LIZ;
    public final long LIZIZ;
    public final C704302iE LIZJ;

    static {
        MutablePropertyReference1Impl mutablePropertyReference1Impl = new MutablePropertyReference1Impl(C704502iG.class, "triggerList", "getTriggerList()Ljava/lang/String;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl);
        LIZLLL = new KProperty[]{mutablePropertyReference1Impl};
    }

    public final List<Long> LIZ() {
        long jLongValue;
        List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) this.LIZJ.LIZ(LIZLLL[0]), new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null);
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listSplit$default, 10));
        Iterator it = listSplit$default.iterator();
        while (it.hasNext()) {
            Long longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull((String) it.next());
            if (longOrNull != null) {
                jLongValue = longOrNull.longValue();
            } else {
                jLongValue = 0;
            }
            arrayList.add(Long.valueOf(jLongValue));
        }
        return arrayList;
    }

    public final boolean LIZIZ() {
        int i;
        List<Long> listLIZ = LIZ();
        long jCurrentTimeMillis = System.currentTimeMillis();
        ArrayList arrayList = (ArrayList) listLIZ;
        if (arrayList.isEmpty()) {
            i = 0;
        } else {
            Iterator it = arrayList.iterator();
            i = 0;
            while (it.hasNext()) {
                long jLongValue = ((Number) it.next()).longValue();
                long j = this.LIZIZ;
                if (j == -1 || jLongValue > jCurrentTimeMillis - j) {
                    i++;
                    if (i < 0) {
                        CollectionsKt__CollectionsKt.throwCountOverflow();
                    }
                }
            }
        }
        if (i >= this.LIZ) {
            return true;
        }
        return false;
    }

    public final void LIZJ() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        List<Long> listLIZ = LIZ();
        ArrayList arrayList = (ArrayList) listLIZ;
        if (arrayList.size() >= 30) {
            listLIZ = arrayList.subList(arrayList.size() - 30, arrayList.size());
        }
        List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) listLIZ);
        mutableList.add(Long.valueOf(jCurrentTimeMillis));
        this.LIZJ.LIZIZ(this, LIZLLL[0], CollectionsKt___CollectionsKt.joinToString$default(mutableList, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null));
    }

    public C704502iG(String ruleId, int i, long j) {
        Intrinsics.checkNotNullParameter(ruleId, "ruleId");
        this.LIZ = i;
        this.LIZIZ = j;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("count_of_period_");
        sb.append(ruleId);
        sb.append(AccountProxyService.userService().getCurUserId());
        this.LIZJ = new C704302iE("frequency_judgment", StringBuilderCache.release(sb), String.class, 0, 24);
    }
}
