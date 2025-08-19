package com.bytedance.android.gamecp.host_api.cloudgame;

import O.O;
import X.AnonymousClass1232;
import X.AnonymousClass1247;
import X.AnonymousClass1266;
import X.C122M;
import X.C123D;
import X.C123F;
import X.C12C9;
import X.C197328122h;
import X.C197340122t;
import X.C197343122w;
import X.C19759212Cl;
import X.C19759812Cr;
import android.content.Context;
import android.net.Uri;
import android.view.View;
import androidx.core.graphics.drawable.IconCompat;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.gamecp.cloudgame_impl.providerv2.CGVideoCaptureProvider$videoCaptureListener$1;
import com.bytedance.gamecp.cloudgame_impl.xplaylistener.CGXPlayWrapperListener;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.functions.BiConsumer;
import java.nio.ByteBuffer;
import java.util.List;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public interface IXPlayApiForLive {

    public interface BusinessListener {

        public static final class DefaultImpls {
            public static void onCommonBizEvent(BusinessListener businessListener, CloudGameBizEvent cloudGameBizEvent) {
                Intrinsics.checkNotNullParameter(cloudGameBizEvent, "cloudGameBizEvent");
            }

            public static void onCommonNotify(BusinessListener businessListener, Map<String, ? extends Object> extras) {
                Intrinsics.checkNotNullParameter(extras, "extras");
            }

            public static void onReceiveAuthRequest(BusinessListener businessListener) {
            }

            public static void onReceiveCustomMsg(BusinessListener businessListener, String str) {
            }

            public static void onReceiveExitGameRequest(BusinessListener businessListener) {
            }

            public static void onReceiveRealNameAuthRequest(BusinessListener businessListener) {
            }
        }

        void onCommonBizEvent(CloudGameBizEvent cloudGameBizEvent);

        void onCommonNotify(Map<String, ? extends Object> map);

        void onReceiveAuthRequest();

        void onReceiveCustomMsg(String str);

        void onReceiveExitGameRequest();

        void onReceiveMiddlewareCustomMsg(JSONObject jSONObject);

        void onReceiveRealNameAuthRequest();
    }

    @Deprecated(message = "后续新增的权限统一使用CGPermissionListener")
    public interface CloudGamePermissionDelegate {
        void onRequestCameraPermission(int i, Function1<? super Boolean, Unit> function1);

        void onRequestReadPermission(int i, Function1<? super Boolean, Unit> function1);

        void onRequestWritePermission(int i, Function1<? super Boolean, Unit> function1);
    }

    /* loaded from: classes17.dex */
    public interface DependCallBack {
        void onResult(int i, String str, Map<String, String> map);
    }

    public interface IPluginInstallListener {
        void onFailed(String str, boolean z, int i);

        void onSuccess(String str, boolean z);
    }

    public interface IQueueStateListener {
        void onStateChange(IQueueToken iQueueToken);
    }

    public interface IQueueToken {
        Object LIZ();

        long getActualWaitingTime();

        long getExpireTime();

        String getGameId();

        long getQueueEstimatedWaitingTime();

        String getQueueId();

        int getRankTotal();

        int getRanking();

        IQueueState getState();

        String getStateInfo();

        String getSubChannel();

        int getSurpass();

        long getWaitTime();

        boolean isLocalExpire();
    }

    public interface IResolutionInfo {
        long getBitRate();

        String getId();

        String getName();
    }

    public interface PlayerListener {

        public static final class DefaultImpls {
            public static void onAudioFrame(PlayerListener playerListener, ByteBuffer byteBuffer, int i, int i2, int i3) {
            }

            public static void onCommonBizEvent(PlayerListener playerListener, int i, Map<String, String> map) {
            }

            public static void onError(PlayerListener playerListener, String str, String str2) {
            }

            public static void onInitSuccess(PlayerListener playerListener) {
            }

            public static void onLogin(PlayerListener playerListener) {
            }

            public static void onPlayEvent(PlayerListener playerListener, PlayerEvent event) {
                Intrinsics.checkNotNullParameter(event, "event");
            }

            public static void onPlayFail(PlayerListener playerListener, int i, String str) {
            }

            public static void onPlaySuccess(PlayerListener playerListener) {
            }

            public static void onReceiveCustomMsg(PlayerListener playerListener, String str) {
            }

            public static void onReceiveExitGameRequest(PlayerListener playerListener) {
            }

            public static void onReceiveLoginResult(PlayerListener playerListener, int i, String str) {
            }

            public static void onReceivePodInfo(PlayerListener playerListener, JSONObject jSONObject) {
            }

            public static void onSwitchResolution(PlayerListener playerListener, Integer num, String str) {
            }

            public static void onVideoFrame(PlayerListener playerListener, ByteBuffer byteBuffer, String str, int i, int i2, long j) {
            }
        }

        void LJJIFFI(String str, JSONObject jSONObject);

        void onAudioFrame(ByteBuffer byteBuffer, int i, int i2, int i3);

        void onCommonBizEvent(int i, Map<String, String> map);

        void onCommonNotify(Map<String, ? extends Object> map);

        void onError(String str, String str2);

        void onFirstFrameCancel(int i, String str);

        void onInitFail(int i, String str);

        void onInitReqSuccess();

        void onInitSuccess();

        void onLogin();

        void onPlayEvent(PlayerEvent playerEvent);

        void onPlayFail(int i, String str);

        void onPlaySuccess();

        void onReceiveCustomMsg(String str);

        void onReceiveExitGameRequest();

        void onReceiveLoginResult(int i, String str);

        void onReceivePodInfo(JSONObject jSONObject);

        void onSwitchResolution(Integer num, String str);

        void onVideoFrame(ByteBuffer byteBuffer, String str, int i, int i2, long j);

        void showShareImageDialog(String str, boolean z);
    }

    public interface VirtualResolutionInfo {
        int getVirtualType();
    }

    void LIZ(int i, int i2);

    void LIZIZ(Uri uri, int i, C123D c123d);

    void LIZJ(CGVideoCaptureProvider$videoCaptureListener$1 cGVideoCaptureProvider$videoCaptureListener$1);

    C19759212Cl LIZLLL();

    void LJ(C123F c123f);

    void LJFF();

    void LJI();

    void LJII(C197343122w c197343122w);

    boolean LJIIIIZZ();

    String LJIIIZ();

    void LJIIJ(boolean z);

    void LJIIJJI(C122M c122m);

    void LJIIL(String str, String str2, String str3, String str4, int i, int i2, Map map, Map map2, Map map3, String str5, String str6, RtcConfigure rtcConfigure, Map map4, AnonymousClass1266 anonymousClass1266, CGXPlayWrapperListener cGXPlayWrapperListener);

    void LJIILIIL(AnonymousClass1247 anonymousClass1247);

    void LJIILJJIL(C197328122h c197328122h);

    void LJIILL(C19759812Cr c19759812Cr, C197340122t c197340122t);

    void LJIILLIIL(JSONObject jSONObject);

    boolean LJIIZILJ();

    void LJIJ(AnonymousClass1232 anonymousClass1232);

    boolean LJIJI(int i);

    void addMonitorCommonParams(String str, Object obj);

    void addShortCut(Context context, String str, String str2, IconCompat iconCompat, String str3, String str4, boolean z, DependCallBack dependCallBack);

    void attachContext(Context context);

    void auth(Function3<? super Integer, ? super String, ? super Map<String, String>, Unit> function3);

    boolean checkPluginReady();

    void cloudGameRealName(Context context, RealNameConfig realNameConfig, DependCallBack dependCallBack, BusinessListener businessListener);

    void collect(boolean z, DependCallBack dependCallBack);

    void enableAudio(boolean z);

    void enableAudioCapture(boolean z);

    void exitQueue(IQueueToken iQueueToken);

    ICloudGamePreCheckApi getCloudGamePreCheckApi();

    CloudGameState getCloudGameState();

    IResolutionInfo getCurrentResolutionInfo();

    ResolutionInfoContext getResolutionInfoContext();

    List<IResolutionInfo> getSupportResolutionInfos();

    View getView();

    Map<String, String> getXplayCommonParams();

    boolean hasInit();

    void hideKeyboard();

    void initCloudGameBusiness(FragmentActivity fragmentActivity, String str, String str2, int i, String str3, Map<String, String> map, PlayerListener playerListener);

    void initCore(PlayerListener playerListener);

    void initWithQueue(IQueueToken iQueueToken, PlayerListener playerListener);

    void installPlugin(boolean z, IPluginInstallListener iPluginInstallListener);

    void isCollected(DependCallBack dependCallBack);

    boolean isEnableAudio();

    boolean isPlaying();

    boolean isPluginInstalled();

    boolean isShortcutExist(Context context, String str, String str2);

    boolean isVideoRecording(VideoRecord videoRecord);

    IQueueToken joinQueue();

    void notifyContainerState(long j, boolean z);

    void pausePlay();

    void play();

    void preConnectInit(Context context, String str);

    void pureDetect(BiConsumer<Integer, Integer> biConsumer);

    void resumePlay();

    void sendCustomMessage(String str, Function2<? super Boolean, ? super String, Unit> function2);

    boolean setFps(int i);

    void setPermissionDelegate(CloudGamePermissionDelegate cloudGamePermissionDelegate);

    void setPureDetectCallback(BiConsumer<Integer, Integer> biConsumer);

    void setQueueStateListener(IQueueStateListener iQueueStateListener);

    void showShortcutGuideDialog(Context context);

    void startVideoRecord(VideoRecordRequest videoRecordRequest);

    void stop();

    void stop(boolean z);

    void stopVideoCapture();

    void stopVideoRecord(VideoRecord videoRecord);

    void switchResolution(IResolutionInfo iResolutionInfo);

    void updateShortcut(Context context, String str, String str2, IconCompat iconCompat, String str3, String str4, DependCallBack dependCallBack);

    boolean waitingFirstFrame();

    /* loaded from: classes53.dex */
    public static final class CloudGameBizEvent {
        public final int LIZ;
        public final Map<String, String> LIZIZ;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof CloudGameBizEvent)) {
                return false;
            }
            CloudGameBizEvent cloudGameBizEvent = (CloudGameBizEvent) obj;
            return this.LIZ == cloudGameBizEvent.LIZ && Intrinsics.areEqual(this.LIZIZ, cloudGameBizEvent.LIZIZ);
        }

        public final int hashCode() {
            int i = this.LIZ * 31;
            Map<String, String> map = this.LIZIZ;
            return i + (map == null ? 0 : map.hashCode());
        }

        public final String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("CloudGameBizEvent(code=");
            sb.append(this.LIZ);
            sb.append(", data=");
            sb.append(this.LIZIZ);
            sb.append(')');
            return StringBuilderCache.release(sb);
        }

        public final int getCode() {
            return this.LIZ;
        }

        public final Map<String, String> getData() {
            return this.LIZIZ;
        }

        public CloudGameBizEvent(int i, Map<String, String> map) {
            this.LIZ = i;
            this.LIZIZ = map;
        }
    }

    public static final class CloudGameState {
        public final String LIZ;
        public final String LIZIZ;
        public final String LIZJ;
        public final String LIZLLL;
        public final String LJ;
        public final String LJFF;
        public final String LJI;
        public final String LJII;
        public final String LJIIIIZZ;
        public final int LJIIIZ;
        public final boolean LJIIJ;
        public final String LJIIJJI;
        public final String LJIIL;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof CloudGameState)) {
                return false;
            }
            CloudGameState cloudGameState = (CloudGameState) obj;
            return Intrinsics.areEqual(this.LIZ, cloudGameState.LIZ) && Intrinsics.areEqual(this.LIZIZ, cloudGameState.LIZIZ) && Intrinsics.areEqual(this.LIZJ, cloudGameState.LIZJ) && Intrinsics.areEqual(this.LIZLLL, cloudGameState.LIZLLL) && Intrinsics.areEqual(this.LJ, cloudGameState.LJ) && Intrinsics.areEqual(this.LJFF, cloudGameState.LJFF) && Intrinsics.areEqual(this.LJI, cloudGameState.LJI) && Intrinsics.areEqual(this.LJII, cloudGameState.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, cloudGameState.LJIIIIZZ) && this.LJIIIZ == cloudGameState.LJIIIZ && this.LJIIJ == cloudGameState.LJIIJ && Intrinsics.areEqual(this.LJIIJJI, cloudGameState.LJIIJJI) && Intrinsics.areEqual(this.LJIIL, cloudGameState.LJIIL);
        }

        public final int hashCode() {
            int iHashCode = ((((((((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode()) * 31) + this.LIZLLL.hashCode()) * 31) + this.LJ.hashCode()) * 31;
            String str = this.LJFF;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.LJI;
            int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.LJII;
            int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.LJIIIIZZ;
            return ((((((((iHashCode4 + (str4 != null ? str4.hashCode() : 0)) * 31) + this.LJIIIZ) * 31) + (this.LJIIJ ? 1231 : 1237)) * 31) + this.LJIIJJI.hashCode()) * 31) + this.LJIIL.hashCode();
        }

        public final String toString() {
            return O.C("CloudGameState(initLogId=", this.LIZ, ", codecType=", this.LIZIZ, ", core=", this.LIZJ, ", roomId=", this.LIZLLL, ", businessExtra=", this.LJ, ", podDc=", this.LJFF, ", podId=", this.LJI, ", planId=", this.LJII, ", productId=", this.LJIIIIZZ, ", supplierSdkType=", Integer.valueOf(this.LJIIIZ), ", needClientLaunchAuth=", Boolean.valueOf(this.LJIIJ), ", podDeviceModel=", this.LJIIJJI, ", podGpuInfo=", this.LJIIL, ')');
        }

        public final String getBusinessExtra() {
            return this.LJ;
        }

        public final String getCodecType() {
            return this.LIZIZ;
        }

        public final String getCore() {
            return this.LIZJ;
        }

        public final String getInitLogId() {
            return this.LIZ;
        }

        public CloudGameState(String initLogId, String codecType, int i, String core, String roomId, String businessExtra, boolean z, String str, String str2, String str3, String str4, String podDeviceModel, String podGpuInfo) {
            Intrinsics.checkNotNullParameter(initLogId, "initLogId");
            Intrinsics.checkNotNullParameter(codecType, "codecType");
            Intrinsics.checkNotNullParameter(core, "core");
            Intrinsics.checkNotNullParameter(roomId, "roomId");
            Intrinsics.checkNotNullParameter(businessExtra, "businessExtra");
            Intrinsics.checkNotNullParameter(podDeviceModel, "podDeviceModel");
            Intrinsics.checkNotNullParameter(podGpuInfo, "podGpuInfo");
            this.LIZ = initLogId;
            this.LIZIZ = codecType;
            this.LIZJ = core;
            this.LIZLLL = roomId;
            this.LJ = businessExtra;
            this.LJFF = str;
            this.LJI = str2;
            this.LJII = str3;
            this.LJIIIIZZ = str4;
            this.LJIIIZ = i;
            this.LJIIJ = z;
            this.LJIIJJI = podDeviceModel;
            this.LJIIL = podGpuInfo;
        }
    }

    /* loaded from: classes28.dex */
    public static final class PlayerEvent {
        public final int LIZ;
        public final JSONObject LIZIZ;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof PlayerEvent)) {
                return false;
            }
            PlayerEvent playerEvent = (PlayerEvent) obj;
            return this.LIZ == playerEvent.LIZ && Intrinsics.areEqual(this.LIZIZ, playerEvent.LIZIZ);
        }

        public final int hashCode() {
            int i = this.LIZ * 31;
            JSONObject jSONObject = this.LIZIZ;
            return i + (jSONObject == null ? 0 : jSONObject.hashCode());
        }

        public final String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("PlayerEvent(code=");
            sb.append(this.LIZ);
            sb.append(", data=");
            sb.append(this.LIZIZ);
            sb.append(')');
            return StringBuilderCache.release(sb);
        }

        public final int getCode() {
            return this.LIZ;
        }

        public final JSONObject getData() {
            return this.LIZIZ;
        }

        public PlayerEvent(int i, JSONObject jSONObject) {
            this.LIZ = i;
            this.LIZIZ = jSONObject;
        }
    }

    public static final class RealNameConfig {
        public final String LIZ;
        public final String LIZIZ;
        public final String LIZJ;

        public RealNameConfig() {
            this("", "", "");
        }

        public RealNameConfig(String clientKey, String realNameAgreementText, String realNameAgreementUrl) {
            Intrinsics.checkNotNullParameter(clientKey, "clientKey");
            Intrinsics.checkNotNullParameter(realNameAgreementText, "realNameAgreementText");
            Intrinsics.checkNotNullParameter(realNameAgreementUrl, "realNameAgreementUrl");
            this.LIZ = clientKey;
            this.LIZIZ = realNameAgreementText;
            this.LIZJ = realNameAgreementUrl;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class IQueueState {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ IQueueState[] $VALUES;
        public static final IQueueState DEFULT_ERROR;
        public static final IQueueState DEQUEUE;
        public static final IQueueState ERROR;
        public static final IQueueState EXPIRE;
        public static final IQueueState INQUEUE;
        public static final IQueueState RANKING;
        public static final IQueueState READY;

        public static EnumEntries<IQueueState> getEntries() {
            return $ENTRIES;
        }

        public static IQueueState[] values() {
            return (IQueueState[]) $VALUES.clone();
        }

        @Override // java.lang.Enum
        public String toString() {
            switch (C12C9.LIZ[ordinal()]) {
                case 1:
                    return "ERROR";
                case 2:
                    return "INQUEUE";
                case 3:
                    return "DEQUEUE";
                case 4:
                    return "RANKING";
                case 5:
                    return "READY";
                case 6:
                    return "EXPIRE";
                default:
                    return "";
            }
        }

        static {
            IQueueState iQueueState = new IQueueState("DEFULT_ERROR", 0);
            DEFULT_ERROR = iQueueState;
            IQueueState iQueueState2 = new IQueueState("ERROR", 1);
            ERROR = iQueueState2;
            IQueueState iQueueState3 = new IQueueState("INQUEUE", 2);
            INQUEUE = iQueueState3;
            IQueueState iQueueState4 = new IQueueState("DEQUEUE", 3);
            DEQUEUE = iQueueState4;
            IQueueState iQueueState5 = new IQueueState("RANKING", 4);
            RANKING = iQueueState5;
            IQueueState iQueueState6 = new IQueueState("READY", 5);
            READY = iQueueState6;
            IQueueState iQueueState7 = new IQueueState("EXPIRE", 6);
            EXPIRE = iQueueState7;
            IQueueState[] iQueueStateArr = {iQueueState, iQueueState2, iQueueState3, iQueueState4, iQueueState5, iQueueState6, iQueueState7};
            $VALUES = iQueueStateArr;
            $ENTRIES = EnumEntriesKt.enumEntries(iQueueStateArr);
        }

        public static IQueueState valueOf(String str) {
            return (IQueueState) Enum.valueOf(IQueueState.class, str);
        }

        public IQueueState(String str, int i) {
        }
    }
}
