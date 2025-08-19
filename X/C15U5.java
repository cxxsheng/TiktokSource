package X;

import com.bytedance.android.shopping.anchorv3.comment.model.CommentNodeVO;
import com.bytedance.android.ui.ec.widget.photodraweeview.IIndicatorView;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* renamed from: X.15U5, reason: invalid class name */
/* loaded from: classes38.dex */
public interface C15U5 extends IIndicatorView {
    void B6(List<C15U6> list);

    void DQ();

    void W4(long j, boolean z);

    void Xp();

    C15U6 getCurCommentGalleryModel();

    void k6();

    void setBackListener(Function0<Unit> function0);

    void setDiggCommentListener(Function1<? super CommentNodeVO, Unit> function1);

    void setLoadMoreListener(Function0<Unit> function0);

    void setSwitchModeListener(Function0<Unit> function0);
}
