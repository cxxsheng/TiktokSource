package X;

import android.view.View;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.core.utils.ImageUtil;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.livesdk.chatroom.model.interact.ThemedCompetitionRole;
import com.ss.android.ugc.aweme.R;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ByL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C309740ByL extends C0C1L {
    public final int LJFF;

    @Override // X.C0C1L
    public final int LIZLLL() {
        return 0;
    }

    @Override // X.C0C1L
    public final String LJIIIZ() {
        if (this.LJFF == ThemedCompetitionRole.PERFORMER.getValue()) {
            String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11a274);
            Intrinsics.checkNotNull(strLJJIII);
            return strLJJIII;
        }
        String strLJJIII2 = C1621630sBy.LJJIII(R.string.__res_0x7f11a278);
        Intrinsics.checkNotNull(strLJJIII2);
        return strLJJIII2;
    }

    @Override // X.C0C1L
    public final void LIZ(HSImageView icon) {
        Intrinsics.checkNotNullParameter(icon, "icon");
        ImageUtil.LJIIL(icon, IImageModel.CC.genBy("", CollectionsKt__CollectionsKt.arrayListOf(C1812906we.LIZ(C309750ByM.LIZ))));
    }

    @Override // X.C0C1L
    public final void LJIIJ(View v) {
        boolean z;
        Intrinsics.checkNotNullParameter(v, "v");
        if (this.LJFF == ThemedCompetitionRole.CONTESTANT.getValue()) {
            z = true;
        } else {
            z = false;
        }
        this.LIZ.updatePerformer(z);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C309740ByL(InterfaceC310990C0w action, int i) {
        super(action);
        Intrinsics.checkNotNullParameter(action, "action");
        this.LJFF = i;
    }
}
