package X;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.GlobalProxyLancet;
import com.bytedance.android.ug.expore.widget.WidgetServiceImpl;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.bpea.entry.api.appjump.AppJumpEntry;
import com.bytedance.commerce.base.json.JsonUtilKt;
import com.bytedance.common.utility.DeviceUtils;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.example.ug.explore.api.widget.AppWidgetKey;
import com.google.gson.Gson;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.HashMap;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONObject;

/* renamed from: X.0f2z, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1116340f2z {
    public static final C1116340f2z LIZ = new C1116340f2z();

    public static void LIZIZ(Context context, AppWidgetKey appWidgetKey) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(appWidgetKey, "appWidgetKey");
        Intent intent = new Intent("android.intent.action.MAIN");
        intent.setFlags(268435456);
        intent.addCategory("android.intent.category.HOME");
        LJ(context, appWidgetKey, intent, TokenCert.Companion.with("bpea-desktop_app_to_install_jump_launcher"));
    }

    public static void LJII(C1116370f32 c1116370f32, Bundle bundle) {
        String string;
        JSONObject jsonObject;
        if (bundle != null && (string = bundle.getString("extra_params")) != null && (jsonObject = JsonUtilKt.toJsonObject(string)) != null) {
            String strLJIIIZ = c1116370f32.LJIIIZ();
            String str = "";
            if (strLJIIIZ == null) {
                strLJIIIZ = "";
            }
            c1116370f32.LJIJJ(jsonObject.optString("right_button_icon", strLJIIIZ));
            String strLJJI = c1116370f32.LJJI();
            if (strLJJI == null) {
                strLJJI = "";
            }
            c1116370f32.LJJIFFI(jsonObject.optString("right_button_badges", strLJJI));
            String strOptString = jsonObject.optString("long_pic_button_text", "");
            Intrinsics.checkNotNull(strOptString);
            if (strOptString.length() > 0) {
                c1116370f32.LJIJJLI(strOptString);
                return;
            }
            String strLJIIJ = c1116370f32.LJIIJ();
            if (strLJIIJ != null) {
                str = strLJIIJ;
            }
            c1116370f32.LJIJJLI(jsonObject.optString("right_button_text", str));
        }
    }

    public static void LIZ(C1116470f3C c1116470f3C, Bundle bundle) {
        String string;
        JSONObject jsonObject;
        C1116450f3A c1116450f3ALIZLLL;
        String strLJFF;
        Integer numLJJI;
        String strLJJ;
        String strLJIILJJIL;
        String strLIZ;
        String strLJI;
        String strLJIIJ;
        if (bundle != null && (string = bundle.getString("extra_params")) != null && (jsonObject = JsonUtilKt.toJsonObject(string)) != null) {
            try {
                C1116450f3A c1116450f3A = (C1116450f3A) new Gson().fromJson(jsonObject.optString("install_data", ""), C1116450f3A.class);
                if (c1116470f3C != null && (c1116450f3ALIZLLL = c1116470f3C.LIZLLL()) != null) {
                    String strLJIIIZ = null;
                    if (c1116450f3A == null) {
                        strLJFF = null;
                    } else {
                        strLJFF = c1116450f3A.LJFF();
                    }
                    c1116450f3ALIZLLL.LJIJ(C1116530f3I.LIZ(strLJFF, c1116450f3ALIZLLL.LJFF()));
                    if (c1116450f3A == null || (numLJJI = c1116450f3A.LJJI()) == null) {
                        numLJJI = c1116450f3ALIZLLL.LJJI();
                    }
                    c1116450f3ALIZLLL.LJJII(numLJJI);
                    if (c1116450f3A == null) {
                        strLJJ = null;
                    } else {
                        strLJJ = c1116450f3A.LJJ();
                    }
                    c1116450f3ALIZLLL.LJJIFFI(C1116530f3I.LIZ(strLJJ, c1116450f3ALIZLLL.LJJ()));
                    if (c1116450f3A == null) {
                        strLJIILJJIL = null;
                    } else {
                        strLJIILJJIL = c1116450f3A.LJIILJJIL();
                    }
                    c1116450f3ALIZLLL.LJIL(C1116530f3I.LIZ(strLJIILJJIL, c1116450f3ALIZLLL.LJIILJJIL()));
                    if (c1116450f3A == null) {
                        strLIZ = null;
                    } else {
                        strLIZ = c1116450f3A.LIZ();
                    }
                    c1116450f3ALIZLLL.LJIIZILJ(C1116530f3I.LIZ(strLIZ, c1116450f3ALIZLLL.LIZ()));
                    if (c1116450f3A == null) {
                        strLJI = null;
                    } else {
                        strLJI = c1116450f3A.LJI();
                    }
                    c1116450f3ALIZLLL.LJIJI(C1116530f3I.LIZ(strLJI, c1116450f3ALIZLLL.LJI()));
                    if (c1116450f3A == null) {
                        strLJIIJ = null;
                    } else {
                        strLJIIJ = c1116450f3A.LJIIJ();
                    }
                    c1116450f3ALIZLLL.LJIJJLI(C1116530f3I.LIZ(strLJIIJ, c1116450f3ALIZLLL.LJIIJ()));
                    if (c1116450f3A != null) {
                        strLJIIIZ = c1116450f3A.LJIIIZ();
                    }
                    c1116450f3ALIZLLL.LJIJJ(C1116530f3I.LIZ(strLJIIIZ, c1116450f3ALIZLLL.LJIIIZ()));
                }
            } catch (Exception e) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("IncentiveGuideInstallData parseInstallStrategyData: ");
                sb.append(e.getMessage());
                ALog.e("DesktopGuideStrategyAdapter", StringBuilderCache.release(sb));
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.0f2c] */
    public static C1116110f2c LJI(AppWidgetKey appWidgetKey, final C1110470etW guideConfig, final InterfaceC1116160f2h interfaceC1116160f2h) {
        Intrinsics.checkNotNullParameter(appWidgetKey, "appWidgetKey");
        Intrinsics.checkNotNullParameter(guideConfig, "guideConfig");
        return new InterfaceC1116770f3g() { // from class: X.0f2c
            @Override // X.InterfaceC1116770f3g
            public final void LJ(Bundle bundle) {
                InterfaceC1112950exW interfaceC1112950exW = guideConfig.LIZJ;
                if (interfaceC1112950exW != null) {
                    interfaceC1112950exW.LJFF(bundle);
                }
            }

            @Override // X.InterfaceC1116770f3g
            public final void LJFF(Bundle bundle) {
                InterfaceC1112950exW interfaceC1112950exW = guideConfig.LIZJ;
                if (interfaceC1112950exW != null) {
                    interfaceC1112950exW.LJ();
                }
            }

            @Override // X.InterfaceC1116770f3g
            public final void LJI(Bundle bundle) {
                InterfaceC1112950exW interfaceC1112950exW = guideConfig.LIZJ;
                if (interfaceC1112950exW != null) {
                    interfaceC1112950exW.LJI();
                }
            }

            @Override // X.InterfaceC1116770f3g
            public final void LIZ(Bundle bundle) {
                InterfaceC1116160f2h interfaceC1116160f2h2 = interfaceC1116160f2h;
                if (interfaceC1116160f2h2 != null) {
                    interfaceC1116160f2h2.LIZ(bundle);
                }
                InterfaceC1112950exW interfaceC1112950exW = guideConfig.LIZJ;
                if (interfaceC1112950exW != null) {
                    interfaceC1112950exW.LIZ(C1116340f2z.LIZJ(bundle, null, true));
                }
            }

            @Override // X.InterfaceC1116770f3g
            public final void LIZIZ(Bundle bundle) {
                InterfaceC1116160f2h interfaceC1116160f2h2 = interfaceC1116160f2h;
                if (interfaceC1116160f2h2 != null) {
                    interfaceC1116160f2h2.LIZIZ(bundle);
                }
                InterfaceC1112950exW interfaceC1112950exW = guideConfig.LIZJ;
                if (interfaceC1112950exW != null) {
                    interfaceC1112950exW.LIZIZ(C1116340f2z.LIZJ(bundle, null, true));
                }
            }

            @Override // X.InterfaceC1116770f3g
            public final void LIZJ(Bundle bundle) {
                InterfaceC1116160f2h interfaceC1116160f2h2 = interfaceC1116160f2h;
                if (interfaceC1116160f2h2 != null) {
                    interfaceC1116160f2h2.onCancel();
                }
                InterfaceC1112950exW interfaceC1112950exW = guideConfig.LIZJ;
                if (interfaceC1112950exW != null) {
                    interfaceC1112950exW.LIZJ(C1116340f2z.LIZJ(bundle, null, true));
                }
            }

            @Override // X.InterfaceC1116770f3g
            public final void LIZLLL(Bundle bundle) {
                InterfaceC1116160f2h interfaceC1116160f2h2 = interfaceC1116160f2h;
                if (interfaceC1116160f2h2 != null) {
                    interfaceC1116160f2h2.onClickClose();
                }
                InterfaceC1112950exW interfaceC1112950exW = guideConfig.LIZJ;
                if (interfaceC1112950exW != null) {
                    interfaceC1112950exW.LIZLLL(C1116340f2z.LIZJ(bundle, null, true));
                }
            }
        };
    }

    public static Bundle LIZJ(Bundle bundle, String str, boolean z) {
        if (bundle == null) {
            bundle = new Bundle();
        }
        bundle.putBoolean("is_from_guide", z);
        if (str != null) {
            bundle.putString("install_style_type", str);
        }
        return bundle;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v11, types: [T, X.0f30] */
    /* JADX WARN: Type inference failed for: r0v35, types: [T, java.lang.Object] */
    public final List LJIIIIZZ(AppWidgetKey appWidgetKey, C1110470etW c1110470etW, InterfaceC1116160f2h interfaceC1116160f2h) {
        String strLJIIIIZZ;
        String strLJII;
        if (DeviceUtils.isVivo() && !C146200aP.LIZ) {
            final Ref.ObjectRef objectRef = new Ref.ObjectRef();
            objectRef.element = new C1116350f30();
            try {
                ?? FromJson = new Gson().fromJson(c1110470etW.LIZIZ, C1116350f30.class);
                Intrinsics.checkNotNullExpressionValue(FromJson, "fromJson(...)");
                objectRef.element = FromJson;
            } catch (Exception e) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("WidgetGuidePictureDescResource parseInstallStrategyData: ");
                sb.append(e.getMessage());
                ALog.e("DesktopGuideStrategyAdapter", StringBuilderCache.release(sb));
            }
            C1116380f33 c1116380f33 = new C1116380f33();
            c1116380f33.LIZ(appWidgetKey);
            String strLJIILJJIL = ((C1116350f30) objectRef.element).LJIILJJIL();
            String str = "";
            if (strLJIILJJIL == null) {
                strLJIILJJIL = "";
            }
            String strLJIILIIL = ((C1116350f30) objectRef.element).LJIILIIL();
            if (strLJIILIIL == null) {
                strLJIILIIL = "";
            }
            C1116350f30 c1116350f30 = (C1116350f30) objectRef.element;
            if (c1116350f30 == null || (strLJIIIIZZ = c1116350f30.LJIIIIZZ()) == null) {
                strLJIIIIZZ = "去添加";
            }
            C1116350f30 c1116350f302 = (C1116350f30) objectRef.element;
            if (c1116350f302 == null || (strLJII = c1116350f302.LJII()) == null) {
                strLJII = "暂不";
            }
            String strLJIIL = ((C1116350f30) objectRef.element).LJIIL();
            if (strLJIIL != null) {
                str = strLJIIL;
            }
            c1116380f33.LIZIZ = new C1116740f3d(strLJIILJJIL, strLJIILIIL, strLJIIIIZZ, strLJII, 0, null, str, null, 176);
            C1116110f2c listener = LJI(appWidgetKey, c1110470etW, interfaceC1116160f2h);
            Intrinsics.checkNotNullParameter(listener, "listener");
            c1116380f33.LIZLLL = listener;
            c1116380f33.LIZJ = 180;
            C1116680f3X c1116680f3X = new C1116680f3X(new C1116390f34(c1116380f33));
            C1112940exV c1112940exV = new C1112940exV();
            c1112940exV.LIZ(appWidgetKey);
            c1112940exV.LIZIZ = new InterfaceC1117050f48() { // from class: X.0HlE
                @Override // X.InterfaceC1117050f48
                public final void LIZ(Bundle bundle) {
                }

                @Override // X.InterfaceC1117050f48
                public final void LIZIZ(Bundle bundle) {
                }

                /* JADX WARN: Type inference failed for: r1v0, types: [T, java.lang.String] */
                @Override // X.InterfaceC1117050f48
                public final void LIZJ(Bundle bundle) {
                    ?? LJIILL;
                    final Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
                    objectRef2.element = "小组件已添加至桌面";
                    C1116350f30 c1116350f303 = objectRef.element;
                    if (c1116350f303 != null && (LJIILL = c1116350f303.LJIILL()) != 0 && LJIILL.length() > 0) {
                        objectRef2.element = LJIILL;
                    }
                    TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                    QmiHandler.setName2(transmitHandler, "DesktopGuideStrategyAdapter$parseVivoSystemGuideStrategy$systemStrategy$1_onInstallSuccess");
                    transmitHandler.postDelayed(new Runnable() { // from class: X.05pt
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            DmtToast.makeNeutralToast(ActivityStack.getValidTopActivity(), objectRef2.element, 1).show();
                        }
                    }, 500L);
                }
            };
            return CollectionsKt__CollectionsKt.listOf((Object[]) new AbstractC464630I3u[]{c1116680f3X, new C1117000f43(new C1113350eyA(c1112940exV))});
        }
        C1116520f3H c1116520f3H = new C1116520f3H();
        try {
            Object objFromJson = new Gson().fromJson(c1110470etW.LIZIZ, C1116520f3H.class);
            Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
            c1116520f3H = (C1116520f3H) objFromJson;
        } catch (Exception e2) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("SystemWidgetInstallData parseInstallStrategyData: ");
            sb2.append(e2.getMessage());
            ALog.e("DesktopGuideStrategyAdapter", StringBuilderCache.release(sb2));
        }
        C1112940exV c1112940exV2 = new C1112940exV();
        c1112940exV2.LIZ(appWidgetKey);
        c1112940exV2.LIZIZ = new C1116140f2f(c1116520f3H, c1110470etW, null, interfaceC1116160f2h);
        return CollectionsKt__CollectionsJVMKt.listOf(new C1117000f43(new C1113350eyA(c1112940exV2)));
    }

    public static void LJ(Context context, AppWidgetKey appWidgetKey, Intent intent, TokenCert tokenCert) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(appWidgetKey, "appWidgetKey");
        Intrinsics.checkNotNullParameter(intent, "intent");
        Intrinsics.checkNotNullParameter(tokenCert, "tokenCert");
        HashMap map = new HashMap();
        map.put("install_name", appWidgetKey.getValue());
        WidgetServiceImpl.LJIILJJIL().LJIILIIL(intent, map);
        AppJumpEntry.startActivity(context, intent, tokenCert);
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.0f2d] */
    public static C1116120f2d LJFF(final AppWidgetKey appWidgetKey, final InterfaceC1116160f2h interfaceC1116160f2h, final C1110470etW guideConfig, final String str, final boolean z) {
        Intrinsics.checkNotNullParameter(guideConfig, "guideConfig");
        Intrinsics.checkNotNullParameter(appWidgetKey, "appWidgetKey");
        return new InterfaceC1112950exW() { // from class: X.0f2d
            @Override // X.InterfaceC1112950exW
            public final void LJ() {
            }

            @Override // X.InterfaceC1112950exW
            public final void LJFF(Bundle bundle) {
            }

            @Override // X.InterfaceC1112950exW
            public final void LJI() {
            }

            @Override // X.InterfaceC1112950exW
            public final void onFailed() {
            }

            @Override // X.InterfaceC1112950exW
            public final void LIZ(Bundle bundle) {
                InterfaceC1112950exW interfaceC1112950exW;
                Bundle bundleLIZJ = C1116340f2z.LIZJ(bundle, str, true);
                C1110470etW c1110470etW = guideConfig;
                if (c1110470etW != null && (interfaceC1112950exW = c1110470etW.LIZJ) != null) {
                    interfaceC1112950exW.LIZ(bundleLIZJ);
                }
                InterfaceC1116160f2h interfaceC1116160f2h2 = interfaceC1116160f2h;
                if (interfaceC1116160f2h2 != null) {
                    interfaceC1116160f2h2.LIZ(bundleLIZJ);
                }
            }

            @Override // X.InterfaceC1112950exW
            public final void LIZJ(Bundle bundle) {
                InterfaceC1112950exW interfaceC1112950exW;
                Bundle bundleLIZJ = C1116340f2z.LIZJ(bundle, str, true);
                C1110470etW c1110470etW = guideConfig;
                if (c1110470etW != null && (interfaceC1112950exW = c1110470etW.LIZJ) != null) {
                    interfaceC1112950exW.LIZJ(bundleLIZJ);
                }
                InterfaceC1116160f2h interfaceC1116160f2h2 = interfaceC1116160f2h;
                if (interfaceC1116160f2h2 != null) {
                    interfaceC1116160f2h2.onCancel();
                }
            }

            @Override // X.InterfaceC1112950exW
            public final void LIZLLL(Bundle bundle) {
                InterfaceC1112950exW interfaceC1112950exW;
                Bundle bundleLIZJ = C1116340f2z.LIZJ(bundle, str, true);
                C1110470etW c1110470etW = guideConfig;
                if (c1110470etW != null && (interfaceC1112950exW = c1110470etW.LIZJ) != null) {
                    interfaceC1112950exW.LIZLLL(bundleLIZJ);
                }
                InterfaceC1116160f2h interfaceC1116160f2h2 = interfaceC1116160f2h;
                if (interfaceC1116160f2h2 != null) {
                    interfaceC1116160f2h2.onClickClose();
                }
            }

            @Override // X.InterfaceC1112950exW
            public final void LIZIZ(Bundle bundle) {
                Activity validTopActivity;
                InterfaceC1112950exW interfaceC1112950exW;
                Bundle bundleLIZJ = C1116340f2z.LIZJ(bundle, str, true);
                C1110470etW c1110470etW = guideConfig;
                if (c1110470etW != null && (interfaceC1112950exW = c1110470etW.LIZJ) != null) {
                    interfaceC1112950exW.LIZIZ(bundleLIZJ);
                }
                if (z && (validTopActivity = ActivityStack.getValidTopActivity()) != null) {
                    C1116340f2z.LIZIZ(validTopActivity, appWidgetKey);
                }
                InterfaceC1116160f2h interfaceC1116160f2h2 = interfaceC1116160f2h;
                if (interfaceC1116160f2h2 != null) {
                    interfaceC1116160f2h2.LIZIZ(bundleLIZJ);
                }
            }
        };
    }
}
