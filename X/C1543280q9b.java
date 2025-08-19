package X;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Base64;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import com.GlobalProxyLancet;
import com.bytedance.android.ad.rifle.perf.MonitorResourceType;
import com.bytedance.android.ad.rifle.perf.RifleAdPerfMonitor;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.DigestUtils;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.ies.android.base.runtime.depend.IHostContextDepend;
import com.bytedance.ies.android.base.runtime.depend.IPointDepend;
import com.bytedance.ies.android.base.runtime.depend.PointModel;
import com.bytedance.ies.android.base.runtime.thread.ThreadUtils;
import com.bytedance.ies.android.rifle.initializer.bridge.EventType;
import com.bytedance.ies.android.rifle.initializer.depend.business.IWebScrollListener;
import com.bytedance.ies.android.rifle.initializer.web.RiflePassBackWebInfoHandler;
import com.bytedance.ies.android.rifle.loader.RifleLoaderBuilder;
import com.bytedance.ies.android.rifle.settings.RifleAdSettingManager;
import com.bytedance.ies.android.rifle.settings.RifleSettingManager;
import com.bytedance.ies.android.rifle.views.ad.RifleGradualChangeLinearLayout;
import com.bytedance.ies.android.rifle.views.ad.RifleOpenURLHintLayout;
import com.bytedance.ies.bullet.core.container.IBulletContainer;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.kit.web.SSWebView;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.bytedance.ies.bullet.service.base.utils.KitType;
import com.bytedance.ies.bullet.service.schema.ISchemaModel;
import com.bytedance.ies.bullet.service.schema.SchemaModelUnion;
import com.bytedance.ies.bullet.service.schema.model.BDXContainerModel;
import com.bytedance.ies.bullet.service.schema.model.BDXPageModel;
import com.bytedance.ies.bullet.service.sdk.param.BooleanParam;
import com.bytedance.ies.bullet.service.sdk.param.StringParam;
import com.bytedance.ies.bullet.service.sdk.param.UIColorParam;
import com.bytedance.ies.bullet.ui.common.BulletContainerView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.net.URLDecoder;
import java.nio.charset.Charset;
import java.util.Date;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;
import kotlin.text.Charsets;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0q9b, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1543280q9b extends C1543260q9Z {
    public static final String u1 = C1543280q9b.class.getSimpleName();
    public static final ConcurrentHashMap<String, C1543280q9b> v1 = new ConcurrentHashMap<>();
    public RifleAdPerfMonitor H0;
    public C0W9Z L0;
    public boolean P0;
    public RifleOpenURLHintLayout V;
    public boolean V0;
    public FrameLayout W;

    /* renamed from: X, reason: collision with root package name */
    public C1548480qHz f3417X;

    /* renamed from: Y, reason: collision with root package name */
    public C1548500qI1 f3418Y;
    public boolean Z;
    public int b1;
    public final C1515560pQt g1;
    public RifleGradualChangeLinearLayout p1;

    @Override // X.C1543260q9Z
    public final int LJIIIIZZ() {
        return R.layout.__res_0x7f0d2ce2;
    }

    @Override // X.C1543260q9Z
    public final void LJIIZILJ() {
    }

    @Override // X.C1543260q9Z
    public final void LJIILLIIL() {
        C0W9Z c0w9z = this.L0;
        if (c0w9z != null) {
            c0w9z.LIZ();
        }
    }

    @Override // X.C1543260q9Z
    public final void LIZLLL() {
        super.LIZLLL();
        RifleGradualChangeLinearLayout rifleGradualChangeLinearLayout = this.p1;
        if (rifleGradualChangeLinearLayout != null) {
            rifleGradualChangeLinearLayout.setGradualChangeMode(false);
        }
    }

    @Override // X.C1543260q9Z
    public final void LJFF() {
        RifleGradualChangeLinearLayout rifleGradualChangeLinearLayout = this.p1;
        if (rifleGradualChangeLinearLayout != null) {
            rifleGradualChangeLinearLayout.setGradualChangeMode(false);
        }
        super.LJFF();
    }

    @Override // X.C1543260q9Z
    public final void LJ() {
        super.LJ();
        AppCompatTextView appCompatTextView = this.e;
        if (appCompatTextView != null) {
            appCompatTextView.setVisibility(0);
        }
        RifleGradualChangeLinearLayout rifleGradualChangeLinearLayout = this.p1;
        if (rifleGradualChangeLinearLayout != null) {
            rifleGradualChangeLinearLayout.setGradualChangeMode(false);
        }
    }

    @Override // X.C1543260q9Z
    public final void LJIIIZ() {
        SSWebView sSWebView = this.f;
        if (sSWebView != null && GlobalProxyLancet.com_ss_android_ugc_aweme_security_web_MultiPlatformSecurityLancet_canGoBack_com_bytedance_ies_security_lancet_web_SecLinkLancet_canGoBack(sSWebView)) {
            SSWebView sSWebView2 = this.f;
            if (sSWebView2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_security_web_MultiPlatformSecurityLancet_goBack_com_bytedance_ies_security_lancet_web_SecLinkLancet_goBack(sSWebView2);
                return;
            }
            return;
        }
        LJIILJJIL();
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0025  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x002a  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0072  */
    @Override // X.C1543260q9Z
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final kotlin.Pair<java.lang.Boolean, X.InterfaceC1543920qAd> LJII() {
        /*
            r12 = this;
            com.bytedance.ies.bullet.ui.common.BulletContainerView r1 = r12.A
            r11 = 0
            if (r1 == 0) goto L77
            java.lang.Class<X.0qHz> r0 = X.C1548480qHz.class
            com.bytedance.ies.bullet.service.schema.ISchemaModel r3 = r1.extraSchemaModelOfType(r0)
            X.0qHz r3 = (X.C1548480qHz) r3
            if (r3 == 0) goto L77
            X.0qAd r0 = r12.F
            if (r0 != 0) goto L51
            com.bytedance.ies.bullet.ui.common.BulletContainerView r0 = r12.A
            if (r0 == 0) goto L74
            com.bytedance.ies.bullet.service.schema.SchemaModelUnion r1 = r0.getSchemaModelUnion()
            if (r1 == 0) goto L75
            com.bytedance.ies.bullet.service.schema.ISchemaModel r4 = r1.getKitModel()
        L21:
            boolean r0 = r4 instanceof X.C1545410qD2
            if (r0 != 0) goto L26
            r4 = r11
        L26:
            X.0qD2 r4 = (X.C1545410qD2) r4
            if (r1 == 0) goto L72
            com.bytedance.ies.bullet.service.schema.ISchemaModel r5 = r1.getKitModel()
        L2e:
            boolean r0 = r5 instanceof X.C1548500qI1
            if (r0 != 0) goto L33
            r5 = r11
        L33:
            X.0qI1 r5 = (X.C1548500qI1) r5
            X.0qAM r1 = r12.u
            if (r1 == 0) goto L5d
            android.app.Activity r2 = r12.y
            if (r2 != 0) goto L3f
            android.content.Context r2 = r12.z
        L3f:
            X.0q9h r0 = r12.G
            if (r0 == 0) goto L5b
            com.bytedance.ies.android.rifle.initializer.depend.business.AbsDownloadStatusBarProvider r6 = r0.LJIIJJI
        L45:
            X.0qIB r6 = r1.LIZ(r2, r3, r4, r5, r6)
            if (r6 == 0) goto L5d
        L4b:
            com.bytedance.ies.bullet.core.model.context.ContextProviderFactory r0 = r12.H
            r6.LIZJ = r0
            r12.F = r6
        L51:
            kotlin.Pair r2 = new kotlin.Pair
            java.lang.Boolean r1 = java.lang.Boolean.TRUE
            X.0qAd r0 = r12.F
            r2.<init>(r1, r0)
            return r2
        L5b:
            r6 = r11
            goto L45
        L5d:
            X.11Wh r6 = new X.11Wh
            android.app.Activity r7 = r12.y
            if (r7 != 0) goto L65
            android.content.Context r7 = r12.z
        L65:
            X.0q9h r0 = r12.G
            if (r0 == 0) goto L6b
            com.bytedance.ies.android.rifle.initializer.depend.business.AbsDownloadStatusBarProvider r11 = r0.LJIIJJI
        L6b:
            r8 = r4
            r9 = r5
            r10 = r3
            r6.<init>(r7, r8, r9, r10, r11)
            goto L4b
        L72:
            r5 = r11
            goto L2e
        L74:
            r1 = r11
        L75:
            r4 = r11
            goto L21
        L77:
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            kotlin.Pair r0 = kotlin.TuplesKt.to(r0, r11)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1543280q9b.LJII():kotlin.Pair");
    }

    @Override // X.C1543260q9Z
    public final void LJIILL() {
        super.LJIILL();
        RifleAdPerfMonitor rifleAdPerfMonitor = this.H0;
        if (rifleAdPerfMonitor != null && rifleAdPerfMonitor.LJI.compareAndSet(false, true)) {
            if (rifleAdPerfMonitor.LIZJ.get("load_success") == null && rifleAdPerfMonitor.LIZJ.get("load_fail") == null) {
                rifleAdPerfMonitor.LIZJ.put("load_break", Long.valueOf(SystemClock.elapsedRealtime() - rifleAdPerfMonitor.LIZ));
            }
            rifleAdPerfMonitor.LJIIJ();
        }
        C0W9Z c0w9z = this.L0;
        if (c0w9z != null) {
            c0w9z.LIZ();
        }
        Set<Map.Entry<String, C1543280q9b>> setEntrySet = v1.entrySet();
        Intrinsics.checkExpressionValueIsNotNull(setEntrySet, "downloadContainerPool.entries");
        Iterator<T> it = setEntrySet.iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            if (Intrinsics.areEqual(entry.getValue(), this)) {
                v1.remove(entry.getKey());
            }
        }
    }

    @Override // X.C1543260q9Z
    public final void LJIILIIL(Activity activity) {
        LJIJJ();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0pQt] */
    public C1543280q9b(ContextProviderFactory contextProviderFactory) {
        super(contextProviderFactory);
        this.g1 = new InterfaceC1515020pQ1<InterfaceC1513470pNW>() { // from class: X.0pQt
            @Override // X.InterfaceC1515020pQ1
            public final void LIZ(InterfaceC1513470pNW interfaceC1513470pNW) {
                String value;
                String strLJIILIIL;
                StringParam stringParamLJII;
                if (interfaceC1513470pNW instanceof C1513440pNT) {
                    C1543280q9b c1543280q9b = this.LIZ;
                    Context context = c1543280q9b.y;
                    if (context == null) {
                        context = c1543280q9b.z;
                    }
                    String str = ((C1513440pNT) interfaceC1513470pNW).LIZ;
                    C1548480qHz c1548480qHz = c1543280q9b.f3417X;
                    if (c1548480qHz != null && (stringParamLJII = c1548480qHz.LJII()) != null) {
                        value = stringParamLJII.getValue();
                    } else {
                        value = null;
                    }
                    C1548480qHz c1548480qHz2 = this.LIZ.f3417X;
                    if (c1548480qHz2 != null) {
                        strLJIILIIL = c1548480qHz2.LJIILIIL();
                    } else {
                        strLJIILIIL = null;
                    }
                    C1557890qXA.LIZJ(context, str, null, value, strLJIILIIL);
                }
            }
        };
    }

    @Override // X.C1543260q9Z
    public final void LJIIL(Activity activity) {
        RiflePassBackWebInfoHandler riflePassBackWebInfoHandler = RiflePassBackWebInfoHandler.LJI;
        final C1548480qHz c1548480qHz = this.f3417X;
        C1543400q9n c1543400q9n = this.k;
        riflePassBackWebInfoHandler.getClass();
        if (RiflePassBackWebInfoHandler.LIZ(c1548480qHz, c1543400q9n)) {
            ThreadUtils.LIZIZ().execute(new Runnable() { // from class: X.0qBj
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() throws Throwable {
                    long jLongValue;
                    PointModel currentPoint;
                    Context applicationContext;
                    String value;
                    Long longOrNull;
                    RiflePassBackWebInfoHandler riflePassBackWebInfoHandler2 = RiflePassBackWebInfoHandler.LJI;
                    C1544560qBf c1544560qBf = c1548480qHz;
                    riflePassBackWebInfoHandler2.getClass();
                    if ((c1544560qBf instanceof C1548480qHz) && !RiflePassBackWebInfoHandler.LIZJ().isEmpty()) {
                        JSONObject jSONObject = new JSONObject();
                        JSONArray jSONArray = new JSONArray();
                        for (Map.Entry entry : RiflePassBackWebInfoHandler.LIZJ().entrySet()) {
                            String str = (String) entry.getKey();
                            String str2 = (String) entry.getValue();
                            JSONObject jSONObject2 = new JSONObject();
                            RiflePassBackWebInfoHandler.LJI.getClass();
                            String strDecode = URLDecoder.decode(str, "UTF-8");
                            Intrinsics.checkExpressionValueIsNotNull(strDecode, "URLDecoder.decode(str, \"UTF-8\")");
                            jSONObject2.put("url", strDecode);
                            String strDecode2 = URLDecoder.decode(str2, "UTF-8");
                            Intrinsics.checkExpressionValueIsNotNull(strDecode2, "URLDecoder.decode(str, \"UTF-8\")");
                            jSONObject2.put("html", strDecode2);
                            Lazy lazy = RiflePassBackWebInfoHandler.LJ;
                            KProperty[] kPropertyArr = RiflePassBackWebInfoHandler.LIZ;
                            Map map = (Map) ((Map) lazy.getValue()).get(DigestUtils.md5Hex(strDecode));
                            if (map != null && !map.isEmpty()) {
                                JSONObject jSONObject3 = new JSONObject();
                                for (Map.Entry entry2 : map.entrySet()) {
                                    jSONObject3.put((String) entry2.getKey(), entry2.getValue());
                                }
                                jSONObject2.put("headers", jSONObject3);
                            }
                            jSONArray.put(jSONObject2);
                        }
                        jSONObject.put("pages", jSONArray);
                        C1548480qHz c1548480qHz2 = (C1548480qHz) c1544560qBf;
                        jSONObject.put("ad_id", c1548480qHz2.LJ().getValue());
                        try {
                            value = ((C1548480qHz) c1544560qBf).LJII().getValue();
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.b.ie.a.rif.ini2.web.RiflePassBackWebInfoHandler", "upwei", "java/lang/Exception", ProfileManager.VERSION);
                        }
                        if (value != null && (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(value)) != null) {
                            jLongValue = longOrNull.longValue();
                        } else {
                            jLongValue = 0;
                        }
                        jSONObject.put("cid", jLongValue);
                        jSONObject.put("log_extra", c1548480qHz2.LJIIL().getValue());
                        jSONObject.put("timestamp", new Date().getTime());
                        IHostContextDepend iHostContextDepend = C1544500qBZ.LIZLLL;
                        if (iHostContextDepend != null && (applicationContext = iHostContextDepend.getApplicationContext()) != null) {
                            NetworkUtils.NetworkType networkType = NetworkUtils.getNetworkType(applicationContext);
                            Intrinsics.checkExpressionValueIsNotNull(networkType, "NetworkUtils.getNetworkType(it)");
                            jSONObject.put("network_type", networkType.getValue());
                        }
                        IPointDepend iPointDepend = C1544500qBZ.LJIIIZ;
                        String strEncodeToString = null;
                        if (iPointDepend != null) {
                            currentPoint = iPointDepend.getCurrentPoint();
                        } else {
                            currentPoint = null;
                        }
                        if (currentPoint == null) {
                            jSONObject.put("location", (Object) null);
                        } else {
                            JSONObject jSONObject4 = new JSONObject();
                            jSONObject4.put("longitude", currentPoint.getPx());
                            jSONObject4.put("latitude", currentPoint.getPy());
                            jSONObject.put("location", jSONObject4);
                        }
                        try {
                            String strLJ = RiflePassBackWebInfoHandler.LJ();
                            if (strLJ != null) {
                                RiflePassBackWebInfoHandler riflePassBackWebInfoHandler3 = RiflePassBackWebInfoHandler.LJI;
                                String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                                riflePassBackWebInfoHandler3.getClass();
                                byte[] bArrLIZIZ = RiflePassBackWebInfoHandler.LIZIZ(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                                if (bArrLIZIZ != null) {
                                    byte[] bytes = strLJ.getBytes(Charsets.UTF_8);
                                    Intrinsics.checkExpressionValueIsNotNull(bytes, "(this as java.lang.String).getBytes(charset)");
                                    SecretKeySpec secretKeySpec = new SecretKeySpec(bytes, "AES");
                                    Cipher cipher = Cipher.getInstance("AES/ECB/PKCS7Padding");
                                    cipher.init(1, secretKeySpec);
                                    byte[] bArrDoFinal = cipher.doFinal(bArrLIZIZ);
                                    if (bArrDoFinal != null) {
                                        strEncodeToString = Base64.encodeToString(bArrDoFinal, 0);
                                    }
                                }
                            }
                        } catch (Exception e2) {
                            CatcherTrace.reportThrowable(e2, "c.b.ie.a.rif.ini2.web.RiflePassBackWebInfoHandler", "pac2d", "java/lang/Exception", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                        }
                        if (!TextUtils.isEmpty(strEncodeToString)) {
                            final JSONObject jSONObject5 = new JSONObject();
                            jSONObject5.put(MiPushMessage.KEY_CONTENT, strEncodeToString);
                            ThreadUtils.LIZIZ().execute(new Runnable() { // from class: X.0pVh
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    String strLJIIJ;
                                    RifleAdSettingManager.LIZLLL.getClass();
                                    C1544470qBW c1544470qBWLIZ = C1515010pQ0.LIZ().LIZ();
                                    if (c1544470qBWLIZ == null || (strLJIIJ = c1544470qBWLIZ.LJIIJ()) == null) {
                                        strLJIIJ = "https://i.snssdk.com/inspect/aegis/client/page/";
                                    }
                                    C1561650qdE c1561650qdE = new C1561650qdE(strLJIIJ);
                                    c1561650qdE.LJFF = "application/json";
                                    String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject5);
                                    Intrinsics.checkExpressionValueIsNotNull(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2, "contentObj.toString()");
                                    Charset charsetForName = Charset.forName("UTF-8");
                                    Intrinsics.checkExpressionValueIsNotNull(charsetForName, "Charset.forName(charsetName)");
                                    byte[] bytes2 = strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2.getBytes(charsetForName);
                                    Intrinsics.checkExpressionValueIsNotNull(bytes2, "(this as java.lang.String).getBytes(charset)");
                                    c1561650qdE.LJ = bytes2;
                                    c1561650qdE.LIZJ = true;
                                    c1561650qdE.LIZIZ();
                                }
                            });
                            RiflePassBackWebInfoHandler.LIZJ().clear();
                            Lazy lazy2 = RiflePassBackWebInfoHandler.LJ;
                            KProperty[] kPropertyArr2 = RiflePassBackWebInfoHandler.LIZ;
                            ((Map) lazy2.getValue()).clear();
                            RiflePassBackWebInfoHandler.LJFF.addAndGet(1);
                        }
                    }
                }
            });
        }
        Lazy lazy = RiflePassBackWebInfoHandler.LIZJ;
        KProperty[] kPropertyArr = RiflePassBackWebInfoHandler.LIZ;
        QmiHandler.removeCallbacksAndMessages2((Handler) lazy.getValue(), null);
    }

    @Override // X.C1543260q9Z
    public final void LJIJ(IKitViewService iKitViewService) {
        super.LJIJ(iKitViewService);
        RifleSettingManager.LIZJ.getClass();
        C1541010q5w c1541010q5wLIZ = C453280HjH.LIZ().LIZ();
        if (c1541010q5wLIZ != null && c1541010q5wLIZ.LIZLLL()) {
            LJIJI(EventType.X_OPEN, this.g1);
        }
    }

    @Override // X.C1543260q9Z, X.InterfaceC1541330q6S
    public final ViewGroup provideRootContainer(Context context) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        RifleGradualChangeLinearLayout rifleGradualChangeLinearLayout;
        RifleOpenURLHintLayout rifleOpenURLHintLayout;
        FrameLayout frameLayout;
        Boolean value;
        IHostContextDepend iHostContextDepend;
        Application application;
        Context applicationContext;
        RifleOpenURLHintLayout rifleOpenURLHintLayout2;
        BooleanParam shouldFullScreen;
        BooleanParam transStatusBar;
        ViewGroup viewGroupProvideRootContainer = super.provideRootContainer(context);
        View view = this.a;
        Boolean value2 = null;
        if (view != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.v92);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        this.c = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        boolean booleanQueryParameter = true;
        this.s = true;
        View view2 = this.a;
        if (view2 != null) {
            rifleGradualChangeLinearLayout = (RifleGradualChangeLinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.v9u);
        } else {
            rifleGradualChangeLinearLayout = null;
        }
        this.p1 = rifleGradualChangeLinearLayout;
        View view3 = this.a;
        if (view3 != null) {
            rifleOpenURLHintLayout = (RifleOpenURLHintLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.v90);
        } else {
            rifleOpenURLHintLayout = null;
        }
        this.V = rifleOpenURLHintLayout;
        View view4 = this.a;
        if (view4 != null) {
            frameLayout = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view4, R.id.v9j);
        } else {
            frameLayout = null;
        }
        this.W = frameLayout;
        if (frameLayout != null) {
            frameLayout.setVisibility(8);
        }
        String TAG = u1;
        if (this.I != null) {
            BDXPageModel bDXPageModel = this.i;
            if (bDXPageModel != null && (transStatusBar = bDXPageModel.getTransStatusBar()) != null) {
                value = transStatusBar.getValue();
            } else {
                value = null;
            }
            Boolean bool = Boolean.TRUE;
            if (!Intrinsics.areEqual(value, bool)) {
                BDXPageModel bDXPageModel2 = this.i;
                if (bDXPageModel2 != null && (shouldFullScreen = bDXPageModel2.getShouldFullScreen()) != null) {
                    value2 = shouldFullScreen.getValue();
                }
                if (!Intrinsics.areEqual(value2, bool)) {
                    try {
                        Bundle bundle = this.f3407J;
                        if (bundle != null) {
                            booleanQueryParameter = bundle.getBoolean("bundle_nav_bar_status_padding", true);
                        }
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.ie.a.rif.ini2.ad.RifleAdRootContainer", "updateHintLayout", "java/lang/Throwable", ProfileManager.VERSION);
                        Intrinsics.checkExpressionValueIsNotNull(TAG, "TAG");
                        C0KZV.LIZIZ(TAG);
                    }
                    try {
                        booleanQueryParameter = Uri.parse(this.I).getBooleanQueryParameter("bundle_nav_bar_status_padding", booleanQueryParameter);
                    } catch (Throwable th2) {
                        CatcherTrace.reportThrowable(th2, "c.b.ie.a.rif.ini2.ad.RifleAdRootContainer", "updateHintLayout", "java/lang/Throwable", ProfileManager.VERSION);
                        Intrinsics.checkExpressionValueIsNotNull(TAG, "TAG");
                        C0KZV.LIZIZ(TAG);
                    }
                    if (booleanQueryParameter && (iHostContextDepend = C1544500qBZ.LIZLLL) != null && (application = iHostContextDepend.getApplication()) != null && (applicationContext = application.getApplicationContext()) != null && (rifleOpenURLHintLayout2 = this.V) != null) {
                        rifleOpenURLHintLayout2.setPadding(0, C853510XTm.LIZ(applicationContext), 0, 0);
                    }
                }
            }
        }
        return viewGroupProvideRootContainer;
    }

    @Override // X.C1543260q9Z, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
    public final void onLoadFail(Uri uri, Throwable th) {
        super.onLoadFail(uri, th);
        RifleAdPerfMonitor rifleAdPerfMonitor = this.H0;
        if (rifleAdPerfMonitor != null) {
            rifleAdPerfMonitor.LJI(th);
        }
    }

    @Override // X.C1543260q9Z, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
    public final void onLoadUriSuccess(Uri uri, IKitViewService iKitViewService) {
        UIColorParam uIColorParamLIZJ;
        Integer value;
        super.onLoadUriSuccess(uri, iKitViewService);
        final SSWebView sSWebView = this.f;
        if (sSWebView != null) {
            sSWebView.setWebScrollListener(new SSWebView.WebScrollListener() { // from class: X.0q9z
                @Override // com.bytedance.ies.bullet.kit.web.SSWebView.WebScrollListener
                public final void onScrollChanged(int i, int i2, int i3, int i4) {
                    IWebScrollListener iWebScrollListener;
                    RifleGradualChangeLinearLayout rifleGradualChangeLinearLayout = this.p1;
                    if (rifleGradualChangeLinearLayout != null) {
                        rifleGradualChangeLinearLayout.onScrollChanged(i, i2, i3, i4);
                    }
                    String TAG = C1543280q9b.u1;
                    Intrinsics.checkExpressionValueIsNotNull(TAG, "TAG");
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onScrollChanged l:");
                    sb.append(i);
                    sb.append(", t:");
                    sb.append(i2);
                    sb.append(", oldl:");
                    sb.append(i3);
                    sb.append(", oldt:");
                    sb.append(i4);
                    sb.append(", scrollX:");
                    sb.append(sSWebView.getScrollX());
                    sb.append(", scrollY:");
                    sb.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(sSWebView));
                    StringBuilderCache.release(sb);
                    C0KZV.LIZ(TAG);
                    C1543340q9h c1543340q9h = this.G;
                    if (c1543340q9h != null && (iWebScrollListener = c1543340q9h.LIZIZ) != null) {
                        iWebScrollListener.onScrollChanged(i, i2, i3, i4, sSWebView.getScrollX(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(sSWebView));
                    }
                }
            });
        }
        BDXContainerModel bDXContainerModel = this.h;
        if (bDXContainerModel != null && (uIColorParamLIZJ = bDXContainerModel.LIZJ()) != null && (value = uIColorParamLIZJ.getValue()) != null) {
            int iIntValue = value.intValue();
            RifleGradualChangeLinearLayout rifleGradualChangeLinearLayout = this.p1;
            if (rifleGradualChangeLinearLayout != null) {
                rifleGradualChangeLinearLayout.setBackgroundColor(iIntValue);
            }
        }
        RifleAdPerfMonitor rifleAdPerfMonitor = this.H0;
        if (rifleAdPerfMonitor != null) {
            rifleAdPerfMonitor.LJII();
        }
    }

    @Override // X.C1543260q9Z, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
    public final void onLoadStart(Uri uri, IBulletContainer iBulletContainer) {
        super.onLoadStart(uri, iBulletContainer);
        RifleAdPerfMonitor rifleAdPerfMonitor = this.H0;
        if (rifleAdPerfMonitor != null) {
            rifleAdPerfMonitor.LJI.set(false);
            rifleAdPerfMonitor.LIZ = SystemClock.elapsedRealtime();
            rifleAdPerfMonitor.LIZJ.put("start_load", 0L);
            InterfaceC1548070qHK interfaceC1548070qHK = rifleAdPerfMonitor.LJIIIIZZ;
            if (interfaceC1548070qHK != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onLoadStart                :: [sessionID = ");
                sb.append(rifleAdPerfMonitor.LJIIL);
                sb.append(']');
                interfaceC1548070qHK.i(StringBuilderCache.release(sb));
            }
        }
        int i = this.b1 + 1;
        this.b1 = i;
        if (i > 1) {
            this.V0 = true;
        }
    }

    @Override // X.C1543260q9Z, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
    public final void onKitViewCreate(Uri uri, IKitViewService iKitViewService) throws JSONException {
        KitType kitType;
        KitType kitType2;
        RifleAdPerfMonitor rifleAdPerfMonitor;
        C1548480qHz c1548480qHz;
        IHostContextDepend iHostContextDepend;
        String string;
        long jLongValue;
        String value;
        ISchemaModel kitModel;
        Boolean value2;
        SchemaModelUnion schemaModelUnion;
        StringParam stringParamLJIIL;
        C1512440pLr c1512440pLrLJ;
        Long value3;
        BulletContainerView bulletContainerView;
        Uri processingUri;
        TextView textView;
        KitType kitType3;
        KitType kitType4;
        super.onKitViewCreate(uri, iKitViewService);
        C0W9Z c0w9zLIZ = null;
        try {
            View view = this.a;
            if (view != null) {
                textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.v9o);
            } else {
                textView = null;
            }
            if (iKitViewService == null) {
                kitType3 = null;
            } else {
                kitType3 = iKitViewService.getKitType();
            }
            if (kitType3 == KitType.LYNX) {
                if (textView != null) {
                    textView.setText("RifleLynx");
                }
            } else {
                if (iKitViewService == null) {
                    kitType4 = null;
                } else {
                    kitType4 = iKitViewService.getKitType();
                }
                if (kitType4 == KitType.WEB && textView != null) {
                    textView.setText("RifleWeb");
                }
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.a.rif.ini2.ad.RifleAdRootContainer", "okivc", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
        if (this.f != null && (iHostContextDepend = C1544500qBZ.LIZLLL) != null && iHostContextDepend.isDebuggable()) {
            C1548480qHz c1548480qHz2 = this.f3417X;
            if (c1548480qHz2 == null) {
                string = "";
            } else {
                string = c1548480qHz2.LJIIZILJ();
            }
            if (string.length() == 0) {
                C1548480qHz c1548480qHz3 = this.f3417X;
                if (c1548480qHz3 == null) {
                    string = "";
                } else {
                    string = c1548480qHz3.LIZIZ();
                }
            }
            if (string.length() == 0 && ((bulletContainerView = this.A) == null || (processingUri = bulletContainerView.getProcessingUri()) == null || (string = processingUri.toString()) == null)) {
                string = "";
            }
            C1544010qAm c1544010qAm = C1544010qAm.LIZIZ;
            SSWebView sSWebView = this.f;
            C1548480qHz c1548480qHz4 = this.f3417X;
            if (c1548480qHz4 != null && (c1512440pLrLJ = c1548480qHz4.LJ()) != null && (value3 = c1512440pLrLJ.getValue()) != null) {
                jLongValue = value3.longValue();
            } else {
                jLongValue = 0;
            }
            C1548480qHz c1548480qHz5 = this.f3417X;
            if (c1548480qHz5 == null || (stringParamLJIIL = c1548480qHz5.LJIIL()) == null || (value = stringParamLJIIL.getValue()) == null) {
                value = "";
            }
            BulletContainerView bulletContainerView2 = this.A;
            if (bulletContainerView2 != null && (schemaModelUnion = bulletContainerView2.getSchemaModelUnion()) != null) {
                kitModel = schemaModelUnion.getKitModel();
            } else {
                kitModel = null;
            }
            if (!(kitModel instanceof C1545410qD2)) {
                kitModel = null;
            }
            C1545410qD2 c1545410qD2 = (C1545410qD2) kitModel;
            if (c1545410qD2 != null) {
                BooleanParam booleanParam = c1545410qD2.LJJIJLIJ;
                if (booleanParam == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("forbidJump");
                    value2 = null;
                    c1544010qAm.LIZ(sSWebView, jLongValue, value, string, Intrinsics.areEqual(value2, Boolean.TRUE) ? 1 : 0, null);
                } else {
                    value2 = booleanParam.getValue();
                    c1544010qAm.LIZ(sSWebView, jLongValue, value, string, Intrinsics.areEqual(value2, Boolean.TRUE) ? 1 : 0, null);
                }
            } else {
                value2 = null;
                c1544010qAm.LIZ(sSWebView, jLongValue, value, string, Intrinsics.areEqual(value2, Boolean.TRUE) ? 1 : 0, null);
            }
        }
        if (iKitViewService != null) {
            kitType = iKitViewService.getKitType();
        } else {
            kitType = null;
        }
        if (kitType != KitType.LYNX) {
            this.H0 = null;
            this.H.removeProvider(RifleAdPerfMonitor.class);
        }
        if (iKitViewService != null) {
            kitType2 = iKitViewService.getKitType();
        } else {
            kitType2 = null;
        }
        if (kitType2 == KitType.WEB && (c1548480qHz = this.f3417X) != null) {
            Activity activity = this.y;
            if (activity != null) {
                C1544440qBT.LIZIZ(activity);
            }
            SSWebView sSWebView2 = this.f;
            if (sSWebView2 != null) {
                C1543710qAI c1543710qAI = new C1543710qAI();
                c1543710qAI.LIZLLL = c1548480qHz.LIZIZ();
                c1543710qAI.LIZIZ = c1548480qHz.LJFF();
                c1543710qAI.LIZJ = c1548480qHz.LJIILIIL();
                c1543710qAI.LIZ = sSWebView2;
                c0w9zLIZ = C1544440qBT.LIZ(c1543710qAI);
            }
            this.L0 = c0w9zLIZ;
        }
        if (iKitViewService != null && (rifleAdPerfMonitor = this.H0) != null) {
            rifleAdPerfMonitor.LJ(MonitorResourceType.NONE_RES);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:216:0x0345 A[PHI: r6
      0x0345: PHI (r6v11 com.bytedance.ies.android.rifle.initializer.depend.business.TitleBarIconRes) = 
      (r6v4 com.bytedance.ies.android.rifle.initializer.depend.business.TitleBarIconRes)
      (r6v12 com.bytedance.ies.android.rifle.initializer.depend.business.TitleBarIconRes)
     binds: [B:245:0x03c5, B:215:0x0343] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:222:0x0360 A[PHI: r6
      0x0360: PHI (r6v10 com.bytedance.ies.android.rifle.initializer.depend.business.TitleBarIconRes) = 
      (r6v5 com.bytedance.ies.android.rifle.initializer.depend.business.TitleBarIconRes)
      (r6v11 com.bytedance.ies.android.rifle.initializer.depend.business.TitleBarIconRes)
     binds: [B:250:0x03d9, B:221:0x035e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:228:0x037b A[PHI: r6
      0x037b: PHI (r6v9 com.bytedance.ies.android.rifle.initializer.depend.business.TitleBarIconRes) = 
      (r6v6 com.bytedance.ies.android.rifle.initializer.depend.business.TitleBarIconRes)
      (r6v10 com.bytedance.ies.android.rifle.initializer.depend.business.TitleBarIconRes)
     binds: [B:255:0x03ec, B:227:0x0379] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:234:0x0396 A[PHI: r6
      0x0396: PHI (r6v8 com.bytedance.ies.android.rifle.initializer.depend.business.TitleBarIconRes) = 
      (r6v7 com.bytedance.ies.android.rifle.initializer.depend.business.TitleBarIconRes)
      (r6v9 com.bytedance.ies.android.rifle.initializer.depend.business.TitleBarIconRes)
     binds: [B:260:0x03ff, B:233:0x0394] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:247:0x03c9 A[PHI: r6
      0x03c9: PHI (r6v5 com.bytedance.ies.android.rifle.initializer.depend.business.TitleBarIconRes) = 
      (r6v4 com.bytedance.ies.android.rifle.initializer.depend.business.TitleBarIconRes)
      (r6v11 com.bytedance.ies.android.rifle.initializer.depend.business.TitleBarIconRes)
      (r6v11 com.bytedance.ies.android.rifle.initializer.depend.business.TitleBarIconRes)
      (r6v11 com.bytedance.ies.android.rifle.initializer.depend.business.TitleBarIconRes)
     binds: [B:245:0x03c5, B:217:0x0349, B:219:0x0357, B:221:0x035e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:252:0x03dc A[PHI: r6
      0x03dc: PHI (r6v6 com.bytedance.ies.android.rifle.initializer.depend.business.TitleBarIconRes) = 
      (r6v5 com.bytedance.ies.android.rifle.initializer.depend.business.TitleBarIconRes)
      (r6v10 com.bytedance.ies.android.rifle.initializer.depend.business.TitleBarIconRes)
      (r6v10 com.bytedance.ies.android.rifle.initializer.depend.business.TitleBarIconRes)
      (r6v10 com.bytedance.ies.android.rifle.initializer.depend.business.TitleBarIconRes)
     binds: [B:250:0x03d9, B:223:0x0364, B:225:0x0372, B:227:0x0379] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:257:0x03ef A[PHI: r6
      0x03ef: PHI (r6v7 com.bytedance.ies.android.rifle.initializer.depend.business.TitleBarIconRes) = 
      (r6v6 com.bytedance.ies.android.rifle.initializer.depend.business.TitleBarIconRes)
      (r6v9 com.bytedance.ies.android.rifle.initializer.depend.business.TitleBarIconRes)
      (r6v9 com.bytedance.ies.android.rifle.initializer.depend.business.TitleBarIconRes)
      (r6v9 com.bytedance.ies.android.rifle.initializer.depend.business.TitleBarIconRes)
     binds: [B:255:0x03ec, B:229:0x037f, B:231:0x038d, B:233:0x0394] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:262:0x0402  */
    /* JADX WARN: Removed duplicated region for block: B:267:0x041a  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0144  */
    @Override // X.C1543260q9Z, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onLoadModelSuccess(android.net.Uri r19, com.bytedance.ies.bullet.service.base.IKitViewService r20, com.bytedance.ies.bullet.service.schema.SchemaModelUnion r21) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 1110
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1543280q9b.onLoadModelSuccess(android.net.Uri, com.bytedance.ies.bullet.service.base.IKitViewService, com.bytedance.ies.bullet.service.schema.SchemaModelUnion):void");
    }

    @Override // X.C1543260q9Z
    public final void LIZJ(Context context, RifleLoaderBuilder rifleLoaderBuilder, boolean z, ViewGroup viewGroup) {
        Long lValueOf;
        Bundle bundle;
        String string;
        String string2 = null;
        try {
            bundle = rifleLoaderBuilder.LIZ;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.a.rif.ini2.ad.RifleAdRootContainer", "con", "java/lang/Throwable", ProfileManager.VERSION);
        }
        if (bundle != null && (string = bundle.getString("creative_id", null)) != null) {
            lValueOf = Long.valueOf(Long.parseLong(string));
        } else {
            lValueOf = null;
        }
        Bundle bundle2 = rifleLoaderBuilder.LIZ;
        if (bundle2 != null) {
            string2 = bundle2.getString("bundle_download_app_log_extra", null);
        }
        if (lValueOf != null && string2 != null) {
            long jLongValue = lValueOf.longValue();
            String str = rifleLoaderBuilder.LJJJ;
            String string3 = UUID.randomUUID().toString();
            Intrinsics.checkExpressionValueIsNotNull(string3, "UUID.randomUUID().toString()");
            RifleAdPerfMonitor rifleAdPerfMonitor = new RifleAdPerfMonitor(jLongValue, string2, str, string3);
            rifleAdPerfMonitor.LJIIIIZZ = C1544080qAt.LIZ;
            this.H0 = rifleAdPerfMonitor;
            rifleLoaderBuilder.LJ.registerHolder(RifleAdPerfMonitor.class, rifleAdPerfMonitor);
        }
        final Bundle bundle3 = rifleLoaderBuilder.LIZ;
        if (bundle3 != null) {
            this.H.registerHolder(InterfaceC1548620qID.class, new InterfaceC1548620qID() { // from class: X.0qAl
                @Override // X.InterfaceC1548620qID
                public final Bundle getParams() {
                    return bundle3;
                }
            });
        }
        super.LIZJ(context, rifleLoaderBuilder, z, viewGroup);
    }
}
