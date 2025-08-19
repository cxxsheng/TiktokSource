package X;

import android.graphics.Rect;
import android.os.Bundle;
import android.view.View;
import androidx.activity.result.ActivityResultCaller;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.profile.subtab.ProfileSubTabScrollView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* renamed from: X.10Os, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19281510Os {
    public final boolean LIZ;
    public final InterfaceC19287510Ra LIZIZ;
    public Fragment LJ;
    public Bundle LJFF;
    public FragmentManager LJI;
    public boolean LJIIIIZZ;
    public C10P5 LJIIIZ;
    public int LJIIJ;
    public ProfileSubTabScrollView LJIIJJI;
    public final MutableLiveData<List<C19281610Ot>> LIZJ = new MutableLiveData<>();
    public final Map<Integer, C19281610Ot> LIZLLL = new LinkedHashMap();
    public final Set<Integer> LJII = new LinkedHashSet();
    public final Rect LJIIL = new Rect();

    public final C10OS LIZ() {
        ActivityResultCaller activityResultCaller = this.LJ;
        if (activityResultCaller instanceof C10OS) {
            return (C10OS) activityResultCaller;
        }
        return null;
    }

    public final void LIZJ() {
        ActivityResultCaller activityResultCaller = this.LJ;
        ProfileSubTabScrollView profileSubTabScrollView = this.LJIIJJI;
        if (profileSubTabScrollView != null) {
            profileSubTabScrollView.getGlobalVisibleRect(this.LJIIL);
        }
        if (this.LJIIL.top <= this.LJIIJ && (activityResultCaller instanceof C10OS)) {
            View viewLJJLIIIJJIZ = ((C10OS) activityResultCaller).LJJLIIIJJIZ();
            if (viewLJJLIIIJJIZ != null && viewLJJLIIIJJIZ.getVisibility() == 0) {
                ProfileSubTabScrollView profileSubTabScrollView2 = this.LJIIJJI;
                if (profileSubTabScrollView2 != null) {
                    profileSubTabScrollView2.setSubFragmentOnTopFlag(viewLJJLIIIJJIZ);
                    return;
                }
                return;
            }
            ProfileSubTabScrollView profileSubTabScrollView3 = this.LJIIJJI;
            if (profileSubTabScrollView3 == null) {
                return;
            }
            profileSubTabScrollView3.setOverTop(false);
        }
    }

    public final void LIZIZ(List<Integer> list) {
        Map<Integer, C19281610Ot> map = this.LIZLLL;
        ArrayList arrayList = new ArrayList();
        if (list != null && !list.isEmpty()) {
            Iterator<Integer> it = list.iterator();
            while (it.hasNext()) {
                Object obj = ((LinkedHashMap) map).get(Integer.valueOf(it.next().intValue()));
                if (obj != null) {
                    arrayList.add(obj);
                }
            }
        }
        this.LIZJ.setValue(arrayList);
    }

    public C19281510Os(boolean z, InterfaceC19287510Ra interfaceC19287510Ra) {
        this.LIZ = z;
        this.LIZIZ = interfaceC19287510Ra;
    }
}
