package X;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.arch.core.util.Function;
import androidx.core.util.Consumer;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.comment.constants.CommentColorMode;
import com.ss.android.ugc.aweme.comment.viewmodel.CommentColorViewModel;
import com.ss.android.ugc.aweme.feed.api.GlobalApiKt;
import kotlin.jvm.internal.ALambdaS600S0200000_24;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0d8i, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1043010d8i implements InterfaceC1043320d9D {
    public RecyclerView.ViewHolder LIZ;
    public final int LIZIZ = (int) UIUtils.dip2Px(AppContextManager.INSTANCE.getApplicationContext(), 16.0f);

    @Override // X.InterfaceC1043320d9D
    public final void LIZLLL(InterfaceC1041790d6k context) {
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // X.InterfaceC1043320d9D
    public final void LJ(final InterfaceC1041790d6k context) {
        Intrinsics.checkNotNullParameter(context, "context");
        final CommentColorViewModel commentColorViewModelLIZ = C1041280d5v.LIZ();
        C1059710dZe.LIZ(context.getAdapter(), C1042910d8Y.class, new Consumer() { // from class: X.0d8j
            @Override // androidx.core.util.Consumer
            public final void accept(Object obj) {
                CommentColorMode commentColorModeYk1;
                int i;
                TextView textViewOh0;
                C1042910d8Y c1042910d8Y = (C1042910d8Y) obj;
                ViewGroup viewGroup = c1042910d8Y.LIZIZ;
                if (viewGroup != null) {
                    CommentColorViewModel commentColorViewModel = commentColorViewModelLIZ;
                    if (commentColorViewModel == null || (commentColorModeYk1 = commentColorViewModel.Yk1()) == null) {
                        commentColorModeYk1 = CommentColorMode.MODE_LIGHT;
                    }
                    Context context2 = viewGroup.getContext();
                    if (C1041280d5v.LJFF(commentColorModeYk1)) {
                        i = R.color.__res_0x7f060198;
                    } else if (C1041280d5v.LIZLLL(commentColorModeYk1)) {
                        i = R.color.__res_0x7f060097;
                    } else {
                        i = R.color.TextReverse3;
                    }
                    int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context2, i);
                    InterfaceC1043040d8l interfaceC1043040d8l = (InterfaceC1043040d8l) C1056400dUJ.LIZ(InterfaceC1043040d8l.class, context.getFragment());
                    if (interfaceC1043040d8l != null && (textViewOh0 = interfaceC1043040d8l.oh0()) != null) {
                        textViewOh0.setTextColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2);
                        C1043750d9u c1043750d9uLJFF = context.LJFF();
                        if (c1043750d9uLJFF != null && c1043750d9uLJFF.S) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textViewOh0, new RecyclerView.LayoutParams(-1, (int) UIUtils.dip2Px(viewGroup.getContext(), 80.0f)));
                            textViewOh0.setGravity(17);
                            textViewOh0.setLineSpacing(1.0f, 1.5f);
                        }
                    }
                    this.LIZ = c1042910d8Y.LIZJ;
                }
            }
        });
        C1059710dZe.LIZ(context.getAdapter(), C1042860d8T.class, new Consumer() { // from class: X.0d8k
            @Override // androidx.core.util.Consumer
            public final void accept(Object obj) {
                RecyclerView.ViewHolder viewHolder = ((C1042860d8T) obj).LIZIZ;
                if (viewHolder != null) {
                    View view = viewHolder.itemView;
                    view.setPadding(this.LIZ.LIZIZ, view.getPaddingTop(), this.LIZ.LIZIZ, viewHolder.itemView.getPaddingBottom());
                    C1043010d8i c1043010d8i = this.LIZ;
                    InterfaceC1041790d6k interfaceC1041790d6k = context;
                    c1043010d8i.getClass();
                    C1043010d8i.LJFF(viewHolder, interfaceC1041790d6k);
                }
            }
        });
        C1059710dZe.LIZIZ(context.getAdapter(), C1040760d55.class, new Function() { // from class: X.0d8h
            @Override // androidx.arch.core.util.Function
            public final Object apply(Object obj) {
                C1040760d55 c1040760d55 = (C1040760d55) obj;
                if (context.getAdapter().getItemViewType(c1040760d55.LIZJ) == Integer.MIN_VALUE) {
                    context.getAdapter().onBindFooterViewHolder(c1040760d55.LIZIZ);
                    return Boolean.TRUE;
                }
                return Boolean.FALSE;
            }
        });
        GlobalApiKt.ifNotNull(context.LJFF(), context.getFragment(), new ALambdaS600S0200000_24(this, context, 3));
    }

    public static void LJFF(RecyclerView.ViewHolder viewHolder, InterfaceC1041790d6k interfaceC1041790d6k) {
        int i;
        if (viewHolder != null && viewHolder.itemView.getLayoutParams() != null) {
            ViewGroup.LayoutParams layoutParams = viewHolder.itemView.getLayoutParams();
            if (interfaceC1041790d6k.getShowStatus()) {
                i = 0;
            } else {
                i = -2;
            }
            layoutParams.height = i;
            viewHolder.itemView.requestLayout();
        }
    }
}
