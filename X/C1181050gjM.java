package X;

import Y.AObjectS317S0100000_26;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.model.globaldoodle.PoiOptionStruct;
import com.ss.android.ugc.aweme.helper.ambient.PropertyManager;
import com.ss.android.ugc.aweme.search.utils.SearchTools;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import kotlin.Lazy;

/* renamed from: X.0gjM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public class C1181050gjM extends RecyclerView.ViewHolder {
    public static final /* synthetic */ int l = 0;
    public PoiOptionStruct a;
    public final DmtTextView b;
    public final View c;
    public final ViewGroup d;
    public int e;
    public int f;
    public final int g;
    public final int h;
    public final Drawable i;
    public final Drawable j;
    public C1181070gjO k;

    public static String h2(String str, boolean z) {
        if (C1020003s3.LIZIZ(str)) {
            str = Button.class.getName();
        }
        if (z) {
            Lazy lazy = SearchTools.LIZ;
            return SearchTools.LJIILJJIL(R.string.__res_0x7f1178c2, str);
        }
        Lazy lazy2 = SearchTools.LIZ;
        return SearchTools.LJIILJJIL(R.string.__res_0x7f1178ca, str);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C1181050gjM(ViewGroup viewGroup, final InterfaceC1181090gjQ interfaceC1181090gjQ, boolean z) {
        int i;
        int i2;
        int i3;
        AbstractC1177540gdh abstractC1177540gdh;
        PropertyManager propertyManager;
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(viewGroup.getContext());
        if (C1175930gb6.LIZ()) {
            if (z) {
                i = R.layout.__res_0x7f0d3061;
            } else {
                i = R.layout.__res_0x7f0d3062;
            }
        } else {
            i = R.layout.__res_0x7f0d3060;
        }
        super(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflaterFrom, i, viewGroup, false));
        this.f = 0;
        boolean zLIZ = C1175930gb6.LIZ();
        Context context = this.itemView.getContext();
        int i4 = R.color.TextPrimary;
        if (zLIZ) {
            i2 = R.color.__res_0x7f060156;
        } else {
            i2 = R.color.TextPrimary;
        }
        this.g = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, i2);
        this.h = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.itemView.getContext(), zLIZ ? i4 : R.color.__res_0x7f060198);
        Context context2 = this.itemView.getContext();
        int i5 = R.drawable.__res_0x7f0853ed;
        if (zLIZ) {
            i3 = R.drawable.__res_0x7f0853f0;
        } else {
            i3 = R.drawable.__res_0x7f0853ed;
        }
        this.i = ContextCompat.getDrawable(context2, i3);
        this.j = ContextCompat.getDrawable(this.itemView.getContext(), zLIZ ? R.drawable.__res_0x7f0853f4 : i5);
        this.k = null;
        DmtTextView dmtTextView = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.t1d);
        this.b = dmtTextView;
        this.c = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.io__res_0x7f0a3bea);
        this.d = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.t1e);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.itemView, new View.OnClickListener() { // from class: X.0gjN
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C1181050gjM c1181050gjM = this.a;
                InterfaceC1181090gjQ interfaceC1181090gjQ2 = interfaceC1181090gjQ;
                if (interfaceC1181090gjQ2 != null) {
                    interfaceC1181090gjQ2.LIZIZ(c1181050gjM.a);
                    PoiOptionStruct poiOptionStruct = c1181050gjM.a;
                    if (poiOptionStruct != null) {
                        if (Build.VERSION.SDK_INT >= 28) {
                            boolean z2 = poiOptionStruct.isSelected;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append(c1181050gjM.a.getName());
                            Lazy lazy = SearchTools.LIZ;
                            sb.append(SearchTools.LJIILIIL(R.string.__res_0x7f110c0b));
                            view.setAccessibilityPaneTitle(C1181050gjM.h2(StringBuilderCache.release(sb), z2));
                        } else {
                            boolean z3 = poiOptionStruct.isSelected;
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append(c1181050gjM.a.getName());
                            Lazy lazy2 = SearchTools.LIZ;
                            sb2.append(SearchTools.LJIILIIL(R.string.__res_0x7f110c0b));
                            view.announceForAccessibility(C1181050gjM.h2(StringBuilderCache.release(sb2), z3));
                        }
                    }
                    PoiOptionStruct poiOptionStruct2 = c1181050gjM.a;
                    int i6 = 0;
                    if (!C0YWQ.LIZ().getBoolean("search_resent_read_tip_click", false) && poiOptionStruct2.canShowDot()) {
                        C0YWQ.LIZ().storeBoolean("search_resent_read_tip_click", true);
                        View view2 = c1181050gjM.c;
                        PoiOptionStruct poiOptionStruct3 = c1181050gjM.a;
                        if (C0YWQ.LIZ().getBoolean("search_resent_read_tip_click", false) || !poiOptionStruct3.canShowDot()) {
                            i6 = 8;
                        }
                        view2.setVisibility(i6);
                        AwemePaasTargetUtilsKt.call(new AObjectS317S0100000_26(c1181050gjM, 6));
                        return;
                    }
                    return;
                }
                c1181050gjM.getClass();
            }
        });
        this.itemView.setAccessibilityDelegate(new View.AccessibilityDelegate() { // from class: X.0gjP
            @Override // android.view.View.AccessibilityDelegate
            public final void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfo accessibilityNodeInfo) {
                PoiOptionStruct poiOptionStruct;
                super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
                if (accessibilityNodeInfo != null && (poiOptionStruct = this.LIZ.a) != null) {
                    boolean z2 = poiOptionStruct.isSelected;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(this.LIZ.a.getName());
                    Lazy lazy = SearchTools.LIZ;
                    sb.append(SearchTools.LJIILIIL(R.string.__res_0x7f110c0b));
                    accessibilityNodeInfo.setContentDescription(C1181050gjM.h2(StringBuilderCache.release(sb), z2));
                }
            }
        });
        C1181070gjO c1181070gjO = this.k;
        if (c1181070gjO != null && (abstractC1177540gdh = c1181070gjO.LIZIZ) != null && (propertyManager = abstractC1177540gdh.h) != null) {
            propertyManager.fl1(c1181070gjO.LIZJ);
        }
        if (C0ZDO.LIZ(this.itemView.getContext())) {
            this.k = new C1181070gjO(dmtTextView);
        }
    }
}
