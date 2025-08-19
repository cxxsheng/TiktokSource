package X;

import android.view.View;
import com.bytedance.dux.text.DuxTextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.chatprofile.model.OperateInfo;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0usa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1724930usa extends AbstractC1708480uS3 {
    public static final /* synthetic */ int b = 0;
    public DuxTextView a;

    @Override // X.C574150MXa
    public final void k2() {
        this.a = (DuxTextView) h2(R.id.leb);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1724930usa(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
    }

    @Override // X.C574150MXa
    public final void bind(OperateInfo operateInfo, int i) {
        OperateInfo operateInfo2 = operateInfo;
        Intrinsics.checkNotNullParameter(operateInfo2, "operateInfo");
        DuxTextView duxTextView = this.a;
        if (duxTextView != null) {
            duxTextView.setText(operateInfo2.LJIIJ);
        }
    }
}
