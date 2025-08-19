package X;

import Y.AConsumerS126S0100000_39;
import android.content.Intent;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.common.utils.ToastUtil;
import com.bytedance.android.gamecp.host_api.cloudgame.CGUploadMediaType;
import com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive;
import com.bytedance.gamecp.cloudgame_impl.activity.MediaHelperActivity;
import com.bytedance.gamecp.cloudgame_impl.dialog.DoubleBallLoadingDialog;
import com.bytedance.gamecp.cloudgame_impl.model.CloudGameStartParam;
import com.bytedance.gamecp.cloudgame_impl.providerv2.CGCoreProvider;
import com.bytedance.gamecp.cloudgame_impl.providerv2.CGRuntimeContextProvider;
import com.bytedance.gamecp.cloudgame_impl.providerv2.base.CloudGameRuntimeProvider;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.nio.ByteBuffer;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS923S0100000_39;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.json.JSONObject;

@CloudGameRuntimeProvider(isLazyInit = false)
/* renamed from: X.123C, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C123C extends C123Y implements InterfaceC197468127r {
    public final C123D b = new C12D7() { // from class: X.123D
        @Override // X.C12D7
        public final void LIZ() {
        }

        @Override // X.C12D7
        public final void onSucceed() {
            C197347123a.LIZLLL("CGMediaUploadProvider", "onSucceed");
            ToastUtil.LIZIZ("上传成功", 0);
            this.LIZ.LJJJJZI();
        }

        @Override // X.C12D7
        public final void onStart() {
            final C123C c123c = this.LIZ;
            c123c.getClass();
            C197347123a.LIZLLL("CGMediaUploadProvider", "展示双色球");
            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler, "CGMediaUploadProvider_showLoadingBall");
            transmitHandler.post(new Runnable() { // from class: X.123E
                public CallbackRunnable _d_p;
                public final /* synthetic */ String b = "正在上传";

                @Override // java.lang.Runnable
                public final void run() {
                    FragmentActivity activity;
                    InterfaceC197466127p interfaceC197466127p;
                    C19758012Bz c19758012Bz = c123c.a;
                    if (c19758012Bz != null && (interfaceC197466127p = c19758012Bz.LIZ) != null) {
                        activity = interfaceC197466127p.getActivity();
                    } else {
                        activity = null;
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("showLoadingBall activity=");
                    sb.append(activity);
                    C197347123a.LIZLLL("CGMediaUploadProvider", StringBuilderCache.release(sb));
                    if (activity != null) {
                        C123C c123c2 = c123c;
                        DoubleBallLoadingDialog doubleBallLoadingDialog = new DoubleBallLoadingDialog(activity, this.b);
                        c123c2.d = doubleBallLoadingDialog;
                        C122J.LIZJ(doubleBallLoadingDialog);
                    }
                }
            });
        }

        @Override // X.C12D7
        public final void onFailed(String errorMsg) {
            Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onFailed， errorMsg=");
            sb.append(errorMsg);
            C197347123a.LIZLLL("CGMediaUploadProvider", StringBuilderCache.release(sb));
            ToastUtil.LIZIZ(errorMsg, 0);
            this.LIZ.LJJJJZI();
        }
    };
    public CompositeDisposable c;
    public DoubleBallLoadingDialog d;

    @Override // X.InterfaceC197468127r
    public final void LJI(int i, String str, IXPlayApiForLive.CloudGameState cloudGameState) {
    }

    @Override // X.InterfaceC197468127r
    public final void LJJIIJ(IXPlayApiForLive.CloudGameState cloudGameState) {
    }

    @Override // X.InterfaceC197468127r
    public final void LJJIJIIJIL() {
    }

    @Override // X.InterfaceC197468127r
    public final void LJJIJIL(int i, String str) {
    }

    @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive.PlayerListener
    public final void onCommonNotify(Map<String, ? extends Object> map) {
    }

    @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive.PlayerListener
    public final void onInitFail(int i, String str) {
    }

    @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive.PlayerListener
    public final void onInitReqSuccess() {
    }

    @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive.PlayerListener
    public final void onLogin() {
        IXPlayApiForLive.PlayerListener.DefaultImpls.onLogin(this);
    }

    @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive.PlayerListener
    public final void onPlaySuccess() {
        IXPlayApiForLive.PlayerListener.DefaultImpls.onPlaySuccess(this);
    }

    @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive.PlayerListener
    public final void onReceiveExitGameRequest() {
        IXPlayApiForLive.PlayerListener.DefaultImpls.onReceiveExitGameRequest(this);
    }

    public final void LJJJJZI() {
        C197347123a.LIZLLL("CGMediaUploadProvider", "隐藏双色球");
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "CGMediaUploadProvider_hideLoadingBall");
        transmitHandler.post(new Runnable() { // from class: X.123G
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                DoubleBallLoadingDialog doubleBallLoadingDialog = this.a.d;
                if (doubleBallLoadingDialog != null) {
                    C122J.LIZIZ(doubleBallLoadingDialog);
                }
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v5, types: [X.123F] */
    @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive.PlayerListener
    public final void onInitSuccess() {
        CGCoreProvider cGCoreProvider;
        IXPlayApiForLive iXPlayApiForLive;
        C197347123a.LIZLLL("CGMediaUploadProvider", "onInitSuccess");
        C19758012Bz c19758012Bz = this.a;
        if (c19758012Bz != null && (cGCoreProvider = (CGCoreProvider) c19758012Bz.LIZIZ(Reflection.getOrCreateKotlinClass(CGCoreProvider.class))) != null && (iXPlayApiForLive = cGCoreProvider.c) != 0) {
            iXPlayApiForLive.LJ(new C123I() { // from class: X.123F
                @Override // X.C123I
                public final void onUploadAlbumImage() {
                    FragmentActivity activity;
                    String str;
                    CGCoreProvider cGCoreProvider2;
                    IXPlayApiForLive iXPlayApiForLive2;
                    CGRuntimeContextProvider cGRuntimeContextProvider;
                    CloudGameStartParam cloudGameStartParam;
                    InterfaceC197466127p interfaceC197466127p;
                    C123C c123c = this.LIZ;
                    int type = CGUploadMediaType.IMAGE.getType();
                    c123c.getClass();
                    C197347123a.LIZLLL("CGMediaUploadProvider", "openAlbum");
                    C19758012Bz c19758012Bz2 = c123c.a;
                    if (c19758012Bz2 != null && (interfaceC197466127p = c19758012Bz2.LIZ) != null) {
                        activity = interfaceC197466127p.getActivity();
                    } else {
                        activity = null;
                    }
                    C19758012Bz c19758012Bz3 = c123c.a;
                    if (c19758012Bz3 != null && (cGRuntimeContextProvider = (CGRuntimeContextProvider) c19758012Bz3.LIZIZ(Reflection.getOrCreateKotlinClass(CGRuntimeContextProvider.class))) != null && (cloudGameStartParam = cGRuntimeContextProvider.b) != null) {
                        str = cloudGameStartParam.LIZLLL;
                    } else {
                        str = null;
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("gameId=");
                    sb.append(str);
                    C197347123a.LIZLLL("CGMediaUploadProvider", StringBuilderCache.release(sb));
                    if (activity != null && !TextUtils.isEmpty(str)) {
                        CompositeDisposable compositeDisposable = new CompositeDisposable();
                        c123c.c = compositeDisposable;
                        Disposable disposableSubscribe = C1478570oTE.LIZ().LIZJ(C1781380wLd.class).subscribe(new AConsumerS126S0100000_39((Function1) new ALambdaS923S0100000_39(c123c, 425), 120));
                        if (disposableSubscribe != null) {
                            AnonymousClass1208.LIZ(disposableSubscribe, compositeDisposable);
                        }
                        Intent intent = new Intent(activity, (Class<?>) MediaHelperActivity.class);
                        intent.putExtra("mediaType", type);
                        intent.putExtra("gameId", str);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(activity, intent);
                        return;
                    }
                    C197347123a.LIZ("CGMediaUploadProvider", "openAlbum failed");
                    C19758012Bz c19758012Bz4 = c123c.a;
                    if (c19758012Bz4 == null || (cGCoreProvider2 = (CGCoreProvider) c19758012Bz4.LIZ(Reflection.getOrCreateKotlinClass(CGCoreProvider.class))) == null || (iXPlayApiForLive2 = cGCoreProvider2.c) == null) {
                        return;
                    }
                    iXPlayApiForLive2.LIZIZ(null, type, null);
                }
            });
        }
    }

    @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive.PlayerListener
    public void onPlayEvent(IXPlayApiForLive.PlayerEvent playerEvent) {
        C122K.onPlayEvent(this, playerEvent);
    }

    @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive.PlayerListener
    public final void onReceiveCustomMsg(String str) {
        IXPlayApiForLive.PlayerListener.DefaultImpls.onReceiveCustomMsg(this, str);
    }

    @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive.PlayerListener
    public final void onReceivePodInfo(JSONObject jSONObject) {
        IXPlayApiForLive.PlayerListener.DefaultImpls.onReceivePodInfo(this, jSONObject);
    }

    @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive.PlayerListener
    public void onCommonBizEvent(int i, Map<String, String> map) {
        C122K.onCommonBizEvent(this, i, map);
    }

    @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive.PlayerListener
    public final void onError(String str, String str2) {
        IXPlayApiForLive.PlayerListener.DefaultImpls.onError(this, str, str2);
    }

    @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive.PlayerListener
    public final void onPlayFail(int i, String str) {
        IXPlayApiForLive.PlayerListener.DefaultImpls.onPlayFail(this, i, str);
    }

    @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive.PlayerListener
    public final void onReceiveLoginResult(int i, String str) {
        IXPlayApiForLive.PlayerListener.DefaultImpls.onReceiveLoginResult(this, i, str);
    }

    @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive.PlayerListener
    public final void onSwitchResolution(Integer num, String str) {
        IXPlayApiForLive.PlayerListener.DefaultImpls.onSwitchResolution(this, num, str);
    }

    @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive.PlayerListener
    public final void LJJIFFI(String action, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(action, "action");
    }

    @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive.PlayerListener
    public final void onFirstFrameCancel(int i, String error) {
        Intrinsics.checkNotNullParameter(error, "error");
    }

    @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive.PlayerListener
    public final void showShareImageDialog(String imagePath, boolean z) {
        Intrinsics.checkNotNullParameter(imagePath, "imagePath");
    }

    @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive.PlayerListener
    public final void onAudioFrame(ByteBuffer byteBuffer, int i, int i2, int i3) {
        IXPlayApiForLive.PlayerListener.DefaultImpls.onAudioFrame(this, byteBuffer, i, i2, i3);
    }

    @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive.PlayerListener
    public final void onVideoFrame(ByteBuffer byteBuffer, String str, int i, int i2, long j) {
        IXPlayApiForLive.PlayerListener.DefaultImpls.onVideoFrame(this, byteBuffer, str, i, i2, j);
    }
}
