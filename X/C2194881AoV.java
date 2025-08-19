package X;

import Y.AActionS604S0100000_46;
import Y.AConsumerS133S0100000_46;
import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.miniluna.idl.album.NetAlbum;
import com.ss.android.ugc.aweme.miniluna.repo.LunaRepository;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS930S0100000_46;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1AoV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2194881AoV extends AbstractC2194971Aoe {
    public String o;
    public NetAlbum p;
    public final MutableLiveData<List<C2195261Ap7>> q;
    public final MutableLiveData r;

    public C2194881AoV() {
        MutableLiveData<List<C2195261Ap7>> mutableLiveData = new MutableLiveData<>();
        this.q = mutableLiveData;
        this.r = mutableLiveData;
    }

    @Override // X.AbstractC2194971Aoe
    public final boolean Yk1() {
        List<C2195261Ap7> value = this.q.getValue();
        if (value == null || value.size() <= 1) {
            return false;
        }
        return true;
    }

    @Override // X.AbstractC2194971Aoe
    public final void refresh() {
        String str = this.o;
        if (str != null && str.length() > 0) {
            Boolean bool = this.j;
            Boolean bool2 = Boolean.FALSE;
            if (!Intrinsics.areEqual(bool, bool2) && !Intrinsics.areEqual(this.k.getValue(), bool2)) {
                Integer value = this.f.getValue();
                if ((value == null || value.intValue() != 1) && !Intrinsics.areEqual(this.c.getValue(), Boolean.TRUE)) {
                    C2194861AoT c2194861AoT = LunaRepository.LIZ;
                    Disposable disposableSubscribe = C2198121Atj.LIZ.getAlbumDetail(str).subscribeOn(Schedulers.io()).doOnSubscribe(new AConsumerS133S0100000_46((Function1) new ALambdaS930S0100000_46(this, 668), 107)).doFinally(new AActionS604S0100000_46(this, 10)).subscribe(new AConsumerS133S0100000_46((Function1) new ALambdaS930S0100000_46(this, 669), 107), new AConsumerS133S0100000_46((Function1) new ALambdaS930S0100000_46(this, 670), 107));
                    Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
                    C2189431Afi.LIZ(disposableSubscribe, this);
                    return;
                }
                return;
            }
            return;
        }
        this.h.postValue(Boolean.TRUE);
    }
}
