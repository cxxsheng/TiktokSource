package X;

import Y.ASListenerS30S0100000_42;
import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.15gX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20625415gX {
    public final RecyclerView LIZ;
    public final C20626415gh LIZIZ;
    public final InterfaceC20625615gZ LIZJ;
    public final Map<String, Set<Integer>> LIZLLL;
    public int LJ;
    public final boolean LJFF;
    public final Rect LJI;
    public final Rect LJII;

    public final void LIZ() {
        int childCount;
        C20626415gh c20626415gh;
        List<C20625515gY> list;
        if (this.LJFF && (childCount = this.LIZ.getChildCount()) != 0) {
            for (int i = 0; i < childCount; i++) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this.LIZ, i);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt != null) {
                    if (!this.LIZ.getGlobalVisibleRect(this.LJII)) {
                        return;
                    }
                    if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getGlobalVisibleRect(this.LJI) && this.LJI.top > 0 && (c20626415gh = this.LIZIZ) != null && (list = c20626415gh.LIZ) != null) {
                        for (C20625515gY c20625515gY : list) {
                            if (this.LJI.top + (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getMeasuredHeight() * c20625515gY.LIZ) < this.LJII.bottom) {
                                JSONObject jSONObject = new JSONObject();
                                jSONObject.put("width", viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getMeasuredWidth());
                                jSONObject.put("height", viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getMeasuredHeight());
                                jSONObject.put("exposure_height", this.LJI.height());
                                jSONObject.put("rate", c20625515gY.LIZ);
                                jSONObject.put("notice_name", c20625515gY.LIZIZ);
                                String str = c20625515gY.LIZIZ;
                                int childAdapterPosition = this.LIZ.getChildAdapterPosition(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt);
                                Set<Integer> linkedHashSet = (Set) ((LinkedHashMap) this.LIZLLL).get(str);
                                if (linkedHashSet == null) {
                                    linkedHashSet = new LinkedHashSet<>();
                                    this.LIZLLL.put(str, linkedHashSet);
                                }
                                if (childAdapterPosition >= 0 && !linkedHashSet.contains(Integer.valueOf(childAdapterPosition))) {
                                    jSONObject.put("index", childAdapterPosition);
                                    linkedHashSet.add(Integer.valueOf(childAdapterPosition));
                                    InterfaceC20625615gZ interfaceC20625615gZ = this.LIZJ;
                                    if (interfaceC20625615gZ != null) {
                                        interfaceC20625615gZ.LIZ(childAdapterPosition, str, jSONObject);
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    public C20625415gX(RecyclerView mRecyclerView, C20626415gh c20626415gh, C16T9 c16t9) {
        List<C20625515gY> list;
        Intrinsics.checkNotNullParameter(mRecyclerView, "mRecyclerView");
        this.LIZ = mRecyclerView;
        this.LIZIZ = c20626415gh;
        this.LIZJ = c16t9;
        this.LIZLLL = new LinkedHashMap();
        this.LJFF = true;
        this.LJI = new Rect();
        this.LJII = new Rect();
        if (c20626415gh != null && (list = c20626415gh.LIZ) != null) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                this.LIZLLL.put(((C20625515gY) it.next()).LIZIZ, new LinkedHashSet());
            }
        }
        this.LIZ.addOnScrollListener(new ASListenerS30S0100000_42(this, 17));
    }
}
