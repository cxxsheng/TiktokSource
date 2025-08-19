package X;

import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.os.Environment;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.GlobalProxyLancet;
import com.bytedance.timon.permission.storage.TimonMedia;
import com.bytedance.timon.permission.storage.callback.TimonMediaCallback;
import com.bytedance.timon.permission.storage.constant.MediaPickType;
import com.bytedance.timon.permission.storage.constant.ResultCode;
import com.bytedance.timon.permission.storage.util.PermissionUtils$ezCheckRequestAndExec$1;
import com.bytedance.timon.result.timon.TimonResultManager;
import java.util.ArrayList;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.ALambdaS32S1201000_12;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0KxH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C538400KxH {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LJ(Context context) {
        int i = context.getApplicationInfo().targetSdkVersion;
        if (Build.VERSION.SDK_INT >= 29) {
            if (i == 29) {
                if (Environment.isExternalStorageLegacy()) {
                    return false;
                }
                return true;
            }
            if (i <= 29) {
                return false;
            }
            return true;
        }
        return false;
    }

    public static boolean LIZJ(Context context, String[] strArr) {
        if (context == null) {
            return false;
        }
        for (String str : strArr) {
            if (ContextCompat.checkSelfPermission(context, str) != 0) {
                return false;
            }
        }
        return true;
    }

    public static String[] LIZIZ(Context context, MediaPickType mediaPickType) {
        String[] strArr;
        int i = context.getApplicationInfo().targetSdkVersion;
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 33 && i >= 33) {
            int i3 = C538360KxD.LIZ[mediaPickType.ordinal()];
            if (i3 != 1) {
                if (i3 != 2) {
                    if (i3 != 3) {
                        if (i3 != 4) {
                            if (i3 == 5) {
                                strArr = new String[]{"android.permission.READ_MEDIA_IMAGES", "android.permission.READ_MEDIA_VIDEO", "android.permission.READ_MEDIA_AUDIO"};
                            } else {
                                throw new NoWhenBranchMatchedException();
                            }
                        } else {
                            strArr = new String[]{"android.permission.READ_MEDIA_IMAGES", "android.permission.READ_MEDIA_VIDEO"};
                        }
                    } else {
                        strArr = new String[]{"android.permission.READ_MEDIA_AUDIO"};
                    }
                } else {
                    strArr = new String[]{"android.permission.READ_MEDIA_VIDEO"};
                }
            } else {
                strArr = new String[]{"android.permission.READ_MEDIA_IMAGES"};
            }
            if (i2 < 34 || (strArr.length == 1 && Intrinsics.areEqual("android.permission.READ_MEDIA_AUDIO", strArr[0]))) {
                return strArr;
            }
            List mutableList = ArraysKt___ArraysKt.toMutableList(strArr);
            mutableList.add("android.permission.READ_MEDIA_VISUAL_USER_SELECTED");
            Object[] array = mutableList.toArray(new String[0]);
            if (array != null) {
                return (String[]) array;
            }
            throw new TypeCastException("null cannot be cast to non-null type kotlin.Array<T>");
        }
        return new String[]{"android.permission.READ_EXTERNAL_STORAGE"};
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0056  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LIZLLL(androidx.fragment.app.FragmentActivity r11, java.lang.String r12) {
        /*
            r2 = 102609(0x190d1, float:1.43786E-40)
            r8 = r11
            boolean r1 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r2, r8)
            r0 = 1
            if (r1 != 0) goto L56
            java.lang.Object[] r9 = new java.lang.Object[r0]
            r3 = 0
            r9[r3] = r12
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r2, r8, r9)
            if (r0 != 0) goto L56
            com.bytedance.helios.statichook.api.HeliosApiHook r4 = new com.bytedance.helios.statichook.api.HeliosApiHook
            r4.<init>()
            com.bytedance.helios.statichook.api.ExtraInfo r11 = new com.bytedance.helios.statichook.api.ExtraInfo
            java.lang.String r0 = "(Ljava/lang/String;)Z"
            r11.<init>(r3, r0)
            r2 = -1557559016(0xffffffffa3298918, float:-9.190539E-18)
            java.lang.String r1 = java.lang.String.valueOf(r2)
            java.lang.String r0 = "auto_cert_"
            java.lang.String r0 = r0.concat(r1)
            r11.proxyCallerToken = r0
            r11.setHashTokenValue(r2)
            r11.psm = r3
            r5 = 102609(0x190d1, float:1.43786E-40)
            java.lang.String r6 = "android/app/Activity"
            java.lang.String r7 = "shouldShowRequestPermissionRationale"
            java.lang.String r10 = "boolean"
            com.bytedance.helios.statichook.api.Result r1 = r4.preInvoke(r5, r6, r7, r8, r9, r10, r11)
            boolean r0 = r1.isIntercept()
            if (r0 == 0) goto L56
            java.lang.Object r0 = r1.getReturnValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
        L53:
            r0 = r0 ^ 1
            return r0
        L56:
            boolean r0 = r8.shouldShowRequestPermissionRationale(r12)
            goto L53
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C538400KxH.LIZLLL(androidx.fragment.app.FragmentActivity, java.lang.String):boolean");
    }

    /* JADX WARN: Type inference failed for: r0v15, types: [X.0KxK] */
    /* JADX WARN: Type inference failed for: r1v2, types: [X.0KxO] */
    public static void LIZ(Context context, TimonMedia.ExtraInfo extraInfo, String[] strArr, TimonMediaCallback timonMediaCallback, Function0 function0) {
        if (context instanceof FragmentActivity) {
            FragmentActivity fragmentActivity = (FragmentActivity) context;
            if (LIZJ(fragmentActivity, strArr) || (!extraInfo.LIZLLL && ArraysKt___ArraysKt.contains(strArr, "android.permission.READ_MEDIA_VISUAL_USER_SELECTED") && LIZJ(fragmentActivity, new String[]{"android.permission.READ_MEDIA_VISUAL_USER_SELECTED"}))) {
                function0.invoke();
                return;
            }
            if (extraInfo.LJIIIZ) {
                extraInfo.LIZ.invoke(strArr);
                C538420KxJ c538420KxJ = new C538420KxJ(fragmentActivity, extraInfo.LJIIIIZZ);
                ((ArrayList) c538420KxJ.LIZIZ).clear();
                CollectionsKt__MutableCollectionsKt.addAll(c538420KxJ.LIZIZ, strArr);
                PermissionUtils$ezCheckRequestAndExec$1 permissionUtils$ezCheckRequestAndExec$1 = new PermissionUtils$ezCheckRequestAndExec$1(extraInfo, fragmentActivity, strArr, function0, timonMediaCallback);
                c538420KxJ.LIZJ = permissionUtils$ezCheckRequestAndExec$1;
                final Activity activity = c538420KxJ.LIZ;
                String str = c538420KxJ.LIZLLL;
                final List<String> list = c538420KxJ.LIZIZ;
                final C538440KxL c538440KxL = new C538440KxL(new C529101v4(activity, str, list, permissionUtils$ezCheckRequestAndExec$1));
                if (activity == null) {
                    Intrinsics.throwNpe();
                }
                new Object(activity) { // from class: X.0KxO
                    public C540270L0s LIZ;
                    public volatile boolean LIZIZ;
                    public final Activity LIZJ;

                    {
                        this.LIZJ = activity;
                    }

                    public final void LIZ(List list2, String str2, C538430KxK c538430KxK) {
                        int iUV;
                        if (!this.LIZIZ) {
                            this.LIZIZ = true;
                            Activity activity2 = this.LIZJ;
                            if (activity2 != null) {
                                FragmentManager supportFragmentManager = ((FragmentActivity) activity2).getSupportFragmentManager();
                                Intrinsics.checkExpressionValueIsNotNull(supportFragmentManager, "(activity as FragmentAct…y).supportFragmentManager");
                                this.LIZ = C538490KxQ.LIZ(supportFragmentManager, true);
                            } else {
                                Intrinsics.throwNpe();
                                throw null;
                            }
                        }
                        C540270L0s c540270L0s = this.LIZ;
                        if (c540270L0s != null) {
                            synchronized (c540270L0s) {
                                iUV = c540270L0s.uV();
                                c540270L0s.e.put(Integer.valueOf(iUV), c538430KxK);
                            }
                            if (str2 == null) {
                                Object[] array = list2.toArray(new String[0]);
                                if (array != null) {
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_fragmentRequestPermissions(c540270L0s, (String[]) array, iUV);
                                    return;
                                }
                                throw new TypeCastException("null cannot be cast to non-null type kotlin.Array<T>");
                            }
                            TimonResultManager.LIZ.invoke(str2, new ALambdaS32S1201000_12(c540270L0s, list2, iUV, str2, 0));
                        }
                    }
                }.LIZ(list, str, new InterfaceC538280Kx5<String[]>() { // from class: X.0KxK
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // X.InterfaceC538280Kx5
                    public final void invoke(String[] strArr2) {
                        String[] strArr3 = strArr2;
                        if (list.size() == strArr3.length) {
                            Function3<Boolean, String[], String[], Unit> function3 = c538440KxL.LIZ.LJ;
                            if (function3 != 0) {
                                Boolean bool = Boolean.TRUE;
                                Object[] array = list.toArray(new String[0]);
                                if (array != null) {
                                    function3.invoke(bool, array, new String[0]);
                                    return;
                                }
                                throw new TypeCastException("null cannot be cast to non-null type kotlin.Array<T>");
                            }
                            return;
                        }
                        list.removeAll(ArraysKt___ArraysKt.toSet(strArr3));
                        Function3<Boolean, String[], String[], Unit> function32 = c538440KxL.LIZ.LJ;
                        if (function32 == 0) {
                            return;
                        }
                        Boolean bool2 = Boolean.FALSE;
                        Object[] array2 = list.toArray(new String[0]);
                        if (array2 != null) {
                            function32.invoke(bool2, strArr3, array2);
                            return;
                        }
                        throw new TypeCastException("null cannot be cast to non-null type kotlin.Array<T>");
                    }
                });
                return;
            }
            if (extraInfo.LJIIL) {
                function0.invoke();
                return;
            } else {
                timonMediaCallback.LIZ(ResultCode.NoPermission.getValue(), null, null);
                return;
            }
        }
        timonMediaCallback.LIZ(ResultCode.ArgumentError.getValue(), null, "context 不是一个 FragmentActivity");
    }
}
