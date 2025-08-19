package X;

import X.C194944118p;
import X.C194946118r;
import android.app.Activity;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.userservice.api.UserNameUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS354S0000000_2;
import kotlin.jvm.internal.ALambdaS511S0200000_38;
import kotlin.jvm.internal.ALambdaS869S0100000_38;
import kotlin.jvm.internal.ALambdaS86S0110000_16;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.118p, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C194944118p {
    public static final /* synthetic */ int LIZLLL = 0;
    public C194946118r LIZ;
    public final List<Function0<Unit>> LIZIZ = new ArrayList();
    public final String LIZJ = " 为密友";

    public static void LIZ(final C194944118p c194944118p, boolean z, User user, View view, boolean z2, int i) {
        boolean z3;
        C678320QcN c678320QcN;
        float f;
        int iDip2Px;
        int iLIZ;
        String title;
        C194946118r c194946118r;
        View view2;
        final TextView textView;
        if ((i & 4) != 0) {
            view = null;
        }
        if ((i & 8) != 0) {
            z3 = false;
        } else {
            z3 = true;
        }
        if ((i & 32) != 0) {
            z2 = false;
        }
        Intrinsics.checkNotNullParameter(user, "user");
        Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
        if (currentActivity != null) {
            if (z2) {
                c678320QcN = new C678320QcN(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(currentActivity, R.color.__res_0x7f0601f2), R.drawable.__res_0x7f0820e7, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(currentActivity, R.color.TextPrimary), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(currentActivity, R.color.__res_0x7f060004));
            } else {
                c678320QcN = new C678320QcN(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(currentActivity, R.color.__res_0x7f0601f4), R.drawable.__res_0x7f0820e6, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(currentActivity, R.color.TextReverse), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(currentActivity, R.color.white));
            }
            if (z3) {
                f = 80.0f;
                iDip2Px = (int) UIUtils.dip2Px(currentActivity, 41.0f);
                iLIZ = C305470BrS.LIZ(currentActivity);
            } else {
                f = 48.0f;
                iDip2Px = (int) UIUtils.dip2Px(currentActivity, 59.0f);
                iLIZ = C305470BrS.LIZ(currentActivity);
            }
            C194945118q c194945118q = new C194945118q(currentActivity);
            c194945118q.LJIJI = C300630Bje.LIZIZ(currentActivity);
            c194945118q.LIZIZ(c678320QcN.LIZIZ);
            c194945118q.LJIILLIIL = iDip2Px + iLIZ;
            c194945118q.LJIL = true;
            c194945118q.LJIJJLI = false;
            c194945118q.LJIJJ = (int) UIUtils.dip2Px(currentActivity, f);
            c194945118q.LJFF = new ALambdaS900S0100000_16(c678320QcN, 228);
            c194945118q.LJIJ = new InterfaceC194947118s() { // from class: com.ss.android.ugc.aweme.closefriends.CloseFriendsSnackBar$show$builder$2
                @Override // X.InterfaceC194947118s
                public final void LIZJ(C194946118r obj) {
                    Intrinsics.checkNotNullParameter(obj, "obj");
                }

                @Override // X.InterfaceC194947118s
                public final void LIZLLL(C194946118r obj) {
                    Intrinsics.checkNotNullParameter(obj, "obj");
                }

                @Override // X.InterfaceC194947118s
                public final void LIZ(C194946118r obj) {
                    Intrinsics.checkNotNullParameter(obj, "obj");
                    Iterator<Function0<Unit>> it = this.LIZ.LIZIZ.iterator();
                    while (it.hasNext()) {
                        it.next().invoke();
                    }
                }

                @Override // X.InterfaceC194947118s
                public final void LIZIZ(C194946118r obj) {
                    Intrinsics.checkNotNullParameter(obj, "obj");
                    C194944118p c194944118p2 = this.LIZ;
                    ((ArrayList) c194944118p2.LIZIZ).add(new ALambdaS869S0100000_38(c194944118p2, 141));
                }
            };
            if (z) {
                String string = currentActivity.getString(R.string.__res_0x7f113384);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                title = String.format(string, Arrays.copyOf(new Object[]{UserNameUtils.LIZIZ(user, "")}, 1));
                Intrinsics.checkNotNullExpressionValue(title, "format(...)");
            } else {
                title = currentActivity.getString(R.string.__res_0x7f113385);
                Intrinsics.checkNotNull(title);
            }
            Intrinsics.checkNotNullParameter(title, "title");
            c194945118q.LJ = title;
            if (view != null) {
                c194945118q.LJIIL = view;
            }
            if (z3) {
                c194945118q.LIZJ = new ALambdaS511S0200000_38(c678320QcN, c194944118p, 11);
                AFLambdaS354S0000000_2 attrs = AFLambdaS354S0000000_2.get$arr$(108);
                Intrinsics.checkNotNullParameter(attrs, "attrs");
                c194945118q.LJI = attrs;
                c194945118q.LJFF = new ALambdaS900S0100000_16(c678320QcN, 227);
            } else {
                c194945118q.LIZ(R.drawable.__res_0x7f0820b9);
            }
            if (z && C194921117s.LIZIZ.LJIJ()) {
                c194945118q.LJIIIIZZ = c194945118q.LIZ.getString(R.string.__res_0x7f113386);
                c194945118q.LJIIIZ = new ALambdaS86S0110000_16(z3, c678320QcN, 5);
                c194945118q.LJIIJJI = new ALambdaS511S0200000_38(c194944118p, user, 12);
            }
            C194946118r c194946118r2 = new C194946118r(c194945118q);
            c194944118p.LIZ = c194946118r2;
            c194946118r2.LIZIZ();
            if (z && (c194946118r = c194944118p.LIZ) != null && (view2 = c194946118r.LIZJ) != null && (textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.tv_left)) != null) {
                TimonTransmit.android_view_View_post(textView, new Runnable() { // from class: X.0WOB
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        TextView textView2 = textView;
                        if (textView2 != null) {
                            C194944118p c194944118p2 = c194944118p;
                            c194944118p2.getClass();
                            try {
                                if (textView2.getLayout() != null && !TextUtils.isEmpty(textView2.getText())) {
                                    CharSequence charSequenceEllipsize = TextUtils.ellipsize(textView2.getText(), textView2.getPaint(), textView2.getMeasuredWidth() - textView2.getPaint().measureText(c194944118p2.LIZJ), TextUtils.TruncateAt.END, false, null);
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append((Object) charSequenceEllipsize);
                                    sb.append(c194944118p2.LIZJ);
                                    textView2.setText(StringBuilderCache.release(sb));
                                }
                            } catch (Throwable th) {
                                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.clo.clo78", "ell1", "java/lang/Throwable", ProfileManager.VERSION);
                            }
                        }
                    }
                });
            }
            C2264311DdC.LIZIZ.LJIILL().LIZIZ(new C11AN() { // from class: X.117r
                @Override // X.C11AN
                public final boolean LIZIZ() {
                    return true;
                }

                @Override // X.C11AN
                public final LifecycleOwner getLifecycleOwner() {
                    return null;
                }

                @Override // X.C11AN
                public final Object LIZ() {
                    return this.LIZ;
                }

                @Override // X.C11AN
                public final void hide() {
                    C194946118r c194946118r3 = this.LIZ.LIZ;
                    if (c194946118r3 != null) {
                        c194946118r3.LIZ();
                    }
                    this.LIZ.LIZ = null;
                }
            });
        }
    }
}
