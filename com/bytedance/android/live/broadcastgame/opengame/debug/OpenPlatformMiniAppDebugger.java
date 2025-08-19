package com.bytedance.android.live.broadcastgame.opengame.debug;

import X.C04YG;
import X.C0AGM;
import X.C1428370nAG;
import X.C1431240nEt;
import X.C1465310o7q;
import X.C1621630sBy;
import X.C1637570sbg;
import X.C2525409oH;
import X.C297850BfA;
import X.C945080aal;
import X.InterfaceC1162204Zt;
import X.InterfaceC1464760o6x;
import X.InterfaceC1465240o7j;
import X.InterfaceC1465380o7x;
import X.InterfaceC1702406ep;
import Y.AConsumerS117S0100000_30;
import android.content.Context;
import android.content.DialogInterface;
import android.net.Uri;
import android.view.ViewGroup;
import android.widget.Toast;
import com.GlobalProxyLancet;
import com.bytedance.android.live.broadcastgame.api.openplatform.PluginType;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.widget.LiveDialog;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.net.URLConnection;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;
import kotlin.jvm.internal.ALambdaS555S0200000_30;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes25.dex */
public final class OpenPlatformMiniAppDebugger extends OpenPlatformBaseDebugger implements OnMessageListener {
    public static final /* synthetic */ int h = 0;
    public IMessageManager b;
    public Disposable c;
    public boolean d;
    public final /* synthetic */ C1428370nAG a = new C1428370nAG();
    public String e = "";
    public String f = "";
    public PluginType g = PluginType.UNKNOWN_TYPE;

    @Override // com.bytedance.android.live.broadcastgame.opengame.debug.OpenPlatformBaseDebugger, X.InterfaceC1298404vr
    public final PluginType getPluginType() {
        return this.g;
    }

    @Override // com.bytedance.android.live.broadcastgame.opengame.debug.OpenPlatformBaseDebugger, X.InterfaceC1465150o7a
    public final void releaseDebug() {
        super.releaseDebug();
        Disposable disposable = this.c;
        if (disposable != null) {
            disposable.dispose();
        }
        this.c = null;
        this.a.LIZIZ();
        IMessageManager iMessageManager = this.b;
        if (iMessageManager != null) {
            iMessageManager.removeMessageListener(this);
        }
        this.b = null;
        C1465310o7q.LJI("执行完 releaseDebug()", "OP_MP_DEBUGGER");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:12:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0166  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x016e  */
    /* JADX WARN: Removed duplicated region for block: B:58:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r0v5, types: [com.bytedance.android.live.broadcastgame.opengame.debug.OpenPlatformMiniAppDebugger] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJII() {
        /*
            Method dump skipped, instructions count: 524
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.broadcastgame.opengame.debug.OpenPlatformMiniAppDebugger.LJII():void");
    }

    @Override // com.bytedance.android.live.broadcastgame.opengame.debug.OpenPlatformBaseDebugger
    public final void setPluginType(PluginType pluginType) {
        Intrinsics.checkNotNullParameter(pluginType, "<set-?>");
        this.g = pluginType;
    }

    public final void LJI(Context context) {
        LiveDialog.Builder builder = new LiveDialog.Builder(context, 4);
        C297850BfA c297850BfA = builder.LIZ;
        c297850BfA.LIZJ = "提示";
        c297850BfA.LIZLLL = "无法唤起调试工具, 请尝试重新开播";
        builder.LIZJ(0, "确定", new DialogInterface.OnClickListener() { // from class: X.0o7k
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                dialogInterface.dismiss();
            }
        });
        builder.LJII();
    }

    @Override // com.bytedance.android.live.broadcastgame.opengame.debug.OpenPlatformBaseDebugger
    public final boolean onScanFail(int i) {
        ToastUtil.centerToast(C1621630sBy.LJJIII(R.string.__res_0x7f11a83d));
        StringBuilder sb = StringBuilderCache.get();
        sb.append("扫码错误，errorType = ");
        sb.append(i);
        C1465310o7q.LJIIIIZZ("OP_MP_DEBUGGER", "", new Throwable(StringBuilderCache.release(sb)));
        return true;
    }

    public static final class Companion {
        public static boolean LIZIZ(String schema) {
            String queryParameter;
            String queryParameter2;
            String queryParameter3;
            Intrinsics.checkNotNullParameter(schema, "schema");
            if (schema.length() == 0) {
                return false;
            }
            Uri uri = Uri.parse(schema);
            if (Intrinsics.areEqual(uri.getHost(), "microapp") && (queryParameter = uri.getQueryParameter("inspect")) != null && queryParameter.length() != 0 && (queryParameter2 = uri.getQueryParameter("ide_inspect_version")) != null && queryParameter2.length() != 0 && (queryParameter3 = uri.getQueryParameter("ide_config")) != null && queryParameter3.length() != 0) {
                return true;
            }
            return false;
        }

        public static void LIZ(final String shortLinkStr, final InterfaceC1465380o7x callback) {
            Intrinsics.checkNotNullParameter(shortLinkStr, "shortLinkStr");
            Intrinsics.checkNotNullParameter(callback, "callback");
            ThreadPoolHelper.getDefaultExecutor().execute(new Runnable() { // from class: com.bytedance.android.live.broadcastgame.opengame.debug.OpenPlatformMiniAppDebugger$Companion$getDeepLink$1
                public CallbackRunnable _d_p;

                /* JADX WARN: Type inference failed for: r1v4, types: [T, java.lang.Object, java.lang.String] */
                @Override // java.lang.Runnable
                public final void run() {
                    Ref.ObjectRef objectRef = new Ref.ObjectRef();
                    objectRef.element = "";
                    try {
                        URLConnection uRLConnectionCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_openConnection = GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_openConnection(new URL(shortLinkStr));
                        Intrinsics.checkNotNull(uRLConnectionCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_openConnection, "null cannot be cast to non-null type java.net.HttpURLConnection");
                        HttpURLConnection httpURLConnection = (HttpURLConnection) uRLConnectionCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_openConnection;
                        httpURLConnection.setInstanceFollowRedirects(false);
                        ?? headerField = httpURLConnection.getHeaderField("Location");
                        Intrinsics.checkNotNullExpressionValue(headerField, "getHeaderField(...)");
                        objectRef.element = headerField;
                        httpURLConnection.disconnect();
                        UtilityKotlinExtentionsKt.LJIIZILJ(0L, false, false, new ALambdaS555S0200000_30(callback, (InterfaceC1465380o7x) objectRef, (Ref.ObjectRef<String>) 30));
                    } catch (MalformedURLException e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.l.bro2.ope.deb.OpenPlatformMiniAppDebugger$Companion$getDeepLink$1", "ru", "java/net/MalformedURLException", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        C1465310o7q.LJIIIIZZ("OP_MP_DEBUGGER", "", e);
                        UtilityKotlinExtentionsKt.LJIIZILJ(0L, false, false, new ALambdaS555S0200000_30(callback, e, 31));
                    } catch (IOException e2) {
                        CatcherTrace.reportThrowable(e2, "c.b.a.l.bro2.ope.deb.OpenPlatformMiniAppDebugger$Companion$getDeepLink$1", "ru", "java/io/IOException", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                        C1465310o7q.LJIIIIZZ("OP_MP_DEBUGGER", "", e2);
                        UtilityKotlinExtentionsKt.LJIIZILJ(0L, false, false, new ALambdaS555S0200000_30(callback, e2, 32));
                    } catch (Exception e3) {
                        CatcherTrace.reportThrowable(e3, "c.b.a.l.bro2.ope.deb.OpenPlatformMiniAppDebugger$Companion$getDeepLink$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e3);
                        C1465310o7q.LJIIIIZZ("OP_MP_DEBUGGER", "", e3);
                        UtilityKotlinExtentionsKt.LJIIZILJ(0L, false, false, new ALambdaS555S0200000_30(callback, e3, 33));
                    }
                }
            });
        }
    }

    public final int LIZLLL(String str) {
        boolean z;
        if (str.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            return 101;
        }
        PluginType pluginType = this.g;
        PluginType.Companion.getClass();
        if (pluginType != C1431240nEt.LIZ(str)) {
            return 101;
        }
        Uri uri = Uri.parse(str);
        String queryParameter = uri.getQueryParameter(Constants.APP_ID);
        String str2 = "";
        if (!Intrinsics.areEqual(getAppId(), "") && Intrinsics.areEqual(queryParameter, getAppId())) {
            this.e = str;
            String queryParameter2 = uri.getQueryParameter("url");
            if (queryParameter2 != null) {
                str2 = queryParameter2;
            }
            this.f = str2;
            return 1;
        }
        return 102;
    }

    public final void LJ(int i) {
        String strLJJIII;
        boolean z = true;
        if (i != 1) {
            if (i != 102) {
                Context context = getContextWeakRef().get();
                if (context != null) {
                    Toast toastMakeText = Toast.makeText(context, C1621630sBy.LJJIII(R.string.__res_0x7f11a83d), 0);
                    toastMakeText.setGravity(17, 0, 0);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(toastMakeText);
                }
                strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11a83c);
            } else {
                Context context2 = getContextWeakRef().get();
                if (context2 != null) {
                    Toast toastMakeText2 = Toast.makeText(context2, C1621630sBy.LJJIII(R.string.__res_0x7f11a83c), 0);
                    toastMakeText2.setGravity(17, 0, 0);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(toastMakeText2);
                }
                strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11a83d);
            }
        } else {
            LJII();
            strLJJIII = "可以调试";
        }
        if (i != 1) {
            z = false;
        }
        Intrinsics.checkNotNull(strLJJIII);
        C1465310o7q.LIZIZ(strLJJIII, z);
    }

    @Override // com.bytedance.android.live.broadcastgame.opengame.debug.OpenPlatformBaseDebugger
    public final boolean onScanSuccess(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("扫码结果 : ");
        sb.append(str);
        C1465310o7q.LJI(StringBuilderCache.release(sb), "OP_MP_DEBUGGER");
        if (str != null && str.length() != 0) {
            PluginType.Companion.getClass();
            if (C1431240nEt.LIZ(str) == PluginType.MINI_APP) {
                LJ(LIZLLL(str));
                return false;
            }
            Companion.LIZ(str, new InterfaceC1465380o7x() { // from class: X.0o7f
                @Override // X.InterfaceC1465380o7x
                public final void onError(Throwable throwable) {
                    Intrinsics.checkNotNullParameter(throwable, "throwable");
                    Context context = this.LIZ.getContextWeakRef().get();
                    if (context != null) {
                        Toast toastMakeText = Toast.makeText(context, C1621630sBy.LJJIII(R.string.__res_0x7f11a83d), 0);
                        toastMakeText.setGravity(17, 0, 0);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(toastMakeText);
                    }
                }

                /* JADX WARN: Removed duplicated region for block: B:36:0x010e  */
                /* JADX WARN: Removed duplicated region for block: B:38:0x0114  */
                @Override // X.InterfaceC1465380o7x
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void onSuccess(java.lang.String r9) {
                    /*
                        r8 = this;
                        java.lang.String r0 = "httpsLink"
                        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
                        java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                        java.lang.String r0 = "访问短链，重定向后的 url : "
                        r1.append(r0)
                        r1.append(r9)
                        java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                        java.lang.String r5 = "OP_MP_DEBUGGER"
                        X.C1465310o7q.LJI(r0, r5)
                        com.bytedance.android.live.broadcastgame.opengame.debug.OpenPlatformMiniAppDebugger r0 = r8.LIZ
                        r0.getClass()
                        int r0 = r9.length()
                        r7 = 1
                        if (r0 != 0) goto L117
                        r0 = 1
                    L27:
                        java.lang.String r4 = "open_type"
                        java.lang.String r3 = "enter_from"
                        java.lang.String r2 = "timor_schema"
                        if (r0 != 0) goto L114
                        android.net.Uri r0 = android.net.Uri.parse(r9)
                        java.lang.String r6 = r0.getEncodedQuery()
                        if (r6 == 0) goto L114
                        int r0 = r6.length()
                        if (r0 == 0) goto L114
                        android.net.Uri r1 = android.net.Uri.parse(r9)
                        java.lang.String r0 = "tech_type"
                        java.lang.String r0 = r1.getQueryParameter(r0)
                        if (r0 == 0) goto L111
                        int r0 = java.lang.Integer.parseInt(r0)
                        java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
                    L53:
                        X.0nEt r1 = com.bytedance.android.live.broadcastgame.api.openplatform.PluginType.Companion
                        if (r0 == 0) goto L114
                        int r0 = r0.intValue()
                        java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
                        r1.getClass()
                        com.bytedance.android.live.broadcastgame.api.openplatform.PluginType r0 = X.C1431240nEt.LIZIZ(r0)
                        if (r0 == 0) goto L114
                        int[] r1 = X.C1431220nEr.LIZ
                        int r0 = r0.ordinal()
                        r0 = r1[r0]
                        if (r0 != r7) goto L114
                        java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                        java.lang.String r0 = "snssdk1128://microapp?"
                        r1.append(r0)
                        r1.append(r6)
                        java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                        java.lang.String r0 = "snssdk1128://live_open_platform?"
                        android.net.Uri r0 = android.net.Uri.parse(r0)
                        android.net.Uri$Builder r0 = r0.buildUpon()
                        android.net.Uri$Builder r1 = r0.appendQueryParameter(r2, r1)
                        java.lang.String r0 = "IDE"
                        android.net.Uri$Builder r1 = r1.appendQueryParameter(r3, r0)
                        java.lang.String r0 = "developer_debug"
                        android.net.Uri$Builder r0 = r1.appendQueryParameter(r4, r0)
                        android.net.Uri r0 = r0.build()
                        java.lang.String r6 = r0.toString()
                        java.lang.String r0 = "toString(...)"
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r6, r0)
                    La9:
                        java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                        java.lang.String r0 = "url 适配为长链后 : "
                        r1.append(r0)
                        r1.append(r6)
                        java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                        X.C1465310o7q.LJI(r0, r5)
                        com.bytedance.android.live.broadcastgame.opengame.debug.OpenPlatformMiniAppDebugger r7 = r8.LIZ
                        r7.getClass()
                        int r0 = r6.length()
                        if (r0 == 0) goto L10e
                        android.net.Uri r0 = android.net.Uri.parse(r6)
                        java.lang.String r6 = r0.getQueryParameter(r2)
                        java.lang.String r2 = r0.getQueryParameter(r4)
                        java.lang.String r1 = r0.getQueryParameter(r3)
                        if (r6 == 0) goto L10e
                        int r0 = r6.length()
                        if (r0 == 0) goto L10e
                        if (r2 == 0) goto L10e
                        int r0 = r2.length()
                        if (r0 == 0) goto L10e
                        if (r1 == 0) goto L10e
                        int r0 = r1.length()
                        if (r0 == 0) goto L10e
                        int r0 = r7.LIZLLL(r6)
                    Lf3:
                        r7.LJ(r0)
                        java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                        java.lang.String r0 = "完成扫码校验，schema = "
                        r1.append(r0)
                        com.bytedance.android.live.broadcastgame.opengame.debug.OpenPlatformMiniAppDebugger r0 = r8.LIZ
                        java.lang.String r0 = r0.e
                        r1.append(r0)
                        java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                        X.C1465310o7q.LJI(r0, r5)
                        return
                    L10e:
                        r0 = 101(0x65, float:1.42E-43)
                        goto Lf3
                    L111:
                        r0 = 0
                        goto L53
                    L114:
                        java.lang.String r6 = ""
                        goto La9
                    L117:
                        r0 = 0
                        goto L27
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C1465200o7f.onSuccess(java.lang.String):void");
                }
            });
            return false;
        }
        ToastUtil.centerToast(C1621630sBy.LJJIII(R.string.__res_0x7f11a83d));
        return false;
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
    public final void onMessage(IMessage iMessage) {
        InterfaceC1162204Zt<Room> room;
        Room value;
        if (iMessage != null && (iMessage instanceof C2525409oH)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("收到调试 IM：\n");
            sb.append(iMessage);
            C1465310o7q.LJI(StringBuilderCache.release(sb), "OP_MP_DEBUGGER");
            this.d = true;
            Disposable disposable = this.c;
            if (disposable != null) {
                disposable.dispose();
            }
            long id = 0;
            RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
            if (roomContextLIZLLL != null && (room = roomContextLIZLLL.getRoom()) != null && (value = room.getValue()) != null) {
                id = value.getId();
            }
            C2525409oH c2525409oH = (C2525409oH) iMessage;
            setGameId(c2525409oH.a);
            String appId = getAppId();
            int i = c2525409oH.b;
            String sign = c2525409oH.d;
            Intrinsics.checkNotNullExpressionValue(sign, "sign");
            Long appKind = c2525409oH.e;
            Intrinsics.checkNotNullExpressionValue(appKind, "appKind");
            if (LJIIIIZZ(i, appId, id, sign, appKind.longValue())) {
                Long l = c2525409oH.e;
                if (l != null && l.longValue() == 8) {
                    setPluginType(PluginType.MINI_APP);
                }
                LJFF(null, true);
                createDebugFloatBall();
                LJII();
                return;
            }
            UtilityKotlinExtentionsKt.LJIIZILJ(0L, false, false, AFLambdaS320S0000000_22.get$arr$(319));
            LJFF(new Throwable("OpenPlatformMiniAppDebugger 初始化失败。原因：IM 消息校验失败"), false);
        }
    }

    public final void LJFF(Throwable th, boolean z) {
        if (z) {
            InterfaceC1465240o7j initCallback = getInitCallback();
            if (initCallback != null) {
                initCallback.onInitSuccess();
            }
        } else {
            InterfaceC1465240o7j initCallback2 = getInitCallback();
            if (initCallback2 != null) {
                if (th == null) {
                    th = new Throwable("OpenPlatformMiniAppDebugger 初始化失败。原因：未知错误");
                }
                initCallback2.LIZ(th);
            }
        }
        setInitCallback(null);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0051  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJIIIIZZ(int r9, java.lang.String r10, long r11, java.lang.String r13, long r14) {
        /*
            r8 = this;
            r1 = 8
            int r0 = (r14 > r1 ? 1 : (r14 == r1 ? 0 : -1))
            r5 = 1
            r6 = 0
            if (r0 != 0) goto L55
            com.bytedance.android.live.broadcastgame.api.openplatform.PluginType r1 = r8.g
            com.bytedance.android.live.broadcastgame.api.openplatform.PluginType r0 = com.bytedance.android.live.broadcastgame.api.openplatform.PluginType.MINI_APP
            if (r1 != r0) goto L55
            r7 = 1
        Lf:
            java.lang.StringBuilder r2 = com.bytedance.memoryx.StringBuilderCache.get()
            r2.append(r11)
            r2.append(r10)
            r2.append(r9)
            java.lang.String r0 = "MWVlMTExZmVjZmZjMTJkMTcxOWE5NzBkZDE3N2UxZGE="
            byte[] r1 = android.util.Base64.decode(r0, r6)
            java.lang.String r4 = "decode(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r4)
            java.lang.String r0 = new java.lang.String
            java.nio.charset.Charset r3 = kotlin.text.Charsets.UTF_8
            r0.<init>(r1, r3)
            r2.append(r0)
            java.lang.String r2 = com.bytedance.memoryx.StringBuilderCache.release(r2)
            if (r7 == 0) goto L51
            java.lang.String r0 = "TUlJQklqQU5CZ2txaGtpRzl3MEJBUUVGQUFPQ0FROEFNSUlCQ2dLQ0FRRUFzY1BaL08vek00MjV3N1BLYXU5cHYzVUtZL0I2VmtzaHhjMlpodW02Vm12Q082dTVHeXl2R0dWUHlsWWF6Wi9lNFQ2a1orOVBEc0V6UHZUbzVRb0ZDaTdkZTZlcktEa0o5VW4wY3NwbWFKKzlnT0JiaHZodEw4d2xYREVVUDBlMzRpdmJXMWw3NGNFelJjT1hNTUJIYVNWNlZWZEJteVZhemdVYzFtZmFKK09rT3BLRFdveDFwOXUvU3BlVXJEQ2pzZXJvajJ1aldwYjArYW92bnd4M2VOSVR5ZnJuN2NkNFlSYnFTMXkwalk3U3BhMTVJaFVWTkdlU1VabGFkbkZmbUZZaXRhb2JEdGttQ2h4UWo1OG5BZ1ZrTnBwZHF1VXBza1g5Zk1tNURINUI4QUppSzJTaGhQNUJQa2FjYUVERllHdkNhdzBQMWVsdkNjbmZnbHlDSHdJREFRQUI="
            byte[] r1 = android.util.Base64.decode(r0, r6)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r4)
            java.lang.String r0 = new java.lang.String
            r0.<init>(r1, r3)
            boolean r0 = X.C0HPR.LIZ(r2, r0, r13)
            if (r0 == 0) goto L51
            java.lang.String r0 = "可以展示调试悬浮球"
        L4d:
            X.C1465310o7q.LIZ(r0, r5)
            return r5
        L51:
            r5 = 0
            java.lang.String r0 = "无法展示调试悬浮求，签名校验失败，"
            goto L4d
        L55:
            r7 = 0
            goto Lf
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.broadcastgame.opengame.debug.OpenPlatformMiniAppDebugger.LJIIIIZZ(int, java.lang.String, long, java.lang.String, long):boolean");
    }

    @Override // com.bytedance.android.live.broadcastgame.opengame.debug.OpenPlatformBaseDebugger, X.InterfaceC1465150o7a
    public final void initDebug(Context context, DataCenter dataCenter, ViewGroup containerView, InterfaceC1464760o6x gameManager, Map<String, ? extends Object> extraParams, InterfaceC1465240o7j callback) throws NumberFormatException {
        InterfaceC1162204Zt<Room> room;
        Room value;
        long j;
        Map<String, String> map;
        String str;
        Map<String, String> map2;
        String str2;
        Map<String, String> map3;
        String str3;
        Map<String, String> map4;
        String str4;
        Map<String, String> map5;
        String str5;
        String str6;
        InterfaceC1702406ep<IMessageManager> interfaceC1702406epLJIIL;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        Intrinsics.checkNotNullParameter(containerView, "containerView");
        Intrinsics.checkNotNullParameter(gameManager, "gameManager");
        Intrinsics.checkNotNullParameter(extraParams, "extraParams");
        Intrinsics.checkNotNullParameter(callback, "callback");
        super.initDebug(context, dataCenter, containerView, gameManager, extraParams, callback);
        C1465310o7q.LJI("执行 initDebug()", "OP_MP_DEBUGGER");
        Object obj = dataCenter.get("data_is_anchor", (String) Boolean.FALSE);
        Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
        long j2 = 0;
        String str7 = "";
        IMessageManager value2 = null;
        if (((Boolean) obj).booleanValue()) {
            RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
            if (roomContextLIZLLL != null && (interfaceC1702406epLJIIL = roomContextLIZLLL.LJIIL()) != null) {
                value2 = interfaceC1702406epLJIIL.getValue();
            }
            this.b = value2;
            if (value2 != null) {
                value2.addMessageListener(MessageType.INTERACT_OPEN_DEVELOP_MESSAGE.getIntType(), this);
                Object obj2 = extraParams.get("source_params");
                if (!(obj2 instanceof String) || (str6 = (String) obj2) == null) {
                    str6 = "";
                }
                try {
                    JSONObject jSONObject = new JSONObject(str6);
                    String string = JSONObjectProtectorUtils.getString(jSONObject, "timor_schema");
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    this.e = string;
                    String string2 = JSONObjectProtectorUtils.getString(jSONObject, "open_type");
                    Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                    String string3 = JSONObjectProtectorUtils.getString(jSONObject, "enter_from");
                    Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                    if (this.e.length() != 0 && string2.length() != 0 && string3.length() != 0) {
                        Uri uri = Uri.parse(this.e);
                        String queryParameter = uri.getQueryParameter(Constants.APP_ID);
                        if (queryParameter == null) {
                            queryParameter = "";
                        }
                        setAppId(queryParameter);
                        String queryParameter2 = uri.getQueryParameter("url");
                        if (queryParameter2 != null) {
                            str7 = queryParameter2;
                        }
                        this.f = str7;
                        Disposable disposable = this.c;
                        if (disposable != null) {
                            disposable.dispose();
                        }
                        Observable<Long> observableTimer = Observable.timer(1L, TimeUnit.MINUTES);
                        C1637570sbg c1637570sbg = RxUtil.LIZ;
                        Disposable disposableSubscribe = observableTimer.compose(new C945080aal()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 538), 242), new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 539), 242));
                        this.c = disposableSubscribe;
                        if (disposableSubscribe != null) {
                            this.a.LIZ(disposableSubscribe);
                            return;
                        }
                        return;
                    }
                    ToastUtil.centerToast(C1621630sBy.LJJIII(R.string.__res_0x7f11a83c));
                    LJFF(new Throwable("OpenPlatformMiniAppDebugger 初始化失败。原因：调试所需参数为空"), false);
                    return;
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.l.bro2.ope.deb.ope34", "chfas1stlivi", "org/json/JSONException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    ToastUtil.centerToast(C1621630sBy.LJJIII(R.string.__res_0x7f11a83c));
                    LJFF(e, false);
                    return;
                }
            }
            LJI(context);
            LJFF(new Throwable("OpenPlatformMiniAppDebugger 初始化失败。原因：messageManager 为空"), false);
            return;
        }
        RoomContext roomContextLIZLLL2 = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
        if (roomContextLIZLLL2 != null && (room = roomContextLIZLLL2.getRoom()) != null && (value = room.getValue()) != null) {
            C0AGM c0agm = value.interactOpenExtra;
            if (c0agm != null && (map5 = c0agm.LIZ) != null && (str5 = map5.get(Constants.APP_ID)) != null) {
                str7 = str5;
            }
            setAppId(str7);
            C0AGM c0agm2 = value.interactOpenExtra;
            if (c0agm2 != null && (map4 = c0agm2.LIZ) != null && (str4 = map4.get("debug_game_id")) != null) {
                j2 = Long.parseLong(str4);
            }
            setGameId(j2);
            C0AGM c0agm3 = value.interactOpenExtra;
            if (c0agm3 != null && (map3 = c0agm3.LIZ) != null && (str3 = map3.get("app_kind")) != null) {
                j = Long.parseLong(str3);
            } else {
                j = -1;
            }
            long id = value.getId();
            String appId = getAppId();
            C0AGM c0agm4 = value.interactOpenExtra;
            if (c0agm4 != null && (map = c0agm4.LIZ) != null && (str = map.get("develop")) != null) {
                int i = Integer.parseInt(str);
                C0AGM c0agm5 = value.interactOpenExtra;
                if (c0agm5 != null && (map2 = c0agm5.LIZ) != null && (str2 = map2.get("sign")) != null) {
                    if (LJIIIIZZ(i, appId, id, str2, j)) {
                        if (j == 8) {
                            setPluginType(PluginType.MINI_APP);
                        }
                        LJFF(null, true);
                    } else {
                        LJFF(new Throwable("OpenPlatformMiniAppDebugger 初始化失败。原因：观众端 room extra消息校验失败"), false);
                    }
                }
            }
        }
        LJFF(new Throwable("OpenPlatformMiniAppDebugger 初始化失败。原因：小程序观众端不需要 debugger"), false);
    }
}
