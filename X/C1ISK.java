package X;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.closefriends.api.model.MomentTabState;
import com.ss.android.ugc.aweme.closefriends.feed.service.CloseFriendsFeedBaseServiceImpl;
import com.ss.android.ugc.aweme.closefriends.service.ICloseFriendsFeedBaseService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.im.service.share.callback.SimpleImShareCallback;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1ISK, reason: invalid class name */
/* loaded from: classes49.dex */
public final class C1ISK implements ICloseFriendsFeedBaseService {
    public static final C1ISK LIZIZ = new C1ISK();
    public final /* synthetic */ ICloseFriendsFeedBaseService LIZ;

    @Override // com.ss.android.ugc.aweme.closefriends.service.ICloseFriendsFeedBaseService
    public final boolean LIZIZ(Aweme aweme) {
        return this.LIZ.LIZIZ(aweme);
    }

    @Override // com.ss.android.ugc.aweme.closefriends.service.ICloseFriendsFeedBaseService
    public final void LJ() {
        this.LIZ.LJ();
    }

    @Override // com.ss.android.ugc.aweme.closefriends.service.ICloseFriendsFeedBaseService
    public final Object LJFF(int i, int i2, int i3, Aweme aweme, String enterFrom) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        return this.LIZ.LJFF(i, i2, i3, aweme, enterFrom);
    }

    @Override // com.ss.android.ugc.aweme.closefriends.service.ICloseFriendsFeedBaseService
    public final void LJI(FragmentActivity fragmentActivity, Aweme aweme, SimpleImShareCallback simpleImShareCallback, Map<String, String> map, Bundle bundle) {
        Intrinsics.checkNotNullParameter(fragmentActivity, "fragmentActivity");
        this.LIZ.LJI(fragmentActivity, aweme, simpleImShareCallback, map, bundle);
    }

    @Override // com.ss.android.ugc.aweme.closefriends.service.ICloseFriendsFeedBaseService
    public final void LJII(Activity activity, Aweme aweme, String str) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.LIZ.LJII(activity, aweme, str);
    }

    @Override // com.ss.android.ugc.aweme.closefriends.service.ICloseFriendsFeedBaseService
    public final boolean LJIIIIZZ(Aweme aweme) {
        return this.LIZ.LJIIIIZZ(aweme);
    }

    @Override // com.ss.android.ugc.aweme.closefriends.service.ICloseFriendsFeedBaseService
    public final Object LJIIIZ() {
        return this.LIZ.LJIIIZ();
    }

    @Override // com.ss.android.ugc.aweme.closefriends.service.ICloseFriendsFeedBaseService
    public final InterfaceC972670bJG LJIIJ() {
        return this.LIZ.LJIIJ();
    }

    @Override // com.ss.android.ugc.aweme.closefriends.service.ICloseFriendsFeedBaseService
    public final void LJIIJJI(Context context, LifecycleOwner lifecycleOwner, Function0<Bundle> function0, Function0<? extends Function1<? super Boolean, ? extends DialogFragment>> function02, Function0<? extends Function1<? super MomentTabState, Unit>> function03) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        this.LIZ.LJIIJJI(context, lifecycleOwner, function0, function02, function03);
    }

    @Override // com.ss.android.ugc.aweme.closefriends.service.ICloseFriendsFeedBaseService
    public final boolean LJIIL(Aweme aweme) {
        return this.LIZ.LJIIL(aweme);
    }

    @Override // com.ss.android.ugc.aweme.closefriends.service.ICloseFriendsFeedBaseService
    public final InterfaceC1658650t9g LJIILIIL() {
        return this.LIZ.LJIILIIL();
    }

    @Override // com.ss.android.ugc.aweme.closefriends.service.ICloseFriendsFeedBaseService
    public final boolean LJIILJJIL(Aweme aweme) {
        return this.LIZ.LJIILJJIL(aweme);
    }

    @Override // com.ss.android.ugc.aweme.closefriends.service.ICloseFriendsFeedBaseService
    public final Aweme LJIILL(Aweme aweme) {
        return this.LIZ.LJIILL(aweme);
    }

    @Override // com.ss.android.ugc.aweme.closefriends.service.ICloseFriendsFeedBaseService
    public final boolean LJIILLIIL(Aweme aweme) {
        return this.LIZ.LJIILLIIL(aweme);
    }

    public C1ISK() {
        ICloseFriendsFeedBaseService iCloseFriendsFeedBaseServiceLIZ;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ICloseFriendsFeedBaseService.class, false);
        if (serviceFromMap != null) {
            iCloseFriendsFeedBaseServiceLIZ = (ICloseFriendsFeedBaseService) serviceFromMap;
        } else {
            iCloseFriendsFeedBaseServiceLIZ = CloseFriendsFeedBaseServiceImpl.LIZ();
        }
        this.LIZ = iCloseFriendsFeedBaseServiceLIZ;
    }
}
