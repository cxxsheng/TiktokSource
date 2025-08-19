package X;

import android.net.Uri;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.bcm.api.model.BcmParams;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.ec.hybrid.ECHybrid;
import com.bytedance.android.ec.hybrid.hostapi.IHybridHostService;
import com.bytedance.android.ec.hybrid.monitor.HybridAppInfoService;
import com.bytedance.android.ec.hybrid.service.IECAnnieService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.List;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* renamed from: X.0N2Q, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0N2Q {
    public static final C0N2Q LIZ = new C0N2Q();
    public static final List<Integer> LIZIZ = CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{1, 2, 3});

    /* JADX WARN: Type inference failed for: r5v0, types: [X.0N2e] */
    public static C0N2L LIZJ(JSONObject obj) {
        boolean zAreEqual;
        Intrinsics.checkNotNullParameter(obj, "obj");
        JSONObject jSONObjectOptJSONObject = obj.optJSONObject("group");
        if (jSONObjectOptJSONObject == null) {
            jSONObjectOptJSONObject = new JSONObject();
        }
        final String strOptString = jSONObjectOptJSONObject.optString("name", "default");
        Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
        final int iOptInt = jSONObjectOptJSONObject.optInt("strategy", 0);
        ?? r5 = new InterfaceC589560Mxb(strOptString, iOptInt) { // from class: X.0N2e
            public final String LIZ;
            public final int LIZIZ;

            @Override // X.InterfaceC589560Mxb
            public final String getName() {
                return this.LIZ;
            }

            @Override // X.InterfaceC589560Mxb
            public final int getStrategy() {
                return this.LIZIZ;
            }

            {
                Intrinsics.checkNotNullParameter(strOptString, "name");
                this.LIZ = strOptString;
                this.LIZIZ = iOptInt;
            }
        };
        int iOptInt2 = obj.optInt("priority", 0);
        String strOptString2 = obj.optString("parent", "global");
        if ((Intrinsics.areEqual(strOptString2, "global") || Intrinsics.areEqual(strOptString2, "custom")) && strOptString2 != null) {
            zAreEqual = Intrinsics.areEqual(strOptString2, "global");
        } else {
            zAreEqual = true;
        }
        int iOptInt3 = obj.optInt("z_index", 0);
        String strOptString3 = obj.optString("limit_desc", "");
        Intrinsics.checkNotNullExpressionValue(strOptString3, "optString(...)");
        return new C0N2L(r5, iOptInt2, zAreEqual, iOptInt3, strOptString3, obj.optBoolean("must_show_on_visible", false));
    }

    /* JADX WARN: Type inference failed for: r8v1, types: [X.0N2V, X.0N2b] */
    public static C0N2V LIZ(JSONObject obj) {
        final int iIntValue;
        final int iIntValue2;
        Object objCreateFailure;
        final int iIntValue3;
        final boolean zAreEqual;
        int i;
        Intrinsics.checkNotNullParameter(obj, "obj");
        final int iOptInt = obj.optInt("type", -1);
        if (!LIZIZ.contains(Integer.valueOf(iOptInt))) {
            return null;
        }
        Integer numValueOf = Integer.valueOf(obj.optInt("width_percent", 100));
        int iIntValue4 = numValueOf.intValue();
        if (iIntValue4 >= 0 && iIntValue4 < 101) {
            iIntValue = numValueOf.intValue();
        } else {
            iIntValue = 100;
        }
        Integer numValueOf2 = Integer.valueOf(obj.optInt("height_percent", 100));
        int iIntValue5 = numValueOf2.intValue();
        if (iIntValue5 >= 0 && iIntValue5 < 101) {
            iIntValue2 = numValueOf2.intValue();
        } else {
            iIntValue2 = 100;
        }
        final boolean zOptBoolean = obj.optBoolean("gray_enable", false);
        try {
            objCreateFailure = Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(obj.optString("mask_color", "#00000000")));
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.hy.po.ecp11", "popcon", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        Integer num = (Integer) objCreateFailure;
        if (num != null) {
            iIntValue3 = num.intValue();
        } else {
            iIntValue3 = 0;
        }
        final boolean zOptBoolean2 = obj.optBoolean("mask_click_close", false);
        final boolean zOptBoolean3 = obj.optBoolean("mask_intercept_event", false);
        final boolean zOptBoolean4 = obj.optBoolean("use_new_event_intercept_impl", false);
        String strOptString = obj.optString("enter_type");
        if ((Intrinsics.areEqual(strOptString, "bottom") || Intrinsics.areEqual(strOptString, "center")) && strOptString != null) {
            zAreEqual = Intrinsics.areEqual(strOptString, "bottom");
        } else {
            zAreEqual = true;
        }
        final boolean zOptBoolean5 = obj.optBoolean("use_anim", true);
        final String strOptString2 = obj.optString("btm");
        final JSONObject jSONObjectOptJSONObject = obj.optJSONObject("bcm");
        final ?? r8 = new C0N2V(iOptInt, iIntValue, iIntValue2, zOptBoolean, iIntValue3, zOptBoolean2, zOptBoolean3, zOptBoolean4, zAreEqual, zOptBoolean5, strOptString2, jSONObjectOptJSONObject) { // from class: X.0N2b
            public final int a;
            public final int b;
            public final int c;
            public final boolean d;
            public final int e;
            public final boolean f;
            public final boolean g;
            public final boolean h;
            public final boolean i;
            public final boolean j;
            public final String k;
            public final JSONObject l;

            @Override // X.C0N2V
            public final int LIZ() {
                return this.b;
            }

            @Override // X.C0N2V
            public final boolean LIZJ() {
                return this.h;
            }

            @Override // X.C0N2V
            public final int LIZLLL() {
                return this.c;
            }

            @Override // X.C0N2V
            public final boolean LJ() {
                return this.g;
            }

            @Override // X.C0N2V
            public final int LJFF() {
                return this.e;
            }

            @Override // X.C0N2V
            public final boolean LJI() {
                return this.j;
            }

            @Override // X.C0N2V
            public final boolean LJII() {
                return this.f;
            }

            @Override // X.C0N2V
            public final boolean LJIIIIZZ() {
                return this.i;
            }

            @Override // X.C0N2V
            public final boolean LJIIIZ() {
                return this.d;
            }

            @Override // X.C0N2V
            public final JSONObject getBcm() {
                return this.l;
            }

            @Override // X.C0N2V
            public final String getBtm() {
                return this.k;
            }

            @Override // X.C0N2V
            public final int getType() {
                return this.a;
            }

            {
                this.a = iOptInt;
                this.b = iIntValue;
                this.c = iIntValue2;
                this.d = zOptBoolean;
                this.e = iIntValue3;
                this.f = zOptBoolean2;
                this.g = zOptBoolean3;
                this.h = zOptBoolean4;
                this.i = zAreEqual;
                this.j = zOptBoolean5;
                this.k = strOptString2;
                this.l = jSONObjectOptJSONObject;
            }
        };
        if (!obj.has("schema")) {
            i = 1;
            if (iOptInt == 1 || iOptInt == 2) {
                return r8;
            }
        } else {
            i = 1;
        }
        if (iOptInt != i) {
            if (iOptInt != 2) {
                if (iOptInt != 3) {
                    return r8;
                }
                return new C0N2V(r8) { // from class: X.0N2S
                    public final /* synthetic */ C0N2V a;

                    @Override // X.C0N2V
                    public final int LIZ() {
                        return this.a.LIZ();
                    }

                    @Override // X.C0N2V
                    public final boolean LIZJ() {
                        return this.a.LIZJ();
                    }

                    @Override // X.C0N2V
                    public final int LIZLLL() {
                        return this.a.LIZLLL();
                    }

                    @Override // X.C0N2V
                    public final boolean LJ() {
                        return this.a.LJ();
                    }

                    @Override // X.C0N2V
                    public final int LJFF() {
                        return this.a.LJFF();
                    }

                    @Override // X.C0N2V
                    public final boolean LJI() {
                        return this.a.LJI();
                    }

                    @Override // X.C0N2V
                    public final boolean LJII() {
                        return this.a.LJII();
                    }

                    @Override // X.C0N2V
                    public final boolean LJIIIIZZ() {
                        return this.a.LJIIIIZZ();
                    }

                    @Override // X.C0N2V
                    public final boolean LJIIIZ() {
                        return this.a.LJIIIZ();
                    }

                    @Override // X.C0N2V
                    public final JSONObject getBcm() {
                        return this.a.getBcm();
                    }

                    @Override // X.C0N2V
                    public final String getBtm() {
                        return this.a.getBtm();
                    }

                    @Override // X.C0N2V
                    public final int getType() {
                        return this.a.getType();
                    }

                    {
                        Intrinsics.checkNotNullParameter(r8, "popupConfig");
                        this.a = r8;
                    }
                };
            }
            String strOptString3 = obj.optString("schema", "");
            Intrinsics.checkNotNullExpressionValue(strOptString3, "optString(...)");
            return new C0N2R(r8, strOptString3);
        }
        String strOptString4 = obj.optString("schema", "");
        Intrinsics.checkNotNullExpressionValue(strOptString4, "optString(...)");
        String strOptString5 = obj.optString("data", "");
        Intrinsics.checkNotNullExpressionValue(strOptString5, "optString(...)");
        return new C0N2P(r8, strOptString4, strOptString5);
    }

    public static Pair LIZIZ(final C0N15 popupManager, final C0N2L taskConfig, final C0N2V popupConfig, C0N17 c0n17) {
        Intrinsics.checkNotNullParameter(popupManager, "popupManager");
        Intrinsics.checkNotNullParameter(taskConfig, "taskConfig");
        Intrinsics.checkNotNullParameter(popupConfig, "popupConfig");
        int type = popupConfig.getType();
        if (type != 1) {
            if (type != 2) {
                if (type != 3) {
                    return TuplesKt.to(Boolean.FALSE, "");
                }
                return popupManager.LJFF(new C0N2J(popupManager, taskConfig, popupConfig));
            }
            return popupManager.LJFF(new C0N2N(popupManager, taskConfig, popupConfig) { // from class: X.0N2X
                public final C0N15 i;

                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Type inference failed for: r0v41, types: [X.0N2a] */
                @Override // X.C0N2N, X.C0N2I
                public final boolean start() {
                    C0N2R c0n2r;
                    String string;
                    Unit unit;
                    boolean z;
                    IHybridHostService iHybridHostServiceObtainECHostService;
                    C0N31 c0n31IHybridHostRouterService;
                    String btm;
                    IECAnnieService iECAnnieService;
                    C0N2V c0n2v = this.c;
                    if (c0n2v instanceof C0N2R) {
                        c0n2r = (C0N2R) c0n2v;
                    } else {
                        c0n2r = null;
                    }
                    if (c0n2r != null && (string = c0n2r.b) != null) {
                        try {
                            Uri uri = Uri.parse(string);
                            String queryParameter = uri.getQueryParameter("url");
                            if (((queryParameter != null && !StringsKt__StringsKt.isBlank(queryParameter)) || (queryParameter = uri.getQueryParameter("surl")) != null) && !StringsKt__StringsKt.isBlank(queryParameter)) {
                                z = false;
                            } else {
                                z = true;
                            }
                            if (!z) {
                                String strValueOf = String.valueOf(Uri.parse(queryParameter).getPath());
                                ServiceManager serviceManager = ServiceManager.get();
                                if ((!StringsKt__StringsKt.isBlank(strValueOf)) && serviceManager != null && (iECAnnieService = (IECAnnieService) serviceManager.getService(IECAnnieService.class)) != 0) {
                                    iECAnnieService.LIZ(strValueOf, new InterfaceC591620N2f() { // from class: X.0N2a
                                        @Override // X.InterfaceC591620N2f
                                        public final void onShow() {
                                        }

                                        @Override // X.InterfaceC591620N2f
                                        public final void onDismiss() {
                                            C0N2X c0n2x = this.LIZ;
                                            c0n2x.b.LLL(c0n2x.h);
                                        }
                                    });
                                } else {
                                    TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                                    QmiHandler.setName2(transmitHandler, "ECAnniePopupTask_start");
                                    transmitHandler.postDelayed(new Runnable() { // from class: X.0N2W
                                        public CallbackRunnable _d_p;

                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            C0N2X c0n2x = this.a;
                                            c0n2x.b.LLL(c0n2x.h);
                                        }
                                    }, 5000L);
                                }
                            } else {
                                TransmitHandler transmitHandler2 = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                                QmiHandler.setName2(transmitHandler2, "ECAnniePopupTask_start");
                                transmitHandler2.postDelayed(new Runnable() { // from class: X.0N2Z
                                    public CallbackRunnable _d_p;

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        C0N2X c0n2x = this.a;
                                        c0n2x.b.LLL(c0n2x.h);
                                    }
                                }, 5000L);
                            }
                            BtmSDK btmSDK = BtmSDK.INSTANCE;
                            if (btmSDK.useV2Api() && (btm = ((C0N2R) this.c).getBtm()) != null && !StringsKt__StringsKt.isBlank(btm)) {
                                String btm2 = ((C0N2R) this.c).getBtm();
                                Intrinsics.checkNotNull(btm2);
                                PageFinder pageFinderVia = PageFinder.via((View) this.i.LJ());
                                Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
                                String strCreateJumpSourceBtmToken = btmSDK.createJumpSourceBtmToken(btm2, pageFinderVia, BcmParams.Companion.fromJSON(getBcm()));
                                if (strCreateJumpSourceBtmToken != null && !StringsKt__StringsKt.isBlank(strCreateJumpSourceBtmToken)) {
                                    string = uri.buildUpon().appendQueryParameter("source_btm_token", strCreateJumpSourceBtmToken).build().toString();
                                    Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                                }
                            }
                            iHybridHostServiceObtainECHostService = ECHybrid.INSTANCE.obtainECHostService();
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.b.a.e.hy.po.tas.eca7", "st", "java/lang/Exception", ProfileManager.VERSION);
                            this.b.LLL(this.h);
                            EnsureManager.ensureNotReachHere(e);
                            unit = Unit.INSTANCE;
                        }
                        if (iHybridHostServiceObtainECHostService != null && (c0n31IHybridHostRouterService = iHybridHostServiceObtainECHostService.IHybridHostRouterService()) != null) {
                            c0n31IHybridHostRouterService.LIZIZ(HybridAppInfoService.INSTANCE.getApplicationContext(), string, null);
                            unit = Unit.INSTANCE;
                            if (unit == null) {
                            }
                        }
                        this.b.LLL(this.h);
                    } else {
                        this.b.LLL(this.h);
                    }
                    return true;
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(popupManager, taskConfig, popupConfig);
                    Intrinsics.checkNotNullParameter(popupManager, "popupManager");
                    Intrinsics.checkNotNullParameter(taskConfig, "taskConfig");
                    Intrinsics.checkNotNullParameter(popupConfig, "popupConfig");
                    this.i = popupManager;
                }
            });
        }
        return popupManager.LIZJ(taskConfig, popupConfig, c0n17);
    }
}
