package X;

import android.app.Application;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.appbar.AppBarLayout;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.emoji.service.EmojiServiceProxy;
import com.ss.android.ugc.aweme.im.business.chat.feature.searchemoji.ImNestedCoordinatorLayout;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0vFR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1739100vFR {
    public final View LIZ;
    public ImNestedCoordinatorLayout LIZIZ;
    public RecyclerView LIZJ;
    public C1739390vFu LIZLLL;
    public RecyclerView LJ;
    public C08P8 LJFF;
    public AppBarLayout LJI;
    public final Application LJII;
    public final int LJIIIIZZ;
    public int LJIIIZ;
    public int LJIIJ;
    public boolean LJIIJJI;
    public final C1739140vFV LJIIL;

    public C1739100vFR(View rootView) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        this.LIZ = rootView;
        Application applicationLIZIZ = C1740710vI2.LIZIZ();
        this.LJII = applicationLIZIZ;
        this.LJIIIIZZ = applicationLIZIZ.getResources().getDimensionPixelSize(R.dimen.__res_0x7f070661);
        this.LJIIJ = 4;
        this.LJIIL = new C1739140vFV();
    }

    public final void LIZ(boolean z) {
        if (z) {
            ImNestedCoordinatorLayout imNestedCoordinatorLayout = this.LIZIZ;
            if (imNestedCoordinatorLayout != null) {
                imNestedCoordinatorLayout.setVisibility(0);
            }
            RecyclerView recyclerView = this.LIZJ;
            if (recyclerView != null) {
                recyclerView.setNestedScrollingEnabled(true);
            }
            if (!this.LJIIJJI) {
                this.LJIIJJI = true;
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                ArrayList arrayList = new ArrayList();
                boolean z2 = C409490Fuq.LIZ;
                LinkedHashSet linkedHashSet2 = new LinkedHashSet();
                C409490Fuq.LIZIZ();
                LinkedHashMap<String, Integer> linkedHashMap = C409490Fuq.LIZJ;
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                for (Map.Entry<String, Integer> entry : linkedHashMap.entrySet()) {
                    if (entry.getValue().intValue() >= C409490Fuq.LJ) {
                        linkedHashMap2.put(entry.getKey(), entry.getValue());
                    }
                }
                ArrayList arrayList2 = new ArrayList(linkedHashMap2.size());
                Iterator it = linkedHashMap2.entrySet().iterator();
                while (it.hasNext()) {
                    arrayList2.add(((Map.Entry) it.next()).getKey());
                }
                linkedHashSet2.addAll(CollectionsKt___CollectionsKt.reversed(arrayList2));
                Iterator it2 = linkedHashSet2.iterator();
                while (it2.hasNext()) {
                    String str = (String) it2.next();
                    if (!linkedHashSet.contains(str)) {
                        linkedHashSet.add(str);
                        arrayList.add(new C1739080vFP(str, 0));
                    }
                }
                List<String> listLJJIII = EmojiServiceProxy.get().LJJIII();
                if (listLJJIII == null) {
                    listLJJIII = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"哈哈", "在吗", "笑死", "厉害", "抱抱", "无语"});
                }
                if (listLJJIII.isEmpty()) {
                    listLJJIII = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"哈哈", "在吗", "笑死", "厉害", "抱抱", "无语"});
                }
                for (String str2 : listLJJIII) {
                    if (!linkedHashSet.contains(str2)) {
                        linkedHashSet.add(str2);
                        arrayList.add(new C1739080vFP(str2, 1));
                    }
                }
                List<String> listLJIIZILJ = EmojiServiceProxy.get().LJIIZILJ();
                if (listLJIIZILJ == null) {
                    listLJIIZILJ = CollectionsKt__CollectionsKt.emptyList();
                }
                for (String str3 : listLJIIZILJ) {
                    if (!linkedHashSet.contains(str3)) {
                        linkedHashSet.add(str3);
                        arrayList.add(new C1739080vFP(str3, 2));
                    }
                }
                C08P8 c08p8 = this.LJFF;
                if (c08p8 != null) {
                    c08p8.setData(arrayList);
                }
                EmojiServiceProxy.get().LJIIIZ(new ALambdaS918S0100000_34(this, 425));
                TimonTransmit.android_view_View_postDelayed(this.LIZ, new Runnable() { // from class: X.0vFg
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.LJIIL.LIZ();
                    }
                }, 1000L);
                return;
            }
            return;
        }
        ImNestedCoordinatorLayout imNestedCoordinatorLayout2 = this.LIZIZ;
        if (imNestedCoordinatorLayout2 != null) {
            imNestedCoordinatorLayout2.setVisibility(8);
        }
        RecyclerView recyclerView2 = this.LIZJ;
        if (recyclerView2 != null) {
            recyclerView2.setNestedScrollingEnabled(false);
        }
    }
}
