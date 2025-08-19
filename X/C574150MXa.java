package X;

import android.app.Activity;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.base.utils.ViewUtils;

/* renamed from: X.0MXa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public class C574150MXa<DATA> extends RecyclerView.ViewHolder {
    public void bind(DATA data, int i) {
    }

    public void k2() {
    }

    public void j2() {
        C1720800ulv.LIZIZ(this.itemView);
    }

    public final FragmentActivity i2() {
        Activity activity = ViewUtils.getActivity(this.itemView);
        if (activity instanceof FragmentActivity) {
            return (FragmentActivity) activity;
        }
        return null;
    }

    public C574150MXa(View view) {
        super(view);
        k2();
        j2();
    }

    public final <T> T h2(int i) {
        T t2 = (T) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, i);
        if (t2 == null) {
            return null;
        }
        return t2;
    }
}
