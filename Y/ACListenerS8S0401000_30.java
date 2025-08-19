package Y;

import X.C1415510mpW;
import X.C1415560mpb;
import X.C1417080ms3;
import X.C1417100ms5;
import X.C1606010rmm;
import X.C2359291HGy;
import X.C274780Aj3;
import X.C929680aBv;
import X.InterfaceC1415590mpe;
import X.InterfaceC1416530mrA;
import X.InterfaceC1417500msj;
import android.app.Activity;
import android.content.DialogInterface;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.recharge.model.RechargeVerifyTraceStep;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.R;
import java.util.HashMap;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes25.dex */
public class ACListenerS8S0401000_30 implements DialogInterface.OnClickListener {
    public final int $t;
    public int i4;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        switch (this.$t) {
            case 0:
                onClick$0(this, dialogInterface, i);
                break;
            case 1:
                onClick$1(this, dialogInterface, i);
                break;
        }
    }

    public static final void onClick$1(ACListenerS8S0401000_30 aCListenerS8S0401000_30, DialogInterface dialogInterface, int i) {
        Bundle bundle = (Bundle) aCListenerS8S0401000_30.l0;
        Activity activity = (Activity) aCListenerS8S0401000_30.l1;
        int i2 = aCListenerS8S0401000_30.i4;
        C1417100ms5 c1417100ms5 = (C1417100ms5) aCListenerS8S0401000_30.l2;
        InterfaceC1417500msj interfaceC1417500msj = (InterfaceC1417500msj) aCListenerS8S0401000_30.l3;
        dialogInterface.dismiss();
        if (bundle != null) {
            String string = bundle.getString("enter_from", "");
            if (TextUtils.equals(string, "guest_connection") || TextUtils.equals(string, "voice_live")) {
                HashMap map = new HashMap();
                map.put("verify_type", "realname");
                C2359291HGy.LIZLLL().sendLog("livesdk_guest_connection_verify_popup_click", map, Room.class, new C274780Aj3());
            }
        }
        C1417080ms3.LIZ(activity, i2, c1417100ms5, bundle, interfaceC1417500msj);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void onClick$0(ACListenerS8S0401000_30 aCListenerS8S0401000_30, DialogInterface dialogInterface, int i) {
        if (new SSettingKey<Boolean>() { // from class: X.0On4
            {
                Boolean bool = Boolean.FALSE;
            }
        }.getValue().booleanValue()) {
            Activity activity = (Activity) aCListenerS8S0401000_30.l0;
            String scene = (String) ((Ref.ObjectRef) aCListenerS8S0401000_30.l1).element;
            String flow = (String) ((Ref.ObjectRef) aCListenerS8S0401000_30.l2).element;
            final InterfaceC1415590mpe interfaceC1415590mpe = (InterfaceC1415590mpe) aCListenerS8S0401000_30.l3;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("start to verify with authentication 3.0， scene：");
            sb.append(scene);
            sb.append(", flow: ");
            sb.append(flow);
            ALogger.i("LiveRechargeInterceptor", StringBuilderCache.release(sb));
            final Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("faceOnly", String.valueOf(false)));
            C1415510mpW c1415510mpW = new C1415510mpW();
            final C1415560mpb c1415560mpb = new C1415560mpb();
            Intrinsics.checkNotNullParameter(scene, "scene");
            c1415560mpb.LIZJ.put(Scene.SCENE_SERVICE, scene);
            Intrinsics.checkNotNullParameter(flow, "flow");
            c1415560mpb.LIZJ.put("flow", flow);
            c1415560mpb.LIZLLL = false;
            c1415560mpb.LIZ = activity;
            c1415560mpb.LIZIZ = new InterfaceC1416530mrA() { // from class: X.0mpd
                @Override // X.InterfaceC1416530mrA
                public final void LIZ(C1417240msJ c1417240msJ) {
                    Integer numValueOf;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("receive Certication  result， isFaceOnly: ");
                    sb2.append(c1415560mpb.LIZLLL);
                    sb2.append(", errorCode = ");
                    sb2.append(Integer.valueOf(c1417240msJ.LIZIZ));
                    sb2.append(", status = ");
                    C1417220msH c1417220msH = c1417240msJ.LIZ;
                    if (c1417220msH != null) {
                        numValueOf = Integer.valueOf(c1417220msH.LIZ);
                    } else {
                        numValueOf = null;
                    }
                    sb2.append(numValueOf);
                    ALogger.i("LiveRechargeInterceptor", StringBuilderCache.release(sb2));
                    if (c1415560mpb.LIZLLL) {
                        if (c1417240msJ.LIZIZ == 0) {
                            ToastUtil.centerToast(C1621630sBy.LJJIII(R.string.__res_0x7f1192dd));
                            InterfaceC1415590mpe interfaceC1415590mpe2 = interfaceC1415590mpe;
                            if (interfaceC1415590mpe2 != null) {
                                interfaceC1415590mpe2.LIZ(3);
                            }
                            mapMutableMapOf.put("verify_result", "success");
                        } else {
                            ToastUtil.centerToast(C1621630sBy.LJJIII(R.string.__res_0x7f11967a));
                            InterfaceC1415590mpe interfaceC1415590mpe3 = interfaceC1415590mpe;
                            if (interfaceC1415590mpe3 != null) {
                                interfaceC1415590mpe3.LIZ(1);
                            }
                            mapMutableMapOf.put("verify_result", "fail");
                        }
                    } else {
                        C1417220msH c1417220msH2 = c1417240msJ.LIZ;
                        if (c1417220msH2 != null) {
                            InterfaceC1415590mpe interfaceC1415590mpe4 = interfaceC1415590mpe;
                            Map<String, String> map = mapMutableMapOf;
                            if (c1417220msH2.LIZ == 1) {
                                ToastUtil.centerToast(C1621630sBy.LJJIII(R.string.__res_0x7f1192dd));
                                if (interfaceC1415590mpe4 != null) {
                                    interfaceC1415590mpe4.LIZ(3);
                                }
                                map.put("verify_result", "success");
                            } else {
                                if (interfaceC1415590mpe4 != null) {
                                    interfaceC1415590mpe4.LIZ(1);
                                }
                                map.put("verify_result", "fail");
                            }
                        }
                    }
                    mapMutableMapOf.put("live_result", String.valueOf(c1417240msJ));
                    C929680aBv.LIZ(RechargeVerifyTraceStep.STEP_RECHARGE_VERIFY_RESULT, c1417240msJ.LIZIZ, "", "", "", mapMutableMapOf);
                }
            };
            C929680aBv.LIZ(RechargeVerifyTraceStep.STEP_RECHARGE_VERIFY_SDK, 0, "", "", "", mapMutableMapOf);
            c1415510mpW.LIZ(c1415560mpb.LIZ, c1415560mpb);
        } else {
            Activity activity2 = (Activity) aCListenerS8S0401000_30.l0;
            String str = (String) ((Ref.ObjectRef) aCListenerS8S0401000_30.l1).element;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("start to verify with authentication old， source：");
            sb2.append(str);
            ALogger.i("LiveRechargeInterceptor", StringBuilderCache.release(sb2));
            Uri uriBuild = Uri.parse(new SSettingKey<String>() { // from class: X.0mpf
            }.getValue()).buildUpon().appendQueryParameter("enter_from", str).build();
            if (uriBuild != null) {
                C1606010rmm.LIZIZ.action().handleSchema(activity2, uriBuild.toString(), new Bundle());
            }
        }
        C929680aBv.LIZ(RechargeVerifyTraceStep.STEP_RECHARGE_VERIFY_CONFIRM_CLICK, aCListenerS8S0401000_30.i4, "", "", "", MapsKt__MapsKt.emptyMap());
        dialogInterface.dismiss();
    }

    public ACListenerS8S0401000_30(Object obj, int i, Object obj2, Object obj3, Object obj4, int i2) {
        this.$t = i2;
        this.l0 = obj3;
        this.l1 = obj;
        this.i4 = i;
        this.l2 = obj2;
        this.l3 = obj4;
    }
}
