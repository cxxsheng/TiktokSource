package X;

import Y.ACListenerS29S1100000_2;
import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.content.res.ColorStateList;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.legacy.StatusBarUtils;
import com.bytedance.android.ec.core.plugin.PluginResourcesKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.05QU, reason: invalid class name */
/* loaded from: classes23.dex */
public final class C05QU {
    public FrameLayout LIZ;
    public InterfaceC1253804of LIZIZ;
    public View.OnClickListener LIZJ;
    public final Map<Integer, String> LIZLLL = new HashMap();
    public final Map<Integer, String> LJ = new HashMap();
    public final Map<String, Integer> LJFF = new HashMap();
    public List<String> LJI = CollectionsKt__CollectionsKt.emptyList();
    public final List<TextView> LJII = new ArrayList();
    public View LJIIIIZZ;
    public View LJIIIZ;

    public final void LIZJ(int i) {
        Object obj = ((HashMap) this.LIZLLL).get(Integer.valueOf(i));
        if (obj != null) {
            Iterator<String> it = this.LJI.iterator();
            int i2 = 0;
            while (it.hasNext()) {
                if (Intrinsics.areEqual(it.next(), obj)) {
                    if (i2 >= 0 && i2 < ((ArrayList) this.LJII).size()) {
                        Object indicatorSelected = ((ArrayList) this.LJII).get(i2);
                        Intrinsics.checkNotNullParameter(indicatorSelected, "indicatorSelected");
                        Iterator it2 = ((ArrayList) this.LJII).iterator();
                        while (it2.hasNext()) {
                            TextView textView = (TextView) it2.next();
                            textView.setSelected(Intrinsics.areEqual(indicatorSelected, textView));
                        }
                        return;
                    }
                    return;
                }
                i2++;
            }
        }
    }

    public final void LIZIZ(List<C05QV> galleryMediaModelGroupList) {
        Intrinsics.checkNotNullParameter(galleryMediaModelGroupList, "galleryMediaModelGroupList");
        ((HashMap) this.LIZLLL).clear();
        ((HashMap) this.LJFF).clear();
        ((HashMap) this.LJ).clear();
        int size = 0;
        for (C05QV c05qv : galleryMediaModelGroupList) {
            Iterator<T> it = c05qv.LIZIZ.iterator();
            int i = 0;
            while (it.hasNext()) {
                int i2 = i + 1;
                it.next();
                int i3 = i + size;
                ((HashMap) this.LIZLLL).put(Integer.valueOf(i3), c05qv.LIZ);
                ((HashMap) this.LJ).put(Integer.valueOf(i3), c05qv.LIZJ);
                i = i2;
            }
            Integer numValueOf = Integer.valueOf(size);
            ((HashMap) this.LJFF).put(c05qv.LIZ, numValueOf);
            size += c05qv.LIZIZ.size();
        }
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(galleryMediaModelGroupList, 10));
        Iterator<T> it2 = galleryMediaModelGroupList.iterator();
        while (it2.hasNext()) {
            arrayList.add(((C05QV) it2.next()).LIZ);
        }
        this.LJI = arrayList;
    }

    public final void LIZ(ViewGroup root) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        Context context;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        Intrinsics.checkNotNullParameter(root, "root");
        ((ArrayList) this.LJII).clear();
        Context context2 = root.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        View viewInflate = PluginResourcesKt.inflate(context2, R.layout.__res_0x7f0d0cd0, root, true);
        Intrinsics.checkNotNull(viewInflate, "null cannot be cast to non-null type android.widget.FrameLayout");
        FrameLayout frameLayout = (FrameLayout) viewInflate;
        this.LIZ = frameLayout;
        ViewGroup viewGroup = null;
        if (frameLayout != null && (context = frameLayout.getContext()) != null) {
            int statusBarHeight = StatusBarUtils.getStatusBarHeight(context);
            FrameLayout frameLayout2 = this.LIZ;
            if (frameLayout2 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(frameLayout2, R.id.ib1)) != null) {
                ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.getLayoutParams();
                if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                    marginLayoutParams.topMargin = statusBarHeight;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, marginLayoutParams);
                }
            }
        }
        FrameLayout frameLayout3 = this.LIZ;
        if (frameLayout3 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(frameLayout3, R.id.iv_close);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        this.LJIIIZ = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS40S0100000_2(this, 861));
        }
        if (this.LJI.size() <= 1) {
            return;
        }
        FrameLayout frameLayout4 = this.LIZ;
        if (frameLayout4 != null && (viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(frameLayout4, R.id.xjh)) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroup);
        }
        final int i = 0;
        for (String type : this.LJI) {
            int i2 = i + 1;
            final TextView textView = new TextView(root.getContext());
            C320370CaO.LIZ.getClass();
            Intrinsics.checkNotNullParameter(type, "type");
            String str = (String) ((LinkedHashMap) C320370CaO.LIZJ).get(type);
            if (str == null) {
                str = "";
            }
            if (str.length() != 0) {
                textView.setBackgroundResource(R.drawable.__res_0x7f081106);
                textView.setPadding(0, C357840Dtj.LIZIZ(8), 0, C357840Dtj.LIZIZ(8));
                textView.setText(str);
                textView.setTextSize(17.0f);
                Context context3 = textView.getContext();
                Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                textView.setTextColor(new ColorStateList(new int[][]{new int[]{android.R.attr.state_selected}, new int[0]}, new int[]{-1, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(context3.getResources(), R.color.__res_0x7f061962)}));
                TimonTransmit.android_view_View_post(textView, new Runnable() { // from class: X.03zf
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        ViewGroup.MarginLayoutParams marginLayoutParams2;
                        int i3;
                        TextView textView2 = textView;
                        ViewGroup.LayoutParams layoutParams2 = textView2.getLayoutParams();
                        layoutParams2.width = -2;
                        layoutParams2.height = -2;
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView2, layoutParams2);
                        TextView textView3 = textView;
                        int i4 = i;
                        ViewGroup.LayoutParams layoutParams3 = textView3.getLayoutParams();
                        if ((layoutParams3 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams3) != null) {
                            if (i4 == 0) {
                                i3 = 0;
                            } else {
                                i3 = 24;
                            }
                            marginLayoutParams2.leftMargin = C357840Dtj.LIZIZ(Integer.valueOf(i3));
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView3, marginLayoutParams2);
                        }
                    }
                });
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, new ACListenerS29S1100000_2(this, type, 7));
                if (viewGroup != null) {
                    viewGroup.addView(textView);
                }
                ((ArrayList) this.LJII).add(textView);
            }
            i = i2;
        }
        if (viewGroup != null) {
            if (viewGroup.getChildCount() <= 1) {
                if (viewGroup != null) {
                    viewGroup.setVisibility(4);
                }
            } else {
                this.LJIIIIZZ = viewGroup;
                if (viewGroup == null) {
                    return;
                }
                viewGroup.setVisibility(0);
            }
        }
    }
}
