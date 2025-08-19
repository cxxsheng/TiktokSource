package X;

import android.app.Activity;
import androidx.compose.runtime.internal.ComposableLambdaImpl;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.dux.api.IDuxComponentService;
import com.bytedance.dux.common.DuxConfig;
import com.bytedance.dux.compose.dialog.DuxBottomComposeDialogFragment;
import com.bytedance.dux.compose.dialog.DuxCenterComposeDialogFragment;
import com.bytedance.dux.compose.dialog.DuxPadConfigDialogFragment;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.dux.DuxComponentServiceImpl;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1BnV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2219741BnV {
    public static final void LIZ(String composeId) {
        DialogFragment dialogFragment;
        Intrinsics.checkNotNullParameter(composeId, "composeId");
        Map<String, WeakReference<DialogFragment>> map = C0KFL.LIZ;
        Reference reference = (Reference) ((LinkedHashMap) map).get(composeId);
        if (reference != null && (dialogFragment = (DialogFragment) reference.get()) != null) {
            dialogFragment.dismiss();
        }
        map.remove(composeId);
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x004f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void LIZJ(X.C784560UjL r10) {
        /*
            java.lang.String r0 = "toastSpec"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            com.bytedance.dux.api.IDuxComponentService r0 = com.ss.android.ugc.aweme.dux.DuxComponentServiceImpl.LIZ()
            if (r0 == 0) goto L55
            android.app.Activity r3 = r0.getActivity()
            if (r3 == 0) goto L55
            com.bytedance.dux.toast.DuxToastContent$DuxToastTextContent r4 = new com.bytedance.dux.toast.DuxToastContent$DuxToastTextContent
            java.lang.String r0 = r10.LIZ
            if (r0 != 0) goto L19
            java.lang.String r0 = ""
        L19:
            r4.<init>(r0)
            java.lang.Integer r1 = r10.LIZJ
            r2 = 0
            if (r1 == 0) goto L4f
            int r0 = r1.intValue()
            if (r0 != 0) goto L42
            com.bytedance.dux.toast.DuxToastTopLocation r6 = new com.bytedance.dux.toast.DuxToastTopLocation
            r0 = 3
            r6.<init>(r2, r0, r2)
        L2d:
            com.bytedance.dux.toast.DuxToastV2 r2 = com.bytedance.dux.toast.DuxToastV2.INSTANCE
            java.lang.Integer r0 = r10.LIZIZ
            if (r0 == 0) goto L3f
            int r7 = r0.intValue()
        L37:
            r5 = 0
            r8 = 0
            r9 = r8
            r10 = r8
            r2.LJFF(r3, r4, r5, r6, r7, r8, r9, r10)
            return
        L3f:
            r7 = 3000(0xbb8, float:4.204E-42)
            goto L37
        L42:
            int r1 = r1.intValue()
            r0 = 1
            if (r1 != r0) goto L4f
            X.12dA r6 = new X.12dA
            r6.<init>()
            goto L2d
        L4f:
            com.bytedance.dux.toast.DuxToastCenterLocation r6 = new com.bytedance.dux.toast.DuxToastCenterLocation
            r6.<init>(r2, r2)
            goto L2d
        L55:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2219741BnV.LIZJ(X.0UjL):void");
    }

    public static final String LIZIZ(ComposableLambdaImpl content, C0FTL dialogSpec) {
        Activity activity;
        DialogFragment duxCenterComposeDialogFragment;
        Intrinsics.checkNotNullParameter(dialogSpec, "dialogSpec");
        Intrinsics.checkNotNullParameter(content, "content");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("android_compose_dialog_unique_id_");
        sb.append(System.currentTimeMillis());
        String composeId = StringBuilderCache.release(sb);
        IDuxComponentService iDuxComponentServiceLIZ = DuxComponentServiceImpl.LIZ();
        if (iDuxComponentServiceLIZ != null && (activity = iDuxComponentServiceLIZ.getActivity()) != null) {
            FragmentActivity fragmentActivity = (FragmentActivity) activity;
            Fragment fragmentFindFragmentByTag = fragmentActivity.getSupportFragmentManager().findFragmentByTag(composeId);
            if (!(fragmentFindFragmentByTag instanceof DialogFragment) || (duxCenterComposeDialogFragment = (DialogFragment) fragmentFindFragmentByTag) == null) {
                if (dialogSpec.LJIIIZ == 1) {
                    if (dialogSpec.LJ && (DuxConfig.LIZ || DuxConfig.LIZIZ)) {
                        duxCenterComposeDialogFragment = new DuxPadConfigDialogFragment(content, dialogSpec);
                    } else {
                        duxCenterComposeDialogFragment = new DuxBottomComposeDialogFragment(content, dialogSpec);
                    }
                } else {
                    duxCenterComposeDialogFragment = new DuxCenterComposeDialogFragment(content, dialogSpec);
                }
            }
            duxCenterComposeDialogFragment.show(fragmentActivity.getSupportFragmentManager(), composeId);
            Intrinsics.checkNotNullParameter(composeId, "composeId");
            C0KFL.LIZ.put(composeId, new WeakReference<>(duxCenterComposeDialogFragment));
            return composeId;
        }
        return "";
    }
}
