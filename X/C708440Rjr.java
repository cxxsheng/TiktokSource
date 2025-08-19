package X;

import Y.AConsumerS103S0100000_16;
import android.content.Context;
import android.text.TextUtils;
import com.bytedance.common.utility.NetworkUtils;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.model.MusicModel;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.HashMap;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Rjr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C708440Rjr extends AbstractC708340Rjh {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C708440Rjr(C708410Rjo data) {
        super(data);
        Intrinsics.checkNotNullParameter(data, "data");
    }

    @Override // X.InterfaceC708230RjW
    public final void LIZ(Object obj) {
        MusicModel musicModel = this.LIZ.LJIIL;
        if (musicModel != null) {
            InterfaceC708230RjW interfaceC708230RjW = this.LIZIZ;
            if (interfaceC708230RjW != null) {
                interfaceC708230RjW.LIZ(musicModel);
                return;
            }
            return;
        }
        this.LIZJ.LIZIZ();
        C708160RjP c708160RjP = this.LIZ.LIZ;
        if (c708160RjP != null) {
            c708160RjP.LJIIJ = 3;
        }
        C1AOH c1aohLJLJLLL = C2268221DjV.LIZ().LJLJLLL();
        if (c1aohLJLJLLL == null) {
            long jLIZ = this.LIZJ.LIZ("fetch hot music", "failed.");
            C708410Rjo c708410Rjo = this.LIZ;
            C708160RjP c708160RjP2 = c708410Rjo.LIZ;
            if (c708160RjP2 != null) {
                c708160RjP2.LIZLLL = (int) jLIZ;
                c708160RjP2.LJIIIZ = "musicService null";
                c708160RjP2.LJIIIIZZ = 5;
            }
            InterfaceC708530Rk0 interfaceC708530Rk0 = c708410Rjo.LIZLLL;
            if (interfaceC708530Rk0 != null) {
                interfaceC708530Rk0.onFailed();
                return;
            }
            return;
        }
        if (!TextUtils.isEmpty(this.LIZ.LJIJI)) {
            Context contextLIZIZ = C765500Tth.LIZIZ();
            String str = this.LIZ.LJIJI;
            Intrinsics.checkNotNull(str);
            c1aohLJLJLLL.LJJIJIL(contextLIZIZ, str, 0, false, null, new C1AQI() { // from class: X.0Rjw
                @Override // X.C1AQI
                public final void LIZ(AVMusic music) {
                    Intrinsics.checkNotNullParameter(music, "music");
                    long jLIZ2 = this.LIZ.LIZJ.LIZ("fetch hot music", "failed.");
                    C708410Rjo c708410Rjo2 = this.LIZ.LIZ;
                    C708160RjP c708160RjP3 = c708410Rjo2.LIZ;
                    if (c708160RjP3 != null) {
                        c708160RjP3.LIZLLL = (int) jLIZ2;
                        c708160RjP3.LJIIIZ = "hotmusic list null";
                        c708160RjP3.LJIIIIZZ = 5;
                    }
                    InterfaceC708530Rk0 interfaceC708530Rk02 = c708410Rjo2.LIZLLL;
                    if (interfaceC708530Rk02 != null) {
                        interfaceC708530Rk02.onFailed();
                    }
                }

                @Override // X.C1AQI
                public final void onFailed(Exception exc) {
                    long jLIZ2 = this.LIZ.LIZJ.LIZ("fetch hot music", "failed.");
                    C708410Rjo c708410Rjo2 = this.LIZ.LIZ;
                    C708160RjP c708160RjP3 = c708410Rjo2.LIZ;
                    if (c708160RjP3 != null) {
                        c708160RjP3.LIZLLL = (int) jLIZ2;
                        c708160RjP3.LJIIIZ = "hotmusic list null";
                        c708160RjP3.LJIIIIZZ = 5;
                    }
                    InterfaceC708530Rk0 interfaceC708530Rk02 = c708410Rjo2.LIZLLL;
                    if (interfaceC708530Rk02 != null) {
                        interfaceC708530Rk02.onFailed();
                    }
                }

                @Override // X.C1AQI
                public final void LIZIZ(AVMusic music, String path) {
                    Intrinsics.checkNotNullParameter(path, "path");
                    Intrinsics.checkNotNullParameter(music, "music");
                    long jLIZ2 = this.LIZ.LIZJ.LIZ("fetch hot music", "success");
                    C708440Rjr c708440Rjr = this.LIZ;
                    C708160RjP c708160RjP3 = c708440Rjr.LIZ.LIZ;
                    if (c708160RjP3 != null) {
                        c708160RjP3.LIZLLL = (int) jLIZ2;
                    }
                    InterfaceC708230RjW interfaceC708230RjW2 = c708440Rjr.LIZIZ;
                    if (interfaceC708230RjW2 != null) {
                        interfaceC708230RjW2.LIZ(C1DWN.LIZ(music));
                    }
                }
            });
            return;
        }
        if (!NetworkUtils.isNetworkAvailable(C2317371Fga.LIZ)) {
            long jLIZ2 = this.LIZJ.LIZ("fetch hot music", "failed.");
            C708410Rjo c708410Rjo2 = this.LIZ;
            C708160RjP c708160RjP3 = c708410Rjo2.LIZ;
            if (c708160RjP3 != null) {
                c708160RjP3.LIZLLL = (int) jLIZ2;
                c708160RjP3.LJIIIZ = "Network Not Available";
                c708160RjP3.LJIIIIZZ = 5;
            }
            InterfaceC708530Rk0 interfaceC708530Rk02 = c708410Rjo2.LIZLLL;
            if (interfaceC708530Rk02 != null) {
                interfaceC708530Rk02.onFailed();
            }
            C1G59.LIZJ(C433190Gry.LIZIZ, "Get Hot Music Failed. Reason: Network Not Available");
            return;
        }
        HashMap map = new HashMap();
        map.put("content_type", this.LIZ.LJIIJ);
        map.put("channel_id", "101");
        map.put("creation_id", this.LIZ.LJFF);
        c1aohLJLJLLL.LJJJJJL().LIZ(5, 0, Integer.valueOf(this.LIZ.LJIJJ), map, true).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS103S0100000_16((Function1) new ALambdaS900S0100000_16(this, 1165), 69), new AConsumerS103S0100000_16((Function1) new ALambdaS900S0100000_16(this, 1166), 69));
    }
}
