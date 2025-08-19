package X;

import com.bytedance.android.window.shop.repository.dto.WindowFollowCommitDTO;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NYj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C599980NYj {
    public static C599990NYk LIZ(WindowFollowCommitDTO dto) {
        C0NY8 c0ny8LIZ;
        Intrinsics.checkNotNullParameter(dto, "dto");
        C599990NYk c599990NYk = new C599990NYk();
        dto.getFollowSuccessMsg();
        C0NY6 hybridComponentDTO = dto.getHybridComponentDTO();
        if (hybridComponentDTO != null) {
            c0ny8LIZ = C0NY7.LIZ(hybridComponentDTO);
        } else {
            c0ny8LIZ = null;
        }
        c599990NYk.LIZ = c0ny8LIZ;
        return c599990NYk;
    }
}
