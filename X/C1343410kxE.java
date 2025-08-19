package X;

import android.app.Activity;
import android.content.DialogInterface;
import android.os.Message;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.ies.uikit.dialog.AlertDialog;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.share.ShareDependServiceImpl;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kxE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1343410kxE implements WeakHandler.IHandler {
    public static final /* synthetic */ int f = 0;
    public final Activity a;
    public final String b;
    public final WeakHandler c;
    public Object d;
    public WeakReference<AlertDialog> e;

    @Override // com.bytedance.common.utility.collection.WeakHandler.IHandler
    public final void handleMsg(Message msg) {
        AlertDialog alertDialog;
        Intrinsics.checkNotNullParameter(msg, "msg");
        WeakReference<AlertDialog> weakReference = this.e;
        if (weakReference != null && (alertDialog = weakReference.get()) != null) {
            alertDialog.dismiss();
        }
        Activity activity = this.a;
        if (activity != null && !activity.isFinishing()) {
            int i = msg.what;
            if (i == 1) {
                AlertDialog.Builder builder = new AlertDialog.Builder(this.a);
                builder.setTitle(R.string.tip);
                builder.setMessage(R.string.__res_0x7f116154);
                builder.setPositiveButton(R.string.__res_0x7f111e60, (DialogInterface.OnClickListener) null);
                builder.show();
                return;
            }
            if (i == 2) {
                AlertDialog.Builder builder2 = new AlertDialog.Builder(this.a);
                builder2.setTitle(R.string.tip);
                builder2.setMessage(R.string.__res_0x7f116345);
                builder2.setPositiveButton(R.string.__res_0x7f111e60, (DialogInterface.OnClickListener) null);
                builder2.show();
                return;
            }
            if (i != 3) {
                return;
            }
            ShareDependServiceImpl.LJJLIIIJ().LJJIZ(this.a, this.d, this.b);
        }
    }

    public C1343410kxE(Activity mContext, String effectId) {
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        Intrinsics.checkNotNullParameter(effectId, "effectId");
        this.a = mContext;
        this.b = effectId;
        WeakHandler weakHandler = new WeakHandler(this);
        QmiHandler.setName2(weakHandler, "ReuseStickerUpdateAppHelper_<init>_mHandler");
        this.c = weakHandler;
    }
}
