package X;

import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.broadcast.api.IBroadcastService;
import com.bytedance.android.live.broadcastgame.api.model.InteractID;
import com.bytedance.android.live.broadcastgame.api.model.ReloadPanelType;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.effect.api.LiveEffectContext;
import com.bytedance.android.live.effect.api.LiveEffectContextFactoryDelegate$Type;
import com.bytedance.android.live.liveinteract.api.utils.LiveSeiUtil;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.event.ChangeStickerEvent;
import com.bytedance.android.livesdk.chatroom.event.ChangeStickerEventV2;
import com.bytedance.android.livesdk.chatroom.event.ChangeStickerListener;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.widget.LiveDialog;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.effectmanager.common.task.ExceptionResult;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.List;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import org.json.JSONObject;

/* renamed from: X.0n3b, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1424240n3b extends AbstractC1410130mgq<C1424250n3c, Object> {
    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(Object obj, CallContext context) {
        final long jLongValue;
        boolean z;
        RoomContext roomContextLIZLLL;
        InterfaceC1162704Zy<String> interfaceC1162704ZyCo1;
        InterfaceC1702306eo<Boolean> interfaceC1702306eoIsAnchor;
        LiveMode value;
        InterfaceC1702306eo<LiveMode> interfaceC1702306eoYl1;
        Long longOrNull;
        final C1424250n3c params = (C1424250n3c) obj;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        final String strLIZJ = params.LIZJ();
        if (strLIZJ == null) {
            strLIZJ = "";
        }
        String strLIZ = params.LIZ();
        if (strLIZ != null && (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(strLIZ)) != null) {
            jLongValue = longOrNull.longValue();
        } else {
            jLongValue = 0;
        }
        final boolean zAreEqual = Intrinsics.areEqual(params.LIZLLL(), Boolean.TRUE);
        final Bundle bundle = new Bundle();
        String strLIZIZ = params.LIZIZ();
        boolean z2 = true;
        if (strLIZIZ != null) {
            try {
                JSONObject rawSeiJsonObject = LiveSeiUtil.INSTANCE.getRawSeiJsonObject(strLIZIZ);
                rawSeiJsonObject.optString("event_page");
                if (C1624406Hn.LIZ.getValue().booleanValue()) {
                    if (rawSeiJsonObject.optInt("interact_tool_version_type") == 1) {
                        z = true;
                    } else {
                        z = false;
                    }
                    bundle.putBoolean("extra_key_enable_debug_mode", z);
                    bundle.putString("extra_key_debug_schema_url", rawSeiJsonObject.optString("interact_tool_debug_schema"));
                }
                bundle.putBoolean("force_replace_other", rawSeiJsonObject.optBoolean("force_replace_other"));
                bundle.putString("replace_dialog_content", rawSeiJsonObject.optString("effect_replace_tip"));
                bundle.putString("challenge_id", rawSeiJsonObject.optString("upload_score_id"));
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.l.bro1.j.new.UpdateLivePanelEffectMethod", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        if (!C1424270n3e.LIZ.getValue().booleanValue() && C1424180n3V.LIZ.getValue().LIZIZ() && Intrinsics.areEqual(strLIZJ, C1431860nFt.LIZJ)) {
            List<String> list = LiveEffectContext.LJII;
            if (!C1435400nLb.LIZ(LiveEffectContextFactoryDelegate$Type.DEFAULT).LIZ().getCurrentSticker(C1431860nFt.LIZLLL).isEmpty()) {
                C2359291HGy.LIZLLL().sendLog("livesdk_anchor_interactive_extension_conflict_popup", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("action_type", "show")), IRoom.class);
                View viewInflate = LayoutInflater.from(context.getContext()).inflate(R.layout.__res_0x7f0d4226, (ViewGroup) null);
                Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.title);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.uvg);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
                ((TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById).setText("请先退出当前互动工具");
                ((TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2).setText("最多可同时使用一种特效/互动工具");
                C0BVD c0bvdLIZ = C0BVD.LIZ();
                Context context2 = context.getContext();
                c0bvdLIZ.getClass();
                LiveDialog.Builder builder = new LiveDialog.Builder(context2, 4);
                C297850BfA c297850BfA = builder.LIZ;
                c297850BfA.LJIIJJI = false;
                c297850BfA.LJFF = viewInflate;
                builder.LIZJ(0, "我知道了", new DialogInterface.OnClickListener() { // from class: X.0n3f
                    @Override // android.content.DialogInterface.OnClickListener
                    public final void onClick(DialogInterface dialogInterface, int i) {
                        dialogInterface.dismiss();
                    }
                });
                builder.LIZLLL(0, true);
                builder.LJII();
                finishWithFailure();
                return;
            }
        }
        C04YG c04yg = RoomContext.R9;
        RoomContext roomContextLIZLLL2 = C04YG.LIZLLL(c04yg, null, 0L, 3);
        if (roomContextLIZLLL2 != null && (interfaceC1702306eoIsAnchor = roomContextLIZLLL2.isAnchor()) != null && interfaceC1702306eoIsAnchor.getValue().booleanValue()) {
            RoomContext roomContextLIZLLL3 = C04YG.LIZLLL(c04yg, null, 0L, 3);
            if (roomContextLIZLLL3 != null && (interfaceC1702306eoYl1 = roomContextLIZLLL3.Yl1()) != null) {
                value = interfaceC1702306eoYl1.getValue();
            } else {
                value = null;
            }
            if (value != LiveMode.VIDEO) {
                ToastUtil.centerToast(R.string.__res_0x7f11b061);
                finishWithFailure();
                return;
            }
        }
        if (strLIZJ.length() != 0) {
            z2 = false;
        }
        if (!z2 && jLongValue != 0) {
            if (Intrinsics.areEqual(strLIZJ, "zongyiyouxi")) {
                RxBus.LIZJ().LIZ(new ChangeStickerEventV2(strLIZJ, String.valueOf(jLongValue), zAreEqual, new ChangeStickerListener() { // from class: X.0n3d
                    @Override // com.bytedance.android.livesdk.chatroom.event.ChangeStickerListener
                    public final void onResult(boolean z3, String failMsg) {
                        Intrinsics.checkNotNullParameter(failMsg, "failMsg");
                        if (z3) {
                            this.LIZ.finishWithSuccess();
                        } else {
                            this.LIZ.finishWithFailure();
                        }
                    }
                }));
                return;
            }
            String str = C1431860nFt.LIZLLL;
            if (Intrinsics.areEqual(strLIZJ, str) && C04YG.LIZLLL(c04yg, null, 0L, 3) == null) {
                RxBus.LIZJ().LIZ(new Object() { // from class: X.0n3h
                });
                finishWithFailure();
                return;
            }
            if (C1424180n3V.LIZ.getValue().LIZIZ() && Intrinsics.areEqual(strLIZJ, str) && (roomContextLIZLLL = C04YG.LIZLLL(c04yg, null, 0L, 3)) != null && (interfaceC1162704ZyCo1 = roomContextLIZLLL.co1()) != null) {
                interfaceC1162704ZyCo1.setValue(String.valueOf(jLongValue));
            }
            List<String> list2 = LiveEffectContext.LJII;
            C1435400nLb.LIZ(LiveEffectContextFactoryDelegate$Type.DEFAULT).LIZLLL().fetchEffect(String.valueOf(jLongValue), new IFetchEffectListener() { // from class: X.0n3k
                @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener
                public final void onStart(Effect effect) {
                }

                @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
                public final void onSuccess(Effect effect) {
                    String strLIZIZ2;
                    final Effect effect2 = effect;
                    if (effect2 != null) {
                        final String str2 = strLIZJ;
                        final C1424240n3b c1424240n3b = this;
                        final boolean z3 = zAreEqual;
                        C1424250n3c c1424250n3c = params;
                        final long j = jLongValue;
                        Bundle bundle2 = bundle;
                        if (Intrinsics.areEqual(str2, C1431860nFt.LIZLLL)) {
                            c1424240n3b.getClass();
                            if (z3 && (strLIZIZ2 = c1424250n3c.LIZIZ()) != null) {
                                try {
                                    JSONObject rawSeiJsonObject2 = LiveSeiUtil.INSTANCE.getRawSeiJsonObject(strLIZIZ2);
                                    IBroadcastService iBroadcastService = (IBroadcastService) ServiceManager.getService(IBroadcastService.class);
                                    if (iBroadcastService != null) {
                                        String strValueOf = String.valueOf(j);
                                        String strOptString = rawSeiJsonObject2.optString("interact_tool_name", "");
                                        int value2 = InteractID.InteractLoki.getValue();
                                        String strOptString2 = rawSeiJsonObject2.optString("event_page");
                                        if (strOptString2 == null) {
                                            strOptString2 = "interactive_extension_detailpage";
                                        }
                                        iBroadcastService.putInteractToolsMobInfo(strValueOf, new C1425110n50(strOptString, value2, strOptString2, rawSeiJsonObject2.optString("interact_tool_info", "")));
                                    }
                                } catch (Exception e2) {
                                    CatcherTrace.reportThrowable(e2, "c.b.a.l.bro1.j.new.UpdateLivePanelEffectMethod", "putInteractMobInfo", "java/lang/Exception", ProfileManager.VERSION);
                                }
                            }
                        }
                        RxBus.LIZJ().LIZ(new ChangeStickerEvent(str2, effect2, z3, new ChangeStickerListener() { // from class: X.0n3U
                            @Override // com.bytedance.android.livesdk.chatroom.event.ChangeStickerListener
                            public final void onResult(boolean z4, String failMsg) {
                                InterfaceC1162704Zy<String> interfaceC1162704ZyCo12;
                                InterfaceC1162704Zy<String> interfaceC1162704ZyCo13;
                                Intrinsics.checkNotNullParameter(failMsg, "failMsg");
                                if (z4) {
                                    c1424240n3b.finishWithSuccess();
                                    if (C1424180n3V.LIZ.getValue().LIZIZ() && Intrinsics.areEqual(str2, C1431860nFt.LIZLLL)) {
                                        C1424240n3b c1424240n3b2 = c1424240n3b;
                                        long j2 = j;
                                        boolean z5 = z3;
                                        Effect effect3 = effect2;
                                        c1424240n3b2.getClass();
                                        RoomContext roomContextLIZLLL4 = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
                                        if (roomContextLIZLLL4 != null && (interfaceC1162704ZyCo13 = roomContextLIZLLL4.co1()) != null) {
                                            interfaceC1162704ZyCo13.setValue(null);
                                        }
                                        RxBus.LIZJ().LIZ(new C1463170o4O(String.valueOf(j2), ReloadPanelType.FROM_CAHCE, z5, false, 8));
                                        if (z5) {
                                            C1424190n3W.LIZ(effect3.getEffectId());
                                            return;
                                        } else {
                                            RxBus.LIZJ().LIZ(new C1424020n3F(String.valueOf(j2)));
                                            return;
                                        }
                                    }
                                    return;
                                }
                                if (C1424180n3V.LIZ.getValue().LIZIZ() && Intrinsics.areEqual(str2, C1431860nFt.LIZLLL)) {
                                    IBroadcastService iBroadcastService2 = (IBroadcastService) ServiceManager.getService(IBroadcastService.class);
                                    if (iBroadcastService2 != null) {
                                        iBroadcastService2.removeInteractToolsMobInfo(String.valueOf(j));
                                    }
                                    RoomContext roomContextLIZLLL5 = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
                                    if (roomContextLIZLLL5 != null && (interfaceC1162704ZyCo12 = roomContextLIZLLL5.co1()) != null) {
                                        interfaceC1162704ZyCo12.setValue(null);
                                    }
                                    if (failMsg.length() > 0) {
                                        ToastUtil.centerToast(failMsg);
                                    }
                                }
                                c1424240n3b.finishWithFailure();
                            }
                        }, bundle2));
                    }
                }

                @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener
                public final void onFail(Effect effect, ExceptionResult e2) {
                    RoomContext roomContextLIZLLL4;
                    InterfaceC1162704Zy<String> interfaceC1162704ZyCo12;
                    Intrinsics.checkNotNullParameter(e2, "e");
                    if (C1424180n3V.LIZ.getValue().LIZIZ() && Intrinsics.areEqual(strLIZJ, C1431860nFt.LIZLLL) && (roomContextLIZLLL4 = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3)) != null && (interfaceC1162704ZyCo12 = roomContextLIZLLL4.co1()) != null) {
                        interfaceC1162704ZyCo12.setValue(null);
                    }
                    this.finishWithFailure();
                }
            });
            return;
        }
        if (Intrinsics.areEqual(strLIZJ, "zongyiyouxi") && !zAreEqual) {
            RxBus.LIZJ().LIZ(new ChangeStickerEventV2(strLIZJ, "", false, new ChangeStickerListener() { // from class: X.0n3a
                @Override // com.bytedance.android.livesdk.chatroom.event.ChangeStickerListener
                public final void onResult(boolean z3, String failMsg) {
                    Intrinsics.checkNotNullParameter(failMsg, "failMsg");
                    if (z3) {
                        this.LIZ.finishWithSuccess();
                    } else {
                        this.LIZ.finishWithFailure();
                    }
                }
            }));
        }
        finishWithFailure();
    }
}
