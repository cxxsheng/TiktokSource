package X;

import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.xr.business.chat.MsgContent;
import com.bytedance.android.xr.business.chat.view.XrBottomDialogFragment;
import com.bytedance.android.xr.fusion.XrAvCallActivity;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xA6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1812670xA6 implements InterfaceC1812690xA8 {
    public final Context LIZ;
    public String LIZIZ;
    public WeakReference<XrBottomDialogFragment> LIZJ;
    public final CopyOnWriteArrayList<InterfaceC1812690xA8> LIZLLL;
    public InterfaceC1828090xYy LJ;

    public final void LIZLLL() {
        XrBottomDialogFragment xrBottomDialogFragment;
        XrBottomDialogFragment xrBottomDialogFragment2;
        WeakReference<XrBottomDialogFragment> weakReference = this.LIZJ;
        if (weakReference != null && (xrBottomDialogFragment2 = weakReference.get()) != null) {
            xrBottomDialogFragment2.dismiss();
        }
        WeakReference<XrBottomDialogFragment> weakReference2 = this.LIZJ;
        if (weakReference2 != null && (xrBottomDialogFragment = weakReference2.get()) != null) {
            xrBottomDialogFragment.registerXrEditTextListener(null);
        }
        this.LIZJ = null;
    }

    public C1812670xA6(XrAvCallActivity mContext) {
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        this.LIZ = mContext;
        this.LIZLLL = new CopyOnWriteArrayList<>();
    }

    @Override // X.InterfaceC1812690xA8
    public final void LIZ(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        this.LIZIZ = text;
        CopyOnWriteArrayList<InterfaceC1812690xA8> copyOnWriteArrayList = this.LIZLLL;
        if (copyOnWriteArrayList != null) {
            Iterator<InterfaceC1812690xA8> it = copyOnWriteArrayList.iterator();
            while (it.hasNext()) {
                it.next().LIZ(text);
            }
        }
    }

    public final void LIZJ(InterfaceC1812690xA8 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (!this.LIZLLL.contains(listener)) {
            this.LIZLLL.add(listener);
        }
    }

    public final void LJ(InterfaceC1812690xA8 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (this.LIZLLL.contains(listener)) {
            this.LIZLLL.remove(listener);
        }
    }

    @Override // X.InterfaceC1812690xA8
    public final boolean LIZIZ(String str) {
        CopyOnWriteArrayList<InterfaceC1812690xA8> copyOnWriteArrayList = this.LIZLLL;
        boolean z = false;
        if (copyOnWriteArrayList != null) {
            Iterator<InterfaceC1812690xA8> it = copyOnWriteArrayList.iterator();
            loop0: while (true) {
                z = false;
                while (it.hasNext()) {
                    InterfaceC1812690xA8 next = it.next();
                    if (z || next.LIZIZ(str)) {
                        z = true;
                    }
                }
            }
        }
        return z;
    }

    public final void LJFF(C1811360x7z params) {
        Intrinsics.checkNotNullParameter(params, "params");
        C1828010xYq c1828010xYq = XrBottomDialogFragment.Companion;
        String str = params.LIZ;
        String str2 = this.LIZIZ;
        if (str2 == null) {
            str2 = "";
        }
        ArrayList<MsgContent> arrayList = C1812680xA7.LIZ;
        c1828010xYq.getClass();
        XrBottomDialogFragment xrBottomDialogFragmentLIZ = C1828010xYq.LIZ(str, 100, str2, arrayList);
        xrBottomDialogFragmentLIZ.registerXrEditTextListener(this);
        InterfaceC1828090xYy interfaceC1828090xYy = this.LJ;
        if (interfaceC1828090xYy != null) {
            xrBottomDialogFragmentLIZ.registerXrMsgVieVisibilityChangeListener(interfaceC1828090xYy);
        }
        try {
            Context context = this.LIZ;
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            xrBottomDialogFragmentLIZ.show(((FragmentActivity) context).getSupportFragmentManager(), "reply");
        } catch (IllegalStateException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.x.bu.cha.con2.xrc3", "comskey", "java/lang/IllegalStateException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        WeakReference<XrBottomDialogFragment> weakReference = new WeakReference<>(xrBottomDialogFragmentLIZ);
        this.LIZJ = weakReference;
        C1812680xA7.LIZIZ = weakReference;
    }
}
