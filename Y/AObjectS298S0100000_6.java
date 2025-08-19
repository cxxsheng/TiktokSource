package Y;

import X.C0BSU;
import X.C0C3E;
import X.C1450390njm;
import X.C275340Ajx;
import X.C275350Ajy;
import X.C279570Aqm;
import X.C292570BSa;
import X.C295190Bas;
import X.C297010Bdo;
import X.InterfaceC295540BbR;
import X.InterfaceC311570C3c;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.view.View;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.multilink.impl.InteractService;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes52.dex */
public class AObjectS298S0100000_6 implements Function1 {
    public final int $t;
    public Object l0;

    public static final Object invoke$2(AObjectS298S0100000_6 aObjectS298S0100000_6, Object obj) {
        return InteractService.lambda$guestDisconnect$1((InterfaceC311570C3c) aObjectS298S0100000_6.l0, (Boolean) obj);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            case 4:
                return invoke$4(this, obj);
            case 5:
                return invoke$5(this, obj);
            case 6:
                return invoke$6(this, obj);
            default:
                return null;
        }
    }

    public AObjectS298S0100000_6(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final Object invoke$0(AObjectS298S0100000_6 aObjectS298S0100000_6, Object obj) {
        DataCenter dataCenter;
        C1450390njm c1450390njm = (C1450390njm) aObjectS298S0100000_6.l0;
        c1450390njm.getClass();
        if (((Boolean) obj).booleanValue() && (dataCenter = c1450390njm.dataCenter) != null) {
            dataCenter.lambda$put$1("key_live_broadcast_hot_restart_state", 2);
            return null;
        }
        return null;
    }

    public static final Object invoke$3(AObjectS298S0100000_6 aObjectS298S0100000_6, Object obj) {
        View view = (View) obj;
        FrameLayout frameLayout = ((C275350Ajy) aObjectS298S0100000_6.l0).f1359t.y2;
        if (frameLayout != null && view != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(frameLayout, view);
            return null;
        }
        return null;
    }

    public static final Object invoke$4(AObjectS298S0100000_6 aObjectS298S0100000_6, Object obj) {
        ((View) aObjectS298S0100000_6.l0).setBackground(new BitmapDrawable((Bitmap) obj));
        return Unit.INSTANCE;
    }

    public static final Object invoke$5(AObjectS298S0100000_6 aObjectS298S0100000_6, Object obj) {
        return Boolean.valueOf(((C279570Aqm) aObjectS298S0100000_6.l0).LJJJJ(((Integer) obj).intValue()));
    }

    public static final Object invoke$6(AObjectS298S0100000_6 aObjectS298S0100000_6, Object obj) {
        View view = (View) obj;
        FrameLayout frameLayout = ((C275340Ajx) aObjectS298S0100000_6.l0).a.LJIIIZ;
        if (frameLayout != null && view != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(frameLayout, view);
            return null;
        }
        return null;
    }

    public static final Object invoke$1(AObjectS298S0100000_6 aObjectS298S0100000_6, Object obj) {
        boolean z;
        C0BSU c0bsu = (C0BSU) aObjectS298S0100000_6.l0;
        boolean zIsChecked = c0bsu.j.isChecked();
        if (C292570BSa.LIZ() != null && C292570BSa.LIZ().LJLJJLL(2)) {
            z = true;
        } else {
            z = false;
        }
        if (zIsChecked) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("try close interact, function is ");
            sb.append(z);
            ALogger.w("ttlive_link", StringBuilderCache.release(sb));
            if (z) {
                InterfaceC295540BbR.S3.getClass();
                InterfaceC295540BbR interfaceC295540BbRLIZ = C297010Bdo.LIZ();
                if (interfaceC295540BbRLIZ != null) {
                    interfaceC295540BbRLIZ.finishInteract("stop_normally");
                }
                C295190Bas.LJI(false);
            } else {
                c0bsu.j.setChecked(false);
                c0bsu.g.setVisibility(4);
            }
        } else {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("try open interact, function is ");
            sb2.append(z);
            ALogger.w("ttlive_link", StringBuilderCache.release(sb2));
            if (z) {
                c0bsu.j.setChecked(true);
                c0bsu.g.setVisibility(0);
            } else {
                C0C3E c0c3eLIZ = C292570BSa.LIZ();
                if (c0c3eLIZ != null) {
                    c0c3eLIZ.eh("setting");
                }
                C295190Bas.LJI(true);
            }
        }
        return Unit.INSTANCE;
    }
}
