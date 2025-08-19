package X;

import X.C1438930nRI;
import X.C1463530o4y;
import X.C1478810oTc;
import X.C1621630sBy;
import android.text.TextUtils;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.broadcastgame.api.interactgame.IInteractGameMonitorService;
import com.bytedance.android.live.broadcastgame.api.model.InteractID;
import com.bytedance.android.live.broadcastgame.effectgame.base.ResourceLoadingController;
import com.bytedance.android.live.broadcastgame.widget.LiveGameControlWidget$processEffectGameSticker$1;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget;
import com.bytedance.android.live.effect.api.LiveEffectContext;
import com.bytedance.android.live.effect.api.LiveEffectContextFactoryDelegate$Type;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.log.ILiveLogger;
import com.bytedance.android.livesdkapi.depend.model.Sticker;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.effectmanager.common.task.ExceptionResult;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListListener;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS328S0000000_30;
import kotlin.jvm.internal.ALambdaS237S1100000_30;
import kotlin.jvm.internal.ALambdaS555S0200000_30;
import kotlin.jvm.internal.ALambdaS833S0100000_2;
import kotlin.jvm.internal.ALambdaS967S0100000_30;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0nRI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1438930nRI extends LiveRecyclableWidget implements Observer<KVData> {
    public final InterfaceC639450Ovs a;
    public C1463530o4y b;
    public Map<String, ? extends Object> c;
    public InterfaceC1438910nRG d;
    public C1438950nRK e;

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d426c;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.android.logsdk.collect.data.ITrackData
    public final String getSpm() {
        return "a100.a100.a139";
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onUnload() {
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onPause() {
        super.onPause();
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onResume() {
        super.onResume();
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onInit(Object[] objArr) {
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null) {
            dataCenter.observe("data_broadcast_game_list", this);
            dataCenter.observe("cmd_broadcast_game_click", this);
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onLoad(Object[] objArr) {
        DataCenter dataCenter = this.dataCenter;
        List<C1463530o4y> list = null;
        if (dataCenter != null) {
            list = (List) dataCenter.get("data_broadcast_game_list", (String) null);
        }
        Kg(list);
    }

    public final void Kg(final List<C1463530o4y> list) {
        String string;
        if (list != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                if (((C1463530o4y) obj).a == InteractID.EffectGame.getValue()) {
                    arrayList.add(obj);
                }
            }
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                C1464280o6B c1464280o6BLIZ = ((C1463530o4y) it.next()).LIZ();
                if (c1464280o6BLIZ == null || (string = Long.valueOf(c1464280o6BLIZ.LJIIJJI()).toString()) == null) {
                    string = "";
                }
                arrayList2.add(string);
            }
            ArrayList arrayList3 = new ArrayList();
            Iterator it2 = arrayList2.iterator();
            while (it2.hasNext()) {
                Object next = it2.next();
                if (!TextUtils.isEmpty((String) next)) {
                    arrayList3.add(next);
                }
            }
            InterfaceC1438910nRG interfaceC1438910nRG = new InterfaceC1438910nRG() { // from class: X.0nRJ
                @Override // X.InterfaceC1438910nRG
                public final void onFail(ExceptionResult exceptionResult) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("batch fetch error: ");
                    sb.append(exceptionResult);
                    ALogger.e("LiveGameControlWidget", StringBuilderCache.release(sb));
                }

                @Override // X.InterfaceC1438910nRG
                public final void onSuccess(List<Sticker> sticker) {
                    long jLJIIJJI;
                    Intrinsics.checkNotNullParameter(sticker, "sticker");
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("get effect model: ");
                    sb.append(sticker.size());
                    ALogger.d("LiveGameControlWidget", StringBuilderCache.release(sb));
                    C1438930nRI c1438930nRI = this;
                    List<C1463530o4y> list2 = list;
                    for (Sticker sticker2 : sticker) {
                        c1438930nRI.getClass();
                        ArrayList arrayList4 = new ArrayList();
                        for (Object obj2 : list2) {
                            C1464280o6B c1464280o6BLIZ2 = ((C1463530o4y) obj2).LIZ();
                            if (c1464280o6BLIZ2 != null) {
                                jLJIIJJI = c1464280o6BLIZ2.LJIIJJI();
                            } else {
                                jLJIIJJI = 0;
                            }
                            if (jLJIIJJI == sticker2.getId()) {
                                arrayList4.add(obj2);
                            }
                        }
                        Iterator it3 = arrayList4.iterator();
                        while (it3.hasNext()) {
                            C1463530o4y c1463530o4y = (C1463530o4y) it3.next();
                            C1464280o6B c1464280o6BLIZ3 = c1463530o4y.LIZ();
                            if (c1464280o6BLIZ3 != null) {
                                c1464280o6BLIZ3.LJLZ = sticker2;
                            }
                            C1464280o6B c1464280o6BLIZ4 = c1463530o4y.LIZ();
                            if (c1464280o6BLIZ4 != null) {
                                C1438840nR9.LIZ(sticker2, c1464280o6BLIZ4);
                            }
                        }
                    }
                    List<C1463530o4y> list3 = list;
                    ArrayList arrayList5 = new ArrayList();
                    for (Object obj3 : list3) {
                        C1464280o6B c1464280o6BLIZ5 = ((C1463530o4y) obj3).LIZ();
                        if (c1464280o6BLIZ5 != null && c1464280o6BLIZ5.LIZLLL()) {
                            arrayList5.add(obj3);
                        }
                    }
                    this.Ig(arrayList5, System.currentTimeMillis(), new ArrayList(), new LinkedHashMap(), 0);
                    ((IInteractGameMonitorService) ServiceManager.LJIIJ(IInteractGameMonitorService.class)).logEffectBatchLoadStart(arrayList5);
                }
            };
            this.d = interfaceC1438910nRG;
            Object objLIZ = C02OF.LIZ(interfaceC1438910nRG);
            Intrinsics.checkNotNullExpressionValue(objLIZ, "wrap(...)");
            final InterfaceC1438910nRG listener = (InterfaceC1438910nRG) objLIZ;
            Intrinsics.checkNotNullParameter(listener, "listener");
            List<String> list2 = LiveEffectContext.LJII;
            C1435400nLb.LIZ(LiveEffectContextFactoryDelegate$Type.DEFAULT).LIZIZ().getLiveComposerPresenter().D4(arrayList3, new IFetchEffectListListener() { // from class: X.0nRF
                @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListListener
                public final void onFail(ExceptionResult exceptionResult) {
                    listener.onFail(exceptionResult);
                }

                @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
                public final void onSuccess(List<Effect> list3) throws Throwable {
                    List<Effect> list4 = list3;
                    if (list4 != null && !list4.isEmpty()) {
                        C1434660nKP.LJ(list4).subscribe(new C1438880nRD(new ALambdaS967S0100000_30(listener, 36)));
                    } else {
                        listener.onSuccess(CollectionsKt__CollectionsKt.emptyList());
                    }
                }
            });
        }
    }

    /* JADX WARN: Type inference failed for: r0v14, types: [X.0nRK] */
    /* JADX WARN: Type inference failed for: r2v3, types: [com.bytedance.android.live.broadcastgame.widget.LiveGameControlWidget$fetchCallBack$1] */
    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        String key;
        C1438970nRM c1438970nRM;
        Integer numValueOf;
        Sticker sticker;
        C1434840nKh gameInfo;
        String str;
        String str2;
        KVData kVData = (KVData) obj;
        C1438950nRK c1438950nRK = null;
        if (kVData != null && (key = kVData.getKey()) != null) {
            int iHashCode = key.hashCode();
            if (iHashCode != -1802015048) {
                if (iHashCode == -550251746 && key.equals("cmd_broadcast_game_click") && (c1438970nRM = (C1438970nRM) kVData.getData(null)) != null) {
                    final C1463530o4y c1463530o4y = c1438970nRM.LIZ;
                    if (c1463530o4y != null) {
                        numValueOf = Integer.valueOf(c1463530o4y.a);
                    } else {
                        numValueOf = null;
                    }
                    int value = InteractID.EffectGame.getValue();
                    if (numValueOf != null && numValueOf.intValue() == value && c1463530o4y.LIZ() != null) {
                        this.b = c1463530o4y;
                        this.c = null;
                        C1464280o6B c1464280o6BLIZ = c1463530o4y.LIZ();
                        if (c1464280o6BLIZ != null && (sticker = c1464280o6BLIZ.LJLZ) != null) {
                            if (sticker.isDownloaded() && ((str = (gameInfo = sticker.getGameInfo()).LIZ) == null || StringsKt__StringsKt.isBlank(str) || ((str2 = gameInfo.LIZJ) != null && !StringsKt__StringsKt.isBlank(str2) && new File(gameInfo.LIZJ).exists()))) {
                                c1463530o4y.LIZ();
                                return;
                            } else {
                                C1438840nR9.LIZIZ(sticker, 1, new LiveGameControlWidget$processEffectGameSticker$1(new InterfaceC1438860nRB() { // from class: com.bytedance.android.live.broadcastgame.widget.LiveGameControlWidget$fetchCallBack$1
                                    public final Lazy LIZ;

                                    {
                                        this.LIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS833S0100000_2(this.LIZIZ, 52));
                                    }

                                    @Override // X.InterfaceC1438860nRB
                                    public final void LIZ(int i, Sticker sticker2) {
                                        Intrinsics.checkNotNullParameter(sticker2, "sticker");
                                        ResourceLoadingController resourceLoadingController = (ResourceLoadingController) this.LIZ.getValue();
                                        C1438930nRI c1438930nRI = this.LIZIZ;
                                        C1463530o4y c1463530o4y2 = c1438930nRI.b;
                                        Map<String, ? extends Object> map = c1438930nRI.c;
                                        resourceLoadingController.LIZJ = c1463530o4y2;
                                        resourceLoadingController.LIZLLL = map;
                                        ((ResourceLoadingController) this.LIZ.getValue()).LIZIZ();
                                    }

                                    @Override // X.InterfaceC1438860nRB
                                    public final void LIZLLL(int i, Sticker sticker2, ExceptionResult exceptionResult) throws JSONException {
                                        Intrinsics.checkNotNullParameter(sticker2, "sticker");
                                        ((ResourceLoadingController) this.LIZ.getValue()).LIZ(AFLambdaS328S0000000_30.get$arr$(247));
                                        C1478810oTc.LIZ(C1621630sBy.LJI(), R.string.__res_0x7f11a174);
                                        JSONObject jSONObject = new JSONObject();
                                        jSONObject.put("status_code", "401");
                                        if (exceptionResult != null) {
                                            jSONObject.put("error_code", exceptionResult.getErrorCode());
                                            jSONObject.put("error_msg", exceptionResult.getMsg());
                                        }
                                        ((IInteractGameMonitorService) ServiceManager.LJIIJ(IInteractGameMonitorService.class)).logGameStartupResult(1, this.LIZIZ.b, jSONObject);
                                    }

                                    @Override // X.InterfaceC1438860nRB
                                    public final void LIZIZ(int i, boolean z, int i2, Sticker sticker2) throws JSONException {
                                        Intrinsics.checkNotNullParameter(sticker2, "sticker");
                                        if (i == 2) {
                                            ((ResourceLoadingController) this.LIZ.getValue()).LIZ(new ALambdaS555S0200000_30(this.LIZIZ, sticker2, 60));
                                        }
                                    }

                                    @Override // X.InterfaceC1438860nRB
                                    public final void LIZJ(int i, int i2, long j, Sticker sticker2) {
                                        Intrinsics.checkNotNullParameter(sticker2, "sticker");
                                        if (i == 1) {
                                            ((ResourceLoadingController) this.LIZ.getValue()).LIZJ(i2);
                                        }
                                    }
                                }, this, c1463530o4y));
                                return;
                            }
                        }
                        final ?? r2 = new InterfaceC1438860nRB() { // from class: com.bytedance.android.live.broadcastgame.widget.LiveGameControlWidget$fetchCallBack$1
                            public final Lazy LIZ;

                            {
                                this.LIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS833S0100000_2(this.LIZIZ, 52));
                            }

                            @Override // X.InterfaceC1438860nRB
                            public final void LIZ(int i, Sticker sticker2) {
                                Intrinsics.checkNotNullParameter(sticker2, "sticker");
                                ResourceLoadingController resourceLoadingController = (ResourceLoadingController) this.LIZ.getValue();
                                C1438930nRI c1438930nRI = this.LIZIZ;
                                C1463530o4y c1463530o4y2 = c1438930nRI.b;
                                Map<String, ? extends Object> map = c1438930nRI.c;
                                resourceLoadingController.LIZJ = c1463530o4y2;
                                resourceLoadingController.LIZLLL = map;
                                ((ResourceLoadingController) this.LIZ.getValue()).LIZIZ();
                            }

                            @Override // X.InterfaceC1438860nRB
                            public final void LIZLLL(int i, Sticker sticker2, ExceptionResult exceptionResult) throws JSONException {
                                Intrinsics.checkNotNullParameter(sticker2, "sticker");
                                ((ResourceLoadingController) this.LIZ.getValue()).LIZ(AFLambdaS328S0000000_30.get$arr$(247));
                                C1478810oTc.LIZ(C1621630sBy.LJI(), R.string.__res_0x7f11a174);
                                JSONObject jSONObject = new JSONObject();
                                jSONObject.put("status_code", "401");
                                if (exceptionResult != null) {
                                    jSONObject.put("error_code", exceptionResult.getErrorCode());
                                    jSONObject.put("error_msg", exceptionResult.getMsg());
                                }
                                ((IInteractGameMonitorService) ServiceManager.LJIIJ(IInteractGameMonitorService.class)).logGameStartupResult(1, this.LIZIZ.b, jSONObject);
                            }

                            @Override // X.InterfaceC1438860nRB
                            public final void LIZIZ(int i, boolean z, int i2, Sticker sticker2) throws JSONException {
                                Intrinsics.checkNotNullParameter(sticker2, "sticker");
                                if (i == 2) {
                                    ((ResourceLoadingController) this.LIZ.getValue()).LIZ(new ALambdaS555S0200000_30(this.LIZIZ, sticker2, 60));
                                }
                            }

                            @Override // X.InterfaceC1438860nRB
                            public final void LIZJ(int i, int i2, long j, Sticker sticker2) {
                                Intrinsics.checkNotNullParameter(sticker2, "sticker");
                                if (i == 1) {
                                    ((ResourceLoadingController) this.LIZ.getValue()).LIZJ(i2);
                                }
                            }
                        };
                        final C1464280o6B c1464280o6BLIZ2 = c1463530o4y.LIZ();
                        if (c1464280o6BLIZ2 == null) {
                            return;
                        }
                        this.e = new InterfaceC1438920nRH() { // from class: X.0nRK
                            @Override // X.InterfaceC1438920nRH
                            public final void LIZ(ExceptionResult e, String effectId) {
                                Intrinsics.checkNotNullParameter(effectId, "effectId");
                                Intrinsics.checkNotNullParameter(e, "e");
                                C1478810oTc.LIZ(C1621630sBy.LJI(), R.string.__res_0x7f11a174);
                            }

                            @Override // X.InterfaceC1438920nRH
                            public final void LIZIZ(Sticker sticker2, String effectId) {
                                Intrinsics.checkNotNullParameter(effectId, "effectId");
                                Intrinsics.checkNotNullParameter(sticker2, "sticker");
                                C1438930nRI c1438930nRI = this.LIZ;
                                C1463530o4y c1463530o4y2 = c1463530o4y;
                                C1464280o6B c1464280o6B = c1464280o6BLIZ2;
                                InterfaceC1438860nRB interfaceC1438860nRB = r2;
                                c1438930nRI.getClass();
                                C1438840nR9.LIZ(sticker2, c1464280o6B);
                                C1438840nR9.LIZIZ(sticker2, 1, new LiveGameControlWidget$processEffectGameSticker$1(interfaceC1438860nRB, c1438930nRI, c1463530o4y2));
                            }
                        };
                        final String effectId = String.valueOf(c1464280o6BLIZ2.LJIIJJI());
                        C1438950nRK c1438950nRK2 = this.e;
                        if (c1438950nRK2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("mEffectFetchListener");
                        } else {
                            c1438950nRK = c1438950nRK2;
                        }
                        Object objLIZ = C02OF.LIZ(c1438950nRK);
                        Intrinsics.checkNotNullExpressionValue(objLIZ, "wrap(...)");
                        final InterfaceC1438920nRH listener = (InterfaceC1438920nRH) objLIZ;
                        Intrinsics.checkNotNullParameter(effectId, "effectId");
                        Intrinsics.checkNotNullParameter(listener, "listener");
                        List<String> list = LiveEffectContext.LJII;
                        C1435400nLb.LIZ(LiveEffectContextFactoryDelegate$Type.DEFAULT).LIZIZ().getLiveComposerPresenter().B4(effectId, new IFetchEffectListener() { // from class: X.0nRE
                            @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener
                            public final void onStart(Effect effect) {
                                Intrinsics.checkNotNullParameter(effect, "effect");
                            }

                            @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
                            public final void onSuccess(Effect effect) throws Throwable {
                                Effect effect2 = effect;
                                Intrinsics.checkNotNullParameter(effect2, "effect");
                                C1434660nKP.LIZJ(effect2).subscribe(new C1438880nRD(new ALambdaS237S1100000_30(listener, effectId, 1)));
                            }

                            @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener
                            public final void onFail(Effect effect, ExceptionResult e) {
                                Intrinsics.checkNotNullParameter(e, "e");
                                listener.LIZ(e, effectId);
                            }
                        });
                        return;
                    }
                    return;
                }
                return;
            }
            if (!key.equals("data_broadcast_game_list")) {
                return;
            }
            Kg((List) kVData.getData());
        }
    }

    public C1438930nRI(InterfaceC639450Ovs liveStream, FragmentManager fragmentManager) {
        Intrinsics.checkNotNullParameter(liveStream, "liveStream");
        Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
        this.a = liveStream;
    }

    public static void Jg(C1463530o4y c1463530o4y, long j, boolean z) {
        String str;
        long jLJIILL;
        long jCurrentTimeMillis = System.currentTimeMillis() - j;
        if (!z) {
            str = "0";
        } else {
            str = ProfileManager.VERSION;
        }
        ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
        Pair[] pairArr = new Pair[4];
        pairArr[0] = TuplesKt.to("game_name", c1463530o4y.b);
        C1464280o6B c1464280o6BLIZ = c1463530o4y.LIZ();
        if (c1464280o6BLIZ != null) {
            jLJIILL = c1464280o6BLIZ.LJIILL();
        } else {
            jLJIILL = 0;
        }
        pairArr[1] = TuplesKt.to("game_id", String.valueOf(jLJIILL));
        pairArr[2] = TuplesKt.to("duration", String.valueOf(jCurrentTimeMillis));
        pairArr[3] = TuplesKt.to("status", str);
        iLiveLoggerLIZLLL.sendLog("livesdk_live_game_loading_duration", MapsKt__MapsKt.mapOf(pairArr), Room.class);
    }

    public final void Ig(final List<C1463530o4y> list, final long j, final List<C1463530o4y> list2, final Map<C1463530o4y, ExceptionResult> map, final int i) {
        boolean z;
        String msg;
        Sticker sticker;
        int errorCode = 0;
        if (i >= 0 && i < list.size()) {
            z = true;
        } else {
            z = false;
        }
        ExceptionResult exceptionResult = null;
        if (z) {
            final C1463530o4y c1463530o4y = list.get(i);
            InterfaceC1438860nRB interfaceC1438860nRB = new InterfaceC1438860nRB() { // from class: X.0nRL
                @Override // X.InterfaceC1438860nRB
                public final void LIZ(int i2, Sticker sticker2) {
                    Intrinsics.checkNotNullParameter(sticker2, "sticker");
                }

                @Override // X.InterfaceC1438860nRB
                public final void LIZJ(int i2, int i3, long j2, Sticker sticker2) {
                    Intrinsics.checkNotNullParameter(sticker2, "sticker");
                }

                @Override // X.InterfaceC1438860nRB
                public final void LIZLLL(int i2, Sticker sticker2, ExceptionResult exceptionResult2) {
                    Intrinsics.checkNotNullParameter(sticker2, "sticker");
                    C1438930nRI c1438930nRI = this.LIZ;
                    List<C1463530o4y> list3 = list;
                    long j2 = j;
                    List<C1463530o4y> list4 = list2;
                    Map<C1463530o4y, ExceptionResult> map2 = map;
                    map2.put(c1463530o4y, exceptionResult2);
                    c1438930nRI.Ig(list3, j2, list4, map2, i + 1);
                }

                @Override // X.InterfaceC1438860nRB
                public final void LIZIZ(int i2, boolean z2, int i3, Sticker sticker2) {
                    Intrinsics.checkNotNullParameter(sticker2, "sticker");
                    if (i2 == 1) {
                        C1438930nRI c1438930nRI = this.LIZ;
                        List<C1463530o4y> list3 = list;
                        long j2 = j;
                        List<C1463530o4y> list4 = list2;
                        C1463530o4y c1463530o4y2 = c1463530o4y;
                        if (!z2) {
                            list4.add(c1463530o4y2);
                        }
                        c1438930nRI.Ig(list3, j2, list4, map, i + 1);
                    }
                }
            };
            C1464280o6B c1464280o6BLIZ = c1463530o4y.LIZ();
            if (c1464280o6BLIZ != null && (sticker = c1464280o6BLIZ.LJLZ) != null) {
                C1438840nR9.LIZIZ(sticker, 1, new LiveGameControlWidget$processEffectGameSticker$1(interfaceC1438860nRB, this, c1463530o4y));
                return;
            } else {
                Ig(list, j, list2, map, i + 1);
                return;
            }
        }
        if (!list2.isEmpty()) {
            ((IInteractGameMonitorService) ServiceManager.LJIIJ(IInteractGameMonitorService.class)).logEffectBatchLoadEnd(0, list2, j, 0, "");
        }
        if (!map.isEmpty()) {
            Map.Entry entry = (Map.Entry) CollectionsKt___CollectionsKt.firstOrNull(map.entrySet());
            if (entry != null) {
                exceptionResult = (ExceptionResult) entry.getValue();
            }
            IInteractGameMonitorService iInteractGameMonitorService = (IInteractGameMonitorService) ServiceManager.LJIIJ(IInteractGameMonitorService.class);
            Set<Map.Entry<C1463530o4y, ExceptionResult>> setEntrySet = map.entrySet();
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(setEntrySet, 10));
            Iterator<T> it = setEntrySet.iterator();
            while (it.hasNext()) {
                arrayList.add(((Map.Entry) it.next()).getKey());
            }
            if (exceptionResult != null) {
                errorCode = exceptionResult.getErrorCode();
            }
            if (exceptionResult == null || (msg = exceptionResult.getMsg()) == null) {
                msg = "";
            }
            iInteractGameMonitorService.logEffectBatchLoadEnd(1, arrayList, j, errorCode, msg);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("batch download[");
        sb.append(list2.size());
        sb.append('/');
        sb.append(map.size());
        sb.append("] cost: ");
        sb.append(System.currentTimeMillis() - j);
        sb.append("ms");
        ALogger.d("LiveGameControlWidget", StringBuilderCache.release(sb));
    }
}
