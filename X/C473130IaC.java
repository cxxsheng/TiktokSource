package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.unisus.uniservice.base_bundle.BaseBundleModel;
import com.bytedance.unisus.uniservice.base_bundle.UnisusBaseBundleBizPair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0IaC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C473130IaC {
    public static final String LIZ(BaseBundleModel baseBundleModel) {
        Intrinsics.checkNotNullParameter(baseBundleModel, "<this>");
        StringBuilder sb = new StringBuilder();
        sb.append(baseBundleModel.getBaseBundleModel().getVersionInfo().getUpdateVersionStr());
        for (UnisusBaseBundleBizPair unisusBaseBundleBizPair : baseBundleModel.getBizVersionList()) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append('_');
            sb2.append(unisusBaseBundleBizPair.type);
            sb2.append(':');
            sb2.append(unisusBaseBundleBizPair.versionStr);
            sb.append(StringBuilderCache.release(sb2));
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "keyBuilder.toString()");
        return string;
    }
}
