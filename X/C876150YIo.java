package X;

import Y.ACListenerS58S0100000_21;
import android.view.View;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.model.Commodity;
import com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity;
import com.ss.android.ugc.aweme.search.mob.BaseSearchResultMobEvent;
import com.ss.android.ugc.aweme.search.mob.PhotoSearchMoreResultButtonShowEvent;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0YIo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C876150YIo extends C0YJO {
    public static final /* synthetic */ int y = 0;
    public final Function1<View, Unit> w;
    public boolean x;

    @Override // X.C0YJO, X.InterfaceC877010YLw
    public final void LJJIL() {
        H2(null);
        if (this.x) {
            PhotoSearchMoreResultButtonShowEvent photoSearchMoreResultButtonShowEvent = new PhotoSearchMoreResultButtonShowEvent(LJJJIL());
            x2(photoSearchMoreResultButtonShowEvent);
            photoSearchMoreResultButtonShowEvent.post();
        }
    }

    @Override // X.C0YJO
    public final void x2(BaseSearchResultMobEvent<?> event) {
        Object obj;
        String enterMethod;
        Object obj2;
        String searchKeyword;
        String currentSearchId;
        Object obj3;
        Commodity commodity;
        Map<String, Object> extraInfoMap;
        Commodity commodity2;
        Map<String, Object> extraInfoMap2;
        Commodity commodity3;
        Map<String, Object> extraInfoMap3;
        Commodity commodity4;
        Map<String, Object> extraInfoMap4;
        Intrinsics.checkNotNullParameter(event, "event");
        super.x2(event);
        SearchAggregateCommodity searchAggregateCommodity = this.p;
        Object obj4 = null;
        if (searchAggregateCommodity != null && (commodity4 = searchAggregateCommodity.getCommodity()) != null && (extraInfoMap4 = commodity4.getExtraInfoMap()) != null) {
            obj = extraInfoMap4.get("enter_from");
        } else {
            obj = null;
        }
        event.LJJIJIIJI(String.valueOf(obj));
        SearchAggregateCommodity searchAggregateCommodity2 = this.p;
        if (searchAggregateCommodity2 != null) {
            enterMethod = searchAggregateCommodity2.getEnterMethod();
        } else {
            enterMethod = null;
        }
        event.LJJJLZIJ(enterMethod);
        SearchAggregateCommodity searchAggregateCommodity3 = this.p;
        if (searchAggregateCommodity3 != null && (commodity3 = searchAggregateCommodity3.getCommodity()) != null && (extraInfoMap3 = commodity3.getExtraInfoMap()) != null) {
            obj2 = extraInfoMap3.get("search_entrance");
        } else {
            obj2 = null;
        }
        event.LJJI("search_entrance", String.valueOf(obj2));
        SearchAggregateCommodity searchAggregateCommodity4 = this.p;
        if (searchAggregateCommodity4 != null) {
            searchKeyword = searchAggregateCommodity4.getSearchKeyword();
        } else {
            searchKeyword = null;
        }
        event.LJJZ(searchKeyword);
        SearchAggregateCommodity searchAggregateCommodity5 = this.p;
        if (searchAggregateCommodity5 != null) {
            currentSearchId = searchAggregateCommodity5.getCurrentSearchId();
        } else {
            currentSearchId = null;
        }
        event.LJJLL(currentSearchId);
        event.LJJI("search_scene", "photo_search");
        SearchAggregateCommodity searchAggregateCommodity6 = this.p;
        if (searchAggregateCommodity6 != null && (commodity2 = searchAggregateCommodity6.getCommodity()) != null && (extraInfoMap2 = commodity2.getExtraInfoMap()) != null) {
            obj3 = extraInfoMap2.get("search_channel");
        } else {
            obj3 = null;
        }
        event.LJJI("search_channel", String.valueOf(obj3));
        SearchAggregateCommodity searchAggregateCommodity7 = this.p;
        if (searchAggregateCommodity7 != null && (commodity = searchAggregateCommodity7.getCommodity()) != null && (extraInfoMap = commodity.getExtraInfoMap()) != null) {
            obj4 = extraInfoMap.get("section_title");
        }
        event.LJJI("section_title", String.valueOf(obj4));
        event.LJJI("search_coord", String.valueOf(LJJJIL().LJJJJLI));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C876150YIo(View itemView, Function1<? super View, Unit> function1) {
        super(itemView, null, 254);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.w = function1;
    }

    @Override // X.C0YJO
    public final void s2(SearchAggregateCommodity searchAggregateCommodity, int i) {
        Object obj;
        int i2;
        Map<String, Object> extraInfoMap;
        Intrinsics.checkNotNullParameter(searchAggregateCommodity, "searchAggregateCommodity");
        this.p = searchAggregateCommodity;
        Commodity commodity = searchAggregateCommodity.getCommodity();
        if (commodity == null || (extraInfoMap = commodity.getExtraInfoMap()) == null || (obj = extraInfoMap.get("show_load_more_btn")) == null) {
            obj = Boolean.FALSE;
        }
        this.x = ((Boolean) obj).booleanValue();
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.pwa);
        if (this.x) {
            i2 = 0;
        } else {
            i2 = 8;
        }
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(i2);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS58S0100000_21(this, 23));
    }
}
