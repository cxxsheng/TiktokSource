package X;

import Y.AContinuationS676S0100000_28;
import androidx.lifecycle.MutableLiveData;
import bolts.Task;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.awemeservice.api.IAwemeService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModel;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* renamed from: X.10Fo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19257710Fo extends QViewModel {
    public static final /* synthetic */ int c = 0;
    public final MutableLiveData<C19257610Fn> a = new MutableLiveData<>();
    public final IAwemeService b = AwemeService.LJIJI();

    @Override // com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModel, androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        EventBusWrapper.unregister(this);
    }

    public C19257710Fo() {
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
            C19257610Fn value = this.a.getValue();
            boolean zLIZ = C19258010Fr.LIZ(awemeById);
            if (value != null && Intrinsics.areEqual(value.LIZ, str) && value.LIZIZ == zLIZ) {
                return;
            }
            this.a.setValue(new C19257610Fn(str, zLIZ, false));
        }
    }

    public static void Yk1(final C19257710Fo c19257710Fo, final Aweme aweme, int i) {
        final int i2;
        c19257710Fo.getClass();
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        final boolean z = true;
        if (C19258010Fr.LIZ(aweme)) {
            i2 = 0;
        } else {
            aweme.getUserDigg();
            i2 = 1;
        }
        MutableLiveData<C19257610Fn> mutableLiveData = c19257710Fo.a;
        String aid = aweme.getAid();
        if (aid == null) {
            aid = "";
        }
        mutableLiveData.setValue(new C19257610Fn(aid, !C19258010Fr.LIZ(aweme), true));
        Task.callInBackground(new CallableC793120Ux9(i2, i, aweme)).continueWith(new AContinuationS676S0100000_28(new InterfaceC1334070kiA() { // from class: X.10Fp
            @Override // X.InterfaceC1334070kiA
            public final void onSuccess() {
                MutableLiveData<C19257610Fn> mutableLiveData2 = c19257710Fo.a;
                String aid2 = aweme.getAid();
                if (aid2 == null) {
                    aid2 = "";
                }
                mutableLiveData2.setValue(new C19257610Fn(aid2, C19258010Fr.LIZ(aweme), false));
            }

            @Override // X.InterfaceC1334070kiA
            public final void onFail() {
                int userDigg;
                if (z) {
                    userDigg = i2;
                } else {
                    userDigg = aweme.getUserDigg();
                }
                MutableLiveData<C19257610Fn> mutableLiveData2 = c19257710Fo.a;
                String aid2 = aweme.getAid();
                if (aid2 == null) {
                    aid2 = "";
                }
                boolean z2 = true;
                if (userDigg != 1) {
                    z2 = false;
                }
                mutableLiveData2.setValue(new C19257610Fn(aid2, z2, false));
            }
        }, 5), Task.UI_THREAD_EXECUTOR);
    }
}
