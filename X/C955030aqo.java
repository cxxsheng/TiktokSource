package X;

import Y.ACListenerS23S0300000_22;
import android.graphics.Paint;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.RoundRectShape;
import android.view.View;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.user.DressSuitInfo;
import com.bytedance.android.live.base.model.user.NewProfileUser;
import com.bytedance.android.live.base.model.user.ProfileCustomSkin;
import com.bytedance.android.live.base.model.user.ProfileSkin;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.profile.p008enum.TrackArea;
import com.bytedance.android.live.profile.ui.base.ComponentType;
import com.bytedance.android.live.service.preinflate.ProfilePreInflateUtil;
import com.bytedance.android.live.service.preinflate.ProfilePreInflateViewInfo;
import com.bytedance.android.livesdk.chatroom.event.UserProfileEvent;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0aqo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C955030aqo extends AbstractC954790aqQ {
    public static final float LIZLLL = UtilityKotlinExtentionsKt.LJIIIZ(16);
    public final InterfaceC954850aqW LIZIZ;
    public View LIZJ;

    @Override // X.InterfaceC955240ar9
    public final ComponentType getComponentType() {
        return ComponentType.DressPreviewDefault.INSTANCE;
    }

    @Override // X.AbstractC954790aqQ, X.InterfaceC955240ar9
    public final void LIZJ() {
        ALogger.i("NewUserProfile_ProfilePre", "ProfileDressPreviewDefaultComponent destroy");
    }

    public C955030aqo(C954840aqV profileContext) {
        Intrinsics.checkNotNullParameter(profileContext, "profileContext");
        this.LIZIZ = profileContext;
    }

    @Override // X.InterfaceC955240ar9
    public final void LJIIIIZZ(NewProfileUser newUser) {
        Intrinsics.checkNotNullParameter(newUser, "newUser");
        ALogger.i("NewUserProfile_ProfilePre", "ProfileDressPreviewDefaultComponent update");
        LIZLLL(newUser);
    }

    @Override // X.AbstractC954790aqQ, X.InterfaceC955240ar9
    public final void LJ(InterfaceC954800aqR interfaceC954800aqR) {
        View viewLIZIZ;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        if (ProfilePreInflateUtil.LIZ()) {
            viewLIZIZ = ((C955080aqt) interfaceC954800aqR).LIZJ(ProfilePreInflateViewInfo.TTLIVE_PROFILE_DRESS_PREVIEW_DEFAULT, true);
        } else {
            viewLIZIZ = ((C955080aqt) interfaceC954800aqR).LIZIZ(R.layout.__res_0x7f0d4066, true);
        }
        if (viewLIZIZ != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZIZ, R.id._0_s_res_0x7f0ab168);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        this.LIZJ = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // X.InterfaceC955240ar9
    public final void LIZLLL(NewProfileUser user) {
        ProfileSkin profileSkin;
        ProfileCustomSkin profileCustomSkin;
        ProfileCustomSkin.SuitShopEnterButton suitShopEnterButton;
        Intrinsics.checkNotNullParameter(user, "user");
        View view = this.LIZJ;
        if (view != null && (profileSkin = user.mProfileSkin) != null && (profileCustomSkin = profileSkin.skin) != null && (suitShopEnterButton = profileCustomSkin.suitShopEnterButton) != null) {
            ShapeDrawable shapeDrawable = new ShapeDrawable();
            float[] fArr = new float[8];
            int i = 0;
            do {
                fArr[i] = LIZLLL;
                i++;
            } while (i < 8);
            shapeDrawable.setShape(new RoundRectShape(fArr, null, null));
            String str = "#7F209B79";
            shapeDrawable.getPaint().setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#7F209B79"));
            try {
                Paint paint = shapeDrawable.getPaint();
                String str2 = suitShopEnterButton.bgColor;
                if (str2 != null) {
                    str = str2;
                }
                paint.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str));
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.l.pr.ui.com3.des1.pro108", "biusd", "java/lang/Exception", ProfileManager.VERSION);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("parse background error: ");
                sb.append(e.getMessage());
                ALogger.e("ProfileDressPreviewDefaultComponent", StringBuilderCache.release(sb));
            }
            view.setBackground(shapeDrawable);
            TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._0_t_res_0x7f0ab169);
            textView.setText(suitShopEnterButton.text);
            String str3 = "#FFFFFF";
            textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FFFFFF"));
            try {
                String str4 = suitShopEnterButton.color;
                if (str4 != null) {
                    str3 = str4;
                }
                textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str3));
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.b.a.l.pr.ui.com3.des1.pro108", "biusd", "java/lang/Exception", ProfileManager.VERSION);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("parse textColor error: ");
                sb2.append(e2.getMessage());
                ALogger.e("ProfileDressPreviewDefaultComponent", StringBuilderCache.release(sb2));
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS23S0300000_22(this, suitShopEnterButton, view, 2));
        }
    }

    @Override // X.AbstractC954790aqQ, X.InterfaceC955240ar9
    public final void LJFF(NewProfileUser user) {
        String userSuitId;
        String clickUserPosition;
        String str;
        String enterFromMerge;
        ProfileCustomSkin profileCustomSkin;
        Intrinsics.checkNotNullParameter(user, "user");
        InterfaceC954850aqW interfaceC954850aqW = this.LIZIZ;
        Pair[] pairArr = new Pair[5];
        DressSuitInfo dressSuitInfo = interfaceC954850aqW.I().getDressSuitInfo();
        String str2 = "";
        if (dressSuitInfo == null || (userSuitId = dressSuitInfo.getUserSuitId()) == null) {
            userSuitId = "";
        }
        pairArr[0] = TuplesKt.to("package_id", userSuitId);
        pairArr[1] = TuplesKt.to("show_from", "profile_card");
        UserProfileEvent userProfileEventIc = this.LIZIZ.ic();
        if (userProfileEventIc == null || (clickUserPosition = userProfileEventIc.getClickUserPosition()) == null) {
            clickUserPosition = "";
        }
        pairArr[2] = TuplesKt.to("request_page", clickUserPosition);
        ProfileSkin profileSkin = this.LIZIZ.I().mProfileSkin;
        if (profileSkin == null || (profileCustomSkin = profileSkin.skin) == null || (str = profileCustomSkin.dressId) == null) {
            str = "";
        }
        pairArr[3] = TuplesKt.to("wear_id", str);
        InterfaceC955060aqr iLiveOntologyInfoManager = C0BZY.LIZJ().getILiveOntologyInfoManager();
        if (iLiveOntologyInfoManager != null && (enterFromMerge = iLiveOntologyInfoManager.getEnterFromMerge()) != null) {
            str2 = enterFromMerge;
        }
        pairArr[4] = TuplesKt.to("drawer_page", str2);
        interfaceC954850aqW.sendLog("livesdk_package_center_get_same_show", MapsKt__MapsKt.mapOf(pairArr), C274780Aj3.class, IRoom.class);
        this.LIZIZ.bi(TrackArea.TopWhiteArea, "get_same_dress_button");
    }
}
