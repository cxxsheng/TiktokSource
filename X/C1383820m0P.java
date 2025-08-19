package X;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.friends.model.SugMonitorBean;
import com.ss.android.ugc.aweme.friends.model.SummonFriendItem;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.ALambdaS908S0100000_24;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0m0P, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1383820m0P extends RecyclerView.Adapter<C1383790m0M<User>> {
    public List<? extends User> a;
    public List<? extends SummonFriendItem> b;
    public InterfaceC1383870m0U d;
    public User e;
    public boolean g;
    public String c = "";
    public String f = String.valueOf(System.currentTimeMillis());

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        int size;
        List<? extends User> list = this.a;
        int size2 = 0;
        if (list != null) {
            size = list.size();
        } else {
            size = 0;
        }
        List<? extends SummonFriendItem> list2 = this.b;
        if (list2 != null) {
            size2 = list2.size();
        }
        return size + size2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewAttachedToWindow(RecyclerView.ViewHolder viewHolder) {
        C1383810m0O c1383810m0O;
        User user;
        C1383790m0M holder = (C1383790m0M) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewAttachedToWindow(holder);
        if ((holder instanceof C1383810m0O) && (c1383810m0O = (C1383810m0O) holder) != null && (user = c1383810m0O.f) != null) {
            C1383820m0P c1383820m0P = c1383810m0O.h;
            C1383850m0S.LIZ(0, c1383810m0O.getAdapterPosition() + 1, user, c1383820m0P.c);
            String keyword = c1383820m0P.c;
            SugMonitorBean sugMonitorBean = c1383810m0O.g;
            Intrinsics.checkNotNullParameter(keyword, "keyword");
            if (sugMonitorBean != null) {
                String uid = user.getUid();
                if (uid == null) {
                    uid = "";
                }
                Map<String, Set<String>> map = C2046407tD.LIZ;
                LinkedHashMap linkedHashMap = (LinkedHashMap) map;
                Set set = (Set) linkedHashMap.get(keyword);
                if (set == null || !set.contains(uid)) {
                    CreativeMonitorExperiment.LJII("trending_words_show", new ALambdaS908S0100000_24(sugMonitorBean, 651));
                    Object linkedHashSet = linkedHashMap.get(keyword);
                    if (linkedHashSet == null) {
                        linkedHashSet = new LinkedHashSet();
                    }
                    map.put(keyword, linkedHashSet);
                    Set set2 = (Set) ((LinkedHashMap) map).get(keyword);
                    if (set2 != null) {
                        set2.add(uid);
                    }
                }
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d1db9, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return new C1383810m0O(this, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        int size;
        C1383810m0O c1383810m0O;
        C1383810m0O c1383810m0O2;
        TextView textView;
        C1383810m0O c1383810m0O3;
        TextView textView2;
        C1383810m0O c1383810m0O4;
        C1383810m0O c1383810m0O5;
        C1383790m0M holder = (C1383790m0M) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        boolean z = holder instanceof C1383810m0O;
        if (z && (c1383810m0O5 = (C1383810m0O) holder) != null) {
            c1383810m0O5.e = this.e;
        }
        List<? extends User> list = this.a;
        if (list != null) {
            size = list.size();
        } else {
            size = 0;
        }
        if (i < size) {
            List<? extends User> list2 = this.a;
            if (list2 != null && z && (c1383810m0O4 = (C1383810m0O) holder) != null) {
                User user = list2.get(i);
                Intrinsics.checkNotNullParameter(user, "user");
                c1383810m0O4.g = null;
                c1383810m0O4.i2(user);
            }
        } else {
            List<? extends SummonFriendItem> list3 = this.b;
            if (list3 != null && z && (c1383810m0O = (C1383810m0O) holder) != null) {
                SummonFriendItem data = list3.get(i - size);
                Intrinsics.checkNotNullParameter(data, "data");
                c1383810m0O.g = data.sugMonitorBean;
                User user2 = data.getUser();
                if (user2 != null) {
                    c1383810m0O.i2(user2);
                }
            }
        }
        if (this.g) {
            if (z && (c1383810m0O3 = (C1383810m0O) holder) != null && (textView2 = c1383810m0O3.d) != null) {
                textView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(textView2.getResources(), R.color.TextReverse));
                return;
            }
            return;
        }
        if (!z || (c1383810m0O2 = (C1383810m0O) holder) == null || (textView = c1383810m0O2.d) == null) {
            return;
        }
        textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(textView.getResources(), R.color.ConstTextInverse));
    }
}
