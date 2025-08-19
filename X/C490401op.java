package X;

import com.bytedance.ies.ugc.aweme.commercialize.splash.init.MetaInfoCache;
import com.bytedance.ies.ugc.aweme.commercialize.splash.init.SplashLiveMetaInfoCache$SplashLiveInfo$toStringArray$1;
import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.01op, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C490401op extends MetaInfoCache<C490501oq> {
    public static final C490401op LJ = new C490401op();

    public C490401op() {
        super("splash_live_info");
    }

    public final String[] LIZLLL(Object obj) {
        C490501oq from = (C490501oq) obj;
        Intrinsics.checkNotNullParameter(from, "from");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("live_user_id ");
        sb.append(from.LIZ);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("live_periods ");
        sb2.append(CollectionsKt___CollectionsKt.joinToString$default(from.LIZIZ, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, (SplashLiveMetaInfoCache$SplashLiveInfo$toStringArray$1) new Function1<Pair<? extends Long, ? extends Long>, CharSequence>() { // from class: com.bytedance.ies.ugc.aweme.commercialize.splash.init.SplashLiveMetaInfoCache$SplashLiveInfo$toStringArray$1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ CharSequence invoke(Pair<? extends Long, ? extends Long> pair) {
                Pair<? extends Long, ? extends Long> it = pair;
                Intrinsics.checkNotNullParameter(it, "it");
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append(it.getFirst().longValue());
                sb3.append('-');
                sb3.append(it.getSecond().longValue());
                return StringBuilderCache.release(sb3);
            }
        }, 30, null));
        return new String[]{StringBuilderCache.release(sb), StringBuilderCache.release(sb2)};
    }

    @Override // com.bytedance.ies.ugc.aweme.commercialize.splash.init.MetaInfoCache
    public final C490501oq LIZIZ(String[] array) {
        Intrinsics.checkNotNullParameter(array, "array");
        C490501oq c490501oq = new C490501oq();
        for (String str : array) {
            List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) str, new String[]{" "}, false, 0, 6, (Object) null);
            Object obj = listSplit$default.get(0);
            String str2 = (String) listSplit$default.get(1);
            if (Intrinsics.areEqual(obj, "live_user_id")) {
                c490501oq.LIZ = Long.parseLong(str2);
            } else if (Intrinsics.areEqual(obj, "live_periods")) {
                List listSplit$default2 = StringsKt__StringsKt.split$default((CharSequence) str2, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null);
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listSplit$default2, 10));
                Iterator it = listSplit$default2.iterator();
                while (it.hasNext()) {
                    List listSplit$default3 = StringsKt__StringsKt.split$default((CharSequence) it.next(), new String[]{Constants.ACCEPT_TIME_SEPARATOR_SERVER}, false, 0, 6, (Object) null);
                    arrayList.add(TuplesKt.to(Long.valueOf(Long.parseLong((String) listSplit$default3.get(0))), Long.valueOf(Long.parseLong((String) listSplit$default3.get(1)))));
                }
                c490501oq.LIZIZ = arrayList;
            }
        }
        return c490501oq;
    }
}
