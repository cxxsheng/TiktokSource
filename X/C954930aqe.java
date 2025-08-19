package X;

import Y.AOSubscribeS358S0200000_3;
import Y.ATListenerS628S0100000_22;
import android.app.Activity;
import android.graphics.PointF;
import com.GlobalProxyLancet;
import com.bytedance.android.annie.api.card.HybridCard;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.user.NewProfileUser;
import com.bytedance.android.live.browser.IBaseBrowserService;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.setting.LIVE_AUDIENCE_DEVICE_OVERALL_SCORE;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.core.utils.LayoutParamExtensionsKt;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.profile.ui.base.ComponentType;
import com.bytedance.android.live.profile.ui.base.ProfileContextKt;
import com.bytedance.android.live.profile.ui.util.DressType;
import com.bytedance.android.live.utility.ServiceManager;
import com.facebook.drawee.drawable.ScalingUtils;
import com.facebook.drawee.generic.GenericDraweeHierarchy;
import io.reactivex.Observable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0aqe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C954930aqe extends AbstractC954790aqQ {
    public final InterfaceC954850aqW LIZIZ;
    public HybridCard LIZJ;
    public IImageModel LIZLLL;
    public HSImageView LJ;
    public final ATListenerS628S0100000_22 LJFF;

    @Override // X.InterfaceC955240ar9
    public final ComponentType getComponentType() {
        return ComponentType.PanelEffect.INSTANCE;
    }

    @Override // X.AbstractC954790aqQ, X.InterfaceC955240ar9
    public final void LIZJ() {
        ALogger.i("NewUserProfile_ProfilePre", "ProfilePanelEffectComponent destroy");
        HybridCard hybridCard = this.LIZJ;
        if (hybridCard != null) {
            hybridCard.release();
        }
        this.LIZJ = null;
        this.LJ = null;
        this.LIZLLL = null;
    }

    public C954930aqe(C954840aqV profileContext) {
        Intrinsics.checkNotNullParameter(profileContext, "profileContext");
        this.LIZIZ = profileContext;
        this.LJFF = new ATListenerS628S0100000_22(this, 2);
    }

    @Override // X.InterfaceC955240ar9
    public final void LJIIIIZZ(NewProfileUser newUser) {
        Intrinsics.checkNotNullParameter(newUser, "newUser");
        ALogger.i("NewUserProfile_ProfilePre", "ProfilePanelEffectComponent update");
        if (ProfileContextKt.LJFF(this.LIZIZ)) {
            InterfaceC954800aqR interfaceC954800aqR = this.LIZ;
            if (interfaceC954800aqR != null) {
                interfaceC954800aqR.removeAllViews();
            }
            HybridCard hybridCard = this.LIZJ;
            if (hybridCard != null) {
                hybridCard.release();
            }
            this.LIZJ = null;
            this.LIZLLL = null;
            this.LJ = null;
            LJ(this.LIZ);
            LIZLLL(newUser);
        }
    }

    @Override // X.InterfaceC955240ar9
    public final void LIZLLL(NewProfileUser user) {
        Observable observableCreate;
        Intrinsics.checkNotNullParameter(user, "user");
        HybridCard hybridCard = this.LIZJ;
        if (hybridCard != null) {
            hybridCard.load(null, null);
            return;
        }
        HSImageView hSImageView = this.LJ;
        IImageModel iImageModel = this.LIZLLL;
        if (hSImageView == null || iImageModel == null) {
            return;
        }
        if (this.LIZIZ.aa0()) {
            LayoutParamExtensionsKt.LJIIJ(hSImageView, (int) ((this.LIZIZ.En(null) / iImageModel.getWidth()) * iImageModel.getHeight()));
            GenericDraweeHierarchy hierarchy = hSImageView.getHierarchy();
            if (hierarchy != null) {
                hierarchy.setActualImageScaleType(ScalingUtils.ScaleType.FIT_CENTER);
            }
        } else {
            GenericDraweeHierarchy hierarchy2 = hSImageView.getHierarchy();
            if (hierarchy2 != null) {
                hierarchy2.setActualImageScaleType(ScalingUtils.ScaleType.FOCUS_CROP);
                hierarchy2.setActualImageFocusPoint(new PointF(0.5f, 0.0f));
            }
        }
        InterfaceC954850aqW interfaceC954850aqW = this.LIZIZ;
        if (UtilityKotlinExtentionsKt.LJIILJJIL(iImageModel)) {
            observableCreate = Observable.empty();
            Intrinsics.checkNotNullExpressionValue(observableCreate, "empty(...)");
        } else {
            observableCreate = Observable.create(new AOSubscribeS358S0200000_3(iImageModel, hSImageView, 4));
            Intrinsics.checkNotNullExpressionValue(observableCreate, "create(...)");
        }
        ProfileContextKt.LIZIZ(interfaceC954850aqW, observableCreate);
    }

    @Override // X.AbstractC954790aqQ, X.InterfaceC955240ar9
    public final void LJ(InterfaceC954800aqR interfaceC954800aqR) {
        Activity activityLIZ;
        boolean z;
        if (interfaceC954800aqR == null || (activityLIZ = C1295704vQ.LIZ(interfaceC954800aqR.getContext())) == null) {
            return;
        }
        String strUg0 = this.LIZIZ.ug0();
        Boolean value = C954940aqf.LIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        boolean zBooleanValue = value.booleanValue();
        String value2 = new SettingKey<String>() { // from class: X.0aqg
        }.getValue();
        Float value3 = LIVE_AUDIENCE_DEVICE_OVERALL_SCORE.INSTANCE.getValue();
        if (value3.floatValue() < new SettingKey<Float>() { // from class: X.01jy
            {
                Float.valueOf(0.0f);
            }
        }.getValue().floatValue() && value3.floatValue() > 0.0f) {
            z = false;
        } else {
            z = true;
        }
        HSImageView hSImageView = null;
        hybridCard = null;
        HybridCard hybridCard = null;
        if (z && strUg0 != null && strUg0.length() != 0 && zBooleanValue && value2 != null && value2.length() != 0) {
            IBaseBrowserService iBaseBrowserService = (IBaseBrowserService) ServiceManager.getService(IBaseBrowserService.class);
            if (iBaseBrowserService != null) {
                C07Y1 c07y1 = new C07Y1(value2);
                c07y1.LIZIZ("parallax_path", strUg0);
                HybridCard hybridCard2 = iBaseBrowserService.getHybridCard(activityLIZ, c07y1.LIZJ(), null);
                if (hybridCard2 != null) {
                    interfaceC954800aqR.addView(hybridCard2);
                    GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(hybridCard2, this.LJFF);
                    hybridCard = hybridCard2;
                }
            }
            this.LIZJ = hybridCard;
            return;
        }
        if (!C955110aqw.LIZ.getValue().LJIIIZ()) {
            return;
        }
        IImageModel iImageModelNl = this.LIZIZ.nl(DressType.PanelLoopWebp);
        if (iImageModelNl != null) {
            this.LIZLLL = iImageModelNl;
            hSImageView = new HSImageView(activityLIZ);
            interfaceC954800aqR.addView(hSImageView);
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(hSImageView, this.LJFF);
        }
        this.LJ = hSImageView;
    }
}
