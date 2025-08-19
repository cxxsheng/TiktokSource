package X;

import X.C20646215jt;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.cube.api.i.IPoiLynxKitDelegate;
import com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.commercialize.utils.AwemeAdRankUtilsKt;
import com.ss.android.ugc.aweme.newdetail.widget.contentplayer.PoiContentPlayerAdapter$showTypeChangeListener$1;
import com.ss.android.ugc.aweme.newdetail.widget.lynx.PoiSimpleLynxView;
import com.ss.android.ugc.aweme.poi.model.AlbumTabListModel;
import com.ss.android.ugc.aweme.poi.model.PoiPhoto;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS22S0102000_42;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.1646, reason: invalid class name */
/* loaded from: classes38.dex */
public final class AnonymousClass1646 extends RecyclerView.Adapter<C164E> {
    public final BaseDitoView<?> a;
    public final boolean b;
    public final int c;
    public final boolean d;
    public int e;
    public final int f;
    public final String g;
    public final String h;
    public final List<AlbumTabListModel> i;
    public final InterfaceC550150Lb8 j;
    public int k;
    public int l;

    /* renamed from: m, reason: collision with root package name */
    public List<C20646215jt> f4229m;
    public final int n;
    public String o;
    public int p;
    public final HashMap<Integer, WeakReference<C164E>> q;
    public List<Integer> r;
    public final HashMap<String, Object> s;

    /* renamed from: t, reason: collision with root package name */
    public final PoiContentPlayerAdapter$showTypeChangeListener$1 f4230t;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        List<C20646215jt> list = this.f4229m;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    public final void LLLLIL(boolean z) {
        AnonymousClass1642 anonymousClass1642;
        PoiSimpleLynxView poiSimpleLynxView;
        String str;
        C165U c165u;
        for (Map.Entry<Integer, WeakReference<C164E>> entry : this.q.entrySet()) {
            C164E c164e = entry.getValue().get();
            if ((c164e instanceof C165U) && (c165u = (C165U) c164e) != null) {
                c165u.h = z;
                c165u.f4241t.setMute(z);
            }
            C164E c164e2 = entry.getValue().get();
            if ((c164e2 instanceof AnonymousClass1642) && (anonymousClass1642 = (AnonymousClass1642) c164e2) != null && (poiSimpleLynxView = anonymousClass1642.g) != null) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("session_id", anonymousClass1642.e);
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
        C20646215jt c20646215jt;
        AnonymousClass1644 anonymousClass1644LIZIZ;
        Integer numLIZIZ;
        C20646215jt c20646215jt2;
        AnonymousClass1644 anonymousClass1644LIZIZ2;
        List<PoiPhoto> listLIZLLL;
        PoiPhoto poiPhoto;
        List<C20646215jt> list = this.f4229m;
        if (list != null && (c20646215jt = list.get(i)) != null && (anonymousClass1644LIZIZ = c20646215jt.LIZIZ()) != null && (numLIZIZ = anonymousClass1644LIZIZ.LIZIZ()) != null && numLIZIZ.intValue() == 0) {
            List<C20646215jt> list2 = this.f4229m;
            if (list2 != null && (c20646215jt2 = list2.get(i)) != null && (anonymousClass1644LIZIZ2 = c20646215jt2.LIZIZ()) != null && (listLIZLLL = anonymousClass1644LIZIZ2.LIZLLL()) != null && (poiPhoto = listLIZLLL.get(0)) != null && poiPhoto.mediaType == 1) {
                return 1;
            }
            return 0;
        }
        return 2;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) throws JSONException {
        AnonymousClass1642 anonymousClass1642;
        C164E holder = (C164E) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        this.q.put(Integer.valueOf(i), new WeakReference<>(holder));
        List<C20646215jt> list = this.f4229m;
        if (list != null && i >= 0 && i < list.size()) {
            holder.h2(list.get(i), this.c, i, this.i, this.k, this.p);
            if ((holder instanceof AnonymousClass1642) && (anonymousClass1642 = (AnonymousClass1642) holder) != null) {
                anonymousClass1642.s2(this.o);
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (i != 0) {
            if (i != 1) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d289e, parent, false);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
                AnonymousClass1642 anonymousClass1642 = new AnonymousClass1642(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this.a, this.f, this.h, this.n);
                anonymousClass1642.b = this.j;
                return anonymousClass1642;
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d2949, parent, false);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, "inflate(...)");
            C165U c165u = new C165U(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, this.b, this.e, this.f, this.g, null);
            c165u.b = this.j;
            return c165u;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d2947, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3, "inflate(...)");
        C165N c165n = new C165N(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3, this.f4230t, this.r, this.c, this.d, this.e, this.f);
        c165n.b = this.j;
        return c165n;
    }

    /* JADX WARN: Type inference failed for: r0v8, types: [com.ss.android.ugc.aweme.newdetail.widget.contentplayer.PoiContentPlayerAdapter$showTypeChangeListener$1] */
    public AnonymousClass1646(BaseDitoView ditoView, int i, int i2, int i3, String poiEnterId, String sessionId, List subTabItemList, InterfaceC550150Lb8 clickCallback) {
        Intrinsics.checkNotNullParameter(ditoView, "ditoView");
        Intrinsics.checkNotNullParameter(poiEnterId, "poiEnterId");
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(subTabItemList, "subTabItemList");
        Intrinsics.checkNotNullParameter(clickCallback, "clickCallback");
        this.a = ditoView;
        this.b = true;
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
        this.f4230t = new C165R() { // from class: com.ss.android.ugc.aweme.newdetail.widget.contentplayer.PoiContentPlayerAdapter$showTypeChangeListener$1
            @Override // X.C165R
            public final void LIZ(int i4, int i5) {
                Integer numValueOf;
                if (i4 >= 0) {
                    List<C20646215jt> list = this.LIZ.f4229m;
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
                        AwemeAdRankUtilsKt.runOnUIThread(new ALambdaS22S0102000_42(this.LIZ, i4, i5, 1));
                    }
                }
            }
        };
    }
}
