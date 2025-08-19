package Y;

import X.AbstractC20930516oe;
import X.AnonymousClass1702;
import X.C170I;
import X.C171C;
import X.C176N;
import X.C20901916k2;
import X.C20903816kL;
import X.C20915516mE;
import X.C20917316mW;
import X.C20970916vA;
import X.C20972216vN;
import X.C21223317um;
import X.InterfaceC20901816k1;
import X.InterfaceC20910516lQ;
import X.InterfaceC20912116lg;
import X.InterfaceC20972316vO;
import android.view.View;
import androidx.lifecycle.MediatorLiveData;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.link.data.RevPkResult;
import com.bytedance.android.live.link.data.RevPkState;
import com.bytedance.android.live.revlink.impl.mergepk.pkbase.subdatacontext.PkBaseResult;
import com.bytedance.android.live.revlink.impl.multianchor.constants.PlayMode;
import com.bytedance.android.live.revlink.impl.pk.ui.PkItemExposeRecyclerViewOpt;
import com.bytedance.android.livesdk.link.model.IBattleConfigSetting;
import com.bytedance.android.livesdk.link.model.IBattleUserInfo;
import com.bytedance.revenue.platform.api.core.rx.DisposableKt;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import io.reactivex.Observable;
import io.reactivex.Scheduler;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes39.dex */
public class AObjectS94S0200000_43 implements Observer {
    public final int $t;
    public Object l0;
    public Object l1;

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) throws JSONException {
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
            case 7:
                onChanged$7(this, obj);
                break;
            case 8:
                onChanged$8(this, obj);
                break;
            case 9:
                onChanged$9(this, obj);
                break;
        }
    }

    public static final void onChanged$0(AObjectS94S0200000_43 aObjectS94S0200000_43, Object obj) {
        InterfaceC20901816k1 interfaceC20901816k1;
        C20915516mE c20915516mEC1;
        RevPkResult revPkResultLJ;
        Map<String, ? extends PkBaseResult> map = (Map) obj;
        MediatorLiveData mediatorLiveData = (MediatorLiveData) aObjectS94S0200000_43.l0;
        Integer numValueOf = null;
        if (map != null && (interfaceC20901816k1 = (InterfaceC20901816k1) aObjectS94S0200000_43.l1) != null && (c20915516mEC1 = interfaceC20901816k1.c1()) != null && (revPkResultLJ = c20915516mEC1.LJ(map)) != null) {
            numValueOf = Integer.valueOf(revPkResultLJ.ordinal());
        }
        mediatorLiveData.setValue(numValueOf);
    }

    public static final void onChanged$3(AObjectS94S0200000_43 aObjectS94S0200000_43, Object obj) throws JSONException {
        long jLongValue = ((Number) obj).longValue();
        if (C170I.LIZ() <= 0 || jLongValue % C170I.LIZ() == 0) {
            MediatorLiveData mediatorLiveData = (MediatorLiveData) aObjectS94S0200000_43.l0;
            JSONObject jSONObject = new JSONObject();
            C171C c171c = (C171C) aObjectS94S0200000_43.l1;
            jSONObject.put("remain_time", jLongValue);
            jSONObject.put("state", c171c.a.LJIIIZ.getValue());
            mediatorLiveData.setValue(jSONObject);
        }
    }

    public static final void onChanged$2(AObjectS94S0200000_43 aObjectS94S0200000_43, Object obj) {
        C176N c176n = (C176N) aObjectS94S0200000_43.l0;
        ArrayList arrayList = (ArrayList) aObjectS94S0200000_43.l1;
        int iIntValue = ((Integer) obj).intValue();
        PkItemExposeRecyclerViewOpt pkItemExposeRecyclerViewOpt = c176n.f;
        if (pkItemExposeRecyclerViewOpt != null) {
            Intrinsics.checkNotNull(pkItemExposeRecyclerViewOpt);
            Integer num = pkItemExposeRecyclerViewOpt.p;
            View viewFindViewWithTag = pkItemExposeRecyclerViewOpt.findViewWithTag("RecyclerOptBar");
            if (viewFindViewWithTag != null) {
                RecyclerView.LayoutManager layoutManager = pkItemExposeRecyclerViewOpt.getLayoutManager();
                if (layoutManager == null || !layoutManager.isViewPartiallyVisible(viewFindViewWithTag, true, false)) {
                    pkItemExposeRecyclerViewOpt.scrollToPosition(pkItemExposeRecyclerViewOpt.getChildAdapterPosition(viewFindViewWithTag));
                }
            } else if (num != null) {
                pkItemExposeRecyclerViewOpt.scrollToPosition(num.intValue());
            }
        }
        if (iIntValue >= 0 && iIntValue < arrayList.size()) {
            c176n.P0 = (CharSequence) arrayList.get(iIntValue);
        }
    }

    public static final void onChanged$1(AObjectS94S0200000_43 aObjectS94S0200000_43, Object obj) throws JSONException {
        int iOrdinal;
        Integer numValueOf;
        String lynxData;
        C20915516mE c20915516mELJIIZILJ;
        RevPkResult revPkResultLJ;
        AbstractC20930516oe it = (AbstractC20930516oe) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        JSONObject jSONObject = new JSONObject();
        Map<String, ? extends PkBaseResult> map = (Map) ((InterfaceC20912116lg) aObjectS94S0200000_43.l0).cP0().getValue();
        int modType = 0;
        Long lValueOf = null;
        if (map != null && (c20915516mELJIIZILJ = C20901916k2.LJIIZILJ()) != null && (revPkResultLJ = c20915516mELJIIZILJ.LJ(map)) != null) {
            iOrdinal = revPkResultLJ.ordinal();
        } else {
            iOrdinal = 0;
        }
        RevPkState revPkStateLIZJ = it.LIZJ();
        if (revPkStateLIZJ != null) {
            numValueOf = Integer.valueOf(revPkStateLIZJ.ordinal());
        } else {
            numValueOf = null;
        }
        jSONObject.put("state", numValueOf);
        IBattleConfigSetting iBattleConfigSettingXr0 = ((InterfaceC20912116lg) aObjectS94S0200000_43.l0).Xr0();
        if (iBattleConfigSettingXr0 != null) {
            modType = iBattleConfigSettingXr0.getModType();
        }
        jSONObject.put("play_mode", modType);
        jSONObject.put("skin_type", (int) ((InterfaceC20912116lg) aObjectS94S0200000_43.l0).DA0().LIZ);
        jSONObject.put("battle_id", String.valueOf(((InterfaceC20912116lg) aObjectS94S0200000_43.l0).LJJJJLL()));
        jSONObject.put("battle_id_str", String.valueOf(((InterfaceC20912116lg) aObjectS94S0200000_43.l0).LJJJJLL()));
        C20903816kL c20903816kLLJIIIZ = C20901916k2.LJIIIZ();
        if (c20903816kLLJIIIZ != null) {
            lValueOf = Long.valueOf(c20903816kLLJIIIZ.LIZJ());
        }
        jSONObject.put("channel_id_str", String.valueOf(lValueOf));
        InterfaceC20910516lQ battleSettings = ((InterfaceC20912116lg) aObjectS94S0200000_43.l0).getBattleSettings();
        if (battleSettings == null || (lynxData = battleSettings.getLynxData()) == null) {
            lynxData = "";
        }
        jSONObject.put("lynx_data", lynxData);
        jSONObject.put("pk_result", iOrdinal);
        ((MediatorLiveData) aObjectS94S0200000_43.l1).setValue(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
    }

    public static final void onChanged$4(AObjectS94S0200000_43 aObjectS94S0200000_43, Object obj) {
        int iIntValue = ((Number) obj).intValue();
        if (iIntValue == RevPkState.DISABLE.ordinal()) {
            iIntValue = RevPkState.FINISHED.ordinal();
        }
        if (AnonymousClass1702.LIZ.LIZLLL()) {
            Observable observableJust = Observable.just(Integer.valueOf(iIntValue));
            Intrinsics.checkNotNullExpressionValue(observableJust, "just(t)");
            Observable map = observableJust.map(new AFunctionS475S0100000_43((Object) new AObjectS332S0100000_43((C171C) aObjectS94S0200000_43.l0, 457), 110));
            Scheduler schedulerSingle = Schedulers.single();
            Intrinsics.checkNotNullExpressionValue(schedulerSingle, "single()");
            DisposableKt.bind(map.observeOn(schedulerSingle).subscribe(new AConsumerS130S0100000_43((Object) new AObjectS332S0100000_43((MediatorLiveData) aObjectS94S0200000_43.l1, 459), 795), new AConsumerS130S0100000_43((Object) new AObjectS134S0000000_43(214), 797)), ((C171C) aObjectS94S0200000_43.l0).e);
            return;
        }
        ((MediatorLiveData) aObjectS94S0200000_43.l1).setValue(((C171C) aObjectS94S0200000_43.l0).LIZ(iIntValue));
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x007a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void onChanged$5(Y.AObjectS94S0200000_43 r5, java.lang.Object r6) {
        /*
            java.lang.Integer r6 = (java.lang.Integer) r6
            if (r6 == 0) goto L7a
            com.bytedance.android.live.link.data.RevPkState r0 = com.bytedance.android.live.link.data.RevPkState.DISABLE
            int r1 = r0.ordinal()
            int r0 = r6.intValue()
            if (r0 == r1) goto L7a
            int r2 = r6.intValue()
        L14:
            X.1702 r0 = X.AnonymousClass1702.LIZ
            boolean r0 = r0.LIZJ()
            if (r0 == 0) goto L81
            java.lang.Integer r0 = java.lang.Integer.valueOf(r2)
            io.reactivex.Observable r3 = io.reactivex.Observable.just(r0)
            java.lang.String r0 = "just(t)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r0)
            java.lang.Object r1 = r5.l0
            X.16vA r1 = (X.C20970916vA) r1
            Y.AObjectS332S0100000_43 r2 = new Y.AObjectS332S0100000_43
            r0 = 458(0x1ca, float:6.42E-43)
            r2.<init>(r1, r0)
            Y.AFunctionS475S0100000_43 r1 = new Y.AFunctionS475S0100000_43
            r0 = 111(0x6f, float:1.56E-43)
            r1.<init>(r2, r0)
            io.reactivex.Observable r2 = r3.map(r1)
            io.reactivex.Scheduler r1 = io.reactivex.schedulers.Schedulers.single()
            java.lang.String r0 = "single()"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            io.reactivex.Observable r4 = r2.observeOn(r1)
            java.lang.Object r2 = r5.l1
            androidx.lifecycle.MediatorLiveData r2 = (androidx.lifecycle.MediatorLiveData) r2
            Y.AObjectS332S0100000_43 r1 = new Y.AObjectS332S0100000_43
            r0 = 460(0x1cc, float:6.45E-43)
            r1.<init>(r2, r0)
            Y.AConsumerS130S0100000_43 r3 = new Y.AConsumerS130S0100000_43
            r0 = 796(0x31c, float:1.115E-42)
            r3.<init>(r1, r0)
            Y.AObjectS134S0000000_43 r2 = new Y.AObjectS134S0000000_43
            r0 = 215(0xd7, float:3.01E-43)
            r2.<init>(r0)
            Y.AConsumerS130S0100000_43 r1 = new Y.AConsumerS130S0100000_43
            r0 = 798(0x31e, float:1.118E-42)
            r1.<init>(r2, r0)
            io.reactivex.disposables.Disposable r1 = r4.subscribe(r3, r1)
            java.lang.Object r0 = r5.l0
            X.16vA r0 = (X.C20970916vA) r0
            io.reactivex.disposables.CompositeDisposable r0 = r0.o
            com.bytedance.revenue.platform.api.core.rx.DisposableKt.bind(r1, r0)
            return
        L7a:
            com.bytedance.android.live.link.data.RevPkState r0 = com.bytedance.android.live.link.data.RevPkState.FINISHED
            int r2 = r0.ordinal()
            goto L14
        L81:
            java.lang.Object r1 = r5.l1
            androidx.lifecycle.MediatorLiveData r1 = (androidx.lifecycle.MediatorLiveData) r1
            java.lang.Object r0 = r5.l0
            X.16vA r0 = (X.C20970916vA) r0
            org.json.JSONObject r0 = r0.LIZJ(r2)
            r1.setValue(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.AObjectS94S0200000_43.onChanged$5(Y.AObjectS94S0200000_43, java.lang.Object):void");
    }

    public static final void onChanged$6(AObjectS94S0200000_43 aObjectS94S0200000_43, Object obj) {
        List value = (List) obj;
        Intrinsics.checkNotNullParameter(value, "value");
        if (AnonymousClass1702.LIZ.LIZLLL()) {
            Observable observableJust = Observable.just(value);
            Intrinsics.checkNotNullExpressionValue(observableJust, "just(t)");
            Observable map = observableJust.map(new AFunctionS475S0100000_43((Object) new AObjectS134S0000000_43(216), 112));
            Scheduler schedulerSingle = Schedulers.single();
            Intrinsics.checkNotNullExpressionValue(schedulerSingle, "single()");
            DisposableKt.bind(map.observeOn(schedulerSingle).subscribe(new AConsumerS130S0100000_43((Object) new AObjectS332S0100000_43((MediatorLiveData) aObjectS94S0200000_43.l1, 461), 799), new AConsumerS130S0100000_43((Object) new AObjectS134S0000000_43(219), 800)), ((C171C) aObjectS94S0200000_43.l0).e);
            return;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = value.iterator();
        while (it.hasNext()) {
            arrayList.add(new JSONObject(C20972216vN.LJ((FlexModel) it.next())));
        }
        MediatorLiveData mediatorLiveData = (MediatorLiveData) aObjectS94S0200000_43.l1;
        Object objWrap = JSONObject.wrap(arrayList);
        Intrinsics.checkNotNull(objWrap, "null cannot be cast to non-null type org.json.JSONArray");
        mediatorLiveData.setValue(objWrap);
    }

    public static final void onChanged$8(AObjectS94S0200000_43 aObjectS94S0200000_43, Object obj) {
        List list = (List) obj;
        if (list != null) {
            if (AnonymousClass1702.LIZ.LIZJ()) {
                Observable observableJust = Observable.just(list);
                Intrinsics.checkNotNullExpressionValue(observableJust, "just(t)");
                Observable map = observableJust.map(new AFunctionS475S0100000_43((Object) new AObjectS134S0000000_43(217), 113));
                Scheduler schedulerSingle = Schedulers.single();
                Intrinsics.checkNotNullExpressionValue(schedulerSingle, "single()");
                DisposableKt.bind(map.observeOn(schedulerSingle).subscribe(new AConsumerS130S0100000_43((Object) new AObjectS332S0100000_43((MediatorLiveData) aObjectS94S0200000_43.l1, 462), 801), new AConsumerS130S0100000_43((Object) new AObjectS134S0000000_43(220), 803)), ((C20970916vA) aObjectS94S0200000_43.l0).o);
                return;
            }
            ArrayList arrayList = new ArrayList();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(new JSONObject(C20972216vN.LJ((FlexModel) it.next())));
            }
            MediatorLiveData mediatorLiveData = (MediatorLiveData) aObjectS94S0200000_43.l1;
            Object objWrap = JSONObject.wrap(arrayList);
            Intrinsics.checkNotNull(objWrap, "null cannot be cast to non-null type org.json.JSONArray");
            mediatorLiveData.setValue(objWrap);
        }
    }

    public static final void onChanged$9(AObjectS94S0200000_43 aObjectS94S0200000_43, Object obj) {
        List list = (List) obj;
        if (list != null) {
            if (AnonymousClass1702.LIZ.LIZJ()) {
                Observable observableJust = Observable.just(list);
                Intrinsics.checkNotNullExpressionValue(observableJust, "just(t)");
                Observable map = observableJust.map(new AFunctionS475S0100000_43((Object) new AObjectS134S0000000_43(218), 114));
                Scheduler schedulerSingle = Schedulers.single();
                Intrinsics.checkNotNullExpressionValue(schedulerSingle, "single()");
                DisposableKt.bind(map.observeOn(schedulerSingle).subscribe(new AConsumerS130S0100000_43((Object) new AObjectS332S0100000_43((MediatorLiveData) aObjectS94S0200000_43.l1, 463), 802), new AConsumerS130S0100000_43((Object) new AObjectS134S0000000_43(221), 804)), (CompositeDisposable) aObjectS94S0200000_43.l0);
                return;
            }
            ArrayList arrayList = new ArrayList();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(new JSONObject(C20972216vN.LJ((FlexModel) it.next())));
            }
            MediatorLiveData mediatorLiveData = (MediatorLiveData) aObjectS94S0200000_43.l1;
            Object objWrap = JSONObject.wrap(arrayList);
            Intrinsics.checkNotNull(objWrap, "null cannot be cast to non-null type org.json.JSONArray");
            mediatorLiveData.setValue(objWrap);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v2, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r8v3, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r8v4, types: [java.util.HashMap, java.util.LinkedHashMap] */
    public static final void onChanged$7(AObjectS94S0200000_43 aObjectS94S0200000_43, Object obj) throws JSONException {
        int playMode;
        int i;
        long battleId;
        String lynxData;
        ?? EmptyMap;
        JSONObject jSONObject;
        IBattleConfigSetting battleConfigSetting;
        int iIntValue = ((Number) obj).intValue();
        C21223317um.LIZJ(4, "xuzr_scope", "state update in manager", null);
        MediatorLiveData mediatorLiveData = (MediatorLiveData) aObjectS94S0200000_43.l0;
        JSONObject jSONObject2 = new JSONObject();
        InterfaceC20972316vO interfaceC20972316vO = (InterfaceC20972316vO) aObjectS94S0200000_43.l1;
        jSONObject2.put("state", C20972216vN.LJFF(Integer.valueOf(iIntValue)));
        InterfaceC20910516lQ battleSettings = interfaceC20972316vO.getBattleSettings();
        int iOrdinal = 0;
        if (battleSettings != null && (battleConfigSetting = battleSettings.getBattleConfigSetting()) != null) {
            playMode = battleConfigSetting.getPlayMode();
        } else {
            playMode = 0;
        }
        jSONObject2.put("play_mode", playMode);
        C20917316mW skinConfig = interfaceC20972316vO.getSkinConfig();
        if (skinConfig != null) {
            i = (int) skinConfig.LIZ;
        } else {
            i = 0;
        }
        jSONObject2.put("skin_type", i);
        InterfaceC20910516lQ battleSettings2 = interfaceC20972316vO.getBattleSettings();
        long battleId2 = 0;
        if (battleSettings2 != null) {
            battleId = battleSettings2.getBattleId();
        } else {
            battleId = 0;
        }
        jSONObject2.put("battle_id", String.valueOf(battleId));
        InterfaceC20910516lQ battleSettings3 = interfaceC20972316vO.getBattleSettings();
        if (battleSettings3 != null) {
            battleId2 = battleSettings3.getBattleId();
        }
        jSONObject2.put("battle_id_str", String.valueOf(battleId2));
        jSONObject2.put("channel_id_str", String.valueOf(interfaceC20972316vO.getChannelID()));
        InterfaceC20910516lQ battleSettings4 = interfaceC20972316vO.getBattleSettings();
        if (battleSettings4 == null || (lynxData = battleSettings4.getLynxData()) == null) {
            lynxData = "";
        }
        jSONObject2.put("lynx_data", lynxData);
        PlayMode value = interfaceC20972316vO.LIZIZ().getValue();
        if (value != null) {
            iOrdinal = value.ordinal();
        }
        jSONObject2.put("team_mode", iOrdinal);
        Map<String, Long> mapJ0 = interfaceC20972316vO.j0();
        if (mapJ0 != null) {
            EmptyMap = new LinkedHashMap(MapsKt__MapsJVMKt.mapCapacity(mapJ0.size()));
            Iterator it = mapJ0.entrySet().iterator();
            while (it.hasNext()) {
                EmptyMap.put(((Map.Entry) it.next()).getKey(), Integer.valueOf(((int) ((Number) r0.getValue()).longValue()) - 1));
            }
        } else {
            EmptyMap = MapsKt__MapsKt.emptyMap();
        }
        jSONObject2.put("pk_team_info", C20972216vN.LIZLLL(EmptyMap));
        jSONObject2.put("pk_result", interfaceC20972316vO.getPkResult().getValue());
        Map<String, IBattleUserInfo> battleUserInfoMap = interfaceC20972316vO.getBattleUserInfoMap();
        if (battleUserInfoMap != null) {
            jSONObject = C20972216vN.LIZLLL(battleUserInfoMap);
        } else {
            jSONObject = new JSONObject();
        }
        jSONObject2.put("pk_user_info", jSONObject);
        mediatorLiveData.setValue(jSONObject2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AObjectS94S0200000_43(Object obj, MediatorLiveData<Integer> mediatorLiveData, InterfaceC20901816k1 interfaceC20901816k1) {
        this.$t = interfaceC20901816k1;
        this.l0 = obj;
        this.l1 = mediatorLiveData;
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public AObjectS94S0200000_43(androidx.lifecycle.MediatorLiveData r2, androidx.lifecycle.MediatorLiveData<org.json.JSONObject> r3, X.C171C r4) {
        /*
            r1 = this;
            r1.$t = r4
            int r4 = 3 - r4
            if (r4 == 0) goto Lf
            r0 = r1
            r0.l0 = r3
            r0.l1 = r2
        Lb:
            r0.<init>()
            return
        Lf:
            r0 = r1
            r0.l0 = r2
            r0.l1 = r3
            goto Lb
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.AObjectS94S0200000_43.<init>(androidx.lifecycle.MediatorLiveData, X.171C, int):void");
    }
}
