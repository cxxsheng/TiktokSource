package X;

import Y.ACallableS396S0100000_9;
import Y.AOSubscribeS49S1200000_9;
import android.content.Context;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.tools.utils.FileUtils;
import io.reactivex.Observable;
import java.io.File;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GqF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C432120GqF {
    public final Context LIZ;
    public final C432170GqK LIZIZ;

    public final Observable<C432100GqD> LIZ(AVMusic aVMusic) {
        String strLJIJJLI = C2268221DjV.LIZ().LJLJLLL().LJIJJLI(aVMusic);
        if (FileUtils.LIZJ(strLJIJJLI) && new File(strLJIJJLI).length() > 0) {
            aVMusic.path = strLJIJJLI;
            Observable<C432100GqD> observableFromCallable = Observable.fromCallable(new ACallableS396S0100000_9(aVMusic, 21));
            Intrinsics.checkNotNullExpressionValue(observableFromCallable, "fromCallable(...)");
            return observableFromCallable;
        }
        Observable<C432100GqD> observableCreate = Observable.create(new AOSubscribeS49S1200000_9(this, strLJIJJLI, aVMusic, 6));
        Intrinsics.checkNotNullExpressionValue(observableCreate, "create(...)");
        return observableCreate;
    }

    public C432120GqF(Context context, C432170GqK musicWrapper) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(musicWrapper, "musicWrapper");
        this.LIZ = context;
        this.LIZIZ = musicWrapper;
    }
}
