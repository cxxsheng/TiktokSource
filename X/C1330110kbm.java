package X;

import android.view.View;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.challenge.model.ChallengeDetailParam;
import com.ss.android.ugc.aweme.music.ui.CheckableImageView;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kbm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1330110kbm extends C1330160kbr {
    public final boolean p;

    @Override // X.C1330160kbr
    public final void LJ() {
        if (this.f3203m) {
            if (this.p) {
                this.b.setImageResource(R.drawable.__res_0x7f080f57);
                return;
            } else {
                this.b.setImageResource(R.drawable.__res_0x7f080f56);
                return;
            }
        }
        if (this.p) {
            this.b.setImageResource(R.drawable.__res_0x7f080f73);
        } else {
            this.b.setImageResource(R.drawable.__res_0x7f080f72);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1330110kbm(boolean z, View container, CheckableImageView collectIv, DmtTextView dmtTextView, ChallengeDetailParam challengeDetailParam) {
        super(container, collectIv, dmtTextView, challengeDetailParam);
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(collectIv, "collectIv");
        this.p = z;
    }
}
