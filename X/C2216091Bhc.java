package X;

import Y.AFunctionS478S0100000_47;
import com.dragon.reader.lib.model.DataResult;
import com.dragon.reader.lib.parserlevel.model.page.IDragonPage;
import com.dragon.reader.lib.parserlevel.model.page.InterceptPageData;
import com.dragon.reader.lib.support.DefaultFrameController;
import com.dragon.reader.lib.support.navigation.IRedirectProcessor;
import io.reactivex.ObservableSource;
import io.reactivex.functions.Function;

/* renamed from: X.1Bhc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2216091Bhc<T, R> implements Function<T, ObservableSource<? extends R>> {
    public final /* synthetic */ DefaultFrameController a;
    public final /* synthetic */ IDragonPage b;
    public final /* synthetic */ long c;
    public final /* synthetic */ IDragonPage d;

    public C2216091Bhc(DefaultFrameController defaultFrameController, IDragonPage iDragonPage, long j, IDragonPage iDragonPage2) {
        this.a = defaultFrameController;
        this.b = iDragonPage;
        this.c = j;
        this.d = iDragonPage2;
    }

    @Override // io.reactivex.functions.Function
    public final Object apply(Object obj) {
        T t2;
        DataResult dataResult = (DataResult) obj;
        IDragonPage iDragonPage = this.b;
        if ((iDragonPage instanceof InterceptPageData) && (t2 = dataResult.data) != null && dataResult.throwable != null) {
            ((InterceptPageData) iDragonPage).LIZLLL((IDragonPage) t2);
        }
        DefaultFrameController defaultFrameController = this.a;
        long j = this.c;
        IDragonPage iDragonPage2 = this.d;
        IRedirectProcessor.LIZ.getClass();
        return defaultFrameController.LJFF(j, iDragonPage2, C2215561Bgl.LIZIZ).map(new AFunctionS478S0100000_47(this, 8));
    }
}
