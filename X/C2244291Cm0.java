package X;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.framework.services.dyext.ServiceManagerExt;
import com.ss.android.ugc.aweme.friends.model.SugMonitorBean;
import com.ss.android.ugc.aweme.friends.model.SummonFriendItem;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.services.IExternalService;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.1Cm0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2244291Cm0 extends AbstractC1334170kiK {
    public InterfaceC2244221Clt A;
    public String B;
    public int v;
    public List<? extends IMUser> w;
    public List<? extends SummonFriendItem> x;
    public String y = "";
    public int z = -1;
    public String C = String.valueOf(System.currentTimeMillis());
    public final C2244281Clz D = new C2244281Clz(this);

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final int getBasicItemCount() {
        int size;
        List<? extends IMUser> list = this.w;
        int size2 = 0;
        if (list != null) {
            size = list.size();
        } else {
            size = 0;
        }
        List<? extends SummonFriendItem> list2 = this.x;
        if (list2 != null) {
            size2 = list2.size();
        }
        return size + size2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC1334170kiK, androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewAttachedToWindow(RecyclerView.ViewHolder holder) {
        C2244301Cm1 c2244301Cm1;
        User user;
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewAttachedToWindow(holder);
        if ((holder instanceof C2244301Cm1) && (c2244301Cm1 = (C2244301Cm1) holder) != null && (user = c2244301Cm1.f4664m) != null) {
            C2244291Cm0 c2244291Cm0 = c2244301Cm1.s;
            C2239541CeL.LIZ(user, c2244291Cm0.v, c2244301Cm1.j, c2244301Cm1.getAdapterPosition() + 1, c2244291Cm0.D.LIZ());
            String keyword = c2244301Cm1.j;
            SugMonitorBean sugMonitorBean = c2244301Cm1.p;
            Intrinsics.checkNotNullParameter(keyword, "keyword");
            if (sugMonitorBean != null) {
                String uid = user.getUid();
                if (uid == null) {
                    uid = "";
                }
                Map<String, Set<String>> map = C2032907r2.LIZ;
                LinkedHashMap linkedHashMap = (LinkedHashMap) map;
                Set set = (Set) linkedHashMap.get(keyword);
                if (set == null || !set.contains(uid)) {
                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                    eventMapBuilderNewBuilder.appendParam("words_source", "mention_sug");
                    eventMapBuilderNewBuilder.appendParam("search_position", "publish");
                    eventMapBuilderNewBuilder.appendParam("impr_id", sugMonitorBean.getImprId());
                    eventMapBuilderNewBuilder.appendParam("query_id", sugMonitorBean.getQueryId());
                    eventMapBuilderNewBuilder.appendParam("raw_query", sugMonitorBean.getRawQuery());
                    eventMapBuilderNewBuilder.appendParam("sug_session_id", sugMonitorBean.getSugSessionId());
                    eventMapBuilderNewBuilder.appendParam("group_id", sugMonitorBean.getGroupId());
                    eventMapBuilderNewBuilder.appendParam("words_content", sugMonitorBean.getWordContent());
                    eventMapBuilderNewBuilder.appendParam("words_position", sugMonitorBean.getWordPosition());
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("trending_words_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.friends.adapter.AtFriendViewMobHelper", "com.ss.android.ugc.aweme.friends.adapter.AtFriendViewMobHelper", "sendSearchTrendingWordsShow", "(Lcom/ss/android/ugc/aweme/friends/model/SugMonitorBean;)V", "0");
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

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final RecyclerView.ViewHolder onCreateBasicViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        int i2 = this.v;
        if (i2 != 1) {
            int i3 = R.layout.__res_0x7f0d1db8;
            if (i2 != 2) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d1db8, parent, false);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
                return new C2244301Cm1(this, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this);
            }
            if (((IExternalService) ServiceManagerExt.asyncService(Reflection.getOrCreateKotlinClass(IExternalService.class)).ensureReady()).configService().avsettingsConfig().enableEditPageTitleEntry()) {
                i3 = R.layout.__res_0x7f0d1dbb;
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), i3, parent, false);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, "inflate(...)");
            return new C2244301Cm1(this, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, this);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d1dba, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3, "inflate(...)");
        return new C2244301Cm1(this, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3, this);
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x01a4  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x01a7 A[PHI: r4
      0x01a7: PHI (r4v9 java.lang.String) = (r4v7 java.lang.String), (r4v11 java.lang.String) binds: [B:62:0x01a5, B:60:0x01a2] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onBindBasicViewHolder(androidx.recyclerview.widget.RecyclerView.ViewHolder r17, int r18) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 852
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2244291Cm0.onBindBasicViewHolder(androidx.recyclerview.widget.RecyclerView$ViewHolder, int):void");
    }
}
