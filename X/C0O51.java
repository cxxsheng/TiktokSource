package X;

import android.app.Dialog;
import android.graphics.Rect;
import android.view.View;
import android.view.Window;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.api.config.AnchorInfoModel;
import com.bytedance.helios.api.consumer.PrivacyEventLegacy;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TypeCastException;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0O51, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0O51 extends AbstractC1247250iS8 {
    public static Fragment LIZIZ;

    @Override // X.AbstractC1247250iS8
    public final String LIZIZ() {
        return "fragment_cover";
    }

    @Override // X.AbstractC1247250iS8
    public final boolean LJ() {
        return false;
    }

    public final String LJIIIIZZ(Object obj, String str) {
        if (obj != null && (obj instanceof Fragment)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("key=");
            sb.append(str);
            sb.append(",extra=");
            sb.append(obj);
            return StringBuilderCache.release(sb);
        }
        return str;
    }

    @Override // X.AbstractC1247250iS8
    public final boolean LIZJ(AnchorInfoModel anchorInfoModel, Object obj) {
        String name;
        if (LIZIZ != null) {
            List<String> listLJIIJ = anchorInfoModel.LJIIJ();
            Fragment fragment = LIZIZ;
            if (fragment == null) {
                Intrinsics.throwNpe();
            }
            if (listLJIIJ.contains(fragment.getClass().getName())) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("---------check exempt:extra=");
                String name2 = null;
                if (obj != null) {
                    name = obj.getClass().getName();
                } else {
                    name = null;
                }
                sb.append(name);
                sb.append(" exempt=");
                sb.append(anchorInfoModel.LJFF());
                C1247770iSy.LIZIZ("Helios-Log-Detection-Task", StringBuilderCache.release(sb));
                List<String> listLJFF = anchorInfoModel.LJFF();
                if (obj != null) {
                    name2 = obj.getClass().getName();
                }
                return CollectionsKt___CollectionsKt.contains(listLJFF, name2);
            }
        }
        C1247770iSy.LIZIZ("Helios-Log-Detection-Task", "---------skip condition1");
        return true;
    }

    @Override // X.AbstractC1247250iS8
    public final void LJI(Object obj, String str, String str2) {
        String strLJIIIIZZ = LJIIIIZZ(obj, str);
        if (Intrinsics.areEqual(obj, LIZIZ)) {
            C1247770iSy.LIZIZ("Helios-Log-Detection-Task", "---------clear backFragment");
            LIZIZ = null;
        }
        super.LJI(obj, strLJIIIIZZ, str2);
    }

    @Override // X.AbstractC1247250iS8
    public final List<PrivacyEventLegacy> LIZLLL(List<PrivacyEventLegacy> list, AnchorInfoModel anchorInfoModel, Object obj) {
        String name;
        if (obj != null && (obj instanceof Fragment)) {
            ArrayList arrayList = new ArrayList();
            for (PrivacyEventLegacy privacyEventLegacy : list) {
                PrivacyEventLegacy privacyEventLegacy2 = privacyEventLegacy;
                FragmentActivity activity = ((Fragment) obj).getActivity();
                if (activity != null) {
                    name = activity.getClass().getName();
                } else {
                    name = null;
                }
                if (Intrinsics.areEqual(name, privacyEventLegacy2.S)) {
                    arrayList.add(privacyEventLegacy);
                }
            }
            return arrayList;
        }
        return CollectionsKt__CollectionsKt.emptyList();
    }

    @Override // X.AbstractC1247250iS8
    public final void LIZ(final AnchorInfoModel anchorInfoModel, final Object obj, String str) {
        String name;
        String name2;
        Window window;
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        String name3;
        final String strLJIIIIZZ = LJIIIIZZ(obj, str);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("---------Fragment checkor fragment=");
        sb.append(obj);
        sb.append(" key=");
        sb.append(strLJIIIIZZ);
        sb.append(' ');
        C1247770iSy.LIZIZ("Helios-Log-Detection-Task", StringBuilderCache.release(sb));
        List<String> listLJIIJ = anchorInfoModel.LJIIJ();
        Object obj2 = null;
        if (obj != null) {
            name = obj.getClass().getName();
        } else {
            name = null;
        }
        if (CollectionsKt___CollectionsKt.contains(listLJIIJ, name)) {
            if (obj != null) {
                LIZIZ = (Fragment) obj;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("---------set fragment=");
                sb2.append(LIZIZ);
                C1247770iSy.LIZIZ("Helios-Log-Detection-Task", StringBuilderCache.release(sb2));
                return;
            }
            throw new TypeCastException("null cannot be cast to non-null type androidx.fragment.app.Fragment");
        }
        LJI(obj, strLJIIIIZZ, "addAnchorRunnable");
        if (LJFF(anchorInfoModel, obj, "Add")) {
            return;
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("---------check white:extra=");
        if (obj != null) {
            name2 = obj.getClass().getName();
        } else {
            name2 = null;
        }
        sb3.append(name2);
        sb3.append(" white=");
        sb3.append(anchorInfoModel.LJ());
        C1247770iSy.LIZIZ("Helios-Log-Detection-Task", StringBuilderCache.release(sb3));
        Iterator<T> it = anchorInfoModel.LJ().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            List<String> listLIZ = ((C283460Ax3) next).LIZ();
            if (obj != null) {
                name3 = obj.getClass().getName();
            } else {
                name3 = null;
            }
            if (CollectionsKt___CollectionsKt.contains(listLIZ, name3)) {
                obj2 = next;
                break;
            }
        }
        C283460Ax3 c283460Ax3 = (C283460Ax3) obj2;
        if (c283460Ax3 != null) {
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("---------check fragments:");
            sb4.append(c283460Ax3);
            C1247770iSy.LIZIZ("Helios-Log-Detection-Task", StringBuilderCache.release(sb4));
            if (c283460Ax3.LIZJ().isEmpty()) {
                LJII(strLJIIIIZZ, anchorInfoModel, obj, anchorInfoModel.LJIIIZ());
                return;
            } else {
                LJII(strLJIIIIZZ, anchorInfoModel, obj, c283460Ax3.LIZJ());
                return;
            }
        }
        if (obj instanceof DialogFragment) {
            C1247770iSy.LIZIZ("Helios-Log-Detection-Task", "---------waiting view");
            Dialog dialog = ((DialogFragment) obj).getDialog();
            if (dialog != null && (window = dialog.getWindow()) != null && (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window)) != null) {
                TimonTransmit.android_view_View_post(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, new Runnable() { // from class: X.0O4w
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        View view;
                        Dialog dialog2;
                        Window window2;
                        Fragment fragment = C0O51.LIZIZ;
                        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView2 = null;
                        if (fragment != null) {
                            view = fragment.getView();
                        } else {
                            view = null;
                        }
                        DialogFragment dialogFragment = (DialogFragment) obj;
                        if (dialogFragment != null && (dialog2 = dialogFragment.getDialog()) != null && (window2 = dialog2.getWindow()) != null) {
                            viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window2);
                        }
                        StringBuilder sb5 = StringBuilderCache.get();
                        sb5.append("---------isCoveredByNewPage:back=");
                        sb5.append(view);
                        sb5.append(" frontRoot=");
                        sb5.append(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView2);
                        C1247770iSy.LIZIZ("Helios-Log-Detection-Task", StringBuilderCache.release(sb5));
                        if (view != null && viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView2 != null) {
                            try {
                                Rect rect = new Rect();
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_IpcLancet_getWindowVisibleDisplayFrame(view, rect);
                                StringBuilder sb6 = StringBuilderCache.get();
                                sb6.append("---------rect=");
                                sb6.append(rect);
                                C1247770iSy.LIZIZ("Helios-Log-Detection-Task", StringBuilderCache.release(sb6));
                                if (!rect.isEmpty()) {
                                    if (C617780O4v.LIZ(rect, viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView2)) {
                                        C0O51 c0o51 = this.a;
                                        String str2 = strLJIIIIZZ;
                                        AnchorInfoModel anchorInfoModel2 = anchorInfoModel;
                                        c0o51.LJII(str2, anchorInfoModel2, obj, anchorInfoModel2.LJIIIZ());
                                    }
                                }
                            } catch (Throwable th) {
                                CatcherTrace.reportThrowable(th, "c.b.hel2.sd.an.FragmentCoverDetector", "iscov6bnepag", "java/lang/Throwable", ProfileManager.VERSION);
                                Result.m1866constructorimpl(ResultKt.createFailure(th));
                            }
                        }
                    }
                });
            }
        }
    }
}
