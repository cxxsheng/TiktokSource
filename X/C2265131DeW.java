package X;

import com.bytedance.android.livehostapi.business.castscreen.bean.LiveCastPlayInfo;
import com.bytedance.android.livehostapi.business.castscreen.interfaces.ILiveCastGetPlayInfoCallback;
import com.bytedance.ott.cast.entity.play.PlayInfo;
import com.bytedance.ott.sourceui.api.common.interfaces.IGetPlayInfoCallback;
import com.ss.android.ugc.aweme.projectscreen_api.init.live.LiveCastSDKConvertUtil;
import kotlin.jvm.internal.AFLambdaS346S0000000_48;
import kotlin.jvm.internal.ALambdaS932S0100000_48;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1DeW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2265131DeW implements ILiveCastGetPlayInfoCallback {
    public IGetPlayInfoCallback LIZ;

    public C2265131DeW(IGetPlayInfoCallback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.LIZ = callback;
    }

    @Override // com.bytedance.android.livehostapi.business.castscreen.interfaces.ILiveCastGetPlayInfoCallback
    public final void setPlayInfo(LiveCastPlayInfo playInfo) {
        Intrinsics.checkNotNullParameter(playInfo, "playInfo");
        IGetPlayInfoCallback iGetPlayInfoCallback = this.LIZ;
        PlayInfo playInfo2 = (PlayInfo) LiveCastSDKConvertUtil.LIZ.LIZ(playInfo, AFLambdaS346S0000000_48.get$arr$(535), new ALambdaS932S0100000_48(playInfo, 400));
        Intrinsics.checkNotNull(playInfo2);
        iGetPlayInfoCallback.setPlayInfo(playInfo2);
    }

    @Override // com.bytedance.android.livehostapi.business.castscreen.interfaces.ILiveCastGetPlayInfoCallback
    public final void error(int i, String str) {
        this.LIZ.error(i, str);
    }

    @Override // com.bytedance.android.livehostapi.business.castscreen.interfaces.ILiveCastGetPlayInfoCallback
    public final void setPlayInfo(LiveCastPlayInfo playInfo, String str) {
        Intrinsics.checkNotNullParameter(playInfo, "playInfo");
        IGetPlayInfoCallback iGetPlayInfoCallback = this.LIZ;
        PlayInfo playInfo2 = (PlayInfo) LiveCastSDKConvertUtil.LIZ.LIZ(playInfo, AFLambdaS346S0000000_48.get$arr$(535), new ALambdaS932S0100000_48(playInfo, 400));
        Intrinsics.checkNotNull(playInfo2);
        iGetPlayInfoCallback.setPlayInfo(playInfo2, str);
    }
}
