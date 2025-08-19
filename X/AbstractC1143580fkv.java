package X;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import com.ss.android.ugc.aweme.goldbooster_api.entrance.IData;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fkv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public abstract class AbstractC1143580fkv<T extends IData> {
    public View LIZ;
    public FrameLayout LIZIZ;
    public Context LIZJ;

    public abstract View LIZ(Context context, FrameLayout frameLayout);

    public void LIZLLL() {
    }

    public final Context LIZIZ() {
        Context context = this.LIZJ;
        if (context != null) {
            return context;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mContext");
        return null;
    }

    public final View LIZJ() {
        View view = this.LIZ;
        if (view != null) {
            return view;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mView");
        return null;
    }
}
