package X;

import com.bytedance.bdp.appbase.base.launchcache.meta.MetaInfo;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import java.util.Collections;
import java.util.Set;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0IYM, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0IYM {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final Set<String> LIZ(BdpAppContext appContext) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        MetaInfo metaInfo = appContext.getAppInfo().getMetaInfo();
        if (metaInfo == null) {
            Set<String> setEmptySet = Collections.emptySet();
            Intrinsics.checkNotNullExpressionValue(setEmptySet, "emptySet()");
            return setEmptySet;
        }
        return metaInfo.apiBlackList();
    }

    @JvmStatic
    public static final Set<String> LIZIZ(BdpAppContext appContext) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        MetaInfo metaInfo = appContext.getAppInfo().getMetaInfo();
        if (metaInfo == null) {
            Set<String> setEmptySet = Collections.emptySet();
            Intrinsics.checkNotNullExpressionValue(setEmptySet, "emptySet()");
            return setEmptySet;
        }
        return metaInfo.apiWhiteList();
    }
}
