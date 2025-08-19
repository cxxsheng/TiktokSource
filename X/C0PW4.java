package X;

import android.text.TextUtils;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PW4, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0PW4 extends AbstractC650230PVq {

    @SerializedName("avatar_thumb")
    public final String LIZ;

    @SerializedName("user_id")
    public final Long LIZIZ;

    @SerializedName("sec_uid")
    public final String LIZJ;

    @SerializedName("nick_name")
    public final String LIZLLL;

    @SerializedName("percentage")
    public final long LJ;

    @SerializedName("song_title")
    public final String LJFF;

    @SerializedName("score")
    public final float LJI;

    @SerializedName("is_high_score")
    public final boolean LJII;

    @SerializedName("midi_tips")
    public final String LJIIIIZZ;

    @SerializedName("hit_record_ab")
    public final boolean LJIIIZ;

    @SerializedName("song_id")
    public final Long LJIIJ;

    @SerializedName("anchor_id")
    public final long LJIIJJI;

    @SerializedName("sender_user_id")
    public final long LJIIL;

    @SerializedName("threshold")
    public final double LJIILIIL;
    public String LJIILJJIL;
    public String LJIILL;
    public String LJIILLIIL;

    public final String LIZIZ() {
        return this.LIZ;
    }

    public final double LIZJ() {
        return this.LJIILIIL;
    }

    public final boolean LIZLLL() {
        return this.LJIIIZ;
    }

    public final String LJ() {
        return this.LJIIIIZZ;
    }

    public final String LJFF() {
        return this.LIZLLL;
    }

    public final float LJI() {
        return this.LJI;
    }

    public final Long LJIIIIZZ() {
        return this.LJIIJ;
    }

    public final String LJIIIZ() {
        return this.LJFF;
    }

    public final boolean LJIIL() {
        return this.LJII;
    }

    public C0PW4() {
        this(null, null, null, null, 0L, "", 0.0f, false, "", false, null, 0L, 0L, 0.0d);
    }

    public final String LJII() {
        if (TextUtils.isEmpty(this.LJIILJJIL)) {
            this.LJIILJJIL = String.valueOf(this.LJIIL);
        }
        return this.LJIILJJIL;
    }

    public final String LJIIJ() {
        long jLongValue;
        if (TextUtils.isEmpty(this.LJIILLIIL)) {
            Long l = this.LIZIZ;
            if (l != null) {
                jLongValue = l.longValue();
            } else {
                jLongValue = 0;
            }
            this.LJIILLIIL = String.valueOf(jLongValue);
        }
        return this.LJIILLIIL;
    }

    public final boolean LJIIJJI(Object obj) {
        if (!(obj instanceof String)) {
            obj = String.valueOf(obj);
        }
        if (TextUtils.isEmpty(this.LJIILL)) {
            this.LJIILL = String.valueOf(this.LJIIJJI);
        }
        return Intrinsics.areEqual(this.LJIILL, obj);
    }

    public C0PW4(String str, Long l, String str2, String str3, long j, String str4, float f, boolean z, String str5, boolean z2, Long l2, long j2, long j3, double d) {
        this.LIZ = str;
        this.LIZIZ = l;
        this.LIZJ = str2;
        this.LIZLLL = str3;
        this.LJ = j;
        this.LJFF = str4;
        this.LJI = f;
        this.LJII = z;
        this.LJIIIIZZ = str5;
        this.LJIIIZ = z2;
        this.LJIIJ = l2;
        this.LJIIJJI = j2;
        this.LJIIL = j3;
        this.LJIILIIL = d;
        this.LJIILJJIL = "";
        this.LJIILL = "";
        this.LJIILLIIL = "";
    }
}
