package X;

import android.content.Context;
import android.os.Bundle;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.vscore_api.paidlive.IPaidOuterService;
import com.bytedance.android.livesdkapi.paid.PaidPrivilegeItem;
import com.bytedance.android.livesdkapi.paid.SimpleVideoItem;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonObject;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06mi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1751306mi extends AbstractC1760006o7<C1751406mj, Object> {
    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(Object obj, CallContext context) {
        String strLIZIZ;
        String strLIZ;
        int iIntValue;
        boolean zBooleanValue;
        boolean zBooleanValue2;
        List<String> listLIZJ;
        C1751406mj params = (C1751406mj) obj;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        PaidPrivilegeItem paidPrivilegeItem = new PaidPrivilegeItem();
        paidPrivilegeItem.setType(params.LJFF());
        C1751506mk c1751506mkLJ = params.LJ();
        String str = "";
        if (c1751506mkLJ == null || (strLIZIZ = c1751506mkLJ.LIZIZ()) == null) {
            strLIZIZ = "";
        }
        paidPrivilegeItem.setTitle(strLIZIZ);
        C1751506mk c1751506mkLJ2 = params.LJ();
        if (c1751506mkLJ2 == null || (strLIZ = c1751506mkLJ2.LIZ()) == null) {
            strLIZ = "";
        }
        paidPrivilegeItem.setDescription(strLIZ);
        String strLIZ2 = params.LIZ();
        if (strLIZ2 != null) {
            str = strLIZ2;
        }
        paidPrivilegeItem.setHybridSchema(str);
        Integer numLJI = params.LJI();
        if (numLJI != null) {
            iIntValue = numLJI.intValue();
        } else {
            iIntValue = 0;
        }
        paidPrivilegeItem.setClickVideoIndex(iIntValue);
        paidPrivilegeItem.setVideoList(new ArrayList());
        Boolean boolLIZJ = params.LIZJ();
        if (boolLIZJ != null) {
            zBooleanValue = boolLIZJ.booleanValue();
        } else {
            zBooleanValue = false;
        }
        paidPrivilegeItem.setNeedBanRecord4Paid(zBooleanValue);
        Boolean boolLIZLLL = params.LIZLLL();
        if (boolLIZLLL != null) {
            zBooleanValue2 = boolLIZLLL.booleanValue();
        } else {
            zBooleanValue2 = false;
        }
        paidPrivilegeItem.setNeedHistoryStart(zBooleanValue2);
        JsonObject jsonObjectLIZIZ = params.LIZIZ();
        if (jsonObjectLIZIZ != null) {
            try {
                paidPrivilegeItem.setExtraLogMap((Map) GsonHelper.get().fromJson(jsonObjectLIZIZ.toString(), (Type) Map.class));
                ALogger.i("OpenPaidRightsFullViewMethod", String.valueOf(paidPrivilegeItem.getExtraLogMap()));
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.l.bro1.j.new.ope116", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        C1751506mk c1751506mkLJ3 = params.LJ();
        if (c1751506mkLJ3 != null && (listLIZJ = c1751506mkLJ3.LIZJ()) != null) {
            int size = listLIZJ.size();
            for (int i = 0; i < size; i++) {
                List<SimpleVideoItem> videoList = paidPrivilegeItem.getVideoList();
                if (videoList != null) {
                    SimpleVideoItem simpleVideoItem = new SimpleVideoItem();
                    simpleVideoItem.setVideoModelStr(listLIZJ.get(i));
                    videoList.add(simpleVideoItem);
                }
            }
        }
        Bundle bundle = new Bundle();
        bundle.putSerializable("paid_privilege_item", paidPrivilegeItem);
        IPaidOuterService iPaidOuterService = (IPaidOuterService) ServiceManager.getService(IPaidOuterService.class);
        if (iPaidOuterService != null) {
            Context context2 = context.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            iPaidOuterService.startPaidPrivilegeFullPage(context2, bundle);
        }
        finishWithResult(null);
    }
}
