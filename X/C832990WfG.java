package X;

import android.app.Dialog;
import android.content.res.Resources;
import android.view.View;
import android.view.Window;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.timon.permission_keeper.activity.RequestPermissionActivity;
import com.bytedance.timon.permission_keeper.manager.PermissionKeeperManager;
import com.bytedance.timon.permission_keeper.scene_store.SceneStore;
import com.bytedance.timon.permission_keeper.utils.PermissionEventReporter;
import com.bytedance.timon.permission_keeper.utils.PermissionKeeperUtil;
import com.bytedance.timonbase.TMEnv;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* renamed from: X.0WfG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C832990WfG {
    public C832990WfG LIZ;
    public final RequestPermissionActivity LIZIZ;
    public final String[] LIZJ;
    public final int LIZLLL;
    public final List<String> LJ;
    public final List<Integer> LJFF;

    /* JADX WARN: Type inference failed for: r11v1, types: [X.0WfJ] */
    public final void LIZ(final String str) throws JSONException {
        boolean z;
        String[] strArr = this.LIZJ;
        int length = strArr.length;
        int i = 0;
        while (true) {
            if (i < length) {
                if (this.LIZIZ.checkSelfPermission(strArr[i]) == 0) {
                    i++;
                } else {
                    z = false;
                    break;
                }
            } else {
                z = true;
                break;
            }
        }
        if (z) {
            if (str.length() > 0) {
                for (String str2 : this.LIZJ) {
                    if (SceneStore.LIZIZ.LIZ(str, str2) != 0) {
                        StringBuilder sb = new StringBuilder("needShowSceneDialog,");
                        String string = Arrays.toString(this.LIZJ);
                        Intrinsics.checkNotNullExpressionValue(string, "java.util.Arrays.toString(this)");
                        sb.append(string);
                        C1243720iMR.LJ("permission_keeper_log", sb.toString());
                        final RequestPermissionActivity requestPermissionActivity = this.LIZIZ;
                        final int i2 = this.LIZLLL;
                        final String[] strArr2 = this.LIZJ;
                        requestPermissionActivity.getClass();
                        final String strLIZIZ = PermissionKeeperUtil.LIZIZ((String) ArraysKt___ArraysKt.first(strArr2), str);
                        if (strLIZIZ == null) {
                            strLIZIZ = "";
                        }
                        final ?? r11 = new C06R4() { // from class: X.0WfJ
                            @Override // X.C06R4
                            public final void onGranted() throws JSONException {
                                RequestPermissionActivity requestPermissionActivity2 = requestPermissionActivity;
                                PermissionEventReporter.LIZJ(requestPermissionActivity2.d, strArr2, requestPermissionActivity2.e, str, requestPermissionActivity2.f, "app_scene", "granted");
                                for (String str3 : strArr2) {
                                    boolean z2 = PermissionKeeperManager.LIZ;
                                    PermissionKeeperManager.LIZLLL(0, "ScenePermissionRequestTimonDialog", str, str3);
                                }
                                int length2 = strArr2.length;
                                int[] iArr = new int[length2];
                                for (int i3 = 0; i3 < length2; i3++) {
                                    iArr[i3] = 0;
                                }
                                requestPermissionActivity.LIZ(i2, strArr2, iArr);
                            }

                            @Override // X.C06R4
                            public final void onDenied() throws JSONException {
                                RequestPermissionActivity requestPermissionActivity2 = requestPermissionActivity;
                                PermissionEventReporter.LIZJ(requestPermissionActivity2.d, strArr2, requestPermissionActivity2.e, str, requestPermissionActivity2.f, "app_scene", "denied");
                                Pair<String, String> pair = C833060WfN.LIZ;
                                C833060WfN.LIZ = TuplesKt.to(str, ArraysKt___ArraysKt.first(strArr2));
                                CopyOnWriteArrayList<C833090WfQ> copyOnWriteArrayList = C833060WfN.LIZIZ;
                                if (!copyOnWriteArrayList.isEmpty()) {
                                    ((C833090WfQ) CollectionsKt___CollectionsKt.last((List) copyOnWriteArrayList)).LIZIZ = true;
                                }
                                for (String str3 : strArr2) {
                                    boolean z2 = PermissionKeeperManager.LIZ;
                                    PermissionKeeperManager.LIZLLL(-1, "ScenePermissionRequestTimonDialog", str, str3);
                                }
                                int length2 = strArr2.length;
                                int[] iArr = new int[length2];
                                for (int i3 = 0; i3 < length2; i3++) {
                                    iArr[i3] = -1;
                                }
                                requestPermissionActivity.LIZ(i2, strArr2, iArr);
                            }
                        };
                        requestPermissionActivity.h.post(new Runnable() { // from class: X.0WfL
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() throws JSONException {
                                RequestPermissionActivity requestPermissionActivity2 = requestPermissionActivity;
                                requestPermissionActivity2.k = PermissionKeeperManager.LJIILIIL.invoke(requestPermissionActivity2, str, strArr2, strLIZIZ, r11);
                                RequestPermissionActivity requestPermissionActivity3 = requestPermissionActivity;
                                PermissionEventReporter.LIZJ(requestPermissionActivity3.d, strArr2, requestPermissionActivity3.e, str, requestPermissionActivity3.f, "app_scene", "show");
                                Dialog dialog = requestPermissionActivity.k;
                                if (dialog != null) {
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(dialog);
                                }
                            }
                        });
                        return;
                    }
                }
                boolean z2 = PermissionKeeperManager.LIZ;
                PermissionKeeperManager.LIZJ(this.LIZLLL, this.LIZJ);
                String str3 = C0WGJ.LIZ;
                C0WGJ.LIZIZ(this.LIZIZ, this.LIZJ, this.LIZLLL);
                return;
            }
            boolean z3 = PermissionKeeperManager.LIZ;
            PermissionKeeperManager.LIZJ(this.LIZLLL, this.LIZJ);
            String str4 = C0WGJ.LIZ;
            C0WGJ.LIZIZ(this.LIZIZ, this.LIZJ, this.LIZLLL);
            return;
        }
        if (PermissionKeeperManager.LIZJ) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("alwaysNeedShowPopupWindow,");
            sb2.append(this.LIZJ[0]);
            C1243720iMR.LJ("permission_keeper_log", StringBuilderCache.release(sb2));
            final RequestPermissionActivity requestPermissionActivity2 = this.LIZIZ;
            final String str5 = this.LIZJ[0];
            requestPermissionActivity2.h.postDelayed(new Runnable() { // from class: X.0WfH
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() throws Resources.NotFoundException {
                    View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
                    Boolean bool = (Boolean) ((LinkedHashMap) requestPermissionActivity2.f8120m).get(str5);
                    if ((bool == null || !bool.booleanValue()) && !requestPermissionActivity2.isFinishing()) {
                        if (PermissionKeeperManager.LIZIZ) {
                            RequestPermissionActivity requestPermissionActivity3 = requestPermissionActivity2;
                            String str6 = str5;
                            String str7 = str;
                            requestPermissionActivity3.getClass();
                            if (PermissionKeeperUtil.LIZJ(str6) != null && PermissionKeeperUtil.LIZIZ(str6, str7) != null) {
                                Animation animationLoadAnimation = AnimationUtils.loadAnimation(requestPermissionActivity3, R.anim.__res_0x7f0102ff);
                                TextView textView = requestPermissionActivity3.o;
                                if (textView != null) {
                                    textView.setText(PermissionKeeperUtil.LIZJ(str6));
                                }
                                TextView textView2 = requestPermissionActivity3.p;
                                if (textView2 != null) {
                                    textView2.setText(PermissionKeeperUtil.LIZIZ(str6, str7));
                                }
                                LinearLayout linearLayout = requestPermissionActivity3.n;
                                if (linearLayout != null) {
                                    linearLayout.startAnimation(animationLoadAnimation);
                                }
                                LinearLayout linearLayout2 = requestPermissionActivity3.n;
                                if (linearLayout2 != null) {
                                    linearLayout2.setVisibility(0);
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        RequestPermissionActivity requestPermissionActivity4 = requestPermissionActivity2;
                        if (requestPermissionActivity4.j == null) {
                            requestPermissionActivity4.j = new C833010WfI(requestPermissionActivity2);
                        }
                        C833010WfI c833010WfI = requestPermissionActivity2.j;
                        if (c833010WfI == null) {
                            return;
                        }
                        String str8 = str5;
                        String str9 = str;
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss(c833010WfI);
                        c833010WfI.update();
                        c833010WfI.LIZ.setText(PermissionKeeperUtil.LIZJ(str8));
                        c833010WfI.LIZIZ.setText(PermissionKeeperUtil.LIZIZ(str8, str9));
                        c833010WfI.LIZLLL = str8;
                        c833010WfI.LIZJ = System.currentTimeMillis();
                        if (!c833010WfI.LJ.isFinishing()) {
                            Window window = c833010WfI.LJ.getWindow();
                            View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView2 = null;
                            if (window != null && (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window)) != null && viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView.getWindowToken() != null) {
                                Window window2 = c833010WfI.LJ.getWindow();
                                if (window2 != null) {
                                    viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window2);
                                }
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_showAtLocation_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_showAtLocation_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$PopupWindowLancet_showAtLocation(c833010WfI, viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView2, 48, 0, 0);
                            }
                        }
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("popup window show:");
                        sb3.append(str8);
                        sb3.append(", ");
                        sb3.append(str9);
                        C1243720iMR.LIZ("PermissionKeeper", StringBuilderCache.release(sb3));
                    }
                }
            }, requestPermissionActivity2.i);
        } else {
            String str6 = this.LIZJ[0];
            if (PermissionKeeperUtil.LIZ == null) {
                PermissionKeeperUtil.LIZ = C1243490iM4.LIZJ().LIZ(1, TMEnv.LJ, "timon_permission_preferences");
            }
            InterfaceC832770Weu interfaceC832770Weu = PermissionKeeperUtil.LIZ;
            if (interfaceC832770Weu != null && interfaceC832770Weu.getBoolean(str6, false)) {
                RequestPermissionActivity requestPermissionActivity3 = this.LIZIZ;
                for (String str7 : this.LIZJ) {
                    String str8 = C0WGJ.LIZ;
                    if (requestPermissionActivity3.shouldShowRequestPermissionRationale(str7)) {
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("needShowPopupWindow,");
                        sb3.append(this.LIZJ[0]);
                        C1243720iMR.LJ("permission_keeper_log", StringBuilderCache.release(sb3));
                        final RequestPermissionActivity requestPermissionActivity4 = this.LIZIZ;
                        final String str9 = this.LIZJ[0];
                        requestPermissionActivity4.h.postDelayed(new Runnable() { // from class: X.0WfH
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() throws Resources.NotFoundException {
                                View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
                                Boolean bool = (Boolean) ((LinkedHashMap) requestPermissionActivity4.f8120m).get(str9);
                                if ((bool == null || !bool.booleanValue()) && !requestPermissionActivity4.isFinishing()) {
                                    if (PermissionKeeperManager.LIZIZ) {
                                        RequestPermissionActivity requestPermissionActivity32 = requestPermissionActivity4;
                                        String str62 = str9;
                                        String str72 = str;
                                        requestPermissionActivity32.getClass();
                                        if (PermissionKeeperUtil.LIZJ(str62) != null && PermissionKeeperUtil.LIZIZ(str62, str72) != null) {
                                            Animation animationLoadAnimation = AnimationUtils.loadAnimation(requestPermissionActivity32, R.anim.__res_0x7f0102ff);
                                            TextView textView = requestPermissionActivity32.o;
                                            if (textView != null) {
                                                textView.setText(PermissionKeeperUtil.LIZJ(str62));
                                            }
                                            TextView textView2 = requestPermissionActivity32.p;
                                            if (textView2 != null) {
                                                textView2.setText(PermissionKeeperUtil.LIZIZ(str62, str72));
                                            }
                                            LinearLayout linearLayout = requestPermissionActivity32.n;
                                            if (linearLayout != null) {
                                                linearLayout.startAnimation(animationLoadAnimation);
                                            }
                                            LinearLayout linearLayout2 = requestPermissionActivity32.n;
                                            if (linearLayout2 != null) {
                                                linearLayout2.setVisibility(0);
                                                return;
                                            }
                                            return;
                                        }
                                        return;
                                    }
                                    RequestPermissionActivity requestPermissionActivity42 = requestPermissionActivity4;
                                    if (requestPermissionActivity42.j == null) {
                                        requestPermissionActivity42.j = new C833010WfI(requestPermissionActivity4);
                                    }
                                    C833010WfI c833010WfI = requestPermissionActivity4.j;
                                    if (c833010WfI == null) {
                                        return;
                                    }
                                    String str82 = str9;
                                    String str92 = str;
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss(c833010WfI);
                                    c833010WfI.update();
                                    c833010WfI.LIZ.setText(PermissionKeeperUtil.LIZJ(str82));
                                    c833010WfI.LIZIZ.setText(PermissionKeeperUtil.LIZIZ(str82, str92));
                                    c833010WfI.LIZLLL = str82;
                                    c833010WfI.LIZJ = System.currentTimeMillis();
                                    if (!c833010WfI.LJ.isFinishing()) {
                                        Window window = c833010WfI.LJ.getWindow();
                                        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView2 = null;
                                        if (window != null && (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window)) != null && viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView.getWindowToken() != null) {
                                            Window window2 = c833010WfI.LJ.getWindow();
                                            if (window2 != null) {
                                                viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window2);
                                            }
                                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_showAtLocation_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_showAtLocation_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$PopupWindowLancet_showAtLocation(c833010WfI, viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView2, 48, 0, 0);
                                        }
                                    }
                                    StringBuilder sb32 = StringBuilderCache.get();
                                    sb32.append("popup window show:");
                                    sb32.append(str82);
                                    sb32.append(", ");
                                    sb32.append(str92);
                                    C1243720iMR.LIZ("PermissionKeeper", StringBuilderCache.release(sb32));
                                }
                            }
                        }, requestPermissionActivity4.i);
                        break;
                    }
                }
            } else {
                StringBuilder sb32 = StringBuilderCache.get();
                sb32.append("needShowPopupWindow,");
                sb32.append(this.LIZJ[0]);
                C1243720iMR.LJ("permission_keeper_log", StringBuilderCache.release(sb32));
                final RequestPermissionActivity requestPermissionActivity42 = this.LIZIZ;
                final String str92 = this.LIZJ[0];
                requestPermissionActivity42.h.postDelayed(new Runnable() { // from class: X.0WfH
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() throws Resources.NotFoundException {
                        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
                        Boolean bool = (Boolean) ((LinkedHashMap) requestPermissionActivity42.f8120m).get(str92);
                        if ((bool == null || !bool.booleanValue()) && !requestPermissionActivity42.isFinishing()) {
                            if (PermissionKeeperManager.LIZIZ) {
                                RequestPermissionActivity requestPermissionActivity32 = requestPermissionActivity42;
                                String str62 = str92;
                                String str72 = str;
                                requestPermissionActivity32.getClass();
                                if (PermissionKeeperUtil.LIZJ(str62) != null && PermissionKeeperUtil.LIZIZ(str62, str72) != null) {
                                    Animation animationLoadAnimation = AnimationUtils.loadAnimation(requestPermissionActivity32, R.anim.__res_0x7f0102ff);
                                    TextView textView = requestPermissionActivity32.o;
                                    if (textView != null) {
                                        textView.setText(PermissionKeeperUtil.LIZJ(str62));
                                    }
                                    TextView textView2 = requestPermissionActivity32.p;
                                    if (textView2 != null) {
                                        textView2.setText(PermissionKeeperUtil.LIZIZ(str62, str72));
                                    }
                                    LinearLayout linearLayout = requestPermissionActivity32.n;
                                    if (linearLayout != null) {
                                        linearLayout.startAnimation(animationLoadAnimation);
                                    }
                                    LinearLayout linearLayout2 = requestPermissionActivity32.n;
                                    if (linearLayout2 != null) {
                                        linearLayout2.setVisibility(0);
                                        return;
                                    }
                                    return;
                                }
                                return;
                            }
                            RequestPermissionActivity requestPermissionActivity422 = requestPermissionActivity42;
                            if (requestPermissionActivity422.j == null) {
                                requestPermissionActivity422.j = new C833010WfI(requestPermissionActivity42);
                            }
                            C833010WfI c833010WfI = requestPermissionActivity42.j;
                            if (c833010WfI == null) {
                                return;
                            }
                            String str82 = str92;
                            String str922 = str;
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss(c833010WfI);
                            c833010WfI.update();
                            c833010WfI.LIZ.setText(PermissionKeeperUtil.LIZJ(str82));
                            c833010WfI.LIZIZ.setText(PermissionKeeperUtil.LIZIZ(str82, str922));
                            c833010WfI.LIZLLL = str82;
                            c833010WfI.LIZJ = System.currentTimeMillis();
                            if (!c833010WfI.LJ.isFinishing()) {
                                Window window = c833010WfI.LJ.getWindow();
                                View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView2 = null;
                                if (window != null && (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window)) != null && viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView.getWindowToken() != null) {
                                    Window window2 = c833010WfI.LJ.getWindow();
                                    if (window2 != null) {
                                        viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window2);
                                    }
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_showAtLocation_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_showAtLocation_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$PopupWindowLancet_showAtLocation(c833010WfI, viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView2, 48, 0, 0);
                                }
                            }
                            StringBuilder sb322 = StringBuilderCache.get();
                            sb322.append("popup window show:");
                            sb322.append(str82);
                            sb322.append(", ");
                            sb322.append(str922);
                            C1243720iMR.LIZ("PermissionKeeper", StringBuilderCache.release(sb322));
                        }
                    }
                }, requestPermissionActivity42.i);
                break;
            }
        }
        RequestPermissionActivity requestPermissionActivity5 = this.LIZIZ;
        PermissionEventReporter.LIZJ(requestPermissionActivity5.d, this.LIZJ, requestPermissionActivity5.e, str, requestPermissionActivity5.f, "system", "show");
        boolean z4 = PermissionKeeperManager.LIZ;
        PermissionKeeperManager.LIZJ(this.LIZLLL, this.LIZJ);
        String str10 = C0WGJ.LIZ;
        C0WGJ.LIZIZ(this.LIZIZ, this.LIZJ, this.LIZLLL);
    }

    public C832990WfG(RequestPermissionActivity requestPermissionActivity, String[] strArr, int i, List<String> list, List<Integer> list2) {
        this.LIZIZ = requestPermissionActivity;
        this.LIZJ = strArr;
        this.LIZLLL = i;
        this.LJ = list;
        this.LJFF = list2;
    }
}
