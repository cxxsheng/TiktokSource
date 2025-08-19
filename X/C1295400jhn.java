package X;

import android.content.SharedPreferences;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.commercialize.depend.AdTrackDependImpl;
import com.ss.android.ugc.aweme.commercialize.track.IAdTrackDepend;
import java.util.concurrent.ExecutorService;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0jhn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1295400jhn implements IAdTrackDepend {
    public static final C1295400jhn LIZIZ = new C1295400jhn();
    public final /* synthetic */ IAdTrackDepend LIZ;

    @Override // com.ss.android.ugc.aweme.commercialize.track.IAdTrackDepend
    public final ExecutorService LIZ() {
        return this.LIZ.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.commercialize.track.IAdTrackDepend
    public final int LIZIZ(Exception e) {
        Intrinsics.checkNotNullParameter(e, "e");
        return this.LIZ.LIZIZ(e);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.track.IAdTrackDepend
    public final String LIZJ() {
        return this.LIZ.LIZJ();
    }

    @Override // com.ss.android.ugc.aweme.commercialize.track.IAdTrackDepend
    public final void LIZLLL(Function0 callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.LIZ.LIZLLL(callback);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.track.IAdTrackDepend
    public final SharedPreferences LJ() {
        return this.LIZ.LJ();
    }

    @Override // com.ss.android.ugc.aweme.commercialize.track.IAdTrackDepend
    public final String getBaseUrl() {
        return this.LIZ.getBaseUrl();
    }

    @Override // com.ss.android.ugc.aweme.commercialize.track.IAdTrackDepend
    public final String getUserAgent() {
        return this.LIZ.getUserAgent();
    }

    public C1295400jhn() {
        IAdTrackDepend iAdTrackDependLJFF;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IAdTrackDepend.class, false);
        if (serviceFromMap != null) {
            iAdTrackDependLJFF = (IAdTrackDepend) serviceFromMap;
        } else {
            iAdTrackDependLJFF = AdTrackDependImpl.LJFF();
        }
        this.LIZ = iAdTrackDependLJFF;
    }
}
