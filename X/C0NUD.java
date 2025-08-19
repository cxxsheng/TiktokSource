package X;

import android.widget.TextView;
import com.bytedance.android.ec.store.search.recyclerview.vo.SearchResultFooterNoticeVO;
import com.bytedance.android.ec.store.search.recyclerview.vo.SearchResultItemType;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NUD, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0NUD extends AbstractC10716040x {
    public static final /* synthetic */ int d = 0;
    public final TextView c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0NUD(TextView footerView) {
        super(null, footerView, SearchResultItemType.FOOTER_VIEW);
        Intrinsics.checkNotNullParameter(footerView, "footerView");
        this.c = footerView;
    }

    @Override // X.AbstractC10716040x
    public final void h2(AbstractC10715040w vo) {
        Intrinsics.checkNotNullParameter(vo, "vo");
        this.c.setText(((SearchResultFooterNoticeVO) vo).LIZIZ.getDescription());
    }
}
