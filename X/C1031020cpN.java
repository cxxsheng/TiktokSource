package X;

import android.view.View;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.anniex.container.util.ResUtil;
import com.bytedance.android.ug.Log;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.favorites.exp.LVTheaterTabLargeFontExp;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cpN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1031020cpN extends RecyclerView.ViewHolder implements InterfaceC1031000cpL {

    /* renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ int f2823m = 0;
    public final Fragment a;
    public final RemoteImageView b;
    public final DmtTextView c;
    public final DmtTextView d;
    public final DmtTextView e;
    public final DmtTextView f;
    public final DmtTextView g;
    public final DmtTextView h;
    public final FrameLayout i;
    public final DmtTextView j;
    public C1031040cpP k;
    public final C1031030cpO l;

    @Override // X.InterfaceC1031000cpL
    public final void K1() {
        String strLIZJ;
        C1031040cpP c1031040cpP = this.k;
        if (c1031040cpP == null || (strLIZJ = c1031040cpP.LIZJ()) == null) {
            strLIZJ = "";
        }
        C1067770dme.LJFF(strLIZJ);
    }

    public final Map<String, String> h2() {
        String str;
        String strLJIILIIL;
        String strLIZLLL;
        String strLIZJ;
        String strLIZJ2;
        Integer numLJIIL;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("enter_from", "personal_homepage");
        C1031040cpP c1031040cpP = this.k;
        if (c1031040cpP != null && (numLJIIL = c1031040cpP.LJIIL()) != null && numLJIIL.intValue() == 17) {
            str = "playlet_card";
        } else {
            str = "ysz_detail_card";
        }
        linkedHashMap.put("cell_type", str);
        C1031040cpP c1031040cpP2 = this.k;
        String str2 = "";
        if (c1031040cpP2 == null || (strLJIILIIL = c1031040cpP2.LJIILIIL()) == null) {
            strLJIILIIL = "";
        }
        linkedHashMap.put("ysz_type", strLJIILIIL);
        C1031040cpP c1031040cpP3 = this.k;
        if (c1031040cpP3 == null || (strLIZLLL = c1031040cpP3.LIZLLL()) == null) {
            strLIZLLL = "";
        }
        linkedHashMap.put("ysz_name", strLIZLLL);
        C1031040cpP c1031040cpP4 = this.k;
        if (c1031040cpP4 == null || (strLIZJ = c1031040cpP4.LIZJ()) == null) {
            strLIZJ = "";
        }
        linkedHashMap.put("medium_id", strLIZJ);
        C1031040cpP c1031040cpP5 = this.k;
        if (c1031040cpP5 != null && (strLIZJ2 = c1031040cpP5.LIZJ()) != null) {
            str2 = strLIZJ2;
        }
        linkedHashMap.put("ysz_cid", str2);
        linkedHashMap.put("previous_page", "show_personal_collection");
        return linkedHashMap;
    }

    public static void i2(DmtTextView dmtTextView, float f) {
        boolean zLIZ = LVTheaterTabLargeFontExp.LIZ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("enable big font:");
        sb.append(zLIZ);
        Log.i("MediumCollectViewHolder", StringBuilderCache.release(sb));
        if (zLIZ) {
            if (dmtTextView != null) {
                dmtTextView.setTextSize(2, f);
            }
        } else {
            if (dmtTextView == null) {
                return;
            }
            ResUtil.INSTANCE.getClass();
            dmtTextView.setTextSize(0, ResUtil.LIZ(f));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v29, types: [X.0cpO] */
    public C1031020cpN(Fragment fragment, View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.a = fragment;
        this.b = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.cover);
        this.c = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.fc__res_0x7f0a2733);
        this.d = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.title);
        this.e = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.s_j_res_0x7f0a7e9a);
        this.f = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.count);
        this.g = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.xkx);
        this.h = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.cvs);
        this.i = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.cvm);
        this.j = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._0jr_res_0x7f0aacef);
        this.l = new ByteXGenericLifecycleObserver() { // from class: X.0cpO
            @Override // androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                if (event == Lifecycle.Event.ON_RESUME) {
                    contextResume();
                }
            }

            @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
            public final void contextResume() {
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam(this.a.h2());
                TrackerAttributionWrapper.mobClickHelperOnEventV3("collection_ip_cell_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.favorites.viewholder.MediumCollectViewHolder", "com.ss.android.ugc.aweme.favorites.viewholder.MediumCollectViewHolder$lifeCycleObserver$1", "contextResume", "()V", "0");
            }
        };
    }
}
