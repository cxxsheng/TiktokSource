package X;

import Y.AConsumerS129S0100000_42;
import Y.AFunctionS446S0100000_13;
import Y.AOSubscribeS34S1000000_13;
import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.net.Uri;
import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.lifecycle.ViewTreeLifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.im.abtest.IMOpenLinkMonitor;
import com.ss.android.ugc.aweme.im.sdk.abtest.IMMessageLinkNativePageExperiment;
import com.ss.android.ugc.aweme.im.sdk.abtest.IMSchemaLandingPageSpecialWithRichTextSetting;
import com.ss.android.ugc.aweme.im.sdk.abtest.IMSchemaOptimizeBlackListSetting;
import com.ss.android.ugc.aweme.im.sdk.view.DmtStatusViewDialog;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.thread.ImThreadManager;
import com.ss.android.ugc.route_monitor.impl.route_out.control.RouteOutCertDataHelper;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS367S0000000_13;
import kotlin.jvm.internal.ALambdaS95S1200000_13;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONObject;

/* renamed from: X.15vH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20716815vH {
    public static final List<String> LIZ = CollectionsKt__CollectionsJVMKt.listOf("v.douyin.com");

    public static void LIZLLL(String type) {
        Intrinsics.checkNotNullParameter(type, "type");
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJJIFFI("url_type", type);
        String str = C20848916bU.LJ;
        if (str != null) {
            c1849320y7D.LJJIFFI("type", str);
        }
        C1866710yZG.LJFF("chat_url_click", c1849320y7D.builder());
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x00d9 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00da A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00e1 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String LIZIZ(java.lang.String r11) throws java.lang.Throwable {
        /*
            java.lang.String r0 = "url"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r0)
            com.im.platform.PlatformAbility r0 = com.im.platform.PlatformAbility.LIZIZ
            X.0vds r0 = r0.getLegacy()
            java.util.Set r0 = r0.LJJIIJ()
            java.util.Iterator r2 = r0.iterator()
        L13:
            boolean r0 = r2.hasNext()
            r9 = 0
            if (r0 == 0) goto L31
            java.lang.Object r1 = r2.next()
            java.lang.String r1 = (java.lang.String) r1
            okhttp3.HttpUrl r0 = okhttp3.HttpUrl.parse(r11)
            if (r0 == 0) goto L2a
            java.lang.String r9 = r0.host()
        L2a:
            boolean r0 = android.text.TextUtils.equals(r9, r1)
            if (r0 == 0) goto L13
            return r11
        L31:
            android.net.Uri r3 = android.net.Uri.parse(r11)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r3)
            com.im.platform.PlatformAbility r2 = com.im.platform.PlatformAbility.LIZIZ
            X.0vds r0 = r2.getLegacy()
            java.util.Set r1 = r0.LJIIJ()
            boolean r0 = r1.isEmpty()
            if (r0 == 0) goto L7a
            java.util.List<java.lang.String> r1 = X.C20716815vH.LIZ
            java.lang.String r0 = r3.getHost()
            boolean r0 = kotlin.collections.CollectionsKt.contains(r1, r0)
        L52:
            java.lang.String r10 = ""
            if (r0 == 0) goto Led
            java.lang.String r6 = "1"
            java.lang.String r5 = "java/lang/Exception"
            java.lang.String r4 = "glonur"
            java.lang.String r3 = "c.s.a.u.aw.i.sd.ut.saf3"
            X.12ku r8 = new X.12ku
            r8.<init>(r11)
            X.0vPb r0 = r2.getAccount()
            java.lang.String r1 = r0.getCurSecUserId()
            boolean r0 = android.text.TextUtils.isEmpty(r1)
            if (r0 != 0) goto L76
            java.lang.String r0 = "sec_uid"
            r8.LIZ(r0, r1)
        L76:
            r7 = 12
            r2 = 0
            goto L83
        L7a:
            java.lang.String r0 = r3.getHost()
            boolean r0 = kotlin.collections.CollectionsKt.contains(r1, r0)
            goto L52
        L83:
            java.net.URL r1 = new java.net.URL     // Catch: java.lang.Exception -> Lc1 java.lang.Throwable -> Ldd
            java.lang.String r0 = r8.LIZIZ()     // Catch: java.lang.Exception -> Lc1 java.lang.Throwable -> Ldd
            r1.<init>(r0)     // Catch: java.lang.Exception -> Lc1 java.lang.Throwable -> Ldd
            java.net.URLConnection r8 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_openConnection(r1)     // Catch: java.lang.Exception -> Lc1 java.lang.Throwable -> Ldd
            java.lang.String r0 = "null cannot be cast to non-null type java.net.HttpURLConnection"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r8, r0)     // Catch: java.lang.Exception -> Lc1 java.lang.Throwable -> Ldd
            java.net.HttpURLConnection r8 = (java.net.HttpURLConnection) r8     // Catch: java.lang.Exception -> Lc1 java.lang.Throwable -> Ldd
            java.lang.String r0 = "HEAD"
            r8.setRequestMethod(r0)     // Catch: java.lang.Exception -> Lbf java.lang.Throwable -> Ldb
            java.lang.String r1 = "accept"
        */
        //  java.lang.String r0 = "*/*"
        /*
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_setRequestProperty(r8, r1, r0)     // Catch: java.lang.Exception -> Lbf java.lang.Throwable -> Ldb
            java.lang.String r1 = "connection"
            java.lang.String r0 = "Keep-Alive"
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_setRequestProperty(r8, r1, r0)     // Catch: java.lang.Exception -> Lbf java.lang.Throwable -> Ldb
            r8.setInstanceFollowRedirects(r2)     // Catch: java.lang.Exception -> Lbf java.lang.Throwable -> Ldb
            java.lang.String r0 = "Location"
            java.lang.String r1 = r8.getHeaderField(r0)     // Catch: java.lang.Exception -> Lbf java.lang.Throwable -> Ldb
            r8.disconnect()     // Catch: java.lang.Exception -> Lb7
            goto Ld7
        Lb7:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r3, r4, r5, r6)
            X.C559630LqQ.LJI(r0, r2, r2, r7)
            goto Ld7
        Lbf:
            r0 = move-exception
            goto Lc3
        Lc1:
            r0 = move-exception
            r8 = r9
        Lc3:
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r3, r4, r5, r6)     // Catch: java.lang.Throwable -> Ldb
            X.C559630LqQ.LJI(r0, r2, r2, r7)     // Catch: java.lang.Throwable -> Ldb
            if (r8 == 0) goto Ld6
            r8.disconnect()     // Catch: java.lang.Exception -> Lcf
            goto Ld6
        Lcf:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r3, r4, r5, r6)
            X.C559630LqQ.LJI(r0, r2, r2, r7)
        Ld6:
            r1 = r10
        Ld7:
            if (r1 == 0) goto Lda
            return r1
        Lda:
            return r10
        Ldb:
            r1 = move-exception
            goto Ldf
        Ldd:
            r1 = move-exception
            r8 = r9
        Ldf:
            if (r8 == 0) goto Lec
            r8.disconnect()     // Catch: java.lang.Exception -> Le5
            throw r1
        Le5:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r3, r4, r5, r6)
            X.C559630LqQ.LJI(r0, r2, r2, r7)
        Lec:
            throw r1
        Led:
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C20716815vH.LIZIZ(java.lang.String):java.lang.String");
    }

    public static void LIZ(Uri.Builder builder, String command) {
        Intrinsics.checkNotNullParameter(command, "command");
        String queryParameter = Uri.parse(command).getQueryParameter("extra_params");
        if (queryParameter != null) {
            JSONObject jSONObject = new JSONObject(queryParameter);
            Iterator<String> itKeys = jSONObject.keys();
            Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                builder.appendQueryParameter(next, JSONObjectProtectorUtils.getString(jSONObject, next));
                if (next.equals("from_request_id")) {
                    JSONObjectProtectorUtils.getString(jSONObject, next);
                }
            }
        }
    }

    public static void LIZJ(Context context, String url) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(url, "url");
        Uri.Builder builderBuildUpon = Uri.parse(url).buildUpon();
        builderBuildUpon.appendQueryParameter("need_out_animation", "4");
        builderBuildUpon.appendQueryParameter("finish_when_network_unavailable", "false");
        String string = builderBuildUpon.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        LIZLLL(LiveAudienceAvatarConfig.DEFAULT);
        C1726060uuP.LIZIZ(string, "safe_jump_to_web");
    }

    /* JADX WARN: Type inference failed for: r0v20, types: [T, io.reactivex.disposables.Disposable] */
    @JvmStatic
    public static final void LJ(Context context, String str, View view) {
        Object[] objArr;
        LifecycleOwner lifecycleOwner;
        final Lifecycle lifecycle;
        Intrinsics.checkNotNullParameter(context, "context");
        if (!((Boolean) IMMessageLinkNativePageExperiment.LIZ.getValue()).booleanValue()) {
            C1726060uuP.LIZIZ(str, "open_url_first_native");
            return;
        }
        if (str != null && str.length() != 0) {
            String host = Uri.parse(str).getHost();
            DmtStatusViewDialog dmtStatusViewDialog = null;
            if (IMOpenLinkMonitor.LIZ()) {
                RouteOutCertDataHelper.INSTANCE.notifyRouteOutCertId("63606530", (Map<String, ? extends Object>) null, (Activity) null, (Map<String, ? extends Object>) null);
                if (view != null && (lifecycleOwner = ViewTreeLifecycleOwner.get(view)) != null && (lifecycle = lifecycleOwner.getLifecycle()) != null) {
                    lifecycle.addObserver(new ByteXGenericLifecycleObserver() { // from class: X.0QXB
                        @Override // androidx.lifecycle.LifecycleEventObserver
                        public final void onStateChanged(LifecycleOwner lifecycleOwner2, Lifecycle.Event event) {
                            if (event == Lifecycle.Event.ON_DESTROY) {
                                onDestroy();
                            }
                        }

                        @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
                        public final void onDestroy() {
                            RouteOutCertDataHelper.INSTANCE.removeNotifiedRouteOutCertId("63606530");
                            Lifecycle lifecycle2 = lifecycle;
                            if (lifecycle2 != null) {
                                lifecycle2.removeObserver(this);
                            }
                        }
                    });
                }
            }
            if (IMSchemaLandingPageSpecialWithRichTextSetting.LIZIZ && (objArr = (Object[]) IMSchemaOptimizeBlackListSetting.LIZIZ.getValue()) != null && !ArraysKt___ArraysKt.contains((String[]) objArr, host)) {
                C1754270vdu.LIZIZ().LLILII(context, str);
                if (context instanceof Activity) {
                    ((Activity) context).overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);
                    return;
                }
                return;
            }
            final Ref.ObjectRef objectRef = new Ref.ObjectRef();
            if (context instanceof Activity) {
                dmtStatusViewDialog = new DmtStatusViewDialog((Activity) context);
                dmtStatusViewDialog.setCanceledOnTouchOutside(true);
                GlobalProxyLancet.com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_setOnCancelListener(dmtStatusViewDialog, new DialogInterface.OnCancelListener() { // from class: X.06Rq
                    @Override // android.content.DialogInterface.OnCancelListener
                    public final void onCancel(DialogInterface dialogInterface) {
                        Disposable disposable;
                        Disposable disposable2 = objectRef.element;
                        if (disposable2 != null && !disposable2.isDisposed() && (disposable = objectRef.element) != null) {
                            disposable.dispose();
                        }
                    }
                });
                GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(dmtStatusViewDialog);
            }
            objectRef.element = Observable.create(new AOSubscribeS34S1000000_13(str, 11)).subscribeOn(ImThreadManager.LIZLLL()).flatMap(new AFunctionS446S0100000_13(AFLambdaS367S0000000_13.get$arr$(167), 32)).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS129S0100000_42((Function1) new ALambdaS95S1200000_13(context, str, dmtStatusViewDialog, 7), 61), new AConsumerS129S0100000_42((Function1) new ALambdaS95S1200000_13(context, str, dmtStatusViewDialog, 8), 61));
            return;
        }
        IMLog.i("SafeUrlOpenHelper", "openUrl url empty");
    }
}
