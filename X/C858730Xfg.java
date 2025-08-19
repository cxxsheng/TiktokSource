package X;

import Y.AComparatorS73S0000000_20;
import android.os.Bundle;
import androidx.fragment.app.FragmentManager;
import com.bytedance.common.utility.collection.CollectionUtils;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.0Xfg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public class C858730Xfg {
    public final List<C858740Xfh> LIZ = new ArrayList();
    public InterfaceC858750Xfi LIZIZ;
    public InterfaceC858720Xff LIZJ;

    public static int LIZLLL(List list) {
        if (CollectionUtils.isEmpty(list)) {
            return 0;
        }
        HashSet hashSet = new HashSet();
        Iterator it = ((ArrayList) list).iterator();
        while (it.hasNext()) {
            C858740Xfh c858740Xfh = (C858740Xfh) it.next();
            if (c858740Xfh != null) {
                hashSet.add(Integer.valueOf(c858740Xfh.LJFF));
            }
        }
        return hashSet.size();
    }

    public final C858760Xfj LIZJ(FragmentManager fragmentManager) {
        C858760Xfj c858760Xfj;
        InterfaceC858720Xff interfaceC858720Xff = this.LIZJ;
        if (interfaceC858720Xff != null) {
            c858760Xfj = interfaceC858720Xff.LIZ(fragmentManager, LIZLLL(this.LIZ));
        } else {
            c858760Xfj = new C858760Xfj(fragmentManager, LIZLLL(this.LIZ));
        }
        c858760Xfj.h = this.LIZIZ;
        List<C858740Xfh> list = this.LIZ;
        c858760Xfj.c = list;
        if (!CollectionUtils.isEmpty(list)) {
            c858760Xfj.d = new HashMap<>(c858760Xfj.c.size());
            c858760Xfj.e = new ArrayList();
            for (C858740Xfh c858740Xfh : c858760Xfj.c) {
                if (c858740Xfh != null) {
                    c858760Xfj.d.put(c858740Xfh.LIZIZ, c858740Xfh);
                    int i = c858740Xfh.LJFF;
                    if (i >= ((ArrayList) c858760Xfj.e).size()) {
                        ((ArrayList) c858760Xfj.e).add(i, c858740Xfh);
                    }
                }
            }
            InterfaceC858750Xfi interfaceC858750Xfi = c858760Xfj.h;
            if (interfaceC858750Xfi != null) {
                interfaceC858750Xfi.LIZIZ(c858760Xfj.e);
            }
            ((ArrayList) c858760Xfj.e).size();
        }
        return c858760Xfj;
    }

    public final void LIZ(Bundle bundle, String str, Class cls) {
        int i;
        if (CollectionUtils.isEmpty(this.LIZ)) {
            i = 0;
        } else {
            Collections.sort(this.LIZ, new AComparatorS73S0000000_20(2));
            i = 1;
            for (int i2 = 1; i2 < ((ArrayList) this.LIZ).size(); i2++) {
                if (((C858740Xfh) ((ArrayList) this.LIZ).get(i2 - 1)).LJFF != ((C858740Xfh) ((ArrayList) this.LIZ).get(i2)).LJFF) {
                    i++;
                }
            }
        }
        LIZIZ(cls, str, i, 1.0f, bundle);
    }

    public final void LIZIZ(Class cls, String str, int i, float f, Bundle bundle) {
        ((ArrayList) this.LIZ).add(new C858740Xfh(cls, str, i, f, bundle));
    }
}
