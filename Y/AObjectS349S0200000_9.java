package Y;

import X.C08VT;
import X.C2274291DtI;
import X.C433430GsM;
import X.C706770RhA;
import X.InterfaceC741680SwN;
import android.app.Activity;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.port.in.edit.DataDiff$Stage;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import com.ss.android.ugc.aweme.tools.infini.debugtool.InfiniSaveDraftComponent;
import com.ss.android.ugc.aweme.tools.infini.music.edit.panel.InfiniMusicPanelComponent;
import com.ss.android.ugc.tools.view.widget.AVAutoRTLImageView;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes2.dex */
public class AObjectS349S0200000_9 implements C08VT {
    public final int $t;
    public Object l0;
    public Object l1;

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        switch (this.$t) {
            case 0:
                onChanged$0(this, obj);
                break;
            case 1:
                onChanged$1(this, obj);
                break;
            case 2:
                onChanged$2(this, obj);
                break;
        }
    }

    public static final void onChanged$0(AObjectS349S0200000_9 aObjectS349S0200000_9, Object obj) {
        ViewGroup.LayoutParams layoutParams = ((AVAutoRTLImageView) aObjectS349S0200000_9.l0).getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        Activity activity = ((C433430GsM) aObjectS349S0200000_9.l1).getActivity();
        Intrinsics.checkNotNull(activity);
        marginLayoutParams.topMargin = C706770RhA.LJIILIIL(activity);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams((AVAutoRTLImageView) aObjectS349S0200000_9.l0, marginLayoutParams);
    }

    public static final void onChanged$2(AObjectS349S0200000_9 aObjectS349S0200000_9, Object obj) {
        if (obj == InfiniWindowsPreviewApi.PackFrom.AIGC_SYNC_UPDATE) {
            ((InfiniSaveDraftComponent) aObjectS349S0200000_9.l0).tL(true);
            Iterator<InterfaceC741680SwN> it = ((InfiniWindowsPreviewApi) aObjectS349S0200000_9.l1).Ae().LJJIJLIJ().iterator();
            while (it.hasNext()) {
                ((InfiniSaveDraftComponent) aObjectS349S0200000_9.l0).ZO0().LIZ(it.next().getData(), DataDiff$Stage.INIT);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void onChanged$1(AObjectS349S0200000_9 aObjectS349S0200000_9, Object obj) {
        Long lValueOf = null;
        T tValueOf = 0;
        if (((Boolean) obj).booleanValue()) {
            Ref.ObjectRef objectRef = (Ref.ObjectRef) aObjectS349S0200000_9.l0;
            AVMusic aVMusicLIZLLL = ((InfiniMusicPanelComponent) aObjectS349S0200000_9.l1).S.LIZLLL();
            if (aVMusicLIZLLL != null) {
                tValueOf = Long.valueOf(aVMusicLIZLLL.id);
            }
            objectRef.element = tValueOf;
            return;
        }
        T t2 = ((Ref.ObjectRef) aObjectS349S0200000_9.l0).element;
        AVMusic aVMusicLIZLLL2 = ((InfiniMusicPanelComponent) aObjectS349S0200000_9.l1).S.LIZLLL();
        if (aVMusicLIZLLL2 != null) {
            lValueOf = Long.valueOf(aVMusicLIZLLL2.id);
        }
        if (Intrinsics.areEqual(t2, lValueOf)) {
            return;
        }
        CreativeStyleToastFactory.LIZJ(C2274291DtI.LJFF((InfiniMusicPanelComponent) aObjectS349S0200000_9.l1), "音乐已修改");
    }

    public AObjectS349S0200000_9(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
    }
}
