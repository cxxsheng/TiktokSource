package com.bytedance.android.livesdk.chatroom.viewmodule.toolbar_behavior.watchlater;

import X.AbstractC1128204Mr;
import X.C078O;
import X.C078W;
import X.C07L9;
import X.C0AR0;
import X.C0XNL;
import X.C18507076o;
import X.C1888507Lc;
import X.C2359291HGy;
import X.C274780Aj3;
import Y.AConsumerS91S0100000_3;
import android.content.Context;
import android.view.View;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.core.utils.DataCenterExtensionsKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.IToolbarManager$IToolbarBehavior$CC;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.control.MorePanelDynamicControllerViewModel;
import com.bytedance.android.livesdk.reddot.RedDot;
import com.bytedance.android.livesdk.utils.JsonUtilsKt;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import defpackage.v2;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes34.dex */
public final class WatchLaterBehavior implements C078W {
    public final DataCenter a;
    public final Context b;
    public Integer c;
    public TextView d;
    public View e;
    public final String f;
    public final CompositeDisposable g;
    public final int h;
    public final int i;
    public final C078O j;

    @Override // X.C078W
    public final /* synthetic */ void Fq(C1888507Lc c1888507Lc) {
        IToolbarManager$IToolbarBehavior$CC.$default$onShow(c1888507Lc, this);
    }

    @Override // X.C078W
    public final /* synthetic */ void KC(C1888507Lc c1888507Lc) {
        IToolbarManager$IToolbarBehavior$CC.$default$onBehaviorUpdate(c1888507Lc, this);
    }

    @Override // X.C078W
    public final /* synthetic */ void onHide(boolean z) {
        IToolbarManager$IToolbarBehavior$CC.$default$onHide(this, z);
    }

    @Override // X.C078W
    public final /* synthetic */ RedDot q() {
        return IToolbarManager$IToolbarBehavior$CC.$default$configRedDot(this);
    }

    @Override // X.C078W
    public final /* synthetic */ void qd(AbstractC1128204Mr abstractC1128204Mr) {
        IToolbarManager$IToolbarBehavior$CC.$default$onCommand(this, abstractC1128204Mr);
    }

    @Override // X.C078W
    public final /* synthetic */ void ry(ToolbarButton toolbarButton) {
        IToolbarManager$IToolbarBehavior$CC.$default$setCurToolbarButton(this, toolbarButton);
    }

    @Override // X.C078W
    public final /* synthetic */ void setAlpha(float f) {
        IToolbarManager$IToolbarBehavior$CC.$default$setAlpha(this, f);
    }

    @Override // X.C078W
    public final /* synthetic */ boolean showRedDot() {
        return IToolbarManager$IToolbarBehavior$CC.$default$showRedDot(this);
    }

    @Override // X.C078W
    public final void onDialogClose() {
        this.a.lambda$put$1("more_pane_watch_later_show_log_send", Boolean.FALSE);
    }

    public final Map<String, String> LIZIZ() {
        String str;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("from_panel", "more_function_panel");
        Integer num = this.c;
        int i = this.h;
        if (num != null && num.intValue() == i) {
            str = "watch_later";
        } else {
            int i2 = this.i;
            if (num != null && num.intValue() == i2) {
                str = "cancel_watch_later";
            } else {
                str = "";
            }
        }
        linkedHashMap.put("icon_status", str);
        linkedHashMap.put("event_page", "live_detail");
        return linkedHashMap;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ(this, view);
        } else {
            OperateMonitor.onClick(view, WatchLaterBehavior.class.getName());
            LIZ(this, view);
        }
    }

    public final void LIZJ(C07L9 c07l9) {
        String str;
        List<String> urls;
        TextView textView = this.d;
        if (textView != null) {
            textView.setText(c07l9.getDisplayText());
        }
        ImageModel icon = c07l9.getIcon();
        if (icon == null || (urls = icon.getUrls()) == null || (str = (String) CollectionsKt___CollectionsKt.firstOrNull((List) urls)) == null) {
            str = "";
        }
        RxUtilKt.LIZIZ(C18507076o.LIZ(str).toMaybe().observeOn(AndroidSchedulers.mainThread()).doOnError(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(this, 649), 431)).LJIIIZ().subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(this, 650), 431)), this.g);
        this.a.lambda$put$1("action_click_panel_watch_later", c07l9.LIZ());
    }

    @Override // X.C078W
    public final void j0(View view, DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        this.g.dispose();
    }

    @Override // X.C078W
    public final void LLLLLLIL(View view, DataCenter dataCenter) {
        boolean zQ0;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        this.e = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.icon);
        this.d = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ob2);
        Boolean bool = (Boolean) this.a.get("more_pane_watch_later_show_log_send", (String) Boolean.FALSE);
        C078O c078o = this.j;
        if (c078o != null) {
            zQ0 = c078o.Q0();
        } else {
            zQ0 = true;
        }
        if (!bool.booleanValue() && !zQ0) {
            this.a.lambda$put$1("more_pane_watch_later_show_log_send", Boolean.TRUE);
            C2359291HGy.LIZLLL().sendLog("livesdk_watch_later_icon_show", LIZIZ(), Room.class, C274780Aj3.class);
        }
    }

    public static void LIZ(WatchLaterBehavior watchLaterBehavior, View view) {
        String simpleName;
        watchLaterBehavior.getClass();
        C2359291HGy.LIZLLL().sendLog("livesdk_watch_later_icon_click", watchLaterBehavior.LIZIZ(), Room.class, C274780Aj3.class);
        Integer num = watchLaterBehavior.c;
        int i = watchLaterBehavior.h;
        if (num != null && num.intValue() == i) {
            LiveWatchLaterRequestUtilsKt.LIZ(new C0AR0(DataCenterExtensionsKt.room(watchLaterBehavior.a).getRoomId(), "room", watchLaterBehavior.g, watchLaterBehavior.f, new ALambdaS887S0100000_3(watchLaterBehavior, 647)));
        } else {
            int i2 = watchLaterBehavior.i;
            if (num != null && num.intValue() == i2) {
                watchLaterBehavior.c = Integer.valueOf(watchLaterBehavior.h);
                LiveWatchLaterRequestUtilsKt.LIZIZ(new C0AR0(DataCenterExtensionsKt.room(watchLaterBehavior.a).getRoomId(), "room", watchLaterBehavior.g, watchLaterBehavior.f, new ALambdaS887S0100000_3(watchLaterBehavior, 648)));
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(watchLaterBehavior.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.li.ch.vie2.too.wat1.WatchLaterBehavior", "com_bytedance_android_livesdk_chatroom_viewmodule_toolbar_behavior_watchlater_WatchLaterBehavior_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public WatchLaterBehavior(C1888507Lc model, DataCenter dataCenter, Context context) {
        Integer numValueOf;
        JSONObject jsonObject;
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = dataCenter;
        this.b = context;
        String str = model.LJIILIIL;
        if (str != null && (jsonObject = JsonUtilsKt.toJsonObject(str)) != null) {
            numValueOf = Integer.valueOf(jsonObject.optInt("status"));
        } else {
            numValueOf = null;
        }
        this.c = numValueOf;
        this.f = "WatchLaterBehavior";
        this.g = new CompositeDisposable();
        this.h = 1;
        this.i = 2;
        this.j = (C078O) MorePanelDynamicControllerViewModel.w.getInstance(dataCenter);
    }
}
