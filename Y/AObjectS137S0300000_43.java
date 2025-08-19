package Y;

import X.AbstractC20930516oe;
import X.C20903816kL;
import X.C20915516mE;
import X.InterfaceC20901816k1;
import X.InterfaceC20910516lQ;
import X.InterfaceC20912116lg;
import androidx.lifecycle.MediatorLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.live.link.data.RevPkResult;
import com.bytedance.android.live.link.data.RevPkState;
import com.bytedance.android.live.revlink.impl.mergepk.pkbase.subdatacontext.PkBaseResult;
import com.bytedance.android.livesdk.link.model.IBattleConfigSetting;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes39.dex */
public class AObjectS137S0300000_43 implements Observer {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) throws JSONException {
        switch (this.$t) {
            case 0:
                onChanged$0(this, obj);
                break;
            case 1:
                onChanged$1(this, obj);
                break;
        }
    }

    public static final void onChanged$0(AObjectS137S0300000_43 aObjectS137S0300000_43, Object obj) throws JSONException {
        int iOrdinal;
        Integer numValueOf;
        String lynxData;
        C20903816kL c20903816kLN;
        RevPkState revPkStateLIZJ;
        InterfaceC20901816k1 interfaceC20901816k1;
        C20915516mE c20915516mEC1;
        RevPkResult revPkResultLJ;
        AbstractC20930516oe abstractC20930516oe = (AbstractC20930516oe) obj;
        JSONObject jSONObject = new JSONObject();
        Map<String, ? extends PkBaseResult> map = (Map) ((InterfaceC20912116lg) aObjectS137S0300000_43.l0).cP0().getValue();
        int modType = 0;
        Long lValueOf = null;
        if (map != null && (interfaceC20901816k1 = (InterfaceC20901816k1) aObjectS137S0300000_43.l1) != null && (c20915516mEC1 = interfaceC20901816k1.c1()) != null && (revPkResultLJ = c20915516mEC1.LJ(map)) != null) {
            iOrdinal = revPkResultLJ.ordinal();
        } else {
            iOrdinal = 0;
        }
        if (abstractC20930516oe != null && (revPkStateLIZJ = abstractC20930516oe.LIZJ()) != null) {
            numValueOf = Integer.valueOf(revPkStateLIZJ.ordinal());
        } else {
            numValueOf = null;
        }
        jSONObject.put("state", numValueOf);
        IBattleConfigSetting iBattleConfigSettingXr0 = ((InterfaceC20912116lg) aObjectS137S0300000_43.l0).Xr0();
        if (iBattleConfigSettingXr0 != null) {
            modType = iBattleConfigSettingXr0.getModType();
        }
        jSONObject.put("play_mode", modType);
        jSONObject.put("skin_type", (int) ((InterfaceC20912116lg) aObjectS137S0300000_43.l0).DA0().LIZ);
        jSONObject.put("battle_id", String.valueOf(((InterfaceC20912116lg) aObjectS137S0300000_43.l0).LJJJJLL()));
        jSONObject.put("battle_id_str", String.valueOf(((InterfaceC20912116lg) aObjectS137S0300000_43.l0).LJJJJLL()));
        InterfaceC20901816k1 interfaceC20901816k12 = (InterfaceC20901816k1) aObjectS137S0300000_43.l1;
        if (interfaceC20901816k12 != null && (c20903816kLN = interfaceC20901816k12.N()) != null) {
            lValueOf = Long.valueOf(c20903816kLN.LIZJ());
        }
        jSONObject.put("channel_id_str", String.valueOf(lValueOf));
        InterfaceC20910516lQ battleSettings = ((InterfaceC20912116lg) aObjectS137S0300000_43.l0).getBattleSettings();
        if (battleSettings == null || (lynxData = battleSettings.getLynxData()) == null) {
            lynxData = "";
        }
        jSONObject.put("lynx_data", lynxData);
        jSONObject.put("pk_result", iOrdinal);
        ((MediatorLiveData) aObjectS137S0300000_43.l2).setValue(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0078  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void onChanged$1(Y.AObjectS137S0300000_43 r5, java.lang.Object r6) {
        /*
            java.lang.Integer r6 = (java.lang.Integer) r6
            if (r6 == 0) goto L78
            com.bytedance.android.live.link.data.RevPkState r0 = com.bytedance.android.live.link.data.RevPkState.DISABLE
            int r1 = r0.ordinal()
            int r0 = r6.intValue()
            if (r0 == r1) goto L78
            int r2 = r6.intValue()
        L14:
            X.1702 r0 = X.AnonymousClass1702.LIZ
            boolean r0 = r0.LIZJ()
            if (r0 == 0) goto L7f
            java.lang.Integer r0 = java.lang.Integer.valueOf(r2)
            io.reactivex.Observable r3 = io.reactivex.Observable.just(r0)
            java.lang.String r0 = "just(t)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r0)
            java.lang.Object r1 = r5.l2
            X.16vO r1 = (X.InterfaceC20972316vO) r1
            Y.AObjectS332S0100000_43 r2 = new Y.AObjectS332S0100000_43
            r0 = 424(0x1a8, float:5.94E-43)
            r2.<init>(r1, r0)
            Y.AFunctionS475S0100000_43 r1 = new Y.AFunctionS475S0100000_43
            r0 = 107(0x6b, float:1.5E-43)
            r1.<init>(r2, r0)
            io.reactivex.Observable r2 = r3.map(r1)
            io.reactivex.Scheduler r1 = io.reactivex.schedulers.Schedulers.single()
            java.lang.String r0 = "single()"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            io.reactivex.Observable r4 = r2.observeOn(r1)
            java.lang.Object r2 = r5.l1
            androidx.lifecycle.MediatorLiveData r2 = (androidx.lifecycle.MediatorLiveData) r2
            Y.AObjectS332S0100000_43 r1 = new Y.AObjectS332S0100000_43
            r0 = 425(0x1a9, float:5.96E-43)
            r1.<init>(r2, r0)
            Y.AConsumerS130S0100000_43 r3 = new Y.AConsumerS130S0100000_43
            r0 = 762(0x2fa, float:1.068E-42)
            r3.<init>(r1, r0)
            Y.AObjectS134S0000000_43 r2 = new Y.AObjectS134S0000000_43
            r0 = 204(0xcc, float:2.86E-43)
            r2.<init>(r0)
            Y.AConsumerS130S0100000_43 r1 = new Y.AConsumerS130S0100000_43
            r0 = 763(0x2fb, float:1.069E-42)
            r1.<init>(r2, r0)
            io.reactivex.disposables.Disposable r1 = r4.subscribe(r3, r1)
            java.lang.Object r0 = r5.l0
            io.reactivex.disposables.CompositeDisposable r0 = (io.reactivex.disposables.CompositeDisposable) r0
            com.bytedance.revenue.platform.api.core.rx.DisposableKt.bind(r1, r0)
            return
        L78:
            com.bytedance.android.live.link.data.RevPkState r0 = com.bytedance.android.live.link.data.RevPkState.FINISHED
            int r2 = r0.ordinal()
            goto L14
        L7f:
            java.lang.Object r1 = r5.l1
            androidx.lifecycle.MediatorLiveData r1 = (androidx.lifecycle.MediatorLiveData) r1
            java.lang.Object r0 = r5.l2
            X.16vO r0 = (X.InterfaceC20972316vO) r0
            org.json.JSONObject r0 = X.C20972216vN.LIZ(r2, r0)
            r1.setValue(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.AObjectS137S0300000_43.onChanged$1(Y.AObjectS137S0300000_43, java.lang.Object):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AObjectS137S0300000_43(Object obj, InterfaceC20912116lg interfaceC20912116lg, InterfaceC20901816k1 interfaceC20901816k1, MediatorLiveData<String> mediatorLiveData) {
        this.$t = mediatorLiveData;
        this.l0 = obj;
        this.l1 = interfaceC20912116lg;
        this.l2 = interfaceC20901816k1;
    }
}
