package X;

import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.search.SearchTextCopyParams;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XtL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public abstract class AbstractC867200XtL implements InterfaceC1655880t5D {
    public ViewGroup LIZ;
    public View LIZIZ;
    public InterfaceC867220XtN LIZJ;
    public Aweme LIZLLL;
    public TransmitHandler LJ;
    public DmtTextView LJFF;
    public View LJI;
    public C1384470m1S LJII;
    public String LJIIIIZZ;
    public LinkedHashMap<String, String> LJIIIZ;
    public boolean LJIIJ;
    public final RunnableC867190XtK LJIIJJI = new Runnable() { // from class: X.0XtK
        public CallbackRunnable _d_p;

        /* JADX WARN: Removed duplicated region for block: B:40:0x00c1  */
        /* JADX WARN: Removed duplicated region for block: B:46:0x00ed  */
        /* JADX WARN: Removed duplicated region for block: B:49:0x0111  */
        @Override // java.lang.Runnable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void run() throws java.lang.Throwable {
            /*
                Method dump skipped, instructions count: 732
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: X.RunnableC867190XtK.run():void");
        }
    };

    public void LJ(DmtTextView textView) {
        Intrinsics.checkNotNullParameter(textView, "textView");
    }

    public abstract int LJFF();

    public int LJI() {
        return R.drawable.__res_0x7f0855ef;
    }

    public float LJII(float f) {
        return f;
    }

    public abstract void LJIIIIZZ();

    @Override // X.InterfaceC1655880t5D
    public final void LIZ(boolean z) {
        TransmitHandler transmitHandler;
        ViewGroup viewGroup = this.LIZ;
        if ((viewGroup == null || viewGroup.getVisibility() != 0) && (transmitHandler = this.LJ) != null) {
            QmiHandler.removeCallbacks2(transmitHandler, this.LJIIJJI);
        }
        this.LJ = null;
        if (z) {
            ViewGroup viewGroup2 = this.LIZ;
            if (viewGroup2 != null) {
                viewGroup2.setVisibility(8);
            }
            View view = this.LJI;
            if (view != null) {
                view.setAlpha(1.0f);
            }
            View view2 = this.LJI;
            if (view2 != null) {
                view2.setVisibility(0);
            }
            ViewGroup viewGroup3 = this.LIZ;
            if (viewGroup3 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroup3);
            }
            this.LIZ = null;
            this.LJFF = null;
        }
    }

    @Override // X.InterfaceC1655880t5D
    public final void LIZJ(String str, LinkedHashMap<String, String> linkedHashMap) {
        this.LJIIIIZZ = str;
        this.LJIIIZ = linkedHashMap;
    }

    @Override // X.InterfaceC1655880t5D
    public final void LIZIZ(ViewGroup viewGroup, View view, Aweme aweme, String str, InterfaceC867220XtN interfaceC867220XtN) {
        LIZLLL(viewGroup, view, aweme, str, interfaceC867220XtN, null);
    }

    public final void LIZLLL(ViewGroup viewGroup, View view, Aweme aweme, String str, InterfaceC867220XtN interfaceC867220XtN, View view2) {
        long jIntValue;
        SearchTextCopyParams searchTextCopyParams;
        Integer showDelay;
        if (viewGroup != null && viewGroup.getVisibility() != 0 && C867210XtM.LIZIZ(aweme)) {
            if (this.LJ != null) {
                LIZ(true);
            }
            this.LIZ = viewGroup;
            this.LIZIZ = view;
            this.LIZLLL = aweme;
            this.LJI = view2;
            this.LJIIIIZZ = str;
            this.LIZJ = interfaceC867220XtN;
            TransmitHandler transmitHandler = new TransmitHandler();
            QmiHandler.setName2(transmitHandler, "SearchTextCopyButtonWrapper_bind_handler");
            TransmitHandler transmitHandler2 = transmitHandler;
            this.LJ = transmitHandler2;
            if (transmitHandler2 != null) {
                RunnableC867190XtK runnableC867190XtK = this.LJIIJJI;
                if (aweme != null && (searchTextCopyParams = aweme.textCopyParams) != null && (showDelay = searchTextCopyParams.getShowDelay()) != null) {
                    jIntValue = showDelay.intValue() * 1000;
                } else {
                    jIntValue = 0;
                }
                transmitHandler2.postDelayed(runnableC867190XtK, jIntValue);
            }
        }
    }
}
