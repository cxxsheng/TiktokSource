package X;

import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.im.audiorecord.api.IAudioRecordProxyService;
import com.ss.android.ugc.aweme.im.audiorecord.proxy.AudioRecordProxyServiceImpl;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Kaf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C524380Kaf {
    public static final /* synthetic */ C524380Kaf LIZ = new C524380Kaf();

    @JvmStatic
    public static IAudioRecordProxyService LIZ() {
        IAudioRecordProxyService iAudioRecordProxyServiceLIZLLL;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IAudioRecordProxyService.class, false);
        if (serviceFromMap != null) {
            iAudioRecordProxyServiceLIZLLL = (IAudioRecordProxyService) serviceFromMap;
        } else {
            iAudioRecordProxyServiceLIZLLL = AudioRecordProxyServiceImpl.LIZLLL();
        }
        Intrinsics.checkNotNullExpressionValue(iAudioRecordProxyServiceLIZLLL, "getService(...)");
        return iAudioRecordProxyServiceLIZLLL;
    }
}
