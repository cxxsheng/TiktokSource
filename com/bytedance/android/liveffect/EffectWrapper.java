package com.bytedance.android.liveffect;

import O.O;
import X.C1614180rzx;
import X.C630430OhK;
import X.C630470OhO;
import X.C630480OhP;
import X.C630570OhY;
import X.C630580OhZ;
import X.InterfaceC630350OhC;
import X.InterfaceC630560OhX;
import android.content.res.AssetManager;
import android.graphics.Bitmap;
import android.text.TextUtils;
import android.util.AndroidRuntimeException;
import android.util.Log;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.velivepusher.engine.NativeObject;
import com.ss.avframework.buffer.RoiInfo;
import com.ss.avframework.effect.EffectImageInfo;
import com.ss.avframework.effect.IVideoEffectProcessor;
import com.ss.avframework.opengl.GLThreadManager;
import com.ss.avframework.utils.AVLog;
import com.ss.avframework.utils.LibraryLoader;
import com.ss.avframework.utils.TEBundle;
import com.xiaomi.mipush.sdk.Constants;
import java.lang.ref.WeakReference;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public final class EffectWrapper extends NativeObject implements InterfaceC630350OhC {
    public static final int BEF_AB_DATA_TYPE_BOOL = 0;
    public final boolean isEdgeRender;
    public WeakReference<InterfaceC630560OhX> mEffectEdgeLog;
    public IVideoEffectProcessor.EffectMsgListener mEffectMsgListener;
    public C630480OhP[] mExpressionBundles;
    public IVideoEffectProcessor.ExpressionDetectListener mExpressionListener;
    public TEBundle[] mExpressionTEBundles;
    public IVideoEffectProcessor.FaceDetectListener mFaceListener;
    public int mHeight;
    public IVideoEffectProcessor.MicrophoneDetectListener mMicrophoneListener;
    public boolean mValid;
    public int mWidth;
    public static final C630470OhO Companion = new C630470OhO();
    public static final long BEF_REQUIREMENT_FACE_DETECT = 1;
    public static final long BEF_REQUIREMENT_AVATAR_DRIVE = 17592186044416L;
    public static final int BEF_AB_DATA_TYPE_INT = 1;
    public static final int BEF_AB_DATA_TYPE_FLOAT = 2;
    public static final int BEF_AB_DATA_TYPE_STRING = 3;

    private final String NonNull(String str) {
        return str == null ? "" : str;
    }

    @JvmStatic
    public static final native String nativeAlgorithmResultGameSizeCheck(long j);

    private final native int nativeAudioStrangeVoiceProcess(Buffer buffer, int i, int i2, int i3, long j);

    @JvmStatic
    public static final native int nativeBuildBufferFromString(int i, String str, ByteBuffer byteBuffer);

    private final native int nativeComposerAppendNodes(String[] strArr, int i);

    private final native int nativeComposerAppendNodesWithTags(String[] strArr, int i, String[] strArr2);

    private final native int nativeComposerCheckNodeExclusion(String str, String str2, int[] iArr);

    private final native int nativeComposerExclusionCompare(String str, String str2, String str3, int[] iArr);

    private final native int nativeComposerReloadNodes(String[] strArr, int i);

    private final native int nativeComposerReloadNodesWithTags(String[] strArr, int i, String[] strArr2);

    private final native int nativeComposerRemoveNodes(String[] strArr, int i);

    private final native int nativeComposerReplaceNodesWithTags(String[] strArr, int i, String[] strArr2, int i2, String[] strArr3);

    private final native int nativeComposerSetMode(int i, int i2);

    private final native int nativeComposerSetNodes(String[] strArr, int i);

    private final native int nativeComposerSetNodesWithTags(String[] strArr, int i, String[] strArr2);

    private final native int nativeComposerUpdateMultipleNodes(int i, String[] strArr, String[] strArr2, float[] fArr);

    private final native int nativeComposerUpdateNode(String str, String str2, float f);

    @JvmStatic
    public static final native int nativeConfigABBooleanValue(String str, boolean z);

    @JvmStatic
    public static final native int nativeConfigABFloatValue(String str, float f);

    @JvmStatic
    public static final native int nativeConfigABIntValue(String str, int i);

    @JvmStatic
    public static final native int nativeConfigABStringValue(String str, String str2);

    private final native int nativeConfigEffect(int i, int i2, String str, String str2, boolean z, boolean z2, String str3, int i3);

    private final native AlgorithmResult nativeCreateAlgorithmResult();

    private final native long nativeCreateEffectTrack();

    private final native void nativeCreateEffectWrapper();

    private final native int nativeDestroyEffectAudioHandler();

    private final native int nativeDestroyEffectTrack(long j);

    private final native int nativeDetectFaceFromBitMap(Bitmap bitmap);

    private final native int nativeEffectAudioProcessData(Buffer buffer, int i, int i2, int i3, Buffer buffer2);

    private final native int nativeEffectAudioSetPlaybackDeviceType(int i);

    private final native long nativeEffectNativeHandler();

    private final native void nativeEnableExpressionDetect(boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6);

    private final native int nativeEnableFindContour(boolean z, String str);

    private final native long nativeGetAlgorithmRequirment();

    private final native long nativeGetAlgorithmRequirmentParams();

    private final native long nativeGetAlgorithmResult(AlgorithmResult algorithmResult, long j);

    private final native boolean nativeGetAudioRecognizeStatus();

    private final native ByteBuffer nativeGetContourInfo(AlgorithmResult algorithmResult);

    @Deprecated(level = DeprecationLevel.ERROR, message = "内部目前是空实现")
    private final native EffectImageInfo nativeGetEffectCapturedImageWithKey(String str);

    @JvmStatic
    public static final native String nativeGetEffectVersion();

    private final native String nativeGetEventTrackingData(int i);

    private final native boolean nativeGetExpressionDetectResult(TEBundle[] tEBundleArr, int i);

    private final native int nativeGetFaceCount();

    private final native float nativeGetFilterIntensity(String str);

    private final native String nativeGetFrameCostStatistics();

    private final native int nativeGetMattingResult(ByteBuffer byteBuffer);

    private final native void nativeInsertABLicense(String str);

    private final native String nativeName();

    private final native int nativeNotifyKeyboardHide(boolean z);

    @JvmStatic
    public static final native AlgorithmResult nativeParseParcelBuffer(AlgorithmResult algorithmResult, long j, ByteBuffer byteBuffer, int i, int i2);

    @JvmStatic
    public static final native String nativeParseStringFromByteBuffer(int i, ByteBuffer byteBuffer);

    private final native int nativePauseEffect();

    @JvmStatic
    public static final native int nativePeekParcelSize();

    @Deprecated(message = "")
    private final native int nativeProcess(int i, int i2, int i3, int i4, long j, Long l, RoiInfo roiInfo, FaceInfo faceInfo, boolean z, int i5, long j2);

    private final native void nativeProcessDoubleClickEvent(float f, float f2);

    private final native void nativeProcessLongPressEvent(float f, float f2);

    private final native void nativeProcessPanEvent(float f, float f2, float f3, float f4, float f5);

    private final native void nativeProcessRotationEvent(float f, float f2);

    private final native void nativeProcessScaleEvent(float f, float f2);

    private final native void nativeProcessTouchDownEvent(float f, float f2, int i);

    private final native void nativeProcessTouchEvent(float f, float f2);

    private final native void nativeProcessTouchEventWithTouchType(long j, float f, float f2, float f3, float f4, int i, int i2);

    private final native void nativeProcessTouchUpEvent(float f, float f2, int i);

    private final native int nativeProcessV2(int i, int i2, int i3, int i4, long[] jArr, Long l, RoiInfo roiInfo, FaceInfo faceInfo, boolean z, int i5, long j);

    @JvmStatic
    public static final native int nativeReadParcel(long j, ByteBuffer byteBuffer);

    private final native int nativeRefreshAlgorithmRequirment(long j, long j2);

    private final native void nativeReleaseContetDetector();

    private final native int nativeRenderCacheBitmap(String str, Bitmap bitmap);

    private final native int nativeRenderCacheInt(String str, int i);

    private final native int nativeRenderCacheString(String str, String str2);

    private final native int nativeRenderCacheTexture(String str, String str2);

    private final native int nativeResetEventTrackingData(int i);

    private final native int nativeResetFrameCostStatistics();

    private final native int nativeResumeEffect();

    private final native int nativeSendEffectMsg(int i, int i2, int i3, String str);

    private final native int nativeSetABLicense(String str);

    private final native void nativeSetAlgorithmAB(boolean z);

    private final native int nativeSetAlgorithmRequirment(long j);

    private final native int nativeSetAssetManager(AssetManager assetManager);

    private final native void nativeSetAudioPlayer(long j);

    private final native int nativeSetAudioRecognizeDict(String str);

    private final native int nativeSetBeautify(String str, float f, float f2);

    private final native int nativeSetBeautifyWithSharp(String str, float f, float f2, float f3);

    private final native void nativeSetContourInfoInteractId(String str);

    private final native int nativeSetCustomEffectOrientation(String str, int i);

    private final native void nativeSetDoubleViewRect(double d, double d2, double d3, double d4);

    private final native int nativeSetEffect(String str);

    private final native void nativeSetEffectLogLevel(int i);

    private final native int nativeSetEffectTrackOutputTexture(long j, int i, int i2, int i3);

    private final native int nativeSetEffectTrackStickerPaths(long j, String[] strArr, int[] iArr, int i, String str);

    private final native void nativeSetEnableAlgorithmSyncer(boolean z);

    private final native void nativeSetEnableThreeBuffer(boolean z);

    private final native int nativeSetFaceAttribute(boolean z);

    private final native int nativeSetFilter(String str, float f, boolean z);

    private final native int nativeSetInputText(String str, int i, int i2, String str2);

    private final native int nativeSetMusicNodeFilePath(String str);

    private final native int nativeSetReshape(String str, float f, float f2);

    private final native int nativeSetResourceFinder(Object obj);

    private final native int nativeSetSendContourInfoType(int i);

    private final native int nativeSetTwoFilters(String str, String str2, float f, float f2, float f3, boolean z);

    private final native int nativeSetupEffectAudioHandler();

    @Deprecated(level = DeprecationLevel.WARNING, message = "内部实现不完整")
    private final native int nativeStartAudioRecognize(ByteBuffer byteBuffer, int i, int i2, int i3);

    private final native int nativeStartEffectTrack(long j);

    private final native int nativeStopEffectTrack(long j, boolean z);

    private final native int nativeUpdateAudioConfig(String str);

    private final native int nativeUpdateEffectTrackStickerIntensity(long j, String str, String str2, float f);

    public int enableMockFace(boolean z) {
        return 0;
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "内部目前是空实现")
    public EffectImageInfo getEffectCapturedImagewithKey(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return null;
    }

    public int setEffect(String str, boolean z) {
        return 0;
    }

    public void setEffectInfoChangeListener(IVideoEffectProcessor.IEffectInfoChangeListener iEffectInfoChangeListener) {
    }

    public int startEffectAudio() {
        return 0;
    }

    public int stopEffectAudio() {
        return 0;
    }

    public final int getMHeight() {
        return this.mHeight;
    }

    public final int getMWidth() {
        return this.mWidth;
    }

    @Override // X.InterfaceC630350OhC
    public boolean valid() {
        return this.mValid;
    }

    public EffectWrapper() {
        this(false);
    }

    public final long getAlgorithmRequirment() {
        return nativeGetAlgorithmRequirment();
    }

    public final long getAlgorithmRequirmentParams() {
        return nativeGetAlgorithmRequirmentParams();
    }

    @Override // X.InterfaceC630350OhC
    public long createEffectTrack() {
        if (!this.mValid) {
            return -1L;
        }
        return nativeCreateEffectTrack();
    }

    @Override // X.InterfaceC630350OhC
    public int destroyEffectAudioHandler() {
        if (!this.mValid) {
            return -1;
        }
        return nativeDestroyEffectAudioHandler();
    }

    public long getEffectNativeHandler() {
        if (this.mValid) {
            return nativeEffectNativeHandler();
        }
        return 0L;
    }

    @Override // X.InterfaceC630350OhC
    public String getEffectVersion() {
        Companion.getClass();
        return nativeGetEffectVersion();
    }

    public int getFaceCount() {
        if (!this.mValid) {
            return -1;
        }
        return nativeGetFaceCount();
    }

    @Override // X.InterfaceC630350OhC
    public String getFrameCostStatistics() {
        if (!this.mValid) {
            return null;
        }
        return nativeGetFrameCostStatistics();
    }

    @Override // X.InterfaceC630350OhC
    public boolean isAudioRecognizeAvailable() {
        if (!this.mValid) {
            return false;
        }
        return nativeGetAudioRecognizeStatus();
    }

    @Override // X.InterfaceC630350OhC
    public String name() {
        if (!this.mValid) {
            return "Dummy Effect";
        }
        return nativeName();
    }

    @Override // X.InterfaceC630350OhC
    public int pauseEffect() {
        if (!this.mValid) {
            return -1;
        }
        return nativePauseEffect();
    }

    public void releaseContetDetector() {
        if (!this.mValid) {
            return;
        }
        nativeReleaseContetDetector();
    }

    @Override // X.InterfaceC630350OhC
    public int resetFrameCostStatistics() {
        if (!this.mValid) {
            return -1;
        }
        return nativeResetFrameCostStatistics();
    }

    @Override // X.InterfaceC630350OhC
    public int resumeEffect() {
        if (!this.mValid) {
            return -1;
        }
        return nativeResumeEffect();
    }

    @Override // X.InterfaceC630350OhC
    public int setupEffectAudioHandler() {
        if (!this.mValid) {
            return -1;
        }
        return nativeSetupEffectAudioHandler();
    }

    @Override // com.bytedance.velivepusher.engine.NativeObject
    public synchronized void release() {
        this.mEffectEdgeLog = new WeakReference<>(null);
        IVideoEffectProcessor.EffectMsgListener effectMsgListener = this.mEffectMsgListener;
        if (effectMsgListener != null) {
            C630570OhY.LIZLLL(effectMsgListener);
            this.mEffectMsgListener = null;
        }
        this.mFaceListener = null;
        this.mExpressionListener = null;
        super.release();
    }

    private final boolean checkVersion() {
        boolean z;
        try {
            String effectVersion = getEffectVersion();
            if (!TextUtils.isEmpty(effectVersion)) {
                z = true;
            } else {
                z = false;
            }
            this.mValid = z;
            if (z) {
                AVLog.ioe("EffectWrapper", O.C("Effect Version:", effectVersion));
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.liveffect.EffectWrapper", "chve", "java/lang/Throwable", ProfileManager.VERSION);
            this.mValid = false;
        }
        return this.mValid;
    }

    static {
        try {
            C1614180rzx.LIZ(6, "webcast", "loading liveffect.");
            if (LibraryLoader.loadLibrary("liveffect")) {
                C1614180rzx.LIZ(6, "webcast", "loaded liveffect success.");
                return;
            }
            throw new AndroidRuntimeException("Load Failed!");
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.liveffect.EffectWrapper", "<clinit>", "java/lang/Throwable", ProfileManager.VERSION);
            C1614180rzx.LIZ(6, "webcast", O.C("load liveffect failed: ", th.getMessage()));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }

    public final void setMHeight(int i) {
        this.mHeight = i;
    }

    public final void setMWidth(int i) {
        this.mWidth = i;
    }

    @Override // com.bytedance.velivepusher.engine.NativeObject
    public void setNativeObj(long j) {
        super.setNativeObj(j);
    }

    @Override // X.InterfaceC630350OhC
    public void insertEffectLicense(String str) {
        if (str != null) {
            nativeInsertABLicense(str);
        }
    }

    public final int setAlgorithmRequirment(long j) {
        return nativeSetAlgorithmRequirment(j);
    }

    public final void setEffectEdgeLog(InterfaceC630560OhX interfaceC630560OhX) {
        this.mEffectEdgeLog = new WeakReference<>(interfaceC630560OhX);
    }

    @Override // X.InterfaceC630350OhC
    public void setExpressionDetectListener(IVideoEffectProcessor.ExpressionDetectListener expressionDetectListener) {
        if (!this.mValid) {
            return;
        }
        this.mExpressionListener = expressionDetectListener;
    }

    @Override // X.InterfaceC630350OhC
    public void setFaceDetectListener(IVideoEffectProcessor.FaceDetectListener faceDetectListener) {
        if (!this.mValid) {
            return;
        }
        this.mFaceListener = faceDetectListener;
    }

    public void setMicrophoneDetectListener(IVideoEffectProcessor.MicrophoneDetectListener microphoneDetectListener) {
        if (!this.mValid) {
            return;
        }
        this.mMicrophoneListener = microphoneDetectListener;
    }

    @Override // X.InterfaceC630350OhC
    public int destroyEffectTrack(long j) {
        if (!this.mValid) {
            return -1;
        }
        return nativeDestroyEffectTrack(j);
    }

    @Override // X.InterfaceC630350OhC
    public int effectAudioSetPlaybackDeviceType(int i) {
        if (!this.mValid) {
            return -1;
        }
        return nativeEffectAudioSetPlaybackDeviceType(i);
    }

    public final AlgorithmResult getAlgorithmResult(long j) {
        AlgorithmResult algorithmResultNativeCreateAlgorithmResult = nativeCreateAlgorithmResult();
        algorithmResultNativeCreateAlgorithmResult.setMFlags(nativeGetAlgorithmResult(algorithmResultNativeCreateAlgorithmResult, j));
        return algorithmResultNativeCreateAlgorithmResult;
    }

    @Override // X.InterfaceC630350OhC
    public ByteBuffer getContourInfo(AlgorithmResult algorithmResult) {
        if (this.mValid && algorithmResult != null) {
            return nativeGetContourInfo(algorithmResult);
        }
        return null;
    }

    public final String getEffectABInfo(String str) {
        String strLJ = C630570OhY.LJ(str);
        Intrinsics.checkNotNullExpressionValue(strLJ, "requestABInfoWithLicense(license)");
        return strLJ;
    }

    @Override // X.InterfaceC630350OhC
    public String getEventTrackingData(int i) {
        if (!this.mValid) {
            return null;
        }
        return nativeGetEventTrackingData(i);
    }

    public int notifyKeyboardHide(boolean z) {
        if (!this.mValid) {
            return -1;
        }
        return nativeNotifyKeyboardHide(z);
    }

    public final void onMicrophoneDetectResultCallback(float f) {
        IVideoEffectProcessor.MicrophoneDetectListener microphoneDetectListener;
        if (this.mValid && (microphoneDetectListener = this.mMicrophoneListener) != null) {
            Intrinsics.checkNotNull(microphoneDetectListener);
            microphoneDetectListener.onMicrophoneDetectResultCallback(f);
        }
    }

    @Override // X.InterfaceC630350OhC
    public int resetEventTrackingData(int i) {
        if (!this.mValid) {
            return -1;
        }
        return nativeResetEventTrackingData(i);
    }

    @Override // X.InterfaceC630350OhC
    public void setAlgorithmAB(boolean z) {
        if (!this.mValid) {
            return;
        }
        nativeSetAlgorithmAB(z);
    }

    @Override // X.InterfaceC630350OhC
    public int setAssetManager(AssetManager assetManager) {
        Intrinsics.checkNotNullParameter(assetManager, "assetManager");
        return nativeSetAssetManager(assetManager);
    }

    @Override // X.InterfaceC630350OhC
    public int setAudioEffectConfig(String resPath) {
        Intrinsics.checkNotNullParameter(resPath, "resPath");
        return nativeUpdateAudioConfig(resPath);
    }

    public final void setAudioPlayer(long j) {
        if (j == 0) {
            return;
        }
        nativeSetAudioPlayer(j);
    }

    @Override // X.InterfaceC630350OhC
    public void setContourInfoIndex(String interactId) {
        Intrinsics.checkNotNullParameter(interactId, "interactId");
        if (!this.mValid) {
            return;
        }
        nativeSetContourInfoInteractId(interactId);
    }

    @Override // X.InterfaceC630350OhC
    public int setEffect(String str) {
        if (!this.mValid) {
            return -1;
        }
        return nativeSetEffect(NonNull(str));
    }

    public int setEffectLicense(String str) {
        if (str != null) {
            return nativeSetABLicense(str);
        }
        return 0;
    }

    @Override // X.InterfaceC630350OhC
    public void setEffectLogLevel(int i) {
        if (!this.mValid) {
            return;
        }
        nativeSetEffectLogLevel(i);
    }

    @Override // X.InterfaceC630350OhC
    public void setEnableAlgorithmSyncer(boolean z) {
        if (!this.mValid) {
            return;
        }
        nativeSetEnableAlgorithmSyncer(z);
    }

    @Override // X.InterfaceC630350OhC
    public void setEnableThreeBuffer(boolean z) {
        if (!this.mValid) {
            return;
        }
        nativeSetEnableThreeBuffer(z);
    }

    public int setFaceAttribute(boolean z) {
        if (!this.mValid) {
            return -1;
        }
        return nativeSetFaceAttribute(z);
    }

    public void setMusicNodeFilePath(String filePath) {
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        if (!this.mValid) {
            return;
        }
        nativeSetMusicNodeFilePath(filePath);
    }

    @Override // X.InterfaceC630350OhC
    public int setResourceFinder(Object resourceFinder) {
        Intrinsics.checkNotNullParameter(resourceFinder, "resourceFinder");
        return nativeSetResourceFinder(resourceFinder);
    }

    @Override // X.InterfaceC630350OhC
    public int setSendContourInfoType(int i) {
        if (!this.mValid) {
            return -1;
        }
        return nativeSetSendContourInfoType(i);
    }

    @Override // X.InterfaceC630350OhC
    public int startEffectTrack(long j) {
        if (!this.mValid) {
            return -1;
        }
        return nativeStartEffectTrack(j);
    }

    public EffectWrapper(boolean z) {
        this.isEdgeRender = z;
        this.mEffectEdgeLog = new WeakReference<>(null);
        if (checkVersion()) {
            nativeCreateEffectWrapper();
        }
    }

    public boolean detectFaceFromBitMap(Bitmap resPic) {
        Intrinsics.checkNotNullParameter(resPic, "resPic");
        if (!this.mValid || nativeDetectFaceFromBitMap(resPic) != 0) {
            return false;
        }
        return true;
    }

    public float getFilterIntensity(String resPath) {
        Intrinsics.checkNotNullParameter(resPath, "resPath");
        if (!this.mValid) {
            return -1.0f;
        }
        return nativeGetFilterIntensity(resPath);
    }

    @Override // X.InterfaceC630350OhC
    public void init(C630430OhK config) {
        Intrinsics.checkNotNullParameter(config, "config");
        if (!this.mValid) {
            return;
        }
        nativeConfigEffect(config.LIZ, config.LIZIZ, NonNull(config.LIZJ), NonNull(config.LIZLLL), config.LJFF, config.LJI, NonNull(config.LJ), GLThreadManager.getConfigGLVersion(true));
    }

    public final void onFaceDetectResultCallback(int i) {
        if (!this.mValid) {
            return;
        }
        try {
            IVideoEffectProcessor.FaceDetectListener faceDetectListener = this.mFaceListener;
            if (faceDetectListener != null) {
                Intrinsics.checkNotNull(faceDetectListener);
                faceDetectListener.onFaceDetectResultCallback(i);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.liveffect.EffectWrapper", "onFaceDetectResultCallback", "java/lang/Throwable", ProfileManager.VERSION);
            AVLog.logToIODevice2(6, "EffectWrapper", "onFaceDetectResultCallback exception. ", th, 37, 30000);
        }
    }

    public int setAudioRecognizeDict(Map<String, String[]> map) {
        String str;
        if (!this.mValid) {
            return -1;
        }
        String str2 = "";
        if (map != null) {
            String strRelease = "";
            for (Map.Entry<String, String[]> entry : map.entrySet()) {
                String key = entry.getKey();
                for (String str3 : entry.getValue()) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(strRelease);
                    if (strRelease.length() == 0) {
                        str = "";
                    } else {
                        str = Constants.ACCEPT_TIME_SEPARATOR_SP;
                    }
                    sb.append(str);
                    sb.append(key);
                    sb.append(':');
                    sb.append(str3);
                    strRelease = StringBuilderCache.release(sb);
                }
            }
            str2 = strRelease;
        }
        return nativeSetAudioRecognizeDict(str2);
    }

    @Override // X.InterfaceC630350OhC
    public void setEffectMsgListener(IVideoEffectProcessor.EffectMsgListener effectMsgListener) {
        if (!this.mValid) {
            return;
        }
        IVideoEffectProcessor.EffectMsgListener effectMsgListener2 = this.mEffectMsgListener;
        if (effectMsgListener2 != null) {
            C630570OhY.LIZLLL(effectMsgListener2);
            this.mEffectMsgListener = null;
        }
        if (effectMsgListener != null) {
            this.mEffectMsgListener = effectMsgListener;
            C630570OhY c630570OhYLIZIZ = C630570OhY.LIZIZ();
            synchronized (c630570OhYLIZIZ) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Add listener: ");
                sb.append(effectMsgListener);
                C1614180rzx.LIZ(3, "VideoEffectUtilsWrapper", StringBuilderCache.release(sb));
                if (c630570OhYLIZIZ.LIZ(effectMsgListener) != null) {
                    C1614180rzx.LIZ(5, "VideoEffectUtilsWrapper", "Already exist listener");
                    return;
                }
                if (c630570OhYLIZIZ.LIZJ != null) {
                    C630580OhZ c630580OhZ = new C630580OhZ(effectMsgListener);
                    Object objCom_ss_android_ugc_aweme_lancet_ProxyLancet_newProxyInstance = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ProxyLancet_newProxyInstance(C630570OhY.class.getClassLoader(), new Class[]{c630570OhYLIZIZ.LIZIZ}, c630580OhZ);
                    try {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("Add listener ");
                        sb2.append(objCom_ss_android_ugc_aweme_lancet_ProxyLancet_newProxyInstance);
                        C1614180rzx.LIZ(4, "VideoEffectUtilsWrapper", StringBuilderCache.release(sb2));
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(c630570OhYLIZIZ.LIZJ, null, new Object[]{objCom_ss_android_ugc_aweme_lancet_ProxyLancet_newProxyInstance});
                        c630580OhZ.b = new WeakReference<>(objCom_ss_android_ugc_aweme_lancet_ProxyLancet_newProxyInstance);
                        synchronized (c630570OhYLIZIZ.LIZ) {
                            ((ArrayList) c630570OhYLIZIZ.LIZ).add(c630580OhZ);
                        }
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.a.liveffect.uti.VideoEffectUtilsWrapper", "addListener", "java/lang/Throwable", ProfileManager.VERSION);
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("AddListener failed ");
                        sb3.append(Log.getStackTraceString(th));
                        C1614180rzx.LIZ(6, "VideoEffectUtilsWrapper", StringBuilderCache.release(sb3));
                    }
                }
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:37:0x02c5, code lost:
    
        r4 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x02c6, code lost:
    
        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, "c.b.a.liveffect.EffectWrapper", "onExpressionDetectResultCallback", "java/lang/Throwable", com.bytedance.common.profilesdk.ProfileManager.VERSION);
        com.ss.avframework.utils.AVLog.logToIODevice2(6, "EffectWrapper", "onExpressionDetectResultCallback exception. ", r4, 38, 30000);
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x02dd, code lost:
    
        return;
     */
    /* JADX WARN: Removed duplicated region for block: B:29:0x005d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onExpressionDetectResultCallback(int r8) {
        /*
            Method dump skipped, instructions count: 734
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.liveffect.EffectWrapper.onExpressionDetectResultCallback(int):void");
    }

    public final int refreshAlgorithmRequirment(long j, long j2) {
        return nativeRefreshAlgorithmRequirment(j, j2);
    }

    private final <T> boolean CheckCount(T[] tArr, int i) {
        int length;
        if (tArr != null) {
            length = tArr.length;
        } else {
            length = 0;
        }
        if (i != length) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC630350OhC
    public int composerSetMode(int i, int i2) {
        if (!this.mValid) {
            return -1;
        }
        return nativeComposerSetMode(i, i2);
    }

    @Override // X.InterfaceC630350OhC
    public int enableFindContour(boolean z, String algorithmJson) {
        Intrinsics.checkNotNullParameter(algorithmJson, "algorithmJson");
        if (!this.mValid) {
            return -1;
        }
        return nativeEnableFindContour(z, algorithmJson);
    }

    @Override // X.InterfaceC630350OhC
    public void processDoubleClickEvent(float f, float f2) {
        if (!this.mValid) {
            return;
        }
        nativeProcessDoubleClickEvent(f, f2);
    }

    @Override // X.InterfaceC630350OhC
    public void processLongPressEvent(float f, float f2) {
        if (!this.mValid) {
            return;
        }
        nativeProcessLongPressEvent(f, f2);
    }

    public void processRotationEvent(float f, float f2) {
        if (!this.mValid) {
            return;
        }
        nativeProcessRotationEvent(f, f2);
    }

    @Override // X.InterfaceC630350OhC
    public void processScaleEvent(float f, float f2) {
        if (!this.mValid) {
            return;
        }
        nativeProcessScaleEvent(f, f2);
    }

    @Override // X.InterfaceC630350OhC
    public void processTouchEvent(float f, float f2) {
        if (!this.mValid) {
            return;
        }
        nativeProcessTouchEvent(f, f2);
    }

    public int setCustomEffectOrientation(String str, int i) {
        if (!this.mValid) {
            return -1;
        }
        return nativeSetCustomEffectOrientation(NonNull(str), i);
    }

    @Override // X.InterfaceC630350OhC
    public int setEffectABInfo(JSONObject config, String str) {
        Intrinsics.checkNotNullParameter(config, "config");
        Companion.getClass();
        return C630470OhO.LIZ(config, str);
    }

    @Override // X.InterfaceC630350OhC
    public void setRenderCacheInt(String key, int i) {
        Intrinsics.checkNotNullParameter(key, "key");
        if (!this.mValid) {
            return;
        }
        nativeRenderCacheInt(key, i);
    }

    @Override // X.InterfaceC630350OhC
    public int stopEffectTrack(long j, boolean z) {
        if (!this.mValid) {
            return -1;
        }
        return nativeStopEffectTrack(j, z);
    }

    public int composerAppendNodes(String[] strArr, int i) {
        if (!this.mValid || !CheckCount(strArr, i)) {
            return -1;
        }
        return nativeComposerAppendNodes(strArr, i);
    }

    public int composerReloadNodes(String[] strArr, int i) {
        if (!this.mValid || !CheckCount(strArr, i)) {
            return -1;
        }
        return nativeComposerReloadNodes(strArr, i);
    }

    @Override // X.InterfaceC630350OhC
    public int composerRemoveNodes(String[] strArr, int i) {
        if (!this.mValid || !CheckCount(strArr, i)) {
            return -1;
        }
        return nativeComposerRemoveNodes(strArr, i);
    }

    @Override // X.InterfaceC630350OhC
    public int composerSetNodes(String[] strArr, int i) {
        if (!this.mValid || !CheckCount(strArr, i)) {
            return -1;
        }
        return nativeComposerSetNodes(strArr, i);
    }

    public final void getAlgorithmResult(AlgorithmResult result, long j) {
        Intrinsics.checkNotNullParameter(result, "result");
        result.setMFlags(nativeGetAlgorithmResult(result, j));
    }

    @Override // X.InterfaceC630350OhC
    public int setCustomEffect(String str, String str2) {
        if (!this.mValid) {
            return -1;
        }
        return nativeRenderCacheTexture(NonNull(str), NonNull(str2));
    }

    public int setCustomEffectBitmap(String str, Bitmap bitmap) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        if (!this.mValid) {
            return 0;
        }
        return nativeRenderCacheBitmap(NonNull(str), bitmap);
    }

    @Override // X.InterfaceC630350OhC
    public void setRenderCacheString(String str, String str2) {
        if (!this.mValid) {
            return;
        }
        nativeRenderCacheString(NonNull(str), NonNull(str2));
    }

    public int setFilter(String str, float f) {
        if (!this.mValid) {
            return -1;
        }
        return nativeSetFilter(NonNull(str), f, false);
    }

    @Override // X.InterfaceC630350OhC
    public void processTouchDownEvent(float f, float f2, int i) {
        if (!this.mValid) {
            return;
        }
        nativeProcessTouchDownEvent(f, f2, i);
    }

    @Override // X.InterfaceC630350OhC
    public void processTouchUpEvent(float f, float f2, int i) {
        if (!this.mValid) {
            return;
        }
        nativeProcessTouchUpEvent(f, f2, i);
    }

    public int setBeautify(String str, float f, float f2) {
        if (!this.mValid) {
            return -1;
        }
        return nativeSetBeautify(NonNull(str), f, f2);
    }

    public int setFilter(String str, float f, boolean z) {
        if (!this.mValid) {
            return -1;
        }
        return nativeSetFilter(NonNull(str), f, z);
    }

    public int setReshape(String str, float f, float f2) {
        if (!this.mValid) {
            return -1;
        }
        return nativeSetReshape(NonNull(str), f, f2);
    }

    @Override // X.InterfaceC630350OhC
    public int composerAppendNodesWithTags(String[] strArr, int i, String[] strArr2) {
        if (!this.mValid || !CheckCount(strArr, i) || !CheckCount(strArr2, i)) {
            return -1;
        }
        return nativeComposerAppendNodesWithTags(strArr, i, strArr2);
    }

    public int composerCheckNodeExclusion(String nodePath, String nodeTag, int[] result) {
        Intrinsics.checkNotNullParameter(nodePath, "nodePath");
        Intrinsics.checkNotNullParameter(nodeTag, "nodeTag");
        Intrinsics.checkNotNullParameter(result, "result");
        if (!this.mValid) {
            return -1;
        }
        return nativeComposerCheckNodeExclusion(nodePath, nodeTag, result);
    }

    public int composerReloadNodesWithTags(String[] strArr, int i, String[] strArr2) {
        if (!this.mValid || !CheckCount(strArr, i) || !CheckCount(strArr2, i)) {
            return -1;
        }
        return nativeComposerReloadNodesWithTags(strArr, i, strArr2);
    }

    @Override // X.InterfaceC630350OhC
    public int composerSetNodesWithTags(String[] strArr, int i, String[] strArr2) {
        if (!this.mValid || !CheckCount(strArr, i) || !CheckCount(strArr2, i)) {
            return -1;
        }
        return nativeComposerSetNodesWithTags(strArr, i, strArr2);
    }

    public int composerUpdateNode(String str, String str2, float f) {
        if (!this.mValid) {
            return -1;
        }
        return nativeComposerUpdateNode(NonNull(str), NonNull(str2), f);
    }

    public void setDoubleViewRect(double d, double d2, double d3, double d4) {
        if (this.mValid) {
            nativeSetDoubleViewRect(d, d2, d3, d4);
        }
    }

    public final int onReceiveEffectMessage(int i, int i2, int i3, String str) {
        if (!this.mValid) {
            return -1;
        }
        IVideoEffectProcessor.EffectMsgListener effectMsgListener = this.mEffectMsgListener;
        if (effectMsgListener != null) {
            effectMsgListener.onMessageReceived(i, i2, i3, str);
            return 0;
        }
        return 0;
    }

    @Override // X.InterfaceC630350OhC
    public int sendEffectMsg(int i, int i2, int i3, String str) {
        if (!this.mValid) {
            return -1;
        }
        return nativeSendEffectMsg(i, i2, i3, NonNull(str));
    }

    @Override // X.InterfaceC630350OhC
    public int setEffectTrackOutputTexture(long j, int i, int i2, int i3) {
        if (!this.mValid) {
            return -1;
        }
        return nativeSetEffectTrackOutputTexture(j, i, i2, i3);
    }

    @Override // X.InterfaceC630350OhC
    @Deprecated(level = DeprecationLevel.WARNING, message = "内部实现不完整")
    public int startAudioRecognize(ByteBuffer buffer, int i, int i2, int i3) {
        Intrinsics.checkNotNullParameter(buffer, "buffer");
        if (!this.mValid) {
            return -1;
        }
        return nativeStartAudioRecognize(buffer, i, i2, i3);
    }

    public int composerExclusionCompare(String newNodePath, String oldNodePath, String nodeKey, int[] result) {
        Intrinsics.checkNotNullParameter(newNodePath, "newNodePath");
        Intrinsics.checkNotNullParameter(oldNodePath, "oldNodePath");
        Intrinsics.checkNotNullParameter(nodeKey, "nodeKey");
        Intrinsics.checkNotNullParameter(result, "result");
        if (!this.mValid) {
            return -1;
        }
        return nativeComposerExclusionCompare(newNodePath, oldNodePath, nodeKey, result);
    }

    public int composerUpdateMultipleNodes(int i, String[] nodePaths, String[] nodeKeys, float[] nodeValues) {
        Intrinsics.checkNotNullParameter(nodePaths, "nodePaths");
        Intrinsics.checkNotNullParameter(nodeKeys, "nodeKeys");
        Intrinsics.checkNotNullParameter(nodeValues, "nodeValues");
        if (!this.mValid) {
            return -1;
        }
        return nativeComposerUpdateMultipleNodes(i, nodePaths, nodeKeys, nodeValues);
    }

    public int setBeautify(String str, float f, float f2, float f3) {
        if (!this.mValid) {
            return -1;
        }
        return nativeSetBeautifyWithSharp(NonNull(str), f, f2, f3);
    }

    public int setInputText(String input_text, int i, int i2, String cArg3) {
        Intrinsics.checkNotNullParameter(input_text, "input_text");
        Intrinsics.checkNotNullParameter(cArg3, "cArg3");
        if (!this.mValid) {
            return -1;
        }
        return nativeSetInputText(input_text, i, i2, cArg3);
    }

    public int updateEffectTrackStickerIntensity(long j, String paths, String key, float f) {
        Intrinsics.checkNotNullParameter(paths, "paths");
        Intrinsics.checkNotNullParameter(key, "key");
        if (!this.mValid) {
            return -1;
        }
        return nativeUpdateEffectTrackStickerIntensity(j, paths, key, f);
    }

    @Override // X.InterfaceC630350OhC
    public void processPanEvent(float f, float f2, float f3, float f4, float f5) {
        if (!this.mValid) {
            return;
        }
        nativeProcessPanEvent(f, f2, f3, f4, f5);
    }

    @Override // X.InterfaceC630350OhC
    public int processStrangeVoice(Buffer buffer, int i, int i2, int i3, long j) {
        Intrinsics.checkNotNullParameter(buffer, "buffer");
        return nativeAudioStrangeVoiceProcess(buffer, i, i2, i3, j);
    }

    public int composerReplaceNodesWithTags(String[] strArr, int i, String[] strArr2, int i2, String[] strArr3) {
        if (!this.mValid || !CheckCount(strArr, i) || !CheckCount(strArr2, i2) || !CheckCount(strArr3, i2)) {
            return -1;
        }
        return nativeComposerReplaceNodesWithTags(strArr, i, strArr2, i2, strArr3);
    }

    @Override // X.InterfaceC630350OhC
    public int effectAudioProcessData(Buffer buffer, int i, int i2, int i3, Buffer bufferOut) {
        Intrinsics.checkNotNullParameter(buffer, "buffer");
        Intrinsics.checkNotNullParameter(bufferOut, "bufferOut");
        if (!this.mValid) {
            return -1;
        }
        return nativeEffectAudioProcessData(buffer, i, i2, i3, bufferOut);
    }

    @Override // X.InterfaceC630350OhC
    public int setEffectTrackStickerPaths(long j, String[] paths, int[] ids, int i, String stickerConfigs) {
        Intrinsics.checkNotNullParameter(paths, "paths");
        Intrinsics.checkNotNullParameter(ids, "ids");
        Intrinsics.checkNotNullParameter(stickerConfigs, "stickerConfigs");
        if (!this.mValid) {
            return -1;
        }
        return nativeSetEffectTrackStickerPaths(j, paths, ids, i, stickerConfigs);
    }

    public int setFilter(String str, String str2, float f, float f2, float f3) {
        if (!this.mValid) {
            return -1;
        }
        return nativeSetTwoFilters(NonNull(str), NonNull(str2), f3, f, f2, false);
    }

    public void enableExpressionDetect(boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6) {
        if (!this.mValid) {
            return;
        }
        nativeEnableExpressionDetect(z, z2, z3, z4, z5, z6);
    }

    public int setFilter(String str, String str2, float f, float f2, float f3, boolean z) {
        if (!this.mValid) {
            return -1;
        }
        return nativeSetTwoFilters(NonNull(str), NonNull(str2), f3, f, f2, z);
    }

    public final int process(int i, int i2, int i3, int i4, long j, boolean z) {
        this.mWidth = i2;
        this.mHeight = i3;
        if (!this.mValid) {
            return -1;
        }
        return nativeProcess(i, i2, i3, i4, j, null, null, null, z, 0, 0L);
    }

    @Override // X.InterfaceC630350OhC
    public void processTouchEventWithTouchType(long j, float f, float f2, float f3, float f4, int i, int i2) {
        if (!this.mValid) {
            return;
        }
        nativeProcessTouchEventWithTouchType(j, f, f2, f3, f4, i, i2);
    }

    public final int process(int i, int i2, int i3, int i4, long j, boolean z, long j2) {
        this.mWidth = i2;
        this.mHeight = i3;
        if (!this.mValid) {
            return -1;
        }
        return nativeProcess(i, i2, i3, i4, j, null, null, null, z, 0, j2);
    }

    @Override // X.InterfaceC630350OhC
    public int process(int i, int i2, int i3, int i4, int i5, long j, boolean z) {
        this.mWidth = i2;
        this.mHeight = i3;
        if (!this.mValid) {
            return -1;
        }
        return nativeProcess(i, i2, i3, i4, j, null, null, null, z, i5, 0L);
    }

    @Override // X.InterfaceC630350OhC
    public int process(int i, int i2, int i3, int i4, int i5, RoiInfo roiInfo, FaceInfo faceInfo, long j, boolean z, long j2) {
        this.mWidth = i2;
        this.mHeight = i3;
        if (!this.mValid) {
            return -1;
        }
        return nativeProcess(i, i2, i3, i4, j, null, roiInfo, faceInfo, z, i5, j2);
    }

    @Override // X.InterfaceC630350OhC
    public int processV2(int i, int i2, int i3, int i4, int i5, RoiInfo roiInfo, FaceInfo faceInfo, long[] timeStampNS, boolean z, long j) {
        Intrinsics.checkNotNullParameter(roiInfo, "roiInfo");
        Intrinsics.checkNotNullParameter(timeStampNS, "timeStampNS");
        this.mWidth = i2;
        this.mHeight = i3;
        if (!this.mValid) {
            return -1;
        }
        return nativeProcessV2(i, i2, i3, i4, timeStampNS, null, roiInfo, faceInfo, z, i5, j);
    }
}
