package X;

import com.bytedance.nita.api.AbsGlobalNitaView;
import com.bytedance.nita.api.NitaSchdulerType;
import com.bytedance.nita.view.NitaFullInflaterFactory;
import com.bytedance.nita.view.NitaViewFactory;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.c2page.impl.experiment.C2NitaPreloadContextOpt;
import com.ss.android.ugc.aweme.inflate.NitaFullInflaterOpt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1BEE, reason: invalid class name */
/* loaded from: classes42.dex */
public abstract class C1BEE extends AbsGlobalNitaView {
    public abstract InterfaceC1688400tvf LIZ();

    @Override // com.bytedance.nita.api.INitaView
    public final int theme() {
        return R.style.__res_0x7f1200b0;
    }

    @Override // com.bytedance.nita.api.INitaView
    public final NitaSchdulerType schdulerType() {
        return NitaSchdulerType.AT_ONCE;
    }

    @Override // com.bytedance.nita.api.AbsNitaView, com.bytedance.nita.api.INitaView
    public final NitaViewFactory viewFactory() {
        if (C2NitaPreloadContextOpt.LIZ() && NitaFullInflaterOpt.LIZ()) {
            return NitaFullInflaterFactory.INSTANCE;
        }
        return C934180aJB.LIZ;
    }

    @Override // com.bytedance.nita.api.INitaView
    public final int[] layoutResIds() {
        int i;
        int[] iArr = new int[1];
        InterfaceC1688400tvf interfaceC1688400tvfLIZ = LIZ();
        Intrinsics.checkNotNullParameter(interfaceC1688400tvfLIZ, "<this>");
        if (interfaceC1688400tvfLIZ instanceof C2204231B8o) {
            i = ((C2204231B8o) interfaceC1688400tvfLIZ).LIZJ;
        } else if (interfaceC1688400tvfLIZ instanceof C2204271B8s) {
            i = ((C2204271B8s) interfaceC1688400tvfLIZ).LIZJ;
        } else {
            i = 0;
        }
        iArr[0] = i;
        return iArr;
    }

    @Override // com.bytedance.nita.api.AbsNitaView, com.bytedance.nita.api.INitaView
    public final String viewTag() {
        String str;
        InterfaceC1688400tvf interfaceC1688400tvfLIZ = LIZ();
        Intrinsics.checkNotNullParameter(interfaceC1688400tvfLIZ, "<this>");
        if (interfaceC1688400tvfLIZ instanceof C2204231B8o) {
            str = ((C2204231B8o) interfaceC1688400tvfLIZ).LIZLLL;
        } else {
            if (!(interfaceC1688400tvfLIZ instanceof C2204271B8s)) {
                return "";
            }
            str = ((C2204271B8s) interfaceC1688400tvfLIZ).LIZLLL;
        }
        if (str == null) {
            return "";
        }
        return str;
    }
}
