package Y;

import X.C0R50;
import X.C0R56;
import X.C0R91;
import X.C1773190w8Q;
import X.C694070R4g;
import X.C694190R4s;
import X.C695260R8v;
import X.InterfaceC699930RQu;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.DiffUtil;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.asve.recorder.RecorderConcatResult;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.album.ui.fragment.MvImageChooseAdapter;
import com.ss.android.ugc.tools.CukaieManifest;
import com.ss.android.ugc.tools.view.widget.CukaieToast;
import java.util.List;

/* loaded from: classes9.dex */
public class ARunnableS80S0300000_16 implements Runnable {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$t) {
            case 0:
                run$0(this);
                break;
            case 1:
                run$1(this);
                break;
            case 2:
                run$2(this);
                break;
        }
    }

    public String toString() {
        return this.$t + "_" + super.toString();
    }

    public static final void run$0(ARunnableS80S0300000_16 aRunnableS80S0300000_16) {
        ((MvImageChooseAdapter) aRunnableS80S0300000_16.l0).LLLLLLJ((DiffUtil.DiffResult) aRunnableS80S0300000_16.l1, (List) aRunnableS80S0300000_16.l2);
    }

    public static final void run$2(ARunnableS80S0300000_16 aRunnableS80S0300000_16) {
        C695260R8v c695260R8v = (C695260R8v) aRunnableS80S0300000_16.l0;
        C0R91 c0r91 = (C0R91) aRunnableS80S0300000_16.l1;
        RecorderConcatResult recorderConcatResult = (RecorderConcatResult) aRunnableS80S0300000_16.l2;
        c695260R8v.getClass();
        c0r91.LIZ(recorderConcatResult.a, recorderConcatResult.b, recorderConcatResult.c, c695260R8v.LIZJ);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void run$1(ARunnableS80S0300000_16 aRunnableS80S0300000_16) {
        C694190R4s c694190R4s = (C694190R4s) aRunnableS80S0300000_16.l0;
        Integer num = (Integer) aRunnableS80S0300000_16.l1;
        C0R56 c0r56 = (C0R56) aRunnableS80S0300000_16.l2;
        c694190R4s.getClass();
        InterfaceC699930RQu interfaceC699930RQuLJFF = CukaieManifest.LJFF();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("StartRecordingCommandEventHandlerFactory:startRecordWithResult:");
        sb.append(num);
        interfaceC699930RQuLJFF.d(StringBuilderCache.release(sb));
        if (num.intValue() == 0) {
            if (!((Boolean) c694190R4s.LIZJ.x1.getValue()).booleanValue()) {
                c694190R4s.LIZJ.B0(c0r56);
                return;
            }
            return;
        }
        int iIntValue = num.intValue();
        InterfaceC699930RQu interfaceC699930RQuLJFF2 = CukaieManifest.LJFF();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("StartRecordingCommandEventHandlerFactory:onStartRecordFailed ");
        sb2.append(iIntValue);
        interfaceC699930RQuLJFF2.d(StringBuilderCache.release(sb2));
        c694190R4s.LIZJ.u0(new C694070R4g(iIntValue));
        AppCompatActivity appCompatActivity = c694190R4s.LIZ;
        CukaieToast.LJ.getClass();
        C1773190w8Q.LIZ(R.string.__res_0x7f11768a, 0, appCompatActivity).LIZ();
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("start record failed, error code: ");
        sb3.append(iIntValue);
        C0R50 c0r50 = new C0R50(StringBuilderCache.release(sb3));
        c0r50.LIZ = 1;
        c694190R4s.LIZJ.a81(c0r50);
    }

    public ARunnableS80S0300000_16(Object obj, Object obj2, Object obj3, int i) {
        this.$t = i;
        this.l0 = obj2;
        this.l1 = obj;
        this.l2 = obj3;
    }
}
