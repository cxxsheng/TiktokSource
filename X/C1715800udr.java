package X;

import com.bytedance.nita.api.AbsGlobalNitaView;
import com.bytedance.nita.api.NitaSchdulerType;
import com.ss.android.ugc.aweme.R;

/* renamed from: X.0udr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1715800udr extends AbsGlobalNitaView {
    @Override // com.bytedance.nita.api.INitaView
    public final int theme() {
        return 0;
    }

    @Override // com.bytedance.nita.api.AbsNitaView, com.bytedance.nita.api.INitaView
    public final String viewTag() {
        return "chat_room_input";
    }

    @Override // com.bytedance.nita.api.INitaView
    public final NitaSchdulerType schdulerType() {
        return NitaSchdulerType.AT_ONCE;
    }

    @Override // com.bytedance.nita.api.INitaView
    public final int[] layoutResIds() {
        return new int[]{R.layout.__res_0x7f0d1ac4, R.layout.__res_0x7f0d1920, R.layout.__res_0x7f0d1920};
    }
}
