package X;

import com.aweme.im.platform.host.business.openplatform.wrapper.ThirdShareParamsStub;
import com.ss.android.ugc.aweme.openplatform.api.model.ThirdShareParams;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0LIq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C544930LIq {
    public static final ThirdShareParamsStub LIZ(ThirdShareParams thirdShareParams) {
        Intrinsics.checkNotNullParameter(thirdShareParams, "<this>");
        return new ThirdShareParamsStub(thirdShareParams.getShareType(), thirdShareParams.getAppName(), thirdShareParams.getPackageName(), thirdShareParams.getClientKey(), thirdShareParams.getLinkId(), thirdShareParams.getInviteAppId(), thirdShareParams.getSdkVersion(), thirdShareParams.getColdStart(), thirdShareParams.getAppIcon(), thirdShareParams.getSdkLaunchTime(), thirdShareParams.getShareLaunchTime(), thirdShareParams.getImSelectNumber(), thirdShareParams.getExtraMsg());
    }
}
