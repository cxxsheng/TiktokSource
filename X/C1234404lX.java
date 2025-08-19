package X;

import Y.ACListenerS40S0100000_2;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.dux.filter.DuxFilter;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.04lX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1234404lX {
    public final ArrayList<DuxFilter> LIZ = new ArrayList<>();
    public C1234504lY LIZIZ;

    /* JADX WARN: Multi-variable type inference failed */
    public final void LIZ(ViewGroup viewGroup) {
        int childCount = viewGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View btn = viewGroup.getChildAt(i);
            if (btn instanceof ViewGroup) {
                LIZ((ViewGroup) btn);
            } else if (btn instanceof DuxFilter) {
                Intrinsics.checkNotNullParameter(btn, "btn");
                this.LIZ.add(btn);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(btn, new ACListenerS40S0100000_2(this, 4680));
            }
        }
    }

    public final void LIZIZ(View btn) {
        Intrinsics.checkNotNullParameter(btn, "btn");
        Iterator<DuxFilter> it = this.LIZ.iterator();
        while (it.hasNext()) {
            DuxFilter next = it.next();
            if (!Intrinsics.areEqual(next, btn)) {
                next.setSelected(false);
            }
        }
        DuxFilter duxFilter = (DuxFilter) btn;
        duxFilter.setSelected(true);
        C1234504lY c1234504lY = this.LIZIZ;
        if (c1234504lY != null) {
            c1234504lY.LIZ.invoke(duxFilter);
        }
    }
}
