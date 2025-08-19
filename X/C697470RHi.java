package X;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.sticker.model.FaceStickerBean;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.effectmanager.effect.model.EffectCategoryModel;
import com.tt.miniapphost.AppbrandHostConstants;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0RHi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C697470RHi {
    public static String LIZLLL(Effect effect) {
        return C697500RHl.LIZ(effect);
    }

    public static String LIZJ(Effect effect) {
        String effectId;
        if (effect == null || (effectId = effect.getEffectId()) == null) {
            return "";
        }
        return effectId;
    }

    public static String LJFF(Effect effect) {
        String effect_id;
        if (effect == null || (effect_id = effect.getEffect_id()) == null) {
            return "";
        }
        return effect_id;
    }

    public static String LIZIZ(C0R1H c0r1h) {
        Integer numValueOf;
        if (c0r1h != null) {
            numValueOf = Integer.valueOf(c0r1h.getCameraFacing());
        } else {
            numValueOf = null;
        }
        return C424650GeC.LIZ(numValueOf);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static String LJ(InterfaceC697230RGk interfaceC697230RGk) {
        FaceStickerBean currentSticker;
        C0RW2 c0rw2;
        int i;
        if (interfaceC697230RGk == null || (currentSticker = interfaceC697230RGk.getCurrentSticker()) == null || (c0rw2 = (C0RW2) interfaceC697230RGk.B().stickerChanges().LJIIJJI().getValue()) == null || c0rw2.LIZLLL || Intrinsics.areEqual(currentSticker, FaceStickerBean.NONE) || (i = c0rw2.LIZJ) < 0) {
            return "";
        }
        return String.valueOf(i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static String LJI(InterfaceC697230RGk interfaceC697230RGk) {
        FaceStickerBean currentSticker;
        C0RW2 c0rw2;
        if (interfaceC697230RGk != null && (currentSticker = interfaceC697230RGk.getCurrentSticker()) != null && (c0rw2 = (C0RW2) interfaceC697230RGk.B().stickerChanges().LJIIJJI().getValue()) != null && !c0rw2.LIZLLL && !Intrinsics.areEqual(currentSticker, FaceStickerBean.NONE)) {
            List<EffectCategoryModel> listLIZIZ = C414600G7j.LIZIZ(interfaceC697230RGk.B().LJJIJIIJIL().LJIIIZ());
            int size = listLIZIZ.size();
            int i = c0rw2.LIZIZ;
            if (size > i && i >= 0) {
                return listLIZIZ.get(i).getName();
            }
        }
        return "";
    }

    public static void LIZ(final int i, final int i2, final String str, final long j, final String str2, final String str3, final ShortVideoContext context) {
        Intrinsics.checkNotNullParameter(context, "context");
        CreativeMonitorExperiment.LJII("custom_prop_export_state", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.sticker.types.DiyPropMobHelper$Companion$exportMob$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                creativeMobEvent.appendParam("success", i);
                creativeMobEvent.appendParam("errorCode", i2);
                creativeMobEvent.appendParam(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, str);
                creativeMobEvent.appendParam("duration", j);
                creativeMobEvent.appendParam("template_id", str2);
                creativeMobEvent.appendParam("custom_id", str3);
                creativeMobEvent.appendParam("shoot_way", context.getEditReportModel().getShootWay());
                creativeMobEvent.appendParam("enter_from", context.getEditReportModel().getEnterFrom());
                creativeMobEvent.appendParam("creation_id", context.F);
                return Unit.INSTANCE;
            }
        });
    }
}
