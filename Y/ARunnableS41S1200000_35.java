package Y;

import X.C1787100wUr;
import X.C1787110wUs;
import X.C1787160wUx;
import X.C1789370wYW;
import X.C1809790x5S;
import X.C481630Inu;
import X.InterfaceC1787090wUq;
import X.InterfaceC1787130wUu;
import com.bytedance.minigame.merge.cpapi.impl.handler.permission.AuthorizeApiHandler;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.minigame.merge.views.AppbrandLiveWindow;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public class ARunnableS41S1200000_35 implements Runnable {
    public final int $t;
    public Object l1;
    public Object l2;
    public String s0;

    public static final void run$2(ARunnableS41S1200000_35 aRunnableS41S1200000_35) {
        ((AuthorizeApiHandler.AnonymousClass3) aRunnableS41S1200000_35.l1).lambda$onDialogMobEvent$0(aRunnableS41S1200000_35.s0, (JSONObject) aRunnableS41S1200000_35.l2);
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$t) {
            case 0:
                run$0(this);
                break;
            case 1:
                run$1(this);
                break;
            case 2:
                run$2(this);
                break;
            case 3:
                run$3(this);
                break;
            case 4:
                run$4(this);
                break;
            case 5:
                run$5(this);
                break;
        }
    }

    public String toString() {
        return this.$t + "_" + super.toString();
    }

    public static final void run$0(ARunnableS41S1200000_35 aRunnableS41S1200000_35) {
        C1789370wYW c1789370wYW = (C1789370wYW) aRunnableS41S1200000_35.l1;
        c1789370wYW.b.LIZ(aRunnableS41S1200000_35.s0, (List) aRunnableS41S1200000_35.l2);
    }

    public static final void run$1(ARunnableS41S1200000_35 aRunnableS41S1200000_35) {
        C1789370wYW c1789370wYW = (C1789370wYW) aRunnableS41S1200000_35.l1;
        c1789370wYW.b.LIZ(aRunnableS41S1200000_35.s0, (List) aRunnableS41S1200000_35.l2);
    }

    public static final void run$4(ARunnableS41S1200000_35 aRunnableS41S1200000_35) {
        C1787110wUs c1787110wUs = (C1787110wUs) aRunnableS41S1200000_35.l1;
        String url = aRunnableS41S1200000_35.s0;
        C1787160wUx this$0 = (C1787160wUx) aRunnableS41S1200000_35.l2;
        Intrinsics.checkNotNullParameter(url, "$url");
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        String str = c1787110wUs.LIZ;
        if (str != null) {
            InterfaceC1787130wUu interfaceC1787130wUu = this$0.LJI;
            if (interfaceC1787130wUu != null) {
                interfaceC1787130wUu.onSuccess(url, str);
                return;
            }
            return;
        }
        InterfaceC1787130wUu interfaceC1787130wUu2 = this$0.LJI;
        if (interfaceC1787130wUu2 == null) {
            return;
        }
        interfaceC1787130wUu2.onError(url, c1787110wUs.LIZIZ);
    }

    public static final void run$3(ARunnableS41S1200000_35 aRunnableS41S1200000_35) {
        String str;
        int i;
        C1809790x5S c1809790x5S = (C1809790x5S) aRunnableS41S1200000_35.l1;
        String str2 = aRunnableS41S1200000_35.s0;
        JSONObject jSONObject = (JSONObject) aRunnableS41S1200000_35.l2;
        AppbrandLiveWindow appbrandLiveWindow = c1809790x5S.LIZ;
        QmiHandler.removeCallbacks2(appbrandLiveWindow.LJIL, appbrandLiveWindow.LJJIJ);
        str2.getClass();
        boolean z = false;
        if (!str2.equals("participate_success")) {
            if (str2.equals("finished")) {
                if (jSONObject != null && jSONObject.optBoolean("is_participated")) {
                    str = "福袋已开奖待查看";
                    i = 3;
                } else {
                    str = "本轮福袋已结束";
                    i = 5;
                }
                appbrandLiveWindow.LJIIIIZZ(i, str, false);
                return;
            }
            return;
        }
        appbrandLiveWindow.LJII(2, "任务已完成待开奖", false);
        appbrandLiveWindow.LJFF(new C481630Inu(appbrandLiveWindow, z));
    }

    public static final void run$5(ARunnableS41S1200000_35 aRunnableS41S1200000_35) {
        C1787100wUr this$0 = (C1787100wUr) aRunnableS41S1200000_35.l1;
        String url = aRunnableS41S1200000_35.s0;
        InterfaceC1787090wUq callback = (InterfaceC1787090wUq) aRunnableS41S1200000_35.l2;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(url, "$url");
        Intrinsics.checkNotNullParameter(callback, "$callback");
        List list = (List) ((LinkedHashMap) this$0.c).get(url);
        if (list == null) {
            ArrayList arrayList = new ArrayList();
            this$0.c.put(url, arrayList);
            arrayList.add(callback);
            C1787160wUx c1787160wUx = this$0.a;
            c1787160wUx.getClass();
            C1787110wUs c1787110wUs = (C1787110wUs) ((LinkedHashMap) c1787160wUx.LJ).get(url);
            if (c1787110wUs != null) {
                if (c1787110wUs.LIZ != null || c1787110wUs.LIZIZ != 0) {
                    c1787160wUx.LJFF.post(new ARunnableS41S1200000_35(c1787110wUs, url, c1787160wUx, 4));
                    return;
                }
                return;
            }
            c1787160wUx.LIZLLL.add(url);
            c1787160wUx.LIZIZ();
            return;
        }
        list.add(callback);
    }

    public ARunnableS41S1200000_35(Object obj, String str, Object obj2, int i) {
        this.$t = i;
        this.l1 = obj;
        this.s0 = str;
        this.l2 = obj2;
    }
}
