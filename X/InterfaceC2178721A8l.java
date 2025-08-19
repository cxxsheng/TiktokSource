package X;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.util.SparseArray;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.View;
import com.ss.android.ugc.playerkit.model.DaspSignal;
import com.ss.texturerender.VideoSurface;
import com.ss.ttm.player.AudioProcessor;
import com.ss.ttm.player.IMediaDataSource;
import com.ss.ttm.player.LoadControl;
import com.ss.ttm.player.MediaPlayer;
import com.ss.ttm.player.PlaybackParams;
import com.ss.ttm.player.TraitObject;
import com.ss.ttvideoengine.DataSource;
import com.ss.ttvideoengine.Resolution;
import com.ss.ttvideoengine.SeekCompletionListener;
import com.ss.ttvideoengine.TTVideoEngine;
import com.ss.ttvideoengine.TTVideoEnginePlayItem;
import com.ss.ttvideoengine.VideoEngineCallback;
import com.ss.ttvideoengine.VideoEngineInfoListener;
import com.ss.ttvideoengine.VideoEngineListener;
import com.ss.ttvideoengine.VideoInfoListener;
import com.ss.ttvideoengine.log.IVideoEventLogger;
import com.ss.ttvideoengine.model.IVideoModel;
import com.ss.ttvideoengine.model.VideoModel;
import com.ss.ttvideoengine.net.TTVNetClient;
import com.ss.ttvideoengine.preloader.TTAVPreloaderItem;
import java.io.FileDescriptor;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* renamed from: X.1A8l, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public interface InterfaceC2178721A8l {
    void addVideoEngineCallback(VideoEngineCallback videoEngineCallback);

    void asyncInitSR(boolean z);

    void autoReleaseInternal();

    boolean clearSurface(Surface surface, boolean z);

    void clearTextureRef();

    void configFloatOptionToStrategy(int i, float f);

    void configIntOptionToStrategy(int i, int i2);

    void configJsonOptionToStrategy(int i, JSONObject jSONObject);

    void configParams(Resolution resolution, Map<Integer, String> map);

    void configResolution(Resolution resolution);

    void configStringOptionToStrategy(int i, String str);

    void createPlayer();

    void createPlayerAsync();

    ArrayList<HashMap<String, Object>> crosstalkHappen(ArrayList<TTVideoEngine> arrayList, SparseArray<C0IPE> sparseArray);

    void dynamicControlSR(boolean z);

    void forceDraw();

    String getAPIString();

    int getAudioLatencyTime();

    int getBufferingType();

    boolean getCacheControlEnabled();

    List<String> getCacheKeys();

    Context getContext();

    String getCurrentPlayPath();

    int getCurrentPlaybackTime();

    int getCurrentPlaybackTimeAsync();

    String getCurrentQualityDesc();

    int getCurrentQualityType();

    Resolution getCurrentResolution();

    String getCurrentResolutionCodecType();

    String getDirectUrl();

    String getDubbedMemUrl(List<C0INY> list);

    int getDuration();

    String getEnterFrom();

    float getFloatOption(int i);

    C0IKX getGearStrategyEngineConfig();

    String getGroupID();

    String getHash();

    IVideoModel getIVideoModel();

    int getIntOption(int i);

    int getLoadState();

    int getLoadedProgress();

    IVideoEventLogger getLogger();

    long getLongOption(int i);

    boolean getLooping(boolean z);

    float getMaxVolume();

    MediaPlayer getMediaPlayer();

    C0ILQ[] getMediaTrackInfos();

    C0IMS getMetrics(int i);

    boolean getMirrorHorizontal();

    boolean getMirrorVertical();

    TTVNetClient getNetClientSetByUser();

    int getPlayAPIVersion();

    JSONObject getPlayErrorInfo();

    PlaybackParams getPlaybackParams();

    int getPlaybackState();

    String getPlayerSessionId();

    String getQualityDescBeforeDowngrade();

    Resolution getResolutionBeforeDowngrade();

    int getRotation();

    Map<String, Object> getStrategyLogData(String str);

    InterfaceC470380IPx getStrategySource();

    String getStringOption(int i);

    String getSubTag();

    String getSubtitleContentInfo(int i);

    Surface getSurface();

    SurfaceHolder getSurfaceHolder();

    String getTag();

    VideoSurface getTextureSurface();

    String getTraceId();

    MediaPlayer.TrackInfo[] getTrackInfo();

    InterfaceC2378251Hwa getVideoEngineDataSource();

    C469020IKr getVideoFormatInfo();

    int getVideoHeight();

    String getVideoID();

    VideoModel getVideoModel();

    int getVideoWidth();

    float getVolume();

    int getWatchedDuration();

    void ignoreSRResolutionLimit(boolean z);

    void initSRStrategyConfig(C0IK5 c0ik5);

    boolean isDashSource();

    boolean isInHousePlayer();

    boolean isLooping();

    boolean isMute();

    boolean isOSPlayer();

    boolean isPlayerType(int i);

    boolean isPrepared();

    boolean isReleased();

    boolean isReportLogEnable();

    boolean isShouldPlay();

    boolean isStarted();

    boolean isSupportHDR();

    boolean isSupportSR();

    boolean isSystemPlayer();

    boolean isplaybackUsedSR();

    void notifyCacheEnd();

    void openTextureSR(boolean z, boolean z2);

    void pause();

    void pauseByInterruption();

    void play();

    void preDemux();

    void prepare();

    void putMediaExtraInfo(JSONObject jSONObject);

    void release();

    void releaseAsync();

    void removeVideoEngineCallback(VideoEngineCallback videoEngineCallback);

    void saveEvent();

    Bitmap saveFrame();

    void seekTo(int i, SeekCompletionListener seekCompletionListener);

    void setABRListener(C0IMD c0imd);

    void setAIBarrageInfoListener(C0IME c0ime);

    void setAIBarrageUrl(String str);

    void setAdditionSubModel(InterfaceC469210ILk interfaceC469210ILk);

    void setAsyncInit(boolean z, int i);

    void setAudioProcessor(AudioProcessor audioProcessor);

    void setAutoRangeRead(int i, int i2);

    void setBarrageMaskHeadLen(int i);

    void setBarrageMaskUrl(String str);

    void setBarrageMaskUrlUseDataLoader(String str, String str2);

    void setBufferThresholdControl(int i, int i2);

    void setCacheControlEnabled(boolean z);

    void setCacheFilePathListener(C0IMI c0imi);

    void setCacheInfoLists(String[] strArr, long[] jArr);

    void setCustomHeader(String str, String str2);

    void setCustomHeaderSync(String str, String str2);

    void setCustomInfo(IVideoEventLogger.VideoEventCustomInfo videoEventCustomInfo, Object obj);

    void setCustomStr(String str);

    void setDataSource(IMediaDataSource iMediaDataSource);

    void setDataSource(DataSource dataSource);

    void setDataSource(FileDescriptor fileDescriptor, long j, long j2);

    void setDecryptionKey(String str);

    void setDirectURL(String str);

    void setDirectURL(String str, String str2);

    void setDirectUrlUseDataLoader(C0ILW c0ilw);

    void setDirectUrlUseDataLoader(String str, String str2);

    void setDirectUrlUseDataLoader(String str, String str2, String str3);

    void setDirectUrlUseDataLoader(String[] strArr, String str);

    void setDirectUrlUseDataLoader(String[] strArr, String str, String str2);

    void setDirectUrlUseDataLoaderByFilePath(String str, String str2);

    void setDirectUrlUseDataLoaderByFilePath(String[] strArr, String str);

    void setDirectUrlUseDataLoaderByFilePath(String[] strArr, String str, String str2);

    void setDisplayMode(View view, int i);

    void setEffect(Bundle bundle);

    void setEncodedKey(String str);

    void setEnterFrom(String str);

    void setExpectedParams(Resolution resolution, Map<Integer, String> map);

    void setExternLogListener(C0IMR c0imr, String str);

    void setExtraSurface(Surface surface, int i);

    void setFFmpegProtocolObject(C0IMM c0imm);

    void setFloatOption(int i, float f);

    void setGearStrategyEngineConfig(C0IKX c0ikx);

    void setGroupID(String str);

    void setGroupIdUseDataLoader(String str);

    void setIntOption(int i, int i2);

    void setIsMute(boolean z);

    void setLensParams(Bundle bundle);

    void setListener(VideoEngineListener videoEngineListener);

    void setLoadControl(LoadControl loadControl);

    void setLocalURL(String str);

    void setLoggerIntOption(int i, int i2);

    void setLoggerLongOption(int i, long j);

    void setLongOption(int i, long j);

    void setLooping(boolean z);

    void setMaskInfoListener(C0IM8 c0im8);

    void setMirrorHorizontal(boolean z);

    void setMirrorVertical(boolean z);

    void setNetworkClient(TTVNetClient tTVNetClient);

    void setObjectOption(int i, Object obj);

    void setPlayAPIVersion(int i, String str);

    void setPlayAuthToken(String str);

    void setPlayAuthToken(String str, int i);

    void setPlayDoubleConfig(int i, double d);

    void setPlayIntConfig(int i, int i2);

    void setPlayItem(TTVideoEnginePlayItem tTVideoEnginePlayItem);

    void setPlaybackParams(PlaybackParams playbackParams);

    void setPlayerEventListener(C0IM6 c0im6);

    void setPlayerSurface(Surface surface, int i, int i2);

    void setPreloaderItem(TTAVPreloaderItem tTAVPreloaderItem);

    void setQcomVpp(boolean z, int i);

    void setRadioMode(boolean z);

    void setReportLogEnable(boolean z);

    void setResolutionMap(HashMap<String, Resolution> map);

    void setRotation(int i);

    void setSARChangeListener(C0IMF c0imf);

    void setSRInitConfig(int i, String str, String str2, String str3);

    void setSRInitConfig(int i, String str, String str2, String str3, int i2, int i3, int i4);

    void setSpeedShiftConfig(C0IMB c0imb);

    void setSrMaxTextureSize(int i, int i2);

    void setStartTime(int i);

    void setStrategySource(InterfaceC470380IPx interfaceC470380IPx);

    void setStreamInfoListener(InterfaceC469440IMh interfaceC469440IMh);

    void setStringOption(int i, String str);

    void setSubAuthToken(String str);

    void setSubDesInfoModel(InterfaceC469200ILj interfaceC469200ILj);

    void setSubInfoCallBack(C469410IMe c469410IMe);

    void setSubInfoListener(C0IMJ c0imj);

    void setSubTag(String str);

    void setSurface(Surface surface);

    void setSurfaceHolder(SurfaceHolder surfaceHolder);

    void setSurfaceHolder(SurfaceHolder surfaceHolder, boolean z);

    void setSurfaceHolderSync(SurfaceHolder surfaceHolder);

    void setSurfaceSync(Surface surface);

    void setSurfaceSync(Surface surface, long j);

    void setSurfaceSync(Surface surface, long j, boolean z);

    void setTTHlsDrmToken(String str);

    void setTag(String str);

    void setTestSpeedEnable(int i, C0IMG c0img);

    void setTokenUrlTemplate(String str);

    void setTraitObject(int i, TraitObject traitObject);

    void setUnSupportSampleRates(int[] iArr);

    void setVideoBufferDetailListener(C0IMK c0imk);

    void setVideoBufferListener(C0IML c0iml);

    void setVideoEngineCallback(VideoEngineCallback videoEngineCallback);

    void setVideoEngineGetInfoListener(C0IM4 c0im4);

    void setVideoEngineInfoListener(VideoEngineInfoListener videoEngineInfoListener);

    void setVideoEngineSimpleCallback(C2351041Gtn c2351041Gtn);

    void setVideoID(String str);

    void setVideoInfoListener(VideoInfoListener videoInfoListener);

    void setVideoModel(IVideoModel iVideoModel);

    void setVideoModel(VideoModel videoModel);

    void setVideoURLRouteListener(C0IMN c0imn);

    void setVolume(float f, float f2);

    void snapshot(InterfaceC469190ILi interfaceC469190ILi);

    void snapshot2(InterfaceC469190ILi interfaceC469190ILi);

    void start();

    void stop();

    boolean supportByteVC1Playback();

    boolean supportByteVC2Playback();

    String[] supportedQualityInfos();

    Resolution[] supportedResolutionTypes();

    List<C469740INl> supportedSubInfoList();

    int[] supportedSubtitleLangs();

    void updateDaspSignal(DaspSignal daspSignal);

    void updateSRStrategyConfig(C0IK5 c0ik5);
}
