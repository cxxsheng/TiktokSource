package Y;

import X.C08VT;
import X.C0OAA;
import X.C0OAE;
import android.text.TextUtils;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.shortvideo.dylite.record.stickerdock.DyliteDockBarBubbleHooker;
import com.ss.android.ugc.gamora.recorder.dockbar.v2.RecordDockBarSceneV2;
import java.util.Calendar;
import java.util.Date;
import kotlin.Pair;
import kotlin.jvm.internal.ALambdaS487S0200000_14;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public class AObjectS285S0100000_14 implements C08VT {
    public final int $t;
    public Object l0;

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        switch (this.$t) {
            case 0:
                onChanged$0(this, obj);
                break;
            case 1:
                onChanged$1(this, obj);
                break;
        }
    }

    public AObjectS285S0100000_14(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final void onChanged$1(AObjectS285S0100000_14 aObjectS285S0100000_14, Object obj) {
        Integer num = (Integer) obj;
        ViewGroup viewGroupLLJJJIL = ((RecordDockBarSceneV2) aObjectS285S0100000_14.l0).LLJJJIL();
        Intrinsics.checkNotNull(num);
        viewGroupLLJJJIL.setVisibility(num.intValue());
    }

    public static final void onChanged$0(AObjectS285S0100000_14 aObjectS285S0100000_14, Object obj) {
        Pair pair = (Pair) obj;
        if (TextUtils.isEmpty((CharSequence) pair.getFirst()) && TextUtils.isEmpty((CharSequence) pair.getSecond())) {
            C0OAE c0oae = (C0OAE) ((DyliteDockBarBubbleHooker) aObjectS285S0100000_14.l0).LIZIZ.getValue();
            C0OAA c0oaa = c0oae.LIZJ;
            if (c0oaa != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss(c0oaa);
                c0oae.LIZJ = null;
                return;
            }
            return;
        }
        C0OAE c0oae2 = (C0OAE) ((DyliteDockBarBubbleHooker) aObjectS285S0100000_14.l0).LIZIZ.getValue();
        ALambdaS487S0200000_14 aLambdaS487S0200000_14 = new ALambdaS487S0200000_14((DyliteDockBarBubbleHooker) aObjectS285S0100000_14.l0, (DyliteDockBarBubbleHooker) pair, (Pair<String, String>) 97);
        ALambdaS845S0100000_14 aLambdaS845S0100000_14 = new ALambdaS845S0100000_14((DyliteDockBarBubbleHooker) aObjectS285S0100000_14.l0, 970);
        c0oae2.getClass();
        long j = c0oae2.LIZIZ.getLong("effect_prop_show_everyday", 0L);
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(new Date(j));
        Calendar calendar2 = Calendar.getInstance();
        long jCurrentTimeMillis = System.currentTimeMillis();
        calendar2.setTime(new Date(jCurrentTimeMillis));
        if (calendar.get(1) == calendar2.get(1) && calendar.get(6) == calendar2.get(6)) {
            aLambdaS845S0100000_14.invoke();
        } else {
            aLambdaS487S0200000_14.invoke(c0oae2);
            c0oae2.LIZIZ.storeLong("effect_prop_show_everyday", jCurrentTimeMillis);
        }
    }
}
