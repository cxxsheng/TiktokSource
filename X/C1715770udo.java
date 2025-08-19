package X;

import com.bytedance.nita.api.AbsGlobalNitaView;
import com.bytedance.nita.api.NitaSchdulerType;
import com.ss.android.ugc.aweme.R;

/* renamed from: X.0udo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1715770udo extends AbsGlobalNitaView {
    @Override // com.bytedance.nita.api.INitaView
    public final int theme() {
        return 0;
    }

    @Override // com.bytedance.nita.api.AbsNitaView, com.bytedance.nita.api.INitaView
    public final String viewTag() {
        return "chat_room_action_bar";
    }

    @Override // com.bytedance.nita.api.INitaView
    public final NitaSchdulerType schdulerType() {
        return NitaSchdulerType.AT_ONCE;
    }

    @Override // com.bytedance.nita.api.INitaView
    public final int[] layoutResIds() {
        return new int[]{R.layout.__res_0x7f0d18d5, R.layout.__res_0x7f0d18d5, R.layout.__res_0x7f0d18d5, R.layout.__res_0x7f0d18d5, R.layout.__res_0x7f0d18d5};
    }
}
