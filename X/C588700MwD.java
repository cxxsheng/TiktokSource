package X;

import com.bytedance.android.ec.hybrid.ECHybrid;
import com.bytedance.android.ec.hybrid.hostapi.IHybridHostService;
import com.bytedance.android.ec.hybrid.log.mall.ECMallLogUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0MwD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C588700MwD {
    public static void LIZ(List task) {
        C0N50 iHybridHostEventService;
        C0N2N c0n2n;
        C0N2V c0n2v;
        C0N2R c0n2r;
        C0N2P c0n2p;
        Intrinsics.checkNotNullParameter(task, "task");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        Iterator it = task.iterator();
        while (it.hasNext()) {
            C0N2I c0n2i = (C0N2I) it.next();
            if ((c0n2i instanceof C0N2N) && (c0n2n = (C0N2N) c0n2i) != null && (c0n2v = c0n2n.c) != null) {
                if ((c0n2v instanceof C0N2P) && (c0n2p = (C0N2P) c0n2v) != null) {
                    arrayList.add(Integer.valueOf(c0n2p.getType()));
                    arrayList2.add(c0n2p.b);
                }
                if ((c0n2v instanceof C0N2R) && (c0n2r = (C0N2R) c0n2v) != null) {
                    arrayList.add(Integer.valueOf(c0n2r.getType()));
                    arrayList2.add(c0n2r.b);
                }
            }
        }
        Lazy lazy = ECMallLogUtil.LIZ;
        C589400MxL c589400MxL = C589400MxL.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("商城弹窗和框架编辑面板冲突 移除弹窗task:: 弹窗schema信息: ");
        sb.append(arrayList2);
        ECMallLogUtil.LIZ(c589400MxL, StringBuilderCache.release(sb));
        String strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(arrayList, null, null, null, 0, null, null, 63, null);
        String strJoinToString$default2 = CollectionsKt___CollectionsKt.joinToString$default(arrayList2, null, null, null, 0, null, null, 63, null);
        try {
            IHybridHostService iHybridHostServiceObtainECHostService = ECHybrid.INSTANCE.obtainECHostService();
            if (iHybridHostServiceObtainECHostService != null && (iHybridHostEventService = iHybridHostServiceObtainECHostService.getIHybridHostEventService()) != null) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("type", strJoinToString$default);
                jSONObject.put("schema", strJoinToString$default2);
                iHybridHostEventService.logV3("iesec_mall_popup_avoid_switch_panel", jSONObject);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.sh.ma.ho.t.mal32", "popopavopane", "java/lang/Exception", ProfileManager.VERSION);
            EnsureManager.ensureNotReachHere(e.getMessage());
        }
    }
}
