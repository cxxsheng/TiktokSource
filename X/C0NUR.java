package X;

import android.widget.TextView;
import com.bytedance.android.ec.window.base.search.recyclerview.vo.WindowSearchResultFooterNoticeVO;
import com.bytedance.android.ec.window.base.search.recyclerview.vo.WindowSearchResultItemType;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NUR, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0NUR extends C04FK {
    public static final /* synthetic */ int d = 0;
    public final TextView c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0NUR(TextView footerView) {
        super(null, footerView, WindowSearchResultItemType.FOOTER_VIEW);
        Intrinsics.checkNotNullParameter(footerView, "footerView");
        this.c = footerView;
    }

    @Override // X.C04FK
    public final void h2(C04FM vo) {
        Intrinsics.checkNotNullParameter(vo, "vo");
        this.c.setText(((WindowSearchResultFooterNoticeVO) vo).LIZIZ.getDescription());
    }
}
