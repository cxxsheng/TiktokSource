package X;

import com.bytedance.nita.api.AbsNitaView;
import com.bytedance.nita.api.NitaSchdulerType;
import com.bytedance.nita.api.TtlType;
import com.bytedance.nita.view.NitaFullInflaterFactory;
import com.bytedance.nita.view.NitaViewFactory;
import com.ss.android.ugc.aweme.inflate.NitaFullInflaterOpt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1BKh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2207281BKh extends AbsNitaView {
    public final String a;
    public final int[] b;

    @Override // com.bytedance.nita.api.INitaView
    public final int theme() {
        return 0;
    }

    @Override // com.bytedance.nita.api.INitaView
    public final int[] layoutResIds() {
        return this.b;
    }

    @Override // com.bytedance.nita.api.INitaView
    public final NitaSchdulerType schdulerType() {
        return NitaSchdulerType.AT_ONCE;
    }

    @Override // com.bytedance.nita.api.AbsNitaView, com.bytedance.nita.api.INitaView
    public final TtlType ttlType() {
        return TtlType.ACTIVITY_DESTORY;
    }

    @Override // com.bytedance.nita.api.AbsNitaView, com.bytedance.nita.api.INitaView
    public final String viewTag() {
        return this.a;
    }

    @Override // com.bytedance.nita.api.AbsNitaView, com.bytedance.nita.api.INitaView
    public final NitaViewFactory viewFactory() {
        if (NitaFullInflaterOpt.LIZ()) {
            return NitaFullInflaterFactory.INSTANCE;
        }
        return C1300930jqi.LIZ;
    }

    public C2207281BKh(String viewTag, int[] layoutArray) {
        Intrinsics.checkNotNullParameter(viewTag, "viewTag");
        Intrinsics.checkNotNullParameter(layoutArray, "layoutArray");
        this.a = viewTag;
        this.b = layoutArray;
    }
}
