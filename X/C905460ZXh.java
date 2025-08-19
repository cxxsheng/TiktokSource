package X;

import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.android.livesdkapi.roomplayer.PlayerError;
import com.bytedance.android.livesdkapi.roomplayer.VideoEffectCallback;
import com.bytedance.android.livesdkapi.roomplayer.VideoEffectInitConfigBuilder;
import com.bytedance.android.livesdkapi.roomplayer.VideoEffectMessageListener;
import com.bytedance.android.livesdkapi.roomplayer.VideoEffectResourceFinder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ZXh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C905460ZXh {
    public static VideoEffectInitConfigBuilder LIZ(final ILivePlayerClient player) {
        Intrinsics.checkNotNullParameter(player, "player");
        final WeakReference weakReference = new WeakReference(player);
        VideoEffectCallback videoEffectCallback = new VideoEffectCallback() { // from class: X.0ZVm
            @Override // com.bytedance.android.livesdkapi.roomplayer.VideoEffectCallback
            public final void onResult(PlayerError error) {
                int i;
                Intrinsics.checkNotNullParameter(error, "error");
                if (error.getErrorCode() == 0) {
                    ILivePlayerClient iLivePlayerClient = weakReference.get();
                    if (iLivePlayerClient != null) {
                        if (iLivePlayerClient.isVrEffectPlusVersion()) {
                            i = 2;
                        } else {
                            i = 1;
                        }
                        iLivePlayerClient.setVrEffectLiteMode(i);
                        iLivePlayerClient.setEnable(true, 2);
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("PreviewTmpEffectBuilder getVrEffectConfigBuilder init success set enable,player=");
                    sb.append(player);
                    ALogger.d("LiveVrEffect", StringBuilderCache.release(sb));
                    return;
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("PreviewTmpEffectBuilder getVrEffectConfigBuilder error=");
                sb2.append(error);
                ALogger.e("LiveVrEffect", StringBuilderCache.release(sb2));
            }
        };
        VideoEffectMessageListener videoEffectMessageListener = new VideoEffectMessageListener() { // from class: X.0ZXf
            @Override // com.bytedance.android.livesdkapi.roomplayer.VideoEffectMessageListener
            public final void onMessage(int i, long j, long j2, String str) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("PreviewTmpEffectBuilder getVrEffectConfigBuilder onMessage=");
                sb.append(i);
                sb.append(',');
                sb.append(j);
                sb.append(',');
                sb.append(j2);
                sb.append('.');
                sb.append(str);
                ALogger.d("LiveVrEffect", StringBuilderCache.release(sb));
                if (i != 40 || j != 104 || j2 != 1000001 || str == null) {
                    return;
                }
                ILivePlayerClient iLivePlayerClient = weakReference.get();
                C422301dq c422301dq = (C422301dq) GsonProtectorUtils.fromJson(new Gson(), str, C422301dq.class);
                if (iLivePlayerClient != null) {
                    iLivePlayerClient.updateVrEffectContextId(c422301dq.LIZIZ());
                }
            }
        };
        VideoEffectResourceFinder videoEffectResourceFinder = new VideoEffectResourceFinder() { // from class: X.0ZXi
            @Override // com.bytedance.android.livesdkapi.roomplayer.VideoEffectResourceFinder
            public final long createNativeResourceFinder(long j) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("PreviewTmpEffectBuilder createNativeResourceFinder=");
                sb.append(j);
                ALogger.d("LiveVrEffect", StringBuilderCache.release(sb));
                return 0L;
            }

            @Override // com.bytedance.android.livesdkapi.roomplayer.VideoEffectResourceFinder
            public final void release(long j) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("PreviewTmpEffectBuilder release=");
                sb.append(j);
                ALogger.d("LiveVrEffect", StringBuilderCache.release(sb));
            }
        };
        VideoEffectInitConfigBuilder videoEffectInitConfigBuilder = new VideoEffectInitConfigBuilder("", "", "");
        videoEffectInitConfigBuilder.callBack(videoEffectCallback);
        videoEffectInitConfigBuilder.messageListener(videoEffectMessageListener);
        videoEffectInitConfigBuilder.videoEffectResourceFinder(videoEffectResourceFinder);
        return videoEffectInitConfigBuilder;
    }
}
