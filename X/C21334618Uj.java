package X;

import com.bytedance.ies.ugc.aweme.commercialize.splash.init.MetaInfoCache;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.18Uj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21334618Uj extends MetaInfoCache<C21334818Ul> {
    public C21334618Uj() {
        super("splash_ad_app_session_info");
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    @Override // com.bytedance.ies.ugc.aweme.commercialize.splash.init.MetaInfoCache
    public final C21334818Ul LIZIZ(String[] array) {
        Intrinsics.checkNotNullParameter(array, "array");
        C21334818Ul c21334818Ul = new C21334818Ul();
        for (String str : array) {
            List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) str, new String[]{" "}, false, 0, 6, (Object) null);
            String str2 = (String) listSplit$default.get(0);
            String str3 = (String) listSplit$default.get(1);
            switch (str2.hashCode()) {
                case -2109942246:
                    if (str2.equals("is_hot_launch")) {
                        c21334818Ul.LIZJ = Integer.parseInt(str3);
                        break;
                    } else {
                        break;
                    }
                case -2080950494:
                    if (str2.equals("exit_method")) {
                        c21334818Ul.LIZIZ = str3;
                        break;
                    } else {
                        break;
                    }
                case -1170549762:
                    if (str2.equals("splash_ad_type")) {
                        c21334818Ul.LIZ = Integer.parseInt(str3);
                        break;
                    } else {
                        break;
                    }
                case -933257828:
                    if (str2.equals("SplashLiveMetaInfoCache")) {
                        c21334818Ul.LIZLLL = Long.parseLong(str3);
                        break;
                    } else {
                        break;
                    }
            }
        }
        return c21334818Ul;
    }

    public final String[] LIZLLL(Object obj) {
        C21334818Ul from = (C21334818Ul) obj;
        Intrinsics.checkNotNullParameter(from, "from");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("is_hot_launch ");
        sb.append(from.LIZJ);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("splash_ad_type ");
        sb2.append(from.LIZ);
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("exit_method ");
        sb3.append(from.LIZIZ);
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("SplashLiveMetaInfoCache ");
        sb4.append(from.LIZLLL);
        return new String[]{StringBuilderCache.release(sb), StringBuilderCache.release(sb2), StringBuilderCache.release(sb3), StringBuilderCache.release(sb4)};
    }
}
