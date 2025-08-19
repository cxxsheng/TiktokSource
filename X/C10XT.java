package X;

import Y.AObjectS175S0100000_38;
import android.content.res.Resources;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.service.RelationService;
import com.ss.android.ugc.aweme.social.relation.userinfo.remark.OtherProfileSyncContactNameShowBeat;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.jvm.internal.ALambdaS904S0100000_20;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.10XT, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C10XT extends C10TV {
    public static final Set<String> j = new LinkedHashSet();
    public View d;
    public View e;
    public DuxTextView f;
    public User g;
    public String h;
    public boolean i;

    @Override // X.C10TV
    public final void LJJIIZI() {
    }

    @Override // X.C10TV
    public final String LJJIJIL() {
        return "panda_sync_contact_name";
    }

    @Override // X.C10TV
    public final View LJJJJZ() {
        return this.d;
    }

    public final void LJJLJLI() {
        if (Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
            LJJLJ();
        } else {
            ThreadUtils.runOnUiThread(new Runnable() { // from class: X.10XY
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() throws Resources.NotFoundException {
                    this.a.LJJLJ();
                }
            });
        }
    }

    public final void LJJLJ() throws Resources.NotFoundException {
        String str;
        String uid;
        String str2;
        String string;
        Resources resources;
        if (!C19285610Qh.LIZ(this.g, false)) {
            View view = this.e;
            if (view != null) {
                view.setVisibility(8);
                return;
            }
            return;
        }
        if (this.e != null && (str = this.h) != null && !StringsKt__StringsKt.isBlank(str)) {
            View view2 = this.e;
            if (view2 != null && view2.getVisibility() == 0) {
                return;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("other profile, show view: ");
            sb.append(this.i);
            ALog.i("sync_contact_names", StringBuilderCache.release(sb));
            String str3 = null;
            try {
                DuxTextView duxTextView = this.f;
                if (duxTextView != null) {
                    View view3 = this.d;
                    if (view3 != null && (resources = view3.getResources()) != null) {
                        string = resources.getString(R.string.__res_0x7f1170b7, this.h);
                    } else {
                        string = null;
                    }
                    duxTextView.setText(string);
                }
            } catch (NullPointerException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.so.rel1.use7.rem26.pan49", "uv", "java/lang/NullPointerException", ProfileManager.VERSION);
            }
            View view4 = this.e;
            if (view4 != null) {
                view4.setVisibility(0);
            }
            if (this.i) {
                return;
            }
            this.i = true;
            User user = this.g;
            if (user != null) {
                uid = user.getUid();
            } else {
                uid = null;
            }
            ((C1D5L) new OtherProfileSyncContactNameShowBeat(uid).LJI.getValue()).trigger();
            InterfaceC19305110Xu interfaceC19305110XuRemarkNameService = RelationService.INSTANCE.remarkNameService();
            C10XW c10xw = new C10XW();
            c10xw.LIZJ = "show_remarks";
            c10xw.LIZIZ = "others_homepage";
            C19348710g6 c19348710g6LJJJJLL = LJJJJLL();
            if (c19348710g6LJJJJLL != null) {
                str2 = c19348710g6LJJJJLL.LJIJ;
            } else {
                str2 = null;
            }
            c10xw.LJ = str2;
            if (C19315810an.LIZJ(this.g)) {
                str3 = "friends";
            }
            c10xw.LJII = str3;
            c10xw.LIZ = this.g;
            c10xw.LJIIIIZZ = 1;
            interfaceC19305110XuRemarkNameService.LJFF(new C19304810Xr(c10xw));
            return;
        }
        ALog.i("sync_contact_names", "other profile, view or name is null");
        View view5 = this.e;
        if (view5 != null) {
            view5.setVisibility(8);
        }
    }

    @Override // X.C10TV
    public final void LJJLI(User user) {
        Intrinsics.checkNotNullParameter(user, "user");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("load simple user: ");
        sb.append(user.getUid());
        sb.append(", ");
        sb.append(user);
        sb.append(", ");
        sb.append(this);
        ALog.i("sync_contact_names", StringBuilderCache.release(sb));
    }

    @Override // X.C10TV
    public final void LJJJZ(User user) {
        Intrinsics.checkNotNullParameter(user, "user");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("load full user: ");
        sb.append(user.getUid());
        sb.append(", ");
        sb.append(user);
        sb.append(", ");
        sb.append(this);
        ALog.i("sync_contact_names", StringBuilderCache.release(sb));
        if (this.g == null) {
            this.g = user;
        }
        this.i = false;
        this.h = C19343610fH.LIZIZ.LJIILJJIL().LIZIZ(user.mkey);
        LJJLJLI();
    }

    @Override // X.C10TV
    public final View LJJJJZI(ViewGroup viewGroup, FragmentActivity activity) throws Throwable {
        DuxTextView duxTextView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.d = viewGroup;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(activity), R.layout.__res_0x7f0d2be7, viewGroup, false);
        this.e = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate != null) {
            duxTextView = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._10x_res_0x7f0ab5fc);
        } else {
            duxTextView = null;
        }
        this.f = duxTextView;
        View view = this.e;
        if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._2_u_res_0x7f0abdda)) != null) {
            ViewExtensionFunctionsKt.onDebounceClick(500L, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ALambdaS904S0100000_20(this, 335));
        }
        View view2 = this.e;
        if (view2 != null) {
            view2.setVisibility(8);
        }
        LJJLJLI();
        if (viewGroup != null) {
            viewGroup.addView(this.e);
        }
        LifecycleOwner lifecycleOwnerLJJIJIIJI = LJJIJIIJI();
        if (lifecycleOwnerLJJIJIIJI == null) {
            lifecycleOwnerLJJIJIIJI = LJJJIL();
        }
        C19343610fH.LIZIZ.LIZIZ().LJFF(lifecycleOwnerLJJIJIIJI, new AObjectS175S0100000_38(this, 217));
        return viewGroup;
    }
}
