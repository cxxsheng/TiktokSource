package Y;

import X.C2201181Ayf;
import X.C2201191Ayg;
import X.InterfaceC2201171Aye;
import android.content.res.Resources;
import android.view.View;
import androidx.viewpager.widget.ViewPager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes42.dex */
public class ACListenerS18S0101000_46 implements View.OnClickListener {
    public final int $t;
    public int i1;
    public Object l0;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws Resources.NotFoundException {
        switch (this.$t) {
            case 0:
                onClick$0(this, view);
                break;
            case 1:
                onClick$1(this, view);
                break;
            case 2:
                onClick$2(this, view);
                break;
        }
    }

    public static final void onClick$1(ACListenerS18S0101000_46 aCListenerS18S0101000_46, View view) throws Resources.NotFoundException {
        ((ViewPager) aCListenerS18S0101000_46.l0).setCurrentItem(aCListenerS18S0101000_46.i1);
    }

    public static final void onClick$0(ACListenerS18S0101000_46 aCListenerS18S0101000_46, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$0(aCListenerS18S0101000_46, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS18S0101000_46.class.getName());
            LIZ$0(aCListenerS18S0101000_46, view);
        }
    }

    public static final void onClick$2(ACListenerS18S0101000_46 aCListenerS18S0101000_46, View view) {
        boolean z;
        C2201191Ayg c2201191Ayg = (C2201191Ayg) aCListenerS18S0101000_46.l0;
        int i = aCListenerS18S0101000_46.i1;
        C2201181Ayf c2201181Ayf = c2201191Ayg.c;
        c2201181Ayf.y = i;
        c2201181Ayf.notifyDataSetChanged();
        InterfaceC2201171Aye interfaceC2201171Aye = c2201191Ayg.c.z;
        if (interfaceC2201171Aye != null) {
            interfaceC2201171Aye.onItemClicker(i);
        }
        C2201181Ayf c2201181Ayf2 = c2201191Ayg.c;
        if (c2201181Ayf2.x) {
            Boolean bool = (Boolean) ((HashMap) c2201181Ayf2.A).get(Integer.valueOf(i));
            Map<Integer, Boolean> map = c2201191Ayg.c.A;
            Integer numValueOf = Integer.valueOf(i);
            if (bool != null && bool.booleanValue()) {
                z = false;
            } else {
                z = true;
            }
            ((HashMap) map).put(numValueOf, Boolean.valueOf(z));
            C2201181Ayf c2201181Ayf3 = c2201191Ayg.c;
            if (bool != null) {
                c2201181Ayf3.getClass();
                if (bool.booleanValue()) {
                    return;
                }
            }
            for (Map.Entry entry : ((HashMap) c2201181Ayf3.A).entrySet()) {
                if (((Integer) entry.getKey()).intValue() != i) {
                    entry.setValue(Boolean.FALSE);
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0045  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ$0(Y.ACListenerS18S0101000_46 r9, android.view.View r10) {
        /*
            Method dump skipped, instructions count: 322
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACListenerS18S0101000_46.LIZ$0(Y.ACListenerS18S0101000_46, android.view.View):void");
    }

    public ACListenerS18S0101000_46(Object obj, int i, int i2) {
        this.$t = i2;
        this.l0 = obj;
        this.i1 = i;
    }
}
