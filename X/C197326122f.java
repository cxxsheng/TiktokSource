package X;

import Y.ACListenerS253S0200000_20;
import Y.ACListenerS25S1300000_39;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.util.Log;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.base.core.service.depend.CloudGameCloseReason;
import com.bytedance.android.gamecp.common.utils.Sp;
import com.bytedance.android.gamecp.host_api.HostProxy;
import com.bytedance.android.gamecp.host_api.business.IHostBusiness;
import com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.gamecp.cloudgame_impl.model.CloudGameStartParam;
import com.bytedance.gamecp.cloudgame_impl.providerv2.CGCoreProvider;
import com.bytedance.gamecp.cloudgame_impl.providerv2.CGRuntimeContextProvider;
import com.bytedance.gamecp.cloudgame_impl.providerv2.CGVideoCaptureProvider;
import com.bytedance.gamecp.cloudgame_impl.providerv2.base.CloudGameRuntimeProvider;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentLinkedDeque;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS19S0401000_39;
import kotlin.jvm.internal.ALambdaS512S0200000_39;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

@CloudGameRuntimeProvider(isLazyInit = false)
/* renamed from: X.122f, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C197326122f extends C123Y implements C0X5S, InterfaceC197468127r, C129P {
    public final ConcurrentLinkedDeque<List<String>> b = new ConcurrentLinkedDeque<>();
    public final ConcurrentLinkedDeque<Function1<List<Integer>, Unit>> c = new ConcurrentLinkedDeque<>();
    public final CopyOnWriteArrayList<Dialog> d = new CopyOnWriteArrayList<>();
    public volatile boolean e;
    public volatile TransmitHandler f;
    public final TokenCert g;
    public final TokenCert h;
    public final TokenCert i;

    @Override // X.C0X5S
    public final void LIZJ() {
    }

    @Override // X.C0X5S
    public final void LJ() {
    }

    @Override // X.InterfaceC197468127r
    public final void LJI(int i, String str, IXPlayApiForLive.CloudGameState cloudGameState) {
    }

    @Override // X.C0X5S
    public final void LJIIL() {
    }

    @Override // X.C0X5S
    public final void LJJI(Bundle bundle) {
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

    @Override // X.C0X5S
    public final void LJJJJLL() {
    }

    @Override // X.C0X5S
    public final void LJJJJZ() {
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

    @Override // X.C0X5S
    public final void LJJIIZI() {
        C197347123a.LIZLLL("CGPermissionProvider", "dispatchOnDestroy");
        LJJLI();
    }

    public final C197341122u LJJJLIIL() {
        C197407125i c197407125i;
        C19758012Bz c19758012Bz = this.a;
        if (c19758012Bz != null && (c197407125i = (C197407125i) c19758012Bz.LIZ(Reflection.getOrCreateKotlinClass(C197407125i.class))) != null) {
            return c197407125i.l;
        }
        return null;
    }

    public final String LJJJLL() {
        CGRuntimeContextProvider cGRuntimeContextProvider;
        CloudGameStartParam cloudGameStartParam;
        String str;
        C19758012Bz c19758012Bz = this.a;
        if (c19758012Bz == null || (cGRuntimeContextProvider = (CGRuntimeContextProvider) c19758012Bz.LIZ(Reflection.getOrCreateKotlinClass(CGRuntimeContextProvider.class))) == null || (cloudGameStartParam = cGRuntimeContextProvider.b) == null || (str = cloudGameStartParam.LIZIZ) == null) {
            return "";
        }
        return str;
    }

    public C197326122f() {
        TokenCert.Companion companion = TokenCert.Companion;
        TokenCert tokenCertWith = companion.with("bpea-gcp_request_location_permission");
        tokenCertWith.auth("iikc");
        this.g = tokenCertWith;
        this.h = companion.with("bpea-gmcp_xplay_microphone_permission");
        this.i = companion.with("bpea-gmcp_xplay_support_camera_and_album");
    }

    public final void LJJL() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("handleNextRequest isRequesting=");
        sb.append(this.e);
        C197347123a.LIZLLL("CGPermissionProvider", StringBuilderCache.release(sb));
        if (!this.e) {
            List<String> listPoll = this.b.poll();
            Function1<List<Integer>, Unit> function1Poll = this.c.poll();
            ArrayList arrayList = new ArrayList();
            if (listPoll != null && function1Poll != null) {
                this.e = true;
                LJJJZ(0, listPoll, arrayList, function1Poll);
            }
        }
    }

    public final void LJJLI() {
        this.b.clear();
        this.c.clear();
        TransmitHandler transmitHandler = this.f;
        if (transmitHandler != null) {
            QmiHandler.removeCallbacksAndMessages2(transmitHandler, null);
        }
        this.f = null;
        Iterator<Dialog> it = this.d.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            Dialog next = it.next();
            Intrinsics.checkNotNull(next);
            C122J.LIZIZ(next);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v8, types: [X.122h] */
    @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive.PlayerListener
    public final void onInitSuccess() {
        CGCoreProvider cGCoreProvider;
        IXPlayApiForLive iXPlayApiForLive;
        C197347123a.LIZLLL("CGPermissionProvider", "CGPermissionProvider onInitSuccess");
        this.e = false;
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "CGPermissionProvider_onInitSuccess_handler");
        this.f = transmitHandler;
        C19758012Bz c19758012Bz = this.a;
        if (c19758012Bz != null && (cGCoreProvider = (CGCoreProvider) c19758012Bz.LIZ(Reflection.getOrCreateKotlinClass(CGCoreProvider.class))) != null && (iXPlayApiForLive = cGCoreProvider.c) != 0) {
            iXPlayApiForLive.LJIILJJIL(new C0PKY() { // from class: X.122h
                @Override // X.C0PKY
                public final void requestPermissionList(List<String> permissionList, Function1<? super List<Integer>, Unit> requestResultCallback) {
                    Intrinsics.checkNotNullParameter(permissionList, "permissionList");
                    Intrinsics.checkNotNullParameter(requestResultCallback, "requestResultCallback");
                    C197347123a.LIZLLL("CGPermissionProvider", "requestPermissionList");
                    this.LIZ.LJJJLZIJ(permissionList, requestResultCallback);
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

    @Override // X.C0X5S
    public final void LJIILLIIL(Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
    }

    @Override // X.C129P
    public final void LJJJIL(String reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
    }

    @Override // X.C0X5S
    public final void LJJJJ(Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
    }

    @Override // X.C0X5S
    public final void dg(Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "intent");
    }

    @Override // X.C129P
    public final void onGameClose(CloudGameCloseReason reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
    }

    @Override // X.C129P
    public final void LJJIZ(String from) {
        Intrinsics.checkNotNullParameter(from, "from");
        C197347123a.LIZLLL("CGPermissionProvider", "onGameReStart");
        LJJLI();
    }

    public final int LJJJJZI(String permission) {
        Context contextLIZLLL;
        InterfaceC197466127p interfaceC197466127p;
        Intrinsics.checkNotNullParameter(permission, "permission");
        C197347123a.LIZLLL("CGPermissionProvider", "checkPermissionStatus");
        try {
            C19758012Bz c19758012Bz = this.a;
            if (c19758012Bz == null || (interfaceC197466127p = c19758012Bz.LIZ) == null || (contextLIZLLL = interfaceC197466127p.getContext()) == null) {
                contextLIZLLL = C19596811f1.LIZLLL();
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("checkPermissionStatus context = ");
            sb.append(contextLIZLLL);
            C197347123a.LIZLLL("CGPermissionProvider", StringBuilderCache.release(sb));
            if (contextLIZLLL != null && ContextCompat.checkSelfPermission(contextLIZLLL, permission) == 0) {
                C197347123a.LIZLLL("CGPermissionProvider", "checkPermissionStatus PERMISSION_GRANTED");
                return 1;
            }
            return 0;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.g.cl.pro6.CGPermissionProvider", "checkPermissionStatus", "java/lang/Throwable", ProfileManager.VERSION);
            String stackTraceString = Log.getStackTraceString(th);
            Intrinsics.checkNotNullExpressionValue(stackTraceString, "getStackTraceString(...)");
            C197347123a.LIZ("CGPermissionProvider", stackTraceString);
            return 0;
        }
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

    public final void LJJJLZIJ(List<String> permissionList, Function1<? super List<Integer>, Unit> requestResultCallback) {
        Intrinsics.checkNotNullParameter(permissionList, "permissionList");
        Intrinsics.checkNotNullParameter(requestResultCallback, "requestResultCallback");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("handleNewRequest permissionList=");
        sb.append(permissionList);
        sb.append(" trace=");
        sb.append(Log.getStackTraceString(new Throwable()));
        C197347123a.LIZLLL("CGPermissionProvider", StringBuilderCache.release(sb));
        this.b.offer(permissionList);
        this.c.offer(requestResultCallback);
        TransmitHandler transmitHandler = this.f;
        if (transmitHandler != null) {
            transmitHandler.post(new Runnable() { // from class: X.122o
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.LJJL();
                }
            });
        }
    }

    @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive.PlayerListener
    public final void onAudioFrame(ByteBuffer byteBuffer, int i, int i2, int i3) {
        IXPlayApiForLive.PlayerListener.DefaultImpls.onAudioFrame(this, byteBuffer, i, i2, i3);
    }

    public final void LJJLIIIIJ(final Function1<? super Integer, Unit> function1, TokenCert tokenCert, C0WW6 c0ww6, final String str) {
        FragmentActivity activity;
        InterfaceC197466127p interfaceC197466127p;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("request permission: ");
        sb.append(str);
        C197347123a.LIZLLL("CGPermissionProvider", StringBuilderCache.release(sb));
        C19758012Bz c19758012Bz = this.a;
        if (c19758012Bz != null && (interfaceC197466127p = c19758012Bz.LIZ) != null) {
            activity = interfaceC197466127p.getActivity();
        } else {
            activity = null;
        }
        if (activity != null) {
            if (LJJJJZI(str) == 1) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("already have permission: ");
                sb2.append(str);
                C197347123a.LIZLLL("CGPermissionProvider", StringBuilderCache.release(sb2));
                function1.invoke(1);
                return;
            }
            TokenCert tokenCert2 = C828650WVw.LIZ;
            C19717611yV c19717611yV = new C19717611yV(activity);
            c19717611yV.LIZJ = c0ww6;
            c19717611yV.LIZ(new InterfaceC2273531Ds4() { // from class: X.0Ud2
                @Override // X.InterfaceC2273531Ds4
                public final void LIZ(String... permissions) {
                    Intrinsics.checkNotNullParameter(permissions, "permissions");
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("permission deny: ");
                    sb3.append(str);
                    C197347123a.LIZLLL("CGPermissionProvider", StringBuilderCache.release(sb3));
                    function1.invoke(0);
                }

                @Override // X.InterfaceC2273531Ds4
                public final void LIZJ(String... permissions) {
                    Intrinsics.checkNotNullParameter(permissions, "permissions");
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("permission grant: ");
                    sb3.append(str);
                    C197347123a.LIZLLL("CGPermissionProvider", StringBuilderCache.release(sb3));
                    function1.invoke(1);
                }
            }, tokenCert, str);
            return;
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("dialoga is null: ");
        sb3.append(c0ww6);
        sb3.append(" or activity is null, fail to request permission: ");
        sb3.append(str);
        C197347123a.LIZLLL("CGPermissionProvider", StringBuilderCache.release(sb3));
        function1.invoke(0);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final void LJJJZ(int i, final List list, final List list2, final Function1 function1) {
        Boolean boolValueOf;
        CGVideoCaptureProvider cGVideoCaptureProvider;
        boolean zBooleanValue;
        Boolean boolLIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("handleNextPermission permissionList=");
        sb.append(list);
        sb.append(" index=");
        sb.append(i);
        C197347123a.LIZLLL("CGPermissionProvider", StringBuilderCache.release(sb));
        final int i2 = i + 1;
        if (i < list.size()) {
            String str = (String) list.get(i);
            switch (str.hashCode()) {
                case -1611296843:
                    if (str.equals("LOCATION")) {
                        ALambdaS19S0401000_39 aLambdaS19S0401000_39 = new ALambdaS19S0401000_39(list2, this, list, i2, function1, 0);
                        String strLJIIJ = C826900WPd.LJIIJ(R.string.__res_0x7f111084);
                        Intrinsics.checkNotNullExpressionValue(strLJIIJ, "getString(...)");
                        String strLJIIJJI = C826900WPd.LJIIJJI(R.string.__res_0x7f111083, LJJJLL());
                        Intrinsics.checkNotNullExpressionValue(strLJIIJJI, "getString(...)");
                        LJJLIIIJ("LOCATION", "key_granted_location_games", strLJIIJ, strLJIIJJI, new ALambdaS512S0200000_39(this, (C197326122f) aLambdaS19S0401000_39, (Function1<? super Integer, Unit>) 151));
                        return;
                    }
                    break;
                case 523054916:
                    if (str.equals("WRITE_MEDIA")) {
                        list2.add(1);
                        TransmitHandler transmitHandler = this.f;
                        if (transmitHandler == null) {
                            return;
                        }
                        transmitHandler.post(new Runnable() { // from class: X.122l
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                this.LJJJZ(i2, list, list2, function1);
                            }
                        });
                        return;
                    }
                    break;
                case 1107437128:
                    if (str.equals("RECORD_AUDIO")) {
                        LJJLIIIIJ(new ALambdaS19S0401000_39(list2, this, list, i2, function1, 2), this.h, new C0WW6() { // from class: X.0WmC
                            /* JADX WARN: Multi-variable type inference failed */
                            /* JADX WARN: Type inference failed for: r1v0, types: [T, android.app.Dialog] */
                            @Override // X.C0WW6
                            public final void LIZ(Activity activity, final C0WVT c0wvt, String[] permissions) {
                                String string;
                                String string2;
                                String string3;
                                Intrinsics.checkNotNullParameter(permissions, "permissions");
                                Ref.ObjectRef objectRef = new Ref.ObjectRef();
                                IHostBusiness hostBusiness = HostProxy.getHostService().getHostBusiness();
                                String string4 = null;
                                if (activity != null) {
                                    string = activity.getString(R.string.__res_0x7f113474);
                                    string2 = activity.getString(R.string.__res_0x7f113472);
                                    string3 = activity.getString(R.string.__res_0x7f113473);
                                } else {
                                    string = null;
                                    string2 = null;
                                    string3 = null;
                                }
                                ACListenerS253S0200000_20 aCListenerS253S0200000_20 = new ACListenerS253S0200000_20(c0wvt, objectRef, 3);
                                if (activity != null) {
                                    string4 = activity.getString(R.string.__res_0x7f113471);
                                }
                                ?? LJIIJJI = hostBusiness.LJIIJJI(activity, string, string2, string3, aCListenerS253S0200000_20, string4, new ACListenerS253S0200000_20(c0wvt, objectRef, 4));
                                objectRef.element = LJIIJJI;
                                if (LJIIJJI != 0) {
                                    LJIIJJI.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: X.0WmD
                                        @Override // android.content.DialogInterface.OnCancelListener
                                        public final void onCancel(DialogInterface dialogInterface) {
                                            C0WVT c0wvt2 = c0wvt;
                                            if (c0wvt2 != null) {
                                                c0wvt2.cancel();
                                            }
                                            C1EWE.LIZIZ(4, "AudioRecordPermissionDialog", "listen click cancel");
                                        }
                                    });
                                }
                                Dialog dialog = (Dialog) objectRef.element;
                                if (dialog != null) {
                                    dialog.setCancelable(true);
                                }
                                Dialog dialog2 = (Dialog) objectRef.element;
                                if (dialog2 != null) {
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(dialog2);
                                }
                            }
                        }, "android.permission.RECORD_AUDIO");
                        return;
                    }
                    break;
                case 1237722075:
                    if (str.equals("READ_MEDIA")) {
                        list2.add(1);
                        TransmitHandler transmitHandler2 = this.f;
                        if (transmitHandler2 == null) {
                            return;
                        }
                        transmitHandler2.post(new Runnable() { // from class: X.122m
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                this.LJJJZ(i2, list, list2, function1);
                            }
                        });
                        return;
                    }
                    break;
                case 1980544805:
                    if (str.equals("CAMERA")) {
                        ALambdaS19S0401000_39 aLambdaS19S0401000_392 = new ALambdaS19S0401000_39(list2, this, list, i2, function1, 1);
                        C19758012Bz c19758012Bz = this.a;
                        if (c19758012Bz != null && (cGVideoCaptureProvider = (CGVideoCaptureProvider) c19758012Bz.LIZIZ(Reflection.getOrCreateKotlinClass(CGVideoCaptureProvider.class))) != null) {
                            C197339122s c197339122sLJJJLIIL = cGVideoCaptureProvider.LJJJLIIL();
                            if (c197339122sLJJJLIIL != null && (boolLIZJ = c197339122sLJJJLIIL.LIZJ()) != null) {
                                zBooleanValue = boolLIZJ.booleanValue();
                            } else {
                                zBooleanValue = false;
                            }
                            boolValueOf = Boolean.valueOf(zBooleanValue);
                        } else {
                            boolValueOf = null;
                        }
                        if (!Intrinsics.areEqual(boolValueOf, Boolean.TRUE)) {
                            aLambdaS19S0401000_392.invoke(0);
                            C197341122u c197341122uLJJJLIIL = LJJJLIIL();
                            if (c197341122uLJJJLIIL == null) {
                                return;
                            }
                            c197341122uLJJJLIIL.LJFF("game_permission", "request_stage_pod", false);
                            return;
                        }
                        String strLJIIJ2 = C826900WPd.LJIIJ(R.string.__res_0x7f111078);
                        Intrinsics.checkNotNullExpressionValue(strLJIIJ2, "getString(...)");
                        String strLJIIJJI2 = C826900WPd.LJIIJJI(R.string.__res_0x7f111077, LJJJLL());
                        Intrinsics.checkNotNullExpressionValue(strLJIIJJI2, "getString(...)");
                        LJJLIIIJ("CAMERA", "key_granted_camera_games", strLJIIJ2, strLJIIJJI2, new ALambdaS512S0200000_39(this, (C197326122f) aLambdaS19S0401000_392, (Function1<? super Integer, Unit>) 150));
                        return;
                    }
                    break;
            }
            list2.add(0);
            TransmitHandler transmitHandler3 = this.f;
            if (transmitHandler3 != null) {
                transmitHandler3.post(new Runnable() { // from class: X.122n
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        this.LJJJZ(i2, list, list2, function1);
                    }
                });
                return;
            }
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("finishCurrentRequest statusList=");
        sb2.append(list2);
        C197347123a.LIZLLL("CGPermissionProvider", StringBuilderCache.release(sb2));
        this.e = false;
        function1.invoke(list2);
        TransmitHandler transmitHandler4 = this.f;
        if (transmitHandler4 == null) {
            return;
        }
        transmitHandler4.post(new Runnable() { // from class: X.122p
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.LJJL();
            }
        });
    }

    @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive.PlayerListener
    public final void onVideoFrame(ByteBuffer byteBuffer, String str, int i, int i2, long j) {
        IXPlayApiForLive.PlayerListener.DefaultImpls.onVideoFrame(this, byteBuffer, str, i, i2, j);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v2, types: [T, android.app.Dialog, java.lang.Object] */
    public final void LJJLIIIJ(final String permissionType, final String spKey, String title, String desc, final Function1<? super Boolean, Unit> userChooseCallback) {
        CloudGameStartParam cloudGameStartParam;
        String str;
        InterfaceC197466127p interfaceC197466127p;
        FragmentActivity activity;
        CGRuntimeContextProvider cGRuntimeContextProvider;
        Intrinsics.checkNotNullParameter(permissionType, "permissionType");
        Intrinsics.checkNotNullParameter(spKey, "spKey");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(desc, "desc");
        Intrinsics.checkNotNullParameter(userChooseCallback, "userChooseCallback");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("showGameUserPermissionDialog type=");
        sb.append(permissionType);
        C197347123a.LIZLLL("CGPermissionProvider", StringBuilderCache.release(sb));
        C19758012Bz c19758012Bz = this.a;
        if (c19758012Bz != null && (cGRuntimeContextProvider = (CGRuntimeContextProvider) c19758012Bz.LIZ(Reflection.getOrCreateKotlinClass(CGRuntimeContextProvider.class))) != null) {
            cloudGameStartParam = cGRuntimeContextProvider.b;
        } else {
            cloudGameStartParam = null;
        }
        final String str2 = "";
        if (cloudGameStartParam == null || (str = cloudGameStartParam.LIZLLL) == null) {
            str = "";
        }
        List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) str, new String[]{"#"}, false, 0, 6, (Object) null);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("getRealGameId splitStrings=");
        sb2.append(listSplit$default);
        C197347123a.LIZLLL("CGPermissionProvider", StringBuilderCache.release(sb2));
        if (!listSplit$default.isEmpty()) {
            str2 = (String) listSplit$default.get(0);
        }
        if (str2.length() == 0) {
            userChooseCallback.invoke(Boolean.FALSE);
            return;
        }
        Object value = Sp.LIZLLL.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        final Set<String> stringSetJustDisk = ((Keva) value).getStringSetJustDisk(spKey, new LinkedHashSet());
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("showGameUserPermissionDialog type=");
        sb3.append(permissionType);
        sb3.append(" grantedGameSet=");
        sb3.append(stringSetJustDisk);
        C197347123a.LIZLLL("CGPermissionProvider", StringBuilderCache.release(sb3));
        if (stringSetJustDisk.contains(str2)) {
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("showGameUserPermissionDialog type=");
            sb4.append(permissionType);
            sb4.append(" grantedGameSet.contains(gamePackageName)");
            C197347123a.LIZLLL("CGPermissionProvider", StringBuilderCache.release(sb4));
            userChooseCallback.invoke(Boolean.TRUE);
            return;
        }
        C19758012Bz c19758012Bz2 = this.a;
        if (c19758012Bz2 != null && (interfaceC197466127p = c19758012Bz2.LIZ) != null && (activity = interfaceC197466127p.getActivity()) != null) {
            final Ref.ObjectRef objectRef = new Ref.ObjectRef();
            ?? LJIIJJI = HostProxy.getHostService().getHostBusiness().LJIIJJI(activity, title, desc, C826900WPd.LJIIJ(R.string.__res_0x7f11107c), new DialogInterface.OnClickListener() { // from class: X.122g
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append("showGameUserPermissionDialog type=");
                    sb5.append(permissionType);
                    sb5.append(" 同意");
                    C197347123a.LIZLLL("CGPermissionProvider", StringBuilderCache.release(sb5));
                    Dialog dialog = objectRef.element;
                    if (dialog != null) {
                        C197326122f c197326122f = this;
                        C122J.LIZIZ(dialog);
                        c197326122f.d.remove(dialog);
                    }
                    stringSetJustDisk.add(str2);
                    Object value2 = Sp.LIZLLL.getValue();
                    Intrinsics.checkNotNullExpressionValue(value2, "getValue(...)");
                    ((Keva) value2).storeStringSetJustDisk(spKey, stringSetJustDisk);
                    userChooseCallback.invoke(Boolean.TRUE);
                }
            }, C826900WPd.LJIIJ(R.string.__res_0x7f11107b), new ACListenerS25S1300000_39(permissionType, objectRef, userChooseCallback, this, 1));
            objectRef.element = LJIIJJI;
            if (LJIIJJI != 0) {
                this.d.add(LJIIJJI);
                GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(LJIIJJI);
                return;
            }
            return;
        }
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append("showGameUserPermissionDialog type=");
        sb5.append(permissionType);
        sb5.append(" activity == null");
        C197347123a.LIZLLL("CGPermissionProvider", StringBuilderCache.release(sb5));
        userChooseCallback.invoke(Boolean.FALSE);
    }
}
