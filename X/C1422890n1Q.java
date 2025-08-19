package X;

import com.bytedance.android.annie.Annie;
import com.bytedance.android.annie.bridge.GetSettingsResultModel;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0n1Q, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1422890n1Q extends AbstractC1411040miJ<C1422900n1R, GetSettingsResultModel> {
    /* JADX WARN: Type inference failed for: r0v24, types: [X.0n1S, java.lang.Object] */
    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(Object obj, CallContext context) {
        C1422900n1R params = (C1422900n1R) obj;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        List<C1422910n1S> listLIZ = params.LIZ();
        ArrayList arrayList = new ArrayList();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (C1422910n1S c1422910n1S : listLIZ) {
            String strLIZIZ = c1422910n1S.LIZIZ();
            String strLIZ = c1422910n1S.LIZ();
            if (strLIZIZ.length() > 0) {
                ?? r0 = new Object() { // from class: X.0n1S

                    @SerializedName("key")
                    public String LIZ = "";

                    @SerializedName("biz")
                    public String LIZIZ = "";

                    public final String LIZ() {
                        return this.LIZIZ;
                    }

                    public final String LIZIZ() {
                        return this.LIZ;
                    }

                    public final void LIZJ(String str) {
                        Intrinsics.checkNotNullParameter(str, "<set-?>");
                        this.LIZIZ = str;
                    }

                    public final void LIZLLL(String str) {
                        Intrinsics.checkNotNullParameter(str, "<set-?>");
                        this.LIZ = str;
                    }
                };
                r0.LIZLLL(strLIZIZ);
                r0.LIZJ(strLIZ);
                arrayList.add(r0);
                linkedHashSet.add(strLIZIZ);
            }
        }
        if (arrayList.isEmpty()) {
            GetSettingsResultModel getSettingsResultModel = new GetSettingsResultModel();
            getSettingsResultModel.LIZ(GetSettingsResultModel.Code.InvalidParam);
            getSettingsResultModel.LIZIZ("empty key or unsupported key type in params");
            finishWithResult(getSettingsResultModel);
            return;
        }
        if (linkedHashSet.size() < arrayList.size()) {
            GetSettingsResultModel getSettingsResultModel2 = new GetSettingsResultModel();
            getSettingsResultModel2.LIZ(GetSettingsResultModel.Code.InvalidParam);
            getSettingsResultModel2.LIZIZ("duplicate keys in params");
            finishWithResult(getSettingsResultModel2);
            return;
        }
        try {
            String bizKey = context.getBizKey();
            Intrinsics.checkNotNullExpressionValue(bizKey, "context.bizKey");
            List settings = ((InterfaceC1422920n1T) Annie.LJIIIZ(InterfaceC1422920n1T.class, bizKey)).getSettings();
            GetSettingsResultModel getSettingsResultModel3 = new GetSettingsResultModel();
            getSettingsResultModel3.LIZ(GetSettingsResultModel.Code.Success);
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            Iterator it = settings.iterator();
            while (it.hasNext()) {
                ((C1422930n1U) it.next()).getClass();
                linkedHashMap.put(null, null);
            }
            getSettingsResultModel3.LIZJ(linkedHashMap);
            finishWithResult(getSettingsResultModel3);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.ann.br.met.get30", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            GetSettingsResultModel getSettingsResultModel4 = new GetSettingsResultModel();
            getSettingsResultModel4.LIZ(GetSettingsResultModel.Code.Failed);
            getSettingsResultModel4.LIZIZ("getSettings not implemented in host");
            finishWithResult(getSettingsResultModel4);
        }
    }
}
