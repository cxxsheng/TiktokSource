package X;

import Y.ACListenerS34S0200000_21;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.views.MentionTextView;

/* renamed from: X.0YVL, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0YVL extends RecyclerView.ViewHolder {
    public Comment a;
    public final MentionTextView b;
    public String c;
    public int d;
    public String e;
    public String f;

    public C0YVL(View view, C644350P9a c644350P9a) {
        super(view);
        MentionTextView mentionTextView = (MentionTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._1y4_res_0x7f0ab5b3);
        this.b = mentionTextView;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS34S0200000_21(this, c644350P9a, 47));
        mentionTextView.setHighlightColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(mentionTextView.getResources(), R.color.Transparent));
        mentionTextView.setBreakStrategy(0);
    }
}
