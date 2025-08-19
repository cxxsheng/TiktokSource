package com.byted.mgl.merge.dep.privacy.installer;

import android.content.Context;
import com.byted.mgl.merge.service.api.privacy.installer.IPrivacyInstaller;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.bdpbase.util.ReflectUtil;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class PrivacyInstallerImpl implements IPrivacyInstaller {
    public static final PrivacyInstallerImpl INSTANCE = new PrivacyInstallerImpl();

    @Override // com.byted.mgl.merge.service.api.privacy.installer.IPrivacyInstaller
    public Object createTaskBuilder(Context context, String str, String token) {
        Intrinsics.checkNotNullParameter(token, "token");
        Object res = ReflectUtil.callStaticMethod("com.byted.mgl.ext.app.download.AppTaskBuilderCreator", "createAppTaskBuilder", context, str);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("createTaskBuilder() called with token = ");
        sb.append(token);
        sb.append(", return = ");
        sb.append(res);
        BdpLogger.d("privacy.def.installer", StringBuilderCache.release(sb));
        Intrinsics.checkNotNullExpressionValue(res, "res");
        return res;
    }
}
