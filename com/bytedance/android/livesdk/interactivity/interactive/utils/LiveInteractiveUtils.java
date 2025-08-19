package com.bytedance.android.livesdk.interactivity.interactive.utils;

import X.AnonymousClass0701;
import X.C07JV;
import X.C1520605qb;
import X.C1621630sBy;
import X.C1712206gP;
import Y.AConsumerS91S0100000_3;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.live.base.model.ModelUtilsKt;
import com.bytedance.android.live.base.model.message.IActivityInteractiveMessage;
import com.bytedance.android.live.base.model.message.IVSInteractiveMessage;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.liveinteract.api.utils.LiveSeiUtil;
import com.bytedance.android.livesdk.chatroom.vs_base.base.util.VSOptimizeUtils;
import com.bytedance.android.livesdk.utils.TimeUtil;
import com.bytedance.android.livesdk.vs.model.message.VSBaseMessage;
import com.bytedance.android.livesdk.vs.model.message.VSInRoomBannerMessage;
import com.bytedance.android.livesdk.vs.model.message.VSMessageType;
import com.bytedance.android.livesdkapi.model.VSOptimizeConfig;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.ss.ugc.live.sdk.message.data.IMessage;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes34.dex */
public final class LiveInteractiveUtils {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final int LIZ() {
        return C1621630sBy.LIZJ(175.0f);
    }

    @JvmStatic
    public static final int LIZIZ() {
        return C1621630sBy.LIZJ(130.0f);
    }

    @JvmStatic
    public static final long LIZJ(DataCenter dataCenter) {
        long jLIZJ;
        String value;
        if (dataCenter == null) {
            jLIZJ = 0;
        } else {
            try {
                MutableLiveData<String> seiUpdate = AnonymousClass0701.LJIIIIZZ().getSeiUpdate();
                if (seiUpdate != null && (value = seiUpdate.getValue()) != null) {
                    jLIZJ = LiveSeiUtil.INSTANCE.getRawSeiJsonObject(value).optLong("ts", TimeUtil.LIZJ());
                } else {
                    jLIZJ = TimeUtil.LIZJ();
                }
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.int.int5.ut.liv699", "gseitiinmil4", "org/json/JSONException", ProfileManager.VERSION);
                ALogger.e("LiveInteractiveUtils", e);
                jLIZJ = TimeUtil.LIZJ();
            }
        }
        return jLIZJ / 1000;
    }

    @JvmStatic
    public static final Disposable LJ(DataCenter dataCenter, Function0<Unit> consumer) {
        C1520605qb c1520605qbLJIIJ;
        Intrinsics.checkNotNullParameter(consumer, "consumer");
        C07JV c07jvLJIJI = AnonymousClass0701.LJIJI(dataCenter, null);
        if (c07jvLJIJI != null && (c1520605qbLJIIJ = c07jvLJIJI.LJIIJ()) != null) {
            if (c1520605qbLJIIJ.LIZLLL.LIZIZ.c.booleanValue()) {
                consumer.invoke();
                return null;
            }
            return c1520605qbLJIIJ.LIZLLL.LIZIZ.delay(((VSOptimizeConfig) VSOptimizeUtils.LIZ.getValue()).getInteractionLazyTime(), TimeUnit.MILLISECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(consumer, (Function0<Unit>) 789), 518));
        }
        consumer.invoke();
        return null;
    }

    @JvmStatic
    public static final void LIZLLL(IMessage iMessage, Function1<? super IActivityInteractiveMessage, Unit> onInteractiveMessage, Function1<? super IVSInteractiveMessage, Unit> onVSInteractiveMessage, Function1<? super VSInRoomBannerMessage, Unit> onRoomBannerMessage) {
        String messageMethod;
        FlexModel flexModel;
        Intrinsics.checkNotNullParameter(onInteractiveMessage, "onInteractiveMessage");
        Intrinsics.checkNotNullParameter(onVSInteractiveMessage, "onVSInteractiveMessage");
        Intrinsics.checkNotNullParameter(onRoomBannerMessage, "onRoomBannerMessage");
        VSBaseMessage vSBaseMessage = null;
        if (iMessage != null) {
            messageMethod = iMessage.getMessageMethod();
        } else {
            messageMethod = null;
        }
        VSMessageType vSMessageType = VSMessageType.INSTANCE;
        if (Intrinsics.areEqual(messageMethod, C1712206gP.LIZ(vSMessageType.getACTIVITY_INTERACTIVE_MESSAGE()))) {
            if ((iMessage instanceof IActivityInteractiveMessage) && iMessage != null) {
                onInteractiveMessage.invoke(iMessage);
                return;
            }
            return;
        }
        if (Intrinsics.areEqual(messageMethod, C1712206gP.LIZ(vSMessageType.getVS_INTERACTIVE_MESSAGE()))) {
            if (!(iMessage instanceof IVSInteractiveMessage) || iMessage == null) {
                return;
            }
            onVSInteractiveMessage.invoke(iMessage);
            return;
        }
        if (!Intrinsics.areEqual(messageMethod, C1712206gP.LIZ(vSMessageType.getIN_ROOM_BANNER_MESSAGE()))) {
            return;
        }
        if ((iMessage instanceof FlexModel) && (flexModel = (FlexModel) iMessage) != null) {
            vSBaseMessage = (VSBaseMessage) ModelUtilsKt.callCastToWithoutTypeChecking(flexModel, VSInRoomBannerMessage.class);
        }
        VSInRoomBannerMessage vSInRoomBannerMessage = (VSInRoomBannerMessage) vSBaseMessage;
        if (vSInRoomBannerMessage == null || vSInRoomBannerMessage.getPosition() != VSInRoomBannerMessage.Companion.getPOSITION_ACTIVITY_VS_INTERACTIVE()) {
            return;
        }
        onRoomBannerMessage.invoke(vSInRoomBannerMessage);
    }
}
