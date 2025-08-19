package X;

import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.C2FeedBaseViewHolder;
import com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2Card;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import t.TimonTransmit;

/* renamed from: X.1B9L, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1B9L extends AbstractC2204171B8i {
    @Override // X.AbstractC2204171B8i
    public final void onCardViewCreated(View itemView) {
        Intrinsics.checkNotNullParameter(itemView, "itemView");
    }

    public final void LIZ(int i) {
        TextView textView = (TextView) findViewById(R.id.cxk);
        if (textView != null) {
            textView.setMinLines(i);
            if (textView != null && textView.getVisibility() == 8 && i > 0) {
                textView.setVisibility(0);
            }
        }
    }

    @Override // X.AbstractC2204171B8i
    public final void onBindData(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        super.onBindData(aweme);
        View viewFindViewById = findViewById(R.id.cx__res_0x7f0a175f);
        if (viewFindViewById != null) {
            viewFindViewById.setVisibility(8);
        }
        if (!C2204521B9r.LIZLLL(this)) {
            int iLJFF = getCardContext().LJFF();
            if (iLJFF % 2 != 0) {
                final int i = iLJFF - 1;
                View rootView = getRootView();
                if (rootView != null) {
                    TimonTransmit.android_view_View_post(rootView, new Runnable() { // from class: X.1B9K
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition;
                            C1B9L c1b9l;
                            int lineCount;
                            TextView textView;
                            C2Card c2Card;
                            C2FeedBaseViewHolder c2FeedBaseViewHolder;
                            C2Card c2Card2;
                            RecyclerView recyclerView;
                            C1B63 c1b63 = this.a.getPageContext().getViewContext().LIZ;
                            C2FeedBaseViewHolder c2FeedBaseViewHolder2 = null;
                            if (c1b63 != null && (recyclerView = c1b63.getRecyclerView()) != null) {
                                viewHolderFindViewHolderForAdapterPosition = recyclerView.findViewHolderForAdapterPosition(i);
                            } else {
                                viewHolderFindViewHolderForAdapterPosition = null;
                            }
                            boolean z = viewHolderFindViewHolderForAdapterPosition instanceof C2FeedBaseViewHolder;
                            if (z && (c2FeedBaseViewHolder = (C2FeedBaseViewHolder) viewHolderFindViewHolderForAdapterPosition) != null && (c2Card2 = c2FeedBaseViewHolder.h) != null) {
                                c1b9l = (C1B9L) c2Card2.LJJIJL(Reflection.getOrCreateKotlinClass(C1B9L.class));
                            } else {
                                c1b9l = null;
                            }
                            if (z) {
                                c2FeedBaseViewHolder2 = (C2FeedBaseViewHolder) viewHolderFindViewHolderForAdapterPosition;
                            }
                            int lineCount2 = 0;
                            if (c2FeedBaseViewHolder2 != null && (c2Card = c2FeedBaseViewHolder2.h) != null && c2Card.LJJIL()) {
                                return;
                            }
                            if (c1b9l != null && (textView = (TextView) c1b9l.findViewById(R.id.cxk)) != null) {
                                lineCount = textView.getLineCount();
                            } else {
                                lineCount = 0;
                            }
                            TextView textView2 = (TextView) this.a.findViewById(R.id.cxk);
                            if (textView2 != null) {
                                lineCount2 = textView2.getLineCount();
                            }
                            if (lineCount > lineCount2) {
                                this.a.LIZ(lineCount);
                            } else {
                                if (lineCount >= lineCount2 || c1b9l == null) {
                                    return;
                                }
                                c1b9l.LIZ(lineCount2);
                            }
                        }
                    });
                }
            }
        }
    }
}
