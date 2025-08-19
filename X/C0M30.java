package X;

import android.view.View;
import android.widget.ImageView;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.detail.extensions.IDetailFeedContext;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.im.service.IIMAwemeIdProvider;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0M30, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0M30 implements QIPresenter {
    public final IDetailFeedContext<FeedParam> a;
    public boolean b;
    public DmtTextView c;
    public View d;
    public ImageView e;

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter
    public final void unbind() {
        this.b = false;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter
    public final boolean hasBind() {
        return this.b;
    }

    public C0M30(IDetailFeedContext<FeedParam> context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = context;
    }

    public static boolean LIZ(Aweme aweme) {
        List<Integer> list = C575280MaZ.LIZ;
        Message messageLIZJ = C575280MaZ.LIZJ(aweme, false);
        String conversationId = null;
        if (messageLIZJ == null) {
            IIMAwemeIdProvider iIMAwemeIdProvider = C0M32.LIZ;
            if (iIMAwemeIdProvider != null) {
                messageLIZJ = iIMAwemeIdProvider.LJIIL(aweme);
            } else {
                messageLIZJ = null;
            }
        }
        InterfaceC559180Lph interfaceC559180LphLIZ = C1838840xqJ.LIZIZ.LIZ();
        if (messageLIZJ != null) {
            conversationId = messageLIZJ.getConversationId();
        }
        return interfaceC559180LphLIZ.LJIIIZ(messageLIZJ, conversationId);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:112:0x01a8  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0178  */
    /* JADX WARN: Type inference failed for: r0v16, types: [T, com.bytedance.im.core.model.Message] */
    /* JADX WARN: Type inference failed for: r0v34, types: [T, kotlin.Unit] */
    /* JADX WARN: Type inference failed for: r0v58 */
    /* JADX WARN: Type inference failed for: r0v66 */
    /* JADX WARN: Type inference failed for: r0v67 */
    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void bind(com.ss.android.ugc.aweme.kiwi.model.QModel r14, final android.view.View r15, com.ss.android.ugc.aweme.kiwi.ui.QUIManager r16) {
        /*
            Method dump skipped, instructions count: 427
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0M30.bind(com.ss.android.ugc.aweme.kiwi.model.QModel, android.view.View, com.ss.android.ugc.aweme.kiwi.ui.QUIManager):void");
    }
}
