package X;

import android.widget.TextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImDoShineMsgSettings;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0MGR, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0MGR implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ C0MGN a;
    public final /* synthetic */ boolean b;

    public C0MGR(C0MGN c0mgn, boolean z) {
        this.a = c0mgn;
        this.b = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        TextView textView;
        TextView textView2;
        String strLIZ;
        C319880CZb c319880CZbLIZJ;
        TextView textView3 = this.a.Y4;
        if (textView3 != null) {
            textView3.setVisibility(0);
        }
        C0MGN c0mgn = this.a;
        TextView textView4 = c0mgn.Y4;
        if (textView4 != null) {
            C0MZ4 c0mz4LIZ = ImDoShineMsgSettings.LIZ(c0mgn.Z2().getMsgType());
            if (c0mz4LIZ == null || (c319880CZbLIZJ = c0mz4LIZ.LIZJ()) == null || (strLIZ = c319880CZbLIZJ.LIZ()) == null) {
                strLIZ = C0FEA.LIZ(R.string.__res_0x7f114d56);
            }
            textView4.setText(strLIZ);
        }
        if (this.b) {
            TextView textView5 = this.a.Y4;
            if (((textView5 != null && textView5.getWidth() == 0) || ((textView = this.a.Y4) != null && textView.getMeasuredWidth() == 0)) && (textView2 = this.a.Y4) != null) {
                textView2.requestLayout();
            }
        }
    }
}
