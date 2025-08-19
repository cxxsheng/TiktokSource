package Y;

import X.C1G9W;
import X.C1G9X;
import X.InterfaceC1629370sOS;
import X.ViewOnTouchListenerC2318951Fj8;
import android.view.MotionEvent;
import com.ss.android.ugc.aweme.main.screenburn.v3.ScreenInBurnV3Manager;
import com.ss.android.ugc.aweme.service.ScreenInBurnManageService;
import com.ss.android.ugc.aweme.shortvideo.scan.base.BasePreloadAction;
import com.ss.android.ugc.aweme.specact.pendant.manager.multi_resource.TimeLimitedCountDown;
import com.ss.android.ugc.campaign.log.CampaignLogger;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Action;
import java.util.LinkedHashMap;
import java.util.Map;

/* loaded from: classes47.dex */
public class AActionS608S0100000_50 implements Action {
    public final int $t;
    public Object l0;

    @Override // io.reactivex.functions.Action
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

    public static final void run$1(AActionS608S0100000_50 aActionS608S0100000_50) {
        ((ViewOnTouchListenerC2318951Fj8) aActionS608S0100000_50.l0).g = false;
    }

    public static final void run$2(AActionS608S0100000_50 aActionS608S0100000_50) {
        ((MotionEvent) aActionS608S0100000_50.l0).recycle();
    }

    public static final void run$4(AActionS608S0100000_50 aActionS608S0100000_50) {
        Disposable disposable = ((BasePreloadAction) aActionS608S0100000_50.l0).LIZIZ;
        if (disposable != null) {
            disposable.dispose();
        }
        BasePreloadAction basePreloadAction = (BasePreloadAction) aActionS608S0100000_50.l0;
        basePreloadAction.LIZIZ = null;
        basePreloadAction.getClass();
    }

    public static final void run$5(AActionS608S0100000_50 aActionS608S0100000_50) {
        CampaignLogger.INSTANCE.d("MultiState", "TimeLimitedCountDown-> onStart, count down finished!");
        ((TimeLimitedCountDown) aActionS608S0100000_50.l0).LIZ();
    }

    public static final void run$0(AActionS608S0100000_50 aActionS608S0100000_50) {
        C1G9W c1g9w = (C1G9W) aActionS608S0100000_50.l0;
        c1g9w.LIZLLL = false;
        c1g9w.LIZ.LIZIZ.invoke(c1g9w);
        C1G9X c1g9x = (C1G9X) c1g9w;
        InterfaceC1629370sOS interfaceC1629370sOS = c1g9x.LJ;
        if (interfaceC1629370sOS != null) {
            interfaceC1629370sOS.onComplete();
        }
        c1g9x.LJ = null;
        c1g9x.LJFF = null;
        c1g9w.LIZJ.LIZJ();
        c1g9w.LIZIZ = null;
    }

    public static final void run$3(AActionS608S0100000_50 aActionS608S0100000_50) {
        int iIntValue;
        Map<Integer, Integer> map = ScreenInBurnV3Manager.LJIIIZ;
        Integer numValueOf = Integer.valueOf(((ScreenInBurnManageService.ShiftLayoutType) aActionS608S0100000_50.l0).getValue());
        Integer num = (Integer) ((LinkedHashMap) map).get(Integer.valueOf(((ScreenInBurnManageService.ShiftLayoutType) aActionS608S0100000_50.l0).getValue()));
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        map.put(numValueOf, Integer.valueOf(iIntValue + 1));
        ScreenInBurnV3Manager.LIZIZ((ScreenInBurnManageService.ShiftLayoutType) aActionS608S0100000_50.l0);
    }

    public AActionS608S0100000_50(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }
}
