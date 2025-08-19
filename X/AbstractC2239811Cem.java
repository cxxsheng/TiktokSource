package X;

import android.text.TextUtils;
import android.util.Pair;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.music.choosemusic.history.MusicSearchHistory;
import com.ss.android.ugc.aweme.music.util.KevaUtils;
import com.ss.android.ugc.musicprovider.dependencies.IMusicExternalServiceKt;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.1Cem, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public abstract class AbstractC2239811Cem implements InterfaceC538990KyE {
    public int LIZ = -1;
    public final int LIZIZ = 10;
    public final Gson LIZJ = new Gson();
    public final InterfaceC538980KyD LIZLLL;
    public List<Pair<String, List<MusicSearchHistory>>> LJ;
    public List<MusicSearchHistory> LJFF;

    public abstract String LIZIZ();

    public abstract List<MusicSearchHistory> LIZJ();

    public abstract void LJFF(String str);

    public final List<MusicSearchHistory> LIZLLL() {
        ArrayList arrayList = new ArrayList();
        List<MusicSearchHistory> list = this.LJFF;
        if (list != null && ((ArrayList) list).size() > 0) {
            arrayList.addAll(this.LJFF);
        }
        return arrayList;
    }

    public AbstractC2239811Cem() {
        InterfaceC538980KyD interfaceC538980KyDLJI = IMusicExternalServiceKt.LIZ().LJI();
        this.LIZLLL = interfaceC538980KyDLJI;
        interfaceC538980KyDLJI.LIZ(this);
        this.LJ = LJ();
        LIZ();
    }

    public final void LJI() {
        try {
            LJFF(this.LIZJ.toJson(this.LJ, new TypeToken<List<Pair<String, List<MusicSearchHistory>>>>() { // from class: X.0gNA
            }.getType()));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mu.cho.hi.bas97", "useahisinsp", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public final void LIZ() {
        String curUserId;
        if (this.LIZLLL.isLogin()) {
            curUserId = this.LIZLLL.getCurUserId();
        } else {
            curUserId = "FAKE_USER";
        }
        Iterator<Pair<String, List<MusicSearchHistory>>> it = this.LJ.iterator();
        this.LJFF = new ArrayList();
        while (it.hasNext()) {
            Pair<String, List<MusicSearchHistory>> next = it.next();
            if (TextUtils.equals((CharSequence) next.first, curUserId)) {
                this.LJFF.addAll((Collection) next.second);
                it.remove();
            }
        }
        this.LJ.add(0, new Pair<>(curUserId, this.LJFF));
        if (this.LIZIZ > 0 && this.LJ.size() > this.LIZIZ) {
            this.LJ.remove(r1.size() - 1);
        }
        LJI();
    }

    public final List<Pair<String, List<MusicSearchHistory>>> LJ() {
        try {
            String strLIZIZ = LIZIZ();
            if (TextUtils.isEmpty(strLIZIZ)) {
                List<MusicSearchHistory> listLIZJ = LIZJ();
                if (listLIZJ == null) {
                    listLIZJ = new ArrayList<>();
                } else {
                    Gson gson = KevaUtils.LIZ;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepoFromSp(IMusicExternalServiceKt.LIZ().LIZIZ().getApplication(), "music_sp", 0).erase("music_search_history");
                }
                ArrayList arrayList = new ArrayList();
                this.LJ = arrayList;
                arrayList.add(new Pair("FAKE_USER", listLIZJ));
            } else {
                this.LJ = (List) this.LIZJ.fromJson(strLIZIZ, new TypeToken<List<Pair<String, List<MusicSearchHistory>>>>() { // from class: X.0gNB
                }.getType());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mu.cho.hi.bas97", "gseahisinsp", "java/lang/Exception", ProfileManager.VERSION);
        }
        if (this.LJ == null) {
            this.LJ = new ArrayList();
        }
        return this.LJ;
    }

    @Override // X.InterfaceC538990KyE
    public final void LLJLLL(int i) {
        if (i != 2) {
            if (i == 1 || i == 3) {
                Iterator<Pair<String, List<MusicSearchHistory>>> it = this.LJ.iterator();
                while (it.hasNext()) {
                    if (TextUtils.equals((CharSequence) it.next().first, "FAKE_USER")) {
                        it.remove();
                    }
                }
                LJI();
            } else {
                return;
            }
        }
        this.LJ.clear();
        this.LJ = LJ();
        LIZ();
    }
}
