package X;

import Y.ACListenerS18S0200000_4;
import Y.ACListenerS6S1201000_6;
import android.content.Context;
import android.content.res.Resources;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.search.impl.search.viewmodel.LiveSearchIntermediateViewModel;
import com.bytedance.android.livesdk.LiveAccessibilityHelper;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0B6O, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0B6O extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public final List<C288140BAz> a;
    public String b;
    public String c;
    public C08TT d;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return ((ArrayList) this.a).size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        return ((C288140BAz) ((ArrayList) this.a).get(i)).LIZLLL() ? 1 : 0;
    }

    public C0B6O(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.a = new ArrayList();
        this.b = "";
        this.c = "";
        ViewModelProviders.of(activity).get(LiveSearchIntermediateViewModel.class);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewAttachedToWindow(RecyclerView.ViewHolder holder) {
        Map<String, String> mapLIZIZ;
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewAttachedToWindow(holder);
        if (holder instanceof C0B6M) {
            C0B6M c0b6m = (C0B6M) holder;
            c0b6m.getClass();
            String keyword = c0b6m.f;
            String rid = c0b6m.d;
            C288140BAz c288140BAz = c0b6m.c;
            if (c288140BAz != null) {
                mapLIZIZ = c288140BAz.LIZIZ();
            } else {
                mapLIZIZ = null;
            }
            Intrinsics.checkNotNullParameter(keyword, "keyword");
            Intrinsics.checkNotNullParameter(rid, "rid");
            HashMap map = new HashMap();
            map.put("raw_query", keyword);
            map.put("query_id", rid);
            map.put("search_position", "live_square");
            map.put("word_source", "sug");
            map.put("rank", GeckoXAdapter.INVALID_BUCKET_ID);
            if (mapLIZIZ != null) {
                map.putAll(mapLIZIZ);
            }
            C2359291HGy.LIZLLL().sendLogWithPrefixCheck("trending_words_show", false, map, new Object[0]);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (i == 1) {
            int i2 = C0B4F.b;
            return C0B4G.LIZ(parent, this.d);
        }
        int i3 = C0B6M.g;
        C08TT c08tt = this.d;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d414a, parent, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return new C0B6M(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, c08tt);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder holder, int i) throws Resources.NotFoundException {
        SpannableString spannableString;
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (getItemViewType(i) == 1) {
            ((C0B4F) holder).h2((C288140BAz) ((ArrayList) this.a).get(i), this.b, i, new C0B4H() { // from class: X.0B6P
                @Override // X.C0B4H
                public final void LIZ(int i2) {
                    if (i2 > 0 && i2 < ((ArrayList) this.LIZ.a).size()) {
                        ((ArrayList) this.LIZ.a).remove(i2);
                    }
                    this.LIZ.notifyItemRemoved(i2);
                }
            });
            return;
        }
        C0B6M c0b6m = (C0B6M) holder;
        C288140BAz c288140BAz = (C288140BAz) ((ArrayList) this.a).get(i);
        String requestId = this.b;
        String keyword = this.c;
        c0b6m.getClass();
        Intrinsics.checkNotNullParameter(requestId, "requestId");
        Intrinsics.checkNotNullParameter(keyword, "keyword");
        if (c288140BAz == null) {
            return;
        }
        c0b6m.c = c288140BAz;
        c0b6m.d = requestId;
        Context context = c0b6m.itemView.getContext();
        String strLIZ = c288140BAz.LIZ();
        List<C0B6Q> listLIZJ = c288140BAz.LIZJ();
        if (listLIZJ == null) {
            listLIZJ = new ArrayList<>();
        }
        if (strLIZ == null) {
            strLIZ = "";
        }
        if (context != null && !TextUtils.isEmpty(strLIZ) && !CollectionUtils.isEmpty(listLIZJ)) {
            spannableString = new SpannableString(strLIZ);
            for (C0B6Q c0b6q : listLIZJ) {
                if (c0b6q != null) {
                    int iLIZ = c0b6q.LIZ();
                    int iLIZIZ = c0b6q.LIZIZ() + 1;
                    int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(context.getResources(), R.color.__res_0x7f06226f);
                    int iMax = Math.max(0, iLIZ);
                    if (!TextUtils.isEmpty(spannableString) && iMax <= iLIZIZ && iMax < spannableString.length() && iLIZIZ <= spannableString.length()) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new ForegroundColorSpan(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor), iMax, iLIZIZ, 17);
                    }
                }
            }
        } else {
            spannableString = new SpannableString(strLIZ);
        }
        TextView textView = c0b6m.b;
        if (textView != null) {
            textView.setText(spannableString);
        }
        if (!c288140BAz.LJ) {
            c288140BAz.LJ = true;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c0b6m.itemView, new ACListenerS6S1201000_6(c0b6m, i, c288140BAz, requestId, 1));
        View view = c0b6m.e;
        if (view != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS18S0200000_4(c0b6m, c288140BAz, 366));
        }
        c0b6m.f = keyword;
        LiveAccessibilityHelper.LIZ(c0b6m.e, C1621630sBy.LJJIII(R.string.__res_0x7f118db6));
    }

    public final void LLLLIL(String rid, String keyword, List list) {
        Intrinsics.checkNotNullParameter(list, "list");
        Intrinsics.checkNotNullParameter(rid, "rid");
        Intrinsics.checkNotNullParameter(keyword, "keyword");
        ((ArrayList) this.a).clear();
        ((ArrayList) this.a).addAll(list);
        this.b = rid;
        this.c = keyword;
    }
}
