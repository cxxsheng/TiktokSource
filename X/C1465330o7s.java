package X;

import X.C268930AZc;
import X.InterfaceC1469920oFH;
import Y.AConsumerS117S0100000_30;
import android.content.Context;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.openplatform.api.constant.LaunchParamConstant$Scene;
import com.bytedance.android.live.openplatform.api.utils.SchemaInfo;
import com.bytedance.android.live.openplatform.impl.base.context.OpenPlatformContext;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.live.sdk.message.data.IMessage;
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

/* renamed from: X.0o7s, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1465330o7s extends AbstractC1525340pgf implements C056L {
    public Disposable c;
    public boolean d;
    public C1294704vG e;

    public final void LJIIJJI() {
        C268930AZc.LIZ("MiniAppAnchorDebugContextService", "执行 startDebug()");
        AbstractC1469590oEk.openMiniApp$default((AbstractC1469590oEk) getOpenPlatformContext().LIZIZ(AbstractC1469590oEk.class), this.a, new C1469600oEl(LaunchParamConstant$Scene.LIZ, "scan", "anchor", null, null, null, null, null, null, false, false, null, 16376), null, 4, null);
    }

    @Override // X.AbstractC1465370o7w
    public final void onDestroy() {
        super.onDestroy();
        Disposable disposable = this.c;
        if (disposable != null) {
            disposable.dispose();
        }
        this.c = null;
        C1294704vG c1294704vG = this.e;
        if (c1294704vG != null) {
            OpenPlatformContext openPlatformContext = getOpenPlatformContext();
            Intrinsics.checkNotNull(openPlatformContext, "null cannot be cast to non-null type com.bytedance.android.live.openplatform.impl.miniappanchor.context.AnchorMiniAppContext");
            ViewGroup viewGroup = ((AbstractC1468920oDf) openPlatformContext).f3383m;
            if (viewGroup != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, c1294704vG);
            }
            UtilityKotlinExtentionsKt.LJIJI(c1294704vG);
        }
        this.e = null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1465330o7s(OpenPlatformContext openPlatformContext) {
        super(openPlatformContext);
        Intrinsics.checkNotNullParameter(openPlatformContext, "openPlatformContext");
    }

    @Override // X.C056L
    public final boolean LIZ(int i) {
        ToastUtil.centerToast(C1621630sBy.LJJIII(R.string.__res_0x7f11a83d));
        StringBuilder sb = StringBuilderCache.get();
        sb.append("扫码错误，errorType = ");
        sb.append(i);
        C268930AZc.LIZIZ("MiniAppAnchorDebugContextService", "", new Throwable(StringBuilderCache.release(sb)));
        return true;
    }

    public final int LJIIIIZZ(String str) {
        String strLIZ;
        if (str.length() == 0) {
            return 101;
        }
        JSONObject jSONObject = SchemaInfo.LJIILL;
        SchemaInfo schemaInfoLIZ = C1469740oEz.LIZ(str);
        if (schemaInfoLIZ != null) {
            strLIZ = schemaInfoLIZ.LIZ();
        } else {
            strLIZ = null;
        }
        if (!Intrinsics.areEqual(this.b, "") && Intrinsics.areEqual(strLIZ, this.b)) {
            this.a = str;
            SchemaInfo schemaInfoLIZ2 = C1469740oEz.LIZ(str);
            if (schemaInfoLIZ2 != null) {
                schemaInfoLIZ2.LIZJ("url");
            }
            return 1;
        }
        return 102;
    }

    public final void LJIIIZ(int i) {
        if (i != 1) {
            if (i != 102) {
                ToastUtil.centerToast(C1621630sBy.LJJIII(R.string.__res_0x7f11a83d));
                return;
            } else {
                ToastUtil.centerToast(C1621630sBy.LJJIII(R.string.__res_0x7f11a83c));
                return;
            }
        }
        LJIIJJI();
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [X.0o7n] */
    @Override // X.C056L
    public final boolean LIZIZ(final String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("扫码结果 : ");
        sb.append(str);
        C268930AZc.LIZ("MiniAppAnchorDebugContextService", StringBuilderCache.release(sb));
        if (str != null && str.length() != 0) {
            if (C1469650oEq.LIZLLL(str)) {
                LJIIIZ(LJIIIIZZ(str));
                return false;
            }
            final ?? r2 = new InterfaceC1469920oFH() { // from class: X.0o7n
                @Override // X.InterfaceC1469920oFH
                public final void onError(Throwable throwable) {
                    Intrinsics.checkNotNullParameter(throwable, "throwable");
                    ToastUtil.centerToast(C1621630sBy.LJJIII(R.string.__res_0x7f11a83d));
                }

                /* JADX WARN: Removed duplicated region for block: B:33:0x0128  */
                @Override // X.InterfaceC1469920oFH
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void onSuccess(java.lang.String r9) {
                    /*
                        Method dump skipped, instructions count: 305
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C1465280o7n.onSuccess(java.lang.String):void");
                }
            };
            ThreadPoolHelper.getDefaultExecutor().execute(new Runnable() { // from class: com.bytedance.android.live.openplatform.impl.miniappanchor.debug.MiniAppAnchorDebugContextService$getDeepLink$1
                public CallbackRunnable _d_p;

                /* JADX WARN: Type inference failed for: r1v4, types: [T, java.lang.Object, java.lang.String] */
                @Override // java.lang.Runnable
                public final void run() {
                    Ref.ObjectRef objectRef = new Ref.ObjectRef();
                    objectRef.element = "";
                    try {
                        URLConnection uRLConnectionCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_openConnection = GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_openConnection(new URL(str));
                        Intrinsics.checkNotNull(uRLConnectionCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_openConnection, "null cannot be cast to non-null type java.net.HttpURLConnection");
                        HttpURLConnection httpURLConnection = (HttpURLConnection) uRLConnectionCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_openConnection;
                        httpURLConnection.setInstanceFollowRedirects(false);
                        ?? headerField = httpURLConnection.getHeaderField("Location");
                        Intrinsics.checkNotNullExpressionValue(headerField, "getHeaderField(...)");
                        objectRef.element = headerField;
                        httpURLConnection.disconnect();
                        UtilityKotlinExtentionsKt.LJIIZILJ(0L, false, false, new ALambdaS555S0200000_30(r2, (InterfaceC1469920oFH) objectRef, (Ref.ObjectRef<String>) 79));
                    } catch (MalformedURLException e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.l.o.im.min6.deb.MiniAppAnchorDebugContextService$getDeepLink$1", "ru", "java/net/MalformedURLException", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        C268930AZc.LIZIZ("MiniAppAnchorDebugContextService", "", e);
                        UtilityKotlinExtentionsKt.LJIIZILJ(0L, false, false, new ALambdaS555S0200000_30(r2, e, 80));
                    } catch (IOException e2) {
                        CatcherTrace.reportThrowable(e2, "c.b.a.l.o.im.min6.deb.MiniAppAnchorDebugContextService$getDeepLink$1", "ru", "java/io/IOException", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                        C268930AZc.LIZIZ("MiniAppAnchorDebugContextService", "", e2);
                        UtilityKotlinExtentionsKt.LJIIZILJ(0L, false, false, new ALambdaS555S0200000_30(r2, e2, 81));
                    } catch (Exception e3) {
                        CatcherTrace.reportThrowable(e3, "c.b.a.l.o.im.min6.deb.MiniAppAnchorDebugContextService$getDeepLink$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e3);
                        C268930AZc.LIZIZ("MiniAppAnchorDebugContextService", "", e3);
                        UtilityKotlinExtentionsKt.LJIIZILJ(0L, false, false, new ALambdaS555S0200000_30(r2, e3, 82));
                    }
                }
            });
            return false;
        }
        ToastUtil.centerToast(C1621630sBy.LJJIII(R.string.__res_0x7f11a83d));
        return false;
    }

    public final String LJII(String schema) {
        String strLJII;
        Intrinsics.checkNotNullParameter(schema, "schema");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("增加调试参数，原 schema ：");
        sb.append(schema);
        C268930AZc.LIZ("MiniAppAnchorDebugContextService", StringBuilderCache.release(sb));
        JSONObject jSONObject = SchemaInfo.LJIILL;
        SchemaInfo schemaInfoLIZ = C1469740oEz.LIZ(schema);
        if (schemaInfoLIZ == null) {
            return schema;
        }
        C1469690oEu c1469690oEu = new C1469690oEu(schema);
        String strLIZ = schemaInfoLIZ.LIZ();
        if (schemaInfoLIZ.LIZIZ == SchemaInfo.Host.MICROAPP && Intrinsics.areEqual(strLIZ, this.b)) {
            SchemaInfo schemaInfoLIZ2 = C1469740oEz.LIZ(this.a);
            if (schemaInfoLIZ2 == null) {
                return schema;
            }
            SchemaInfo.VersionType versionType = (SchemaInfo.VersionType) schemaInfoLIZ2.LIZLLL.getValue();
            Intrinsics.checkNotNullParameter(versionType, "versionType");
            c1469690oEu.LIZ.put("version_type", versionType.name());
            JSONObject jSONObjectLIZIZ = schemaInfoLIZ2.LJIILJJIL;
            if (jSONObjectLIZIZ == SchemaInfo.LJIILL) {
                jSONObjectLIZIZ = null;
            }
            if (jSONObjectLIZIZ == null) {
                jSONObjectLIZIZ = C1469740oEz.LIZIZ(schemaInfoLIZ2.LIZJ("inspect"));
                schemaInfoLIZ2.LJIILJJIL = jSONObjectLIZIZ;
                if (jSONObjectLIZIZ == null) {
                    return schema;
                }
            }
            c1469690oEu.LIZ.put("inspect", C1469740oEz.LIZJ(jSONObjectLIZIZ));
            String strLIZJ = schemaInfoLIZ2.LIZJ("ide_inspect_version");
            if (strLIZJ == null) {
                return schema;
            }
            c1469690oEu.LJ("ide_inspect_version", strLIZJ);
            String strLIZJ2 = schemaInfoLIZ2.LIZJ("ide_config");
            if (strLIZJ2 == null) {
                return schema;
            }
            c1469690oEu.LJ("ide_config", strLIZJ2);
            SchemaInfo schemaInfoLIZJ = c1469690oEu.LIZJ();
            if (schemaInfoLIZJ != null && (strLJII = schemaInfoLIZJ.LJII()) != null) {
                schema = strLJII;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("增加调试参数，增加参数后的 schema ：");
            sb2.append(schema);
            C268930AZc.LIZ("MiniAppAnchorDebugContextService", StringBuilderCache.release(sb2));
        }
        return schema;
    }

    public final void LJIIJ(Map<String, ? extends Object> extraParams) {
        String str;
        Intrinsics.checkNotNullParameter(extraParams, "extraParams");
        Object obj = extraParams.get("source_params");
        if (obj instanceof String) {
            str = (String) obj;
        } else {
            str = null;
        }
        if (str == null) {
            str = "";
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            String string = JSONObjectProtectorUtils.getString(jSONObject, "timor_schema");
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            this.a = string;
            String string2 = JSONObjectProtectorUtils.getString(jSONObject, "open_type");
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            String string3 = JSONObjectProtectorUtils.getString(jSONObject, "enter_from");
            Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
            if (C1469650oEq.LIZLLL(this.a)) {
                if (this.a.length() != 0 && string2.length() != 0 && string3.length() != 0) {
                    JSONObject jSONObject2 = SchemaInfo.LJIILL;
                    SchemaInfo schemaInfoLIZ = C1469740oEz.LIZ(this.a);
                    if (schemaInfoLIZ != null) {
                        String strLIZ = schemaInfoLIZ.LIZ();
                        Intrinsics.checkNotNullParameter(strLIZ, "<set-?>");
                        this.b = strLIZ;
                        try {
                            if (schemaInfoLIZ.LIZ.getQueryParameter("url") == null) {
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.b.a.l.o.api.ut.SchemaInfo", "gcusfie", "java/lang/Exception", ProfileManager.VERSION);
                        }
                        C1469020oDp c1469020oDp = getOpenPlatformContext().h;
                        if (c1469020oDp != null) {
                            c1469020oDp.LIZ(new AbstractC1469030oDq<C2525409oH>() { // from class: X.0o7o
                                public final MessageType LIZLLL;

                                @Override // X.AbstractC1469030oDq
                                public final MessageType LIZ() {
                                    return this.LIZLLL;
                                }

                                {
                                    super(this.LJ.getOpenPlatformContext());
                                    this.LIZLLL = MessageType.INTERACT_OPEN_DEVELOP_MESSAGE;
                                }

                                @Override // X.AbstractC1469030oDq
                                public final void LIZIZ(IMessage iMessage) {
                                    C2525409oH message = (C2525409oH) iMessage;
                                    Intrinsics.checkNotNullParameter(message, "message");
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append("收到调试 IM：\n");
                                    sb.append(message);
                                    C268930AZc.LIZ("MiniAppAnchorDebugContextService", StringBuilderCache.release(sb));
                                    C1465330o7s c1465330o7s = this.LJ;
                                    c1465330o7s.d = true;
                                    Disposable disposable = c1465330o7s.c;
                                    if (disposable != null) {
                                        disposable.dispose();
                                    }
                                    this.LJ.getClass();
                                    C1465330o7s c1465330o7s2 = this.LJ;
                                    long j = this.LIZIZ.f;
                                    String str2 = c1465330o7s2.b;
                                    int i = message.b;
                                    String sign = message.d;
                                    Intrinsics.checkNotNullExpressionValue(sign, "sign");
                                    Long appKind = message.e;
                                    Intrinsics.checkNotNullExpressionValue(appKind, "appKind");
                                    if (c1465330o7s2.LJI(i, str2, j, sign, appKind.longValue())) {
                                        C1465330o7s c1465330o7s3 = this.LJ;
                                        c1465330o7s3.getClass();
                                        Context context = c1465330o7s3.getOpenPlatformContext().b;
                                        OpenPlatformContext openPlatformContext = c1465330o7s3.getOpenPlatformContext();
                                        Intrinsics.checkNotNull(openPlatformContext, "null cannot be cast to non-null type com.bytedance.android.live.openplatform.impl.miniappanchor.context.AnchorMiniAppContext");
                                        ViewGroup viewGroup = ((AbstractC1468920oDf) openPlatformContext).f3383m;
                                        if (viewGroup != null) {
                                            Intrinsics.checkNotNullParameter(context, "context");
                                            C1294704vG c1294704vG = new C1294704vG(context, viewGroup, c1465330o7s3);
                                            UtilityKotlinExtentionsKt.LJIL(c1294704vG);
                                            c1465330o7s3.e = c1294704vG;
                                            C268930AZc.LIZ("MiniAppAnchorDebugContextService", "执行 createDebugFloatBall()，显示调试悬浮球");
                                        }
                                        this.LJ.LJIIJJI();
                                        return;
                                    }
                                    UtilityKotlinExtentionsKt.LJIIZILJ(0L, false, false, AFLambdaS320S0000000_22.get$arr$(385));
                                }
                            });
                        }
                        Disposable disposable = this.c;
                        if (disposable != null) {
                            disposable.dispose();
                        }
                        Observable<Long> observableTimer = Observable.timer(1L, TimeUnit.MINUTES);
                        C1637570sbg c1637570sbg = RxUtil.LIZ;
                        Disposable disposableSubscribe = observableTimer.compose(new C945080aal()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 870), 387), new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 871), 387));
                        this.c = disposableSubscribe;
                        if (disposableSubscribe != null) {
                            autoDispose(disposableSubscribe);
                            return;
                        }
                        return;
                    }
                    return;
                }
                ToastUtil.centerToast(C1621630sBy.LJJIII(R.string.__res_0x7f11a83c));
            }
        } catch (JSONException e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.l.o.im.min6.deb.min101", "chfas1stlivi", "org/json/JSONException", ProfileManager.VERSION);
        }
    }
}
