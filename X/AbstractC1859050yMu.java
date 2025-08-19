package X;

import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.annotations.SerializedName;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.base.model.AppImageUri;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.im.service.session.IAction;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;

/* renamed from: X.0yMu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public abstract class AbstractC1859050yMu implements InterfaceC1857400yKF, Cloneable {

    @SerializedName("session_content")
    public String b;

    @SerializedName("session_time")
    public long c;

    @SerializedName("session_unread_count")
    public int d;

    @SerializedName("session_mute_unread")
    public int e;

    @SerializedName("session_content_type")
    public int f;

    @SerializedName("session_priority")
    public int g;

    @SerializedName("session_ext")
    public HashMap<String, String> h;
    public transient boolean i;

    @SerializedName("session_check_emoji")
    public boolean j;

    @SerializedName("session_mute")
    public boolean k;

    /* renamed from: m, reason: collision with root package name */
    @SerializedName("session_point_type")
    public int f3833m;

    @SerializedName("session_tag")
    public int n;
    public transient C0K8O p;

    @SerializedName("session_sortOrder")
    public long l = -1;

    @SerializedName("label_set")
    public HashSet<String> o = new HashSet<>();

    @SerializedName("session_ui_model")
    public C1859070yMw a = new C1859070yMw();

    public abstract IAction LIZ();

    public void LIZIZ(Map<String, String> map) {
    }

    public int LJIIJJI() {
        return 0;
    }

    public abstract String LJIIZILJ();

    public abstract int LJJ();

    public String LJJIIJ() {
        return "";
    }

    public abstract void LJJIIZ();

    public final void LJJIZ() {
        this.j = true;
    }

    public final void LJJJJJL() {
        this.n = 2;
    }

    public String LJFF() {
        return this.b;
    }

    public final int LJII() {
        return this.f;
    }

    public final HashMap<String, String> LJIIIIZZ() {
        return this.h;
    }

    public int LJIILIIL() {
        return this.f3833m;
    }

    public final int LJIILL() {
        return this.g;
    }

    public long LJIJJ() {
        return this.l;
    }

    public final int LJIJJLI() {
        return this.n;
    }

    public final long LJIL() {
        return this.c;
    }

    public int LJJI() {
        return this.e;
    }

    public int LJJII() {
        return this.d;
    }

    public boolean LJJIIZI() {
        return this.j;
    }

    public final boolean LJJIJIIJIL() {
        return this.k;
    }

    public final AppImageUri LIZJ() {
        return LJJIJL().LIZIZ();
    }

    public String LJIIIZ() {
        return LJJIJL().LJ();
    }

    public int hashCode() {
        return LJIIZILJ().hashCode();
    }

    public boolean LJJIJIL() {
        if (LJJ() != 0 && LJJ() != 20) {
            return false;
        }
        return true;
    }

    public final C1859070yMw LJJIJL() {
        if (this.a == null) {
            PlatformAbility.LIZIZ.getLocalTest().LJ();
            this.a = new C1859070yMw();
        }
        return this.a;
    }

    public final Object clone() {
        try {
            AbstractC1859050yMu abstractC1859050yMu = (AbstractC1859050yMu) super.clone();
            abstractC1859050yMu.p = new C0K8O(abstractC1859050yMu.LIZ());
            return abstractC1859050yMu;
        } catch (CloneNotSupportedException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.se.ses.bas189", "clo1", "java/lang/CloneNotSupportedException", ProfileManager.VERSION);
            return null;
        }
    }

    public AbstractC1859050yMu() {
        LJJIIZ();
        this.p = new C0K8O(LIZ());
    }

    public final void LJJJ(String str) {
        this.b = str;
    }

    public final void LJJJIL(HashMap<String, String> map) {
        this.h = map;
    }

    public final void LJJJJ(boolean z) {
        this.k = z;
    }

    public final void LJJJJIZL(int i) {
        this.g = i;
    }

    public final void LJJJJJ(long j) {
        this.l = j;
    }

    public final void LJJJJLI(int i) {
        this.e = i;
    }

    public void LJJJJLL(int i) {
        this.d = i;
    }

    public final void LJJJJI(String str) {
        LJJIJL().LJIILIIL(str);
    }

    public final void LJJJJL(long j) {
        if (j < 10000000000L) {
            this.c = j * 1000;
        } else {
            this.c = j;
        }
    }

    public boolean equals(Object obj) {
        if ((obj instanceof AbstractC1859050yMu) && TextUtils.equals(LJIIZILJ(), ((AbstractC1859050yMu) obj).LJIIZILJ())) {
            return true;
        }
        return false;
    }

    public final void LJJIL(Object obj) {
        if (obj instanceof AppImageUri) {
            LJJIJL().LJIIIIZZ((AppImageUri) obj);
            return;
        }
        if (obj instanceof String) {
            LJJIJL().LJIIIIZZ(AppImageUri.parse((String) obj));
        } else if (obj instanceof UrlModel) {
            LJJIJL().LJIIIIZZ(AppImageUri.LJ((UrlModel) obj));
        } else {
            if (!(obj instanceof Integer)) {
                return;
            }
            LJJIJL().LJIIIIZZ(AppImageUri.parse(((Integer) obj).intValue()));
        }
    }
}
