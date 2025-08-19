package com.bytedance.android.livesdk.dislike;

import X.AbstractC1816306xC;
import X.C07FN;
import X.C1260804pn;
import X.C1621630sBy;
import X.C18452074l;
import X.C2359291HGy;
import X.C274780Aj3;
import X.C275930Aku;
import X.C289910BHu;
import X.C921690Zz2;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.uikit.base.LiveFlavorUtils;
import com.bytedance.android.livesdk.chatroom.room.core.config.LiveStartRoomOptUtils;
import com.bytedance.android.livesdk.dislike.LongPressGuideHelper;
import com.bytedance.android.livesdk.log.filter.ILiveLogFilter;
import com.bytedance.android.livesdk.log.model.LiveAdLog;
import com.bytedance.android.livesdk.model.DislikeConfigUtils;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdk.utils.guide.LongPressGuideScene;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.HashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS229S0300000_6;
import kotlin.jvm.internal.ALambdaS885S0100000_1;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes52.dex */
public final class LongPressGuideHelper {
    public static LongPressGuideScene LIZ;
    public static Function1<? super String, Unit> LIZIZ;
    public static int LIZJ;

    @JvmStatic
    public static final void LIZ() {
        String strLIZJ;
        String str;
        String str2;
        String str3;
        AbstractC1816306xC abstractC1816306xC;
        Map<String, String> map;
        ILiveLogFilter filter = C2359291HGy.LIZLLL().getFilter(C274780Aj3.class);
        String str4 = "";
        if (!filter.getMap().containsKey("enter_from_merge")) {
            strLIZJ = "";
        } else {
            strLIZJ = filter.getMap().get("enter_from_merge");
        }
        if (!filter.getMap().containsKey("enter_method")) {
            str = "";
        } else {
            str = filter.getMap().get("enter_method");
        }
        if (!filter.getMap().containsKey("action_type")) {
            str2 = "";
        } else {
            str2 = filter.getMap().get("action_type");
        }
        if (!filter.getMap().containsKey("video_id")) {
            str3 = "";
        } else {
            str3 = filter.getMap().get("video_id");
        }
        if (LiveFlavorUtils.isDouyin) {
            strLIZJ = C18452074l.LIZJ();
        }
        HashMap map2 = new HashMap();
        map2.put("enter_from_merge", strLIZJ);
        map2.put("enter_method", str);
        map2.put("action_type", str2);
        map2.put("event_page", "live_detail");
        map2.put("video_id", str3);
        ILiveLogFilter filter2 = C2359291HGy.LIZLLL().getFilter(Room.class);
        if ((filter2 instanceof C921690Zz2) && (map = (abstractC1816306xC = (AbstractC1816306xC) filter2).LIZ) != null && map.containsKey("anchor_id")) {
            String str5 = abstractC1816306xC.LIZ.get("anchor_id");
            if (str5 != null) {
                str4 = str5;
            }
            map2.put("to_user_id", str4);
        }
        C2359291HGy.LIZLLL().sendLog("livesdk_feedback_entrance_long_press_notice", map2, C274780Aj3.class, Room.class, LiveAdLog.inst());
    }

    @JvmStatic
    public static final void LIZIZ(ViewGroup viewGroup, final Function1<? super View, Unit> function1) {
        if (viewGroup != null) {
            PluginProperty<Boolean> pluginProperty = LivePluginProperties.LIVE_ALREADY_SHOW_LONG_PRESS_GUIDE;
            Boolean boolLIZ = pluginProperty.LIZ();
            Boolean bool = Boolean.TRUE;
            if (!Intrinsics.areEqual(boolLIZ, bool) && DislikeConfigUtils.shouldShowGuide()) {
                if (System.currentTimeMillis() - LiveStartRoomOptUtils.getStartRoomTime() <= PageSessionHandleDelay.DEFAULT) {
                    LIZJ++;
                } else {
                    LIZJ = 0;
                }
                C07FN config = DislikeConfigUtils.getConfig();
                if (config != null && LIZJ == config.LJFF()) {
                    if (C275930Aku.LIZ.getValue().booleanValue()) {
                        if (LIZJ(LongPressGuideScene.RECOMMEND_LIVE, viewGroup, C1621630sBy.LJJIII(R.string.__res_0x7f11a56b), new ALambdaS885S0100000_1(function1, (Function1<? super Boolean, Unit>) 18), DislikeConfigUtils.getConfig().LIZ())) {
                            LIZ();
                            C289910BHu.LJ(pluginProperty, bool);
                            return;
                        }
                        return;
                    }
                    Context context = viewGroup.getContext();
                    if (context == null) {
                        return;
                    }
                    final C1260804pn c1260804pn = new C1260804pn(context);
                    viewGroup.addView(c1260804pn, new ViewGroup.LayoutParams(-1, -1));
                    c1260804pn.setClickCallback(new ALambdaS885S0100000_1(function1, (Function1<? super Boolean, Unit>) 19));
                    c1260804pn.setDesc(R.string.__res_0x7f11a56b);
                    TimonTransmit.android_view_View_postDelayed(c1260804pn, new Runnable() { // from class: X.0Alz
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            Function1<View, Unit> function12 = function1;
                            if (function12 != null) {
                                function12.invoke(c1260804pn);
                            }
                        }
                    }, DislikeConfigUtils.getConfig().LIZ());
                    LIZ();
                    C289910BHu.LJ(pluginProperty, bool);
                }
            }
        }
    }

    @JvmStatic
    public static final boolean LIZJ(LongPressGuideScene scene, ViewGroup viewGroup, CharSequence charSequence, Function1<? super View, Unit> function1, long j) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        if (viewGroup == null) {
            return false;
        }
        LongPressGuideScene longPressGuideScene = LIZ;
        if (longPressGuideScene != null) {
            if (scene.getPriority() <= longPressGuideScene.getPriority()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("failed to show. scene=");
                sb.append(scene);
                sb.append(" curScene=");
                sb.append(longPressGuideScene);
                ALogger.i("LongPressGuideHelper", StringBuilderCache.release(sb));
                return false;
            }
            Function1<? super String, Unit> function12 = LIZIZ;
            if (function12 != null) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("interrupt by ");
                sb2.append(scene);
                function12.invoke(StringBuilderCache.release(sb2));
            }
        }
        LIZ = scene;
        Context context = viewGroup.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        C1260804pn c1260804pn = new C1260804pn(context);
        viewGroup.addView(c1260804pn, new ViewGroup.LayoutParams(-1, -1));
        c1260804pn.setDesc(charSequence);
        final ALambdaS229S0300000_6 aLambdaS229S0300000_6 = new ALambdaS229S0300000_6(c1260804pn, viewGroup, scene, 14);
        LIZIZ = aLambdaS229S0300000_6;
        c1260804pn.setClickCallback(new ALambdaS229S0300000_6((Function1) aLambdaS229S0300000_6, (Function1<? super String, Unit>) function1, (Function1<? super View, Unit>) c1260804pn, (C1260804pn) 13));
        TimonTransmit.android_view_View_postDelayed(c1260804pn, new Runnable() { // from class: X.0Aly
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                if (Intrinsics.areEqual(LongPressGuideHelper.LIZIZ, aLambdaS229S0300000_6)) {
                    aLambdaS229S0300000_6.invoke("autoDismiss");
                }
            }
        }, j);
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("show. scene=");
        sb3.append(scene);
        sb3.append(" dismissDelay=");
        sb3.append(j);
        ALogger.i("LongPressGuideHelper", StringBuilderCache.release(sb3));
        return true;
    }
}
