package X;

import android.graphics.drawable.GradientDrawable;
import android.text.SpannableString;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.interactivity.api.quickcomment.IQuickCommentShowWord;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.0r9n, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public class C1581840r9n extends RecyclerView.Adapter<C1581830r9m> {
    public final List<IQuickCommentShowWord> a = new ArrayList();
    public InterfaceC1581860r9p b = null;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return ((ArrayList) this.a).size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new C1581830r9m(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(viewGroup.getContext()), R.layout.__res_0x7f0d3d1a, viewGroup, false), this.b);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        C1581830r9m c1581830r9m = (C1581830r9m) viewHolder;
        IQuickCommentShowWord iQuickCommentShowWord = (IQuickCommentShowWord) ((ArrayList) this.a).get(i);
        c1581830r9m.a.setTag(iQuickCommentShowWord);
        TextView textView = c1581830r9m.a;
        SpannableString spannableString = new SpannableString(iQuickCommentShowWord.getContent());
        C1585130rF6.LJFF(spannableString, C1621630sBy.LIZJ(16.0f));
        textView.setText(spannableString);
        if (!TextUtils.isEmpty(iQuickCommentShowWord.getBackgroundColor())) {
            try {
                int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(iQuickCommentShowWord.getBackgroundColor());
                GradientDrawable gradientDrawable = new GradientDrawable();
                gradientDrawable.setColor(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor);
                gradientDrawable.setCornerRadius(C1621630sBy.LIZJ(14.0f));
                c1581830r9m.a.setBackground(gradientDrawable);
            } catch (IllegalArgumentException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.int.com.bu.qui1.qui10", "uv", "java/lang/IllegalArgumentException", ProfileManager.VERSION);
                c1581830r9m.a.setBackgroundResource(R.drawable.__res_0x7f086487);
            }
        } else {
            c1581830r9m.a.setBackgroundResource(R.drawable.__res_0x7f086487);
        }
        c1581830r9m.itemView.setTag(R.id._1cl_res_0x7f0ab229, Integer.valueOf(i));
    }
}
