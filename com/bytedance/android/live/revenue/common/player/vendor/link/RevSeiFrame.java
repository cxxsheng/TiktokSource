package com.bytedance.android.live.revenue.common.player.vendor.link;

import X.AbstractC284170AyC;
import X.C0ZN8;
import X.C0ZN9;
import X.C21042017Fv;
import X.C212670184j;
import X.C212671184k;
import X.C212672184l;
import X.C212673184m;
import X.C212674184n;
import X.C212675184o;
import X.C212676184p;
import X.C212677184q;
import X.C212678184r;
import X.C212679184s;
import X.C212680184t;
import X.C212681184u;
import X.C212682184v;
import X.C284150AyA;
import Y.AObjectS16S0000000_6;
import Y.AObjectS489S0100000_6;
import com.bytedance.android.live.revlink.link.core.UILayoutServerIndex;
import com.bytedance.android.livesdk.model.RevSeiRegion;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* loaded from: classes52.dex */
public final class RevSeiFrame {
    public static final Lazy<RevSeiFrame> LJJIIJ;
    public static final Map<Integer, RevSeiFrame> LJJIIJZLJL;
    public static final List<RevSeiFrame> LJJIIZ;
    public final String LIZ;
    public final Lazy LIZIZ;
    public final Lazy LIZJ;
    public final Lazy LIZLLL;
    public final Lazy LJ;
    public final Lazy LJFF;
    public final Lazy LJI;
    public final Lazy LJII;
    public final Lazy LJIIIIZZ;
    public final Lazy LJIIIZ;
    public final Lazy LJIIJ;
    public final Lazy LJIIJJI;
    public final Lazy LJIIL;
    public final Lazy LJIILIIL;
    public final Lazy LJIILJJIL;
    public final Lazy LJIILL;
    public final Lazy LJIILLIIL;
    public final Lazy LJIIZILJ;
    public final Lazy LJIJ;
    public final Lazy LJIJI;
    public final Lazy LJIJJ;
    public final Lazy LJIJJLI;
    public final Lazy LJIL;
    public final Lazy LJJ;
    public final Lazy LJJI;
    public final Lazy LJJIFFI;
    public final Lazy LJJII;
    public final Lazy LJJIII;

    public /* synthetic */ RevSeiFrame() {
        throw null;
    }

    public final C21042017Fv LIZ() {
        return (C21042017Fv) this.LJIIJ.getValue();
    }

    public final int LIZIZ() {
        return ((Number) this.LJJIII.getValue()).intValue();
    }

    public final JSONObject LIZJ() {
        return (JSONObject) this.LJIIIIZZ.getValue();
    }

    public final Long LIZLLL() {
        return (Long) this.LJIIIZ.getValue();
    }

    public final float LJ() {
        return ((Number) this.LJIIZILJ.getValue()).floatValue();
    }

    public final C0ZN8 LJFF() {
        return (C0ZN8) this.LJIILIIL.getValue();
    }

    public final boolean LJI() {
        return ((Boolean) this.LJJIFFI.getValue()).booleanValue();
    }

    public final int LJII() {
        return ((Number) this.LJJI.getValue()).intValue();
    }

    public final Integer LJIIJJI() {
        return (Integer) this.LJIIJJI.getValue();
    }

    public final Integer LJIIL() {
        return (Integer) this.LJ.getValue();
    }

    public final Boolean LJIILIIL() {
        return (Boolean) this.LIZLLL.getValue();
    }

    static {
        new C284150AyA();
        LJJIIJ = LazyKt__LazyJVMKt.lazy(new AObjectS16S0000000_6(5));
        LJJIIJZLJL = new LinkedHashMap();
        LJJIIZ = new ArrayList();
    }

    public final AbstractC284170AyC LJIIIZ() {
        int size;
        int gameType;
        List<RevSeiRegion> listLIZLLL;
        C21042017Fv c21042017FvLIZ = LIZ();
        boolean z = false;
        if (c21042017FvLIZ != null && (listLIZLLL = c21042017FvLIZ.LIZLLL()) != null) {
            size = listLIZLLL.size();
        } else {
            size = 0;
        }
        C21042017Fv c21042017FvLIZ2 = LIZ();
        if (c21042017FvLIZ2 != null) {
            gameType = c21042017FvLIZ2.getGameType();
        } else {
            gameType = 0;
        }
        if (((Number) this.LJIJI.getValue()).intValue() != 0) {
            z = true;
        }
        if (gameType != 0) {
            if (z) {
                return C212681184u.LJ;
            }
            return C212680184t.LJ;
        }
        if (size > 1) {
            return C212677184q.LJ;
        }
        return C212676184p.LJ;
    }

    public final C0ZN8 LJIILL() {
        JSONObject jSONObjectLIZJ;
        JSONObject jSONObject;
        Object obj = null;
        try {
            if (StringsKt__StringsKt.contains$default((CharSequence) this.LIZ, (CharSequence) "linkmic_crop", false, 2, (Object) null) && (jSONObjectLIZJ = LIZJ()) != null && jSONObjectLIZJ.has("linkmic_crop")) {
                JSONObject jSONObjectLIZJ2 = LIZJ();
                if (jSONObjectLIZJ2 != null) {
                    jSONObject = JSONObjectProtectorUtils.getJSONObject(jSONObjectLIZJ2, "linkmic_crop");
                } else {
                    jSONObject = null;
                }
                C0ZN8 c0zn8LIZ = C0ZN9.LIZ(jSONObject);
                if (c0zn8LIZ != null) {
                    if (c0zn8LIZ.LJI()) {
                        return c0zn8LIZ;
                    }
                }
            }
            return null;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.l.rev1.com.pl.ven.lin.rev2", "pamobcroseid", "java/lang/Throwable", ProfileManager.VERSION);
            Object objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
            if (!Result.m1872isFailureimpl(objCreateFailure)) {
                obj = objCreateFailure;
            }
            return (C0ZN8) obj;
        }
    }

    public final C0ZN8 LJIILLIIL() {
        JSONObject jSONObject;
        JSONObject jSONObject2;
        Object obj = null;
        try {
            if (StringsKt__StringsKt.contains$default((CharSequence) this.LIZ, (CharSequence) "live_crop", false, 2, (Object) null) && (jSONObject = (JSONObject) this.LIZJ.getValue()) != null && jSONObject.has("live_crop")) {
                JSONObject jSONObject3 = (JSONObject) this.LIZJ.getValue();
                if (jSONObject3 != null) {
                    jSONObject2 = JSONObjectProtectorUtils.getJSONObject(jSONObject3, "live_crop");
                } else {
                    jSONObject2 = null;
                }
                C0ZN8 c0zn8LIZ = C0ZN9.LIZ(jSONObject2);
                if (c0zn8LIZ != null) {
                    if (c0zn8LIZ.LJI()) {
                        return c0zn8LIZ;
                    }
                }
            }
            return null;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.l.rev1.com.pl.ven.lin.rev2", "papccroseid", "java/lang/Throwable", ProfileManager.VERSION);
            Object objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
            if (!Result.m1872isFailureimpl(objCreateFailure)) {
                obj = objCreateFailure;
            }
            return (C0ZN8) obj;
        }
    }

    public final AbstractC284170AyC LJIIJ(int i) {
        long jLongValue;
        Long lLJIILJJIL = LJIILJJIL(i, this.LIZ);
        if (lLJIILJJIL != null) {
            jLongValue = lLJIILJJIL.longValue();
        } else {
            jLongValue = 0;
        }
        final int i2 = (int) jLongValue;
        C212675184o c212675184o = C212675184o.LJ;
        if (i2 != c212675184o.LIZJ) {
            C212671184k c212671184k = C212671184k.LJ;
            if (i2 != c212671184k.LIZJ) {
                C212673184m c212673184m = C212673184m.LJ;
                if (i2 != c212673184m.LIZJ) {
                    C212670184j c212670184j = C212670184j.LJ;
                    if (i2 != c212670184j.LIZJ) {
                        C212674184n c212674184n = C212674184n.LJ;
                        if (i2 != c212674184n.LIZJ) {
                            C212676184p c212676184p = C212676184p.LJ;
                            if (i2 != c212676184p.LIZJ) {
                                C212677184q c212677184q = C212677184q.LJ;
                                if (i2 != c212677184q.LIZJ) {
                                    C212680184t c212680184t = C212680184t.LJ;
                                    if (i2 != c212680184t.LIZJ) {
                                        C212681184u c212681184u = C212681184u.LJ;
                                        if (i2 != c212681184u.LIZJ) {
                                            C212679184s c212679184s = C212679184s.LJ;
                                            if (i2 != c212679184s.LIZJ) {
                                                C212672184l c212672184l = C212672184l.LJ;
                                                if (i2 != c212672184l.LIZJ) {
                                                    return new AbstractC284170AyC(i2) { // from class: X.0AyD
                                                        {
                                                            super("common", UILayoutServerIndex.Normal.ordinal(), i2, i2);
                                                        }
                                                    };
                                                }
                                                return c212672184l;
                                            }
                                            return c212679184s;
                                        }
                                        return c212681184u;
                                    }
                                    return c212680184t;
                                }
                                return c212677184q;
                            }
                            return c212676184p;
                        }
                        return c212674184n;
                    }
                    return c212670184j;
                }
                return c212673184m;
            }
            return c212671184k;
        }
        return c212675184o;
    }

    public RevSeiFrame(String str) {
        this.LIZ = str;
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(new AObjectS489S0100000_6(this, 0));
        this.LIZJ = LazyKt__LazyJVMKt.lazy(new RevSeiFrame$seiJsonObject$2(this));
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(new RevSeiFrame$isGameLink$2(this));
        this.LJ = LazyKt__LazyJVMKt.lazy(new RevSeiFrame$version$2(this));
        this.LJFF = LazyKt__LazyJVMKt.lazy(new RevSeiFrame$channelID$2(this));
        this.LJI = LazyKt__LazyJVMKt.lazy(new RevSeiFrame$appDataStr$2(this));
        this.LJII = LazyKt__LazyJVMKt.lazy(new RevSeiFrame$trimmedAppDataString$2(this));
        this.LJIIIIZZ = LazyKt__LazyJVMKt.lazy(new RevSeiFrame$appDataJSONObject$2(this));
        this.LJIIIZ = LazyKt__LazyJVMKt.lazy(new RevSeiFrame$appDataTs$2(this));
        this.LJIIJ = LazyKt__LazyJVMKt.lazy(new AObjectS489S0100000_6(this, 1));
        this.LJIIJJI = LazyKt__LazyJVMKt.lazy(new RevSeiFrame$uiLayoutServerIndex$2(this));
        this.LJIIL = LazyKt__LazyJVMKt.lazy(new RevSeiFrame$isHorizontal$2(this));
        this.LJIILIIL = LazyKt__LazyJVMKt.lazy(new RevSeiFrame$cropSeiData$2(this));
        this.LJIILJJIL = LazyKt__LazyJVMKt.lazy(new RevSeiFrame$isLiveCrop$2(this));
        this.LJIILL = LazyKt__LazyJVMKt.lazy(new RevSeiFrame$isLinkCrop$2(this));
        this.LJIILLIIL = LazyKt__LazyJVMKt.lazy(new RevSeiFrame$canvasSize$2(this));
        this.LJIIZILJ = LazyKt__LazyJVMKt.lazy(new RevSeiFrame$canvasWHRatio$2(this));
        this.LJIJ = LazyKt__LazyJVMKt.lazy(new RevSeiFrame$canvasWHRadioForScreenRecord$2(this));
        this.LJIJI = LazyKt__LazyJVMKt.lazy(new RevSeiFrame$gameFull$2(this));
        this.LJIJJ = LazyKt__LazyJVMKt.lazy(new RevSeiFrame$gameType$2(this));
        this.LJIJJLI = LazyKt__LazyJVMKt.lazy(new RevSeiFrame$gameMixStreamType$2(this));
        this.LJIL = LazyKt__LazyJVMKt.lazy(new RevSeiFrame$seiIndex$2(this));
        this.LJJ = LazyKt__LazyJVMKt.lazy(new RevSeiFrame$uiLayoutKMPIndex$2(this));
        this.LJJI = LazyKt__LazyJVMKt.lazy(new RevSeiFrame$layoutTypeIndex$2(this));
        this.LJJIFFI = LazyKt__LazyJVMKt.lazy(new RevSeiFrame$hasMixGrids$2(this));
        this.LJJII = LazyKt__LazyJVMKt.lazy(new RevSeiFrame$anchorGridsCount$2(this));
        this.LJJIII = LazyKt__LazyJVMKt.lazy(new AObjectS489S0100000_6(this, 2));
    }

    public static Long LJIILJJIL(int i, String str) {
        Intrinsics.checkNotNullParameter(str, "str");
        Object obj = null;
        try {
            int length = str.length();
            if (i < 0) {
                return null;
            }
            while (i < length && !Character.isDigit(str.charAt(i))) {
                i++;
            }
            long jCharAt = 0;
            while (i < length && Character.isDigit(str.charAt(i))) {
                jCharAt = (jCharAt * 10) + (str.charAt(i) - '0');
                i++;
            }
            return Long.valueOf(jCharAt);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.l.rev1.com.pl.ven.lin.rev2", "padig3", "java/lang/Throwable", ProfileManager.VERSION);
            Object objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
            if (!Result.m1872isFailureimpl(objCreateFailure)) {
                obj = objCreateFailure;
            }
            return (Long) obj;
        }
    }

    public final AbstractC284170AyC LJIIZILJ(boolean z, boolean z2) {
        int iLongValue;
        try {
            if (LIZIZ() < 0) {
                return C212675184o.LJ;
            }
            if (((Number) this.LJJ.getValue()).intValue() >= 0) {
                return LJIIJ(((Number) this.LJJ.getValue()).intValue());
            }
            if (LJII() < 0) {
                Integer numLJIIL = LJIIL();
                if (numLJIIL != null && numLJIIL.intValue() == 2) {
                    return LJIIIZ();
                }
                Integer numLJIIL2 = LJIIL();
                if (numLJIIL2 != null && numLJIIL2.intValue() == 19) {
                    if (C212671184k.LJ.LIZIZ == 0) {
                        return C212672184l.LJ;
                    }
                    return C212679184s.LJ;
                }
                return C212675184o.LJ;
            }
            Long lLJIILJJIL = LJIILJJIL(LJII(), this.LIZ);
            if (lLJIILJJIL != null) {
                iLongValue = (int) lLJIILJJIL.longValue();
            } else {
                iLongValue = 0;
            }
            Integer numLJIIL3 = LJIIL();
            if (numLJIIL3 != null) {
                if (numLJIIL3.intValue() == 2) {
                    return LJIIIZ();
                }
                if (numLJIIL3.intValue() == 19) {
                    if (iLongValue == C212671184k.LJ.LIZIZ) {
                        return C212672184l.LJ;
                    }
                    return C212679184s.LJ;
                }
            }
            return LJIIIIZZ(iLongValue, z, z2);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.l.rev1.com.pl.ven.lin.rev2", "pauilayind", "java/lang/Throwable", ProfileManager.VERSION);
            return C212675184o.LJ;
        }
    }

    public final AbstractC284170AyC LJIIIIZZ(int i, boolean z, boolean z2) {
        C212675184o c212675184o = C212675184o.LJ;
        if (i == c212675184o.LIZIZ) {
            if (!z2) {
                return C212678184r.LJ;
            }
            if (!Intrinsics.areEqual(LJIILIIL(), Boolean.TRUE)) {
                return c212675184o;
            }
            return C212682184v.LJ;
        }
        AbstractC284170AyC abstractC284170AyC = C212671184k.LJ;
        if (i != abstractC284170AyC.LIZIZ) {
            abstractC284170AyC = C212673184m.LJ;
            if (i != abstractC284170AyC.LIZIZ) {
                return c212675184o;
            }
            Integer num = (Integer) this.LJIIL.getValue();
            if (num != null && num.intValue() == 1) {
                return C212670184j.LJ;
            }
            if (z) {
                return C212674184n.LJ;
            }
        }
        return abstractC284170AyC;
    }
}
