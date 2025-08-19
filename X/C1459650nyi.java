package X;

import X.C12M5;
import X.C1459650nyi;
import X.InterfaceC1459570nya;
import X.InterfaceC1459660nyj;
import Y.AConsumerS117S0100000_30;
import android.content.Context;
import android.view.Surface;
import android.view.View;
import com.bytedance.android.live.broadcast.api.IBroadcastService;
import com.bytedance.android.live.broadcast.api.IMiddlewareBroadcastService;
import com.bytedance.android.live.broadcast.context.InteractToolsBaseContext;
import com.bytedance.android.live.broadcast.network.InteractToolsNetWorkUtils;
import com.bytedance.android.live.broadcast.service.IInteractPluginService;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.room.preload.ILiveSplitEnterRoomUtils;
import com.bytedance.android.livesdk.padutils.PadOrientationHelperKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.avframework.livestreamv2.IInputVideoStream;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import kotlin.Lazy;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS503S0200000_30;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0nyi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1459650nyi implements InterfaceC1460000nzH {
    public static final /* synthetic */ int LIZJ = 0;
    public final InteractToolsBaseContext LIZ;
    public final String LIZIZ;

    public C1459650nyi(InteractToolsBaseContext interactToolsContext) {
        Intrinsics.checkNotNullParameter(interactToolsContext, "interactToolsContext");
        this.LIZ = interactToolsContext;
        this.LIZIZ = "CreateLiveCardMethod";
    }

    @Override // X.InterfaceC1460000nzH
    public final C1459990nzG executeSync(JSONObject jSONObject) {
        return C1459980nzF.LIZ(-2, -2, "F", "Not allow executeSync");
    }

    @Override // X.InterfaceC1460000nzH
    public final void LIZ(JSONObject jSONObject, final C1HIP c1hip) {
        final String appId;
        boolean z;
        JSONObject jSONObjectOrNull;
        if (jSONObject != null) {
            appId = jSONObject.optString(Constants.APP_ID);
        } else {
            appId = null;
        }
        final long j = this.LIZ.e;
        final IInteractPluginService iInteractPluginService = (IInteractPluginService) ServiceManager.getService(IInteractPluginService.class);
        if ((appId == null || appId.length() == 0) && 1 != 0) {
            c1hip.LIZ(C1459980nzF.LIZ(-1, -1, "F", "appId or roomId is empty"));
            return;
        }
        try {
            jSONObjectOrNull = ILiveSplitEnterRoomUtils.Utils.INSTANCE.toJSONObjectOrNull(jSONObject.optString("business_extra"));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.bro.ev.cre61", "exeas", "java/lang/Exception", ProfileManager.VERSION);
        }
        if (jSONObjectOrNull != null) {
            z = JSONObjectProtectorUtils.getBoolean(jSONObjectOrNull, "debugMode");
        } else {
            z = false;
        }
        final int iLJIIJ = UtilityKotlinExtentionsKt.LJIIJ(jSONObject.optInt("width")) - 1;
        final int iLJIIJ2 = UtilityKotlinExtentionsKt.LJIIJ(jSONObject.optInt("height")) - 1;
        if (C1459680nyl.LIZ(jSONObject.optInt("width"), jSONObject.optInt("height"), this.LIZ.a)) {
            c1hip.LIZ(C1459980nzF.LIZ(172003, 21303, "D", "exceed maximum width or height limit"));
            PadOrientationHelperKt.centerToast("启动工具失败，请稍后重试");
            return;
        }
        InteractToolsBaseContext interactToolsBaseContext = this.LIZ;
        Lazy lazy = InteractToolsNetWorkUtils.LIZ;
        Intrinsics.checkNotNullParameter(appId, "appId");
        Disposable disposableSubscribe = InteractToolsNetWorkUtils.LIZ().checkPluginPermission(appId, j, 1, z, true).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS117S0100000_30((Function1) new Function1<C12M5<Object>, Unit>() { // from class: com.bytedance.android.live.broadcast.event.CreateLiveCardMethod$executeAsync$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(C12M5<Object> c12m5) {
                final IInteractPluginService iInteractPluginService2 = iInteractPluginService;
                if (iInteractPluginService2 != null) {
                    final C1459650nyi c1459650nyi = this;
                    Context context = c1459650nyi.LIZ.a;
                    final String str = appId;
                    final int i = iLJIIJ;
                    final int i2 = iLJIIJ2;
                    final InterfaceC1459660nyj interfaceC1459660nyj = c1hip;
                    final long j2 = j;
                    iInteractPluginService2.getLiveCardView(context, str, i, i2, new InterfaceC1459570nya() { // from class: X.0nyh
                        @Override // X.InterfaceC1459570nya
                        public final void onFail(String str2) {
                            InterfaceC1459660nyj interfaceC1459660nyj2 = interfaceC1459660nyj;
                            if (interfaceC1459660nyj2 != null) {
                                interfaceC1459660nyj2.LIZ(C1459980nzF.LIZ(172001, 21300, "F", "fail to create a live card, please try again."));
                            }
                            PadOrientationHelperKt.centerToast("启动工具失败，请稍后重试");
                            ALogger.e(c1459650nyi.LIZIZ, str2);
                        }

                        @Override // X.InterfaceC1459570nya
                        public final void LIZ(long j3, final C1459560nyZ card) throws JSONException {
                            boolean z2;
                            InterfaceC1162704Zy<DataCenter> interfaceC1162704ZyYl1;
                            DataCenter value;
                            Integer num;
                            Intrinsics.checkNotNullParameter(card, "card");
                            JSONObject jSONObject2 = new JSONObject();
                            jSONObject2.put("id", j3);
                            InterfaceC1459660nyj interfaceC1459660nyj2 = interfaceC1459660nyj;
                            if (interfaceC1459660nyj2 != null) {
                                interfaceC1459660nyj2.LIZ(C1459980nzF.LIZIZ(jSONObject2));
                            }
                            View view = card.LIZ;
                            if (view != null) {
                                IInteractPluginService iInteractPluginService3 = iInteractPluginService2;
                                String appId2 = str;
                                final C1459650nyi c1459650nyi2 = c1459650nyi;
                                int i3 = i;
                                int i4 = i2;
                                long j4 = j2;
                                InterfaceC1459660nyj interfaceC1459660nyj3 = interfaceC1459660nyj;
                                if (iInteractPluginService3.startPlugin(appId2, view, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("start_id", Long.valueOf(j3))))) {
                                    c1459650nyi2.getClass();
                                    C639220OvV c639220OvV = new C639220OvV();
                                    c639220OvV.LIZ = 3;
                                    c639220OvV.LIZJ = appId2;
                                    c1459650nyi2.LIZ.getClass();
                                    RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
                                    if (roomContextLIZLLL != null && (interfaceC1162704ZyYl1 = roomContextLIZLLL.yl1()) != null && (value = interfaceC1162704ZyYl1.getValue()) != null && (num = (Integer) value.get("data_link_state", (String) 0)) != null && num.intValue() == 0) {
                                        z2 = true;
                                    } else {
                                        z2 = false;
                                    }
                                    c639220OvV.LIZIZ = !z2;
                                    c639220OvV.LJIIIIZZ = c1459650nyi2.LIZ.a;
                                    c639220OvV.LJII = i3;
                                    c639220OvV.LJI = i4;
                                    c639220OvV.LJIIIZ = new InterfaceC639290Ovc() { // from class: X.0nyf
                                        @Override // X.InterfaceC639290Ovc
                                        public final void LIZIZ() {
                                        }

                                        @Override // X.InterfaceC639290Ovc
                                        public final void LIZJ() {
                                        }

                                        @Override // X.InterfaceC639290Ovc
                                        public final void LIZLLL(String str2) {
                                        }

                                        @Override // X.InterfaceC639290Ovc
                                        public final void LJFF() {
                                        }

                                        @Override // X.InterfaceC639290Ovc
                                        public final void LJI() {
                                        }

                                        @Override // X.InterfaceC639290Ovc
                                        public final void onFrameAvailable(int i5, int i6, int i7, long j5) {
                                        }

                                        @Override // X.InterfaceC639290Ovc
                                        public final void LJ() {
                                            InterfaceC1459550nyY interfaceC1459550nyY = card.LIZIZ;
                                            if (interfaceC1459550nyY != null) {
                                                interfaceC1459550nyY.stopCast();
                                            }
                                        }

                                        @Override // X.InterfaceC639290Ovc
                                        public final void LIZ(IInputVideoStream stream) {
                                            Intrinsics.checkNotNullParameter(stream, "stream");
                                        }

                                        @Override // X.InterfaceC639290Ovc
                                        public final void setSurface(Surface surface) {
                                            boolean z3;
                                            String str2 = c1459650nyi2.LIZIZ;
                                            StringBuilder sb = StringBuilderCache.get();
                                            sb.append("setSurface");
                                            if (surface == null) {
                                                z3 = true;
                                            } else {
                                                z3 = false;
                                            }
                                            sb.append(z3);
                                            ALogger.i(str2, StringBuilderCache.release(sb));
                                            if (surface != null) {
                                                C1459560nyZ c1459560nyZ = card;
                                                c1459560nyZ.getClass();
                                                InterfaceC1459550nyY interfaceC1459550nyY = c1459560nyZ.LIZIZ;
                                                if (interfaceC1459550nyY != null) {
                                                    interfaceC1459550nyY.LIZ(surface);
                                                }
                                            }
                                        }
                                    };
                                    ALogger.i(c1459650nyi2.LIZIZ, "startCast");
                                    IMiddlewareBroadcastService iMiddlewareBroadcastService = (IMiddlewareBroadcastService) ServiceManager.getService(IBroadcastService.class);
                                    if (iMiddlewareBroadcastService != null) {
                                        iMiddlewareBroadcastService.startCast(c639220OvV);
                                    }
                                    Long lValueOf = Long.valueOf(j4);
                                    if (appId2 != null && appId2.length() != 0 && lValueOf != null) {
                                        InteractToolsBaseContext interactToolsBaseContext2 = c1459650nyi2.LIZ;
                                        Lazy lazy2 = InteractToolsNetWorkUtils.LIZ;
                                        long jLongValue = lValueOf.longValue();
                                        Intrinsics.checkNotNullParameter(appId2, "appId");
                                        Disposable disposableSubscribe2 = InteractToolsNetWorkUtils.LIZ().reportHistory(appId2, jLongValue, 1).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(c1459650nyi2, 138), 87), new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(c1459650nyi2, 139), 87));
                                        Intrinsics.checkNotNullExpressionValue(disposableSubscribe2, "subscribe(...)");
                                        interactToolsBaseContext2.LIZ(disposableSubscribe2);
                                    }
                                    if (interfaceC1459660nyj3 != null) {
                                        interfaceC1459660nyj3.LIZ(C1459980nzF.LIZIZ(null));
                                        return;
                                    }
                                    return;
                                }
                                if (interfaceC1459660nyj3 == null) {
                                    return;
                                }
                                interfaceC1459660nyj3.LIZ(C1459980nzF.LIZ(172002, 21302, "D", "exceed max concurrent live card limit"));
                            }
                        }
                    });
                }
                return Unit.INSTANCE;
            }
        }, 87), new AConsumerS117S0100000_30((Function1) new ALambdaS503S0200000_30(c1hip, this, 11), 87));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        interactToolsBaseContext.LIZ(disposableSubscribe);
    }
}
