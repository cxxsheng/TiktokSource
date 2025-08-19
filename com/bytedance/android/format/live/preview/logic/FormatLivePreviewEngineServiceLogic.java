package com.bytedance.android.format.live.preview.logic;

import X.C2277211Dy0;
import X.C2277411DyK;
import X.C2277581Dyb;
import X.C2277701Dyn;
import X.C2277891Dz6;
import X.C2277931DzA;
import X.InterfaceC1162204Zt;
import X.InterfaceC1162704Zy;
import X.InterfaceC1702306eo;
import X.InterfaceC1728110uxi;
import X.InterfaceC2277881Dz5;
import android.os.Bundle;
import com.bytedance.android.format.live.rips.servicelogic.FormatLiveEngineServiceLogic;
import com.bytedance.android.format.live.rips.servicelogic.FormatLiveLogServiceLogic;
import com.bytedance.android.format.model.FormatLivePlayInfo;
import com.bytedance.android.format.utils.FormatUtil;
import com.bytedance.android.formatapi.roomenter.FormatLivePreviewType;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.util.HashMap;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes46.dex */
public final class FormatLivePreviewEngineServiceLogic extends FormatLiveEngineServiceLogic {
    public final Bundle k;

    @Override // com.bytedance.android.format.live.rips.servicelogic.FormatLiveEngineServiceLogic
    public final InterfaceC2277881Dz5 LJIIZILJ() {
        return new C2277411DyK(this);
    }

    @Override // com.bytedance.android.format.live.rips.servicelogic.FormatLiveEngineServiceLogic, com.ss.android.ugc.aweme.rips2.RipsServiceLogic, X.InterfaceC1738350vEE
    public final void onCreate() {
        super.onCreate();
        try {
            String string = this.k.getString("format_live_play_id", "");
            Intrinsics.checkNotNull(string);
            FormatLivePlayInfo formatLivePlayInfoLIZ = C2277211Dy0.LIZ(string);
            if (formatLivePlayInfoLIZ == null) {
                this.f.LIZ(C2277891Dz6.class, null);
            } else {
                LJIJJ(formatLivePlayInfoLIZ);
            }
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.for.l.pre2.log1.FormatLivePreviewEngineServiceLogic", "parsePlayInfo", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FormatLivePreviewEngineServiceLogic(InterfaceC1728110uxi ripsContext) {
        super(ripsContext);
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        Bundle bundle = (Bundle) getInjectionAware().LIZ(Bundle.class, "fragmentArguments");
        this.k = bundle == null ? new Bundle() : bundle;
    }

    @Override // com.bytedance.android.format.live.rips.servicelogic.FormatLiveEngineServiceLogic
    public final void LJIJJ(FormatLivePlayInfo playInfo) {
        Integer value;
        FormatLiveLogServiceLogic formatLiveLogServiceLogicLJIJI;
        C2277701Dyn c2277701DynLIZIZ;
        C2277701Dyn c2277701DynLIZIZ2;
        InterfaceC1702306eo<Integer> interfaceC1702306eoBl1;
        Intrinsics.checkNotNullParameter(playInfo, "playInfo");
        C2277931DzA c2277931DzA = LJIJ().c;
        if (c2277931DzA != null) {
            InterfaceC1162704Zy<FormatLivePlayInfo> interfaceC1162704ZyOl1 = c2277931DzA.ol1();
            if (interfaceC1162704ZyOl1 != null) {
                interfaceC1162704ZyOl1.setValue(playInfo);
            }
            InterfaceC1162204Zt<Integer> interfaceC1162204ZtKl1 = c2277931DzA.Kl1();
            if (interfaceC1162204ZtKl1 != null) {
                interfaceC1162204ZtKl1.setValue(Integer.valueOf(playInfo.getTaskType()));
            }
            InterfaceC1162204Zt<Integer> interfaceC1162204ZtAl1 = c2277931DzA.Al1();
            if (interfaceC1162204ZtAl1 != null) {
                interfaceC1162204ZtAl1.setValue(Integer.valueOf(playInfo.getPlayType()));
            }
        }
        new C2277411DyK(this).LJ(playInfo);
        C2277931DzA c2277931DzA2 = LJIJ().c;
        if (c2277931DzA2 != null && (interfaceC1702306eoBl1 = c2277931DzA2.Bl1()) != null) {
            value = interfaceC1702306eoBl1.getValue();
        } else {
            value = null;
        }
        int type = FormatLivePreviewType.MANUFACTURE_PREVIEW.getType();
        if (value != null && value.intValue() == type) {
            FormatLiveLogServiceLogic formatLiveLogServiceLogicLJIJI2 = LJIJI();
            if (formatLiveLogServiceLogicLJIJI2 != null) {
                HashMap map = new HashMap();
                TransmitHandler transmitHandler = FormatUtil.LIZ;
                map.put("production_type", FormatUtil.LJII(playInfo.getTaskType()));
                map.put("production_name", FormatUtil.LJIIIZ(playInfo));
                C2277581Dyb interactPlayData = playInfo.getInteractPlayData();
                if (interactPlayData != null && (c2277701DynLIZIZ2 = interactPlayData.LIZIZ()) != null) {
                    map.put("play_script_id", String.valueOf(c2277701DynLIZIZ2.LJFF()));
                }
                formatLiveLogServiceLogicLJIJI2.LJIIZILJ("format_production_detail_page_show", map);
                return;
            }
            return;
        }
        int type2 = FormatLivePreviewType.MANUFACTURE_EDIT.getType();
        if (value == null || value.intValue() != type2 || (formatLiveLogServiceLogicLJIJI = LJIJI()) == null) {
            return;
        }
        HashMap map2 = new HashMap();
        TransmitHandler transmitHandler2 = FormatUtil.LIZ;
        map2.put("production_type", FormatUtil.LJII(playInfo.getTaskType()));
        map2.put("production_name", FormatUtil.LJIIIZ(playInfo));
        C2277581Dyb interactPlayData2 = playInfo.getInteractPlayData();
        if (interactPlayData2 != null && (c2277701DynLIZIZ = interactPlayData2.LIZIZ()) != null) {
            map2.put("play_script_id", String.valueOf(c2277701DynLIZIZ.LJFF()));
        }
        map2.put("scene_tab_name", "avatar_interactive");
        formatLiveLogServiceLogicLJIJI.LJIIZILJ("format_production_preview_page_show", map2);
    }
}
