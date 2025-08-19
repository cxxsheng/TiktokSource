package X;

import android.content.Context;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.abtest.IMSpeakableMemberMaxSelectCountSettings;
import com.ss.android.ugc.aweme.im.sdk.group.viewmodel.GroupMemberListViewModel;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import java.util.List;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FE9, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0FE9 extends GroupMemberListViewModel {
    @Override // X.AbstractC397190Fb0
    public final void wl1(IMContact contact) {
        Intrinsics.checkNotNullParameter(contact, "contact");
        List<IMContact> value = this.f1555m.getValue();
        int size = this.w.size() + this.x.size();
        if (this.x.contains(contact)) {
            C1745020vOz.LJIIIIZZ(C1740710vI2.LIZJ(), C1740710vI2.LIZJ().getResources().getString(R.string.__res_0x7f114ca3), 0, 12);
            return;
        }
        if (value != null && !value.contains(contact)) {
            int size2 = value.size() + size;
            Lazy lazy = IMSpeakableMemberMaxSelectCountSettings.LIZ;
            if (size2 >= ((Number) lazy.getValue()).intValue()) {
                Context contextLIZJ = C1740710vI2.LIZJ();
                C1745020vOz.LJIIIIZZ(contextLIZJ, contextLIZJ.getString(R.string.__res_0x7f11442c, Integer.valueOf(((Number) lazy.getValue()).intValue())), 0, 12);
                return;
            }
        }
        super.wl1(contact);
    }
}
