package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.im.IMInternalProxy;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0xoD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1837540xoD extends AbstractC1565830qjy {
    public long a;

    @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
    public final String getName() {
        return "syncElderlyPeopleAnswerResultToChat";
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1837540xoD(ContextProviderFactory contextProviderFactory) {
        super(contextProviderFactory);
        Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
    }

    @Override // X.AbstractC1565830qjy
    public final void LIZIZ(JSONObject params, C1565820qjx iReturn) throws NumberFormatException {
        int i;
        int iIntValue;
        int iIntValue2;
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(iReturn, "iReturn");
        this.a = System.currentTimeMillis();
        params.optString("chat_type");
        String strOptString = params.optString("cid");
        boolean zAreEqual = Intrinsics.areEqual(params.optString("pass"), ProfileManager.VERSION);
        String strOptString2 = params.optString("score");
        if (strOptString2 != null) {
            Integer.parseInt(strOptString2);
        }
        String strOptString3 = params.optString("answer_type");
        if (strOptString3 != null) {
            i = Integer.parseInt(strOptString3);
        } else {
            i = 0;
        }
        Integer numValueOf2 = null;
        try {
            String strOptString4 = params.optString("sub_id");
            if (strOptString4 != null) {
                numValueOf = Integer.valueOf(Integer.parseInt(strOptString4));
            } else {
                numValueOf = null;
            }
            Intrinsics.checkNotNull(numValueOf);
            iIntValue = numValueOf.intValue();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.pla.bul.xb.idl.peo", "h", "java/lang/Exception", ProfileManager.VERSION);
            iIntValue = 0;
        }
        try {
            String strOptString5 = params.optString("type");
            if (strOptString5 != null) {
                numValueOf2 = Integer.valueOf(Integer.parseInt(strOptString5));
            }
            Intrinsics.checkNotNull(numValueOf2);
            iIntValue2 = numValueOf2.intValue();
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.i.bu.cha.pla.bul.xb.idl.peo", "h", "java/lang/Exception", ProfileManager.VERSION);
            iIntValue2 = 0;
        }
        params.optString("answer_count");
        IMInternalProxy.get().getMobService().LJIIJJI(i, iIntValue, iIntValue2, strOptString, zAreEqual);
        C553401yz.LIZ(0, "syncElderlyPeopleAnswerResultToChat", System.currentTimeMillis() - this.a, String.valueOf(params), null, null);
    }
}
