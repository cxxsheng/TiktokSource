package X;

import com.bytedance.dux.toast.DuxToastV2;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.profile.FunctoolsKt;
import com.ss.android.ugc.aweme.profile.panda.utils.PandaLog;
import com.ss.android.ugc.aweme.profile.ui.ProfileCoverCropActivity;
import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.CoroutineExceptionHandler;

/* renamed from: X.0KvV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C537300KvV extends AbstractCoroutineContextElement implements CoroutineExceptionHandler {
    public final /* synthetic */ ProfileCoverCropActivity a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C537300KvV(CoroutineExceptionHandler.Key key, ProfileCoverCropActivity profileCoverCropActivity) {
        super(key);
        this.a = profileCoverCropActivity;
    }

    @Override // kotlinx.coroutines.CoroutineExceptionHandler
    public final void handleException(CoroutineContext coroutineContext, Throwable th) {
        DuxToastV2 duxToastV2 = DuxToastV2.INSTANCE;
        ProfileCoverCropActivity profileCoverCropActivity = this.a;
        DuxToastV2.makeShowSystemToast$default(duxToastV2, profileCoverCropActivity, profileCoverCropActivity.getString(R.string.__res_0x7f112c1b), null, null, 0, false, null, false, 252, null);
        DmtStatusView dmtStatusView = this.a.i;
        if (dmtStatusView != null) {
            dmtStatusView.setVisibility(8);
        }
        String strLIZIZ = FunctoolsKt.LIZIZ(this.a);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("confirmCropOpt fail, error: ");
        sb.append(th.getMessage());
        PandaLog.LIZIZ(strLIZIZ, StringBuilderCache.release(sb));
    }
}
