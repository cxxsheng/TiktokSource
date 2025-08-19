package Y;

import X.AbstractC1367010lZI;
import X.C0GFA;
import X.C0TV9;
import X.C1333020kgT;
import com.bytedance.android.ug.Log;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.aigc.model.AiProfileModelResponse;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitModelListResponse;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import kotlin.jvm.functions.Function1;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public class AObjectS300S0100000_9 implements Function1 {
    public final int $t;
    public Object l0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            case 4:
                return invoke$4(this, obj);
            default:
                return null;
        }
    }

    public AObjectS300S0100000_9(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final Object invoke$1(AObjectS300S0100000_9 aObjectS300S0100000_9, Object obj) {
        ((IExternalService) obj).monitorService().provideMobService().onEventV3("shoot", ((EventMapBuilder) aObjectS300S0100000_9.l0).builder());
        return null;
    }

    public static final Object invoke$3(AObjectS300S0100000_9 aObjectS300S0100000_9, Object obj) {
        Throwable th = (Throwable) aObjectS300S0100000_9.l0;
        EventMapBuilder eventMapBuilder = (EventMapBuilder) obj;
        eventMapBuilder.appendParam("crash_string", th.toString());
        eventMapBuilder.appendParam("crash_stacktrace", C0TV9.LIZ(th));
        return null;
    }

    public static final Object invoke$4(AObjectS300S0100000_9 aObjectS300S0100000_9, Object obj) {
        ((IExternalService) obj).monitorService().provideMobService().onEventV3("shoot", ((EventMapBuilder) aObjectS300S0100000_9.l0).builder());
        return null;
    }

    public static final Object invoke$0(AObjectS300S0100000_9 aObjectS300S0100000_9, Object obj) throws JSONException {
        AbstractC1367010lZI abstractC1367010lZI = (AbstractC1367010lZI) aObjectS300S0100000_9.l0;
        JSONObject jSONObject = (JSONObject) obj;
        abstractC1367010lZI.getClass();
        try {
            jSONObject.put("time", System.currentTimeMillis() - abstractC1367010lZI.h);
            return null;
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.t.v.ada.avl", "lamvdet2fwin3", "org/json/JSONException", ProfileManager.VERSION);
            return null;
        }
    }

    public static final Object invoke$2(AObjectS300S0100000_9 aObjectS300S0100000_9, Object obj) {
        final C1333020kgT c1333020kgT = (C1333020kgT) aObjectS300S0100000_9.l0;
        c1333020kgT.getClass();
        Log.d("lora_portrait", "start loading lora portrait data");
        c1333020kgT.d = ((IExternalService) obj).aiCreationService().loadLoraMultiPortraitDataList("prop_detail", new C0GFA() { // from class: X.0Gri
            @Override // X.C0GFA
            public final void onGetDefaultPortraitModel(AiProfileModelResponse aiProfileModelResponse) {
            }

            @Override // X.C0GFA
            public final void onGetLoraMultiPortraitListFailed(AiPortraitModelListResponse aiPortraitModelListResponse) {
                ToolsLogUtil.i(C0GIK.LIZIZ, "onGetLoraMultiPortraitListFailed from prop_detail");
                K k = c1333020kgT.mView;
                if (k != 0) {
                    ((InterfaceC433050Grk) k).onLoadMultiPortraitListFailed();
                }
            }

            @Override // X.C0GFA
            public final void onGetLoraMultiPortraitListSuccess(AiPortraitModelListResponse aiPortraitModelListResponse) {
                ToolsLogUtil.i(C0GIK.LIZIZ, "onGetLoraMultiPortraitListSuccess from prop_detail");
                K k = c1333020kgT.mView;
                if (k != 0) {
                    ((InterfaceC433050Grk) k).onLoadMultiPortraitListSuccess(aiPortraitModelListResponse);
                }
            }

            @Override // X.C0GFA
            public final void onGetUserSwitchPortraitModel(AiProfileModelResponse aiProfileModelResponse, AiPortraitModelListResponse aiPortraitModelListResponse) {
                boolean zEquals;
                ToolsLogUtil.i(C0GIK.LIZIZ, "onGetUserSwitchPortraitModel from prop_detail");
                if (aiPortraitModelListResponse != null && aiPortraitModelListResponse.getModelInfo() != null) {
                    zEquals = Boolean.TRUE.equals(aiPortraitModelListResponse.getModelInfo().getHasCreatedModel());
                } else {
                    zEquals = true;
                }
                if (c1333020kgT.mView != 0) {
                    if (aiProfileModelResponse.getModel() != null && aiProfileModelResponse.getModel().getTaskStatus().intValue() != 3) {
                        ((InterfaceC433050Grk) c1333020kgT.mView).onLoadProfilePortraitSuccess(new C433060Grl(aiProfileModelResponse, zEquals));
                    } else {
                        ((InterfaceC433050Grk) c1333020kgT.mView).onLoadProfilePortraitFailed(new C433060Grl(aiProfileModelResponse, zEquals));
                    }
                }
            }
        });
        return null;
    }
}
