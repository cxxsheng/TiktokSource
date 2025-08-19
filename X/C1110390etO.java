package X;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import com.bytedance.android.ug.expore.widget.WidgetServiceImpl;
import com.bytedance.android.ug.legacy.api.desktopguide.DesktopRequestData;
import com.bytedance.android.ug.legacy.api.desktopguide.listener.IDesktopInstallListener;
import com.bytedance.android.ug.legacy.desktopguide.mob.DesktopAppGuideMidType;
import com.bytedance.android.ug.legacy.desktopguide.mob.DesktopAppInstallType;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.example.ug.explore.api.widget.AppWidgetKey;
import com.example.ug.explore.api.widget.guide.init.InitWidgetSDKUtils;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0etO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1110390etO extends AbstractC1110410etQ<C1110480etX> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1110390etO(String installStyleType) {
        super(DesktopAppInstallType.WIDGET.getType(), installStyleType);
        Intrinsics.checkNotNullParameter(installStyleType, "installStyleType");
    }

    public static void LIZJ(Bundle bundle, C1110350etK sceneInfo) {
        Intrinsics.checkNotNullParameter(sceneInfo, "sceneInfo");
        if (bundle != null) {
            String string = bundle.getString("mid_ui_type");
            if (string != null) {
                C1110200et5 c1110200et5 = sceneInfo.LJ;
                c1110200et5.getClass();
                c1110200et5.LIZIZ = string;
            }
            String string2 = bundle.getString("is_authorized_before_guide");
            if (string2 != null) {
                C1110200et5 c1110200et52 = sceneInfo.LJ;
                c1110200et52.getClass();
                c1110200et52.LIZJ = string2;
            }
        }
    }

    @Override // X.AbstractC1110410etQ
    public final C1110340etJ LIZ(C1110350etK sceneInfo, C1110340etJ desktopInstallConfig) {
        Intrinsics.checkNotNullParameter(sceneInfo, "sceneInfo");
        Intrinsics.checkNotNullParameter(desktopInstallConfig, "desktopInstallConfig");
        if (desktopInstallConfig.LIZ() != null && Intrinsics.areEqual(desktopInstallConfig.LIZJ(), this.LIZ)) {
            return new C1110340etJ() { // from class: X.0etX
            };
        }
        return new C1110340etJ() { // from class: X.0etX
        };
    }

    /* JADX WARN: Type inference failed for: r0v7, types: [X.0est] */
    @Override // X.AbstractC1110410etQ
    public final void LIZIZ(final C1110350etK sceneInfo, C1110340etJ c1110340etJ, final C1110290etE listener) {
        AppWidgetKey appWidgetKeyLIZIZ;
        final C1110480etX installConfig = (C1110480etX) c1110340etJ;
        Intrinsics.checkNotNullParameter(sceneInfo, "sceneInfo");
        Intrinsics.checkNotNullParameter(installConfig, "installConfig");
        Intrinsics.checkNotNullParameter(listener, "listener");
        Activity validTopActivity = ActivityStack.getValidTopActivity();
        if (validTopActivity != null && (appWidgetKeyLIZIZ = C1117860f5R.LIZIZ(installConfig.LIZIZ())) != null) {
            InitWidgetSDKUtils iInstallWidgetHost = InitWidgetSDKUtils.LIZ;
            Context context = AppContextManager.INSTANCE.getApplicationContext();
            Intrinsics.checkNotNullParameter(context, "context");
            if (!InitWidgetSDKUtils.LIZIZ) {
                synchronized (C1110460etV.LIZ) {
                    Intrinsics.checkNotNullParameter(iInstallWidgetHost, "iInstallWidgetHost");
                    if (!C1110460etV.LIZJ) {
                        C1110460etV.LIZIZ = iInstallWidgetHost;
                        C1110460etV.LIZLLL = context;
                        C1110460etV.LIZJ = true;
                    }
                }
                InitWidgetSDKUtils.LIZIZ = true;
            }
            String strLIZJ = installConfig.LIZJ();
            if (strLIZJ == null) {
                strLIZJ = "";
            }
            String strLIZ = installConfig.LIZ();
            if (strLIZ == null) {
                strLIZ = "";
            }
            WidgetServiceImpl.LJIILJJIL().LJIIL(validTopActivity, appWidgetKeyLIZIZ, new C1110470etW(strLIZJ, strLIZ, new InterfaceC1112950exW() { // from class: X.0est
                @Override // X.InterfaceC1112950exW
                public final void onFailed() {
                }

                @Override // X.InterfaceC1112950exW
                public final void LJ() {
                    DesktopRequestData desktopRequestData = sceneInfo.LIZLLL;
                    String str = desktopRequestData.LIZ;
                    String enterFrom = desktopRequestData.getEnterFrom();
                    String type = DesktopAppGuideMidType.WIDGET_ADD_SHORTCUT_AUTHORITY.getType();
                    String strLIZLLL = LIZLLL();
                    if (strLIZLLL == null) {
                        strLIZLLL = "";
                    }
                    String strLIZIZ = LIZIZ();
                    if (strLIZIZ == null) {
                        strLIZIZ = "";
                    }
                    String strLIZIZ2 = sceneInfo.LIZIZ.LIZIZ();
                    if (strLIZIZ2 == null) {
                        strLIZIZ2 = "";
                    }
                    C1110190et4.LJIIIIZZ(str, enterFrom, type, strLIZLLL, strLIZIZ, strLIZIZ2, IDesktopInstallListener.ShortcutClickType.CLICK_CANCEL_TYPE.getType(), null, null, sceneInfo.LJ);
                }

                @Override // X.InterfaceC1112950exW
                public final void LJI() {
                    DesktopRequestData desktopRequestData = sceneInfo.LIZLLL;
                    String str = desktopRequestData.LIZ;
                    String enterFrom = desktopRequestData.getEnterFrom();
                    String type = DesktopAppGuideMidType.WIDGET_ADD_SHORTCUT_AUTHORITY.getType();
                    String strLIZLLL = LIZLLL();
                    if (strLIZLLL == null) {
                        strLIZLLL = "";
                    }
                    String strLIZIZ = LIZIZ();
                    if (strLIZIZ == null) {
                        strLIZIZ = "";
                    }
                    String strLIZIZ2 = sceneInfo.LIZIZ.LIZIZ();
                    if (strLIZIZ2 == null) {
                        strLIZIZ2 = "";
                    }
                    C1110190et4.LJIIIIZZ(str, enterFrom, type, strLIZLLL, strLIZIZ, strLIZIZ2, IDesktopInstallListener.ShortcutClickType.CLICK_SET_TYPE.getType(), null, null, sceneInfo.LJ);
                }

                @Override // X.InterfaceC1112950exW
                public final void LIZ(Bundle bundle) {
                    C1110390etO c1110390etO = this.LIZ;
                    C1110350etK c1110350etK = sceneInfo;
                    c1110390etO.getClass();
                    C1110390etO.LIZJ(bundle, c1110350etK);
                    listener.LIZIZ(bundle);
                }

                @Override // X.InterfaceC1112950exW
                public final void LIZJ(Bundle bundle) {
                    String type;
                    if (bundle != null && !bundle.getBoolean("if_from_guide")) {
                        type = IDesktopInstallListener.WidgetAuthClickType.CLICK_CANCEL_TYPE.getType();
                    } else {
                        type = IDesktopInstallListener.WidgetGuideClickType.CLICK_CANCEL_TYPE.getType();
                    }
                    listener.LIZ(bundle, type);
                }

                @Override // X.InterfaceC1112950exW
                public final void LIZLLL(Bundle bundle) {
                    String type;
                    if (bundle != null && !bundle.getBoolean("if_from_guide")) {
                        type = IDesktopInstallListener.WidgetAuthClickType.CLICK_CLOSE_TYPE.getType();
                    } else {
                        type = IDesktopInstallListener.WidgetGuideClickType.CLICK_CLOSE_TYPE.getType();
                    }
                    listener.LIZ(bundle, type);
                }

                /* JADX WARN: Removed duplicated region for block: B:12:0x0026  */
                @Override // X.InterfaceC1112950exW
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void LIZIZ(android.os.Bundle r3) {
                    /*
                        r2 = this;
                        r1 = 1
                        if (r3 == 0) goto L26
                        java.lang.String r0 = "is_save_photo"
                        boolean r0 = r3.getBoolean(r0)
                        if (r0 != r1) goto L17
                        com.bytedance.android.ug.legacy.api.desktopguide.listener.IDesktopInstallListener$WidgetGuideClickType r0 = com.bytedance.android.ug.legacy.api.desktopguide.listener.IDesktopInstallListener.WidgetGuideClickType.CLICK_SAVE_TYPE
                        java.lang.String r1 = r0.getType()
                    L11:
                        com.bytedance.android.ug.legacy.api.desktopguide.listener.IDesktopInstallListener r0 = r3
                        r0.LIZ(r3, r1)
                        return
                    L17:
                        java.lang.String r0 = "if_from_guide"
                        boolean r0 = r3.getBoolean(r0)
                        if (r0 != 0) goto L26
                        com.bytedance.android.ug.legacy.api.desktopguide.listener.IDesktopInstallListener$WidgetAuthClickType r0 = com.bytedance.android.ug.legacy.api.desktopguide.listener.IDesktopInstallListener.WidgetAuthClickType.CLICK_INSTALL_TYPE
                        java.lang.String r1 = r0.getType()
                        goto L11
                    L26:
                        com.bytedance.android.ug.legacy.api.desktopguide.listener.IDesktopInstallListener$WidgetGuideClickType r0 = com.bytedance.android.ug.legacy.api.desktopguide.listener.IDesktopInstallListener.WidgetGuideClickType.CLICK_FINISH_TYPE
                        java.lang.String r1 = r0.getType()
                        goto L11
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C1110080est.LIZIZ(android.os.Bundle):void");
                }

                @Override // X.InterfaceC1112950exW
                public final void LJFF(Bundle bundle) {
                    String string;
                    C1110390etO c1110390etO = this.LIZ;
                    C1110350etK c1110350etK = sceneInfo;
                    c1110390etO.getClass();
                    C1110390etO.LIZJ(bundle, c1110350etK);
                    if (bundle != null) {
                        string = bundle.getString("event");
                    } else {
                        string = null;
                    }
                    String str = "";
                    if (Intrinsics.areEqual(string, "ug_desktop_client_add_success_popup_show")) {
                        DesktopRequestData desktopRequestData = sceneInfo.LIZLLL;
                        String str2 = desktopRequestData.LIZ;
                        String enterFrom = desktopRequestData.getEnterFrom();
                        String strLIZJ2 = LIZJ();
                        if (strLIZJ2 == null) {
                            strLIZJ2 = "";
                        }
                        String strLIZLLL = LIZLLL();
                        if (strLIZLLL == null) {
                            strLIZLLL = "";
                        }
                        String strLIZIZ = LIZIZ();
                        if (strLIZIZ == null) {
                            strLIZIZ = "";
                        }
                        String strLIZIZ2 = sceneInfo.LIZIZ.LIZIZ();
                        if (strLIZIZ2 != null) {
                            str = strLIZIZ2;
                        }
                        C1110190et4.LIZIZ(str2, enterFrom, strLIZJ2, strLIZLLL, strLIZIZ, str, "toast_opti");
                        return;
                    }
                    DesktopRequestData desktopRequestData2 = sceneInfo.LIZLLL;
                    String str3 = desktopRequestData2.LIZ;
                    String enterFrom2 = desktopRequestData2.getEnterFrom();
                    String type = DesktopAppGuideMidType.WIDGET_ADD_SHORTCUT_AUTHORITY.getType();
                    String strLIZLLL2 = LIZLLL();
                    if (strLIZLLL2 == null) {
                        strLIZLLL2 = "";
                    }
                    String strLIZIZ3 = LIZIZ();
                    if (strLIZIZ3 == null) {
                        strLIZIZ3 = "";
                    }
                    String strLIZIZ4 = sceneInfo.LIZIZ.LIZIZ();
                    if (strLIZIZ4 != null) {
                        str = strLIZIZ4;
                    }
                    C1110190et4.LJIIJ(str3, enterFrom2, type, strLIZLLL2, strLIZIZ3, str, null, null, sceneInfo.LJ);
                }
            }), sceneInfo.LIZLLL.LIZJ());
        }
    }
}
