package X;

import com.bytedance.android.live.base.exception.ApiServerException;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.ss.android.ugc.aweme.R;
import io.reactivex.functions.Consumer;

/* renamed from: X.07IW, reason: invalid class name */
/* loaded from: classes34.dex */
public class C07IW implements Consumer<Throwable> {
    public static final C07IW a = new C07IW();

    @Override // io.reactivex.functions.Consumer
    /* renamed from: LIZ, reason: merged with bridge method [inline-methods] */
    public void accept(Throwable th) {
        if (th instanceof ApiServerException) {
            ToastUtil.centerToast(((ApiServerException) th).getPrompt());
        } else {
            ToastUtil.centerToast(R.string.__res_0x7f11a781);
        }
    }
}
