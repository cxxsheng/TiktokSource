package X;

import com.GlobalProxyLancet;
import com.bytedance.android.bcm.api.model.BcmRawChain;
import com.bytedance.android.btm.api.util.BtmExtKt;
import com.bytedance.android.btm.impl.setting.BtmSetting;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0OEY, reason: invalid class name */
/* loaded from: classes7.dex */
public class C0OEY {
    public final Map<String, C593202Cx> LIZ = new LinkedHashMap();

    public final void LIZIZ(String str) {
        if (str.length() == 0) {
            return;
        }
        try {
            List<C593202Cx> list = (List) new Gson().fromJson(str, new TypeToken<ArrayList<C593202Cx>>() { // from class: X.0NGN
            }.getType());
            if (list != null) {
                for (C593202Cx c593202Cx : list) {
                    this.LIZ.put(c593202Cx.LIZ(), c593202Cx);
                    Intrinsics.areEqual(c593202Cx.LIZ(), "start");
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.eco.bc.tr.im.mo.TrackGraph", "mer", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public final BcmRawChain LIZ(BcmRawChain bcmRawChain, Function1<? super BcmRawChain.Item, Unit> function1) {
        String pageId;
        String pageId2;
        int size = bcmRawChain.getList().size();
        if (size < 1) {
            return null;
        }
        BcmRawChain bcmRawChain2 = new BcmRawChain();
        int i = 0;
        if (BtmSetting.LIZLLL.LIZIZ().LIZJ().LJJIIZ() == 1) {
            pageId = BtmExtKt.getBtmABC0D0(bcmRawChain.getList().get(0).getBtm());
        } else {
            pageId = bcmRawChain.getList().get(0).getPageId();
        }
        Iterator it = ((LinkedHashMap) this.LIZ).entrySet().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Map.Entry entry = (Map.Entry) it.next();
            if (((C593202Cx) entry.getValue()).LIZJ(pageId)) {
                C593202Cx c593202Cx = (C593202Cx) entry.getValue();
                if (c593202Cx != null) {
                    bcmRawChain2.getList().add(bcmRawChain.getList().get(0));
                    if (c593202Cx.LIZLLL()) {
                        if (1 < size && function1 != null) {
                            function1.invoke(bcmRawChain.getList().get(1));
                        }
                        return bcmRawChain2;
                    }
                    do {
                        i++;
                        if (i < size) {
                            if (BtmSetting.LIZLLL.LIZIZ().LIZJ().LJJIIZ() == 1) {
                                pageId2 = BtmExtKt.getBtmABC0D0(bcmRawChain.getList().get(i).getBtm());
                            } else {
                                pageId2 = bcmRawChain.getList().get(i).getPageId();
                            }
                            Iterator<T> it2 = c593202Cx.LIZIZ().iterator();
                            while (it2.hasNext()) {
                                c593202Cx = (C593202Cx) ((LinkedHashMap) this.LIZ).get(it2.next());
                                if (c593202Cx != null && c593202Cx.LIZJ(pageId2)) {
                                    bcmRawChain2.getList().add(bcmRawChain.getList().get(i));
                                }
                            }
                        }
                    } while (!c593202Cx.LIZLLL());
                    int i2 = i + 1;
                    if (i2 < size && function1 != null) {
                        function1.invoke(bcmRawChain.getList().get(i2));
                    }
                    return bcmRawChain2;
                }
            }
        }
        return null;
    }
}
