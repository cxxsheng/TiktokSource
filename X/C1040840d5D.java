package X;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.ies.bullet.kit.resourceloader.loader.LoaderUtil;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.comment.api.ICommentItem;
import com.ss.android.ugc.aweme.comment.model.CommentAllReplyItem;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0d5D, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1040840d5D extends AbstractC1040700d4z {
    @Override // X.AbstractC1040700d4z
    public final int LJI() {
        return 302;
    }

    @Override // X.InterfaceC1042970d8e
    public final RecyclerView.ViewHolder LIZJ(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d04b2, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return new C846610X2y(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
    }

    @Override // X.InterfaceC1042970d8e
    public final void LIZ(RecyclerView.ViewHolder holder, int i) {
        String string;
        boolean z;
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (holder instanceof C846610X2y) {
            C846610X2y c846610X2y = (C846610X2y) holder;
            List<ICommentItem> data = LJFF().getAdapter().getData();
            Intrinsics.checkNotNullExpressionValue(data, "getData(...)");
            ICommentItem iCommentItem = data.get(i);
            if (iCommentItem instanceof CommentAllReplyItem) {
                string = ((CommentAllReplyItem) iCommentItem).LIZ();
            } else {
                string = null;
            }
            if (iCommentItem != null && iCommentItem.getViewType() == 302) {
                z = true;
            } else {
                z = false;
            }
            TextView textView = c846610X2y.a;
            if (textView != null) {
                if (!LoaderUtil.INSTANCE.isNotNullOrEmpty(string)) {
                    string = AppContextManager.INSTANCE.getApplicationContext().getString(R.string.__res_0x7f11094a);
                }
                textView.setText(string);
            }
            if (z) {
                TextView textView2 = c846610X2y.a;
                if (textView2 != null) {
                    textView2.setVisibility(0);
                    return;
                }
                return;
            }
            TextView textView3 = c846610X2y.a;
            if (textView3 == null) {
                return;
            }
            textView3.setVisibility(8);
        }
    }
}
