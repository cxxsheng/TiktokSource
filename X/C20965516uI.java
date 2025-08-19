package X;

import Y.AObjectS180S0100000_43;
import Y.AObjectS332S0100000_43;
import android.net.Uri;
import androidx.lifecycle.MediatorLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.live.revlink.impl.mergepk.pkbase.PkBaseDataContext;
import com.bytedance.android.live.revlink.link.biz.component.BreakThroughBarUIOperation;
import com.bytedance.android.livesdk.link.model.IBattleTitleConfig;
import com.bytedance.android.livesdk.link.model.IBreakthroughConfig;
import com.bytedance.android.livesdk.link.model.IBreakthroughInfo;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.revenue.platform.api.serialize.Json;
import com.xiaomi.mipush.sdk.MiPushMessage;
import io.reactivex.disposables.CompositeDisposable;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.16uI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20965516uI {
    public final InterfaceC20966416uR LIZ;
    public final InterfaceC20912116lg LIZIZ;
    public final InterfaceC1487320ohL LIZJ;
    public final InterfaceC20901816k1 LIZLLL;
    public final InterfaceC20896516jA LJ;
    public final Function3<AbstractC20969316uu<C20969116us>, Uri, Function1<? super InterfaceC1641530si4, Unit>, C17MI> LJFF;
    public final InterfaceC20966516uS LJI;
    public boolean LJII;
    public final String LJIIIIZZ;
    public C17MI LJIIIZ;
    public final ArrayList<String> LJIIJ;
    public final ArrayList<String> LJIIJJI;
    public boolean LJIIL;
    public boolean LJIILIIL;
    public final CompositeDisposable LJIILJJIL;
    public boolean LJIILL;
    public final AObjectS180S0100000_43 LJIILLIIL;
    public final AObjectS180S0100000_43 LJIIZILJ;
    public final AObjectS180S0100000_43 LJIJ;

    public final void LIZJ() {
        C17NE<?> c17neM8;
        if (!this.LJIILIIL) {
            LIZ("reload");
        }
        this.LJI.LIZJ();
        this.LJIIL = false;
        C17MI c17mi = this.LJIIIZ;
        if (c17mi != null && (c17neM8 = c17mi.m8()) != null) {
            c17neM8.load();
        }
    }

    public final void LIZLLL(JSONObject jSONObject) {
        C17NE<?> c17neM8;
        C17MI c17mi = this.LJIIIZ;
        if (c17mi != null && (c17neM8 = c17mi.m8()) != null) {
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
            Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
            c17neM8.sendJsEvent("H5_webcastNotification", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
        }
    }

    public final void LIZ(String str) {
        if (this.LJIILIIL) {
            return;
        }
        this.LJI.LJFF(this.LJIIIIZZ, str);
        this.LJIILIIL = true;
        this.LJIIIZ = this.LJFF.invoke(new C20969016ur(), null, new AObjectS332S0100000_43(this, 467));
    }

    public static String LIZIZ(IBreakthroughConfig iBreakthroughConfig, IBreakthroughInfo iBreakthroughInfo, IBattleTitleConfig iBattleTitleConfig) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        String json = GsonProtectorUtils.toJson(Json.getGson(), iBreakthroughConfig);
        Intrinsics.checkNotNullExpressionValue(json, "gson.toJson(obj)");
        jSONObject.put("config", json);
        String json2 = GsonProtectorUtils.toJson(Json.getGson(), iBreakthroughInfo);
        Intrinsics.checkNotNullExpressionValue(json2, "gson.toJson(obj)");
        jSONObject.put("info", json2);
        String json3 = GsonProtectorUtils.toJson(Json.getGson(), iBattleTitleConfig);
        Intrinsics.checkNotNullExpressionValue(json3, "gson.toJson(obj)");
        jSONObject.put(MiPushMessage.KEY_TITLE, json3);
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
        return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
    }

    public C20965516uI(InterfaceC20966416uR breakThroughViewModel, PkBaseDataContext pkBaseDataContext, InterfaceC1487320ohL roomService, InterfaceC20901616jz interfaceC20901616jz, InterfaceC20896516jA interfaceC20896516jA, Function3 createCardFunc, BreakThroughBarUIOperation uiOperation) {
        Intrinsics.checkNotNullParameter(breakThroughViewModel, "breakThroughViewModel");
        Intrinsics.checkNotNullParameter(pkBaseDataContext, "pkBaseDataContext");
        Intrinsics.checkNotNullParameter(roomService, "roomService");
        Intrinsics.checkNotNullParameter(createCardFunc, "createCardFunc");
        Intrinsics.checkNotNullParameter(uiOperation, "uiOperation");
        this.LIZ = breakThroughViewModel;
        this.LIZIZ = pkBaseDataContext;
        this.LIZJ = roomService;
        this.LIZLLL = interfaceC20901616jz;
        this.LJ = interfaceC20896516jA;
        this.LJFF = createCardFunc;
        this.LJI = uiOperation;
        this.LJIIIIZZ = C20467714wC.LIZ.LIZ();
        this.LJIIJ = new ArrayList<>();
        this.LJIIJJI = new ArrayList<>();
        this.LJIILJJIL = new CompositeDisposable();
        this.LJIILLIIL = new AObjectS180S0100000_43(this, (MediatorLiveData<Integer>) 136);
        this.LJIIZILJ = new AObjectS180S0100000_43(this, (MediatorLiveData<Integer>) 135);
        this.LJIJ = new AObjectS180S0100000_43(this, (MediatorLiveData<Integer>) 134);
    }
}
