package X;

import com.ss.android.ugc.aweme.app.api.Api;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.services.RetrofitService;
import com.ss.android.ugc.aweme.sticker.vote.VoteDetailApi;
import io.reactivex.disposables.CompositeDisposable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kSC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1324170kSC {
    public final C0XH9<User> LIZ;
    public final VoteDetailApi LIZIZ;
    public final CompositeDisposable LIZJ;
    public C1324210kSG LIZLLL;

    public C1324170kSC(C0XH9 view) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.LIZ = view;
        VoteDetailApi.LIZ.getClass();
        Object objCreate = RetrofitService.createIRetrofitServicebyMonsterPlugin(false).createNewRetrofit(Api.LIZIZ).create(VoteDetailApi.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        this.LIZIZ = (VoteDetailApi) objCreate;
        this.LIZJ = new CompositeDisposable();
        this.LIZLLL = new C1324210kSG(0);
    }
}
