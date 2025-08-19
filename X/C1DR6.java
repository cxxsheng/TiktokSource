package X;

import Y.AConsumerS135S0100000_48;
import android.text.TextUtils;
import com.ss.android.ugc.aweme.music.MusicServiceV2Impl;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS932S0100000_48;

/* renamed from: X.1DR6, reason: invalid class name */
/* loaded from: classes44.dex */
public final class C1DR6 implements C1DR5 {
    public C1DR9 LIZ;
    public C1DRA LIZIZ;

    @Override // X.C1DR5
    public final C1DR6 LIZIZ(C1DR8 c1dr8) {
        this.LIZ = c1dr8;
        return this;
    }

    @Override // X.C1DR5
    public final C1DR6 LIZJ(C1DRA c1dra) {
        this.LIZIZ = c1dra;
        return this;
    }

    @Override // X.C1DR5
    public final C1DR6 LIZ(List list) {
        if (list != null && !list.isEmpty()) {
            String str = (String) list.get(0);
            if (TextUtils.isEmpty(str)) {
                C1DRA c1dra = this.LIZIZ;
                if (c1dra != null) {
                    c1dra.LIZ(null, false);
                }
            } else {
                MusicServiceV2Impl.LIZJ().queryMusicById(str).observeOn(AndroidSchedulers.mainThread()).subscribeOn(Schedulers.io()).subscribe(new AConsumerS135S0100000_48((Function1) new ALambdaS932S0100000_48(this, 280), 57), new AConsumerS135S0100000_48((Function1) new ALambdaS932S0100000_48(this, 281), 57));
                return this;
            }
        } else {
            C1DRA c1dra2 = this.LIZIZ;
            if (c1dra2 != null) {
                c1dra2.LIZ(null, false);
                return this;
            }
        }
        return this;
    }
}
