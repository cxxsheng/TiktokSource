package X;

import android.util.TypedValue;
import com.GlobalProxyLancet;
import com.bytedance.android.ug.UGFileUtilsKt;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.pendant.config.PendantType;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.Pair;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0fL6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1127570fL6 extends AbstractC1127630fLC {
    public static final C1127570fL6 LIZLLL = new C1127570fL6();
    public static final Set<C1127460fKv> LJ;
    public static final C1130450fPk LJFF;

    @Override // X.InterfaceC1129060fNV
    public final void getExtra() {
    }

    @Override // X.InterfaceC1129060fNV
    public final String getName() {
        return "playlet_video";
    }

    @Override // X.InterfaceC1129060fNV
    public final int getPriority() {
        return 1000;
    }

    @Override // X.InterfaceC1129060fNV
    public final void getType() {
    }

    @Override // X.InterfaceC1129060fNV
    public final Boolean LJ() {
        return Boolean.FALSE;
    }

    @Override // X.AbstractC1127610fLA, X.InterfaceC1129060fNV
    public final Set<C1127460fKv> LJFF() {
        return LJ;
    }

    @Override // X.InterfaceC1129060fNV
    public final C1130450fPk LJIIIIZZ() {
        return LJFF;
    }

    @Override // X.AbstractC1127630fLC, X.InterfaceC1128430fMU
    public final PendantType getPendantType() {
        return PendantType.PLAYLET_VIDEO_PLAY;
    }

    @Override // X.InterfaceC1129060fNV
    public final Pair<Float, Float> LJII() {
        return new Pair<>(Float.valueOf(0.0f), Float.valueOf(UIUtils.dip2Px(UGFileUtilsKt.getContext(), 128.0f)));
    }

    @Override // X.InterfaceC1129060fNV
    public final Set<String> LJIIIZ() {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        linkedHashSet.add("SceneEvent");
        linkedHashSet.add("TeenagerMode");
        linkedHashSet.add("SkylightEvent");
        linkedHashSet.add("VideoInfoEvent");
        linkedHashSet.add("PinchMode");
        return linkedHashSet;
    }

    static {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        linkedHashSet.add(new C1127460fKv("playlet", (String) null, (String) null, 14));
        linkedHashSet.add(new C1127460fKv("playlet_center", (String) null, (String) null, 14));
        linkedHashSet.add(new C1127460fKv("homepage", "playlet", (String) null, 12));
        LJ = linkedHashSet;
        AppContextManager appContextManager = AppContextManager.INSTANCE;
        float f = 64;
        LJFF = new C1130450fPk(0.0f, 0.0f, 0.0f, 0.0f, true, true, UIUtils.getStatusBarHeight(appContextManager.getApplicationContext()) + MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), C303490BoG.LIZ(appContextManager.getApplicationContext()) - MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 150, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), UIUtils.getStatusBarHeight(appContextManager.getApplicationContext()) + MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), C303490BoG.LIZ(appContextManager.getApplicationContext()) - MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 470, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 2, 200L, true, false, 0, -1283706625);
    }
}
