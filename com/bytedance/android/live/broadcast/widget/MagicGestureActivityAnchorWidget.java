package com.bytedance.android.live.broadcast.widget;

import X.C1423130n1o;
import X.C1423820n2v;
import X.C1431860nFt;
import X.C1435400nLb;
import X.C2472409fj;
import X.InterfaceC1423830n2w;
import X.InterfaceC1423870n30;
import X.InterfaceC639450Ovs;
import Y.AConsumerS117S0100000_30;
import android.text.TextUtils;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.broadcast.widget.MagicGestureActivityAnchorWidget;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget;
import com.bytedance.android.live.effect.api.LiveEffectContext;
import com.bytedance.android.live.effect.api.LiveEffectContextFactoryDelegate$Type;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.depend.model.Sticker;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.effectmanager.common.task.ExceptionResult;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import io.reactivex.Single;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.functions.BiConsumer;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes25.dex */
public final class MagicGestureActivityAnchorWidget extends LiveRecyclableWidget implements OnMessageListener, Observer<KVData> {
    public final InterfaceC639450Ovs a;
    public IMessageManager b;
    public Sticker c;
    public C2472409fj d;
    public final CompositeDisposable e;

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onInit(Object[] objArr) {
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onUnload() {
        IMessageManager iMessageManager = this.b;
        if (iMessageManager != null) {
            iMessageManager.removeMessageListener(MessageType.MAGIC_GESTURE_ACTIVITY_MESSAGE.getIntType(), this);
        }
        this.e.dispose();
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null) {
            dataCenter.removeObserver(this);
        }
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
    public final void onMessage(IMessage iMessage) {
        if (iMessage != null && (iMessage instanceof C2472409fj)) {
            Kg((C2472409fj) iMessage);
        }
    }

    public MagicGestureActivityAnchorWidget(InterfaceC639450Ovs liveStream) {
        Intrinsics.checkNotNullParameter(liveStream, "liveStream");
        this.a = liveStream;
        this.e = new CompositeDisposable();
    }

    public final void onEvent(C1423130n1o c1423130n1o) {
        C2472409fj c2472409fj = new C2472409fj();
        c2472409fj.a = c1423130n1o.LIZ;
        c2472409fj.c = c1423130n1o.LIZJ;
        c2472409fj.b = c1423130n1o.LIZIZ;
        c2472409fj.e = c1423130n1o.LJ;
        c2472409fj.d = c1423130n1o.LIZLLL;
        Kg(c2472409fj);
    }

    public static JSONObject Jg(JSONObject jSONObject) throws JSONException {
        try {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("status", 0);
            jSONObject2.put("effect_id", jSONObject.optString("effect_id"));
            jSONObject2.put("anchor_id", ((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().getCurrentUserIdStr());
            return jSONObject2;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.bro.w.mag", "cmagstoj", "java/lang/Exception", ProfileManager.VERSION);
            ALogger.e("MagicGestureActivityAnchorWidget", "createMagicStopJson: " + e);
            return null;
        }
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [X.0n2u] */
    public final void Kg(C2472409fj c2472409fj) {
        this.d = c2472409fj;
        if (c2472409fj.a == 1) {
            final String effectId = c2472409fj.b;
            Intrinsics.checkNotNullExpressionValue(effectId, "effectId");
            final ?? r2 = new InterfaceC1423870n30() { // from class: X.0n2u
                @Override // X.InterfaceC1423870n30
                public final void LIZ(ExceptionResult exceptionResult, String effectId2) {
                    Intrinsics.checkNotNullParameter(effectId2, "effectId");
                    C1422740n1B.LIZ(R.string.__res_0x7f118f49);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("handleMagicActivityMessage fetch onFail effectId: ");
                    sb.append(effectId2);
                    sb.append(", e: ");
                    sb.append(exceptionResult);
                    ALogger.e("MagicGestureActivityAnchorWidget", StringBuilderCache.release(sb));
                }

                @Override // X.InterfaceC1423870n30
                public final void LIZIZ(Sticker sticker, final String effectId2) {
                    Intrinsics.checkNotNullParameter(effectId2, "effectId");
                    Intrinsics.checkNotNullParameter(sticker, "sticker");
                    List<String> list = LiveEffectContext.LJII;
                    LiveEffectContextFactoryDelegate$Type liveEffectContextFactoryDelegate$Type = LiveEffectContextFactoryDelegate$Type.DEFAULT;
                    if (C1435400nLb.LIZ(liveEffectContextFactoryDelegate$Type).LIZIZ().getLiveComposerPresenter().H4(sticker)) {
                        this.LIZ.c = sticker;
                        C1435400nLb.LIZ(liveEffectContextFactoryDelegate$Type).LIZ().addCurrentSticker(C1431860nFt.LIZIZ, sticker, "MagicGestureActivityAnchorWidget_addMagicActivitySticker");
                    } else {
                        C1422740n1B.LIZ(R.string.__res_0x7f118f4b);
                        final MagicGestureActivityAnchorWidget magicGestureActivityAnchorWidget = this.LIZ;
                        C1423820n2v.LIZ("magicGestureActivity", sticker, new InterfaceC1423830n2w() { // from class: X.0n2t
                            @Override // X.InterfaceC1423830n2w
                            public final void LIZ(ExceptionResult exceptionResult) {
                                C1422740n1B.LIZ(R.string.__res_0x7f118f49);
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("handleMagicActivityMessage download onFail effectId: ");
                                sb.append(effectId2);
                                sb.append(", e: ");
                                sb.append(exceptionResult);
                                ALogger.e("MagicGestureActivityAnchorWidget", StringBuilderCache.release(sb));
                            }

                            @Override // X.InterfaceC1423830n2w
                            public final void LIZIZ(Sticker sticker2) {
                                Intrinsics.checkNotNullParameter(sticker2, "sticker");
                                C1422740n1B.LIZ(R.string.__res_0x7f118f4a);
                                magicGestureActivityAnchorWidget.c = sticker2;
                                List<String> list2 = LiveEffectContext.LJII;
                                C1435400nLb.LIZ(LiveEffectContextFactoryDelegate$Type.DEFAULT).LIZ().addCurrentSticker(C1431860nFt.LIZIZ, sticker2, "MagicGestureActivityAnchorWidget_addMagicActivitySticker");
                            }
                        });
                    }
                }
            };
            List<String> list = LiveEffectContext.LJII;
            C1435400nLb.LIZ(LiveEffectContextFactoryDelegate$Type.DEFAULT).LIZIZ().getLiveComposerPresenter().B4(effectId, new IFetchEffectListener() { // from class: X.0n2y
                public final /* synthetic */ boolean LIZ = false;
                public final /* synthetic */ String LIZIZ = "";

                @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener
                public final void onStart(Effect effect) {
                    Intrinsics.checkNotNullParameter(effect, "effect");
                }

                @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
                public final void onSuccess(Effect effect) throws Throwable {
                    Effect effect2 = effect;
                    Intrinsics.checkNotNullParameter(effect2, "effect");
                    Single<Sticker> singleLIZJ = C1434660nKP.LIZJ(effect2);
                    final boolean z = this.LIZ;
                    final String str = this.LIZIZ;
                    final InterfaceC1423870n30 interfaceC1423870n30 = r2;
                    final String str2 = effectId;
                    final Function2<Sticker, Throwable, Unit> function2 = new Function2<Sticker, Throwable, Unit>() { // from class: com.bytedance.android.live.effect.utils.EffectResourceUtil$fetchEffect$1$onSuccess$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(Sticker sticker, Throwable th) {
                            Sticker sticker2 = sticker;
                            if (z) {
                                String str3 = str;
                                Intrinsics.checkNotNull(sticker2);
                                final InterfaceC1423870n30 interfaceC1423870n302 = interfaceC1423870n30;
                                final String str4 = str2;
                                C1423820n2v.LIZ(str3, sticker2, new InterfaceC1423830n2w() { // from class: X.0n2z
                                    @Override // X.InterfaceC1423830n2w
                                    public final void LIZ(ExceptionResult exceptionResult) {
                                        interfaceC1423870n302.LIZ(exceptionResult, str4);
                                    }

                                    @Override // X.InterfaceC1423830n2w
                                    public final void LIZIZ(Sticker sticker3) {
                                        Intrinsics.checkNotNullParameter(sticker3, "sticker");
                                        interfaceC1423870n302.LIZIZ(sticker3, str4);
                                    }
                                });
                            } else {
                                InterfaceC1423870n30 interfaceC1423870n303 = interfaceC1423870n30;
                                String str5 = str2;
                                Intrinsics.checkNotNull(sticker2);
                                interfaceC1423870n303.LIZIZ(sticker2, str5);
                            }
                            return Unit.INSTANCE;
                        }
                    };
                    singleLIZJ.subscribe(new BiConsumer(function2) { // from class: X.0n31
                        public final /* synthetic */ Function2 a;

                        {
                            Intrinsics.checkNotNullParameter(function2, "function");
                            this.a = function2;
                        }

                        @Override // io.reactivex.functions.BiConsumer
                        public final /* synthetic */ void accept(Object obj, Object obj2) {
                            this.a.invoke(obj, obj2);
                        }
                    });
                }

                @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener
                public final void onFail(Effect effect, ExceptionResult e) {
                    Intrinsics.checkNotNullParameter(e, "e");
                    r2.LIZ(e, effectId);
                }
            });
            return;
        }
        Sticker sticker = this.c;
        if (sticker == null) {
            return;
        }
        List<String> list2 = LiveEffectContext.LJII;
        C1435400nLb.LIZ(LiveEffectContextFactoryDelegate$Type.DEFAULT).LIZ().removeCurrentSticker(C1431860nFt.LIZIZ, sticker, "MagicGestureActivityAnchorWidget_removeMagicActivitySticker");
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onLoad(Object[] objArr) {
        DataCenter dataCenter = this.dataCenter;
        IMessageManager iMessageManager = null;
        if (dataCenter != null) {
            iMessageManager = (IMessageManager) dataCenter.get("data_message_manager", (String) null);
        }
        this.b = iMessageManager;
        if (iMessageManager != null) {
            iMessageManager.addMessageListener(MessageType.MAGIC_GESTURE_ACTIVITY_MESSAGE.getIntType(), this);
        }
        this.e.add(RxBus.LIZJ().LIZIZ(C1423130n1o.class).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 345), 178)));
        DataCenter dataCenter2 = this.dataCenter;
        if (dataCenter2 != null) {
            dataCenter2.observe("cmd_magic_gesture_active", this);
        }
    }

    public final JSONObject Ig(JSONObject jSONObject) throws JSONException {
        try {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("status", 1);
            C2472409fj c2472409fj = this.d;
            if (c2472409fj != null) {
                if (!TextUtils.isEmpty(c2472409fj.d)) {
                    jSONObject2.put("action_type", c2472409fj.c);
                    jSONObject2.put("action_schema", c2472409fj.d);
                }
            } else {
                jSONObject2.put("action_type", jSONObject.optInt("action_type"));
                jSONObject2.put("action_schema", jSONObject.optString("action_schema"));
            }
            jSONObject2.put("point_x", jSONObject.optJSONArray("clip_position").get(0));
            jSONObject2.put("point_y", jSONObject.optJSONArray("clip_position").get(1));
            jSONObject2.put("radius", jSONObject.optInt("clip_radius"));
            jSONObject2.put("effect_id", jSONObject.optString("effect_id"));
            jSONObject2.put("anchor_id", ((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().getCurrentUserIdStr());
            return jSONObject2;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.bro.w.mag", "cmagstj", "java/lang/Exception", ProfileManager.VERSION);
            ALogger.e("MagicGestureActivityAnchorWidget", "createMagicStartJson: " + e);
            return null;
        }
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        String str;
        String str2;
        JSONObject jSONObjectJg;
        KVData kVData = (KVData) obj;
        if (kVData != null && !TextUtils.isEmpty(kVData.getKey()) && Intrinsics.areEqual(kVData.getKey(), "cmd_magic_gesture_active") && (str = (String) kVData.getData()) != null) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                C2472409fj c2472409fj = this.d;
                if (c2472409fj != null) {
                    str2 = c2472409fj.b;
                } else {
                    str2 = null;
                }
                if (StringsKt__StringsJVMKt.equals$default(str2, jSONObject.optString("effect_id"), false, 2, null)) {
                    if (jSONObject.optInt("status") == 1) {
                        jSONObjectJg = Ig(jSONObject);
                    } else if (jSONObject.optInt("status") == 0) {
                        jSONObjectJg = Jg(jSONObject);
                    } else {
                        return;
                    }
                    if (jSONObjectJg != null && this.a != null) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("sendMagicDataToAudience addSeiField jsonObject: ");
                        sb.append(jSONObjectJg);
                        ALogger.e("MagicGestureActivityAnchorWidget", StringBuilderCache.release(sb));
                        int iAddSeiField = this.a.addSeiField("magic_gesture_activity_sei", jSONObjectJg, 1, false, false);
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("sendMagicDataToAudience log: ");
                        sb2.append(iAddSeiField);
                        ALogger.e("MagicGestureActivityAnchorWidget", StringBuilderCache.release(sb2));
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.l.bro.w.mag", "cmagsj", "java/lang/Exception", ProfileManager.VERSION);
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("createMagicSJson: ");
                sb3.append(e);
                ALogger.e("MagicGestureActivityAnchorWidget", StringBuilderCache.release(sb3));
            }
        }
    }
}
