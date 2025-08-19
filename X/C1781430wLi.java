package X;

import Y.ACListenerS8S1400000_35;
import android.app.AlertDialog;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.experiment.LocationStateOptAB;
import com.ss.android.ugc.aweme.utils.LocationStateHelper;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0wLi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1781430wLi extends Fragment implements SceneInterface {
    public static final /* synthetic */ int h = 0;
    public Context c;
    public InterfaceC1781490wLo d;
    public Function1<? super Uri[], Unit> e;
    public String f;
    public boolean g;

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/bytedance/android/annie/card/web/UploadFileFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "UploadFileFragment";
    }

    public final void vV(Uri[] uriArr) {
        Function1<? super Uri[], Unit> function1 = this.e;
        if (function1 != null) {
            function1.invoke(uriArr);
            this.e = null;
        }
        this.f = null;
        this.g = false;
    }

    public final void xV(Intent intent) {
        try {
            startActivityForResult(intent, 2048);
        } catch (ActivityNotFoundException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.ann.car.web.upl12", "stacsaf1", "android/content/ActivityNotFoundException", ProfileManager.VERSION);
            FragmentActivity activity = getActivity();
            if (activity != null) {
                C1422730n1A.LIZIZ(activity, R.string.__res_0x7f113a51);
            }
            this.g = true;
            vV(null);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onRequestPermissionsResult(int i, String[] permissions, int[] grantResults) {
        if (LocationStateOptAB.isCacheEnable()) {
            LocationStateHelper.dispatchStateChanged("permission-fragment");
        }
        Intrinsics.checkNotNullParameter(permissions, "permissions");
        Intrinsics.checkNotNullParameter(grantResults, "grantResults");
        if (i == 1024) {
            if (grantResults.length != 0 && grantResults[0] == 0) {
                InterfaceC1781490wLo interfaceC1781490wLo = this.d;
                if (interfaceC1781490wLo != null) {
                    interfaceC1781490wLo.onPermissionGranted();
                    return;
                }
                return;
            }
            InterfaceC1781490wLo interfaceC1781490wLo2 = this.d;
            if (interfaceC1781490wLo2 == null) {
                return;
            }
            interfaceC1781490wLo2.onPermissionDenied();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0061  */
    @Override // androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onActivityResult(int r22, int r23, android.content.Intent r24) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 349
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1781430wLi.onActivityResult(int, int, android.content.Intent):void");
    }

    public final Intent uV(boolean z, boolean z2, boolean z3, boolean z4) {
        String str;
        boolean z5;
        Intent intent = new Intent("android.intent.action.GET_CONTENT");
        intent.addCategory("android.intent.category.OPENABLE");
        ArrayList arrayList = new ArrayList();
        if (z) {
            str = "image/*";
            arrayList.add("image/*");
        } else {
            str = "";
        }
        String str2 = "*/*";
        boolean z6 = true;
        if (z2) {
            if (str.length() == 0) {
                z5 = true;
            } else {
                z5 = false;
            }
            if (!z5) {
                str = "*/*";
            } else {
                str = "video/*";
            }
            arrayList.add("video/*");
        }
        if (z3) {
            if (str.length() != 0) {
                z6 = false;
            }
            if (z6) {
                str2 = "audio/*";
            }
            arrayList.add("audio/*");
            str = str2;
        }
        intent.setType(str);
        intent.putExtra("android.intent.extra.MIME_TYPES", (String[]) arrayList.toArray(new String[0]));
        intent.putExtra("android.intent.extra.ALLOW_MULTIPLE", z4);
        return intent;
    }

    public final void wV(String str, int i, Intent intent, int i2, Intent intent2) {
        final FragmentActivity activity = getActivity();
        if (activity != null) {
            AlertDialog.Builder builder = new AlertDialog.Builder(activity);
            builder.setTitle(R.string.__res_0x7f113a59);
            builder.setMessage(R.string.__res_0x7f113a55);
            ACListenerS8S1400000_35 aCListenerS8S1400000_35 = new ACListenerS8S1400000_35(this, intent2, activity, str, intent, 1);
            builder.setPositiveButton(i, aCListenerS8S1400000_35);
            builder.setNegativeButton(i2, aCListenerS8S1400000_35);
            builder.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: X.0wLm
                @Override // android.content.DialogInterface.OnCancelListener
                public final void onCancel(DialogInterface dialogInterface) {
                    C1422730n1A.LIZIZ(activity, R.string.__res_0x7f113a50);
                    this.vV(null);
                }
            });
            if (GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_alertShow(builder) != null) {
                return;
            }
        }
        vV(null);
    }
}
