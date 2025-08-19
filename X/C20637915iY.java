package X;

import android.view.View;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.common.util.NetworkUtils;
import com.ss.android.ugc.aweme.im.sdk.providedservices.IMExternalMessageSplitService;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;
import t.TimonTransmit;

/* renamed from: X.15iY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20637915iY {
    public static final /* synthetic */ int LJ = 0;
    public final InterfaceC20638115ia LIZ;
    public final InterfaceC2348901GqL LIZIZ;
    public final int LIZJ;
    public boolean LIZLLL;

    public final void LIZ(boolean z) {
        boolean z2;
        InterfaceC20638115ia interfaceC20638115ia = this.LIZ;
        if (interfaceC20638115ia == null || !NetworkUtils.isNetworkAvailable(interfaceC20638115ia.getContainerView().getContext())) {
            return;
        }
        C20637415iT c20637415iT = C20637415iT.LIZ;
        c20637415iT.getClass();
        C19511611Ff c19511611Ff = C20637415iT.LIZLLL;
        KProperty<?>[] kPropertyArr = C20637415iT.LIZIZ;
        if (!c19511611Ff.LIZ(c20637415iT, kPropertyArr[1]) && C20637415iT.LIZLLL() && IMExternalMessageSplitService.createIIMMessageSplitServicebyMonsterPlugin(false).hasFamiliarTopData()) {
            z2 = true;
        } else {
            z2 = false;
        }
        c19511611Ff.LIZIZ(c20637415iT, kPropertyArr[1], true);
        if (z2) {
            this.LIZ.LJ();
        } else if (IMExternalMessageSplitService.createIIMMessageSplitServicebyMonsterPlugin(false).hasUnreadSessionData() && (z || C20637415iT.LJFF || C20637415iT.LJI)) {
            this.LIZ.LJ();
        }
        C20637415iT.LJFF = false;
        C20637415iT.LJI = false;
    }

    public C20637915iY(InterfaceC20638115ia interfaceC20638115ia, InterfaceC2348901GqL pullExtendContent) {
        Intrinsics.checkNotNullParameter(pullExtendContent, "pullExtendContent");
        this.LIZ = interfaceC20638115ia;
        this.LIZIZ = pullExtendContent;
        this.LIZLLL = true;
        if (interfaceC20638115ia != null) {
            interfaceC20638115ia.setIsFamiliar(true);
            interfaceC20638115ia.setContent(pullExtendContent);
            interfaceC20638115ia.setPullExtendEnabled(false);
        }
        this.LIZJ = C20637615iV.LIZ() ? 1 : 0;
    }

    public final void LIZIZ(boolean z, final boolean z2) {
        View containerView;
        if (this.LIZJ == 1) {
            C20637415iT c20637415iT = C20637415iT.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("titleArea - update visible2User, atTop = ");
            sb.append(z2);
            String msg = StringBuilderCache.release(sb);
            c20637415iT.getClass();
            Intrinsics.checkNotNullParameter(msg, "msg");
            boolean zLIZ = false;
            if (z) {
                if (this.LIZLLL) {
                    this.LIZLLL = false;
                    InterfaceC20638115ia interfaceC20638115ia = this.LIZ;
                    if (interfaceC20638115ia != null && (containerView = interfaceC20638115ia.getContainerView()) != null) {
                        TimonTransmit.android_view_View_postDelayed(containerView, new Runnable() { // from class: X.15iZ
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                this.a.LIZ(z2);
                            }
                        }, 50L);
                        return;
                    }
                    return;
                }
                LIZ(z2);
                return;
            }
            InterfaceC20638115ia interfaceC20638115ia2 = this.LIZ;
            if (interfaceC20638115ia2 != null) {
                zLIZ = interfaceC20638115ia2.LIZ();
            }
            C20637415iT.LJI = zLIZ;
            InterfaceC20638115ia interfaceC20638115ia3 = this.LIZ;
            if (interfaceC20638115ia3 == null) {
                return;
            }
            interfaceC20638115ia3.LIZLLL();
        }
    }
}
