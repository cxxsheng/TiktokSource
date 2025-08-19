package X;

import com.bytedance.android.livehostapi.business.castscreen.bean.LiveCastDanmakuSetting;
import com.bytedance.android.livehostapi.business.castscreen.interfaces.ILiveCastSourceImpl;
import com.bytedance.ott.cast.entity.play.DanmakuSetting;
import com.bytedance.ott.sourceui.api.common.interfaces.ICastSourceImpl;
import com.ss.android.ugc.aweme.projectscreen_api.init.live.LiveCastSDKConvertUtil;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1DeE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2264951DeE implements ILiveCastSourceImpl {
    public ICastSourceImpl LIZ;

    @Override // com.bytedance.android.livehostapi.business.castscreen.interfaces.ILiveCastSourceImpl
    public final void pause() {
        this.LIZ.pause();
    }

    @Override // com.bytedance.android.livehostapi.business.castscreen.interfaces.ILiveCastSourceImpl
    public final void resume() {
        this.LIZ.resume();
    }

    @Override // com.bytedance.android.livehostapi.business.castscreen.interfaces.ILiveCastSourceImpl
    public final void addVolume(int i) {
        this.LIZ.addVolume(i);
    }

    @Override // com.bytedance.android.livehostapi.business.castscreen.interfaces.ILiveCastSourceImpl
    public final void subVolume(int i) {
        this.LIZ.subVolume(i);
    }

    public C2264951DeE(ICastSourceImpl castSourceImpl) {
        Intrinsics.checkNotNullParameter(castSourceImpl, "castSourceImpl");
        this.LIZ = castSourceImpl;
    }

    @Override // com.bytedance.android.livehostapi.business.castscreen.interfaces.ILiveCastSourceImpl
    public final void updateDanmakuSetting(LiveCastDanmakuSetting danmakuSetting) {
        Intrinsics.checkNotNullParameter(danmakuSetting, "danmakuSetting");
        ICastSourceImpl iCastSourceImpl = this.LIZ;
        DanmakuSetting danmakuSettingLIZIZ = LiveCastSDKConvertUtil.LIZIZ(danmakuSetting);
        if (danmakuSettingLIZIZ == null) {
            danmakuSettingLIZIZ = new DanmakuSetting();
        }
        iCastSourceImpl.updateDanmakuSetting(danmakuSettingLIZIZ);
    }

    @Override // com.bytedance.android.livehostapi.business.castscreen.interfaces.ILiveCastSourceImpl
    public final void seekTo(long j, boolean z) {
        this.LIZ.seekTo(j, z);
    }
}
