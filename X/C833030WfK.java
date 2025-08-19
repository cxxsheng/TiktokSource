package X;

import android.app.Activity;
import android.app.Fragment;
import android.content.Context;
import android.content.Intent;
import com.GlobalProxyLancet;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.scene.Scene;
import com.bytedance.timon.permission_keeper.activity.RequestPermissionActivity;
import com.bytedance.timon.permission_keeper.manager.PermissionKeeperManager;
import com.bytedance.timon.permission_keeper.utils.PermissionKeeperUtil;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import org.json.JSONException;

/* renamed from: X.0WfK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C833030WfK implements InterfaceC832960WfD {
    public Activity LIZ;
    public Fragment LIZIZ;
    public int LIZJ = -1000000;
    public String LIZLLL = "";
    public int LJ = -1000000;
    public final TransmitHandler LJFF;
    public boolean LJI;

    @Override // X.InterfaceC832960WfD
    public final void LIZIZ() {
        this.LJI = true;
    }

    public C833030WfK() {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "PermissionRequester_<init>_handler");
        this.LJFF = transmitHandler;
    }

    @Override // X.InterfaceC832960WfD
    public final boolean LIZ(int i) {
        if (i == this.LJ) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC832960WfD
    public final void LIZJ(final String[] strArr, final int[] iArr) throws JSONException {
        String str = this.LIZLLL;
        int iHashCode = str.hashCode();
        String name = null;
        if (iHashCode != -1655966961) {
            if (iHashCode == -1650269616 && str.equals("fragment")) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("notifyOnRequestPermissionResult,");
                Fragment fragment = this.LIZIZ;
                if (fragment != null) {
                    name = fragment.getClass().getName();
                }
                sb.append(name);
                PermissionKeeperUtil.LIZLLL(StringBuilderCache.release(sb));
                PermissionKeeperUtil.LJI(strArr, iArr, this.LIZIZ);
                this.LJFF.post(new Runnable() { // from class: X.0L3P
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        C833030WfK c833030WfK;
                        Fragment fragment2;
                        Fragment fragment3 = this.a.LIZIZ;
                        if (fragment3 != null && fragment3.getActivity() != null && (fragment2 = (c833030WfK = this.a).LIZIZ) != null) {
                            int i = c833030WfK.LIZJ;
                            String[] strArr2 = strArr;
                            int[] iArr2 = iArr;
                            if (!HeliosOptimize.shouldSkip(102612, fragment2)) {
                                Object[] objArr = {Integer.valueOf(i), strArr2, iArr2};
                                if (!HeliosOptimize.shouldSkip(102612, fragment2, objArr)) {
                                    HeliosApiHook heliosApiHook = new HeliosApiHook();
                                    ExtraInfo extraInfo = new ExtraInfo(false, "(I[Ljava/lang/String;[I)V");
                                    extraInfo.setHashTokenValue(2051398488);
                                    extraInfo.psm = 0;
                                    if (heliosApiHook.preInvoke(102612, "android/app/Fragment", "onRequestPermissionsResult", fragment2, objArr, "void", extraInfo).isIntercept()) {
                                        return;
                                    }
                                }
                            }
                            fragment2.onRequestPermissionsResult(i, strArr2, iArr2);
                        }
                    }
                });
                return;
            }
            return;
        }
        if (!str.equals("activity")) {
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("notifyOnRequestPermissionResult,");
        Activity activity = this.LIZ;
        if (activity != null) {
            name = activity.getClass().getName();
        }
        sb2.append(name);
        PermissionKeeperUtil.LIZLLL(StringBuilderCache.release(sb2));
        PermissionKeeperUtil.LJFF(this.LIZ, strArr, iArr);
        this.LJFF.post(new Runnable() { // from class: X.0L3Q
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C833030WfK c833030WfK;
                Activity activity2;
                Activity activity3 = this.a.LIZ;
                if (activity3 != null && !activity3.isFinishing() && (activity2 = (c833030WfK = this.a).LIZ) != null) {
                    int i = c833030WfK.LIZJ;
                    String[] strArr2 = strArr;
                    int[] iArr2 = iArr;
                    if (!HeliosOptimize.shouldSkip(102611, activity2)) {
                        Object[] objArr = {Integer.valueOf(i), strArr2, iArr2};
                        if (!HeliosOptimize.shouldSkip(102611, activity2, objArr)) {
                            HeliosApiHook heliosApiHook = new HeliosApiHook();
                            ExtraInfo extraInfo = new ExtraInfo(false, "(I[Ljava/lang/String;[I)V");
                            extraInfo.setHashTokenValue(2051398487);
                            extraInfo.psm = 0;
                            if (heliosApiHook.preInvoke(102611, "android/app/Activity", "onRequestPermissionsResult", activity2, objArr, "void", extraInfo).isIntercept()) {
                                return;
                            }
                        }
                    }
                    activity2.onRequestPermissionsResult(i, strArr2, iArr2);
                }
            }
        });
    }

    public static Intent LIZLLL(String[] strArr, int i, String str, Context context, int i2) {
        Intent intent = new Intent(context, (Class<?>) RequestPermissionActivity.class);
        ArrayList arrayList = new ArrayList();
        for (String str2 : strArr) {
            arrayList.add(str2);
        }
        intent.putExtra("permission", strArr);
        intent.putExtra("requestCode", i);
        intent.putExtra("extra_token", str);
        intent.putExtra("extra_api_id", i2);
        if (PermissionKeeperManager.LJ) {
            intent.putExtra(Scene.SCENE_SERVICE, PermissionKeeperUtil.LIZ(str));
        }
        return intent;
    }
}
