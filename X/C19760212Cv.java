package X;

import com.bytedance.android.livehostapi.business.depend.xplay.XplayStartParams;
import com.bytedance.cloudplay.common.api.CloudPlayerConfig;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.12Cv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19760212Cv {
    public static final CloudPlayerConfig LIZ(XplayStartParams xplayStartParams) {
        Intrinsics.checkNotNullParameter(xplayStartParams, "<this>");
        CloudPlayerConfig cloudPlayerConfig = new CloudPlayerConfig();
        cloudPlayerConfig.setEnableVideoFrame(xplayStartParams.LJIILIIL);
        cloudPlayerConfig.setUseTextureView(xplayStartParams.LJIILLIIL);
        cloudPlayerConfig.setVideoFrameFormat(xplayStartParams.LJIJ);
        cloudPlayerConfig.setRenderToView(true);
        return cloudPlayerConfig;
    }
}
