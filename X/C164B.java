package X;

import X.C20646115js;
import X.C830980Wc1;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.cube.api.i.IPoiLynxKitDelegate;
import com.bytedance.locallife.dito.core.BaseDitoView;
import com.bytedance.locallife.poi.newdetail.widget.contentplayer.PoiContentPlayerAdapter$showTypeChangeListener$1;
import com.bytedance.locallife.poi.newdetail.widget.lynx.PoiSimpleLynxView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.poi.model.AlbumTabListModel;
import com.ss.android.ugc.aweme.poi.model.PoiPhoto;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS22S0102000_42;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.164B, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C164B extends RecyclerView.Adapter<AbstractC207579164o> {
    public final BaseDitoView<?> a;
    public final boolean b;
    public final int c;
    public final boolean d;
    public int e;
    public final int f;
    public final String g;
    public final String h;
    public final List<AlbumTabListModel> i;
    public final C0WEQ j;
    public int k;
    public int l;

    /* renamed from: m, reason: collision with root package name */
    public List<C20646115js> f4232m;
    public final int n;
    public String o;
    public int p;
    public final HashMap<Integer, WeakReference<AbstractC207579164o>> q;
    public List<Integer> r;
    public final HashMap<String, Object> s;

    /* renamed from: t, reason: collision with root package name */
    public final PoiContentPlayerAdapter$showTypeChangeListener$1 f4233t;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        List<C20646115js> list = this.f4232m;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    public final void LLLLIL(boolean z) {
        AnonymousClass1649 anonymousClass1649;
        PoiSimpleLynxView poiSimpleLynxView;
        String str;
        C165V c165v;
        for (Map.Entry<Integer, WeakReference<AbstractC207579164o>> entry : this.q.entrySet()) {
            AbstractC207579164o abstractC207579164o = entry.getValue().get();
            if ((abstractC207579164o instanceof C165V) && (c165v = (C165V) abstractC207579164o) != null) {
                c165v.h = z;
                c165v.r.setMute(z);
            }
            AbstractC207579164o abstractC207579164o2 = entry.getValue().get();
            if ((abstractC207579164o2 instanceof AnonymousClass1649) && (anonymousClass1649 = (AnonymousClass1649) abstractC207579164o2) != null && (poiSimpleLynxView = anonymousClass1649.g) != null) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("session_id", anonymousClass1649.e);
                if (z) {
                    str = ProfileManager.VERSION;
                } else {
                    str = "0";
                }
                jSONObject.put("muted_status", str);
                IPoiLynxKitDelegate delegate = poiSimpleLynxView.getDelegate();
                if (delegate != null) {
                    delegate.sendEvent("poi_header_content_muted_change_native", jSONObject);
                }
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        C20646115js c20646115js;
        AnonymousClass1645 anonymousClass1645LIZIZ;
        Integer numLIZIZ;
        C20646115js c20646115js2;
        AnonymousClass1645 anonymousClass1645LIZIZ2;
        List<PoiPhoto> listLIZLLL;
        PoiPhoto poiPhoto;
        List<C20646115js> list = this.f4232m;
        if (list != null && (c20646115js = list.get(i)) != null && (anonymousClass1645LIZIZ = c20646115js.LIZIZ()) != null && (numLIZIZ = anonymousClass1645LIZIZ.LIZIZ()) != null && numLIZIZ.intValue() == 0) {
            List<C20646115js> list2 = this.f4232m;
            if (list2 != null && (c20646115js2 = list2.get(i)) != null && (anonymousClass1645LIZIZ2 = c20646115js2.LIZIZ()) != null && (listLIZLLL = anonymousClass1645LIZIZ2.LIZLLL()) != null && (poiPhoto = listLIZLLL.get(0)) != null && poiPhoto.mediaType == 1) {
                return 1;
            }
            return 0;
        }
        return 2;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        AnonymousClass1649 anonymousClass1649;
        AbstractC207579164o holder = (AbstractC207579164o) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        this.q.put(Integer.valueOf(i), new WeakReference<>(holder));
        List<C20646115js> list = this.f4232m;
        if (list != null && i >= 0 && i < list.size()) {
            holder.h2(list.get(i), this.c, i, this.i, this.k, this.p);
            if ((holder instanceof AnonymousClass1649) && (anonymousClass1649 = (AnonymousClass1649) holder) != null) {
                String tabId = this.o;
                Intrinsics.checkNotNullParameter(tabId, "tabId");
                anonymousClass1649.f4231m = tabId;
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (i != 0) {
            if (i != 1) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d2d0b, parent, false);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "from(parent.context).inf…item_lynx, parent, false)");
                AnonymousClass1649 anonymousClass1649 = new AnonymousClass1649(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this.a, this.f, this.h, this.n);
                anonymousClass1649.b = this.j;
                return anonymousClass1649;
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d2d38, parent, false);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, "from(parent.context).inf…ead_video, parent, false)");
            C165V c165v = new C165V(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, this.b, this.e, this.f, this.g, null);
            c165v.b = this.j;
            return c165v;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d2d36, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3, "from(parent.context).inf…ead_image, parent, false)");
        C165M c165m = new C165M(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3, this.f4233t, this.r, this.c, this.d, this.e, this.f);
        c165m.b = this.j;
        return c165m;
    }

    /* JADX WARN: Type inference failed for: r0v8, types: [com.bytedance.locallife.poi.newdetail.widget.contentplayer.PoiContentPlayerAdapter$showTypeChangeListener$1] */
    public C164B(BaseDitoView ditoView, boolean z, int i, int i2, int i3, String poiEnterId, String sessionId, List subTabItemList, C0WEQ clickCallback) {
        Intrinsics.checkNotNullParameter(ditoView, "ditoView");
        Intrinsics.checkNotNullParameter(poiEnterId, "poiEnterId");
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(subTabItemList, "subTabItemList");
        Intrinsics.checkNotNullParameter(clickCallback, "clickCallback");
        this.a = ditoView;
        this.b = z;
        this.c = i;
        this.d = true;
        this.e = i2;
        this.f = i3;
        this.g = poiEnterId;
        this.h = sessionId;
        this.i = subTabItemList;
        this.j = clickCallback;
        this.k = i2;
        this.n = i2;
        this.o = "";
        this.p = 1;
        this.q = new HashMap<>();
        this.s = new HashMap<>();
        this.f4233t = new C165Q() { // from class: com.bytedance.locallife.poi.newdetail.widget.contentplayer.PoiContentPlayerAdapter$showTypeChangeListener$1
            @Override // X.C165Q
            public final void LIZ(int i4, int i5) {
                Integer numValueOf;
                if (i4 >= 0) {
                    List<C20646115js> list = this.LIZ.f4232m;
                    if (list != null) {
                        numValueOf = Integer.valueOf(list.size());
                    } else {
                        numValueOf = null;
                    }
                    Intrinsics.checkNotNull(numValueOf);
                    if (i4 < numValueOf.intValue()) {
                        List<Integer> list2 = this.LIZ.r;
                        if (list2 != null && list2.get(i4).intValue() == i5) {
                            return;
                        }
                        C830980Wc1.LIZIZ(0L, new ALambdaS22S0102000_42(this.LIZ, i4, i5, 0));
                    }
                }
            }
        };
    }
}
