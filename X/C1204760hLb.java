package X;

import android.animation.Animator;
import android.app.Activity;
import android.content.Context;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Interpolator;
import android.widget.EditText;
import androidx.core.view.animation.PathInterpolatorCompat;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.search.utils.SearchTool;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.util.HashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hLb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1204760hLb {
    public InterfaceC1204840hLj LIZ;
    public View LIZIZ;
    public View LIZJ;
    public Pair<Integer, Integer> LJFF;
    public InterfaceC1204310hKs LJIIIIZZ;
    public int LJIIJ;
    public int LJIIJJI;
    public final Interpolator LJIIL;
    public Animator.AnimatorListener LJIILIIL;
    public Boolean LJIILJJIL;
    public final HandlerC1204790hLe LJIILL;
    public final C1204750hLa LJIILLIIL;
    public long LJIIZILJ;
    public long LJIJ;
    public boolean LIZLLL = true;
    public int LJ = -1;
    public final SparseArray<InterfaceC1204880hLn> LJI = new SparseArray<>();
    public final SparseArray<View> LJII = new SparseArray<>();
    public final String LJIIIZ = "BottomPanelAnimatorManager";

    public final Integer LIZLLL() {
        int size = this.LJII.size();
        Integer numValueOf = null;
        for (int i = 0; i < size; i++) {
            int iKeyAt = this.LJII.keyAt(i);
            if (this.LJII.get(iKeyAt).getVisibility() == 0) {
                numValueOf = Integer.valueOf(iKeyAt);
            } else {
                this.LJII.get(iKeyAt).setVisibility(8);
            }
        }
        return numValueOf;
    }

    /* JADX WARN: Type inference failed for: r0v8, types: [X.0hLa] */
    public C1204760hLb() {
        Interpolator interpolatorCreate = PathInterpolatorCompat.create(0.15f, 0.12f, 0.0f, 1.0f);
        Intrinsics.checkNotNullExpressionValue(interpolatorCreate, "create(...)");
        this.LJIIL = interpolatorCreate;
        final Looper looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper = C1204830hLi.LIZ;
        if (looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper == null) {
            looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper();
            Intrinsics.checkNotNullExpressionValue(looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper, "getMainLooper(...)");
        }
        TransmitHandler transmitHandler = new TransmitHandler(looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper) { // from class: X.0hLe
            @Override // android.os.Handler
            public final void handleMessage(Message msg) {
                InterfaceC1204310hKs interfaceC1204310hKs;
                try {
                    StackCarrier.replay(msg);
                    Intrinsics.checkNotNullParameter(msg, "msg");
                    super.handleMessage(msg);
                    int i = msg.what;
                    this.r.LIZIZ(i, (Integer) msg.obj);
                    if (i == -1 && (interfaceC1204310hKs = this.r.LJIIIIZZ) != null) {
                        interfaceC1204310hKs.onPanelChange(-1, null);
                    }
                } finally {
                    StackCarrier.restore();
                }
            }
        };
        QmiHandler.setName2(transmitHandler, "BottomPanelAnimatorManager_<init>");
        this.LJIILL = (HandlerC1204790hLe) transmitHandler;
        this.LJIILLIIL = new InterfaceC1215450hcq() { // from class: X.0hLa
            public int LIZ;
            public int LIZIZ;

            @Override // X.InterfaceC1215450hcq
            public final void LIZJ() {
                int iLIZ;
                String str = this.LIZJ.LJIIIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onKeyboardAnimationStart ");
                sb.append(this.LIZJ.LJ());
                sb.append(" currentPanelType=");
                sb.append(this.LIZJ.LJ);
                C1181130gjU.LIZJ(str, StringBuilderCache.release(sb));
                C1204760hLb c1204760hLb = this.LIZJ;
                if (c1204760hLb.LJ == -1) {
                    c1204760hLb.LJFF = new Pair<>(-1, -2);
                }
                if (this.LIZJ.LJ()) {
                    if (this.LIZIZ > 0) {
                        iLIZ = this.LIZJ.LIZ(-2);
                    } else {
                        iLIZ = 0;
                    }
                    this.LIZ = iLIZ;
                    View view = this.LIZJ.LIZIZ;
                    if (view != null) {
                        C1205360hMZ.LIZLLL(view);
                    }
                    this.LIZJ.getClass();
                    this.LIZJ.getClass();
                }
            }

            @Override // X.InterfaceC1215450hcq
            public final void LIZ(long j) {
                String str = this.LIZJ.LJIIIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onKeyboardAnimationEnd ");
                sb.append(this.LIZJ.LJ());
                sb.append(" duration=");
                sb.append(j);
                C1181130gjU.LIZJ(str, StringBuilderCache.release(sb));
                if (this.LIZJ.LJ()) {
                    C1204760hLb c1204760hLb = this.LIZJ;
                    boolean z = true;
                    if (this.LIZ == 0) {
                        c1204760hLb.LJIIZILJ = j;
                        Keva keva = C03UJ.LIZ;
                        if (keva != null) {
                            keva.storeLong("key_board_animator_duration_down", j);
                        }
                    } else {
                        c1204760hLb.LJIJ = j;
                        Keva keva2 = C03UJ.LIZ;
                        if (keva2 != null) {
                            keva2.storeLong("key_board_animator_duration_up", j);
                        }
                    }
                    this.LIZJ.getClass();
                    this.LIZJ.getClass();
                    C1204760hLb c1204760hLb2 = this.LIZJ;
                    InterfaceC1204310hKs interfaceC1204310hKs = c1204760hLb2.LJIIIIZZ;
                    if (interfaceC1204310hKs != null) {
                        int i = c1204760hLb2.LJ;
                        if (this.LIZ != 0) {
                            z = false;
                        }
                        interfaceC1204310hKs.LIZ(i, z);
                    }
                }
            }

            @Override // X.InterfaceC1215450hcq
            public final void LIZIZ(int i, int i2) {
                boolean z;
                int i3;
                ViewGroup.MarginLayoutParams marginLayoutParams;
                InterfaceC1204840hLj interfaceC1204840hLj;
                if (this.LIZIZ < i) {
                    z = true;
                } else {
                    z = false;
                }
                this.LIZIZ = i;
                if (this.LIZJ.LJ()) {
                    if (i2 > 0 && z) {
                        i3 = i - i2;
                    } else {
                        i3 = i;
                    }
                    C1204570hLI.LIZ(this.LIZJ.LIZIZ, i3);
                    if (z && (interfaceC1204840hLj = this.LIZJ.LIZ) != null) {
                        interfaceC1204840hLj.LIZIZ();
                    }
                    View view = this.LIZJ.LIZJ;
                    if (view != null) {
                        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                        if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                            marginLayoutParams.bottomMargin = i3;
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, marginLayoutParams);
                        }
                    }
                    String str = this.LIZJ.LJIIIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onKeyboardProgress keyboardHeight");
                    sb.append(i);
                    sb.append(" bottomHeight ");
                    sb.append(i3);
                    sb.append(" fromValue");
                    sb.append(this.LIZ);
                    C1181130gjU.LIZJ(str, StringBuilderCache.release(sb));
                    this.LIZJ.getClass();
                    this.LIZJ.getClass();
                }
            }
        };
    }

    public final boolean LJ() {
        boolean z;
        Pair<Integer, Integer> pair;
        Pair<Integer, Integer> pair2;
        if (!Intrinsics.areEqual(this.LJIILJJIL, Boolean.TRUE)) {
            return false;
        }
        Pair<Integer, Integer> pair3 = this.LJFF;
        if (pair3 != null && pair3.getFirst().intValue() == -1) {
            z = true;
        } else {
            z = false;
        }
        if (z && (pair2 = this.LJFF) != null && pair2.getSecond().intValue() == -2) {
            return true;
        }
        Pair<Integer, Integer> pair4 = this.LJFF;
        if (pair4 == null || pair4.getFirst().intValue() != -2 || (pair = this.LJFF) == null || pair.getSecond().intValue() != -1) {
            return false;
        }
        return true;
    }

    public final int LIZ(int i) {
        return this.LJI.get(i).LIZ();
    }

    public final void LJI(int i, Integer num) {
        InterfaceC1204310hKs interfaceC1204310hKs;
        if (SearchTool.LJIIJ()) {
            LIZIZ(i, num);
            if (i == -1 && (interfaceC1204310hKs = this.LJIIIIZZ) != null) {
                interfaceC1204310hKs.onPanelChange(-1, null);
                return;
            }
            return;
        }
        QmiHandler.removeCallbacksAndMessages2(this.LJIILL, null);
        Message messageObtainMessage = obtainMessage(i);
        Intrinsics.checkNotNullExpressionValue(messageObtainMessage, "obtainMessage(...)");
        messageObtainMessage.obj = num;
        sendMessage(messageObtainMessage);
    }

    public final void LIZIZ(int i, Integer num) {
        String str = this.LJIIIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("handleAnimator curPanelType:");
        sb.append(this.LJ);
        sb.append("   panelType:");
        sb.append(i);
        C1181130gjU.LIZJ(str, StringBuilderCache.release(sb));
        if (this.LJ == i) {
            return;
        }
        if (this.LIZLLL) {
            this.LIZLLL = false;
            InterfaceC1204840hLj interfaceC1204840hLj = this.LIZ;
            if (interfaceC1204840hLj == null || interfaceC1204840hLj.LIZ()) {
                HashMap map = new HashMap();
                map.put("error_stack", Log.getStackTraceString(new Throwable()));
                String str2 = this.LJIIIZ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(" error ");
                sb2.append(map);
                C1181130gjU.LIZIZ(str2, StringBuilderCache.release(sb2), null);
                return;
            }
        }
        LIZJ(i, LIZ(this.LJ), num, LIZ(i));
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0128  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZJ(final int r11, int r12, java.lang.Integer r13, int r14) {
        /*
            Method dump skipped, instructions count: 320
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1204760hLb.LIZJ(int, int, java.lang.Integer, int):void");
    }

    public final void LJFF(Context context, int i, EditText editText, Map<String, String> map, String str, boolean z) {
        Object obj;
        String str2 = this.LJIIIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("realSwitchPanel panelType =");
        sb.append(i);
        sb.append(" currentPanelType = ");
        sb.append(this.LJ);
        sb.append(' ');
        sb.append(str);
        C1181130gjU.LIZJ(str2, StringBuilderCache.release(sb));
        String str3 = this.LJIIIZ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("#realSwitchPanel() clear=");
        sb2.append(z);
        sb2.append(", panelType =");
        sb2.append(i);
        sb2.append(" currentPanelType = ");
        sb2.append(this.LJ);
        C1181130gjU.LIZJ(str3, StringBuilderCache.release(sb2));
        if (z) {
            this.LJFF = null;
        } else {
            this.LJFF = new Pair<>(Integer.valueOf(this.LJ), Integer.valueOf(i));
        }
        if (i != -2) {
            if (i != -1) {
                if (i != 1 && i != 2) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("panelType = ");
                    sb3.append(i);
                    sb3.append(" not register animator");
                    C1212670hYM.LIZIZ(StringBuilderCache.release(sb3));
                    return;
                }
                View view = this.LJII.get(i);
                if (view != null) {
                    view.setAlpha(0.0f);
                    C1205360hMZ.LIZ((Activity) context, editText);
                    InterfaceC1204310hKs interfaceC1204310hKs = this.LJIIIIZZ;
                    if (interfaceC1204310hKs != null) {
                        interfaceC1204310hKs.onPanelChange(i, view);
                    }
                    LJI(i, LIZLLL());
                    return;
                }
                String str4 = this.LJIIIZ;
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("panelType = ");
                sb4.append(i);
                sb4.append(" but view not add");
                C1181130gjU.LIZIZ(str4, StringBuilderCache.release(sb4), null);
                return;
            }
            C1202530hI0.LIZ = false;
            if (map != null) {
                obj = ((HashMap) map).get("keepKeyboard");
            } else {
                obj = null;
            }
            if (!Intrinsics.areEqual(obj, ProfileManager.VERSION)) {
                C1205360hMZ.LIZ((Activity) context, editText);
            }
            InterfaceC1204310hKs interfaceC1204310hKs2 = this.LJIIIIZZ;
            if (interfaceC1204310hKs2 != null) {
                interfaceC1204310hKs2.onPanelChange(-1, null);
            }
            LJI(-1, LIZLLL());
            return;
        }
        if (editText != null) {
            editText.requestFocus();
        }
        C1202530hI0.LIZ = true;
        if (editText != null) {
            C1205360hMZ.LJ(editText);
        }
        InterfaceC1204310hKs interfaceC1204310hKs3 = this.LJIIIIZZ;
        if (interfaceC1204310hKs3 != null) {
            interfaceC1204310hKs3.onPanelChange(-2, null);
        }
        LJI(-2, LIZLLL());
    }
}
