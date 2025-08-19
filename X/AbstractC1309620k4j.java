package X;

import android.view.View;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0k4j, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public abstract class AbstractC1309620k4j extends C1330400kcF implements Observer<C09BC> {
    public AbstractC1309630k4k h;

    public abstract AbstractC1309630k4k LJIJJLI(View view);

    @Override // X.AbstractC1330370kcC
    public final void onResume() {
    }

    @Override // X.AbstractC1330370kcC
    public final void onStop() {
    }

    @Override // X.AbstractC1330370kcC
    public final void onDestroy() {
        super.onDestroy();
        AbstractC1309630k4k abstractC1309630k4k = this.h;
        if (abstractC1309630k4k != null) {
            abstractC1309630k4k.LJIIJ();
        }
    }

    @Override // X.AbstractC1330370kcC
    public final void onCreate() {
        super.onCreate();
        C1318760kJT c1318760kJT = this.d;
        if (c1318760kJT != null) {
            c1318760kJT.al1("feed_item_params_data", this, false);
            c1318760kJT.al1("on_page_selected", this, false);
            c1318760kJT.al1("on_page_unselected", this, false);
            c1318760kJT.al1("on_page_resume", this, false);
            c1318760kJT.al1("on_page_pause", this, false);
        }
    }

    @Override // X.C1330400kcF, androidx.lifecycle.Observer
    public final /* bridge */ /* synthetic */ void onChanged(Object obj) {
        onChanged((C09BC) obj);
    }

    @Override // X.AbstractC1330370kcC
    public void LJIJ(View view) {
        C1309640k4l c1309640k4l;
        AbstractC1309630k4k abstractC1309630k4k;
        Intrinsics.checkNotNullParameter(view, "view");
        AbstractC1309630k4k abstractC1309630k4kLJIJJLI = LJIJJLI(view);
        this.h = abstractC1309630k4kLJIJJLI;
        if (abstractC1309630k4kLJIJJLI != null) {
            C1318760kJT c1318760kJT = this.d;
            if (c1318760kJT == null) {
                EnsureManager.ensureNotReachHere(new RuntimeException("DataCenter can not be null !!!"));
            } else {
                abstractC1309630k4kLJIJJLI.a = c1318760kJT;
                abstractC1309630k4kLJIJJLI.LJIIIZ(c1318760kJT);
            }
        }
        C1318760kJT c1318760kJT2 = this.d;
        if (c1318760kJT2 != null && (c1309640k4l = (C1309640k4l) c1318760kJT2.get("feed_item_params_data")) != null && (abstractC1309630k4k = this.h) != null) {
            abstractC1309630k4k.LJII(c1309640k4l);
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // X.C1330400kcF
    /* renamed from: LJIJI */
    public final void onChanged(C09BC c09bc) {
        AbstractC1309630k4k abstractC1309630k4k;
        AbstractC1309630k4k abstractC1309630k4k2;
        AbstractC1309630k4k abstractC1309630k4k3;
        if (c09bc != null) {
            String str = c09bc.LIZ;
            switch (str.hashCode()) {
                case 123914621:
                    if (str.equals("on_page_resume") && (abstractC1309630k4k3 = this.h) != null) {
                        abstractC1309630k4k3.LJIIJJI();
                        break;
                    }
                    break;
                case 350216171:
                    if (str.equals("on_page_selected") && (abstractC1309630k4k2 = this.h) != null) {
                        abstractC1309630k4k2.LJIIL();
                        break;
                    }
                    break;
                case 1526053542:
                    str.equals("on_page_pause");
                    break;
                case 1628582276:
                    if (str.equals("on_page_unselected") && (abstractC1309630k4k = this.h) != null) {
                        abstractC1309630k4k.i = false;
                        break;
                    }
                    break;
                case 1809593368:
                    if (str.equals("feed_item_params_data")) {
                        Object obj = c09bc.LIZIZ;
                        if (obj == null) {
                            obj = null;
                        }
                        C1309640k4l c1309640k4l = (C1309640k4l) obj;
                        AbstractC1309630k4k abstractC1309630k4k4 = this.h;
                        if (abstractC1309630k4k4 != null) {
                            abstractC1309630k4k4.LJII(c1309640k4l);
                            break;
                        }
                    }
                    break;
            }
        }
    }
}
