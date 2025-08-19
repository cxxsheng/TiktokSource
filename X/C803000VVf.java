package X;

import Y.AOSubscribeS763S0100000_12;
import android.content.Context;
import android.content.SharedPreferences;
import com.bytedance.android.live.core.utils.JsonUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.Lists;
import com.bytedance.common.utility.Logger;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.common.utility.persistent.SharedPrefsEditorCompat;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.JsonIOException;
import com.google.gson.JsonParseException;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import io.reactivex.Observable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: X.0VVf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public class C803000VVf implements InterfaceC2284811EOm {
    public final Context LIZ;
    public final C0UZ0 LIZIZ;
    public List<C2284211EMe> LIZJ;
    public final InterfaceC805830VcY<C2284211EMe> LIZLLL;
    public final Gson LJ;
    public final Map<Long, C2284211EMe> LJFF = new ConcurrentHashMap();
    public C2284801EOl LJI = null;
    public final InterfaceC803020VVh LJII;

    @Override // X.InterfaceC2284811EOm
    public final List<C2284211EMe> LIZLLL() {
        LJI();
        return new ArrayList(this.LIZJ);
    }

    @Override // X.InterfaceC2284811EOm
    public final Observable<List<C2284211EMe>> LJFF() {
        return Observable.create(new AOSubscribeS763S0100000_12(this, 1)).subscribeOn(Schedulers.io());
    }

    @Override // X.InterfaceC2284811EOm
    public final C2284801EOl getExtra() {
        C2284801EOl c2284801EOl = (C2284801EOl) LJII(new TypeToken<C2284801EOl>() { // from class: X.0VVg
        }, this.LJII.LIZ());
        this.LJI = c2284801EOl;
        return c2284801EOl;
    }

    @Override // X.InterfaceC2284811EOm
    public final void LJ() {
        this.LIZJ = null;
        Context context = this.LIZ;
        if (context != null && this.LJ != null) {
            SharedPreferences.Editor editorEdit = KevaSpAopHook.getSharedPreferences(context, "ttlive_tabs_cache", 0).edit();
            editorEdit.putString(this.LJII.LIZIZ(), GsonProtectorUtils.toJson(this.LJ, new ArrayList()));
            SharedPrefsEditorCompat.apply(editorEdit);
        }
    }

    public final synchronized void LJI() {
        List<C2284211EMe> list = this.LIZJ;
        if (list != null && !list.isEmpty()) {
            return;
        }
        LJIIIIZZ((List) LJII(new TypeToken<List<C2284211EMe>>() { // from class: X.0Uy5
        }, this.LJII.LIZIZ()));
        List<C2284211EMe> list2 = this.LIZJ;
        if (list2 == null || list2.isEmpty()) {
            LJIIIIZZ(this.LIZIZ.LIZ());
        }
    }

    @Override // X.InterfaceC2284811EOm
    public final C2284211EMe LIZJ(long j) {
        LJI();
        return (C2284211EMe) ((ConcurrentHashMap) this.LJFF).get(Long.valueOf(j));
    }

    @Override // X.InterfaceC2284811EOm
    public final boolean LIZIZ(C2284801EOl c2284801EOl) {
        if (c2284801EOl == null) {
            return true;
        }
        C2284801EOl c2284801EOl2 = this.LJI;
        if (c2284801EOl2 != null && c2284801EOl.now < c2284801EOl2.now) {
            return true;
        }
        try {
            String json = GsonProtectorUtils.toJson(this.LJ, c2284801EOl);
            SharedPreferences.Editor editorEdit = KevaSpAopHook.getSharedPreferences(this.LIZ, "ttlive_tabs_cache", 0).edit();
            editorEdit.putString(this.LJII.LIZ(), json);
            SharedPrefsEditorCompat.apply(editorEdit);
            this.LJI = c2284801EOl;
            return true;
        } catch (JsonIOException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.f.tab.rep.bas54", "saex", "com/google/gson/JsonIOException", ProfileManager.VERSION);
            return false;
        }
    }

    public final synchronized void LJIIIIZZ(List<C2284211EMe> list) {
        this.LIZJ = list;
        if (!Lists.isEmpty(list)) {
            for (C2284211EMe c2284211EMe : list) {
                if (c2284211EMe != null) {
                    ((ConcurrentHashMap) this.LJFF).put(Long.valueOf(c2284211EMe.LJFF()), c2284211EMe);
                }
            }
        }
    }

    @Override // X.InterfaceC2284811EOm
    public final synchronized boolean LIZ(List<C2284211EMe> list) {
        if (list != null) {
            if (!list.isEmpty() && !list.isEmpty()) {
                for (C2284211EMe c2284211EMe : list) {
                    if (c2284211EMe != null && c2284211EMe.LJIIZILJ()) {
                    }
                }
                if (this.LIZLLL.LIZ(list, this.LIZJ)) {
                    return false;
                }
                LJIIIIZZ(new ArrayList(list));
                try {
                    String json = GsonProtectorUtils.toJson(this.LJ, list);
                    SharedPreferences.Editor editorEdit = KevaSpAopHook.getSharedPreferences(this.LIZ, "ttlive_tabs_cache", 0).edit();
                    editorEdit.putString(this.LJII.LIZIZ(), json);
                    SharedPrefsEditorCompat.apply(editorEdit);
                    return true;
                } catch (JsonIOException e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.li.f.tab.rep.bas54", "safetab", "com/google/gson/JsonIOException", ProfileManager.VERSION);
                    return false;
                }
            }
        }
        return false;
    }

    public final Object LJII(TypeToken typeToken, String str) {
        String string = KevaSpAopHook.getSharedPreferences(this.LIZ, "ttlive_tabs_cache", 0).getString(str, "");
        if (StringUtils.isEmpty(string)) {
            return null;
        }
        try {
            return JsonUtil.parse(string, typeToken.getType());
        } catch (JsonParseException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.f.tab.rep.bas54", "lofsp", "com/google/gson/JsonParseException", ProfileManager.VERSION);
            Logger.throwException(e);
            return null;
        }
    }

    public C803000VVf(InterfaceC803020VVh interfaceC803020VVh, C2284251EMi c2284251EMi, Context context, C805840VcZ c805840VcZ) {
        this.LJII = interfaceC803020VVh;
        this.LIZIZ = c2284251EMi;
        this.LIZ = context;
        this.LIZLLL = c805840VcZ;
        C773800UGx.LIZ.getClass();
        this.LJ = (Gson) C19844012dn.LIZIZ(Gson.class);
    }
}
