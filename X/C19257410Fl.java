package X;

import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.awemeservice.api.IAwemeService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModel;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* renamed from: X.10Fl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19257410Fl extends QViewModel {
    public static final /* synthetic */ int c = 0;
    public final MutableLiveData<C19257510Fm> a = new MutableLiveData<>();
    public final IAwemeService b = AwemeService.LJIJI();

    @Override // com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModel, androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        EventBusWrapper.unregister(this);
    }

    public C19257410Fl() {
        EventBusWrapper.register(this);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onVideoEvent(C21629419e5 event) {
        String str;
        Aweme awemeById;
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.LIZ == 13) {
            Object obj = event.LIZIZ;
            if (!(obj instanceof String) || (str = (String) obj) == null || (awemeById = this.b.getAwemeById(str)) == null) {
                return;
            }
            C19257510Fm value = this.a.getValue();
            boolean zLIZ = C19257910Fq.LIZ(awemeById);
            if (value != null && Intrinsics.areEqual(value.LIZ, str) && value.LIZIZ == zLIZ) {
                return;
            }
            this.a.setValue(new C19257510Fm(str, zLIZ, false));
        }
    }
}
