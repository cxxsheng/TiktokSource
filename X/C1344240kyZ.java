package X;

import Y.ACListenerS16S0201000_28;
import Y.ACallableS123S0200000_28;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.common.adapter.BaseAdapter;
import com.ss.android.ugc.aweme.search.PhotoTemplate;
import com.ss.android.ugc.aweme.search.mob.SearchResultShowMobEvent;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.Callable;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0kyZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1344240kyZ extends BaseAdapter<InterfaceC1344270kyc> {
    public String A;
    public final String z = "";
    public final boolean x = true;
    public final boolean y = true;

    @Override // com.ss.android.ugc.aweme.common.adapter.BaseAdapter
    public final void setData(List<InterfaceC1344270kyc> list) {
        super.setData(list);
        resetLoadMoreState();
    }

    @Override // X.AbstractC1334170kiK
    public final int LLLLIL(View view) {
        if (this.x) {
            return super.LLLLIL(view);
        }
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final RecyclerView.ViewHolder onCreateBasicViewHolder(ViewGroup viewGroup, int i) {
        C1344260kyb c1344260kyb = new C1344260kyb(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(viewGroup.getContext()), R.layout.__res_0x7f0d308d, viewGroup, false));
        c1344260kyb.g.setVisibility(8);
        return c1344260kyb;
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final void onBindBasicViewHolder(RecyclerView.ViewHolder viewHolder, final int i) {
        final C1344260kyb c1344260kyb = (C1344260kyb) viewHolder;
        final InterfaceC1344270kyc interfaceC1344270kyc = (InterfaceC1344270kyc) this.mItems.get(i);
        String str = this.z;
        final boolean z = this.y;
        c1344260kyb.f = str;
        c1344260kyb.e = interfaceC1344270kyc instanceof PhotoTemplate;
        c1344260kyb.a.setText(interfaceC1344270kyc.name());
        c1344260kyb.b.setText(interfaceC1344270kyc.desc());
        if (c1344260kyb.h != 1 && !c1344260kyb.e && interfaceC1344270kyc.isCombine()) {
            c1344260kyb.c.setText(R.string.__res_0x7f1178a0);
        } else {
            c1344260kyb.c.setText(String.format(Locale.ENGLISH, "%s人使用", C865630Xqo.LIZ(interfaceC1344270kyc.useCount())));
        }
        UrlModel urlModelIcon = interfaceC1344270kyc.icon();
        if (urlModelIcon != null) {
            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(urlModelIcon));
            lightenImageRequestBuilderLoad.into(c1344260kyb.d);
            lightenImageRequestBuilderLoad.display();
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c1344260kyb.itemView, new View.OnClickListener() { // from class: X.0kyY
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) throws JSONException {
                String str2;
                C1344260kyb c1344260kyb2 = c1344260kyb;
                boolean z2 = z;
                InterfaceC1344270kyc interfaceC1344270kyc2 = interfaceC1344270kyc;
                int i2 = i;
                if (z2) {
                    if (c1344260kyb2.h == 1) {
                        if (c1344260kyb2.e) {
                            str2 = "click_album";
                        } else {
                            str2 = "click_tool";
                        }
                    } else {
                        str2 = "click_info";
                    }
                    Task.call(new CallableC1347390l3e(c1344260kyb2, interfaceC1344270kyc2, i2, str2));
                    if (c1344260kyb2.h == 2 || c1344260kyb2.i != null) {
                        Task.call(new ACallableS123S0200000_28(c1344260kyb2, interfaceC1344270kyc2, 0));
                    }
                }
                if (!c1344260kyb2.e) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(interfaceC1344270kyc2.id());
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject.put("search_related", "prop");
                    } catch (JSONException e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.ada.vie.pro198", "lam59", "org/json/JSONException", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                    SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(c1344260kyb2.itemView.getContext(), "//stickers/detail");
                    smartRouteBuildRoute.withParam("extra_stickers", arrayList);
                    smartRouteBuildRoute.withParam("track_params", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                    smartRouteBuildRoute.withParam("extra_sticker_from", "reuse");
                    smartRouteBuildRoute.open();
                    return;
                }
                PhotoTemplate photoTemplate = (PhotoTemplate) interfaceC1344270kyc2;
                SmartRoute smartRouteBuildRoute2 = SmartRouter.buildRoute(c1344260kyb2.itemView.getContext(), "//movie/detail");
                smartRouteBuildRoute2.withParam("mv_id", photoTemplate.id());
                smartRouteBuildRoute2.withParam("enter_from", "general_search");
                smartRouteBuildRoute2.withParam("group_id", "");
                smartRouteBuildRoute2.withParam("mv_source", "page_anchor");
                smartRouteBuildRoute2.withParam("mv_type", photoTemplate.mvType());
                smartRouteBuildRoute2.open(10086);
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c1344260kyb.g, new ACListenerS16S0201000_28(c1344260kyb, interfaceC1344270kyc, i, 0));
        if (z && c1344260kyb.h == 1) {
            Task.call(new Callable() { // from class: X.0l3d
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    String str2;
                    String str3;
                    C1344260kyb c1344260kyb2 = c1344260kyb;
                    InterfaceC1344270kyc interfaceC1344270kyc2 = interfaceC1344270kyc;
                    int i2 = i;
                    c1344260kyb2.getClass();
                    SearchResultShowMobEvent searchResultShowMobEventLIZJ = C862750XmA.LIZJ(C1184410gom.LIZ(c1344260kyb2.itemView));
                    if (c1344260kyb2.h == 1) {
                        if (c1344260kyb2.e) {
                            str3 = "photo_album";
                        } else {
                            str3 = "photo_tool";
                        }
                        searchResultShowMobEventLIZJ.LJZ(str3);
                    }
                    if (c1344260kyb2.e) {
                        str2 = "album";
                    } else {
                        str2 = "tool";
                    }
                    searchResultShowMobEventLIZJ.LJLLJ(str2);
                    searchResultShowMobEventLIZJ.LJLLILLLL(interfaceC1344270kyc2.id());
                    searchResultShowMobEventLIZJ.LJLJLJ(interfaceC1344270kyc2.name());
                    searchResultShowMobEventLIZJ.LJLJL(Integer.valueOf(i2));
                    searchResultShowMobEventLIZJ.LJLI(c1344260kyb2.f);
                    C02JM.LIZ(c1344260kyb2.i);
                    searchResultShowMobEventLIZJ.post();
                    return null;
                }
            });
        }
        c1344260kyb.i = this.A;
    }
}
