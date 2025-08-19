package X;

import com.bytedance.android.livesdk.gift.platform.business.dialog.ui.panel.AbsPanel;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;

/* renamed from: X.0t00, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public abstract class AbstractC1652650t00 implements InterfaceC1648120ssh {
    public final AbsPanel<?> LIZ() {
        if (this instanceof C2398101InV) {
            return ((C2398101InV) this).LIZ;
        }
        if (this instanceof C2398091InU) {
            return ((C2398091InU) this).LIZ;
        }
        if (this instanceof C2398141InZ) {
            return ((C2398141InZ) this).LIZ;
        }
        if (this instanceof C2398131InY) {
            return ((C2398131InY) this).LIZ;
        }
        if (this instanceof C2398081InT) {
            return ((C2398081InT) this).LIZ;
        }
        if (this instanceof C1652640szz) {
            return ((C1652640szz) this).LIZ;
        }
        return null;
    }

    public final AbsPanel<?> LIZIZ() {
        if (this instanceof C2398101InV) {
            return ((C2398101InV) this).LIZ;
        }
        if (this instanceof C2398091InU) {
            return ((C2398091InU) this).LIZ;
        }
        if (this instanceof C2398141InZ) {
            return ((C2398141InZ) this).LIZ;
        }
        if (this instanceof C2398131InY) {
            return ((C2398131InY) this).LIZ;
        }
        if (this instanceof C2398081InT) {
            C2398081InT c2398081InT = (C2398081InT) this;
            AbsPanel<?> absPanel = c2398081InT.LIZIZ;
            if (absPanel == null) {
                return c2398081InT.LIZ;
            }
            return absPanel;
        }
        if (this instanceof C1652640szz) {
            return ((C1652640szz) this).LIZ;
        }
        return null;
    }

    public final String LIZJ() {
        Long lValueOf;
        if (this instanceof C2398121InX) {
            return "Dismiss";
        }
        if (this instanceof C2398111InW) {
            return "IdleOpen";
        }
        if (this instanceof C2398101InV) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("GiftSelected:");
            C2398101InV c2398101InV = (C2398101InV) this;
            sb.append(MapsKt__MapsKt.mapOf(TuplesKt.to("panelId", Long.valueOf(c2398101InV.LIZ.LIZJ())), TuplesKt.to("selectType", c2398101InV.LIZ.LIZLLL)));
            return StringBuilderCache.release(sb);
        }
        if (this instanceof C2398081InT) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("BuffSelected:");
            Pair[] pairArr = new Pair[5];
            C2398081InT c2398081InT = (C2398081InT) this;
            pairArr[0] = TuplesKt.to("panelId", Long.valueOf(c2398081InT.LIZ.LIZJ()));
            pairArr[1] = TuplesKt.to("selectType", c2398081InT.LIZ.LIZLLL);
            AbsPanel<?> absPanel = c2398081InT.LIZIZ;
            Integer num = null;
            if (absPanel != null) {
                lValueOf = Long.valueOf(absPanel.LIZJ());
            } else {
                lValueOf = null;
            }
            pairArr[2] = TuplesKt.to("buffPanelId", lValueOf);
            if (c2398081InT.LIZIZ != null) {
                num = 0;
            }
            pairArr[3] = TuplesKt.to("buffLevel", num);
            pairArr[4] = TuplesKt.to("buffListSize", Integer.valueOf(c2398081InT.LIZJ.size()));
            sb2.append(MapsKt__MapsKt.mapOf(pairArr));
            return StringBuilderCache.release(sb2);
        }
        if (this instanceof C2398141InZ) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("DialogGiftCombo:");
            C2398141InZ c2398141InZ = (C2398141InZ) this;
            sb3.append(MapsKt__MapsKt.mapOf(TuplesKt.to("panelId", Long.valueOf(c2398141InZ.LIZ.LIZJ())), TuplesKt.to("comboNum", Integer.valueOf(c2398141InZ.LIZIZ)), TuplesKt.to("sendNum", Integer.valueOf(c2398141InZ.LIZJ)), TuplesKt.to("buffLevel", Integer.valueOf(c2398141InZ.LJ))));
            return StringBuilderCache.release(sb3);
        }
        if (this instanceof C2398091InU) {
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("GroupSelected:");
            sb4.append(MapsKt__MapsJVMKt.mapOf(TuplesKt.to("panelId", Long.valueOf(((C2398091InU) this).LIZ.LIZJ()))));
            return StringBuilderCache.release(sb4);
        }
        if (this instanceof C2398131InY) {
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("GroupCombo:");
            C2398131InY c2398131InY = (C2398131InY) this;
            sb5.append(MapsKt__MapsKt.mapOf(TuplesKt.to("panelId", Long.valueOf(c2398131InY.LIZ.LIZJ())), TuplesKt.to("comboNum", Integer.valueOf(c2398131InY.LIZIZ)), TuplesKt.to("sendNum", Integer.valueOf(c2398131InY.LIZJ))));
            return StringBuilderCache.release(sb5);
        }
        if (this instanceof C1652640szz) {
            StringBuilder sb6 = StringBuilderCache.get();
            sb6.append("DIYSelected:");
            C1652640szz c1652640szz = (C1652640szz) this;
            sb6.append(MapsKt__MapsKt.mapOf(TuplesKt.to("panelId", Long.valueOf(c1652640szz.LIZ.LIZJ())), TuplesKt.to("curIndex", Integer.valueOf(c1652640szz.LIZIZ)), TuplesKt.to("needAnim", Boolean.valueOf(c1652640szz.LIZJ))));
            return StringBuilderCache.release(sb6);
        }
        throw new NoWhenBranchMatchedException();
    }
}
