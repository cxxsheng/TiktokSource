package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ezdatanode.node.BaseDataNode;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0mZO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public abstract class AbstractC1405510mZO<R, T> extends BaseDataNode<T> implements InterfaceC1352490lBs {
    public final C1405480mZL<R, T> LJIILIIL;
    public final C1405370mZA LJIILJJIL;

    public abstract int LJJIJLIJ();

    @Override // com.bytedance.ies.ezdatanode.node.BaseDataNode
    public void LJJIFFI() {
        super.LJJIFFI();
        C1405590mZW<T> c1405590mZW = this.LJIILIIL.LJIIL;
        if (c1405590mZW != null) {
            c1405590mZW.LIZIZ(this);
        }
        if (!LJJIJL()) {
            finish();
        }
    }

    public boolean LJJIJL() {
        Integer num = this.LJIILJJIL.LIZJ;
        if (num != null && num.intValue() == -1) {
            return false;
        }
        return true;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC1405510mZO(C1405480mZL<R, T> nodeConfig) {
        super(nodeConfig);
        Intrinsics.checkNotNullParameter(nodeConfig, "nodeConfig");
        this.LJIILIIL = nodeConfig;
        this.LJIILJJIL = nodeConfig.LJIILL;
    }

    @Override // X.InterfaceC1352490lBs
    public void onMonitorEvent(String event, Map<String, String> params) {
        String str;
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(params, "params");
        if (LJJIJLIJ() <= 1) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        params.put("isFetch", str);
        String str2 = this.LJIILJJIL.LIZ;
        if (str2 == null) {
            str2 = "";
        }
        params.put("enter_from", str2);
    }
}
