package Y;

import X.C08VT;
import X.C0RVB;
import X.C1826060xVh;
import X.C1826230xVy;
import X.C1DWT;
import X.C700680RTr;
import X.C708970Rki;
import X.InterfaceC1377290lps;
import X.InterfaceC700130RRo;
import android.content.res.Resources;
import android.os.Bundle;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.mvp.model.LiveDataWrapper;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.sticker.dispatcher.request.RequestSource;
import com.ss.android.ugc.aweme.sticker.generic.model.GenericEffectPanelModel;
import com.ss.android.ugc.aweme.sticker.generic.model.GenericEffectPanelModelKt;
import com.ss.android.ugc.aweme.sticker.template.TaskStatus;
import com.ss.android.ugc.aweme.tools.infini.effect.slide.InfiniSlideSlipBottomStickerComponent;
import com.ss.android.ugc.aweme.tools.infini.effect.slide.refactor.InfiniSlideGroupComponent;
import com.ss.android.ugc.aweme.tools.infini.generictemplate.bigpanel.oneclickfilm.OneClickFilmPanelComponent;
import com.ss.android.ugc.aweme.tools.infini.generictemplate.edit.GenericTemplateEditComponent;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public class AObjectS290S0100000_36 implements C08VT {
    public final int $t;
    public Object l0;

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) throws Resources.NotFoundException {
        switch (this.$t) {
            case 0:
                onChanged$0(this, obj);
                break;
            case 1:
                onChanged$1(this, obj);
                break;
            case 2:
                onChanged$2(this, obj);
                break;
            case 3:
                onChanged$3(this, obj);
                break;
            case 4:
                onChanged$4(this, obj);
                break;
            case 5:
                onChanged$5(this, obj);
                break;
            case 6:
                onChanged$6(this, obj);
                break;
        }
    }

    public AObjectS290S0100000_36(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final void onChanged$3(AObjectS290S0100000_36 aObjectS290S0100000_36, Object obj) {
        OneClickFilmPanelComponent oneClickFilmPanelComponent = (OneClickFilmPanelComponent) aObjectS290S0100000_36.l0;
        oneClickFilmPanelComponent.b.isShowing(oneClickFilmPanelComponent.I0());
    }

    public static final void onChanged$1(AObjectS290S0100000_36 aObjectS290S0100000_36, Object obj) {
        TaskStatus taskStatus = (TaskStatus) obj;
        if (taskStatus != null && taskStatus.isRefreshState()) {
            ((C1826230xVy) aObjectS290S0100000_36.l0).A0().stickerChanges().refresh();
        }
    }

    public static final void onChanged$4(AObjectS290S0100000_36 aObjectS290S0100000_36, Object obj) {
        TaskStatus taskStatus = (TaskStatus) obj;
        if (taskStatus != null && taskStatus.isRefreshState()) {
            ((OneClickFilmPanelComponent) aObjectS290S0100000_36.l0).z0().stickerChanges().refresh();
        }
    }

    public static final void onChanged$0(AObjectS290S0100000_36 aObjectS290S0100000_36, Object obj) {
        C1826230xVy c1826230xVy = (C1826230xVy) aObjectS290S0100000_36.l0;
        if (c1826230xVy.c.isShowing(c1826230xVy.N0()) && Intrinsics.areEqual(obj, ((C1826230xVy) aObjectS290S0100000_36.l0).U0().r5())) {
            ((C1826230xVy) aObjectS290S0100000_36.l0).W0(null, true);
        }
    }

    public static final void onChanged$6(AObjectS290S0100000_36 aObjectS290S0100000_36, Object obj) {
        if (Intrinsics.areEqual(((GenericTemplateEditComponent) aObjectS290S0100000_36.l0).c.LIZLLL(), Boolean.TRUE) && Intrinsics.areEqual(obj, ((GenericTemplateEditComponent) aObjectS290S0100000_36.l0).ik().r5())) {
            GenericTemplateEditComponent genericTemplateEditComponent = (GenericTemplateEditComponent) aObjectS290S0100000_36.l0;
            if (genericTemplateEditComponent.f13348J != null) {
                genericTemplateEditComponent.O0();
            }
        }
    }

    public static final void onChanged$5(AObjectS290S0100000_36 aObjectS290S0100000_36, Object obj) throws Resources.NotFoundException {
        if (!((Boolean) obj).booleanValue()) {
            OneClickFilmPanelComponent oneClickFilmPanelComponent = (OneClickFilmPanelComponent) aObjectS290S0100000_36.l0;
            if (oneClickFilmPanelComponent.z) {
                oneClickFilmPanelComponent.show();
                ((OneClickFilmPanelComponent) aObjectS290S0100000_36.l0).s0();
                InterfaceC1377290lps interfaceC1377290lpsD0 = ((OneClickFilmPanelComponent) aObjectS290S0100000_36.l0).D0();
                if (interfaceC1377290lpsD0 != null) {
                    int iDip2Px = (int) UIUtils.dip2Px(((OneClickFilmPanelComponent) aObjectS290S0100000_36.l0).a, 284);
                    OneClickFilmPanelComponent.L0.getClass();
                    interfaceC1377290lpsD0.cj1(iDip2Px + OneClickFilmPanelComponent.V0);
                }
                ((OneClickFilmPanelComponent) aObjectS290S0100000_36.l0).z = false;
            }
        }
    }

    public static final void onChanged$2(AObjectS290S0100000_36 aObjectS290S0100000_36, Object obj) {
        List list;
        GenericEffectPanelModel genericEffectPanelModel;
        Effect effect;
        InterfaceC700130RRo interfaceC700130RRoK0;
        InterfaceC700130RRo interfaceC700130RRoK02;
        C0RVB c0rvbStickerChanges;
        MutableLiveData mutableLiveDataLIZIZ;
        InterfaceC700130RRo interfaceC700130RRoB;
        InterfaceC700130RRo interfaceC700130RRoB2;
        C0RVB c0rvbStickerChanges2;
        MutableLiveData mutableLiveDataLIZIZ2;
        LiveDataWrapper liveDataWrapper = (LiveDataWrapper) obj;
        if (liveDataWrapper != null && (list = (List) liveDataWrapper.LIZ) != null && (genericEffectPanelModel = (GenericEffectPanelModel) CollectionsKt___CollectionsKt.firstOrNull(list)) != null && (effect = GenericEffectPanelModelKt.getEffect(genericEffectPanelModel)) != null) {
            C1826230xVy c1826230xVy = (C1826230xVy) aObjectS290S0100000_36.l0;
            if (c1826230xVy.f3785t == null) {
                InfiniSlideSlipBottomStickerComponent infiniSlideSlipBottomStickerComponentX0 = c1826230xVy.X0();
                if (infiniSlideSlipBottomStickerComponentX0 == null || (interfaceC700130RRoB2 = infiniSlideSlipBottomStickerComponentX0.B()) == null || (c0rvbStickerChanges2 = interfaceC700130RRoB2.stickerChanges()) == null || (mutableLiveDataLIZIZ2 = c0rvbStickerChanges2.LIZIZ()) == null || mutableLiveDataLIZIZ2.getValue() == 0) {
                    InfiniSlideSlipBottomStickerComponent infiniSlideSlipBottomStickerComponentX02 = c1826230xVy.X0();
                    if (infiniSlideSlipBottomStickerComponentX02 == null || (interfaceC700130RRoB = infiniSlideSlipBottomStickerComponentX02.B()) == null || interfaceC700130RRoB.getCurrentEffect() == null) {
                        InfiniSlideGroupComponent infiniSlideGroupComponentZ0 = c1826230xVy.Z0();
                        if (infiniSlideGroupComponentZ0 == null || (interfaceC700130RRoK02 = infiniSlideGroupComponentZ0.K0()) == null || (c0rvbStickerChanges = interfaceC700130RRoK02.stickerChanges()) == null || (mutableLiveDataLIZIZ = c0rvbStickerChanges.LIZIZ()) == null || mutableLiveDataLIZIZ.getValue() == 0) {
                            InfiniSlideGroupComponent infiniSlideGroupComponentZ02 = c1826230xVy.Z0();
                            if ((infiniSlideGroupComponentZ02 == null || (interfaceC700130RRoK0 = infiniSlideGroupComponentZ02.K0()) == null || interfaceC700130RRoK0.getCurrentEffect() == null) && c1826230xVy.A0().getCurrentEffect() == null && !c1826230xVy.x && c1826230xVy.c.isShowing(c1826230xVy.N0())) {
                                C1826230xVy c1826230xVy2 = (C1826230xVy) aObjectS290S0100000_36.l0;
                                RequestSource requestSource = RequestSource.UI_CLICK;
                                C1826060xVh c1826060xVh = c1826230xVy2.L;
                                Bundle bundle = new Bundle();
                                bundle.putString("tab_type", "main_panel");
                                C700680RTr c700680RTrLIZIZ = C708970Rki.LIZIZ(effect, 0, requestSource, null, bundle, c1826060xVh, null, 0, "热门", true, false, false, null, 3620);
                                c1826230xVy2.x = true;
                                c1826230xVy2.v = c700680RTrLIZIZ;
                                C1DWT c1dwt = C1DWT.LIZIZ;
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("pinRequest，effect: ");
                                sb.append(effect.getName());
                                sb.append(", effectId: ");
                                sb.append(effect.getEffectId());
                                ToolsLogUtil.i(c1dwt, "generic_effect_panel", StringBuilderCache.release(sb));
                                c1826230xVy2.a1(c700680RTrLIZIZ);
                            }
                        }
                    }
                }
            }
        }
    }
}
