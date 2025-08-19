package X;

import android.util.SparseArray;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1DrI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2273051DrI extends RecyclerView.RecycledViewPool {
    public final SparseArray<C2273061DrJ> LIZ = new SparseArray<>();
    public InterfaceC2273071DrK LIZIZ;

    @Override // androidx.recyclerview.widget.RecyclerView.RecycledViewPool
    public final void clear() {
        int size = this.LIZ.size();
        for (int i = 0; i < size; i++) {
            C2273061DrJ c2273061DrJValueAt = this.LIZ.valueAt(i);
            if (this.LIZIZ != null) {
                Iterator<RecyclerView.ViewHolder> it = c2273061DrJValueAt.LIZ.iterator();
                while (it.hasNext()) {
                    RecyclerView.ViewHolder next = it.next();
                    InterfaceC2273071DrK interfaceC2273071DrK = this.LIZIZ;
                    if (interfaceC2273071DrK != null) {
                        interfaceC2273071DrK.LIZ(next.getItemViewType(), next);
                    }
                }
            }
            c2273061DrJValueAt.LIZ.clear();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.RecycledViewPool
    public final int getRecycledViewCount(int i) {
        return LJII(i).LIZ.size();
    }

    public final C2273061DrJ LJII(int i) {
        C2273061DrJ c2273061DrJ = this.LIZ.get(i);
        if (c2273061DrJ == null) {
            C2273061DrJ c2273061DrJ2 = new C2273061DrJ();
            this.LIZ.put(i, c2273061DrJ2);
            return c2273061DrJ2;
        }
        return c2273061DrJ;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.RecycledViewPool
    public final RecyclerView.ViewHolder getRecycledView(int i) {
        C2273061DrJ c2273061DrJ = this.LIZ.get(i);
        if (c2273061DrJ != null && !c2273061DrJ.LIZ.isEmpty()) {
            return c2273061DrJ.LIZ.remove(r1.size() - 1);
        }
        return null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.RecycledViewPool
    public final void putRecycledView(RecyclerView.ViewHolder scrap) throws SecurityException {
        Intrinsics.checkNotNullParameter(scrap, "scrap");
        int itemViewType = scrap.getItemViewType();
        ArrayList<RecyclerView.ViewHolder> arrayList = LJII(itemViewType).LIZ;
        if (this.LIZ.get(itemViewType).LIZIZ <= arrayList.size()) {
            InterfaceC2273071DrK interfaceC2273071DrK = this.LIZIZ;
            if (interfaceC2273071DrK != null) {
                interfaceC2273071DrK.LIZ(itemViewType, scrap);
                return;
            }
            return;
        }
        Method[] declaredMethods = RecyclerView.ViewHolder.class.getDeclaredMethods();
        Intrinsics.checkNotNullExpressionValue(declaredMethods, "RecyclerView.ViewHolder:…lass.java.declaredMethods");
        int length = declaredMethods.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                break;
            }
            Method method = declaredMethods[i];
            if (!Intrinsics.areEqual(method.getName(), "resetInternal")) {
                i++;
            } else {
                try {
                    method.setAccessible(true);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, scrap, new Object[0]);
                    break;
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.lo.l.goo1.ada.liv354", "purec7v", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        }
        arrayList.add(scrap);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.RecycledViewPool
    public final void setMaxRecycledViews(int i, int i2) {
        C2273061DrJ c2273061DrJLJII = LJII(i);
        c2273061DrJLJII.LIZIZ = i2;
        ArrayList<RecyclerView.ViewHolder> arrayList = c2273061DrJLJII.LIZ;
        while (arrayList.size() > i2 && (!arrayList.isEmpty())) {
            arrayList.remove(arrayList.size() - 1);
        }
    }
}
