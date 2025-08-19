package X;

import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.comment.model.CmtManagerListResp;
import com.ss.android.ugc.aweme.comment.statistics.CommentMobParameters;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dDo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1046170dDo {
    public final C1043750d9u LIZ;
    public final MutableLiveData<Integer> LIZIZ;
    public final MutableLiveData<Integer> LIZJ;
    public final MutableLiveData<CommentMobParameters> LIZLLL;
    public final MutableLiveData<Integer> LJ;
    public final MutableLiveData<Integer> LJFF;
    public final MutableLiveData<Integer> LJI;
    public final MutableLiveData<Integer> LJII;
    public final MutableLiveData<Integer> LJIIIIZZ;
    public final MutableLiveData<Integer> LJIIIZ;
    public final MutableLiveData<Long> LJIIJ;
    public final MutableLiveData<Integer> LJIIJJI;
    public CmtManagerListResp LJIIL;

    public C1046170dDo(FragmentActivity fragmentActivity) {
        Intrinsics.checkNotNullParameter(fragmentActivity, "fragmentActivity");
        this.LIZIZ = new MutableLiveData<>();
        this.LIZJ = new MutableLiveData<>();
        this.LIZLLL = new MutableLiveData<>();
        this.LJ = new MutableLiveData<>();
        this.LJFF = new MutableLiveData<>();
        this.LJI = new MutableLiveData<>();
        this.LJII = new MutableLiveData<>();
        this.LJIIIIZZ = new MutableLiveData<>();
        this.LJIIIZ = new MutableLiveData<>();
        this.LJIIJ = new MutableLiveData<>();
        this.LJIIJJI = new MutableLiveData<>();
        this.LIZ = C1037980d0b.LIZIZ(fragmentActivity);
    }
}
