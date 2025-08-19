package X;

import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.ies.web.jsbridge2.BaseStatefulMethod;
import com.bytedance.ies.web.jsbridge2.CallContext;
import java.lang.ref.WeakReference;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0mwq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1420050mwq extends BaseStatefulMethod<C1420060mwr, JSONObject> {
    public final String a;
    public final C1420070mws b;

    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void onTerminate() {
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.0mws] */
    public C1420050mwq(String method) {
        Intrinsics.checkNotNullParameter(method, "method");
        this.a = method;
        this.b = new InterfaceC20645315jk() { // from class: X.0mws
            @Override // X.InterfaceC20645315jk
            public final void onFailure(JSONObject jSONObject) {
                this.LIZ.finishWithResult(jSONObject);
            }

            @Override // X.InterfaceC20645315jk
            public final void onSuccess(JSONObject jSONObject) {
                this.LIZ.finishWithResult(jSONObject);
            }
        };
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(C1420060mwr c1420060mwr, CallContext context) {
        Long lValueOf;
        Long lValueOf2;
        int iIntValue;
        C1420060mwr params = c1420060mwr;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        String strLJFF = params.LJFF();
        if (strLJFF != null) {
            lValueOf = Long.valueOf(Long.parseLong(strLJFF));
        } else {
            lValueOf = null;
        }
        String strLJII = params.LJII();
        if (strLJII != null) {
            lValueOf2 = Long.valueOf(Long.parseLong(strLJII));
        } else {
            lValueOf2 = null;
        }
        String strLIZIZ = params.LIZIZ();
        String strLIZJ = params.LIZJ();
        Integer numLJI = params.LJI();
        if (numLJI != null) {
            iIntValue = numLJI.intValue();
        } else {
            iIntValue = 7;
        }
        String strLIZLLL = params.LIZLLL();
        String str = "";
        if (strLIZLLL == null) {
            strLIZLLL = "";
        }
        String strLJ = params.LJ();
        if (strLJ != null) {
            str = strLJ;
        }
        int iLIZ = params.LIZ();
        String str2 = this.a;
        switch (str2.hashCode()) {
            case -1946912619:
                if (str2.equals("joinFansGroup")) {
                    ((IHostAction) ServiceManager.LJIIJ(IHostAction.class)).addGroupMemberListForFans(strLIZIZ, strLIZJ, lValueOf, lValueOf2, iIntValue, this.b);
                    break;
                }
                break;
            case -1685397245:
                if (str2.equals("createFansGroup")) {
                    ((IHostAction) ServiceManager.LJIIJ(IHostAction.class)).createGroupConversationForFans(CollectionsKt__CollectionsKt.arrayListOf(lValueOf), str, this.b);
                    break;
                }
                break;
            case -137931493:
                if (str2.equals("openFansGroupSetting")) {
                    RxBus.LIZJ().LIZ(new C07S3(strLIZIZ, strLIZLLL, null, new WeakReference(context.getContext())));
                    break;
                }
                break;
            case 1835314847:
                if (str2.equals("enterFansGroupChat")) {
                    ((IHostAction) ServiceManager.LJIIJ(IHostAction.class)).startChat(context.getContext(), strLIZIZ, iLIZ, this.b);
                    break;
                }
                break;
        }
    }
}
