package X;

import com.bytedance.dux.toast.DuxToastV2;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.profile.FunctoolsKt;
import com.ss.android.ugc.aweme.profile.panda.utils.ErrorToastException;
import com.ss.android.ugc.aweme.profile.panda.utils.PandaLog;
import com.ss.android.ugc.aweme.profile.ui.CropActivity;
import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.CoroutineExceptionHandler;

/* renamed from: X.0KvU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C537290KvU extends AbstractCoroutineContextElement implements CoroutineExceptionHandler {
    public final /* synthetic */ CropActivity a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C537290KvU(CoroutineExceptionHandler.Key key, CropActivity cropActivity) {
        super(key);
        this.a = cropActivity;
    }

    @Override // kotlinx.coroutines.CoroutineExceptionHandler
    public final void handleException(CoroutineContext coroutineContext, Throwable th) {
        String strLIZIZ = FunctoolsKt.LIZIZ(this.a);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("confirmCropOpt fail, error: ");
        sb.append(th.getMessage());
        PandaLog.LIZIZ(strLIZIZ, StringBuilderCache.release(sb));
        if (th instanceof ErrorToastException) {
            DuxToastV2.makeShowSystemToast$default(DuxToastV2.INSTANCE, this.a, ((ErrorToastException) th).getToastText(), null, null, 0, false, null, false, 252, null);
            return;
        }
        DuxToastV2 duxToastV2 = DuxToastV2.INSTANCE;
        CropActivity cropActivity = this.a;
        DuxToastV2.makeShowSystemToast$default(duxToastV2, cropActivity, cropActivity.getString(R.string.__res_0x7f112c1b), null, null, 0, false, null, false, 252, null);
    }
}
