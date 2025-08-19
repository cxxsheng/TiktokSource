package X;

import Y.ASListenerS30S0100000_42;
import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.15gb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20625815gb {
    public final RecyclerView LIZ;
    public final C20626115ge LIZIZ;
    public final InterfaceC20625915gc LIZJ;
    public final Map<String, Set<Integer>> LIZLLL;
    public int LJ;
    public final boolean LJFF;
    public final Rect LJI;
    public final Rect LJII;

    public final void LIZ() {
        int childCount;
        C20626115ge c20626115ge;
        List<C20625715ga> list;
        if (this.LJFF && (childCount = this.LIZ.getChildCount()) != 0) {
            for (int i = 0; i < childCount; i++) {
                View childAt = this.LIZ.getChildAt(i);
                if (childAt != null) {
                    if (!this.LIZ.getGlobalVisibleRect(this.LJII)) {
                        return;
                    }
                    if (childAt.getGlobalVisibleRect(this.LJI) && this.LJI.top > 0 && (c20626115ge = this.LIZIZ) != null && (list = c20626115ge.LIZ) != null) {
                        for (C20625715ga c20625715ga : list) {
                            if (this.LJI.top + (childAt.getMeasuredHeight() * c20625715ga.LIZ) < this.LJII.bottom) {
                                JSONObject jSONObject = new JSONObject();
                                jSONObject.put("width", childAt.getMeasuredWidth());
                                jSONObject.put("height", childAt.getMeasuredHeight());
                                jSONObject.put("exposure_height", this.LJI.height());
                                jSONObject.put("rate", c20625715ga.LIZ);
                                jSONObject.put("notice_name", c20625715ga.LIZIZ);
                                String str = c20625715ga.LIZIZ;
                                int childAdapterPosition = this.LIZ.getChildAdapterPosition(childAt);
                                Set<Integer> linkedHashSet = (Set) ((LinkedHashMap) this.LIZLLL).get(str);
                                if (linkedHashSet == null) {
                                    linkedHashSet = new LinkedHashSet<>();
                                    this.LIZLLL.put(str, linkedHashSet);
                                }
                                if (childAdapterPosition >= 0 && !linkedHashSet.contains(Integer.valueOf(childAdapterPosition))) {
                                    jSONObject.put("index", childAdapterPosition);
                                    linkedHashSet.add(Integer.valueOf(childAdapterPosition));
                                    InterfaceC20625915gc interfaceC20625915gc = this.LIZJ;
                                    if (interfaceC20625915gc != null) {
                                        interfaceC20625915gc.LIZ(childAdapterPosition, str, jSONObject);
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    public C20625815gb(RecyclerView mRecyclerView, C20626115ge c20626115ge, C16T8 c16t8) {
        List<C20625715ga> list;
        Intrinsics.checkNotNullParameter(mRecyclerView, "mRecyclerView");
        this.LIZ = mRecyclerView;
        this.LIZIZ = c20626115ge;
        this.LIZJ = c16t8;
        this.LIZLLL = new LinkedHashMap();
        this.LJFF = true;
        this.LJI = new Rect();
        this.LJII = new Rect();
        if (c20626115ge != null && (list = c20626115ge.LIZ) != null) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                this.LIZLLL.put(((C20625715ga) it.next()).LIZIZ, new LinkedHashSet());
            }
        }
        this.LIZ.addOnScrollListener(new ASListenerS30S0100000_42(this, 9));
    }
}
