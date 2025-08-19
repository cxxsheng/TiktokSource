package Y;

import X.C0B1C;
import X.C0C07;
import X.C1184404dT;
import X.C283190Awc;
import X.C289910BHu;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.livepkaudience.dialog.PkApplyPermissionSwitchDialog;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.functions.Consumer;
import kotlin.jvm.internal.Ref;

/* loaded from: classes52.dex */
public class AConsumerS27S0210000_6 implements Consumer {
    public final int $t;
    public Object l0;
    public Object l1;
    public boolean z2;

    @Override // io.reactivex.functions.Consumer
    public final void accept(Object obj) {
        switch (this.$t) {
            case 0:
                accept$0(this, obj);
                break;
            case 1:
                accept$1(this, obj);
                break;
            case 2:
                accept$2(this, obj);
                break;
            case 3:
                accept$3(this, obj);
                break;
        }
    }

    public static final void accept$2(AConsumerS27S0210000_6 aConsumerS27S0210000_6, Object obj) {
        if (((PkApplyPermissionSwitchDialog) aConsumerS27S0210000_6.l0).getScene() == 1) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("pk update_setting ");
            sb.append(((Ref.ObjectRef) aConsumerS27S0210000_6.l1).element);
            ALogger.i("ttlive_pk", StringBuilderCache.release(sb));
            PluginProperty<Boolean> pluginProperty = C0C07.LLJJ;
            Boolean boolValueOf = Boolean.valueOf(aConsumerS27S0210000_6.z2);
            pluginProperty.getClass();
            C289910BHu.LJ(pluginProperty, boolValueOf);
        }
    }

    public static final void accept$1(AConsumerS27S0210000_6 aConsumerS27S0210000_6, Object obj) {
        int i = ((C0B1C) aConsumerS27S0210000_6.l0).k;
        if (i != 1) {
            if (i == 3) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("audioTalk update_setting ");
                sb.append(((Ref.ObjectRef) aConsumerS27S0210000_6.l1).element);
                ALogger.i("ttlive_link", StringBuilderCache.release(sb));
                PluginProperty<Boolean> pluginProperty = C0C07.LLFII;
                Boolean boolValueOf = Boolean.valueOf(aConsumerS27S0210000_6.z2);
                pluginProperty.getClass();
                C289910BHu.LJ(pluginProperty, boolValueOf);
                return;
            }
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("videoTalk update_setting ");
        sb2.append(((Ref.ObjectRef) aConsumerS27S0210000_6.l1).element);
        ALogger.i("ttlive_link", StringBuilderCache.release(sb2));
        PluginProperty<Boolean> pluginProperty2 = C0C07.LLJJ;
        Boolean boolValueOf2 = Boolean.valueOf(aConsumerS27S0210000_6.z2);
        pluginProperty2.getClass();
        C289910BHu.LJ(pluginProperty2, boolValueOf2);
    }

    public static final void accept$3(AConsumerS27S0210000_6 aConsumerS27S0210000_6, Object obj) {
        if (((PkApplyPermissionSwitchDialog) aConsumerS27S0210000_6.l0).getScene() == 1) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("pk update_setting ");
            sb.append(((Ref.ObjectRef) aConsumerS27S0210000_6.l1).element);
            ALogger.i("ttlive_pk", StringBuilderCache.release(sb));
            PluginProperty<Boolean> pluginProperty = C0C07.LLJJIJIL;
            Boolean boolValueOf = Boolean.valueOf(aConsumerS27S0210000_6.z2);
            pluginProperty.getClass();
            C289910BHu.LJ(pluginProperty, boolValueOf);
            RxBus.LIZJ().LIZ(new C283190Awc(aConsumerS27S0210000_6.z2));
        }
        ((PkApplyPermissionSwitchDialog) aConsumerS27S0210000_6.l0).setLinkmicNeedApply(aConsumerS27S0210000_6.z2);
        ((PkApplyPermissionSwitchDialog) aConsumerS27S0210000_6.l0).toggleNeedApplyState();
    }

    public static final void accept$0(AConsumerS27S0210000_6 aConsumerS27S0210000_6, Object obj) {
        int i = ((C0B1C) aConsumerS27S0210000_6.l0).k;
        if (i != 1) {
            if (i == 3) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("audioTalk update_setting ");
                sb.append(((Ref.ObjectRef) aConsumerS27S0210000_6.l1).element);
                ALogger.i("ttlive_link", StringBuilderCache.release(sb));
                PluginProperty<Boolean> pluginProperty = C0C07.LLFFF;
                Boolean boolValueOf = Boolean.valueOf(aConsumerS27S0210000_6.z2);
                pluginProperty.getClass();
                C289910BHu.LJ(pluginProperty, boolValueOf);
                RxBus.LIZJ().LIZ(new C1184404dT(aConsumerS27S0210000_6.z2));
            }
        } else {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("videoTalk update_setting ");
            sb2.append(((Ref.ObjectRef) aConsumerS27S0210000_6.l1).element);
            ALogger.i("ttlive_link", StringBuilderCache.release(sb2));
            PluginProperty<Boolean> pluginProperty2 = C0C07.LLJJIJIL;
            Boolean boolValueOf2 = Boolean.valueOf(aConsumerS27S0210000_6.z2);
            pluginProperty2.getClass();
            C289910BHu.LJ(pluginProperty2, boolValueOf2);
            RxBus.LIZJ().LIZ(new C283190Awc(aConsumerS27S0210000_6.z2));
        }
        C0B1C c0b1c = (C0B1C) aConsumerS27S0210000_6.l0;
        c0b1c.n = aConsumerS27S0210000_6.z2;
        c0b1c.GV();
    }

    public AConsumerS27S0210000_6(Object obj, boolean z, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj2;
        this.l1 = obj;
        this.z2 = z;
    }
}
