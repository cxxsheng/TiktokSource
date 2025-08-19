package X;

import android.util.SparseBooleanArray;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LiveData;
import com.ss.android.ugc.aweme.profile.cardentry.CardEntryManagerV2;
import com.ss.android.ugc.aweme.profile.cardentry.Event;
import com.ss.android.ugc.aweme.profile.cardentry.IProfileCardEntryView;
import com.ss.android.ugc.aweme.profile.cardentry.Page;
import com.ss.android.ugc.aweme.profile.cardentry.Scene;
import com.ss.android.ugc.aweme.profile.model.CardEntry;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10pt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19409410pt {
    public static final /* synthetic */ int LJIIJJI = 0;
    public Page LIZ;
    public FragmentActivity LIZIZ;
    public CardEntryManagerV2 LIZJ;
    public User LIZLLL;
    public Map<Scene, ? extends List<? extends CardEntry>> LJ;
    public Map<Scene, ? extends List<? extends CardEntry>> LJFF;
    public Map<Scene, ? extends InterfaceC19410810q7> LJI;
    public SparseBooleanArray LJII;
    public Map<Integer, ? extends Pair<? extends InterfaceC19408910po, ? extends IProfileCardEntryView>> LJIIIIZZ;
    public Map<Integer, ? extends C19408410pj> LJIIIZ;
    public LiveData<Pair<Event, Map<String, Object>>> LJIIJ;

    public final C19408410pj LIZ(int i) {
        Map<Integer, ? extends C19408410pj> map = this.LJIIIZ;
        if (map != null) {
            return map.get(Integer.valueOf(i));
        }
        return null;
    }

    public final IProfileCardEntryView LIZJ(int i) {
        Pair<? extends InterfaceC19408910po, ? extends IProfileCardEntryView> pair;
        Map<Integer, ? extends Pair<? extends InterfaceC19408910po, ? extends IProfileCardEntryView>> map = this.LJIIIIZZ;
        if (map != null && (pair = map.get(Integer.valueOf(i))) != null) {
            return pair.getSecond();
        }
        return null;
    }

    public final int LIZIZ(Scene scene, int i) {
        List<? extends CardEntry> list;
        Intrinsics.checkNotNullParameter(scene, "scene");
        Map<Scene, ? extends List<? extends CardEntry>> map = this.LJ;
        if (map != null && (list = map.get(scene)) != null) {
            Iterator<? extends CardEntry> it = list.iterator();
            int i2 = 0;
            while (it.hasNext()) {
                if (it.next().type == i) {
                    return i2;
                }
                i2++;
            }
        }
        return -1;
    }

    public final void LIZLLL(Scene scene, List<? extends CardEntry> data) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(data, "data");
        CardEntryManagerV2 cardEntryManagerV2 = this.LIZJ;
        if (cardEntryManagerV2 != null) {
            cardEntryManagerV2.LJFF.put(scene, data);
            InterfaceC19410810q7 interfaceC19410810q7 = cardEntryManagerV2.LJII.get(scene);
            if (interfaceC19410810q7 != null) {
                cardEntryManagerV2.LJFF(interfaceC19410810q7, data, scene, false, null);
            }
        }
    }
}
