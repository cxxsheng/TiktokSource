package X;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.broadcast.preview.ui.chooseuser.viewbinder.StatusViewBinder;
import com.bytedance.android.live.broadcast.preview.ui.chooseuser.viewbinder.UserTypeTitleViewHolder;
import com.bytedance.android.live.broadcast.preview.ui.chooseuser.viewbinder.UserViewBinder;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;

/* renamed from: X.0nUX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1440940nUX extends C849740XEz {
    public final String c;
    public final UserViewBinder d;
    public final C1441080nUl e;
    public final StatusViewBinder f;
    public final C1441100nUn g;

    public final void LLLLL() {
        List<?> list = this.a;
        Intrinsics.checkNotNullExpressionValue(list, "getItems(...)");
        int iIndexOf = CollectionsKt___CollectionsKt.indexOf((List<? extends C1441100nUn>) list, this.g);
        if (iIndexOf == -1) {
            ALogger.e(this.c, "noticeStatusViewItemChange error, can not find statusView");
        } else {
            notifyItemChanged(iIndexOf);
        }
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [X.0XF0, X.0nUl] */
    public C1440940nUX() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ChooseLimitUserAdapter[");
        sb.append(hashCode());
        sb.append(']');
        this.c = StringBuilderCache.release(sb);
        UserViewBinder userViewBinder = new UserViewBinder();
        this.d = userViewBinder;
        ?? r2 = new UserViewBinder() { // from class: X.0nUl
        };
        this.e = r2;
        StatusViewBinder statusViewBinder = new StatusViewBinder();
        this.f = statusViewBinder;
        this.g = new C1441100nUn();
        LLLLJI(C1441100nUn.class, statusViewBinder);
        LLLLJI(C1441220nUz.class, userViewBinder);
        LLLLJI(C953180anp.class, r2);
        LLLLJI(C791560Uud.class, new C0XF0<C791560Uud, UserTypeTitleViewHolder>() { // from class: X.0Uuc
            @Override // X.C0XF0
            public final RecyclerView.ViewHolder LIZLLL(LayoutInflater inflater, ViewGroup parent) throws Throwable {
                Intrinsics.checkNotNullParameter(inflater, "inflater");
                Intrinsics.checkNotNullParameter(parent, "parent");
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d4338, parent, false);
                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                return new UserTypeTitleViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
            }

            @Override // X.C0XF0
            public final void LIZIZ(RecyclerView.ViewHolder viewHolder, C791560Uud c791560Uud) {
                UserTypeTitleViewHolder holder = (UserTypeTitleViewHolder) viewHolder;
                C791560Uud item = c791560Uud;
                Intrinsics.checkNotNullParameter(holder, "holder");
                Intrinsics.checkNotNullParameter(item, "item");
                Object value = holder.a.getValue();
                Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
                ((TextView) value).setText(item.LIZ);
            }
        });
    }

    @Override // X.C849740XEz
    public final void setItems(List<?> items) {
        Intrinsics.checkNotNullParameter(items, "items");
        if (!items.isEmpty()) {
            TypeIntrinsics.asMutableList(items).add(this.g);
        }
        this.a = items;
    }
}
