package X;

import androidx.fragment.app.FragmentActivity;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.dislike.model.DislikeDimension;
import com.ss.android.ugc.aweme.feed.detail_page_panel.dislike.RecommendPageDislikePanel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cqs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1031950cqs implements InterfaceC1031930cqq {
    public final FragmentActivity LIZ;
    public final Aweme LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final boolean LJFF;
    public final boolean LJI;
    public final List<DislikeDimension> LJII;
    public final List<String> LJIIIIZZ;
    public final RecommendPageDislikePanel LJIIIZ;
    public final C1031940cqr LJIIJ;
    public final HashMap<String, String> LJIIJJI;

    public C1031950cqs() {
        throw null;
    }

    @Override // X.InterfaceC1031930cqq
    public final void LIZ(C1031950cqs param, String dislikeReason, List<Integer> list) {
        Intrinsics.checkNotNullParameter(param, "param");
        Intrinsics.checkNotNullParameter(dislikeReason, "dislikeReason");
        this.LJIIJ.LIZ(param, dislikeReason, list);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1031950cqs)) {
            return false;
        }
        C1031950cqs c1031950cqs = (C1031950cqs) obj;
        if (!Intrinsics.areEqual(this.LIZ, c1031950cqs.LIZ) || !Intrinsics.areEqual(this.LIZIZ, c1031950cqs.LIZIZ) || !Intrinsics.areEqual(this.LIZJ, c1031950cqs.LIZJ) || !Intrinsics.areEqual(this.LIZLLL, c1031950cqs.LIZLLL) || !Intrinsics.areEqual(this.LJ, c1031950cqs.LJ) || this.LJFF != c1031950cqs.LJFF || this.LJI != c1031950cqs.LJI || !Intrinsics.areEqual(this.LJII, c1031950cqs.LJII) || !Intrinsics.areEqual(this.LJIIIIZZ, c1031950cqs.LJIIIIZZ) || !Intrinsics.areEqual(this.LJIIIZ, c1031950cqs.LJIIIZ)) {
            return false;
        }
        c1031950cqs.getClass();
        return Intrinsics.areEqual((Object) null, (Object) null) && Intrinsics.areEqual(this.LJIIJ, c1031950cqs.LJIIJ);
    }

    public final int hashCode() {
        int iHashCode = ((((((((((((((((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode()) * 31) + this.LIZLLL.hashCode()) * 31) + this.LJ.hashCode()) * 31) + (this.LJFF ? 1231 : 1237)) * 31) + (this.LJI ? 1231 : 1237)) * 31) + this.LJII.hashCode()) * 31) + this.LJIIIIZZ.hashCode()) * 31;
        RecommendPageDislikePanel recommendPageDislikePanel = this.LJIIIZ;
        return ((iHashCode + (recommendPageDislikePanel == null ? 0 : recommendPageDislikePanel.hashCode())) * 31 * 31) + this.LJIIJ.hashCode();
    }

    public final String toString() {
        return "RecommendPageDislikeParam(context=" + this.LIZ + ", aweme=" + this.LIZIZ + ", fromGroupID=" + this.LIZJ + ", eventType=" + this.LIZLLL + ", enterMethod=" + this.LJ + ", isC2Feed=" + this.LJFF + ", isInner=" + this.LJI + ", itemReasonAllList=" + this.LJII + ", reasonTextAllList=" + this.LJIIIIZZ + ", panel=" + this.LJIIIZ + ", panelView=" + ((Object) null) + ", listener=" + this.LJIIJ + ')';
    }

    public final Map<String, String> LIZIZ() {
        Object obj;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("req_from", "11");
        String aid = this.LIZIZ.getAid();
        if (aid == null) {
            aid = "";
        }
        linkedHashMap.put("aweme_id", aid);
        linkedHashMap.put("related_item_id", this.LIZJ);
        linkedHashMap.put("event_time", String.valueOf(System.currentTimeMillis()));
        boolean z = this.LJFF;
        String str = ProfileManager.VERSION;
        if (!z) {
            obj = "0";
        } else {
            obj = ProfileManager.VERSION;
        }
        linkedHashMap.put("enter_type", obj);
        if (!this.LJI) {
            str = "0";
        }
        linkedHashMap.put("list_type", str);
        return linkedHashMap;
    }

    public C1031950cqs(FragmentActivity context, Aweme aweme, String fromGroupID, String enterMethod, boolean z, List itemReasonAllList, int i) {
        boolean z2;
        ArrayList reasonTextAllList;
        C1031940cqr listener;
        if ((i & 32) != 0) {
            z2 = false;
        } else {
            z2 = true;
        }
        z = (i & 64) != 0 ? false : z;
        itemReasonAllList = (i & 128) != 0 ? new ArrayList() : itemReasonAllList;
        if ((i & 256) != 0) {
            reasonTextAllList = new ArrayList();
        } else {
            reasonTextAllList = null;
        }
        if ((i & 2048) != 0) {
            listener = new C1031940cqr();
        } else {
            listener = null;
        }
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(fromGroupID, "fromGroupID");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        Intrinsics.checkNotNullParameter(itemReasonAllList, "itemReasonAllList");
        Intrinsics.checkNotNullParameter(reasonTextAllList, "reasonTextAllList");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.LIZ = context;
        this.LIZIZ = aweme;
        this.LIZJ = fromGroupID;
        this.LIZLLL = "recommend_page";
        this.LJ = enterMethod;
        this.LJFF = z2;
        this.LJI = z;
        this.LJII = itemReasonAllList;
        this.LJIIIIZZ = reasonTextAllList;
        this.LJIIIZ = null;
        this.LJIIJ = listener;
        this.LJIIJJI = new HashMap<>();
        InterfaceC1031930cqq interfaceC1031930cqq = new InterfaceC1031930cqq() { // from class: X.0cqp
            @Override // X.InterfaceC1031930cqq
            public final void LIZ(C1031950cqs param, String dislikeReason, List<Integer> list) {
                Intrinsics.checkNotNullParameter(param, "param");
                Intrinsics.checkNotNullParameter(dislikeReason, "dislikeReason");
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.put("from_group_id", param.LIZJ);
                String aid = param.LIZIZ.getAid();
                String string = "";
                if (aid == null) {
                    aid = "";
                }
                linkedHashMap.put("group_id", aid);
                linkedHashMap.put("enter_from", param.LIZLLL);
                linkedHashMap.put("enter_method", param.LJ);
                linkedHashMap.putAll(param.LJIIJJI);
                String string2 = Integer.valueOf(((ArrayList) list).size()).toString();
                if (string2 == null) {
                    string2 = "0";
                }
                linkedHashMap.put("choose_num", string2);
                if (!list.isEmpty()) {
                    StringBuilder sb = new StringBuilder();
                    Iterator it = ((ArrayList) list).iterator();
                    while (it.hasNext()) {
                        int iIntValue = ((Number) it.next()).intValue();
                        if (sb.length() > 0) {
                            sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                        }
                        sb.append((String) CollectionsKt___CollectionsKt.getOrNull(param.LJIIIIZZ, iIntValue));
                    }
                    string = sb.toString();
                    Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                }
                linkedHashMap.put("dislike_reason", string);
                TrackerAttributionWrapper.mobClickHelperOnEventV3("recommend_disrelated_panel_close", linkedHashMap, "com.ss.android.ugc.aweme.feed.detail_page_panel.dislike.mob.RecommendPageDislikeMobHelper", "com.ss.android.ugc.aweme.feed.detail_page_panel.dislike.mob.RecommendPageDislikeMobHelper", "reportPanelClose", "(Lcom/ss/android/ugc/aweme/feed/detail_page_panel/dislike/RecommendPageDislikeParam;Ljava/util/List;)V", "0");
            }
        };
        listener.getClass();
        if (!listener.LIZ.contains(interfaceC1031930cqq)) {
            listener.LIZ.add(interfaceC1031930cqq);
        }
    }
}
