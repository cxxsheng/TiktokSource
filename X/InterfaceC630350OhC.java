package X;

import android.content.res.AssetManager;
import com.bytedance.android.liveffect.AlgorithmResult;
import com.bytedance.android.liveffect.FaceInfo;
import com.ss.avframework.buffer.RoiInfo;
import com.ss.avframework.effect.IVideoEffectProcessor;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import org.json.JSONObject;

/* renamed from: X.0OhC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public interface InterfaceC630350OhC {
    int composerAppendNodesWithTags(String[] strArr, int i, String[] strArr2);

    int composerRemoveNodes(String[] strArr, int i);

    int composerSetMode(int i, int i2);

    int composerSetNodes(String[] strArr, int i);

    int composerSetNodesWithTags(String[] strArr, int i, String[] strArr2);

    long createEffectTrack();

    int destroyEffectAudioHandler();

    int destroyEffectTrack(long j);

    int effectAudioProcessData(Buffer buffer, int i, int i2, int i3, Buffer buffer2);

    int effectAudioSetPlaybackDeviceType(int i);

    int enableFindContour(boolean z, String str);

    ByteBuffer getContourInfo(AlgorithmResult algorithmResult);

    String getEffectVersion();

    String getEventTrackingData(int i);

    String getFrameCostStatistics();

    void init(C630430OhK c630430OhK);

    void insertEffectLicense(String str);

    boolean isAudioRecognizeAvailable();

    String name();

    int pauseEffect();

    int process(int i, int i2, int i3, int i4, int i5, long j, boolean z);

    int process(int i, int i2, int i3, int i4, int i5, RoiInfo roiInfo, FaceInfo faceInfo, long j, boolean z, long j2);

    void processDoubleClickEvent(float f, float f2);

    void processLongPressEvent(float f, float f2);

    void processPanEvent(float f, float f2, float f3, float f4, float f5);

    void processScaleEvent(float f, float f2);

    int processStrangeVoice(Buffer buffer, int i, int i2, int i3, long j);

    void processTouchDownEvent(float f, float f2, int i);

    void processTouchEvent(float f, float f2);

    void processTouchEventWithTouchType(long j, float f, float f2, float f3, float f4, int i, int i2);

    void processTouchUpEvent(float f, float f2, int i);

    int processV2(int i, int i2, int i3, int i4, int i5, RoiInfo roiInfo, FaceInfo faceInfo, long[] jArr, boolean z, long j);

    void release();

    int resetEventTrackingData(int i);

    int resetFrameCostStatistics();

    int resumeEffect();

    int sendEffectMsg(int i, int i2, int i3, String str);

    void setAlgorithmAB(boolean z);

    int setAssetManager(AssetManager assetManager);

    int setAudioEffectConfig(String str);

    void setContourInfoIndex(String str);

    int setCustomEffect(String str, String str2);

    int setEffect(String str);

    int setEffectABInfo(JSONObject jSONObject, String str);

    void setEffectLogLevel(int i);

    void setEffectMsgListener(IVideoEffectProcessor.EffectMsgListener effectMsgListener);

    int setEffectTrackOutputTexture(long j, int i, int i2, int i3);

    int setEffectTrackStickerPaths(long j, String[] strArr, int[] iArr, int i, String str);

    void setEnableAlgorithmSyncer(boolean z);

    void setEnableThreeBuffer(boolean z);

    void setExpressionDetectListener(IVideoEffectProcessor.ExpressionDetectListener expressionDetectListener);

    void setFaceDetectListener(IVideoEffectProcessor.FaceDetectListener faceDetectListener);

    void setRenderCacheInt(String str, int i);

    void setRenderCacheString(String str, String str2);

    int setResourceFinder(Object obj);

    int setSendContourInfoType(int i);

    int setupEffectAudioHandler();

    @Deprecated(level = DeprecationLevel.WARNING, message = "内部实现不完整")
    int startAudioRecognize(ByteBuffer byteBuffer, int i, int i2, int i3);

    int startEffectTrack(long j);

    int stopEffectTrack(long j, boolean z);

    boolean valid();
}
