package X;

import com.bytedance.android.livesdk.player.PlayerEventHub;
import com.bytedance.android.livesdk.player.PlayerLoggerNextLiveData;
import com.bytedance.android.livesdk.player.api.ITTLivePlayer;
import com.bytedance.android.livesdkapi.roomplayer.ComposerResult;
import com.bytedance.android.livesdkapi.roomplayer.IVideoEffectControl;
import com.bytedance.android.livesdkapi.roomplayer.PlayerError;
import com.bytedance.android.livesdkapi.roomplayer.VideoEffectCallback;
import com.bytedance.android.livesdkapi.roomplayer.VideoEffectInitConfig;
import com.bytedance.android.livesdkapi.roomplayer.VideoEffectInitConfigBuilder;
import com.bytedance.android.livesdkapi.roomplayer.VideoEffectMessageListener;
import com.bytedance.android.livesdkapi.roomplayer.VideoEffectResourceFinder;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ZXk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C905490ZXk implements IVideoEffectControl {
    public C905480ZXj a;
    public VideoEffectResourceFinder e;
    public final Map<Integer, Boolean> b = new LinkedHashMap();
    public final Set<VideoEffectMessageListener> c = new LinkedHashSet();
    public final Set<VideoEffectCallback> d = new LinkedHashSet();
    public final C0ZYC f = new VideoEffectCallback() { // from class: X.0ZYC
        @Override // com.bytedance.android.livesdkapi.roomplayer.VideoEffectCallback
        public final void onResult(PlayerError error) {
            Intrinsics.checkNotNullParameter(error, "error");
            Iterator<VideoEffectCallback> it = this.LIZ.d.iterator();
            while (it.hasNext()) {
                it.next().onResult(error);
            }
        }
    };
    public final C0ZYI g = new VideoEffectMessageListener() { // from class: X.0ZYI
        @Override // com.bytedance.android.livesdkapi.roomplayer.VideoEffectMessageListener
        public final void onMessage(int i, long j, long j2, String str) {
            Iterator<VideoEffectMessageListener> it = this.a.c.iterator();
            while (it.hasNext()) {
                it.next().onMessage(i, j, j2, str);
            }
        }
    };
    public final C0ZYU h = new VideoEffectResourceFinder() { // from class: X.0ZYU
        @Override // com.bytedance.android.livesdkapi.roomplayer.VideoEffectResourceFinder
        public final long createNativeResourceFinder(long j) {
            VideoEffectResourceFinder videoEffectResourceFinder = this.LIZ.e;
            if (videoEffectResourceFinder != null) {
                return videoEffectResourceFinder.createNativeResourceFinder(j);
            }
            return j;
        }

        @Override // com.bytedance.android.livesdkapi.roomplayer.VideoEffectResourceFinder
        public final void release(long j) {
            VideoEffectResourceFinder videoEffectResourceFinder = this.LIZ.e;
            if (videoEffectResourceFinder != null) {
                videoEffectResourceFinder.release(j);
            }
        }
    };

    @Override // com.bytedance.android.livesdkapi.roomplayer.IVideoEffectControl
    public final String[] getComposerNodePaths() {
        ITTLivePlayer iTTLivePlayer;
        C905480ZXj c905480ZXj = this.a;
        if (c905480ZXj != null && (iTTLivePlayer = c905480ZXj.f2671m) != null) {
            return iTTLivePlayer.getComposerNodePaths();
        }
        return null;
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.IVideoEffectControl
    public final boolean isEffectInited() {
        ITTLivePlayer iTTLivePlayer;
        C905480ZXj c905480ZXj = this.a;
        if (c905480ZXj != null && (iTTLivePlayer = c905480ZXj.f2671m) != null) {
            return iTTLivePlayer.isEffectInited();
        }
        return false;
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.IVideoEffectControl
    public final void releaseEffect() {
        ITTLivePlayer iTTLivePlayer;
        boolean zIsEffectInited = isEffectInited();
        C905480ZXj c905480ZXj = this.a;
        if (c905480ZXj != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("video effect release hasInitConfig:");
            sb.append(zIsEffectInited);
            c905480ZXj.LIZIZ(StringBuilderCache.release(sb), true);
        }
        if (zIsEffectInited) {
            C905480ZXj c905480ZXj2 = this.a;
            if (c905480ZXj2 != null && (iTTLivePlayer = c905480ZXj2.f2671m) != null) {
                iTTLivePlayer.releaseEffect();
            }
            ((LinkedHashMap) this.b).clear();
            this.c.clear();
            this.d.clear();
            this.e = null;
        }
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.IVideoEffectControl
    public final String getEffectTrackData(int i) {
        ITTLivePlayer iTTLivePlayer;
        C905480ZXj c905480ZXj = this.a;
        if (c905480ZXj != null && (iTTLivePlayer = c905480ZXj.f2671m) != null) {
            return iTTLivePlayer.getEffectTrackData(i);
        }
        return null;
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.IVideoEffectControl
    public final boolean isEffectUsed(int i) {
        C905480ZXj c905480ZXj;
        ITTLivePlayer iTTLivePlayer;
        if (!this.b.containsKey(Integer.valueOf(i))) {
            return false;
        }
        Boolean bool = (Boolean) ((LinkedHashMap) this.b).get(Integer.valueOf(i));
        if (bool == null || !bool.booleanValue() || (c905480ZXj = this.a) == null || (iTTLivePlayer = c905480ZXj.f2671m) == null || !iTTLivePlayer.C()) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.IVideoEffectControl
    public final void setupWithConfig(VideoEffectInitConfig config) {
        boolean zAreEqual;
        ITTLivePlayer iTTLivePlayer;
        PlayerEventHub playerEventHub;
        PlayerLoggerNextLiveData<Boolean> playerLoggerNextLiveData;
        Intrinsics.checkNotNullParameter(config, "config");
        boolean zIsEffectInited = isEffectInited();
        C905480ZXj c905480ZXj = this.a;
        if (c905480ZXj != null && (playerEventHub = c905480ZXj.f) != null && (playerLoggerNextLiveData = playerEventHub.LIZJ) != null) {
            zAreEqual = Intrinsics.areEqual(playerLoggerNextLiveData.getValue(), Boolean.TRUE);
        } else {
            zAreEqual = false;
        }
        C905480ZXj c905480ZXj2 = this.a;
        if (c905480ZXj2 != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("video effect setup with config hasInitConfig:");
            sb.append(zIsEffectInited);
            sb.append(" isAfterFirstFrame:");
            sb.append(zAreEqual);
            c905480ZXj2.LIZIZ(StringBuilderCache.release(sb), true);
        }
        VideoEffectMessageListener videoEffectMessageListener = config.LJIIIIZZ;
        if (videoEffectMessageListener != null) {
            this.c.add(videoEffectMessageListener);
        }
        VideoEffectCallback videoEffectCallback = config.LJIIIZ;
        if (videoEffectCallback != null) {
            this.d.add(videoEffectCallback);
        }
        this.e = config.LJIIJ;
        if (!zIsEffectInited) {
            if (config.LJIIJJI && !zAreEqual) {
                return;
            }
            VideoEffectInitConfigBuilder videoEffectInitConfigBuilder = new VideoEffectInitConfigBuilder(config.LIZ, config.LIZIZ, config.LIZJ);
            videoEffectInitConfigBuilder.license(config.LIZLLL);
            videoEffectInitConfigBuilder.useGL30(config.LJ);
            videoEffectInitConfigBuilder.deviceName(config.LJFF);
            videoEffectInitConfigBuilder.logKey(config.LJI);
            videoEffectInitConfigBuilder.logLevel(config.LJII);
            videoEffectInitConfigBuilder.callBack(this.f);
            videoEffectInitConfigBuilder.messageListener(this.g);
            videoEffectInitConfigBuilder.videoEffectResourceFinder(this.h);
            VideoEffectInitConfig videoEffectInitConfigBuild = videoEffectInitConfigBuilder.build();
            C905480ZXj c905480ZXj3 = this.a;
            if (c905480ZXj3 != null && (iTTLivePlayer = c905480ZXj3.f2671m) != null) {
                iTTLivePlayer.setupWithConfig(videoEffectInitConfigBuild);
            }
        }
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.IVideoEffectControl
    public final void setRenderCacheStringValue(String str, String str2) {
        ITTLivePlayer iTTLivePlayer;
        C905480ZXj c905480ZXj = this.a;
        if (c905480ZXj != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("video effect set render cache k,v=");
            sb.append(str);
            sb.append(' ');
            sb.append(str2);
            c905480ZXj.LIZIZ(StringBuilderCache.release(sb), true);
        }
        C905480ZXj c905480ZXj2 = this.a;
        if (c905480ZXj2 != null && (iTTLivePlayer = c905480ZXj2.f2671m) != null) {
            iTTLivePlayer.setRenderCacheStringValue(str, str2);
        }
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.IVideoEffectControl
    public final void removeComposerNodes(String[] strArr, ComposerResult composerResult) {
        C905480ZXj c905480ZXj;
        ITTLivePlayer iTTLivePlayer;
        Intrinsics.checkNotNullParameter(composerResult, "composerResult");
        C905480ZXj c905480ZXj2 = this.a;
        if (c905480ZXj2 != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("video effect remove compose node isEnable:");
            sb.append(this.b);
            c905480ZXj2.LIZIZ(StringBuilderCache.release(sb), true);
        }
        Map<Integer, Boolean> map = this.b;
        int i = 0;
        if (!map.isEmpty()) {
            Iterator it = ((LinkedHashMap) map).entrySet().iterator();
            while (it.hasNext()) {
                if (((Boolean) ((Map.Entry) it.next()).getValue()).booleanValue()) {
                    i++;
                }
            }
            if (i > 0 && (c905480ZXj = this.a) != null && (iTTLivePlayer = c905480ZXj.f2671m) != null) {
                iTTLivePlayer.removeComposerNodes(strArr, composerResult);
            }
        }
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.IVideoEffectControl
    public final void appendComposerNodes(String[] strArr, String[] strArr2, ComposerResult composerResult) {
        C905480ZXj c905480ZXj;
        ITTLivePlayer iTTLivePlayer;
        Intrinsics.checkNotNullParameter(composerResult, "composerResult");
        C905480ZXj c905480ZXj2 = this.a;
        if (c905480ZXj2 != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("video effect append compose node isEnable:");
            sb.append(this.b);
            c905480ZXj2.LIZIZ(StringBuilderCache.release(sb), true);
        }
        Map<Integer, Boolean> map = this.b;
        int i = 0;
        if (!map.isEmpty()) {
            Iterator it = ((LinkedHashMap) map).entrySet().iterator();
            while (it.hasNext()) {
                if (((Boolean) ((Map.Entry) it.next()).getValue()).booleanValue()) {
                    i++;
                }
            }
            if (i > 0 && (c905480ZXj = this.a) != null && (iTTLivePlayer = c905480ZXj.f2671m) != null) {
                iTTLivePlayer.appendComposerNodes(strArr, strArr2, composerResult);
            }
        }
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.IVideoEffectControl
    public final void setComposerNodes(String[] strArr, String[] strArr2, ComposerResult composerResult) {
        C905480ZXj c905480ZXj;
        ITTLivePlayer iTTLivePlayer;
        Intrinsics.checkNotNullParameter(composerResult, "composerResult");
        C905480ZXj c905480ZXj2 = this.a;
        if (c905480ZXj2 != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("video effect set compose node isEnable:");
            sb.append(this.b);
            c905480ZXj2.LIZIZ(StringBuilderCache.release(sb), true);
        }
        Map<Integer, Boolean> map = this.b;
        int i = 0;
        if (!map.isEmpty()) {
            Iterator it = ((LinkedHashMap) map).entrySet().iterator();
            while (it.hasNext()) {
                if (((Boolean) ((Map.Entry) it.next()).getValue()).booleanValue()) {
                    i++;
                }
            }
            if (i > 0 && (c905480ZXj = this.a) != null && (iTTLivePlayer = c905480ZXj.f2671m) != null) {
                iTTLivePlayer.setComposerNodes(strArr, strArr2, composerResult);
            }
        }
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.IVideoEffectControl
    public final void sendMessage(int i, int i2, int i3, String str) {
        C905480ZXj c905480ZXj;
        ITTLivePlayer iTTLivePlayer;
        C905480ZXj c905480ZXj2 = this.a;
        if (c905480ZXj2 != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("video effect set message isEnable:");
            sb.append(this.b);
            c905480ZXj2.LIZIZ(StringBuilderCache.release(sb), true);
        }
        Map<Integer, Boolean> map = this.b;
        int i4 = 0;
        if (!map.isEmpty()) {
            Iterator it = ((LinkedHashMap) map).entrySet().iterator();
            while (it.hasNext()) {
                if (((Boolean) ((Map.Entry) it.next()).getValue()).booleanValue()) {
                    i4++;
                }
            }
            if (i4 > 0 && (c905480ZXj = this.a) != null && (iTTLivePlayer = c905480ZXj.f2671m) != null) {
                iTTLivePlayer.sendMessage(i, i2, i3, str);
            }
        }
    }
}
