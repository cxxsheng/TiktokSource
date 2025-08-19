package com.bytedance.android.live.broadcastgame.opengame.panel;

import X.C1408480meB;
import X.C1475100oNd;
import X.C2359291HGy;
import X.C274780Aj3;
import X.RunnableC1475090oNc;
import android.content.SharedPreferences;
import com.bytedance.android.live.broadcastgame.opengame.panel.ShowTipsHelper;
import com.bytedance.android.live.broadcastgame.opengame.runtime.PluginContext;
import com.bytedance.android.live.core.utils.MainThreadPostUtils;
import com.bytedance.android.livesdk.log.filter.ILiveLogFilter;
import com.bytedance.android.livesdk.utils.SPHelper;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS302S0000000_6;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes25.dex */
public final class ShowTipsHelper {
    public final PluginContext LIZ;
    public final Function0<Boolean> LIZIZ;
    public final Function0<Unit> LIZJ;
    public final Lazy LIZLLL;
    public final Lazy LJ;
    public final Lazy LJFF;
    public RunnableC1475090oNc LJI;
    public boolean LJII;
    public boolean LJIIIIZZ;
    public C1475100oNd LJIIIZ;

    public final void LIZ() {
        DataCenter dataCenter;
        MainThreadPostUtils.LIZLLL(this.LJI);
        PluginContext pluginContext = this.LIZ;
        if (pluginContext != null && (dataCenter = pluginContext.getDataCenter()) != null) {
            dataCenter.removeObserver(this.LJIIIZ);
        }
        this.LJIIIIZZ = false;
    }

    /* JADX WARN: Type inference failed for: r0v16, types: [X.0oNc] */
    /* JADX WARN: Type inference failed for: r0v17, types: [X.0oNd] */
    public final void LIZIZ() {
        PluginContext pluginContext;
        final int i;
        long j;
        Map<String, String> map;
        String str;
        Boolean value = C1408480meB.LIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        if (value.booleanValue() && (pluginContext = this.LIZ) != null && !this.LJIIIIZZ && !pluginContext.isAnchor() && !pluginContext.getPluginInfo().LJIIJJI && !SPHelper.getSp().getBoolean("live.key.AUDIENCE_HAS_COLLECTED_V2", false) && (i = SPHelper.getSp().getInt("live.key.SHOW_START_GAME_TIP_COUNT", 0)) < 10 && pluginContext.getPluginInfo().LJIILIIL) {
            final Ref.ObjectRef objectRef = new Ref.ObjectRef();
            objectRef.element = "default";
            this.LJIIIIZZ = true;
            final String str2 = pluginContext.getPluginInfo().LIZIZ;
            this.LJI = new Runnable() { // from class: X.0oNc
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    ShowTipsHelper showTipsHelper = this.a;
                    if (showTipsHelper.LJII || !showTipsHelper.LIZIZ.invoke().booleanValue()) {
                        return;
                    }
                    Object value2 = this.a.LJFF.getValue();
                    Intrinsics.checkNotNullExpressionValue(value2, "getValue(...)");
                    this.a.getClass();
                    String str3 = new SimpleDateFormat("YYYY-MM-dd").format(new Date());
                    Intrinsics.checkNotNullExpressionValue(str3, "format(...)");
                    if (((SharedPreferences) value2).getInt(str3, 0) >= 2) {
                        return;
                    }
                    String str4 = objectRef.element;
                    Intrinsics.checkNotNullParameter(str4, "<set-?>");
                    C1460720o0R.LIZIZ = str4;
                    this.a.LIZJ.invoke();
                    ShowTipsHelper showTipsHelper2 = this.a;
                    String str5 = str2;
                    showTipsHelper2.LJII = true;
                    String str6 = new SimpleDateFormat("YYYY-MM-dd").format(new Date());
                    Intrinsics.checkNotNullExpressionValue(str6, "format(...)");
                    Object value3 = showTipsHelper2.LJFF.getValue();
                    Intrinsics.checkNotNullExpressionValue(value3, "getValue(...)");
                    int i2 = ((SharedPreferences) value3).getInt(str6, 0);
                    Object value4 = showTipsHelper2.LJFF.getValue();
                    Intrinsics.checkNotNullExpressionValue(value4, "getValue(...)");
                    SharedPreferences.Editor editorPutInt = ((SharedPreferences) value4).edit().putInt(str6, i2 + 1);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(str6);
                    sb.append(str5);
                    editorPutInt.putBoolean(StringBuilderCache.release(sb), true).apply();
                    SPHelper.getSp().edit().putInt("live.key.SHOW_START_GAME_TIP_COUNT", i + 1).apply();
                }
            };
            this.LJIIIZ = new Observer() { // from class: X.0oNd
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj) {
                    Object value2 = this.a.LJ.getValue();
                    Intrinsics.checkNotNullExpressionValue(value2, "getValue(...)");
                    if (((SharedPreferences) value2).contains(str2)) {
                        objectRef.element = "user_pay";
                        MainThreadPostUtils.LIZJ(this.a.LJI, PageSessionHandleDelay.DEFAULT);
                    } else {
                        Object value3 = this.a.LJ.getValue();
                        Intrinsics.checkNotNullExpressionValue(value3, "getValue(...)");
                        ((SharedPreferences) value3).edit().putBoolean(str2, true).apply();
                    }
                }
            };
            Object value2 = this.LIZLLL.getValue();
            Intrinsics.checkNotNullExpressionValue(value2, "getValue(...)");
            if (((SharedPreferences) value2).contains(str2)) {
                objectRef.element = "launch_again";
                j = PageSessionHandleDelay.DEFAULT;
            } else {
                ILiveLogFilter filter = C2359291HGy.LIZLLL().getFilter(C274780Aj3.class);
                if (filter != null && (map = filter.getMap()) != null && (str = map.get("enter_from_merge")) != null && StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) "search", false, 2, (Object) null)) {
                    objectRef.element = "enter_from_search";
                    j = 5000;
                } else {
                    objectRef.element = "exceed_avg_duration";
                    j = 85000;
                }
            }
            DataCenter dataCenter = pluginContext.getDataCenter();
            if (dataCenter != null) {
                dataCenter.observe("key_live_game_pay_success", this.LJIIIZ, false);
            }
            MainThreadPostUtils.LIZJ(this.LJI, j);
            Object value3 = this.LIZLLL.getValue();
            Intrinsics.checkNotNullExpressionValue(value3, "getValue(...)");
            ((SharedPreferences) value3).edit().putBoolean(str2, true).apply();
        }
    }

    public ShowTipsHelper(PluginContext pluginContext, Function0<Boolean> isPanelShow, Function0<Unit> showTipsHandler) {
        Intrinsics.checkNotNullParameter(isPanelShow, "isPanelShow");
        Intrinsics.checkNotNullParameter(showTipsHandler, "showTipsHandler");
        this.LIZ = pluginContext;
        this.LIZIZ = isPanelShow;
        this.LIZJ = showTipsHandler;
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS302S0000000_6.get$arr$(12));
        this.LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS302S0000000_6.get$arr$(11));
        this.LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS302S0000000_6.get$arr$(10));
    }
}
