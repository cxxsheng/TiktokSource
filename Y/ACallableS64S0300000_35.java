package Y;

import X.C1575210qz6;
import X.C1786450wTo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.ies.android.loki_lynx.LokiLynxView;
import com.bytedance.ies.android.loki_lynx.anniex.LokiAnnieXLynxView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.freeflowcard.data.entity.AutoPlaySetting;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.Unit;

/* loaded from: classes30.dex */
public class ACallableS64S0300000_35 implements Callable {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.$t) {
            case 0:
                return call$0(this);
            case 1:
                return call$1(this);
            case 2:
                return call$2(this);
            default:
                return null;
        }
    }

    public static final Object call$0(ACallableS64S0300000_35 aCallableS64S0300000_35) {
        ((LokiAnnieXLynxView) aCallableS64S0300000_35.l2).LIZJ((byte[]) aCallableS64S0300000_35.l0, ((C1575210qz6) aCallableS64S0300000_35.l1).LIZJ);
        return Unit.INSTANCE;
    }

    public static final Object call$1(ACallableS64S0300000_35 aCallableS64S0300000_35) {
        ((LokiLynxView) aCallableS64S0300000_35.l2).LIZJ((byte[]) aCallableS64S0300000_35.l0, ((C1575210qz6) aCallableS64S0300000_35.l1).LIZJ);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Type inference failed for: r11v0 */
    /* JADX WARN: Type inference failed for: r11v1 */
    /* JADX WARN: Type inference failed for: r11v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r11v3 */
    public static final Object call$2(ACallableS64S0300000_35 aCallableS64S0300000_35) {
        C1786450wTo c1786450wTo = (C1786450wTo) aCallableS64S0300000_35.l0;
        User user = (User) aCallableS64S0300000_35.l1;
        User user2 = (User) aCallableS64S0300000_35.l2;
        c1786450wTo.getClass();
        boolean zIsFlowcardMember = user.isFlowcardMember();
        if (user2 != null && zIsFlowcardMember != user2.isFlowcardMember()) {
            AutoPlaySetting autoPlaySetting = c1786450wTo.LIZIZ;
            ?? r11 = 0;
            r11 = 0;
            if (autoPlaySetting == null) {
                try {
                    List<AutoPlaySetting> listLIZJ = c1786450wTo.LIZ.LIZLLL().LIZJ();
                    if (CollectionUtils.isEmpty(listLIZJ)) {
                        autoPlaySetting = new AutoPlaySetting(c1786450wTo.LJFF(), 0, 0L, 0, false, 0L);
                        c1786450wTo.LJI(autoPlaySetting);
                    } else {
                        autoPlaySetting = listLIZJ.get(0);
                        c1786450wTo.LIZIZ = autoPlaySetting;
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fre1.fre2", "gautplset", "java/lang/Exception", ProfileManager.VERSION);
                    r11 = 0;
                    autoPlaySetting = new AutoPlaySetting(false, 0, 0L, 0, false, 0L);
                }
            }
            if (autoPlaySetting.isOpen && autoPlaySetting.resetTime < System.currentTimeMillis() && !c1786450wTo.LJFF()) {
                autoPlaySetting.resetTime = 0L;
                autoPlaySetting.isOpen = r11;
                autoPlaySetting.changeType = r11;
                autoPlaySetting.monthlyState = r11;
                c1786450wTo.LJI(autoPlaySetting);
            }
            if (autoPlaySetting.isDayOpen && autoPlaySetting.dayOpenResetTime < System.currentTimeMillis()) {
                autoPlaySetting.isDayOpen = r11;
                autoPlaySetting.dayOpenResetTime = 0L;
                c1786450wTo.LJI(autoPlaySetting);
            }
            if (!autoPlaySetting.isOpen && autoPlaySetting.changeType == 1 && autoPlaySetting.resetTime < System.currentTimeMillis()) {
                autoPlaySetting.resetTime = 0L;
                autoPlaySetting.changeType = r11;
                c1786450wTo.LJI(autoPlaySetting);
            }
            autoPlaySetting.isOpen = zIsFlowcardMember;
            autoPlaySetting.changeType = r11;
            c1786450wTo.LJI(autoPlaySetting);
            return null;
        }
        return null;
    }

    public ACallableS64S0300000_35(Object obj, Object obj2, Object obj3, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
        this.l2 = obj3;
    }
}
