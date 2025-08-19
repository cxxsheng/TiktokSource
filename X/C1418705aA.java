package X;

import Y.ACListenerS40S0100000_2;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05aA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1418705aA extends C18495076c {
    public final InterfaceC1950507dk o;
    public final Function0<Boolean> p;
    public final Function0<Boolean> q;

    /* JADX WARN: Illegal instructions before constructor call */
    public C1418705aA(InterfaceC1950507dk dialogAbility, Function0<Boolean> function0, Function0<Boolean> function02) {
        String str;
        boolean z;
        Boolean boolLIZ;
        String str2;
        Intrinsics.checkNotNullParameter(dialogAbility, "dialogAbility");
        if (LivePluginProperties.LIVE_GEN_PLAY_BACKUP_OR_HIGH_LIGHT.LIZ().booleanValue()) {
            str = "直播回放与高光";
        } else {
            str = "直播高光";
        }
        if (function0.invoke().booleanValue()) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            boolLIZ = function02.invoke();
        } else {
            boolLIZ = LivePluginProperties.LIVE_GEN_PLAY_OPEN.LIZ();
            Intrinsics.checkNotNullExpressionValue(boolLIZ, "getValue(...)");
        }
        if (boolLIZ.booleanValue()) {
            str2 = "已开启";
        } else {
            str2 = "已关闭";
        }
        PluginProperty<Boolean> pluginProperty = LivePluginProperties.LJIIL;
        Boolean boolLIZ2 = pluginProperty.LIZ();
        Intrinsics.checkNotNullExpressionValue(boolLIZ2, "getValue(...)");
        super(str, str2, boolLIZ2.booleanValue(), 4);
        this.o = dialogAbility;
        this.p = function0;
        this.q = function02;
        this.n = new ACListenerS40S0100000_2(this, 629);
        if (!C279850ArE.LIZ()) {
            C289910BHu.LJ(pluginProperty, Boolean.FALSE);
            return;
        }
        PluginProperty<Integer> pluginProperty2 = LivePluginProperties.LJIILIIL;
        Integer numLIZ = pluginProperty2.LIZ();
        if (numLIZ.intValue() >= 4) {
            C289910BHu.LJ(pluginProperty, Boolean.FALSE);
        } else {
            C289910BHu.LJ(pluginProperty2, Integer.valueOf(numLIZ.intValue() + 1));
            C289910BHu.LJ(pluginProperty, Boolean.TRUE);
        }
    }
}
