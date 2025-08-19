package X;

import O.O;
import X.C1110300etF;
import Y.ACListenerS551S0100000_25;
import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import androidx.core.app.ComponentActivity;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.ug.legacy.api.desktopguide.DesktopAppManager;
import com.bytedance.android.ug.legacy.api.desktopguide.DesktopRequestData;
import com.bytedance.android.ug.legacy.api.desktopguide.SceneStrategyData;
import com.bytedance.android.ug.legacy.api.desktopguide.enums.GuideStrategyEnum;
import com.bytedance.android.ug.legacy.api.desktopguide.enums.InstallStrategyEnum;
import com.bytedance.android.ug.legacy.desktopguide.guidestrategy.CouponRetainPopupGuideGuideDialog;
import com.bytedance.android.ug.legacy.desktopguide.guidestrategy.IncentiveRewardPopupGuideDialog;
import com.bytedance.android.ug.legacy.desktopguide.guidestrategy.MediaRetainPopupGuideGuideDialog;
import com.bytedance.android.ug.legacy.desktopguide.guidestrategy.popview.ImageSnackbarGuidePopupTrigger;
import com.bytedance.android.ug.legacy.desktopguide.guidestrategy.popview.MessagePageStayTrigger;
import com.bytedance.android.ug.legacy.desktopguide.guidestrategy.popview.NearbyToHomeGuideWith5SecondDealyTrigger;
import com.bytedance.android.ug.legacy.desktopguide.mob.DesktopAppEventType;
import com.bytedance.android.ug.legacy.desktopguide.mob.DesktopAppInstallType;
import com.bytedance.android.ug.legacy.desktopguide.mob.DesktopAppTriggerType;
import com.bytedance.android.ug.legacy.desktopguide.requestmethod.DesktopAppServiceImpl;
import com.bytedance.android.ug.legacy.shortcut.IShortcutListener;
import com.bytedance.android.ug.legacy.shortcut.UgShortCutHelper;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.dialog.alert.ButtonStyleController;
import com.bytedance.dux.dialog.alert.DuxAlertDialogBuilder;
import com.bytedance.dux.image.IDuxImageLoadDelegate;
import com.bytedance.ies.popviewmanager.PopViewManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.statisticlogger.DeviceidManager;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.converter.BaseImageUrlModel;
import com.bytedance.lighten.core.listener.ImageLoadListener;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.JsonSyntaxException;
import com.google.gson.annotations.SerializedName;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.feed.alien_card.template.BusinessIdModel;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.HashMap;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS299S0300000_25;
import kotlin.jvm.internal.ALambdaS550S0200000_25;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0etz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1110760etz extends AbstractC1110790eu2 {
    public static final BusinessIdModel LJII = BusinessIdModel.UG_DESKTOP_APP_ALIEN_CARD;

    @Override // X.AbstractC1110330etI
    public final InterfaceC1110450etU LIZ() {
        return new InterfaceC1110450etU() { // from class: X.0euF
            @Override // X.InterfaceC1110450etU
            public final void LJ(DesktopRequestData desktopRequestData) {
                Intrinsics.checkNotNullParameter(desktopRequestData, "desktopRequestData");
            }

            @Override // X.InterfaceC1110450etU
            public final boolean LJFF(DesktopRequestData desktopRequestData, C1110340etJ desktopInstallConfig) {
                Intrinsics.checkNotNullParameter(desktopInstallConfig, "desktopInstallConfig");
                return false;
            }

            @Override // X.InterfaceC1110450etU
            public final void LIZIZ(C1110350etK c1110350etK, C1110520etb c1110520etb, C1110340etJ c1110340etJ) {
                C1110660etp.LIZ(c1110350etK, c1110520etb, c1110340etJ);
            }

            @Override // X.InterfaceC1110450etU
            public final View LIZJ(Context context, C1110350etK c1110350etK, C1110610etk c1110610etk) {
                C1110660etp.LIZJ(context, c1110350etK);
                return null;
            }

            @Override // X.InterfaceC1110450etU
            public final boolean LIZLLL(C1110350etK c1110350etK, C1110520etb c1110520etb, C1110340etJ c1110340etJ) {
                C1110660etp.LIZIZ(c1110350etK, c1110520etb, c1110340etJ);
                return false;
            }

            @Override // X.InterfaceC1110450etU
            public final boolean LIZ(C1110350etK sceneInfo, C1110520etb desktopGuideConfig, C1110340etJ desktopInstallConfig) {
                Intrinsics.checkNotNullParameter(sceneInfo, "sceneInfo");
                Intrinsics.checkNotNullParameter(desktopGuideConfig, "desktopGuideConfig");
                Intrinsics.checkNotNullParameter(desktopInstallConfig, "desktopInstallConfig");
                if (Math.abs(System.currentTimeMillis() - C03OR.b) >= 3000) {
                    return true;
                }
                return false;
            }
        };
    }

    public C1110760etz() {
        super("default_scene_config");
        AbstractC1110360etL<C1110620etl> abstractC1110360etL = new AbstractC1110360etL<C1110620etl>() { // from class: X.0eta
            {
                GuideStrategyEnum.ALIEN_CARD.getType();
            }

            @Override // X.AbstractC1110360etL
            public final C1110520etb LIZ(C1110350etK sceneInfo, C1110520etb desktopGuideConfig) {
                Intrinsics.checkNotNullParameter(sceneInfo, "sceneInfo");
                Intrinsics.checkNotNullParameter(desktopGuideConfig, "desktopGuideConfig");
                if (desktopGuideConfig.LIZ() != null && Intrinsics.areEqual(desktopGuideConfig.LIZIZ(), this.LIZ)) {
                    C1110520etb c1110520etb = new C1110520etb() { // from class: X.0etl

                        @SerializedName(MiPushMessage.KEY_TITLE)
                        public final String LIZJ = "";

                        @SerializedName(MiPushMessage.KEY_DESC)
                        public final String LIZLLL = "";

                        @SerializedName("guide_pic")
                        public final String LJ = "";

                        @SerializedName("left_button_text")
                        public final String LJFF = "";

                        @SerializedName("right_button_text")
                        public final String LJI = "";

                        @Override // X.C1110520etb
                        public final String toString() {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("AlienCardDesktopGuideData(title=");
                            sb.append(this.LIZJ);
                            sb.append(", description=");
                            sb.append(this.LIZLLL);
                            sb.append(", guidePic=");
                            sb.append(this.LJ);
                            sb.append(", leftButtonText=");
                            sb.append(this.LJFF);
                            sb.append(", rightButtonText=");
                            sb.append(this.LJI);
                            sb.append(") ");
                            sb.append(super.toString());
                            return StringBuilderCache.release(sb);
                        }
                    };
                    try {
                        Object objFromJson = new Gson().fromJson(desktopGuideConfig.LIZ(), C1110620etl.class);
                        Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
                        return (C1110620etl) objFromJson;
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.ug.leg.des.gui.ali18", "pagustr3d", "java/lang/Exception", ProfileManager.VERSION);
                        ALog.e(this.LIZIZ, "parseGuideStrategyData: " + e);
                        return c1110520etb;
                    }
                }
                return new C1110520etb() { // from class: X.0etl

                    @SerializedName(MiPushMessage.KEY_TITLE)
                    public final String LIZJ = "";

                    @SerializedName(MiPushMessage.KEY_DESC)
                    public final String LIZLLL = "";

                    @SerializedName("guide_pic")
                    public final String LJ = "";

                    @SerializedName("left_button_text")
                    public final String LJFF = "";

                    @SerializedName("right_button_text")
                    public final String LJI = "";

                    @Override // X.C1110520etb
                    public final String toString() {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("AlienCardDesktopGuideData(title=");
                        sb.append(this.LIZJ);
                        sb.append(", description=");
                        sb.append(this.LIZLLL);
                        sb.append(", guidePic=");
                        sb.append(this.LJ);
                        sb.append(", leftButtonText=");
                        sb.append(this.LJFF);
                        sb.append(", rightButtonText=");
                        sb.append(this.LJI);
                        sb.append(") ");
                        sb.append(super.toString());
                        return StringBuilderCache.release(sb);
                    }
                };
            }

            @Override // X.AbstractC1110360etL
            public final void LIZJ(C1110350etK sceneInfo, C1110520etb guideConfig, C1110280etD listener) throws JSONException {
                Intrinsics.checkNotNullParameter(sceneInfo, "sceneInfo");
                Intrinsics.checkNotNullParameter(guideConfig, "guideConfig");
                Intrinsics.checkNotNullParameter(listener, "listener");
                AbstractC1110330etI abstractC1110330etI = sceneInfo.LIZ;
                if (abstractC1110330etI instanceof AbstractC1110790eu2) {
                    abstractC1110330etI.getClass();
                    if (!TextUtils.isEmpty(null)) {
                        Intrinsics.checkNotNull(null);
                    }
                }
                DesktopAppServiceImpl.LJIIZILJ().LJ().LIZ(sceneInfo, listener);
            }
        };
        AbstractC1110360etL<C1110880euB> abstractC1110360etL2 = new AbstractC1110360etL<C1110880euB>() { // from class: X.0etx
            {
                GuideStrategyEnum.HALF_SCREEN.getType();
            }

            @Override // X.AbstractC1110360etL
            public final C1110520etb LIZ(C1110350etK sceneInfo, C1110520etb desktopGuideConfig) {
                Intrinsics.checkNotNullParameter(sceneInfo, "sceneInfo");
                Intrinsics.checkNotNullParameter(desktopGuideConfig, "desktopGuideConfig");
                if (desktopGuideConfig.LIZ() != null && Intrinsics.areEqual(desktopGuideConfig.LIZIZ(), this.LIZ)) {
                    C1110880euB c1110880euB = new C1110880euB();
                    try {
                        Object objFromJson = new Gson().fromJson(desktopGuideConfig.LIZ(), C1110880euB.class);
                        Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
                        c1110880euB = (C1110880euB) objFromJson;
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.ug.leg.des.gui.hal15", "pagustr3d", "java/lang/Exception", ProfileManager.VERSION);
                        ALog.e(this.LIZIZ, "parseGuideStrategyData: " + e);
                    }
                    c1110880euB.LJIIJ(null);
                    c1110880euB.LJIIJJI(null);
                    return c1110880euB;
                }
                return new C1110880euB();
            }

            @Override // X.AbstractC1110360etL
            public final void LIZJ(C1110350etK sceneInfo, C1110520etb c1110520etb, C1110280etD listener) {
                ComponentActivity componentActivity;
                C1110880euB guideConfig = (C1110880euB) c1110520etb;
                Intrinsics.checkNotNullParameter(sceneInfo, "sceneInfo");
                Intrinsics.checkNotNullParameter(guideConfig, "guideConfig");
                Intrinsics.checkNotNullParameter(listener, "listener");
                Activity topActivity = ActivityStack.getTopActivity();
                if ((topActivity instanceof FragmentActivity) && (componentActivity = (ComponentActivity) topActivity) != null) {
                    MessagePageStayTrigger messagePageStayTrigger = MessagePageStayTrigger.LIZ;
                    messagePageStayTrigger.getClass();
                    PopViewManager.LJIIIIZZ(componentActivity, new String[]{C0LNW.LIZ(messagePageStayTrigger)}, new ALambdaS550S0200000_25(guideConfig, listener, 8));
                    PopViewManager.LJIIJJI(C112K.LIZ(C112J.LIZJ, componentActivity, componentActivity), messagePageStayTrigger);
                }
            }
        };
        AbstractC1110360etL<C1110880euB> abstractC1110360etL3 = new AbstractC1110360etL<C1110880euB>() { // from class: X.0ety
            {
                GuideStrategyEnum.INCENTIVE_HALF_SCREEN.getType();
            }

            @Override // X.AbstractC1110360etL
            public final C1110520etb LIZ(C1110350etK sceneInfo, C1110520etb desktopGuideConfig) {
                Intrinsics.checkNotNullParameter(sceneInfo, "sceneInfo");
                Intrinsics.checkNotNullParameter(desktopGuideConfig, "desktopGuideConfig");
                if (desktopGuideConfig.LIZ() != null && Intrinsics.areEqual(desktopGuideConfig.LIZIZ(), this.LIZ)) {
                    Object c1110880euB = new C1110880euB();
                    try {
                        Object objFromJson = new Gson().fromJson(desktopGuideConfig.LIZ(), C1110880euB.class);
                        Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
                        c1110880euB = objFromJson;
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.ug.leg.des.gui.inc27", "pagustr3d", "java/lang/Exception", ProfileManager.VERSION);
                        String str = this.LIZIZ;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("parseGuideStrategyData: ");
                        sb.append(e);
                        ALog.e(str, StringBuilderCache.release(sb));
                    }
                    JSONObject jSONObject = sceneInfo.LIZLLL.LJI;
                    if (jSONObject != null) {
                        C1110880euB c1110880euB2 = (C1110880euB) c1110880euB;
                        String strLJIIIIZZ = c1110880euB2.LJIIIIZZ();
                        String str2 = "";
                        if (strLJIIIIZZ == null) {
                            strLJIIIIZZ = "";
                        }
                        c1110880euB2.LJIIL(jSONObject.optString("right_button_text", strLJIIIIZZ));
                        String strLJI = c1110880euB2.LJI();
                        if (strLJI == null) {
                            strLJI = "";
                        }
                        c1110880euB2.LJIIJ(jSONObject.optString("right_button_badges", strLJI));
                        String strLJII = c1110880euB2.LJII();
                        if (strLJII != null) {
                            str2 = strLJII;
                        }
                        c1110880euB2.LJIIJJI(jSONObject.optString("right_button_icon", str2));
                    }
                    C1110880euB c1110880euB3 = (C1110880euB) c1110880euB;
                    C1111090euW.LIZIZ(c1110880euB3.LJII());
                    return c1110880euB3;
                }
                return new C1110880euB();
            }

            @Override // X.AbstractC1110360etL
            public final void LIZJ(C1110350etK sceneInfo, C1110520etb c1110520etb, C1110280etD listener) {
                ComponentActivity componentActivity;
                C1110880euB guideConfig = (C1110880euB) c1110520etb;
                Intrinsics.checkNotNullParameter(sceneInfo, "sceneInfo");
                Intrinsics.checkNotNullParameter(guideConfig, "guideConfig");
                Intrinsics.checkNotNullParameter(listener, "listener");
                Activity topActivity = ActivityStack.getTopActivity();
                if ((topActivity instanceof FragmentActivity) && (componentActivity = (ComponentActivity) topActivity) != null) {
                    MessagePageStayTrigger messagePageStayTrigger = MessagePageStayTrigger.LIZ;
                    messagePageStayTrigger.getClass();
                    PopViewManager.LJIIIIZZ(componentActivity, new String[]{C0LNW.LIZ(messagePageStayTrigger)}, new ALambdaS550S0200000_25(guideConfig, listener, 9));
                    PopViewManager.LJIIJJI(C112K.LIZ(C112J.LIZJ, componentActivity, componentActivity), messagePageStayTrigger);
                }
            }
        };
        C1110860eu9 c1110860eu9 = new C1110860eu9();
        AbstractC1110360etL<C1110930euG> abstractC1110360etL4 = new AbstractC1110360etL<C1110930euG>() { // from class: X.0eu4
            {
                GuideStrategyEnum.SNACKBAR.getType();
            }

            @Override // X.AbstractC1110360etL
            public final C1110520etb LIZ(C1110350etK sceneInfo, C1110520etb desktopGuideConfig) {
                Intrinsics.checkNotNullParameter(sceneInfo, "sceneInfo");
                Intrinsics.checkNotNullParameter(desktopGuideConfig, "desktopGuideConfig");
                if (desktopGuideConfig.LIZ() != null && Intrinsics.areEqual(desktopGuideConfig.LIZIZ(), this.LIZ)) {
                    C1110930euG c1110930euG = new C1110930euG();
                    try {
                        Object objFromJson = new Gson().fromJson(desktopGuideConfig.LIZ(), C1110930euG.class);
                        Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
                        return (C1110930euG) objFromJson;
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.ug.leg.des.gui.sna1", "pagustr3d", "java/lang/Exception", ProfileManager.VERSION);
                        ALog.e(this.LIZIZ, "parseGuideStrategyData: " + e);
                        return c1110930euG;
                    }
                }
                return new C1110930euG();
            }

            @Override // X.AbstractC1110360etL
            public final void LIZJ(C1110350etK sceneInfo, C1110520etb c1110520etb, C1110280etD listener) {
                ComponentActivity componentActivity;
                Bundle bundle;
                int i;
                C1110930euG guideConfig = (C1110930euG) c1110520etb;
                Intrinsics.checkNotNullParameter(sceneInfo, "sceneInfo");
                Intrinsics.checkNotNullParameter(guideConfig, "guideConfig");
                Intrinsics.checkNotNullParameter(listener, "listener");
                Activity topActivity = ActivityStack.getTopActivity();
                AbstractC1110790eu2 abstractC1110790eu2 = null;
                if ((topActivity instanceof FragmentActivity) && (componentActivity = (ComponentActivity) topActivity) != null) {
                    C112J c112jLIZ = C112K.LIZ(C112J.LIZJ, componentActivity, componentActivity);
                    String str = sceneInfo.LIZLLL.LIZ;
                    DesktopAppManager.INSTANCE.getClass();
                    AbstractC1110330etI abstractC1110330etILJII = DesktopAppManager.LJII(str);
                    if (abstractC1110330etILJII instanceof AbstractC1110790eu2) {
                        abstractC1110790eu2 = (AbstractC1110790eu2) abstractC1110330etILJII;
                    }
                    if (abstractC1110790eu2 != null && (bundle = abstractC1110790eu2.LJI) != null && (i = bundle.getInt("snackbar_guide_pic_res_id", 0)) != 0) {
                        guideConfig.LJIIIZ(Integer.valueOf(i));
                        String str2 = this.LIZIZ;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("injectGuidePicResId ");
                        sb.append(str);
                        sb.append(' ');
                        sb.append(i);
                        ALog.d(str2, StringBuilderCache.release(sb));
                    }
                    NearbyToHomeGuideWith5SecondDealyTrigger nearbyToHomeGuideWith5SecondDealyTrigger = NearbyToHomeGuideWith5SecondDealyTrigger.LIZ;
                    nearbyToHomeGuideWith5SecondDealyTrigger.getClass();
                    PopViewManager.LJIIIIZZ(componentActivity, new String[]{C0LNW.LIZ(nearbyToHomeGuideWith5SecondDealyTrigger)}, new ALambdaS299S0300000_25(sceneInfo, guideConfig, listener, 3));
                    PopViewManager.LJIIJJI(c112jLIZ, nearbyToHomeGuideWith5SecondDealyTrigger);
                }
            }
        };
        final String type = GuideStrategyEnum.NONE_GUIDE.getType();
        AbstractC1110360etL<C1110520etb> abstractC1110360etL5 = new AbstractC1110360etL<C1110520etb>(type) { // from class: X.0etP
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(type);
                Intrinsics.checkNotNullParameter(type, "guideStyle");
            }

            @Override // X.AbstractC1110360etL
            public final void LIZIZ(SceneStrategyData sceneStrategyData) {
                String strLIZ;
                C1110340etJ c1110340etJLIZIZ;
                Intrinsics.checkNotNullParameter(sceneStrategyData, "sceneStrategyData");
                C1116350f30 c1116350f30 = new C1116350f30();
                try {
                    Gson gson = new Gson();
                    C1110030eso c1110030esoLIZ = sceneStrategyData.LIZ();
                    if (c1110030esoLIZ == null || (c1110340etJLIZIZ = c1110030esoLIZ.LIZIZ()) == null || (strLIZ = c1110340etJLIZIZ.LIZ()) == null) {
                        strLIZ = "";
                    }
                    Object objFromJson = gson.fromJson(strLIZ, C1116350f30.class);
                    Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
                    c1116350f30 = (C1116350f30) objFromJson;
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.ug.leg.des.gui.emp1", "preres2", "java/lang/Exception", ProfileManager.VERSION);
                    ALog.e("EmptyDesktopGuideStrategy", O.C("parseInstallStrategyData: ", e.getMessage()));
                }
                if (c1116350f30 != null) {
                    try {
                        String strLJIIL = c1116350f30.LJIIL();
                        if (strLJIIL != null) {
                            C1111090euW.LIZIZ(strLJIIL);
                        }
                    } catch (Exception e2) {
                        CatcherTrace.reportThrowable(e2, "c.b.a.ug.leg.des.gui.emp1", "prewidviorpic1res2", "java/lang/Exception", ProfileManager.VERSION);
                        ALog.e("EmptyDesktopGuideStrategy", O.C("preloadWidgetVideoOrPictureResource: ", e2.getMessage()));
                    }
                }
            }

            @Override // X.AbstractC1110360etL
            public final C1110520etb LIZ(C1110350etK sceneInfo, C1110520etb desktopGuideConfig) {
                Intrinsics.checkNotNullParameter(sceneInfo, "sceneInfo");
                Intrinsics.checkNotNullParameter(desktopGuideConfig, "desktopGuideConfig");
                return new C1110520etb();
            }

            @Override // X.AbstractC1110360etL
            public final void LIZJ(C1110350etK sceneInfo, C1110520etb guideConfig, C1110280etD listener) {
                Intrinsics.checkNotNullParameter(sceneInfo, "sceneInfo");
                Intrinsics.checkNotNullParameter(guideConfig, "guideConfig");
                Intrinsics.checkNotNullParameter(listener, "listener");
                listener.onGuideShow();
                listener.LIZ("install");
            }
        };
        final String type2 = GuideStrategyEnum.MID_SNACK_BAR.getType();
        AbstractC1110360etL<C1110520etb> abstractC1110360etL6 = new AbstractC1110360etL<C1110520etb>(type2) { // from class: X.0etP
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(type2);
                Intrinsics.checkNotNullParameter(type2, "guideStyle");
            }

            @Override // X.AbstractC1110360etL
            public final void LIZIZ(SceneStrategyData sceneStrategyData) {
                String strLIZ;
                C1110340etJ c1110340etJLIZIZ;
                Intrinsics.checkNotNullParameter(sceneStrategyData, "sceneStrategyData");
                C1116350f30 c1116350f30 = new C1116350f30();
                try {
                    Gson gson = new Gson();
                    C1110030eso c1110030esoLIZ = sceneStrategyData.LIZ();
                    if (c1110030esoLIZ == null || (c1110340etJLIZIZ = c1110030esoLIZ.LIZIZ()) == null || (strLIZ = c1110340etJLIZIZ.LIZ()) == null) {
                        strLIZ = "";
                    }
                    Object objFromJson = gson.fromJson(strLIZ, C1116350f30.class);
                    Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
                    c1116350f30 = (C1116350f30) objFromJson;
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.ug.leg.des.gui.emp1", "preres2", "java/lang/Exception", ProfileManager.VERSION);
                    ALog.e("EmptyDesktopGuideStrategy", O.C("parseInstallStrategyData: ", e.getMessage()));
                }
                if (c1116350f30 != null) {
                    try {
                        String strLJIIL = c1116350f30.LJIIL();
                        if (strLJIIL != null) {
                            C1111090euW.LIZIZ(strLJIIL);
                        }
                    } catch (Exception e2) {
                        CatcherTrace.reportThrowable(e2, "c.b.a.ug.leg.des.gui.emp1", "prewidviorpic1res2", "java/lang/Exception", ProfileManager.VERSION);
                        ALog.e("EmptyDesktopGuideStrategy", O.C("preloadWidgetVideoOrPictureResource: ", e2.getMessage()));
                    }
                }
            }

            @Override // X.AbstractC1110360etL
            public final C1110520etb LIZ(C1110350etK sceneInfo, C1110520etb desktopGuideConfig) {
                Intrinsics.checkNotNullParameter(sceneInfo, "sceneInfo");
                Intrinsics.checkNotNullParameter(desktopGuideConfig, "desktopGuideConfig");
                return new C1110520etb();
            }

            @Override // X.AbstractC1110360etL
            public final void LIZJ(C1110350etK sceneInfo, C1110520etb guideConfig, C1110280etD listener) {
                Intrinsics.checkNotNullParameter(sceneInfo, "sceneInfo");
                Intrinsics.checkNotNullParameter(guideConfig, "guideConfig");
                Intrinsics.checkNotNullParameter(listener, "listener");
                listener.onGuideShow();
                listener.LIZ("install");
            }
        };
        final String type3 = GuideStrategyEnum.BUSINESS_UI_GUIDE.getType();
        AbstractC1110360etL<C1110520etb> abstractC1110360etL7 = new AbstractC1110360etL<C1110520etb>(type3) { // from class: X.0etP
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(type3);
                Intrinsics.checkNotNullParameter(type3, "guideStyle");
            }

            @Override // X.AbstractC1110360etL
            public final void LIZIZ(SceneStrategyData sceneStrategyData) {
                String strLIZ;
                C1110340etJ c1110340etJLIZIZ;
                Intrinsics.checkNotNullParameter(sceneStrategyData, "sceneStrategyData");
                C1116350f30 c1116350f30 = new C1116350f30();
                try {
                    Gson gson = new Gson();
                    C1110030eso c1110030esoLIZ = sceneStrategyData.LIZ();
                    if (c1110030esoLIZ == null || (c1110340etJLIZIZ = c1110030esoLIZ.LIZIZ()) == null || (strLIZ = c1110340etJLIZIZ.LIZ()) == null) {
                        strLIZ = "";
                    }
                    Object objFromJson = gson.fromJson(strLIZ, C1116350f30.class);
                    Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
                    c1116350f30 = (C1116350f30) objFromJson;
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.ug.leg.des.gui.emp1", "preres2", "java/lang/Exception", ProfileManager.VERSION);
                    ALog.e("EmptyDesktopGuideStrategy", O.C("parseInstallStrategyData: ", e.getMessage()));
                }
                if (c1116350f30 != null) {
                    try {
                        String strLJIIL = c1116350f30.LJIIL();
                        if (strLJIIL != null) {
                            C1111090euW.LIZIZ(strLJIIL);
                        }
                    } catch (Exception e2) {
                        CatcherTrace.reportThrowable(e2, "c.b.a.ug.leg.des.gui.emp1", "prewidviorpic1res2", "java/lang/Exception", ProfileManager.VERSION);
                        ALog.e("EmptyDesktopGuideStrategy", O.C("preloadWidgetVideoOrPictureResource: ", e2.getMessage()));
                    }
                }
            }

            @Override // X.AbstractC1110360etL
            public final C1110520etb LIZ(C1110350etK sceneInfo, C1110520etb desktopGuideConfig) {
                Intrinsics.checkNotNullParameter(sceneInfo, "sceneInfo");
                Intrinsics.checkNotNullParameter(desktopGuideConfig, "desktopGuideConfig");
                return new C1110520etb();
            }

            @Override // X.AbstractC1110360etL
            public final void LIZJ(C1110350etK sceneInfo, C1110520etb guideConfig, C1110280etD listener) {
                Intrinsics.checkNotNullParameter(sceneInfo, "sceneInfo");
                Intrinsics.checkNotNullParameter(guideConfig, "guideConfig");
                Intrinsics.checkNotNullParameter(listener, "listener");
                listener.onGuideShow();
                listener.LIZ("install");
            }
        };
        AbstractC1110360etL<C1110910euE> abstractC1110360etL8 = new AbstractC1110360etL<C1110910euE>() { // from class: X.0eu5
            {
                GuideStrategyEnum.RETAIN_POPUP.getType();
            }

            @Override // X.AbstractC1110360etL
            public final C1110520etb LIZ(C1110350etK sceneInfo, C1110520etb desktopGuideConfig) {
                Intrinsics.checkNotNullParameter(sceneInfo, "sceneInfo");
                Intrinsics.checkNotNullParameter(desktopGuideConfig, "desktopGuideConfig");
                if (desktopGuideConfig.LIZ() != null && Intrinsics.areEqual(desktopGuideConfig.LIZIZ(), this.LIZ)) {
                    C1110910euE c1110910euE = new C1110910euE();
                    try {
                        Object objFromJson = new Gson().fromJson(desktopGuideConfig.LIZ(), C1110910euE.class);
                        Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
                        return (C1110910euE) objFromJson;
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.ug.leg.des.gui.liv236", "pagustr3d", "java/lang/Exception", ProfileManager.VERSION);
                        ALog.e(this.LIZIZ, "parseGuideStrategyData: " + e);
                        return c1110910euE;
                    }
                }
                return new C1110910euE();
            }

            @Override // X.AbstractC1110360etL
            public final void LIZJ(C1110350etK sceneInfo, C1110520etb c1110520etb, C1110280etD listener) {
                final FragmentActivity fragmentActivity;
                FragmentActivity fragmentActivity2;
                C1110910euE guideConfig = (C1110910euE) c1110520etb;
                Intrinsics.checkNotNullParameter(sceneInfo, "sceneInfo");
                Intrinsics.checkNotNullParameter(guideConfig, "guideConfig");
                Intrinsics.checkNotNullParameter(listener, "listener");
                Activity topActivity = ActivityStack.getTopActivity();
                if ((topActivity instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) topActivity) != null) {
                    try {
                        if (C0O43.LIZ()) {
                            Activity topActivity2 = ActivityStack.getTopActivity();
                            if ((topActivity2 instanceof FragmentActivity) && (fragmentActivity2 = (FragmentActivity) topActivity2) != null && !fragmentActivity2.getSupportFragmentManager().isStateSaved()) {
                                C1110560etf c1110560etf = (C1110560etf) GsonProtectorUtils.fromJson(new Gson(), FormatExtensionKtKt.toJSONString(guideConfig), C1110560etf.class);
                                C1110590eti c1110590eti = MediaRetainPopupGuideGuideDialog.Companion;
                                Intrinsics.checkNotNull(c1110560etf);
                                c1110590eti.getClass();
                                C1110590eti.LIZ(fragmentActivity2, c1110560etf, listener);
                                return;
                            }
                        }
                    } catch (JsonSyntaxException e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.ug.leg.des.gui.liv236", "adjact2buttlef", "com/google/gson/JsonSyntaxException", ProfileManager.VERSION);
                        ALog.e(this.LIZIZ, "parseGuideStrategyData: " + e);
                    }
                    DuxAlertDialogBuilder duxAlertDialogBuilder = new DuxAlertDialogBuilder(fragmentActivity);
                    duxAlertDialogBuilder.title(guideConfig.LJII());
                    duxAlertDialogBuilder.message(guideConfig.LIZLLL());
                    String strLJ = guideConfig.LJ();
                    String str = "";
                    if (strLJ == null) {
                        strLJ = "";
                    }
                    duxAlertDialogBuilder.banner(strLJ, new IDuxImageLoadDelegate() { // from class: X.08cL
                        @Override // com.bytedance.dux.image.IDuxImageLoadDelegate
                        public final void load(final ImageView imageView, String url) {
                            Intrinsics.checkNotNullParameter(imageView, "imageView");
                            Intrinsics.checkNotNullParameter(url, "url");
                            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(new BaseImageUrlModel(CollectionsKt__CollectionsKt.arrayListOf(url)));
                            lightenImageRequestBuilderLoad.with(fragmentActivity);
                            lightenImageRequestBuilderLoad.loadBitmap(new ImageLoadListener() { // from class: X.08cM
                                @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                                public final void onCanceled() {
                                }

                                @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                                public final void onFailed(Throwable th) {
                                }

                                @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                                public final void onProgress(float f) {
                                }

                                @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                                public final void onCompleted(Bitmap bitmap) {
                                    C1275970jCS.LIZ(bitmap);
                                    if (bitmap != null) {
                                        imageView.setImageBitmap(bitmap);
                                    }
                                }
                            });
                        }
                    });
                    String strLJI = guideConfig.LJI();
                    if (strLJI == null) {
                        strLJI = "";
                    }
                    DuxAlertDialogBuilder.positiveButton$default(duxAlertDialogBuilder, strLJI, new ACListenerS551S0100000_25(listener, 1), (ButtonStyleController.TextColorType) null, 4, (Object) null);
                    String strLJFF = guideConfig.LJFF();
                    if (strLJFF != null) {
                        str = strLJFF;
                    }
                    DuxAlertDialogBuilder.negativeButton$default(duxAlertDialogBuilder, str, new ACListenerS551S0100000_25(listener, 2), (ButtonStyleController.TextColorType) null, 4, (Object) null);
                    duxAlertDialogBuilder.show();
                    listener.onGuideShow();
                }
            }
        };
        AbstractC1110360etL<C1110600etj> abstractC1110360etL9 = new AbstractC1110360etL<C1110600etj>() { // from class: X.0etg
            {
                GuideStrategyEnum.MEDIA_HALF_SCREEN.getType();
            }

            @Override // X.AbstractC1110360etL
            public final void LIZIZ(SceneStrategyData sceneStrategyData) {
                C1110520etb c1110520etbLIZ;
                Intrinsics.checkNotNullParameter(sceneStrategyData, "sceneStrategyData");
                C1110030eso c1110030esoLIZ = sceneStrategyData.LIZ();
                if (c1110030esoLIZ != null && (c1110520etbLIZ = c1110030esoLIZ.LIZ()) != null) {
                    C1110420etR c1110420etR = new C1110420etR();
                    C1110520etb c1110520etb = new C1110520etb();
                    C1110340etJ c1110340etJ = new C1110340etJ();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Default_");
                    String strTryGetDeviceId = DeviceidManager.INSTANCE.tryGetDeviceId();
                    if (strTryGetDeviceId == null) {
                        strTryGetDeviceId = "empty";
                    }
                    sb.append(strTryGetDeviceId);
                    sb.append('_');
                    sb.append(System.currentTimeMillis());
                    C1110600etj c1110600etjLIZ = LIZ(new C1110350etK(c1110420etR, c1110520etb, c1110340etJ, new DesktopRequestData("", "", "none_guide", "", "0", StringBuilderCache.release(sb), null)), c1110520etbLIZ);
                    if (StringExtKt.isNotNullOrEmpty(c1110600etjLIZ.LJFF())) {
                        C01VX.LIZ().getPreLoader().preload(CollectionsKt__CollectionsJVMKt.listOf(c1110600etjLIZ.LJII()), 1024);
                    }
                }
            }

            @Override // X.AbstractC1110360etL
            /* renamed from: LIZLLL, reason: merged with bridge method [inline-methods] */
            public final C1110600etj LIZ(C1110350etK sceneInfo, C1110520etb desktopGuideConfig) {
                Intrinsics.checkNotNullParameter(sceneInfo, "sceneInfo");
                Intrinsics.checkNotNullParameter(desktopGuideConfig, "desktopGuideConfig");
                if (desktopGuideConfig.LIZ() != null && Intrinsics.areEqual(desktopGuideConfig.LIZIZ(), this.LIZ)) {
                    Object c1110600etj = new C1110600etj();
                    try {
                        Object objFromJson = new Gson().fromJson(desktopGuideConfig.LIZ(), C1110600etj.class);
                        Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
                        c1110600etj = objFromJson;
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.ug.leg.des.gui.med48", "pagustr3d", "java/lang/Exception", ProfileManager.VERSION);
                        String str = this.LIZIZ;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("parseGuideStrategyData: ");
                        sb.append(e);
                        ALog.e(str, StringBuilderCache.release(sb));
                    }
                    JSONObject jSONObject = sceneInfo.LIZLLL.LJI;
                    if (jSONObject != null) {
                        C1110600etj c1110600etj2 = (C1110600etj) c1110600etj;
                        String strLJIIJ = c1110600etj2.LJIIJ();
                        String str2 = "";
                        if (strLJIIJ == null) {
                            strLJIIJ = "";
                        }
                        c1110600etj2.LJIILLIIL(jSONObject.optString("right_button_text", strLJIIJ));
                        String strLJFF = c1110600etj2.LJFF();
                        if (strLJFF == null) {
                            strLJFF = "";
                        }
                        c1110600etj2.LJIILJJIL(jSONObject.optString("guide_resource", strLJFF));
                        String strLJIIJJI = c1110600etj2.LJIIJJI();
                        if (strLJIIJJI == null) {
                            strLJIIJJI = "";
                        }
                        c1110600etj2.LJIIZILJ(jSONObject.optString(MiPushMessage.KEY_TITLE, strLJIIJJI));
                        String strLIZLLL = c1110600etj2.LIZLLL();
                        if (strLIZLLL != null) {
                            str2 = strLIZLLL;
                        }
                        c1110600etj2.LJIIL(jSONObject.optString(MiPushMessage.KEY_DESC, str2));
                    }
                    return (C1110600etj) c1110600etj;
                }
                return new C1110600etj();
            }

            @Override // X.AbstractC1110360etL
            public final void LIZJ(C1110350etK sceneInfo, C1110520etb c1110520etb, C1110280etD listener) {
                ComponentActivity componentActivity;
                C1110600etj guideConfig = (C1110600etj) c1110520etb;
                Intrinsics.checkNotNullParameter(sceneInfo, "sceneInfo");
                Intrinsics.checkNotNullParameter(guideConfig, "guideConfig");
                Intrinsics.checkNotNullParameter(listener, "listener");
                Activity topActivity = ActivityStack.getTopActivity();
                if ((topActivity instanceof FragmentActivity) && (componentActivity = (ComponentActivity) topActivity) != null) {
                    MessagePageStayTrigger messagePageStayTrigger = MessagePageStayTrigger.LIZ;
                    messagePageStayTrigger.getClass();
                    PopViewManager.LJIIIIZZ(componentActivity, new String[]{C0LNW.LIZ(messagePageStayTrigger)}, new ALambdaS550S0200000_25(guideConfig, listener, 11));
                    PopViewManager.LJIIJJI(C112K.LIZ(C112J.LIZJ, componentActivity, componentActivity), messagePageStayTrigger);
                }
            }
        };
        AbstractC1110360etL<C1110560etf> abstractC1110360etL10 = new AbstractC1110360etL<C1110560etf>() { // from class: X.0ete
            {
                GuideStrategyEnum.MEDIA_RETAIN_POPUP.getType();
            }

            @Override // X.AbstractC1110360etL
            public final void LIZIZ(SceneStrategyData sceneStrategyData) {
                C1110520etb c1110520etbLIZ;
                Intrinsics.checkNotNullParameter(sceneStrategyData, "sceneStrategyData");
                C1110030eso c1110030esoLIZ = sceneStrategyData.LIZ();
                if (c1110030esoLIZ != null && (c1110520etbLIZ = c1110030esoLIZ.LIZ()) != null) {
                    C1110420etR c1110420etR = new C1110420etR();
                    C1110520etb c1110520etb = new C1110520etb();
                    C1110340etJ c1110340etJ = new C1110340etJ();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Default_");
                    String strTryGetDeviceId = DeviceidManager.INSTANCE.tryGetDeviceId();
                    if (strTryGetDeviceId == null) {
                        strTryGetDeviceId = "empty";
                    }
                    sb.append(strTryGetDeviceId);
                    sb.append('_');
                    sb.append(System.currentTimeMillis());
                    C01VX.LIZ().getPreLoader().preload(CollectionsKt__CollectionsJVMKt.listOf(LIZ(new C1110350etK(c1110420etR, c1110520etb, c1110340etJ, new DesktopRequestData("", "", "none_guide", "", "0", StringBuilderCache.release(sb), null)), c1110520etbLIZ).LJII()), 1024);
                }
            }

            /* JADX WARN: Type inference failed for: r0v3, types: [X.0etf] */
            /* JADX WARN: Type inference failed for: r5v0, types: [X.0etf] */
            @Override // X.AbstractC1110360etL
            /* renamed from: LIZLLL, reason: merged with bridge method [inline-methods] */
            public final C1110560etf LIZ(C1110350etK sceneInfo, C1110520etb desktopGuideConfig) {
                Intrinsics.checkNotNullParameter(sceneInfo, "sceneInfo");
                Intrinsics.checkNotNullParameter(desktopGuideConfig, "desktopGuideConfig");
                if (desktopGuideConfig.LIZ() != null && Intrinsics.areEqual(desktopGuideConfig.LIZIZ(), this.LIZ)) {
                    ?? r5 = new C1110600etj() { // from class: X.0etf
                    };
                    try {
                        Object objFromJson = new Gson().fromJson(desktopGuideConfig.LIZ(), C1110560etf.class);
                        Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
                        return (C1110560etf) objFromJson;
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.ug.leg.des.gui.med40", "pagustr3d", "java/lang/Exception", ProfileManager.VERSION);
                        ALog.e(this.LIZIZ, "parseGuideStrategyData: " + e);
                        return r5;
                    }
                }
                return new C1110600etj() { // from class: X.0etf
                };
            }

            @Override // X.AbstractC1110360etL
            public final void LIZJ(C1110350etK sceneInfo, C1110520etb c1110520etb, C1110280etD listener) {
                FragmentActivity fragmentActivity;
                C1110560etf guideConfig = (C1110560etf) c1110520etb;
                Intrinsics.checkNotNullParameter(sceneInfo, "sceneInfo");
                Intrinsics.checkNotNullParameter(guideConfig, "guideConfig");
                Intrinsics.checkNotNullParameter(listener, "listener");
                Activity topActivity = ActivityStack.getTopActivity();
                if ((topActivity instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) topActivity) != null && !fragmentActivity.getSupportFragmentManager().isStateSaved()) {
                    MediaRetainPopupGuideGuideDialog.Companion.getClass();
                    C1110590eti.LIZ(fragmentActivity, guideConfig, listener);
                }
            }
        };
        AbstractC1110360etL<C1110900euD> abstractC1110360etL11 = new AbstractC1110360etL<C1110900euD>() { // from class: X.0eu3
            {
                GuideStrategyEnum.COUPON_HALF_SCREEN.getType();
            }

            @Override // X.AbstractC1110360etL
            public final C1110520etb LIZ(C1110350etK sceneInfo, C1110520etb desktopGuideConfig) {
                Object obj;
                Intrinsics.checkNotNullParameter(sceneInfo, "sceneInfo");
                Intrinsics.checkNotNullParameter(desktopGuideConfig, "desktopGuideConfig");
                if (desktopGuideConfig.LIZ() != null && Intrinsics.areEqual(desktopGuideConfig.LIZIZ(), this.LIZ)) {
                    Object c1110900euD = new C1110900euD();
                    try {
                        Object objFromJson = new Gson().fromJson(desktopGuideConfig.LIZ(), C1110900euD.class);
                        Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
                        try {
                            JSONObject jSONObject = sceneInfo.LIZLLL.LJI;
                            obj = objFromJson;
                            if (jSONObject != null) {
                                C1110900euD c1110900euD2 = (C1110900euD) objFromJson;
                                String strLJFF = ((C1110900euD) objFromJson).LJFF();
                                String str = "";
                                if (strLJFF == null) {
                                    strLJFF = "";
                                }
                                c1110900euD2.LJIIL(jSONObject.optString("coupon_value", strLJFF));
                                C1110900euD c1110900euD3 = (C1110900euD) objFromJson;
                                String strLJ = ((C1110900euD) objFromJson).LJ();
                                if (strLJ == null) {
                                    strLJ = "";
                                }
                                c1110900euD3.LJIIJJI(jSONObject.optString("coupon_unit", strLJ));
                                C1110900euD c1110900euD4 = (C1110900euD) objFromJson;
                                String strLIZLLL = ((C1110900euD) objFromJson).LIZLLL();
                                if (strLIZLLL != null) {
                                    str = strLIZLLL;
                                }
                                c1110900euD4.LJIIJ(jSONObject.optString("coupon_desc", str));
                                obj = objFromJson;
                            }
                        } catch (Exception e) {
                            e = e;
                            c1110900euD = objFromJson;
                            CatcherTrace.reportThrowable(e, "c.b.a.ug.leg.des.gui.cou28", "pagustr3d", "java/lang/Exception", ProfileManager.VERSION);
                            String str2 = this.LIZIZ;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("parseGuideStrategyData: ");
                            sb.append(e);
                            ALog.e(str2, StringBuilderCache.release(sb));
                            obj = c1110900euD;
                            return (C1110520etb) obj;
                        }
                    } catch (Exception e2) {
                        e = e2;
                    }
                    return (C1110520etb) obj;
                }
                return new C1110900euD();
            }

            @Override // X.AbstractC1110360etL
            public final void LIZJ(C1110350etK sceneInfo, C1110520etb c1110520etb, C1110280etD listener) {
                ComponentActivity componentActivity;
                C1110900euD guideConfig = (C1110900euD) c1110520etb;
                Intrinsics.checkNotNullParameter(sceneInfo, "sceneInfo");
                Intrinsics.checkNotNullParameter(guideConfig, "guideConfig");
                Intrinsics.checkNotNullParameter(listener, "listener");
                Activity topActivity = ActivityStack.getTopActivity();
                if ((topActivity instanceof FragmentActivity) && (componentActivity = (ComponentActivity) topActivity) != null) {
                    MessagePageStayTrigger messagePageStayTrigger = MessagePageStayTrigger.LIZ;
                    messagePageStayTrigger.getClass();
                    PopViewManager.LJIIIIZZ(componentActivity, new String[]{C0LNW.LIZ(messagePageStayTrigger)}, new ALambdaS550S0200000_25(guideConfig, listener, 6));
                    PopViewManager.LJIIJJI(C112K.LIZ(C112J.LIZJ, componentActivity, componentActivity), messagePageStayTrigger);
                }
            }
        };
        AbstractC1110360etL<C1110890euC> abstractC1110360etL12 = new AbstractC1110360etL<C1110890euC>() { // from class: X.0eu7
            {
                GuideStrategyEnum.COUPON_RETAIN_POPUP.getType();
            }

            @Override // X.AbstractC1110360etL
            public final C1110520etb LIZ(C1110350etK sceneInfo, C1110520etb desktopGuideConfig) {
                Object obj;
                Intrinsics.checkNotNullParameter(sceneInfo, "sceneInfo");
                Intrinsics.checkNotNullParameter(desktopGuideConfig, "desktopGuideConfig");
                if (desktopGuideConfig.LIZ() != null && Intrinsics.areEqual(desktopGuideConfig.LIZIZ(), this.LIZ)) {
                    Object c1110890euC = new C1110890euC();
                    try {
                        Object objFromJson = new Gson().fromJson(desktopGuideConfig.LIZ(), C1110890euC.class);
                        Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
                        try {
                            JSONObject jSONObject = sceneInfo.LIZLLL.LJI;
                            obj = objFromJson;
                            if (jSONObject != null) {
                                C1110890euC c1110890euC2 = (C1110890euC) objFromJson;
                                String strLJFF = ((C1110890euC) objFromJson).LJFF();
                                String str = "";
                                if (strLJFF == null) {
                                    strLJFF = "";
                                }
                                c1110890euC2.LJIILIIL(jSONObject.optString("coupon_value", strLJFF));
                                C1110890euC c1110890euC3 = (C1110890euC) objFromJson;
                                String strLJ = ((C1110890euC) objFromJson).LJ();
                                if (strLJ == null) {
                                    strLJ = "";
                                }
                                c1110890euC3.LJIIL(jSONObject.optString("coupon_unit", strLJ));
                                C1110890euC c1110890euC4 = (C1110890euC) objFromJson;
                                String strLIZLLL = ((C1110890euC) objFromJson).LIZLLL();
                                if (strLIZLLL != null) {
                                    str = strLIZLLL;
                                }
                                c1110890euC4.LJIIJJI(jSONObject.optString("coupon_desc", str));
                                obj = objFromJson;
                            }
                        } catch (Exception e) {
                            e = e;
                            c1110890euC = objFromJson;
                            CatcherTrace.reportThrowable(e, "c.b.a.ug.leg.des.gui.cou14", "pagustr3d", "java/lang/Exception", ProfileManager.VERSION);
                            String str2 = this.LIZIZ;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("parseGuideStrategyData: ");
                            sb.append(e);
                            ALog.e(str2, StringBuilderCache.release(sb));
                            obj = c1110890euC;
                            return (C1110520etb) obj;
                        }
                    } catch (Exception e2) {
                        e = e2;
                    }
                    return (C1110520etb) obj;
                }
                return new C1110890euC();
            }

            @Override // X.AbstractC1110360etL
            public final void LIZJ(C1110350etK sceneInfo, C1110520etb c1110520etb, C1110280etD listener) {
                FragmentActivity fragmentActivity;
                C1110890euC guideConfig = (C1110890euC) c1110520etb;
                Intrinsics.checkNotNullParameter(sceneInfo, "sceneInfo");
                Intrinsics.checkNotNullParameter(guideConfig, "guideConfig");
                Intrinsics.checkNotNullParameter(listener, "listener");
                Activity topActivity = ActivityStack.getTopActivity();
                if ((topActivity instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) topActivity) != null) {
                    try {
                        CouponRetainPopupGuideGuideDialog.Companion.getClass();
                        CouponRetainPopupGuideGuideDialog couponRetainPopupGuideGuideDialog = new CouponRetainPopupGuideGuideDialog();
                        couponRetainPopupGuideGuideDialog.couponRetainPopupGuideData = guideConfig;
                        couponRetainPopupGuideGuideDialog.listener = listener;
                        couponRetainPopupGuideGuideDialog.show(fragmentActivity.getSupportFragmentManager(), "");
                        Result.m1866constructorimpl(couponRetainPopupGuideGuideDialog);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.a.ug.leg.des.gui.cou14", "s", "java/lang/Throwable", ProfileManager.VERSION);
                        Result.m1866constructorimpl(ResultKt.createFailure(th));
                    }
                }
            }
        };
        AbstractC1110360etL<C1110870euA> abstractC1110360etL13 = new AbstractC1110360etL<C1110870euA>() { // from class: X.0eu0
            {
                GuideStrategyEnum.INCENTIVE_REWARD_SCREEN.getType();
            }

            @Override // X.AbstractC1110360etL
            public final C1110520etb LIZ(C1110350etK sceneInfo, C1110520etb desktopGuideConfig) {
                int iIntValue;
                Intrinsics.checkNotNullParameter(sceneInfo, "sceneInfo");
                Intrinsics.checkNotNullParameter(desktopGuideConfig, "desktopGuideConfig");
                if (desktopGuideConfig.LIZ() != null && Intrinsics.areEqual(desktopGuideConfig.LIZIZ(), this.LIZ)) {
                    Object c1110870euA = new C1110870euA();
                    try {
                        Object objFromJson = new Gson().fromJson(desktopGuideConfig.LIZ(), C1110870euA.class);
                        Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
                        c1110870euA = objFromJson;
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.ug.leg.des.gui.inc33", "pagustr3d", "java/lang/Exception", ProfileManager.VERSION);
                        String str = this.LIZIZ;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("parseGuideStrategyData: ");
                        sb.append(e);
                        ALog.e(str, StringBuilderCache.release(sb));
                    }
                    JSONObject jSONObject = sceneInfo.LIZLLL.LJI;
                    if (jSONObject != null) {
                        C1110870euA c1110870euA2 = (C1110870euA) c1110870euA;
                        String strLJIIIZ = c1110870euA2.LJIIIZ();
                        String str2 = "";
                        if (strLJIIIZ == null) {
                            strLJIIIZ = "";
                        }
                        c1110870euA2.LJIILLIIL(jSONObject.optString(MiPushMessage.KEY_TITLE, strLJIIIZ));
                        String strLJ = c1110870euA2.LJ();
                        if (strLJ == null) {
                            strLJ = "";
                        }
                        c1110870euA2.LJIIJJI(jSONObject.optString(MiPushMessage.KEY_DESC, strLJ));
                        String strLJFF = c1110870euA2.LJFF();
                        if (strLJFF == null) {
                            strLJFF = "";
                        }
                        c1110870euA2.LJIIL(jSONObject.optString("guide_pic", strLJFF));
                        String strLJIIIIZZ = c1110870euA2.LJIIIIZZ();
                        if (strLJIIIIZZ == null) {
                            strLJIIIIZZ = "";
                        }
                        c1110870euA2.LJIILL(jSONObject.optString("right_button_text", strLJIIIIZZ));
                        String strLJII = c1110870euA2.LJII();
                        if (strLJII == null) {
                            strLJII = "";
                        }
                        c1110870euA2.LJIILJJIL(jSONObject.optString("right_button_icon", strLJII));
                        String strLIZLLL = c1110870euA2.LIZLLL();
                        if (strLIZLLL != null) {
                            str2 = strLIZLLL;
                        }
                        c1110870euA2.LJIIJ(jSONObject.optString("center_reward_number", str2));
                        Integer numLJI = c1110870euA2.LJI();
                        if (numLJI != null) {
                            iIntValue = numLJI.intValue();
                        } else {
                            iIntValue = 0;
                        }
                        c1110870euA2.LJIILIIL(Integer.valueOf(jSONObject.optInt("reward_type", iIntValue)));
                    }
                    C1110870euA c1110870euA3 = (C1110870euA) c1110870euA;
                    C1111090euW.LIZIZ(c1110870euA3.LJFF());
                    C1111090euW.LIZIZ(c1110870euA3.LJII());
                    return c1110870euA3;
                }
                return new C1110870euA();
            }

            @Override // X.AbstractC1110360etL
            public final void LIZJ(C1110350etK sceneInfo, C1110520etb c1110520etb, C1110280etD listener) {
                ComponentActivity componentActivity;
                C1110870euA guideConfig = (C1110870euA) c1110520etb;
                Intrinsics.checkNotNullParameter(sceneInfo, "sceneInfo");
                Intrinsics.checkNotNullParameter(guideConfig, "guideConfig");
                Intrinsics.checkNotNullParameter(listener, "listener");
                Activity topActivity = ActivityStack.getTopActivity();
                if ((topActivity instanceof FragmentActivity) && (componentActivity = (ComponentActivity) topActivity) != null) {
                    MessagePageStayTrigger messagePageStayTrigger = MessagePageStayTrigger.LIZ;
                    messagePageStayTrigger.getClass();
                    PopViewManager.LJIIIIZZ(componentActivity, new String[]{C0LNW.LIZ(messagePageStayTrigger)}, new ALambdaS550S0200000_25(guideConfig, listener, 10));
                    PopViewManager.LJIIJJI(C112K.LIZ(C112J.LIZJ, componentActivity, componentActivity), messagePageStayTrigger);
                }
            }
        };
        AbstractC1110360etL<C1110870euA> abstractC1110360etL14 = new AbstractC1110360etL<C1110870euA>() { // from class: X.0eu1
            {
                GuideStrategyEnum.INCENTIVE_REWARD_POPUP.getType();
            }

            @Override // X.AbstractC1110360etL
            public final C1110520etb LIZ(C1110350etK sceneInfo, C1110520etb desktopGuideConfig) {
                int iIntValue;
                Intrinsics.checkNotNullParameter(sceneInfo, "sceneInfo");
                Intrinsics.checkNotNullParameter(desktopGuideConfig, "desktopGuideConfig");
                if (desktopGuideConfig.LIZ() != null && Intrinsics.areEqual(desktopGuideConfig.LIZIZ(), this.LIZ)) {
                    Object c1110870euA = new C1110870euA();
                    try {
                        Object objFromJson = new Gson().fromJson(desktopGuideConfig.LIZ(), C1110870euA.class);
                        Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
                        c1110870euA = objFromJson;
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.ug.leg.des.gui.inc13", "pagustr3d", "java/lang/Exception", ProfileManager.VERSION);
                        String str = this.LIZIZ;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("parseGuideStrategyData: ");
                        sb.append(e);
                        ALog.e(str, StringBuilderCache.release(sb));
                    }
                    JSONObject jSONObject = sceneInfo.LIZLLL.LJI;
                    if (jSONObject != null) {
                        C1110870euA c1110870euA2 = (C1110870euA) c1110870euA;
                        String strLJIIIZ = c1110870euA2.LJIIIZ();
                        String str2 = "";
                        if (strLJIIIZ == null) {
                            strLJIIIZ = "";
                        }
                        c1110870euA2.LJIILLIIL(jSONObject.optString(MiPushMessage.KEY_TITLE, strLJIIIZ));
                        String strLJ = c1110870euA2.LJ();
                        if (strLJ == null) {
                            strLJ = "";
                        }
                        c1110870euA2.LJIIJJI(jSONObject.optString(MiPushMessage.KEY_DESC, strLJ));
                        String strLJFF = c1110870euA2.LJFF();
                        if (strLJFF == null) {
                            strLJFF = "";
                        }
                        c1110870euA2.LJIIL(jSONObject.optString("guide_pic", strLJFF));
                        String strLJIIIIZZ = c1110870euA2.LJIIIIZZ();
                        if (strLJIIIIZZ == null) {
                            strLJIIIIZZ = "";
                        }
                        c1110870euA2.LJIILL(jSONObject.optString("right_button_text", strLJIIIIZZ));
                        String strLJII = c1110870euA2.LJII();
                        if (strLJII == null) {
                            strLJII = "";
                        }
                        c1110870euA2.LJIILJJIL(jSONObject.optString("right_button_icon", strLJII));
                        String strLIZLLL = c1110870euA2.LIZLLL();
                        if (strLIZLLL != null) {
                            str2 = strLIZLLL;
                        }
                        c1110870euA2.LJIIJ(jSONObject.optString("center_reward_number", str2));
                        Integer numLJI = c1110870euA2.LJI();
                        if (numLJI != null) {
                            iIntValue = numLJI.intValue();
                        } else {
                            iIntValue = 0;
                        }
                        c1110870euA2.LJIILIIL(Integer.valueOf(jSONObject.optInt("reward_type", iIntValue)));
                    }
                    C1110870euA c1110870euA3 = (C1110870euA) c1110870euA;
                    C1111090euW.LIZIZ(c1110870euA3.LJFF());
                    C1111090euW.LIZIZ(c1110870euA3.LJII());
                    return c1110870euA3;
                }
                return new C1110870euA();
            }

            @Override // X.AbstractC1110360etL
            public final void LIZJ(C1110350etK sceneInfo, C1110520etb c1110520etb, C1110280etD listener) {
                FragmentActivity fragmentActivity;
                C1110870euA guideConfig = (C1110870euA) c1110520etb;
                Intrinsics.checkNotNullParameter(sceneInfo, "sceneInfo");
                Intrinsics.checkNotNullParameter(guideConfig, "guideConfig");
                Intrinsics.checkNotNullParameter(listener, "listener");
                Activity topActivity = ActivityStack.getTopActivity();
                if ((topActivity instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) topActivity) != null) {
                    try {
                        IncentiveRewardPopupGuideDialog.Companion.getClass();
                        IncentiveRewardPopupGuideDialog incentiveRewardPopupGuideDialog = new IncentiveRewardPopupGuideDialog();
                        incentiveRewardPopupGuideDialog.desktopGuideData = guideConfig;
                        incentiveRewardPopupGuideDialog.guideListener = listener;
                        incentiveRewardPopupGuideDialog.show(fragmentActivity.getSupportFragmentManager(), "");
                        Result.m1866constructorimpl(incentiveRewardPopupGuideDialog);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.a.ug.leg.des.gui.inc13", "s", "java/lang/Throwable", ProfileManager.VERSION);
                        Result.m1866constructorimpl(ResultKt.createFailure(th));
                    }
                }
            }
        };
        AbstractC1110360etL<C1110930euG> abstractC1110360etL15 = new AbstractC1110360etL<C1110930euG>() { // from class: X.0eu8
            {
                GuideStrategyEnum.IMAGE_SNACKBAR.getType();
            }

            @Override // X.AbstractC1110360etL
            public final C1110520etb LIZ(C1110350etK sceneInfo, C1110520etb desktopGuideConfig) {
                Intrinsics.checkNotNullParameter(sceneInfo, "sceneInfo");
                Intrinsics.checkNotNullParameter(desktopGuideConfig, "desktopGuideConfig");
                C1110930euG c1110930euG = new C1110930euG();
                if (desktopGuideConfig.LIZ() != null && Intrinsics.areEqual(desktopGuideConfig.LIZIZ(), this.LIZ)) {
                    try {
                        Object objFromJson = new Gson().fromJson(desktopGuideConfig.LIZ(), C1110930euG.class);
                        Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
                        return (C1110930euG) objFromJson;
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.ug.leg.des.gui.ima59", "pagustr3d", "java/lang/Exception", ProfileManager.VERSION);
                        ALog.e(this.LIZIZ, "parseGuideStrategyData: " + e);
                    }
                }
                return c1110930euG;
            }

            @Override // X.AbstractC1110360etL
            public final void LIZJ(C1110350etK sceneInfo, C1110520etb c1110520etb, C1110280etD listener) {
                ComponentActivity componentActivity;
                C1110930euG guideConfig = (C1110930euG) c1110520etb;
                Intrinsics.checkNotNullParameter(sceneInfo, "sceneInfo");
                Intrinsics.checkNotNullParameter(guideConfig, "guideConfig");
                Intrinsics.checkNotNullParameter(listener, "listener");
                Activity topActivity = ActivityStack.getTopActivity();
                if ((topActivity instanceof FragmentActivity) && (componentActivity = (ComponentActivity) topActivity) != null) {
                    ImageSnackbarGuidePopupTrigger imageSnackbarGuidePopupTrigger = ImageSnackbarGuidePopupTrigger.LIZ;
                    imageSnackbarGuidePopupTrigger.getClass();
                    PopViewManager.LJIIIIZZ(componentActivity, new String[]{C0LNW.LIZ(imageSnackbarGuidePopupTrigger)}, new ALambdaS299S0300000_25(sceneInfo, guideConfig, listener, 2));
                    PopViewManager.LJIIJJI(C112K.LIZ(C112J.LIZJ, componentActivity, componentActivity), imageSnackbarGuidePopupTrigger);
                }
            }
        };
        AbstractC1110360etL<C1110610etk> abstractC1110360etL16 = new AbstractC1110360etL<C1110610etk>() { // from class: X.0etd
            @Override // X.AbstractC1110360etL
            public final C1110520etb LIZ(C1110350etK sceneInfo, C1110520etb desktopGuideConfig) {
                View viewLIZJ;
                Intrinsics.checkNotNullParameter(sceneInfo, "sceneInfo");
                Intrinsics.checkNotNullParameter(desktopGuideConfig, "desktopGuideConfig");
                if (desktopGuideConfig.LIZ() != null && Intrinsics.areEqual(desktopGuideConfig.LIZIZ(), this.LIZ)) {
                    C1110610etk c1110610etk = new C1110610etk();
                    try {
                        Object objFromJson = new Gson().fromJson(desktopGuideConfig.LIZ(), C1110610etk.class);
                        Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
                        c1110610etk = (C1110610etk) objFromJson;
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.ug.leg.des.gui.CustomHalfScreenDesktopGuideStrategy", "pagustr3d", "java/lang/Exception", ProfileManager.VERSION);
                        String str = this.LIZIZ;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("parseGuideStrategyData: ");
                        sb.append(e);
                        ALog.e(str, StringBuilderCache.release(sb));
                    }
                    DesktopAppManager desktopAppManager = DesktopAppManager.INSTANCE;
                    String str2 = sceneInfo.LIZLLL.LIZ;
                    desktopAppManager.getClass();
                    InterfaceC1110450etU interfaceC1110450etULJIIJJI = DesktopAppManager.LJIIJJI(str2);
                    if (interfaceC1110450etULJIIJJI != null) {
                        viewLIZJ = interfaceC1110450etULJIIJJI.LIZJ(AppContextManager.INSTANCE.getApplicationContext(), sceneInfo, c1110610etk);
                    } else {
                        viewLIZJ = null;
                    }
                    c1110610etk.LJIIIZ = viewLIZJ;
                    c1110610etk.LJII(null);
                    c1110610etk.LJIIIIZZ(null);
                    return c1110610etk;
                }
                return new C1110610etk();
            }

            @Override // X.AbstractC1110360etL
            public final void LIZJ(C1110350etK sceneInfo, C1110520etb c1110520etb, C1110280etD listener) {
                ComponentActivity componentActivity;
                C1110610etk guideConfig = (C1110610etk) c1110520etb;
                Intrinsics.checkNotNullParameter(sceneInfo, "sceneInfo");
                Intrinsics.checkNotNullParameter(guideConfig, "guideConfig");
                Intrinsics.checkNotNullParameter(listener, "listener");
                Activity topActivity = ActivityStack.getTopActivity();
                if ((topActivity instanceof FragmentActivity) && (componentActivity = (ComponentActivity) topActivity) != null) {
                    MessagePageStayTrigger messagePageStayTrigger = MessagePageStayTrigger.LIZ;
                    messagePageStayTrigger.getClass();
                    PopViewManager.LJIIIIZZ(componentActivity, new String[]{C0LNW.LIZ(messagePageStayTrigger)}, new ALambdaS550S0200000_25(guideConfig, listener, 7));
                    PopViewManager.LJIIJJI(C112K.LIZ(C112J.LIZJ, componentActivity, componentActivity), messagePageStayTrigger);
                }
            }
        };
        this.LIZJ.put(abstractC1110360etL.LIZ, abstractC1110360etL);
        this.LJFF.add(abstractC1110360etL.LIZ);
        LIZJ(abstractC1110360etL2);
        LIZJ(c1110860eu9);
        LIZJ(abstractC1110360etL4);
        LIZJ(abstractC1110360etL5);
        LIZJ(abstractC1110360etL6);
        LIZJ(abstractC1110360etL7);
        LIZJ(abstractC1110360etL8);
        LIZJ(abstractC1110360etL3);
        LIZJ(abstractC1110360etL9);
        LIZJ(abstractC1110360etL10);
        LIZJ(abstractC1110360etL11);
        LIZJ(abstractC1110360etL12);
        LIZJ(abstractC1110360etL13);
        LIZJ(abstractC1110360etL14);
        LIZJ(abstractC1110360etL15);
        LIZJ(abstractC1110360etL16);
        final String type4 = InstallStrategyEnum.ADD_SHORTCUT_AUTHORITY.getType();
        AbstractC1110410etQ<C1110440etT> abstractC1110410etQ = new AbstractC1110410etQ<C1110440etT>(type4) { // from class: X.0etN
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(DesktopAppInstallType.SHORTCUT.getType(), type4);
                Intrinsics.checkNotNullParameter(type4, "installStyleType");
            }

            @Override // X.AbstractC1110410etQ
            public final C1110340etJ LIZ(C1110350etK sceneInfo, C1110340etJ desktopInstallConfig) {
                Intrinsics.checkNotNullParameter(sceneInfo, "sceneInfo");
                Intrinsics.checkNotNullParameter(desktopInstallConfig, "desktopInstallConfig");
                if (desktopInstallConfig.LIZ() != null && Intrinsics.areEqual(desktopInstallConfig.LIZJ(), this.LIZ)) {
                    C1110440etT c1110440etT = new C1110440etT();
                    try {
                        Object objFromJson = new Gson().fromJson(desktopInstallConfig.LIZ(), C1110440etT.class);
                        Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
                        return (C1110440etT) objFromJson;
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.ug.leg.des.ins18.sho86", "pains2str3d", "java/lang/Exception", ProfileManager.VERSION);
                        ALog.e(this.LIZIZ, "parseInstallStrategyData: " + e);
                        return c1110440etT;
                    }
                }
                return new C1110440etT();
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r6v0, types: [com.bytedance.android.ug.legacy.desktopguide.installstrategy.ShortcutDesktopInstallStrategy$show$1] */
            @Override // X.AbstractC1110410etQ
            public final void LIZIZ(final C1110350etK sceneInfo, C1110340etJ c1110340etJ, final C1110290etE listener) {
                final C1110440etT installConfig = (C1110440etT) c1110340etJ;
                Intrinsics.checkNotNullParameter(sceneInfo, "sceneInfo");
                Intrinsics.checkNotNullParameter(installConfig, "installConfig");
                Intrinsics.checkNotNullParameter(listener, "listener");
                if (Build.VERSION.SDK_INT >= 26) {
                    new UgShortCutHelper().LIZLLL(installConfig.LIZIZ(), installConfig.LJIIIIZZ(), installConfig.LJIIJ(), installConfig.LJIIJJI(), new HashMap(), new IShortcutListener() { // from class: com.bytedance.android.ug.legacy.desktopguide.installstrategy.ShortcutDesktopInstallStrategy$show$1
                        @Override // com.bytedance.android.ug.legacy.shortcut.IShortcutListener
                        public void onMiddleUIShow() {
                            listener.LIZIZ(null);
                        }

                        @Override // com.bytedance.android.ug.legacy.shortcut.IShortcutListener
                        public void onMiddleUIClick(String type5) {
                            Intrinsics.checkNotNullParameter(type5, "type");
                            listener.LIZ(null, type5);
                        }

                        @Override // com.bytedance.android.ug.legacy.shortcut.IShortcutListener
                        public void onInstallResult(IShortcutListener.InstallResult type5) {
                            Intrinsics.checkNotNullParameter(type5, "type");
                            if (type5 == IShortcutListener.InstallResult.SUCCESS) {
                                DesktopAppManager desktopAppManager = DesktopAppManager.INSTANCE;
                                String str = sceneInfo.LIZLLL.LJFF;
                                String type6 = DesktopAppInstallType.SHORTCUT.getType();
                                String strLJIIIZ = installConfig.LJIIIZ();
                                if (strLJIIIZ == null) {
                                    strLJIIIZ = "";
                                }
                                C1110300etF c1110300etF = new C1110300etF(str, type6, strLJIIIZ, DesktopAppEventType.INSTALL.getType(), DesktopAppTriggerType.USER_OPERATION.getType(), System.currentTimeMillis(), 64);
                                desktopAppManager.getClass();
                                DesktopAppManager.LJIILLIIL(c1110300etF, null);
                                return;
                            }
                            listener.onFailed();
                        }
                    });
                }
            }
        };
        C1110390etO c1110390etO = new C1110390etO(InstallStrategyEnum.LONG_PIC_TEACH.getType());
        C1110390etO c1110390etO2 = new C1110390etO(InstallStrategyEnum.WIDGET_QUICK_ADDITION.getType());
        C1110390etO c1110390etO3 = new C1110390etO(InstallStrategyEnum.ADD_POP.getType());
        C1110390etO c1110390etO4 = new C1110390etO(InstallStrategyEnum.DIRECT_ADD.getType());
        C1110390etO c1110390etO5 = new C1110390etO(InstallStrategyEnum.INCENTIVE_LONG_PIC_TEACH.getType());
        C1110390etO c1110390etO6 = new C1110390etO(InstallStrategyEnum.ADD_POP_WITH_OTHER.getType());
        C1110390etO c1110390etO7 = new C1110390etO(InstallStrategyEnum.PIP_WINDOW.getType());
        C1110390etO c1110390etO8 = new C1110390etO(InstallStrategyEnum.MULTI_PIC_TEACH.getType());
        C1110390etO c1110390etO9 = new C1110390etO(InstallStrategyEnum.ADD_POP_OPTIMIZE.getType());
        C1110390etO c1110390etO10 = new C1110390etO(InstallStrategyEnum.NO_POPUP_ADD.getType());
        LIZLLL(abstractC1110410etQ);
        LIZLLL(c1110390etO);
        LIZLLL(c1110390etO2);
        LIZLLL(c1110390etO3);
        LIZLLL(c1110390etO4);
        LIZLLL(c1110390etO5);
        LIZLLL(c1110390etO6);
        LIZLLL(c1110390etO7);
        LIZLLL(c1110390etO8);
        LIZLLL(c1110390etO9);
        LIZLLL(c1110390etO10);
    }
}
