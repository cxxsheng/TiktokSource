package com.bytedance.android.gamecp.host_api.service.depend;

import io.reactivex.disposables.Disposable;
import java.nio.ByteBuffer;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes35.dex */
public interface ILiveMultiLinkService {
    boolean isAudienceLinkEngineOn();

    Boolean isAudioLinkType();

    Boolean isVideoOrAvatarLinkType();

    void onAudioData(String str, ByteBuffer byteBuffer, int i, int i2, int i3, boolean z);

    void onAudioRelease(String str);

    Disposable onMultiLinkAudiencePreInitRtc(Function0<Unit> function0);
}
