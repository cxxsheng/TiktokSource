package X;

import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.vesdk.VEUserConfig;

/* renamed from: X.0eXF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1096660eXF {
    public static VEUserConfig LIZ() {
        VEUserConfig vEUserConfig = new VEUserConfig();
        VEUserConfig.ConfigID configID = VEUserConfig.ConfigID.ConfigID_GraphRefactor;
        Boolean bool = Boolean.TRUE;
        vEUserConfig.addConfig(new VEUserConfig.VEUserConfigItem<>(configID, bool));
        VEUserConfig.ConfigID configID2 = VEUserConfig.ConfigID.ConfigID_EnableGlobalEffect;
        Boolean bool2 = Boolean.FALSE;
        vEUserConfig.addConfig(new VEUserConfig.VEUserConfigItem<>(configID2, bool2));
        vEUserConfig.addConfig(new VEUserConfig.VEUserConfigItem<>(VEUserConfig.ConfigID.ConfigID_PinRefactor, bool2));
        vEUserConfig.addConfig(new VEUserConfig.VEUserConfigItem<>(VEUserConfig.ConfigID.ConfigID_UseImageAllocator, bool));
        vEUserConfig.addConfig(new VEUserConfig.VEUserConfigItem<>(VEUserConfig.ConfigID.ConfigID_UseNewEngineEffectOpt, 2));
        vEUserConfig.addConfig(new VEUserConfig.VEUserConfigItem<>(VEUserConfig.ConfigID.ConfigID_UseRefaCanvasWrap, bool));
        vEUserConfig.addConfig(new VEUserConfig.VEUserConfigItem<>(VEUserConfig.ConfigID.ConfigID_MaxSoftwareVideoReaderCount, 7));
        vEUserConfig.addConfig(new VEUserConfig.VEUserConfigItem<>(VEUserConfig.ConfigID.ConfigID_MaxSoftwareFreeReaderCount, 2));
        vEUserConfig.addConfig(new VEUserConfig.VEUserConfigItem<>(VEUserConfig.ConfigID.ConfigID_MaxImageTextureBufferCount, 10));
        vEUserConfig.addConfig(new VEUserConfig.VEUserConfigItem<>(VEUserConfig.ConfigID.ConfigID_MaxImageTextureBufferWidth, 2200));
        vEUserConfig.addConfig(new VEUserConfig.VEUserConfigItem<>(VEUserConfig.ConfigID.ConfigID_MaxImageTextureBufferHeight, 2200));
        vEUserConfig.addConfig(new VEUserConfig.VEUserConfigItem<>(VEUserConfig.ConfigID.ConfigID_ForceDropFrameWithoutAudio, bool));
        vEUserConfig.addConfig(new VEUserConfig.VEUserConfigItem<>(VEUserConfig.ConfigID.ConfigID_MaxAudioReaderCount, Integer.valueOf(UserPublishActiveness.INVALID_VALUE)));
        vEUserConfig.addConfig(new VEUserConfig.VEUserConfigItem<>(VEUserConfig.ConfigID.ConfigID_MaxTexturePoolCount, 50));
        vEUserConfig.addConfig(new VEUserConfig.VEUserConfigItem<>(VEUserConfig.ConfigID.ConfigID_TexturePoolCleanCount, 35));
        vEUserConfig.addConfig(new VEUserConfig.VEUserConfigItem<>(VEUserConfig.ConfigID.ConfigID_UseEffectTransiton, bool));
        vEUserConfig.addConfig(new VEUserConfig.VEUserConfigItem<>(VEUserConfig.ConfigID.ConfigID_ForceDetectFace, bool));
        vEUserConfig.addConfig(new VEUserConfig.VEUserConfigItem<>(VEUserConfig.ConfigID.ConfigID_EnableStickerAmazing, bool));
        vEUserConfig.addConfig(new VEUserConfig.VEUserConfigItem<>(VEUserConfig.ConfigID.ConfigID_LoadImageOptimize, bool));
        vEUserConfig.addConfig(new VEUserConfig.VEUserConfigItem<>(VEUserConfig.ConfigID.ConfigID_EnableHighSpeedChange, bool));
        return vEUserConfig;
    }
}
