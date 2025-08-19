package X;

import android.content.Context;
import android.os.Bundle;
import android.os.Message;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.presenter.UserResponse;
import java.util.concurrent.ExecutionException;

/* renamed from: X.0Gin, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C427500Gin extends RecyclerView.ViewHolder implements WeakHandler.IHandler {
    @Override // com.bytedance.common.utility.collection.WeakHandler.IHandler
    public void handleMsg(Message message) {
        Context context = this.itemView.getContext();
        Object cause = message.obj;
        int i = message.what;
        if (cause instanceof ExecutionException) {
            cause = ((Throwable) cause).getCause();
        }
        if (cause instanceof ApiServerException) {
            DmtToast.makeNegativeToast(context, ((ApiServerException) cause).getErrorMsg()).show();
            return;
        }
        if (cause instanceof Exception) {
            DmtToast.makeNegativeToast(context, R.string.__res_0x7f11622c).show();
            return;
        }
        if (i == C19512111Fk.LIZIZ.getMessageProfile()) {
            if (!(cause instanceof User)) {
                if (!(cause instanceof UserResponse)) {
                    return;
                } else {
                    ((UserResponse) cause).getUser();
                }
            }
            new Bundle();
            throw null;
        }
    }
}
