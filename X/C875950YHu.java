package X;

import Y.ACallableS116S0200000_21;
import bolts.Task;
import com.ss.android.ugc.aweme.search.components.absettings.SearchAutoPlayAlgorithmExperiment;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0YHu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C875950YHu implements InterfaceC872580Y4v {
    public String LIZIZ;
    public String LIZJ;
    public String LIZLLL;
    public int LJ;
    public String LJFF;
    public String LJI;
    public String LJII;
    public final String LJIIIZ;
    public long LJIIJ;
    public long LJIIJJI;
    public long LJIIL;
    public long LJIILIIL;
    public long LJIILJJIL;
    public long LJIILL;
    public boolean LJIILLIIL;
    public boolean LJIIZILJ;
    public int LIZ = -1;
    public int LJIIIIZZ = -1;

    public final void LJ() {
        if (this.LJIILLIIL) {
            return;
        }
        this.LIZJ = "lynx";
    }

    public final C875950YHu LJIIIZ() {
        if (!this.LJIILLIIL) {
            this.LIZLLL = "new";
        }
        return this;
    }

    public C875950YHu() {
        String str;
        if (SearchAutoPlayAlgorithmExperiment.LIZ()) {
            str = "new";
        } else {
            str = "old";
        }
        this.LJIIIZ = str;
        this.LJIIJ = -1L;
        this.LJIIJJI = -1L;
        this.LJIIL = -1L;
    }

    public final void LIZLLL() {
        if (!this.LJIIZILJ) {
            return;
        }
        this.LJIIJ = -1L;
        this.LJIIJJI = -1L;
        this.LJIIL = -1L;
        this.LJIILIIL = 0L;
        this.LJIILJJIL = 0L;
        this.LJIILL = 0L;
        this.LJIILLIIL = true;
    }

    @Override // X.InterfaceC872580Y4v
    public final void onFirstFrame() {
        if (!this.LJIILLIIL && this.LJIIL == -1 && this.LJIIJJI != -1) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            this.LJIIL = jCurrentTimeMillis;
            this.LJIILJJIL = jCurrentTimeMillis - this.LJIIJJI;
        }
    }

    @Override // X.InterfaceC872580Y4v
    public final void LIZ() {
        if (!this.LJIILLIIL && this.LJIIJJI == -1 && this.LJIIJ != -1) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            this.LJIIJJI = jCurrentTimeMillis;
            this.LJIILIIL = jCurrentTimeMillis - this.LJIIJ;
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("type", "play");
            Task.call(new ACallableS116S0200000_21(this, jSONObject, 15), Task.BACKGROUND_EXECUTOR);
        }
    }

    public final void LIZIZ() throws JSONException {
        if (this.LJIILLIIL) {
            return;
        }
        this.LJIIJ = System.currentTimeMillis();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("type", "bind");
        Task.call(new ACallableS116S0200000_21(this, jSONObject, 15), Task.BACKGROUND_EXECUTOR);
    }

    public final void LIZJ() {
        if (!this.LJIILLIIL && this.LJIIL != -1) {
            this.LJIILL = System.currentTimeMillis() - this.LJIIL;
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("type", "duration");
            jSONObject.put("duration_ab", this.LJIILIIL);
            jSONObject.put("duration_bc", this.LJIILJJIL);
            jSONObject.put("duration_cd", this.LJIILL);
            Task.call(new ACallableS116S0200000_21(this, jSONObject, 15), Task.BACKGROUND_EXECUTOR);
            this.LJIIJ = -1L;
            this.LJIIJJI = -1L;
            this.LJIIL = -1L;
            this.LJIILIIL = 0L;
            this.LJIILJJIL = 0L;
            this.LJIILL = 0L;
            this.LJIIZILJ = true;
        }
    }

    public final void LJI(String str) {
        if (this.LJIILLIIL) {
            return;
        }
        this.LJFF = str;
    }

    public final C875950YHu LJII(int i) {
        if (this.LJIILLIIL) {
            return this;
        }
        this.LJ = i;
        return this;
    }

    public final C875950YHu LJIIJ(int i) {
        if (this.LJIILLIIL) {
            return this;
        }
        this.LIZ = i;
        return this;
    }

    public final C875950YHu LJFF(String cardType) {
        Intrinsics.checkNotNullParameter(cardType, "cardType");
        if (this.LJIILLIIL) {
            return this;
        }
        this.LJI = cardType;
        return this;
    }

    public final void LJIIIIZZ(String mediaType) {
        Intrinsics.checkNotNullParameter(mediaType, "mediaType");
        if (this.LJIILLIIL) {
            return;
        }
        this.LIZIZ = mediaType;
    }

    @Override // X.InterfaceC872580Y4v
    public final C875950YHu setScene(String scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        if (!this.LJIILLIIL && this.LJIIL != -1) {
            this.LJII = scene;
        }
        return this;
    }
}
