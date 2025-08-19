package X;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Q9H, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0Q9H extends AbstractC669830Q9a {
    public final IRoom a;
    public final CopyOnWriteArrayList<C666310Py6> b = new CopyOnWriteArrayList<>();
    public final TransmitHandler c;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.b.size();
    }

    public C0Q9H(IRoom iRoom) {
        this.a = iRoom;
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "LinkmicSubtitleAdapter_<init>_mH");
        this.c = transmitHandler;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        if (i != 0) {
            if (!Intrinsics.areEqual(this.b.get(i).LIZIZ, this.b.get(i - 1).LIZIZ)) {
                return 2;
            }
        }
        return 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder holder, int i) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (holder instanceof C669950Q9m) {
            C666310Py6 c666310Py6 = this.b.get(i);
            Intrinsics.checkNotNullExpressionValue(c666310Py6, "get(...)");
            C666310Py6 subtitleItem = c666310Py6;
            holder.getClass();
            Intrinsics.checkNotNullParameter(subtitleItem, "subtitleItem");
            IBaseUser iBaseUser = subtitleItem.LIZ;
            if (iBaseUser != null) {
                iBaseUser.getRemarkNameOrRealNickName();
            }
            throw null;
        }
        if (holder instanceof C0Q9V) {
            C0Q9V c0q9v = (C0Q9V) holder;
            C666310Py6 c666310Py62 = this.b.get(i);
            Intrinsics.checkNotNullExpressionValue(c666310Py62, "get(...)");
            C666310Py6 subtitleItem2 = c666310Py62;
            c0q9v.getClass();
            Intrinsics.checkNotNullParameter(subtitleItem2, "subtitleItem");
            c0q9v.a.setText(subtitleItem2.LIZJ);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("viewType=");
        sb.append(i);
        ALogger.d("hjl-test", StringBuilderCache.release(sb));
        if (i == 2) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d3ce1, parent, false);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
            return new C0Q9V(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d3ce0, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, "inflate(...)");
        return new C0Q9V(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2);
    }

    public final void LLLLIL(final C0Q9R<Boolean> isNameScrolling, final C0Q9R<Boolean> isSubtitleScrolling, final int i) {
        Intrinsics.checkNotNullParameter(isNameScrolling, "isNameScrolling");
        Intrinsics.checkNotNullParameter(isSubtitleScrolling, "isSubtitleScrolling");
        Boolean bool = Boolean.FALSE;
        if (Intrinsics.areEqual(isNameScrolling.LIZ(bool), bool) && Intrinsics.areEqual(isSubtitleScrolling.LIZ(bool), bool)) {
            QmiHandler.removeCallbacksAndMessages2(this.c, null);
            notifyItemChanged(i);
        } else {
            QmiHandler.removeCallbacksAndMessages2(this.c, null);
            this.c.postDelayed(new Runnable() { // from class: X.0Q9W
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.LLLLIL(isNameScrolling, isSubtitleScrolling, i);
                }
            }, 100L);
        }
    }

    public final void LLLLJI(final C0Q9R<Boolean> isNameScrolling, final C0Q9R<Boolean> isSubtitleScrolling, final C666310Py6 subtitleItem) {
        Intrinsics.checkNotNullParameter(isNameScrolling, "isNameScrolling");
        Intrinsics.checkNotNullParameter(isSubtitleScrolling, "isSubtitleScrolling");
        Intrinsics.checkNotNullParameter(subtitleItem, "subtitleItem");
        Boolean bool = Boolean.FALSE;
        if (Intrinsics.areEqual(isNameScrolling.LIZ(bool), bool) && Intrinsics.areEqual(isSubtitleScrolling.LIZ(bool), bool)) {
            QmiHandler.removeCallbacksAndMessages2(this.c, null);
            this.b.add(subtitleItem);
            notifyItemInserted(this.b.size() - 1);
        } else {
            QmiHandler.removeCallbacksAndMessages2(this.c, null);
            this.c.postDelayed(new Runnable() { // from class: X.0Q9Q
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.LLLLJI(isNameScrolling, isSubtitleScrolling, subtitleItem);
                }
            }, 100L);
        }
    }
}
