package com.bytedance.android.liveinteract.multianchor.model;

import com.bytedance.android.live.api.IImageModel;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public final class IVoiceWaveKt {
    public static final IImageModel getAnimByState(IVoiceWave iVoiceWave, int i) {
        Intrinsics.checkNotNullParameter(iVoiceWave, "<this>");
        if (i != 1) {
            if (i != 2) {
                return iVoiceWave.getHighImg();
            }
            return iVoiceWave.getMediumImg();
        }
        return iVoiceWave.getLowImg();
    }
}
