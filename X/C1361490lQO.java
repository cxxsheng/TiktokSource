package X;

import com.ss.android.ugc.effectmanager.effect.model.Effect;

/* renamed from: X.0lQO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1361490lQO {
    public static final /* synthetic */ int LIZLLL = 0;
    public final Effect LIZ;
    public final String LIZIZ;
    public final String LIZJ;

    public C1361490lQO() {
        this(null, null, null, 7);
    }

    public C1361490lQO(String str, String str2, Effect effect, int i) {
        effect = (i & 1) != 0 ? null : effect;
        str = (i & 2) != 0 ? null : str;
        str2 = (i & 4) != 0 ? null : str2;
        this.LIZ = effect;
        this.LIZIZ = str;
        this.LIZJ = str2;
    }
}
