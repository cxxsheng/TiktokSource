package com.bytedance.android.live.profile.ui.component.descriptioncomponent;

import X.AbstractC954790aqQ;
import X.AbstractC955140aqz;
import X.C1604850rku;
import X.C1635900sYz;
import X.C274780Aj3;
import X.C954840aqV;
import X.C955080aqt;
import X.C955160ar1;
import X.C955970asK;
import X.InterfaceC1604640rkZ;
import X.InterfaceC954800aqR;
import X.InterfaceC954850aqW;
import X.InterfaceC955150ar0;
import Y.ACListenerS15S0400000_22;
import Y.AConsumerS109S0100000_22;
import android.content.Context;
import android.graphics.Paint;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.RoundRectShape;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.base.model.user.NewProfileUser;
import com.bytedance.android.live.browser.GsonMap;
import com.bytedance.android.live.browser.UtilsKt;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.profile.p008enum.TrackArea;
import com.bytedance.android.live.profile.ui.base.ComponentType;
import com.bytedance.android.live.profit.dress.config.IButtonConfig;
import com.bytedance.android.live.profit.dress.config.IDressProfilePreviewConfig;
import com.bytedance.android.live.service.preinflate.ProfilePreInflateUtil;
import com.bytedance.android.live.service.preinflate.ProfilePreInflateViewInfo;
import com.bytedance.android.livesdk.chatroom.event.UserProfileEvent;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.R;
import io.reactivex.disposables.CompositeDisposable;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS495S0200000_22;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes16.dex */
public final class ProfileDressPreviewComponent extends AbstractC954790aqQ {
    public final InterfaceC954850aqW LIZIZ;
    public final CompositeDisposable LIZJ;
    public InterfaceC955150ar0 LIZLLL;

    @Override // X.InterfaceC955240ar9
    public final void LIZLLL(NewProfileUser user) {
        Intrinsics.checkNotNullParameter(user, "user");
    }

    @Override // X.InterfaceC955240ar9
    public final ComponentType getComponentType() {
        return ComponentType.DressPreview.INSTANCE;
    }

    @Override // X.AbstractC954790aqQ, X.InterfaceC955240ar9
    public final void LIZJ() {
        ALogger.i("DressProfilePreview", "ProfileDressPreviewComponent.onComponentDestroy");
        InterfaceC955150ar0 interfaceC955150ar0 = this.LIZLLL;
        if (interfaceC955150ar0 != null) {
            interfaceC955150ar0.LIZ();
        }
        this.LIZJ.dispose();
    }

    @Override // X.InterfaceC955240ar9
    public final void LJIIIIZZ(NewProfileUser newUser) {
        Intrinsics.checkNotNullParameter(newUser, "newUser");
        ALogger.i("NewUserProfile_ProfilePre", "ProfileDressPreviewComponent update");
    }

    public ProfileDressPreviewComponent(C954840aqV profileContext) {
        Intrinsics.checkNotNullParameter(profileContext, "profileContext");
        this.LIZIZ = profileContext;
        this.LIZJ = new CompositeDisposable();
    }

    public static Map LJIIJJI(AbstractC955140aqz abstractC955140aqz) {
        String str;
        Object obj;
        Map mapEmptyMap;
        boolean z = true;
        Pair[] pairArr = new Pair[1];
        if (abstractC955140aqz instanceof C1604850rku) {
            str = "enter_effect";
        } else if (abstractC955140aqz instanceof C955970asK) {
            str = "gift_tray";
        } else {
            str = "";
        }
        pairArr[0] = TuplesKt.to("request_page", str);
        Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
        String logExtra = abstractC955140aqz.LIZ.getLogExtra();
        if (logExtra != null && !StringsKt__StringsKt.isBlank(logExtra)) {
            z = false;
        }
        if (z) {
            mapEmptyMap = MapsKt__MapsKt.emptyMap();
        } else {
            try {
                Object objFromJson = GsonHelper.get().fromJson(logExtra, JsonObject.class);
                Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
                GsonMap gsonMapLIZLLL = UtilsKt.LIZLLL((JsonObject) objFromJson);
                LinkedHashMap linkedHashMap = new LinkedHashMap(MapsKt__MapsJVMKt.mapCapacity(gsonMapLIZLLL.size()));
                for (Object obj2 : gsonMapLIZLLL.entrySet()) {
                    linkedHashMap.put(((Map.Entry) obj2).getKey(), String.valueOf(((Map.Entry) obj2).getValue()));
                }
                Result.m1866constructorimpl(linkedHashMap);
                obj = linkedHashMap;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.l.pr.ui.com3.des1.pro91", "paexl", "java/lang/Throwable", ProfileManager.VERSION);
                Object objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
                obj = objCreateFailure;
            }
            boolean zM1872isFailureimpl = Result.m1872isFailureimpl(obj);
            Object obj3 = obj;
            if (zM1872isFailureimpl) {
                obj3 = null;
            }
            mapEmptyMap = (Map) obj3;
            if (mapEmptyMap == null) {
                mapEmptyMap = MapsKt__MapsKt.emptyMap();
            }
        }
        mapMutableMapOf.putAll(mapEmptyMap);
        mapMutableMapOf.putAll(abstractC955140aqz.LIZIZ);
        return mapMutableMapOf;
    }

    @Override // X.AbstractC954790aqQ, X.InterfaceC955240ar9
    public final void LJ(InterfaceC954800aqR interfaceC954800aqR) {
        final ConstraintLayout constraintLayout;
        String bgColor;
        String color;
        ALogger.i("DressProfilePreview", "ProfileDressPreviewComponent.initView");
        final C955080aqt c955080aqt = (C955080aqt) interfaceC954800aqR;
        Context context = c955080aqt.getContext();
        if (context == null) {
            return;
        }
        if (ProfilePreInflateUtil.LIZ()) {
            try {
                View viewLIZJ = c955080aqt.LIZJ(ProfilePreInflateViewInfo.TTLIVE_PROFILE_DRESS_PREVIEW, false);
                if (viewLIZJ != null) {
                    constraintLayout = (ConstraintLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZJ, R.id.root);
                } else {
                    constraintLayout = null;
                }
                Intrinsics.checkNotNull(constraintLayout, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout");
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.l.pr.ui.com3.des1.pro91", "inv", "java/lang/Exception", ProfileManager.VERSION);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("get dress preview preInflate layout error: ");
                sb.append(e.getMessage());
                ALogger.e("NewUserProfile_PreLayout", StringBuilderCache.release(sb));
                View viewLIZIZ = c955080aqt.LIZIZ(R.layout.__res_0x7f0d4067, false);
                Intrinsics.checkNotNull(viewLIZIZ, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout");
                constraintLayout = (ConstraintLayout) viewLIZIZ;
            }
        } else {
            View viewLIZIZ2 = c955080aqt.LIZIZ(R.layout.__res_0x7f0d4067, false);
            Intrinsics.checkNotNull(viewLIZIZ2, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout");
            constraintLayout = (ConstraintLayout) viewLIZIZ2;
        }
        InterfaceC1604640rkZ interfaceC1604640rkZLJII = C1635900sYz.LJII();
        if (interfaceC1604640rkZLJII == null) {
            return;
        }
        InterfaceC955150ar0 interfaceC955150ar0UO0 = interfaceC1604640rkZLJII.UO0(context);
        if (interfaceC955150ar0UO0 == null) {
            ALogger.w("DressProfilePreview", "profile preview view create failed");
            return;
        }
        AbstractC955140aqz previewData = interfaceC955150ar0UO0.getPreviewData();
        if (previewData == null) {
            ALogger.w("DressProfilePreview", "no preview data");
            return;
        }
        constraintLayout.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: X.0aqy
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                ALogger.w("DressProfilePreview", "layout changed");
                c955080aqt.LIZLLL((int) ((constraintLayout.getHeight() / 2) - C955160ar1.LIZIZ));
            }
        });
        ((ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(constraintLayout, R.id._1b__res_0x7f0ab21d)).addView(interfaceC955150ar0UO0.LIZJ(), -2, -2);
        IDressProfilePreviewConfig iDressProfilePreviewConfig = previewData.LIZ;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(constraintLayout, R.id._0_s_res_0x7f0ab168);
        IButtonConfig buttonConfig = iDressProfilePreviewConfig.getButtonConfig();
        if (buttonConfig != null && buttonConfig.getEnable() && !StringsKt__StringsKt.isBlank(buttonConfig.getText())) {
            ShapeDrawable shapeDrawable = new ShapeDrawable();
            float[] fArr = new float[8];
            int i = 0;
            do {
                fArr[i] = C955160ar1.LIZ;
                i++;
            } while (i < 8);
            shapeDrawable.setShape(new RoundRectShape(fArr, null, null));
            Paint paint = shapeDrawable.getPaint();
            IButtonConfig buttonConfig2 = iDressProfilePreviewConfig.getButtonConfig();
            if (buttonConfig2 == null || (bgColor = buttonConfig2.getBgColor()) == null) {
                bgColor = "#7F209B79";
            }
            paint.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(bgColor));
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setBackground(shapeDrawable);
            TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, R.id._0_t_res_0x7f0ab169);
            textView.setText(buttonConfig.getText());
            IButtonConfig buttonConfig3 = iDressProfilePreviewConfig.getButtonConfig();
            if (buttonConfig3 == null || (color = buttonConfig3.getColor()) == null) {
                color = "#FFFFFF";
            }
            textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(color));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS15S0400000_22(previewData, this, constraintLayout, buttonConfig, 0));
            LJIIL("livesdk_package_center_get_same_show", previewData);
            this.LIZIZ.bi(TrackArea.TopWhiteArea, "get_same_dress_button");
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(4);
        }
        c955080aqt.LJ(constraintLayout);
        RxUtilKt.LIZIZ(this.LIZIZ.ao0().forEach(new AConsumerS109S0100000_22((Function1) new ALambdaS495S0200000_22(interfaceC1604640rkZLJII, previewData, 29), 34)), this.LIZJ);
        interfaceC955150ar0UO0.LIZIZ();
        this.LIZIZ.sendLog("livesdk_profile_card_float_show", LJIIJJI(previewData), C274780Aj3.class, IRoom.class);
        if (previewData instanceof C1604850rku) {
            this.LIZIZ.bi(TrackArea.TopWhiteArea, "enter_effect_float_show");
        } else if (previewData instanceof C955970asK) {
            this.LIZIZ.bi(TrackArea.TopWhiteArea, "gift_tray_float_show");
        } else {
            throw new NoWhenBranchMatchedException();
        }
        ALogger.w("DressProfilePreview", "preview view created");
        this.LIZLLL = interfaceC955150ar0UO0;
    }

    public final void LJIIL(String str, AbstractC955140aqz abstractC955140aqz) {
        String clickUserPosition;
        InterfaceC954850aqW interfaceC954850aqW = this.LIZIZ;
        Map<String, String> mapLJIIJJI = LJIIJJI(abstractC955140aqz);
        mapLJIIJJI.put("show_from", "profile_card");
        UserProfileEvent userProfileEventIc = this.LIZIZ.ic();
        if (userProfileEventIc == null || (clickUserPosition = userProfileEventIc.getClickUserPosition()) == null) {
            clickUserPosition = "";
        }
        mapLJIIJJI.put("request_page", clickUserPosition);
        interfaceC954850aqW.sendLog(str, mapLJIIJJI, C274780Aj3.class, IRoom.class);
    }
}
