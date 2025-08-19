package X;

import android.util.SparseArray;
import android.view.View;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.bullet.ui.common.BulletCardView;
import com.bytedance.ies.bullet.ui.common.BulletContainerView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.basicmodule.shark.api.model.AbsElement;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bpR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public abstract class AbstractC992620bpR {
    public boolean LIZJ;
    public HashMap<String, String> LIZLLL;
    public boolean LJFF;
    public final C992720bpb LJI;
    public final C992610bpQ LJII;
    public final C993440bql LJIIIIZZ;
    public C992540bpJ LJIIIZ;
    public String LIZ = "diamond";
    public final int LIZIZ = ApplicationHolder.getResources().getDisplayMetrics().heightPixels;
    public int LJ = ApplicationHolder.getResources().getDisplayMetrics().widthPixels;

    public InterfaceC992860bpp LIZ() {
        return null;
    }

    public AbstractC992620bpR() {
        this.LJFF = ABManager.getInstance().getIntValue(true, "nearby_diamond_dsl_reuse", 31744, 0) == 1;
        this.LJI = new C992720bpb();
        C992610bpQ c992610bpQ = new C992610bpQ();
        this.LJII = c992610bpQ;
        this.LJIIIIZZ = new C993440bql(c992610bpQ);
        C992540bpJ c992540bpJ = new C992540bpJ();
        String str = this.LIZ;
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        c992540bpJ.LIZ = str;
        this.LJIIIZ = c992540bpJ;
    }

    public final void LIZIZ() {
        C992720bpb c992720bpb = this.LJI;
        c992720bpb.getClass();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("clearCache ");
        sb.append((String) null);
        StringBuilderCache.release(sb);
        c992720bpb.LIZ.evictAll();
        C992610bpQ c992610bpQ = this.LJII;
        AbsElement<?> absElement = c992610bpQ.LJFF;
        if (absElement != null) {
            absElement.LJIJI();
        }
        c992610bpQ.LJFF = null;
        c992610bpQ.LJI = null;
        C992610bpQ c992610bpQ2 = this.LJII;
        SparseArray<BulletContainerView> sparseArray = new SparseArray<>();
        c992610bpQ2.getClass();
        c992610bpQ2.LIZIZ = sparseArray;
        C992610bpQ c992610bpQ3 = this.LJII;
        c992610bpQ3.LIZLLL = null;
        c992610bpQ3.LJ = null;
        Collection<WeakReference<View>> collectionValues = c992610bpQ3.LIZJ.values();
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(collectionValues, 10));
        Iterator<T> it = collectionValues.iterator();
        while (it.hasNext()) {
            arrayList.add(((Reference) it.next()).get());
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            Object next = it2.next();
            if (next instanceof BulletContainerView) {
                arrayList2.add(next);
            }
        }
        Iterator it3 = arrayList2.iterator();
        while (it3.hasNext()) {
            ((BulletCardView) it3.next()).release();
        }
        C992610bpQ c992610bpQ4 = this.LJII;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        c992610bpQ4.getClass();
        c992610bpQ4.LIZJ = linkedHashMap;
    }
}
