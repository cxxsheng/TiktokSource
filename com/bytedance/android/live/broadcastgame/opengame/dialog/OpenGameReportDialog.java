package com.bytedance.android.live.broadcastgame.opengame.dialog;

import X.C1261510ip8;
import X.C1261570ipE;
import X.C1458540nwv;
import X.C1459210ny0;
import X.C1621630sBy;
import Y.AConsumerS117S0100000_30;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import android.widget.TextView;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.live.broadcastgame.api.openplatform.PluginType;
import com.bytedance.android.live.broadcastgame.opengame.network.GameReportApi;
import com.bytedance.android.live.broadcastgame.opengame.network.LiveOpenGameClient;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.tt.miniapphost.AppbrandHostConstants;
import defpackage.v2;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.io.Serializable;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.ALambdaS861S0100000_30;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes25.dex */
public final class OpenGameReportDialog extends FragmentActivity {

    /* renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ int f5716m = 0;
    public int b;
    public Disposable c;
    public Function1<? super Integer, Unit> l;
    public Map<Integer, View> a = new LinkedHashMap();
    public boolean d = true;
    public final Lazy e = LazyKt__LazyJVMKt.lazy(new ALambdaS861S0100000_30(this, 345));
    public final Lazy f = LazyKt__LazyJVMKt.lazy(new ALambdaS861S0100000_30(this, 349));
    public final Lazy g = LazyKt__LazyJVMKt.lazy(new ALambdaS861S0100000_30(this, 346));
    public final Lazy h = LazyKt__LazyJVMKt.lazy(new ALambdaS861S0100000_30(this, 343));
    public final Lazy i = LazyKt__LazyJVMKt.lazy(new ALambdaS861S0100000_30(this, 344));
    public final Lazy j = LazyKt__LazyJVMKt.lazy(new ALambdaS861S0100000_30(this, 348));
    public final Lazy k = LazyKt__LazyJVMKt.lazy(new ALambdaS861S0100000_30(this, 347));

    public static final class InnerPageParams implements Serializable {
        public static final C1459210ny0 Companion = new Object() { // from class: X.0ny0
        };
        public static final long serialVersionUID = 1;

        @SerializedName(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH)
        public final String path;

        @SerializedName("query")
        public final String query;

        public final Object[] LIZ() {
            return new Object[]{this.path, this.query};
        }

        public final InnerPageParams copy(String path, String query) {
            Intrinsics.checkNotNullParameter(path, "path");
            Intrinsics.checkNotNullParameter(query, "query");
            return new InnerPageParams(path, query);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof InnerPageParams) {
                return CheckNpe.checkEqual(((InnerPageParams) obj).LIZ(), LIZ());
            }
            return false;
        }

        public int hashCode() {
            return Objects.hash(LIZ());
        }

        public String toString() {
            return CheckNpe.toStringFormat("OpenGameReportDialog$InnerPageParams:%s,%s", LIZ());
        }

        public final String getPath() {
            return this.path;
        }

        public final String getQuery() {
            return this.query;
        }

        public InnerPageParams(String path, String query) {
            Intrinsics.checkNotNullParameter(path, "path");
            Intrinsics.checkNotNullParameter(query, "query");
            this.path = path;
            this.query = query;
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        Function1<? super Integer, Unit> function1 = this.l;
        if (function1 != null) {
            function1.invoke(Integer.valueOf(this.b));
        }
        this.l = null;
        Disposable disposable = this.c;
        if (disposable != null) {
            disposable.dispose();
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
        this.b = 0;
        if (!this.d) {
            W3();
        }
        this.d = false;
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.l.bro2.ope.di.OpenGameReportDialog", "com_bytedance_android_live_broadcastgame_opengame_dialog_OpenGameReportDialog_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.a.l.bro2.ope.di.OpenGameReportDialog", "com_bytedance_android_live_broadcastgame_opengame_dialog_OpenGameReportDialog_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public final void W3() {
        String str;
        Lazy<LiveOpenGameClient> lazy = LiveOpenGameClient.LIZLLL;
        GameReportApi gameReportApi = (GameReportApi) C1458540nwv.LIZ().LIZ(GameReportApi.class);
        if (((Number) this.j.getValue()).intValue() == PluginType.MINI_APP.getValue()) {
            str = "micro_app";
        } else {
            str = "mini_app";
        }
        this.c = gameReportApi.getReportReasonList(str, ((Number) this.f.getValue()).longValue()).observeOn(AndroidSchedulers.mainThread()).subscribeOn(Schedulers.io()).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 540), 244), new AConsumerS117S0100000_30((Function1) AFLambdaS383S0000000_25.get$arr$(51), 244));
    }

    public final View _$_findCachedViewById(int i) {
        if (this.a == null) {
            this.a = new LinkedHashMap();
        }
        View viewFindViewById = this.a.get(Integer.valueOf(i));
        if (viewFindViewById == null) {
            viewFindViewById = findViewById(i);
            if (viewFindViewById != null) {
                this.a.put(Integer.valueOf(i), viewFindViewById);
            } else {
                return null;
            }
        }
        return viewFindViewById;
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        String name = OpenGameReportDialog.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d271e);
        getWindow().setGravity(80);
        getWindow().setLayout(-1, -2);
        overridePendingTransition(R.anim.slide_in_bottom, R.anim.slide_out_bottom);
        int i = 0;
        if (!StringsKt__StringsKt.isBlank((String) this.e.getValue())) {
            ((TextView) _$_findCachedViewById(R.id.tv_desc)).setText(C1621630sBy.LJJIIJ(R.string.__res_0x7f11ade8, this.e.getValue()));
        }
        View view_$_findCachedViewById = _$_findCachedViewById(R.id.tv_desc);
        Boolean boolValueOf = Boolean.valueOf(true ^ StringsKt__StringsKt.isBlank((String) this.e.getValue()));
        Intrinsics.checkNotNullParameter(view_$_findCachedViewById, "<this>");
        if (!Intrinsics.areEqual(boolValueOf, Boolean.TRUE)) {
            i = 8;
        }
        view_$_findCachedViewById.setVisibility(i);
        W3();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.wg__res_0x7f0a9343), new View.OnClickListener() { // from class: X.04ea
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view);
                } else {
                    OperateMonitor.onClick(view, ViewOnClickListenerC1191304ea.class.getName());
                    LIZ(this, view);
                }
            }

            public static void LIZ(ViewOnClickListenerC1191304ea viewOnClickListenerC1191304ea, View view) {
                String simpleName;
                viewOnClickListenerC1191304ea.getClass();
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(viewOnClickListenerC1191304ea.toString());
                        sb.append(',');
                        if (view == null) {
                            simpleName = null;
                        } else {
                            simpleName = view.getClass().getSimpleName();
                        }
                        sb.append(simpleName);
                        sb.append(',');
                        sb.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.l.bro2.ope.di.OpenGameReportDialog$onCreate$1", "com_bytedance_android_live_broadcastgame_opengame_dialog_OpenGameReportDialog$onCreate$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), OpenGameReportDialog.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
