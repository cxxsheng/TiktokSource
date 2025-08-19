package X;

import android.graphics.Typeface;
import android.text.SpannableString;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.livesdk.chatroom.ui.NoMoreSpaceTextView;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0r9W, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1581670r9W extends C0XF0<C1581110r8c, C1581370r92> {
    @Override // X.C0XF0
    public final void LIZIZ(RecyclerView.ViewHolder viewHolder, C1581110r8c c1581110r8c) {
        final C1581370r92 holder = (C1581370r92) viewHolder;
        C1581110r8c item = c1581110r8c;
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        C1586890rHw renderText = item.e;
        holder.getClass();
        Intrinsics.checkNotNullParameter(renderText, "renderText");
        C1589500rM9.LIZJ(renderText, new InterfaceC1589520rMB() { // from class: X.0r93
            @Override // X.InterfaceC1589520rMB
            public final void LIZ(IImageModel model) {
                Intrinsics.checkNotNullParameter(model, "model");
            }

            @Override // X.InterfaceC1589520rMB
            public final void LIZIZ(C1592980rRl rendResult) {
                Intrinsics.checkNotNullParameter(rendResult, "rendResult");
            }

            @Override // X.InterfaceC1589520rMB
            public final void LIZLLL(C1592980rRl rendResult) {
                Intrinsics.checkNotNullParameter(rendResult, "rendResult");
                TextView textView = holder.a;
                if (textView != null) {
                    textView.setText(rendResult.LIZ);
                }
            }

            @Override // X.InterfaceC1589520rMB
            public final void LIZJ(SpannableString spannable, C1596560rXX info) {
                Intrinsics.checkNotNullParameter(spannable, "spannable");
                Intrinsics.checkNotNullParameter(info, "info");
                TextView textView = holder.a;
                if (textView != null) {
                    textView.setText(spannable);
                }
            }
        }, null, false, 28);
    }

    @Override // X.C0XF0
    public final RecyclerView.ViewHolder LIZLLL(LayoutInflater inflater, ViewGroup parent) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(parent, "parent");
        int i = C1581370r92.b;
        NoMoreSpaceTextView noMoreSpaceTextView = new NoMoreSpaceTextView(parent.getContext());
        noMoreSpaceTextView.setId(R.id.content);
        SceneContextHookUtil.setViewInvokePoint(noMoreSpaceTextView, "com.bytedance.android.livesdk.interactivity.chatchannel.messagelist.viewholder.ChatChannelSystemViewHolder$Companion.createView()");
        noMoreSpaceTextView.setMinimumHeight((int) (C1621630sBy.LJJIIZ() * 24.0f));
        noMoreSpaceTextView.setGravity(16);
        noMoreSpaceTextView.setTypeface(Typeface.DEFAULT_BOLD);
        noMoreSpaceTextView.setTextSize(0, C1621630sBy.LJJIIZ() * 14.0f);
        noMoreSpaceTextView.setLineSpacing(C1621630sBy.LIZIZ(3.0f), noMoreSpaceTextView.getLineSpacingMultiplier());
        noMoreSpaceTextView.setBackgroundResource(R.drawable.__res_0x7f08665f);
        noMoreSpaceTextView.setPadding(C1621630sBy.LIZJ(12.0f), C1621630sBy.LIZJ(5.0f), C1621630sBy.LIZJ(12.0f), C1621630sBy.LIZJ(5.0f));
        noMoreSpaceTextView.setTextIsSelectable(false);
        noMoreSpaceTextView.setTextAlignment(5);
        if (C1580900r8H.LIZ.booleanValue()) {
            noMoreSpaceTextView.setShadowLayer(C1580900r8H.LIZJ, 0.0f, 0.0f, C1580900r8H.LIZIZ);
        }
        RelativeLayout relativeLayout = new RelativeLayout(parent.getContext());
        relativeLayout.setId(R.id.cg);
        SceneContextHookUtil.setViewInvokePoint(relativeLayout, "com.bytedance.android.livesdk.interactivity.chatchannel.messagelist.viewholder.ChatChannelSystemViewHolder$Companion.createView()");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(relativeLayout, new ViewGroup.MarginLayoutParams(-1, -2));
        relativeLayout.addView(noMoreSpaceTextView);
        return new C1581370r92(relativeLayout);
    }
}
