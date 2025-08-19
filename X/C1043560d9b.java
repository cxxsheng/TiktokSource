package X;

import Y.AObjectS162S0100000_24;
import Y.AObjectS75S0200000_19;
import android.content.Context;
import android.view.View;
import android.widget.TextView;
import androidx.core.app.ComponentActivity;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.comment.CommentServiceImpl;
import com.ss.android.ugc.aweme.comment.constants.CommentColorMode;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import com.ss.android.ugc.aweme.comment.services.CommentService;
import com.ss.android.ugc.aweme.comment.util.CommentColorUtil;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0d9b, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1043560d9b extends RecyclerView.ViewHolder {
    public static final /* synthetic */ int j = 0;
    public final C1043750d9u a;
    public final LifecycleOwner b;
    public CommentRoot<?> c;
    public final TextView d;
    public final TextView e;
    public final NextLiveData<Integer> f;
    public RecyclerView g;
    public AObjectS75S0200000_19 h;
    public final C0VXM i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1043560d9b(View itemView, C1043750d9u c1043750d9u, LifecycleOwner lifecycleOwner) {
        ComponentActivity componentActivity;
        FragmentActivity fragmentActivity;
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.a = c1043750d9u;
        this.b = lifecycleOwner;
        this.f = new NextLiveData<>();
        this.i = new C0VXM(this);
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.tv_title);
        this.d = textView;
        C1048150dH0 c1048150dH0 = C1048150dH0.LIZ;
        Context context = itemView.getContext();
        if (context instanceof FragmentActivity) {
            componentActivity = (ComponentActivity) context;
        } else {
            componentActivity = null;
        }
        c1048150dH0.LIZJ(componentActivity, new AObjectS162S0100000_24(this, 23));
        float fLIZIZ = C1038500d1R.LIZIZ(15.0f);
        TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._3jf_res_0x7f0abfd7);
        this.e = textView2;
        if (textView2 != null) {
            textView2.setTextSize(1, fLIZIZ);
        }
        Context context2 = this.itemView.getContext();
        if ((context2 instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context2) != null) {
            CommentService.LIZ.getClass();
            CommentColorMode commentColorModeLLIL = CommentServiceImpl.LLLL().LLIL(fragmentActivity);
            commentColorModeLLIL = commentColorModeLLIL == null ? CommentColorMode.MODE_LIGHT : commentColorModeLLIL;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.wi4);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setBackgroundColor(CommentColorUtil.LIZ(fragmentActivity, R.color.__res_0x7f060004, commentColorModeLLIL));
            }
            if (textView2 != null) {
                textView2.setTextColor(CommentColorUtil.LIZ(fragmentActivity, R.color.TextPrimary, commentColorModeLLIL));
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id._4bp_res_0x7f0ac4ed);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                Context context3 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.getContext();
                Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setBackgroundColor(CommentColorUtil.LIZ(context3, R.color.__res_0x7f0600fc, commentColorModeLLIL));
            }
            if (textView != null) {
                textView.setTextColor(CommentColorUtil.LIZ(fragmentActivity, R.color.__res_0x7f060198, commentColorModeLLIL));
            }
        }
    }
}
