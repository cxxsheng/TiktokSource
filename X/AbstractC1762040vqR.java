package X;

import android.content.Context;
import android.content.res.AssetManager;
import android.graphics.Bitmap;
import android.view.Surface;
import com.bef.effectsdk.message.MessageCenter;
import com.ss.android.medialib.model.EnigmaResult;
import com.ss.android.medialib.presenter.IStickerRequestCallback;
import com.ss.android.ttve.model.VEFrame;
import com.ss.android.ttve.model.VERenderContext;
import com.ss.android.ttve.model.VETrackParams;
import com.ss.android.ttvecamera.systemresmanager.TESystemResManager;
import com.ss.android.vesdk.EventTrace;
import com.ss.android.vesdk.FluencyTrackingCallback;
import com.ss.android.vesdk.VEAudioCapture;
import com.ss.android.vesdk.VEAudioCaptureSettings;
import com.ss.android.vesdk.VEAudioEncodeSettings;
import com.ss.android.vesdk.VECameraFrameTime;
import com.ss.android.vesdk.VECameraSettings;
import com.ss.android.vesdk.VECherEffectParam;
import com.ss.android.vesdk.VECommonCallback;
import com.ss.android.vesdk.VEConfigCenter;
import com.ss.android.vesdk.VEDataSource;
import com.ss.android.vesdk.VEDebugSettings;
import com.ss.android.vesdk.VEDisplaySettings;
import com.ss.android.vesdk.VEDuetLayout;
import com.ss.android.vesdk.VEDuetSettings;
import com.ss.android.vesdk.VEEffectParams;
import com.ss.android.vesdk.VEFocusSettings;
import com.ss.android.vesdk.VEGestureEvent;
import com.ss.android.vesdk.VEGetFrameSettings;
import com.ss.android.vesdk.VEListener;
import com.ss.android.vesdk.VEMulticamMode;
import com.ss.android.vesdk.VEPreviewRadio;
import com.ss.android.vesdk.VEPreviewSettings;
import com.ss.android.vesdk.VEReactSettings;
import com.ss.android.vesdk.VERecordMode;
import com.ss.android.vesdk.VERecorder;
import com.ss.android.vesdk.VESafeAreaParams;
import com.ss.android.vesdk.VEShotScreenSettings;
import com.ss.android.vesdk.VESize;
import com.ss.android.vesdk.VETouchPointer;
import com.ss.android.vesdk.VEVideoEncodeSettings;
import com.ss.android.vesdk.VEVolumeParam;
import com.ss.android.vesdk.VEWatermarkParam;
import com.ss.android.vesdk.algorithm.VEBachAlgorithmParam;
import com.ss.android.vesdk.algorithm.VEFaceBeautifyDetectExtParam;
import com.ss.android.vesdk.audio.VEAudioCaptureListener;
import com.ss.android.vesdk.camera.ICameraCapture;
import com.ss.android.vesdk.camera.ICameraPreview;
import com.ss.android.vesdk.clipparam.VEClipTimelineParam;
import com.ss.android.vesdk.effect.IEffect;
import com.ss.android.vesdk.filterparam.VEEffectFilterParam;
import com.ss.android.vesdk.lens.VEBaseRecorderLensParams;
import com.ss.android.vesdk.listener.VERetCallback;
import com.ss.android.vesdk.model.VEPrePlayParams;
import com.ss.android.vesdk.model.VERecordPerformanceData;
import com.ss.android.vesdk.runtime.VEMapBufferInfo;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* renamed from: X.0vqR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public abstract class AbstractC1762040vqR {
    public VEAudioEncodeSettings mAudioEncodeSettings;
    public InterfaceC1755960vgd mAudioRecorderStateListener;
    public String mBgmPath;
    public int mBgmType;
    public VECameraSettings mCameraSettings;
    public VEListener.VECameraStateExtListener mCameraStateListener;
    public VERecorder.VECameraZoomListener mCameraZoomListener;
    public Context mContext;
    public boolean mCreateEffectUseAmazing;
    public InterfaceC1761580vph mDetectListener;
    public String mDetectModelsDir;
    public InterfaceC1761570vpg mEffectAudioManagerCallback;
    public VEEffectFilterParam mEffectFilterparam;
    public boolean mEnablePBO;
    public boolean mEnableWaterMark;
    public boolean mIsBindingViewMode;
    public VECameraSettings.CAMERA_FACING_ID mLastCameraFacing;
    public MessageCenter.Listener mMessageListener;
    public VERecorder.OnFrameAvailableListenerExt mOnFrameAvailableListenerExt;
    public InterfaceC1757120viV mPictureTakenProxyListener;
    public InterfaceC1761610vpk mPreviewDataCallbackListener;
    public InterfaceC1756060vgn mRecorderPreviewListener;
    public InterfaceC1763140vsD mRecorderStateListener;
    public C1761840vq7 mRenderView;
    public AbstractC1757240vih mResManager;
    public C0RM2 mSATZoomListener;
    public InterfaceC1761560vpf mShaderZoomListener;
    public IStickerRequestCallback mStickerRequestCallback;
    public TESystemResManager mSystemResManager;
    public long mTrimIn;
    public VEAudioCapture mVEAudioCapture;
    public InterfaceC1755940vgb mVEAudioRecordStateCallback;
    public InterfaceC705020ReL mVECherEffectParamCallback;
    public VEDuetSettings mVEDuetSettings;
    public InterfaceC1761630vpm mVEEffectAlgorithmCallback;
    public InterfaceC1762840vrj mVEFaceInfoCallback;
    public InterfaceC1761650vpo mVEHandDetectCallback;
    public InterfaceC1757130viW mVEPreviewRadioListener;
    public VEReactSettings mVEReactSettings;
    public InterfaceC1757100viT mVESceneDetectCallback;
    public InterfaceC1762970vrw mVESkeletonDetectCallback;
    public InterfaceC1763440vsh mVESmartBeautyCallback;
    public VEWatermarkParam mVEWatermarkParam;
    public InterfaceC1755950vgc mVeAudioRecordVolumeCallback;
    public InterfaceC1756020vgj mVeVoiceActivityDetectionCallback;
    public VEVideoEncodeSettings mVideoEncodeSettings;
    public final ArrayList<InterfaceC1763150vsE> mRecStateListeners = new ArrayList<>();
    public final Object mRecStateLisLock = new Object();
    public C1763750vtC<InterfaceC1757110viU> mVESlamDetectListeners = new C1763750vtC<>();
    public HashMap<Integer, Object> callbackMap = new HashMap<>();
    public final Object mCallbackMapLock = new Object();
    public long voiceHandler = -1;
    public VERecordMode mVERecordMode = VERecordMode.DEFAULT;
    public long mTrimOut = -1;
    public int mPreviewRadioMode = VEPreviewRadio.RADIO_FULL.ordinal();
    public VESize mRenderViewSize = null;
    public boolean mRenderViewSizeChanged = false;
    public C1763500vsn mCurBeauty = new Object() { // from class: X.0vsn
    };
    public VEEffectFilterParam mCurEffectRequest = new VEEffectFilterParam();
    public C1755540vfx mCurFilter = new C1755540vfx();
    public C1763520vsp mCurReShape = new Object() { // from class: X.0vsp
    };
    public C1763510vso mCurMakeup = new Object() { // from class: X.0vso
    };
    public VEVolumeParam mVolumes = new VEVolumeParam();
    public VESize mVideoOutputSize = new VESize(0, 0);
    public float mPaddingBottomInRadio34 = 0.125f;
    public float mViewportPaddingBottomInRadio34 = 0.125f;
    public boolean mForceFirstFrameHasEffect = false;
    public boolean mEnableAEC = false;
    public boolean mUseFlip = false;
    public String mAECModelPath = null;
    public boolean mVolumeDetect = false;
    public AssetManager mAssetManager = null;
    public boolean mIsSupportStyleFeature = false;
    public int recordLagCount = 0;
    public int recordSeriousLagCount = 0;
    public int recordLagMaxDuration = 0;
    public int recordLagTotalDuration = 0;
    public float recordRenderFps = 0.0f;
    public float recordRenderDropFps = 0.0f;
    public int recordCount = 0;
    public float recordWriteFps = 0.0f;
    public int previewLagCount = 0;
    public int previewSeriousLagCount = 0;
    public int previewSubLagCount = 0;
    public int previewLagMaxDuration = 0;
    public int previewSubLagMaxDuration = 0;
    public int previewLagTotalDuration = 0;
    public int previewSubLagTotalDuration = 0;
    public float previewRenderFps = 0.0f;
    public float previewSubRenderFps = 0.0f;
    public float previewDropFps = 0.0f;
    public double recordPreviewFpsStart = 0.0d;
    public double recordPreviewFpsEnd = 0.0d;
    public double renderFrameTime = 0.0d;
    public double renderEffectTime = 0.0d;
    public float cameraOpenpreviewFirstNFrameIntervalsAverageMS = -1.0f;
    public float previewFirstNFrameIntervalsAverageMS = -1.0f;
    public float recordFirstNFrameIntervalsAverageMS = -1.0f;
    public boolean mEnableEarBack = false;
    public boolean mIsEnableVBoost = false;
    public boolean mAttachAudioFromOther = false;
    public VEMulticamMode mMulticamEffectMode = VEMulticamMode.NONE;
    public InterfaceC1763600vsx recordScanControl = new C1762130vqa(this);
    public InterfaceC1761500vpZ recordMotionPhotoControl = new InterfaceC1761500vpZ(this) { // from class: X.0vra
        public final AbstractC1762040vqR a;

        @Override // X.InterfaceC1761500vpZ
        public final int getCurrentDuration() {
            return this.a.getCurrentDuration();
        }

        @Override // X.InterfaceC1761500vpZ
        public final int refreshMotionPhoto() {
            return this.a.refreshMotionPhoto();
        }

        {
            this.a = this;
        }

        @Override // X.InterfaceC1761500vpZ
        public final int LJJLIIIJ(int i) {
            return this.a.flush(i);
        }
    };
    public boolean mIsBackendReady = false;

    public void addDataSource(VEDataSource vEDataSource) {
    }

    public boolean addMetadata(String str, String str2) {
        return false;
    }

    public boolean addPipRenderTarget(Surface surface, int i, int i2, Bitmap bitmap, boolean z) {
        return false;
    }

    public abstract void addSticker(Bitmap bitmap, int i, int i2);

    public int animateImagePathsToPreview(List<String> list, List<String> list2) {
        return -1;
    }

    public abstract int animateImageToPreview(String str, String str2, boolean z);

    public int animateImagesToPreview(List<String> list, List<VEFrame> list2, boolean z) {
        return -1;
    }

    public abstract int appendComposerNodes(String[] strArr, int i);

    public abstract void capture(int i, int i2, int i3, boolean z, boolean z2, InterfaceC1761600vpj interfaceC1761600vpj, InterfaceC1761590vpi interfaceC1761590vpi);

    public abstract void capture(int i, boolean z, boolean z2, InterfaceC1761600vpj interfaceC1761600vpj, InterfaceC1761590vpi interfaceC1761590vpi);

    public void capture(int i, boolean z, boolean z2, boolean z3, boolean z4, InterfaceC1761600vpj interfaceC1761600vpj, InterfaceC1761590vpi interfaceC1761590vpi, VERecorder.IVEFrameShotScreenCallback iVEFrameShotScreenCallback) {
    }

    public void captureNightEnhance(C1763700vt7 c1763700vt7, InterfaceC1761590vpi interfaceC1761590vpi) {
    }

    public abstract void changeDuetVideo(String str, String str2);

    public boolean changePreviewSize(VESize vESize) {
        return false;
    }

    public void changeRecordContentType(VEPreviewSettings.VERecordContentType vERecordContentType) {
    }

    public abstract void changeRecordMode(VERecordMode vERecordMode);

    public void changeRecorderState(int i) {
    }

    public int changeRenderSize(VESize vESize) {
        return 0;
    }

    public abstract int changeSurface(Surface surface);

    public int changeSurface(Surface surface, int i, int i2) {
        return 0;
    }

    public int changeSurface(Surface surface, VERetCallback vERetCallback) {
        return 0;
    }

    public int changeSurfaceSync(Surface surface, int i, int i2) {
        return 0;
    }

    public void changeVideoEncodeSettings(VEVideoEncodeSettings vEVideoEncodeSettings) {
    }

    public abstract int[] checkComposerNodeExclusion(String str, String str2);

    public abstract int[] checkComposerNodeExclusion(String str, String str2, String str3);

    public int[] checkComposerNodeExclusionSync(String str, String str2) {
        return null;
    }

    public int[][] checkComposerNodesExclusionSync(String[] strArr, String[] strArr2) {
        return null;
    }

    public void chooseSlamFace(int i) {
    }

    public void clearAllFrags() {
    }

    public void clearDisplayColor(int i, int i2, int i3, int i4) {
    }

    public void clearDisplayColor(int i, int i2, int i3, int i4, int i5) {
    }

    public abstract void clearSticker();

    public abstract int concat(String str, String str2, int i, String str3, String str4);

    public abstract int concat(String str, String str2, int i, String str3, String str4, int i2);

    public void customInitEffect() {
    }

    public abstract void deleteLastFrag();

    public abstract void disableRender(boolean z);

    public boolean drawEffectToBitmap(Bitmap bitmap) {
        return false;
    }

    public void enable34To916RatioForEffectRender(boolean z) {
    }

    public abstract void enableAudio(boolean z);

    public void enableAudioPlayGlitchMetrics(boolean z) {
    }

    public void enableAudioPlayerFromVE(boolean z) {
    }

    public void enableBachScan(boolean z, VEBachAlgorithmParam vEBachAlgorithmParam) {
    }

    public abstract void enableDuetMicRecord(boolean z);

    public abstract void enableEffect(boolean z);

    public abstract int enableEffectSuperResolution(boolean z, boolean z2);

    public abstract void enableFaceBeautifyDetect(int i);

    public abstract void enableFaceExtInfo(int i);

    public void enableFastCVProcess(int i, boolean z) {
    }

    public void enableFirstFrameBypassEffectFrame(boolean z) {
    }

    public void enableFollowingShotWindowLoopPlayWhenRecord(boolean z) {
    }

    public void enableGetPropTrack(boolean z) {
    }

    public void enableLensProcess(int i, boolean z) {
    }

    public void enablePictureTestMode(boolean z, boolean z2) {
    }

    public void enablePreviewPureColorFakeFrame(boolean z) {
    }

    public void enableRecordBGMToMp4(boolean z) {
    }

    public void enableRecordFlip(boolean z) {
    }

    public abstract void enableScan(boolean z, long j);

    public abstract void enableSceneRecognition(boolean z);

    public abstract void enableSkeletonDetect(boolean z);

    public abstract void enableSmartBeauty(boolean z);

    public abstract void enableStickerRecognition(boolean z);

    public int exportResource(String str) {
        return -1;
    }

    public boolean fetchDistortionInfo(InterfaceC1761620vpl interfaceC1761620vpl) {
        return false;
    }

    public int flush(int i) {
        return -1;
    }

    public void forceVEPermanceRunOnceNow(Boolean bool) {
    }

    public abstract float[] getAECSuggestVolume();

    public VEAudioCaptureListener getAudioConsumer() {
        return null;
    }

    public C1763580vsv getAudioPlayGlitchInfo() {
        return null;
    }

    public int getBGMTrackIndex() {
        return 0;
    }

    public abstract float getCameraFps();

    public VECameraFrameTime getCameraFrameTime() {
        return null;
    }

    public abstract String getComposerNodePaths();

    public abstract float getComposerNodeValue(String str, String str2);

    public VERenderContext getCurVERenderContext() {
        return null;
    }

    public ICameraCapture getCurrentCameraCapture() {
        return null;
    }

    public int getCurrentDuration() {
        return -1;
    }

    public VEDisplaySettings getDisplaySettings() {
        return null;
    }

    public int getDuetAVTrackIndex(int i) {
        return -1;
    }

    public abstract String getDuetAudioPath();

    public IEffect getEffect() {
        return null;
    }

    public String getEffectETData(int i) {
        return null;
    }

    public C702790Rak getEffectFrameCostStatistics() {
        return null;
    }

    public long getEffectHandler() {
        return 0L;
    }

    public C697890RIy getEffectStickerLagInfo() {
        return null;
    }

    public abstract long getEndFrameTime();

    public abstract EnigmaResult getEnigmaResult();

    public HashMap<String, EventTrace> getEventTraceByScene(String str) {
        return null;
    }

    public abstract float getFilterIntensity(String str);

    public C1763530vsq getInternalRecorder() {
        return null;
    }

    public VERecordPerformanceData getLastPerformanceData() {
        return null;
    }

    public int getLastRecordFrameNum() {
        return 0;
    }

    public VEMapBufferInfo getMapBuffer() {
        return null;
    }

    public int getMicState() {
        return 0;
    }

    public long getPerfStageCostByKey(String str) {
        return -1L;
    }

    public InterfaceC1757120viV getPictureTakenProxyListener() {
        return null;
    }

    public float getPreviewAvgRenderFps() {
        return 0.0f;
    }

    public int getPreviewFrame(VEGetFrameSettings vEGetFrameSettings) {
        return 0;
    }

    public int getPreviewFrameWithOrigin(VEGetFrameSettings vEGetFrameSettings) {
        return 0;
    }

    public int[] getPreviewRenderRect() {
        return null;
    }

    public abstract String getReactAudioPath();

    public abstract int[] getReactRegionInRecordVideoPixel();

    public abstract int[] getReactRegionInViewPixel();

    public abstract int[] getReactionPosMarginInViewPixel();

    public abstract float getReactionWindowRotation();

    public long getRealSegmentFrameTimeUS() {
        return 0L;
    }

    public float getRecordAvgRenderFps() {
        return 0.0f;
    }

    public C0R95 getRecordDraft() {
        return null;
    }

    public int getRecordStatus() {
        return 0;
    }

    public InterfaceC1761380vpN getRecorderModelControl() {
        return null;
    }

    public InterfaceC1761390vpO getRecorderPrePlayControl() {
        return null;
    }

    public long getSegmentAudioPlayBackTimestamp() {
        return 0L;
    }

    public long getSegmentAudioUS() {
        return 0L;
    }

    public long getSegmentFrameTimeUS() {
        return 0L;
    }

    public int getSlamFaceCount() {
        return 0;
    }

    public boolean getSmallWindowSnapshot(int i, int i2, InterfaceC1756350vhG interfaceC1756350vhG) {
        return false;
    }

    public VEAudioCaptureSettings getSuggestionSettingsForKaraoke() {
        return null;
    }

    public abstract InterfaceC699400ROt getVideoController();

    public void handleEffectAudio(boolean z, long j) {
    }

    public abstract void handleEffectAudioPlay(boolean z);

    public abstract void initFaceBeautifyDetectExtParam(VEFaceBeautifyDetectExtParam vEFaceBeautifyDetectExtParam);

    public abstract void initFaceBeautyDetectExtParam(C1761810vq4 c1761810vq4);

    public abstract void initFaceDetectExtParam(C1759760vml c1759760vml);

    public int initFollowingShotWindow(String str, long j, long j2) {
        return 0;
    }

    public abstract void initHDRNetDetectExtParam(C1761820vq5 c1761820vq5);

    public abstract void initHandDetectExtParam(C1761830vq6 c1761830vq6);

    public abstract boolean isGestureRegistered(VEGestureEvent vEGestureEvent);

    public int loadDraft(C0R95 c0r95) {
        return 0;
    }

    public void notifyFollowShotSurfaceChanged(Surface surface, int i, int i2, boolean z) {
    }

    public void notifySurfaceChanged(int i, int i2, int i3, boolean z) {
    }

    public void onPause() {
    }

    public void onResume() {
    }

    public abstract void pauseEffectAudio(boolean z);

    public void pauseMediaRecord() {
    }

    public int pauseRender() {
        return -200;
    }

    public void pauseRenderAsync(VEListener.VECallListener vECallListener) {
    }

    public abstract boolean posInReactionRegion(int i, int i2);

    public void preloadEffectWithFakeFrame(int i, boolean z) {
    }

    public int preloadResources(long j, long j2, long j3) {
        return -1;
    }

    public abstract void preventTextureRender(boolean z);

    public abstract boolean previewDuetVideo();

    public abstract int processTouchEvent(float f, float f2);

    public abstract boolean processTouchEvent(VETouchPointer vETouchPointer, int i);

    public abstract void recoverCherEffect(VECherEffectParam vECherEffectParam);

    public int refreshMotionPhoto() {
        return -1;
    }

    public void regEffectAlgorithmCallback(InterfaceC1761630vpm interfaceC1761630vpm) {
    }

    public void regHandDetectCallback(int[] iArr, InterfaceC1761650vpo interfaceC1761650vpo) {
    }

    public void regSceneDetectCallback(InterfaceC1757100viT interfaceC1757100viT) {
    }

    public void regSmartBeautyCallback(InterfaceC1763440vsh interfaceC1763440vsh) {
    }

    public void releaseGPUResources() {
    }

    public void releaseGPUResourcesAsync(VEListener.VECallListener vECallListener) {
    }

    public abstract int reloadComposerNodes(String[] strArr, int i);

    public abstract int removeComposerNodes(String[] strArr, int i);

    public void renderFrame(Bitmap bitmap, int i, int i2, boolean z, InterfaceC1761520vpb interfaceC1761520vpb) {
    }

    public void renderFrame(VEFrame vEFrame, int i, int i2, InterfaceC1761520vpb interfaceC1761520vpb) {
    }

    public void renderFrame(VEFrame vEFrame, VEGetFrameSettings vEGetFrameSettings) {
    }

    public void renderFrame(String str) {
    }

    public abstract int replaceComposerNodes(String[] strArr, int i, String[] strArr2, int i2);

    public void resetCameraFrameTime() {
    }

    public void resetEffectETData(int i) {
    }

    public void resetEffectFrameCostStatistics() {
    }

    public void resetQRDetectZoom(float f, boolean z) {
    }

    public void resumeMediaRecord() {
    }

    public abstract float rotateReactionWindow(float f);

    public abstract int[] scaleReactionWindow(float f);

    public abstract void sendEffectMsg(int i, long j, long j2, String str);

    public void setAlgorithmChangeMsgEnable(int i, boolean z) {
    }

    public abstract int setAlgorithmPreConfig(int i, int i2);

    public void setAudioCaptureListener(VEAudioCaptureListener vEAudioCaptureListener) {
    }

    public void setAudioDevice(boolean z) {
    }

    public void setAudioRecordStateCallback(InterfaceC1755940vgb interfaceC1755940vgb) {
    }

    public void setAudioRecordVolumeDetectCallback(InterfaceC1755950vgc interfaceC1755950vgc) {
    }

    public void setAudioRecorderStateListener(InterfaceC1755960vgd interfaceC1755960vgd) {
    }

    public void setBackground(int i, int i2, int i3, int i4) {
    }

    public abstract int setBeautyFace(int i, String str);

    public abstract int setBeautyFaceIntensity(float f, float f2);

    public abstract int setBeautyIntensity(int i, float f);

    public void setBgmMute(boolean z) {
    }

    public void setCameraClose(boolean z) {
    }

    public abstract void setCameraFirstFrameOptimize(boolean z);

    public void setCaptureMirror(int i) {
    }

    public abstract void setCaptureMirror(boolean z);

    public void setCaptureRenderWidth(int i, int i2) {
    }

    public void setCaptureResize(boolean z, int[] iArr, int[] iArr2) {
    }

    public void setClientState(int i) {
    }

    public abstract int setComposerMode(int i, int i2);

    public abstract int setComposerNodes(String[] strArr, int i);

    public abstract int setComposerResourcePath(String str);

    public void setCustomVideoBg(String str, String str2) {
    }

    public abstract void setCustomVideoBg(String str, String str2, String str3);

    public abstract void setDLEEnable(boolean z);

    public void setDebugSettings(VEDebugSettings vEDebugSettings) {
    }

    public void setDetectInterval(int i) {
    }

    public void setDetectListener(InterfaceC1761580vph interfaceC1761580vph, int i) {
    }

    public void setDetectionMode(boolean z) {
    }

    public void setDeviceRotation(int i) {
    }

    public abstract void setDeviceRotation(float[] fArr);

    public void setDisplayBlendFrameParam(C1763720vt9 c1763720vt9) {
    }

    public void setDisplayParamsListener(InterfaceC1763740vtB interfaceC1763740vtB) {
    }

    public int setDisplaySettings(VEDisplaySettings vEDisplaySettings) {
        return 0;
    }

    public abstract void setDropFrame(int i);

    public abstract void setDuetVideoCompleteCallback(Runnable runnable);

    public boolean setEffectAudioManagerCallback(InterfaceC1761570vpg interfaceC1761570vpg) {
        return false;
    }

    public abstract void setEffectBgmEnable(boolean z);

    public abstract int setEffectMaxMemoryCache(int i);

    public void setEffectSlamEnable(boolean z) {
    }

    public abstract int setEnableAEC(boolean z, String str);

    public abstract void setEnableDuetV2(boolean z);

    public int setEnableEarBack(boolean z) {
        return 0;
    }

    public abstract int setEnableLoudness(boolean z, int i);

    public boolean setExtPreviewDataSurface(Surface surface) {
        return false;
    }

    public void setExternalFaceMakeupOpacity(String str, float f, float f2) {
    }

    public abstract int setFaceMakeUp(String str);

    public abstract int setFaceMakeUp(String str, float f, float f2);

    public abstract int setFaceReshape(String str, float f, float f2);

    public abstract int setFilter(String str, float f, boolean z);

    public abstract void setFilter(String str, String str2, float f);

    public abstract int setFilterNew(String str, float f);

    public abstract void setFilterNew(String str, String str2, float f, float f2, float f3);

    public void setFollowShotDisplayDegree(int i) {
    }

    public void setFollowingShotWindowsBackground(int i, int i2, int i3, int i4) {
    }

    public void setForceAlgorithmEnableCount(int i) {
    }

    public void setForceAlgorithmExecuteCount(int i) {
    }

    public void setFrameEffectCallback(InterfaceC1761640vpn interfaceC1761640vpn) {
    }

    public void setHandDetectLowpowerEnable(boolean z) {
    }

    public void setImageExposure(float f) {
    }

    public int setLandscape(int i, int i2, int i3) {
        return 0;
    }

    public void setLargeMattingModelEnable(boolean z) {
    }

    public void setLensParams(VEBaseRecorderLensParams vEBaseRecorderLensParams, VERecorder.VERecorderLensCallback vERecorderLensCallback) {
    }

    public abstract int setMaleMakeupState(boolean z);

    public int setMultiCamMode(VEMulticamMode vEMulticamMode) {
        return 0;
    }

    public int setMultiCamModeAsync(VEMulticamMode vEMulticamMode) {
        return 0;
    }

    public void setMusicNodes(String str) {
    }

    public void setOnPictureTakenProxyListener(InterfaceC1757120viV interfaceC1757120viV) {
    }

    public void setOnPreviewDataCallbackListener(InterfaceC1761610vpk interfaceC1761610vpk) {
    }

    public void setOriginPicSize(int i, int i2) {
    }

    public void setPerfTimingByKey(String str, long j) {
    }

    public void setPreSavePcmSize(int i) {
    }

    public abstract void setPreviewDuetVideoPaused(boolean z);

    public void setPreviewRadioListener(InterfaceC1757130viW interfaceC1757130viW) {
    }

    public abstract void setPreviewRatio(int i, float f, VESize vESize, VESize vESize2);

    public abstract void setPreviewRotation(int i);

    public abstract void setReactPosMarginInVideoRecordPixel(int i, int i2, int i3, int i4);

    public abstract void setReactionBorderParam(int i, int i2);

    public abstract boolean setReactionMaskImagePath(String str, boolean z);

    public void setRecordMode(int i) {
    }

    public void setRecordScanSettings(C698840RMp c698840RMp, boolean z) {
    }

    public void setRecorderPreviewListener(InterfaceC1756060vgn interfaceC1756060vgn) {
    }

    public abstract void setRenderCacheString(String str, String str2);

    public abstract void setRenderCacheTexture(String str, String str2);

    public abstract int setReshapeIntensity(int i, float f);

    public abstract int setReshapeIntensityDict(Map<Integer, Float> map);

    public abstract int setReshapeParam(String str, Map<Integer, Float> map);

    public abstract int setReshapeResource(String str);

    public int setSafeArea(int i, VESafeAreaParams[] vESafeAreaParamsArr) {
        return 0;
    }

    public abstract void setScanArea(float f, float f2, float f3, float f4);

    public void setScanListener(InterfaceC1763130vsC interfaceC1763130vsC, InterfaceC1763640vt1 interfaceC1763640vt1) {
    }

    public void setShaderZoomListener(InterfaceC1761560vpf interfaceC1761560vpf) {
    }

    public abstract boolean setSharedTextureStatus(boolean z);

    public abstract int setSkinTone(String str);

    public abstract int setSkinToneIntensity(float f);

    public int setSlamFace(Bitmap bitmap) {
        return -1;
    }

    public void setSpeed(float f) {
    }

    public abstract void setStickerRequestCallback(IStickerRequestCallback iStickerRequestCallback);

    public void setSubSurface(Surface surface, int i, int i2) {
    }

    public abstract void setSwapDuetRegion(boolean z);

    public abstract void setSwapReactionRegion(boolean z);

    public void setUseMultiPreviewRatio(boolean z) {
    }

    public abstract int setVEEffectParams(VEEffectParams vEEffectParams);

    public abstract void setVideoBgSpeed(double d);

    public void setVideoEncodeRotation(int i) {
    }

    public void setVoiceActivityDetectCallback(InterfaceC1756020vgj interfaceC1756020vgj) {
    }

    public abstract int shotScreen(int i, int i2, boolean z, boolean z2, VERecorder.IBitmapShotScreenCallback iBitmapShotScreenCallback);

    public abstract int shotScreen(int i, int i2, boolean z, boolean z2, VERecorder.IVEFrameShotScreenCallback iVEFrameShotScreenCallback, boolean z3);

    public abstract int shotScreen(VEShotScreenSettings vEShotScreenSettings);

    public abstract int shotScreen(String str, int i, int i2, boolean z, boolean z2, Bitmap.CompressFormat compressFormat, InterfaceC1756310vhC interfaceC1756310vhC);

    public abstract int shotScreen(String str, int i, int i2, boolean z, boolean z2, Bitmap.CompressFormat compressFormat, InterfaceC1756310vhC interfaceC1756310vhC, boolean z3);

    public abstract int slamDeviceConfig(boolean z, boolean z2, boolean z3, boolean z4);

    public abstract int slamGetTextBitmap(InterfaceC1756340vhF interfaceC1756340vhF);

    public abstract int slamGetTextLimitCount(InterfaceC1761460vpV interfaceC1761460vpV);

    public abstract int slamGetTextParagraphContent(InterfaceC1761460vpV interfaceC1761460vpV);

    public abstract int slamNotifyHideKeyBoard(boolean z);

    public abstract int slamProcessDoubleClickEvent(float f, float f2);

    public abstract int slamProcessIngestAcc(double d, double d2, double d3, double d4);

    public abstract int slamProcessIngestGra(double d, double d2, double d3, double d4);

    public abstract int slamProcessIngestGyr(double d, double d2, double d3, double d4);

    public abstract int slamProcessIngestOri(double[] dArr, double d);

    public abstract int slamProcessPanEvent(float f, float f2, float f3, float f4, float f5);

    public abstract int slamProcessRotationEvent(float f, float f2);

    public abstract int slamProcessScaleEvent(float f, float f2);

    public abstract int slamProcessTouchEventByType(int i, float f, float f2, int i2);

    public abstract int slamSetInputText(String str, int i, int i2, String str2);

    public abstract int slamSetLanguage(String str);

    public abstract void startAudioRecorder();

    public void startCameraPreview(ICameraPreview iCameraPreview, boolean z) {
    }

    public boolean startFluencyTracking(String str, boolean z) {
        return false;
    }

    public int startFollowingShotPreview() {
        return 0;
    }

    public void startMediaRecord(String str, ICameraCapture iCameraCapture) {
    }

    public abstract void startPreview(Surface surface);

    public int startRender() {
        return -200;
    }

    public void startRenderAsync(VEListener.VECallListener vECallListener) {
    }

    public abstract void stopAudioRecorder();

    public boolean stopFluencyTracking(String str, FluencyTrackingCallback fluencyTrackingCallback) {
        return false;
    }

    public void stopFollowShowRender(boolean z) {
    }

    public void stopFollowingShotPreview() {
    }

    public void stopMediaRecord(ICameraCapture iCameraCapture) {
    }

    public int stopPreview(boolean z) {
        return 0;
    }

    public abstract void stopPreview();

    public int stopPreviewParallel() {
        return 0;
    }

    public abstract int stopRecord();

    public abstract int stopRecord(boolean z);

    public void stopRender(boolean z) {
    }

    public abstract boolean suspendGestureRecognizer(VEGestureEvent vEGestureEvent, boolean z);

    public boolean swapMainAndPipRenderTarget(boolean z) {
        return false;
    }

    public void switchSingleOrDualCamera(ICameraCapture iCameraCapture, boolean z) {
    }

    public void unRegFaceInfoCallback() {
        this.mVEFaceInfoCallback = null;
    }

    public void unRegHandDetectCallback() {
    }

    public void unRegSkeletonDetectCallback() {
        this.mVESkeletonDetectCallback = null;
    }

    public void unRegSmartBeautyCallback() {
    }

    public void unregEffectAlgorithmCallback() {
    }

    public void unregSceneDetectCallback() {
    }

    public abstract void updateAlgorithmRuntimeParam(int i, float f);

    public abstract int updateComposerNode(String str, String str2, float f);

    public void updateDuetLayout(VEDuetLayout vEDuetLayout) {
    }

    public void updateLensParams(VEBaseRecorderLensParams vEBaseRecorderLensParams) {
    }

    public int updateMultiComposerNodes(int i, String[] strArr, String[] strArr2, float[] fArr) {
        return 0;
    }

    public abstract int[] updateReactionRegion(int i, int i2, int i3, int i4, float f);

    public abstract void updateRotation(float f, float f2, float f3);

    public void updateVideoDecodeChainByTimeline() {
    }

    public void useAudioGraphOutput(boolean z, boolean z2, boolean z3, boolean z4) {
    }

    public abstract void useMusic(boolean z);

    public VEAudioCapture getAudioCapture() {
        return this.mVEAudioCapture;
    }

    public float getCameraOpenPreviewFirstNFrameIntervalsAverageMS() {
        return this.cameraOpenpreviewFirstNFrameIntervalsAverageMS;
    }

    public VERecordMode getCurRecordMode() {
        return this.mVERecordMode;
    }

    public InterfaceC1761500vpZ getMotionPhotoControl() {
        return this.recordMotionPhotoControl;
    }

    public float getPreviewDropFps() {
        return this.previewDropFps;
    }

    public float getPreviewFirstNFrameIntervalsAverageMS() {
        return this.previewFirstNFrameIntervalsAverageMS;
    }

    public int getPreviewLagCount() {
        return this.previewLagCount;
    }

    public int getPreviewLagMaxDuration() {
        return this.previewLagMaxDuration;
    }

    public int getPreviewLagTotalDuration() {
        return this.previewLagTotalDuration;
    }

    public float getPreviewRenderFps() {
        return this.previewRenderFps;
    }

    public int getPreviewSeriousLagCount() {
        return this.previewSeriousLagCount;
    }

    public int getPreviewSubLagCount() {
        return this.previewSubLagCount;
    }

    public float getPreviewSubRenderFps() {
        return this.previewSubRenderFps;
    }

    public int getRecordCount() {
        return this.recordCount;
    }

    public float getRecordFirstNFrameIntervalsAverageMS() {
        return this.recordFirstNFrameIntervalsAverageMS;
    }

    public int getRecordLagCount() {
        return this.recordLagCount;
    }

    public int getRecordLagMaxDuration() {
        return this.recordLagMaxDuration;
    }

    public int getRecordLagTotalDuration() {
        return this.recordLagTotalDuration;
    }

    public double getRecordPreviewFpsEnd() {
        return this.recordPreviewFpsEnd;
    }

    public double getRecordPreviewFpsStart() {
        return this.recordPreviewFpsStart;
    }

    public float getRecordRenderDropFps() {
        return this.recordRenderDropFps;
    }

    public float getRecordRenderFps() {
        return this.recordRenderFps;
    }

    public InterfaceC1763600vsx getRecordScanControl() {
        return this.recordScanControl;
    }

    public int getRecordSeriousLagCount() {
        return this.recordSeriousLagCount;
    }

    public float getRecordWriteFps() {
        return this.recordWriteFps;
    }

    public double getRenderEffectTime() {
        return this.renderEffectTime;
    }

    public double getRenderFrameTime() {
        return this.renderFrameTime;
    }

    public C1761840vq7 getRenderView() {
        return this.mRenderView;
    }

    public VEVideoEncodeSettings getVideoEncodeSettings() {
        return this.mVideoEncodeSettings;
    }

    public void clearLandMarkDetectListener() {
        throw new UnsupportedOperationException("Not supported yet. Use TECameraVideoRecorder");
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0vsq] */
    public C1763530vsq createInternalRecorder() {
        return new Object() { // from class: X.0vsq
        };
    }

    public ICameraCapture detachCameraCapture() {
        throw new UnsupportedOperationException("Not supported yet. Use TECameraVideoRecorder");
    }

    public void downExposureCompensation() {
        throw new UnsupportedOperationException("Not supported yet.");
    }

    public C1763370vsa getCameraECInfo() {
        throw new UnsupportedOperationException("Not supported yet.");
    }

    public VECameraSettings.CAMERA_FACING_ID getCameraFacing() {
        throw new UnsupportedOperationException("No longer supported in new refactored version");
    }

    public float getMaxZoom() {
        throw new UnsupportedOperationException("No longer supported in new refactored version");
    }

    public long getPrePlayTimeStamp() {
        throw new UnsupportedOperationException("Only supported in new refactored version");
    }

    public String[] getRecordedVideoPaths() {
        throw new UnsupportedOperationException("Not supported yet.");
    }

    public boolean isSupportedExposureCompensation() {
        throw new UnsupportedOperationException("No longer supported in new refactored version");
    }

    public int pausePrePlay() {
        throw new UnsupportedOperationException("Only supported in new refactored version");
    }

    public float queryShaderStep() {
        throw new UnsupportedOperationException("No longer supported in new refactored version");
    }

    public int queryZoomAbility() {
        throw new UnsupportedOperationException("No longer supported in new refactored version");
    }

    public void startCameraPreview() {
        throw new UnsupportedOperationException("No longer supported in new refactored version");
    }

    public void stopCameraPreview() {
        throw new UnsupportedOperationException("No longer supported in new refactored version");
    }

    public void stopZoom() {
        throw new UnsupportedOperationException("No longer supported in new refactored version");
    }

    public void upExposureCompensation() {
        throw new UnsupportedOperationException("Not supported yet.");
    }

    public void updateCameraOrientation() {
        throw new UnsupportedOperationException("No longer supported in new refactored version");
    }

    public void changeCamera() {
        throw new UnsupportedOperationException("No longer supported in new refactored version");
    }

    public void clearRecorderStateListener() {
        synchronized (this.mRecStateLisLock) {
            this.mRecStateListeners.clear();
        }
    }

    public VEPreviewRadio getPreviewRadio() {
        return VEPreviewRadio.values()[this.mPreviewRadioMode];
    }

    public Object getStyleAudioProxy() {
        C1765120vvP.LIZJ("TERecorderBase", "getStyleAudioProxy not impl");
        return null;
    }

    public Object getStyleProxy() {
        C1765120vvP.LIZJ("TERecorderBase", "getStyleProxy not impl");
        return null;
    }

    public void setFocusWithFaceDetect() {
        throw new UnsupportedOperationException("No longer supported in new refactored version");
    }

    public ArrayList<InterfaceC1763150vsE> getRecorderStateExtListeners() {
        ArrayList<InterfaceC1763150vsE> arrayList;
        synchronized (this.mRecStateLisLock) {
            arrayList = new ArrayList<>(this.mRecStateListeners);
            InterfaceC1763140vsD interfaceC1763140vsD = this.mRecorderStateListener;
            if (interfaceC1763140vsD != null && (interfaceC1763140vsD instanceof InterfaceC1763150vsE)) {
                arrayList.add((InterfaceC1763150vsE) interfaceC1763140vsD);
            }
        }
        return arrayList;
    }

    public ArrayList<InterfaceC1763140vsD> getRecorderStateListeners() {
        ArrayList<InterfaceC1763140vsD> arrayList;
        synchronized (this.mRecStateLisLock) {
            arrayList = new ArrayList<>(this.mRecStateListeners);
            InterfaceC1763140vsD interfaceC1763140vsD = this.mRecorderStateListener;
            if (interfaceC1763140vsD != null) {
                arrayList.add(interfaceC1763140vsD);
            }
        }
        return arrayList;
    }

    public boolean getEnableVBoost() {
        boolean zBooleanValue = VEConfigCenter.getInstance().getValue("ve_enable_vboost_v2", false).booleanValue();
        if (!VEConfigCenter.getInstance().getValue("ve_enable_vboost", false).booleanValue() && !zBooleanValue) {
            return false;
        }
        return true;
    }

    public int getVBoostTimeout() {
        VEConfigCenter.ValuePkt value = VEConfigCenter.getInstance().getValue("ve_vboost_timeout");
        if (value != null && (value.getValue() instanceof Integer)) {
            return ((Integer) value.getValue()).intValue();
        }
        return 50;
    }

    public void onDestroy() {
        this.mCameraStateListener = null;
        this.mCameraZoomListener = null;
        this.mRecorderStateListener = null;
        clearRecorderStateListener();
        this.mOnFrameAvailableListenerExt = null;
        this.mVEFaceInfoCallback = null;
        this.mMessageListener = null;
        this.mVECherEffectParamCallback = null;
        this.mVESkeletonDetectCallback = null;
        this.mContext = null;
        this.mRenderView = null;
        this.recordScanControl = null;
        this.recordMotionPhotoControl = null;
        this.callbackMap.clear();
    }

    public void attachCameraSettings(VECameraSettings vECameraSettings) {
        this.mCameraSettings = vECameraSettings;
    }

    public int changeResManager(AbstractC1757240vih abstractC1757240vih) {
        this.mResManager = abstractC1757240vih;
        return 0;
    }

    public void chooseAreaFromRatio34(float f) {
        this.mPaddingBottomInRadio34 = f;
    }

    public void enableEffectAmazing(boolean z) {
        this.mCreateEffectUseAmazing = z;
    }

    public void enablePBO(boolean z) {
        this.mEnablePBO = z;
    }

    public void enableVolumeDetect(boolean z) {
        this.mVolumeDetect = z;
    }

    public void enableWaterMark(boolean z) {
        this.mEnableWaterMark = z;
    }

    public void forceFirstFrameHasEffect(boolean z) {
        this.mForceFirstFrameHasEffect = z;
    }

    public void regFaceInfoCallback(InterfaceC1762840vrj interfaceC1762840vrj) {
        this.mVEFaceInfoCallback = interfaceC1762840vrj;
    }

    public void regSkeletonDetectCallback(InterfaceC1762970vrw interfaceC1762970vrw) {
        this.mVESkeletonDetectCallback = interfaceC1762970vrw;
    }

    public void registerCherEffectParamCallback(InterfaceC705020ReL interfaceC705020ReL) {
        this.mVECherEffectParamCallback = interfaceC705020ReL;
    }

    public void removeFaceInfoCallback(InterfaceC1762840vrj interfaceC1762840vrj) {
        this.mVEFaceInfoCallback = null;
    }

    public void setCameraStateListener(VEListener.VECameraStateExtListener vECameraStateExtListener) {
        this.mCameraStateListener = vECameraStateExtListener;
    }

    public void setCameraZoomListener(VERecorder.VECameraZoomListener vECameraZoomListener) {
        this.mCameraZoomListener = vECameraZoomListener;
    }

    public void setEffectMessageListener(MessageCenter.Listener listener) {
        this.mMessageListener = listener;
    }

    public void setOnFrameAvailableListenerExt(VERecorder.OnFrameAvailableListenerExt onFrameAvailableListenerExt) {
        this.mOnFrameAvailableListenerExt = onFrameAvailableListenerExt;
    }

    public void setPaddingBottomInRatio34(float f) {
        this.mViewportPaddingBottomInRadio34 = f;
    }

    public void setSATZoomListener(C0RM2 c0rm2) {
        this.mSATZoomListener = c0rm2;
    }

    public void setVolume(VEVolumeParam vEVolumeParam) {
        this.mVolumes = vEVolumeParam;
    }

    public void setWaterMark(VEWatermarkParam vEWatermarkParam) {
        this.mVEWatermarkParam = vEWatermarkParam;
    }

    public void addCommonCallback(VECommonCallback vECommonCallback) {
        throw new UnsupportedOperationException("Not supported yet.");
    }

    public void addLandMarkDetectListener(InterfaceC1763560vst interfaceC1763560vst) {
        throw new UnsupportedOperationException("Not supported yet. Use TECameraVideoRecorder");
    }

    public void addSlamDetectListener(InterfaceC1757110viU interfaceC1757110viU) {
        if (interfaceC1757110viU != null) {
            this.mVESlamDetectListeners.LIZ(interfaceC1757110viU);
        }
    }

    public void attachCameraCapture(ICameraCapture iCameraCapture) {
        throw new UnsupportedOperationException("Not supported yet. Use TECameraVideoRecorder");
    }

    public void changeCamera(VECameraSettings.CAMERA_FACING_ID camera_facing_id) {
        throw new UnsupportedOperationException("No longer supported in new refactored version");
    }

    public void configStyleResourceFinder(AssetManager assetManager) {
        this.mIsSupportStyleFeature = true;
        this.mAssetManager = assetManager;
    }

    public int deleteFrag(int i) {
        throw new UnsupportedOperationException("Not supported yet.");
    }

    public void deleteLastFrag(VEListener.VECallListener vECallListener) {
        throw new UnsupportedOperationException("Not supported yet.");
    }

    public void enableRecordingMp4(boolean z) {
        throw new UnsupportedOperationException("Not supported yet.");
    }

    public void enableTimestampCallback(boolean z) {
        throw new UnsupportedOperationException("Not supported yet.");
    }

    public VEFrame getFrameByConfig(C1762930vrs c1762930vrs) {
        throw new UnsupportedOperationException("Not supported yet.");
    }

    public String getResourceMultiViewTag(String str) {
        throw new UnsupportedOperationException("Not supported yet. Use TECameraVideoRecorder");
    }

    public void initDuet(VEDuetSettings vEDuetSettings) {
        this.mVEDuetSettings = vEDuetSettings;
        this.mVERecordMode = VERecordMode.DUET;
    }

    public void initReact(VEReactSettings vEReactSettings) {
        this.mVEReactSettings = vEReactSettings;
        this.mVERecordMode = VERecordMode.REACTION;
    }

    public boolean isSupportWideAngle(VECameraSettings.CAMERA_TYPE camera_type) {
        throw new UnsupportedOperationException("No longer supported in new refactored version");
    }

    public void removeCommonCallback(VECommonCallback vECommonCallback) {
        throw new UnsupportedOperationException("Not supported yet.");
    }

    public void removeLandMarkDetectListener(InterfaceC1763560vst interfaceC1763560vst) {
        throw new UnsupportedOperationException("Not supported yet. Use TECameraVideoRecorder");
    }

    public void removeSlamDetectListener(InterfaceC1757110viU interfaceC1757110viU) {
        this.mVESlamDetectListeners.LJ(interfaceC1757110viU);
    }

    public void runTask(Runnable runnable) {
        throw new UnsupportedOperationException("Only supported in new refactored version");
    }

    public int setAgeMakeupState(boolean z) {
        throw new UnsupportedOperationException("Not supported. Use TECameraVideoRecorder");
    }

    public void setCommonCallback(VECommonCallback vECommonCallback) {
        throw new UnsupportedOperationException("Not supported yet.");
    }

    public void setExposureCompensation(int i) {
        throw new UnsupportedOperationException("Not supported yet.");
    }

    public void setFocus(VEFocusSettings vEFocusSettings) {
        throw new UnsupportedOperationException("No longer supported in new refactored version");
    }

    public void setFocusWithFaceDetect(VEFocusSettings vEFocusSettings) {
        throw new UnsupportedOperationException("No longer supported in new refactored version");
    }

    public void setOnErrorListener(VECommonCallback vECommonCallback) {
        throw new UnsupportedOperationException("Not supported yet.");
    }

    public void setOnInfoListener(VECommonCallback vECommonCallback) {
        throw new UnsupportedOperationException("Not supported yet.");
    }

    public void setRecordMaxDuration(long j) {
        throw new UnsupportedOperationException("Not supported yet.");
    }

    public int setRecordPrepareTime(long j) {
        throw new UnsupportedOperationException("Only supported in new refactored version");
    }

    public void startAudioRecorder(Object obj) {
        throw new UnsupportedOperationException("Not supported yet.");
    }

    public int startPrePlay(VEPrePlayParams vEPrePlayParams) {
        throw new UnsupportedOperationException("Only supported in new refactored version");
    }

    public void startShaderZoom(float f) {
        throw new UnsupportedOperationException("No longer supported in new refactored version");
    }

    public void startZoom(float f) {
        throw new UnsupportedOperationException("No longer supported in new refactored version");
    }

    public void stopAudioRecorder(Object obj) {
        throw new UnsupportedOperationException("Not supported yet.");
    }

    public int stopRecord(VEListener.VECallListener vECallListener) {
        throw new UnsupportedOperationException("Not supported yet.");
    }

    public void stopRecordAsync(VEListener.VECallListener vECallListener) {
        throw new UnsupportedOperationException("Not supported yet.");
    }

    public int switchCameraMode(int i) {
        throw new UnsupportedOperationException("No longer supported in new refactored version");
    }

    public int switchEffectInternal(VEEffectFilterParam vEEffectFilterParam) {
        throw new UnsupportedOperationException("Not supported yet.");
    }

    public void switchFlashMode(VECameraSettings.CAMERA_FLASH_MODE camera_flash_mode) {
        throw new UnsupportedOperationException("No longer supported in new refactored version");
    }

    public void switchTorch(boolean z) {
        throw new UnsupportedOperationException("No longer supported in new refactored version");
    }

    public void addRecorderStateListener(InterfaceC1763150vsE interfaceC1763150vsE) {
        synchronized (this.mRecStateLisLock) {
            this.mRecStateListeners.add(interfaceC1763150vsE);
        }
    }

    public void enableAudioRecorder(boolean z) {
        throw new UnsupportedOperationException("Not supported yet.");
    }

    public void enableNewAudioCapture(boolean z) {
        this.mAttachAudioFromOther = z;
        if (z) {
            C1765120vvP.LJI("TERecorderBase", "attach VEAudioCapture from other");
        }
    }

    public void removeRecorderStateListener(InterfaceC1763150vsE interfaceC1763150vsE) {
        synchronized (this.mRecStateLisLock) {
            this.mRecStateListeners.remove(interfaceC1763150vsE);
        }
    }

    public void setRecorderStateListener(InterfaceC1763140vsD interfaceC1763140vsD) {
        synchronized (this.mRecStateLisLock) {
            this.mRecorderStateListener = interfaceC1763140vsD;
        }
    }

    public void startCameraPreview(ICameraPreview iCameraPreview) {
        throw new UnsupportedOperationException("Not supported yet.");
    }

    public int startRecord(float f) {
        throw new UnsupportedOperationException("Not supported yet.");
    }

    public int stopPrePlay(VEListener.VECallListener vECallListener) {
        throw new UnsupportedOperationException("Only supported in new refactored version");
    }

    public void stopPreviewAsync(VEListener.VECallListener vECallListener) {
        throw new UnsupportedOperationException("Not supported yet.");
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0071  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public int switchEffect(com.ss.android.vesdk.filterparam.VEEffectFilterParam r7) {
        /*
            r6 = this;
            if (r7 != 0) goto L5
            r0 = -100
            return r0
        L5:
            java.lang.String r0 = r7.stickerExtraKey
            java.lang.String r2 = "TERecorderBase"
            java.lang.String r1 = "audio_graph"
            if (r0 != r1) goto L12
            java.lang.String r0 = "sticker is backend"
            X.C1765120vvP.LJI(r2, r0)
        L12:
            java.lang.String r0 = r7.stickerExtraKey
            if (r0 != r1) goto L23
            boolean r0 = r6.mIsBackendReady
            if (r0 != 0) goto L23
            r6.mEffectFilterparam = r7
            java.lang.String r0 = "backend not ready"
            X.C1765120vvP.LJI(r2, r0)
            r0 = 0
            return r0
        L23:
            X.0vgY r5 = new X.0vgY
            r5.<init>()
            java.lang.String r0 = r7.effectPath
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            r2 = 1
            if (r0 != 0) goto L71
            java.lang.String r1 = r7.effectPath
            java.lang.String r0 = java.io.File.separator
            java.lang.String[] r1 = r1.split(r0)
            int r0 = r1.length
            if (r0 <= 0) goto L71
            int r0 = r1.length
            int r0 = r0 - r2
            r4 = r1[r0]
        L40:
            boolean r0 = android.text.TextUtils.isEmpty(r4)
            java.lang.String r3 = "0"
            if (r0 == 0) goto L6f
            r1 = r3
        L49:
            java.lang.String r0 = "iesve_verecorder_set_sticker_id"
            r5.LIZJ(r0, r1)
            java.lang.String r0 = "old"
            r5.LIZIZ(r2, r0)
            java.lang.String r0 = "iesve_verecorder_set_sticker"
            X.C1763960vtX.LIZJ(r0, r2, r5)
            boolean r0 = r7.multicamMode
            if (r0 == 0) goto L6c
            com.ss.android.vesdk.VEMulticamMode r1 = com.ss.android.vesdk.VEMulticamMode.DEFAULT_PRIMARY
        L5e:
            com.ss.android.vesdk.VEMulticamMode r0 = r6.mMulticamEffectMode
            if (r1 == r0) goto L67
            r6.setMultiCamMode(r1)
            r6.mMulticamEffectMode = r1
        L67:
            int r5 = r6.switchEffectInternal(r7)
            goto L74
        L6c:
            com.ss.android.vesdk.VEMulticamMode r1 = com.ss.android.vesdk.VEMulticamMode.NONE
            goto L5e
        L6f:
            r1 = r4
            goto L49
        L71:
            java.lang.String r4 = ""
            goto L40
        L74:
            org.json.JSONObject r2 = new org.json.JSONObject     // Catch: org.json.JSONException -> L93
            r2.<init>()     // Catch: org.json.JSONException -> L93
            java.lang.String r1 = "stickerId"
            boolean r0 = android.text.TextUtils.isEmpty(r4)     // Catch: org.json.JSONException -> L93
            if (r0 == 0) goto L82
            r4 = r3
        L82:
            r2.put(r1, r4)     // Catch: org.json.JSONException -> L93
            java.lang.String r0 = "resultCode"
            r2.put(r0, r5)     // Catch: org.json.JSONException -> L93
            java.lang.String r1 = "vesdk_event_recorder_switch_effect"
            java.lang.String r0 = "business"
            X.C1765520vw3.onEvent(r1, r2, r0)     // Catch: org.json.JSONException -> L93
            return r5
        L93:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.ve.TERecorderBase"
            java.lang.String r2 = "switchEffect"
            java.lang.String r1 = "org/json/JSONException"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r4)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: X.AbstractC1762040vqR.switchEffect(com.ss.android.vesdk.filterparam.VEEffectFilterParam):int");
    }

    public int addTrack(int i, VETrackParams vETrackParams) {
        throw new UnsupportedOperationException("Only supported in new refactored version");
    }

    public void changeVideoOutputSize(int i, int i2) {
        VESize vESize = this.mVideoOutputSize;
        vESize.width = i;
        vESize.height = i2;
    }

    public void enableAudioRecorder(boolean z, Object obj) {
        throw new UnsupportedOperationException("Not supported yet.");
    }

    public int pausePlayTrack(int i, int i2) {
        throw new UnsupportedOperationException("Only supported in new refactored version");
    }

    public int removeTrack(int i, int i2) {
        throw new UnsupportedOperationException("Only supported in new refactored version");
    }

    public void setDeviceRotation(float[] fArr, double d) {
        setDeviceRotation(fArr);
    }

    public int startPlayTrack(int i, int i2) {
        throw new UnsupportedOperationException("Only supported in new refactored version");
    }

    public void startPreviewAsync(Surface surface, VEListener.VECallListener vECallListener) {
        throw new UnsupportedOperationException("Not supported yet.");
    }

    public int startRecord(String str, float f) {
        throw new UnsupportedOperationException("Not supported yet.");
    }

    public void startRecordAsync(float f, VEListener.VECallListener vECallListener) {
        throw new UnsupportedOperationException("Not supported yet.");
    }

    public int stopPrePlay(VEListener.VECallListener vECallListener, C1761490vpY c1761490vpY) {
        throw new UnsupportedOperationException("Only supported in new refactored version");
    }

    public void stopPreviewAsync(VEListener.VECallListener vECallListener, boolean z) {
        throw new UnsupportedOperationException("Not supported yet.");
    }

    public void setFocus(float f, float f2) {
        throw new UnsupportedOperationException("No longer supported in new refactored version");
    }

    public int seekTrack(int i, int i2, long j) {
        throw new UnsupportedOperationException("Only supported in new refactored version");
    }

    public int setTrackSpeed(int i, int i2, float f) {
        throw new UnsupportedOperationException("Only supported in new refactored version");
    }

    public int updateClipsTimelineParam(int i, int i2, Map<Integer, VEClipTimelineParam> map) {
        throw new UnsupportedOperationException("Only supported in new refactored version");
    }

    public int updateTrack(int i, int i2, VETrackParams vETrackParams) {
        throw new UnsupportedOperationException("Only supported in new refactored version");
    }

    public int startPlayTrack(int i, int i2, boolean z) {
        throw new UnsupportedOperationException("Only supported in new refactored version");
    }

    public void setMockPreviewSettings(Bitmap bitmap, int i, int i2) {
        if (bitmap != null) {
            renderFrame(bitmap, i, i2, false, null);
        } else {
            C1765120vvP.LJIIIIZZ("TERecorderBase", "setMockPreviewSettings warning, bitmap is null");
        }
    }

    public int startRecord(String str, String str2, float f) {
        throw new UnsupportedOperationException("Not supported yet.");
    }

    /* JADX WARN: Type inference failed for: r0v11, types: [X.0vsp] */
    /* JADX WARN: Type inference failed for: r0v12, types: [X.0vso] */
    /* JADX WARN: Type inference failed for: r0v8, types: [X.0vsn] */
    public AbstractC1762040vqR(Context context, AbstractC1757240vih abstractC1757240vih, C1761840vq7 c1761840vq7) {
        this.mIsBindingViewMode = false;
        this.mContext = context;
        this.mResManager = abstractC1757240vih;
        this.mRenderView = c1761840vq7;
        if (c1761840vq7 != null) {
            this.mIsBindingViewMode = true;
        }
    }

    public int alignTo(int i, int i2, int i3, int i4) {
        throw new UnsupportedOperationException("Only supported in new refactored version");
    }

    public void setFocus(float f, float f2, int i, int i2) {
        throw new UnsupportedOperationException("No longer supported in new refactored version");
    }

    public int setRecordBGM(String str, long j, long j2, int i) {
        this.mBgmPath = str;
        this.mTrimIn = j;
        this.mTrimOut = j2;
        this.mBgmType = i;
        return 0;
    }

    public int tryRestore(List<C1760510vny> list, String str, int i, int i2) {
        throw new UnsupportedOperationException("Not supported yet.");
    }

    public int tryRestore(String str, int i, int i2, int i3, int i4) {
        throw new UnsupportedOperationException("Not supported yet.");
    }

    public void tryRestoreAsync(List<C1760510vny> list, String str, int i, int i2, VEListener.VECallListener vECallListener) {
        throw new UnsupportedOperationException("Not supported yet.");
    }

    public int init(VECameraSettings vECameraSettings, VEVideoEncodeSettings vEVideoEncodeSettings, VEAudioEncodeSettings vEAudioEncodeSettings, String str, String str2) {
        if (vECameraSettings != null) {
            if (vEVideoEncodeSettings != null) {
                if (str != null) {
                    if (str2 != null) {
                        this.mCameraSettings = vECameraSettings;
                        this.mVideoEncodeSettings = vEVideoEncodeSettings;
                        this.mAudioEncodeSettings = vEAudioEncodeSettings;
                        this.mDetectModelsDir = str2;
                        return 0;
                    }
                    throw new NullPointerException("modelsDir could not be null");
                }
                throw new NullPointerException("recordDir could not be null");
            }
            throw new NullPointerException("VideoEncodeSettings could not be null");
        }
        throw new NullPointerException("CameraSettings could not be null");
    }

    public int init(VECameraSettings vECameraSettings, VEVideoEncodeSettings vEVideoEncodeSettings, VEAudioEncodeSettings vEAudioEncodeSettings, VEPreviewSettings vEPreviewSettings, String str, String str2) {
        throw new UnsupportedOperationException("Not supported yet. Use TECameraVideoRecorder");
    }

    public void concatAsync(String str, String str2, int i, String str3, String str4, VEListener.VECallListener vECallListener, int i2) {
        if (vECallListener != null) {
            vECallListener.onDone(-1);
        }
    }

    public int init(VECameraSettings vECameraSettings, VEVideoEncodeSettings vEVideoEncodeSettings, VEAudioEncodeSettings vEAudioEncodeSettings, VEPreviewSettings vEPreviewSettings, String str, String str2, boolean z) {
        throw new UnsupportedOperationException("Not supported yet. Use TECameraVideoRecorder");
    }

    public int init(ICameraCapture iCameraCapture, VEVideoEncodeSettings vEVideoEncodeSettings, VEAudioEncodeSettings vEAudioEncodeSettings, VEPreviewSettings vEPreviewSettings, String str, String str2, boolean z) {
        throw new UnsupportedOperationException("Not supported yet. Use TECameraVideoRecorder");
    }

    public int shotScreen(int i, int i2, boolean z, VERecorder.IBitmapShotScreenCallback iBitmapShotScreenCallback, boolean z2, VERecorder.IVEFrameShotScreenCallback iVEFrameShotScreenCallback, boolean z3, boolean z4) {
        throw new RuntimeException("maybe not impl, please check it");
    }
}
