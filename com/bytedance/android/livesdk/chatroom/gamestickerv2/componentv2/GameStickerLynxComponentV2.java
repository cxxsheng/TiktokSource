package com.bytedance.android.livesdk.chatroom.gamestickerv2.componentv2;

import X.C18485075s;
import X.C1HOW;
import Y.AConsumerS109S0100000_22;
import android.content.Context;
import android.net.Uri;
import android.view.View;
import com.bytedance.android.annie.api.AnnieHelper;
import com.bytedance.android.annie.api.card.HybridCard;
import com.bytedance.android.annie.api.monitor.CommonLifecycle;
import com.bytedance.android.live.browser.IBaseBrowserService;
import com.bytedance.android.live.browser.IBrowserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.gamestickerv2.componentv2.GameStickerLynxComponentV2;
import com.bytedance.android.livesdkapi.depend.model.live.gamesticker.GameStickerInfo;
import com.bytedance.android.livesdkapi.gamestickerv2.config.ComponentMode;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.ALambdaS495S0200000_22;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes16.dex */
public final class GameStickerLynxComponentV2 implements C1HOW {
    public final Context LIZ;
    public final String LIZIZ;
    public ComponentState LIZJ;
    public int LIZLLL;
    public GameStickerInfo LJ;
    public Disposable LJFF;
    public int LJI;
    public HybridCard LJII;

    @Override // X.C1HOW
    public final void LIZIZ(Function0<Unit> onVisible, Function0<Unit> onGone) {
        Intrinsics.checkNotNullParameter(onVisible, "onVisible");
        Intrinsics.checkNotNullParameter(onGone, "onGone");
    }

    @Override // X.C1HOW
    public final int LIZJ() {
        return this.LJI;
    }

    @Override // X.C1HOW
    public final GameStickerInfo LIZLLL() {
        return this.LJ;
    }

    @Override // X.C1HOW
    public final ComponentMode mode() {
        return ComponentMode.LYNX;
    }

    @Override // X.C1HOW
    public final ComponentState state() {
        return this.LIZJ;
    }

    @Override // X.C1HOW
    public final void unload() {
        HybridCard hybridCard = this.LJII;
        if (hybridCard != null) {
            hybridCard.release();
        }
        this.LJII = null;
        this.LIZJ = ComponentState.NONE;
        Disposable disposable = this.LJFF;
        if (disposable != null) {
            disposable.dispose();
        }
        this.LJFF = null;
        this.LJ = null;
        this.LIZLLL = -1;
    }

    @Override // X.C1HOW
    public final void LIZ(int i) throws JSONException {
        if (i == this.LIZLLL) {
            return;
        }
        this.LIZLLL = i;
        try {
            HybridCard hybridCard = this.LJII;
            if (hybridCard != null) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("orientation", i);
                hybridCard.sendJsEvent("Lynx_StickerOrientationChange", jSONObject);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.ch.gamestickerv2.componentv2.GameStickerLynxComponentV2", "oori2cha1", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public final void LJII(Function5<? super String, ? super Integer, ? super Integer, ? super String, ? super View, Unit> function5) {
        Observable<C18485075s> observableRegisterJsEventSubscriber;
        Disposable disposableSubscribe;
        Disposable disposable = this.LJFF;
        if (disposable != null) {
            disposable.dispose();
        }
        this.LJFF = null;
        IBaseBrowserService iBaseBrowserService = (IBaseBrowserService) ServiceManager.getService(IBrowserService.class);
        if (iBaseBrowserService != null && (observableRegisterJsEventSubscriber = iBaseBrowserService.registerJsEventSubscriber("gameStickerLoadStatus")) != null && (disposableSubscribe = observableRegisterJsEventSubscriber.subscribe(new AConsumerS109S0100000_22((Function1) new ALambdaS495S0200000_22(this, (GameStickerLynxComponentV2) function5, (Function5<? super String, ? super Integer, ? super Integer, ? super String, ? super View, Unit>) 44), 56))) != null) {
            this.LJFF = disposableSubscribe;
        }
    }

    public GameStickerLynxComponentV2(Context context, String roomId) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        this.LIZ = context;
        this.LIZIZ = roomId;
        this.LIZJ = ComponentState.NONE;
        this.LIZLLL = -1;
        this.LJI = -1;
    }

    public final void LJI(String str, int i, Function2 function2) {
        ComponentState componentState = this.LIZJ;
        ComponentState componentState2 = ComponentState.FAIL;
        if (componentState == componentState2) {
            return;
        }
        this.LJI = i;
        this.LIZJ = componentState2;
        function2.invoke(Integer.valueOf(i), str);
    }

    @Override // X.C1HOW
    public final void LJ(GameStickerInfo info, final Function2<? super Integer, ? super String, Unit> onSuccess, final Function2<? super Integer, ? super String, Unit> onFailure) throws JSONException {
        Intrinsics.checkNotNullParameter(info, "info");
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        Intrinsics.checkNotNullParameter(onFailure, "onFailure");
        this.LJ = info;
        try {
            LJII(new Function5<String, Integer, Integer, String, View, Unit>() { // from class: com.bytedance.android.livesdk.chatroom.gamestickerv2.componentv2.GameStickerLynxComponentV2$refresh$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(5);
                }

                @Override // kotlin.jvm.functions.Function5
                public /* bridge */ /* synthetic */ Unit invoke(String str, Integer num, Integer num2, String str2, View view) {
                    String roomId = str;
                    int iIntValue = num.intValue();
                    int iIntValue2 = num2.intValue();
                    String msg = str2;
                    Intrinsics.checkNotNullParameter(roomId, "roomId");
                    Intrinsics.checkNotNullParameter(msg, "msg");
                    if (iIntValue == 0) {
                        this.this$0.LJI = 0;
                        onSuccess.invoke(Integer.valueOf(iIntValue2), msg);
                    } else if (iIntValue2 == 10001) {
                        this.this$0.LJI = iIntValue2;
                        onSuccess.invoke(Integer.valueOf(iIntValue2), msg);
                    } else {
                        this.this$0.LJI = iIntValue2;
                        onFailure.invoke(Integer.valueOf(iIntValue2), msg);
                    }
                    return Unit.INSTANCE;
                }
            });
            HybridCard hybridCard = this.LJII;
            if (hybridCard != null) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("data", info.LJ);
                hybridCard.sendJsEvent("Lynx_WebcastGameStickerUpdate", jSONObject);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.ch.gamestickerv2.componentv2.GameStickerLynxComponentV2", "ref", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // X.C1HOW
    public final void LJFF(GameStickerInfo info, final Function3<? super View, ? super Integer, ? super String, Unit> onSuccess, final Function2<? super Integer, ? super String, Unit> onFailure) {
        Uri uriBuild;
        HybridCard hybridCard;
        Intrinsics.checkNotNullParameter(info, "info");
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        Intrinsics.checkNotNullParameter(onFailure, "onFailure");
        if (this.LIZJ == ComponentState.FAIL) {
            this.LJI = -3002;
            onFailure.invoke(-3002, "load state is fail");
            return;
        }
        this.LJ = info;
        this.LIZJ = ComponentState.LOADING;
        LJII(new Function5<String, Integer, Integer, String, View, Unit>() { // from class: com.bytedance.android.livesdk.chatroom.gamestickerv2.componentv2.GameStickerLynxComponentV2$load$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(5);
            }

            @Override // kotlin.jvm.functions.Function5
            public /* bridge */ /* synthetic */ Unit invoke(String str, Integer num, Integer num2, String str2, View view) {
                String id = str;
                int iIntValue = num.intValue();
                int iIntValue2 = num2.intValue();
                String msg = str2;
                View view2 = view;
                Intrinsics.checkNotNullParameter(id, "id");
                Intrinsics.checkNotNullParameter(msg, "msg");
                if (iIntValue == 0 && Intrinsics.areEqual(id, this.this$0.LIZIZ) && this.this$0.LIZIZ.length() > 0 && view2 != null) {
                    GameStickerLynxComponentV2 gameStickerLynxComponentV2 = this.this$0;
                    gameStickerLynxComponentV2.LJI = 0;
                    gameStickerLynxComponentV2.LIZJ = ComponentState.SUCCESS;
                    onSuccess.invoke(view2, Integer.valueOf(iIntValue2), msg);
                } else if (iIntValue2 == 10001 && Intrinsics.areEqual(id, this.this$0.LIZIZ) && this.this$0.LIZIZ.length() > 0 && view2 != null) {
                    GameStickerLynxComponentV2 gameStickerLynxComponentV22 = this.this$0;
                    gameStickerLynxComponentV22.LJI = iIntValue2;
                    gameStickerLynxComponentV22.LIZJ = ComponentState.SUCCESS;
                    onSuccess.invoke(view2, Integer.valueOf(iIntValue2), msg);
                } else {
                    this.this$0.LJI(msg, iIntValue2, onFailure);
                }
                return Unit.INSTANCE;
            }
        });
        String str = info.LJI;
        str.getClass();
        boolean zStartsWith$default = StringsKt__StringsJVMKt.startsWith$default(str, "https://", false, 2, null);
        if (StringsKt__StringsJVMKt.startsWith$default(str, "sslocal://webcast_lynxview", false, 2, null)) {
            uriBuild = Uri.parse(str);
        } else if (zStartsWith$default) {
            uriBuild = AnnieHelper.createLynxSchemeBuilderByUrl(str).appendQueryParameter("room_id", this.LIZIZ).appendQueryParameter("mix_container_type", "annie").build();
        } else {
            uriBuild = AnnieHelper.createLynxSchemeBuilderByUrl("https://lf-webcast-gr-sourcecdn.bytegecko.com/obj/byte-gurd-source-gr/webcast/mono/lynx/game_priority_high_lynx_douyin/pages/game_sticker_page/template.js").appendQueryParameter("room_id", this.LIZIZ).appendQueryParameter("mix_container_type", "annie").build();
        }
        Intrinsics.checkNotNull(uriBuild);
        IBaseBrowserService iBaseBrowserService = (IBaseBrowserService) ServiceManager.getService(IBrowserService.class);
        if (iBaseBrowserService != null) {
            hybridCard = iBaseBrowserService.getHybridCard(this.LIZ, uriBuild, new CommonLifecycle() { // from class: X.0a1Y
                @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
                public final void onLoadSuccess(View view) {
                    super.onLoadSuccess(view);
                }

                @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
                public final void onInnerFallback(int i, String errorMessage) {
                    Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
                    super.onInnerFallback(i, errorMessage);
                    this.LIZ.LJI(errorMessage, i, onFailure);
                }

                @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
                public final boolean onFallback(int i, String errorMessage) {
                    Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
                    this.LIZ.LJI(errorMessage, i, onFailure);
                    return super.onFallback(i, errorMessage);
                }

                @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
                public final void onContainerError(View view, int i, String errorMessage) {
                    Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
                    super.onContainerError(view, i, errorMessage);
                    this.LIZ.LJI(errorMessage, i, onFailure);
                }

                @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
                public final void onLoadFail(View view, String str2, String str3) {
                    super.onLoadFail(view, str2, str3);
                    GameStickerLynxComponentV2 gameStickerLynxComponentV2 = this.LIZ;
                    Function2<Integer, String, Unit> function2 = onFailure;
                    if (str3 == null) {
                        str3 = "load fail";
                    }
                    gameStickerLynxComponentV2.LJI(str3, -3002, function2);
                }
            });
        } else {
            hybridCard = null;
        }
        this.LJII = hybridCard;
        if (hybridCard != null) {
            hybridCard.load(null, MapsKt__MapsKt.hashMapOf(TuplesKt.to("webcastInteractionExtra", info.LJ)));
        }
    }
}
