package X;

import android.content.Context;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.locallife.aweme.groupon.experiment.LifeMallTempoPreCreateViewExp;
import com.bytedance.locallife.aweme.groupon.experiment.LifeMallTempoPreCreateViewWhenLoadProtoTreeExp;
import com.bytedance.locallife.aweme.groupon.guesslike.exp.LifeMallTempoEngineExp;
import com.bytedance.locallife.tempo2.engine.PreCreateViewMode;
import java.util.Map;
import kotlin.Lazy;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yet, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1870200yet extends AbstractC1870190yes {
    public boolean LJIJI;

    public C1870200yet(Context context) {
        PreCreateViewMode preCreateViewMode;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        int iLIZ;
        C958620awb c958620awbLIZIZ;
        C958620awb c958620awbLIZIZ2;
        Intrinsics.checkNotNullParameter(context, "context");
        if (((Boolean) LifeMallTempoPreCreateViewExp.LIZ.getValue()).booleanValue()) {
            preCreateViewMode = PreCreateViewMode.NONE;
        } else {
            preCreateViewMode = PreCreateViewMode.CUSTOM;
        }
        boolean z5 = false;
        Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("view", 20), TuplesKt.to("image", 10), TuplesKt.to("text", 10), TuplesKt.to("rich-text", 2), TuplesKt.to("inline-image", 1), TuplesKt.to("inline-text", 6), TuplesKt.to("countdown", 1));
        int intValue = ABManager.getInstance().getIntValue(true, "tempo2_static_attrs_ahead_load", 31744, 0);
        boolean zBooleanValue = ((Boolean) LifeMallTempoPreCreateViewWhenLoadProtoTreeExp.LIZ.getValue()).booleanValue();
        if (intValue != 1 && intValue != 2) {
            z = false;
        } else {
            z = true;
        }
        if (intValue == 2) {
            z2 = true;
        } else {
            z2 = false;
        }
        Lazy lazy = LifeMallTempoEngineExp.LIZ;
        C958630awc c958630awc = (C958630awc) lazy.getValue();
        if (c958630awc != null && c958630awc.LIZJ() == 1) {
            z3 = true;
        } else {
            z3 = false;
        }
        C1869890yeO c1869890yeO = new C1869890yeO(z2, zBooleanValue, z, z3, 20);
        C958630awc c958630awc2 = (C958630awc) lazy.getValue();
        if (c958630awc2 != null && (c958620awbLIZIZ2 = c958630awc2.LIZIZ()) != null && c958620awbLIZIZ2.LIZIZ() == 1) {
            z4 = true;
        } else {
            z4 = false;
        }
        C958630awc c958630awc3 = (C958630awc) lazy.getValue();
        if (c958630awc3 != null && (c958620awbLIZIZ = c958630awc3.LIZIZ()) != null) {
            iLIZ = c958620awbLIZIZ.LIZ();
        } else {
            iLIZ = 1;
        }
        C1870150yeo c1870150yeo = new C1870150yeo(z4, iLIZ);
        C958630awc c958630awc4 = (C958630awc) lazy.getValue();
        if (c958630awc4 != null && c958630awc4.LIZ() == 1) {
            z5 = true;
        }
        super(context, preCreateViewMode, mapMutableMapOf, c1869890yeO, null, c1870150yeo, new C1870180yer(z5), 16);
        this.LJIJI = true;
    }
}
