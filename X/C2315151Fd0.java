package X;

import com.bef.effectsdk.RequirementResourceMapper;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.ugc.effectplatform.algorithm.AlgorithmModelResourceFinder;
import com.ss.ugc.effectplatform.algorithm.AlgorithmResourceManager;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.1Fd0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2315151Fd0 {
    public static String LIZ() {
        String strRealFindResourceUri;
        String[] strArrPeekResourcesNeededByRequirements = RequirementResourceMapper.peekResourcesNeededByRequirements(new String[]{"beatsTrackingOffline"});
        Intrinsics.checkNotNull(strArrPeekResourcesNeededByRequirements);
        if (strArrPeekResourcesNeededByRequirements.length == 0) {
            strRealFindResourceUri = "";
        } else {
            String str = strArrPeekResourcesNeededByRequirements[0];
            AlgorithmModelResourceFinder resourceFinder = AlgorithmResourceManager.Companion.getInstance().getResourceFinder();
            Intrinsics.checkNotNull(str);
            strRealFindResourceUri = resourceFinder.realFindResourceUri(0, null, str);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("model path is ");
            sb.append(strRealFindResourceUri);
            StringBuilderCache.release(sb);
        }
        return StringsKt__StringsKt.removePrefix(strRealFindResourceUri, (CharSequence) "file:///");
    }
}
