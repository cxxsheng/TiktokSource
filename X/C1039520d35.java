package X;

import android.view.View;
import com.ss.android.ugc.aweme.comment.adapter.vh.components.ContentComponent;
import com.ss.android.ugc.aweme.comment.adapter.vh.components.EmojiComponent;
import com.ss.android.ugc.aweme.comment.adapter.vh.components.ImageCommentComponent;
import com.ss.android.ugc.aweme.comment.adapter.vh.components.ReplyComponent;
import com.ss.android.ugc.aweme.comment.adapter.vh.components.ReplyRelationComponent;
import com.ss.android.ugc.aweme.comment.adapter.vh.components.TimeComponent;
import com.ss.android.ugc.aweme.comment.adapter.vh.components.UserNameComponent;
import com.ss.android.ugc.aweme.comment.adapter.vh.components.VHSharedDataComponent;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0d35, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1039520d35 extends AbstractC1040100d41 implements InterfaceC1051880dN1 {
    @Override // X.InterfaceC1051880dN1
    public final void LJLIIL(int i) {
    }

    @Override // X.InterfaceC1051880dN1
    public final void LLLLZI(C1051680dMh c1051680dMh) {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1039520d35(View itemView, C1039570d3A c1039570d3A, C644350P9a c644350P9a) {
        super(itemView, CollectionsKt__CollectionsKt.listOf((Object[]) new AbstractC1040350d4Q[]{new VHSharedDataComponent(c1039570d3A, c644350P9a, 4), new C1039820d3Z(false), new UserNameComponent(), new C1039890d3g(), new C1038270d14(), new ReplyRelationComponent(), new C1039540d37(), new C1039330d2m(), new TimeComponent(), new C1038520d1T(), new ReplyComponent(), new C1033840ctv(), new EmojiComponent(), new ImageCommentComponent(), new C1037040cz5(), new C1039630d3G(), new ContentComponent(), new C1039360d2p(false, false)}));
        Intrinsics.checkNotNullParameter(itemView, "itemView");
    }
}
