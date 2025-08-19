package Y;

import X.C1784050wPw;
import X.C1791950wcg;
import X.C2267761Dil;
import X.C2267801Dip;
import X.C2267881Dix;
import X.C2267911Dj0;
import X.C2268001Dj9;
import X.C2268111DjK;
import X.C2274461DtZ;
import X.InterfaceC2267141Dhl;
import X.InterfaceC2267821Dir;
import X.InterfaceC2274251DtE;
import X.ServiceConnectionC2267791Dio;
import android.content.Intent;
import android.os.RemoteException;
import com.benchmark.collection.ByteBenchV2;
import com.benchmark.collection.CollectionSettings;
import com.benchmark.tools.DefaultSharedpreference;
import com.bytedance.android.livesdk.widget.crop.CustomThemeCropFragment;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.awemeservice.AwemeCollectEventDispatcher;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.property.ToolBtmRigisterThread;
import com.ss.android.ugc.aweme.shortvideo.ui.singlecreation.RecordPageAbilityDelegate;
import com.ss.android.ugc.aweme.shortvideo.ui.singlecreation.SCRecordPageAbilityDelegate;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.jvm.internal.ALambdaS574S0200000_49;
import kotlin.jvm.internal.Ref;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes46.dex */
public class ACallableS435S0100000_49 implements Callable {
    public final int $t;
    public Object l0;

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.$t) {
            case 0:
                return call$0(this);
            case 1:
                return call$1(this);
            case 2:
                return call$2(this);
            case 3:
                return call$3(this);
            case 4:
                return call$4(this);
            case 5:
                return call$5(this);
            case 6:
                return call$6(this);
            case 7:
                return call$7(this);
            case 8:
                return call$8(this);
            default:
                return null;
        }
    }

    public static final Object call$2(ACallableS435S0100000_49 aCallableS435S0100000_49) {
        return ((CustomThemeCropFragment) aCallableS435S0100000_49.l0).saveToFile();
    }

    public static final Object call$3(ACallableS435S0100000_49 aCallableS435S0100000_49) {
        AwemeCollectEventDispatcher.LIZIZ.removeObserver((Observer) aCallableS435S0100000_49.l0);
        return Unit.INSTANCE;
    }

    public static final Object call$4(ACallableS435S0100000_49 aCallableS435S0100000_49) {
        AwemeCollectEventDispatcher.LIZIZ.removeObserver((Observer) aCallableS435S0100000_49.l0);
        return Unit.INSTANCE;
    }

    public static final Object call$5(ACallableS435S0100000_49 aCallableS435S0100000_49) {
        InterfaceC2274251DtE.h4.LIZ(((RecordPageAbilityDelegate) aCallableS435S0100000_49.l0).a);
        return Unit.INSTANCE;
    }

    public static final Object call$8(ACallableS435S0100000_49 aCallableS435S0100000_49) {
        ((Runnable) aCallableS435S0100000_49.l0).run();
        return null;
    }

    public static final Object call$7(ACallableS435S0100000_49 aCallableS435S0100000_49) {
        ServiceConnectionC2267791Dio serviceConnectionC2267791Dio = (ServiceConnectionC2267791Dio) aCallableS435S0100000_49.l0;
        C2267801Dip c2267801Dip = serviceConnectionC2267791Dio.d;
        InterfaceC2267141Dhl interfaceC2267141Dhl = c2267801Dip.LIZ;
        if (interfaceC2267141Dhl != null) {
            try {
                String str = serviceConnectionC2267791Dio.a;
                if (str != null) {
                    interfaceC2267141Dhl.LJJJJ(serviceConnectionC2267791Dio.b, serviceConnectionC2267791Dio.c, str, c2267801Dip.LIZLLL);
                    return null;
                }
                return null;
            } catch (RemoteException e) {
                C2267761Dil.LIZ(e);
                return null;
            }
        }
        return null;
    }

    public static final Object call$0(ACallableS435S0100000_49 aCallableS435S0100000_49) {
        InterfaceC2267141Dhl interfaceC2267141Dhl;
        C2267801Dip c2267801Dip = ((ByteBenchV2) aCallableS435S0100000_49.l0).LIZIZ;
        c2267801Dip.getClass();
        if (C2267911Dj0.LIZJ.LIZIZ.LJ) {
            if (c2267801Dip.LJI && (interfaceC2267141Dhl = c2267801Dip.LIZ) != null) {
                try {
                    interfaceC2267141Dhl.LJJLIIIJJI();
                    return null;
                } catch (RemoteException e) {
                    C2267761Dil.LIZ(e);
                    return null;
                }
            }
            InterfaceC2267821Dir interfaceC2267821Dir = c2267801Dip.LJ;
            if (interfaceC2267821Dir != null) {
                ((C2267881Dix) interfaceC2267821Dir).LIZ(102, -1, "stop failed");
                return null;
            }
            return null;
        }
        c2267801Dip.LJFF.stopByteBench();
        InterfaceC2267821Dir interfaceC2267821Dir2 = c2267801Dip.LJ;
        if (interfaceC2267821Dir2 != null) {
            ((C2267881Dix) interfaceC2267821Dir2).LIZIZ(102, "stop");
            return null;
        }
        return null;
    }

    /* JADX WARN: Type inference failed for: r0v13, types: [T, java.lang.String] */
    public static final Object call$6(ACallableS435S0100000_49 aCallableS435S0100000_49) {
        if (((Boolean) ToolBtmRigisterThread.LIZ.getValue()).booleanValue()) {
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            Intent intent = ((SCRecordPageAbilityDelegate) aCallableS435S0100000_49.l0).a.getIntent();
            if (intent != null) {
                objectRef.element = intent.getStringExtra("source_btm_token");
            }
            SCRecordPageAbilityDelegate sCRecordPageAbilityDelegate = (SCRecordPageAbilityDelegate) aCallableS435S0100000_49.l0;
            C2274461DtZ.LIZIZ(sCRecordPageAbilityDelegate.a, new ALambdaS574S0200000_49(sCRecordPageAbilityDelegate, (SCRecordPageAbilityDelegate) objectRef, (Ref.ObjectRef<String>) 25));
        }
        InterfaceC2274251DtE.h4.LIZ(((SCRecordPageAbilityDelegate) aCallableS435S0100000_49.l0).a);
        return Unit.INSTANCE;
    }

    public static final Object call$1(ACallableS435S0100000_49 aCallableS435S0100000_49) throws JSONException {
        String str;
        ByteBenchV2 byteBenchV2 = ((C2267881Dix) aCallableS435S0100000_49.l0).LIZ;
        String[] result = byteBenchV2.LIZIZ.LJFF.getResult();
        if (result != null) {
            String str2 = null;
            if (result.length > 0) {
                str = result[0];
            } else {
                str = null;
            }
            if (result.length > 1) {
                str2 = result[1];
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("result: ");
            sb.append(str);
            StringBuilderCache.release(sb);
            C1784050wPw.LIZ("BytebenchV2");
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("leftTask: ");
            sb2.append(str2);
            StringBuilderCache.release(sb2);
            C1784050wPw.LIZ("BytebenchV2");
            try {
                if (byteBenchV2.LIZ != null && str != null) {
                    JSONObject jSONObject = new JSONObject(str);
                    jSONObject.put("sdk_version", "2.0.10-1");
                    C1791950wcg.onEvent("bytebench_task", jSONObject);
                    if (C2267911Dj0.LIZJ.LIZIZ.LIZLLL == CollectionSettings.REPORT_MODE.FAAS_API) {
                        C2268111DjK.LIZ(new ACallableS397S0100000_10(jSONObject, 3), C2268111DjK.LJ);
                    }
                }
            } catch (Exception e) {
                C2267761Dil.LIZ(e);
            }
            if (str2 != null) {
                DefaultSharedpreference.getInstance().setString(C2268001Dj9.LJIJI.LIZ, "benchmark", str2);
                if (byteBenchV2.LIZLLL == ByteBenchV2.STATUS.QUITTING) {
                    byteBenchV2.LIZLLL = ByteBenchV2.STATUS.LOAD;
                }
            } else {
                byteBenchV2.LIZLLL = ByteBenchV2.STATUS.INVALID;
            }
        }
        return Boolean.TRUE;
    }

    public ACallableS435S0100000_49(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }
}
