package com.bytedance.android.livesdk.interactivity.api.commentcontrol.utils;

import X.C1585930rGO;
import X.C1585940rGP;
import X.C261880A7z;
import X.C289910BHu;
import Y.AConsumerS119S0100000_32;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.livesdk.interactivity.api.commentcontrol.api.CommentControlRetrofitApi;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS358S0000000_6;
import kotlin.jvm.internal.AFLambdaS390S0000000_32;

/* loaded from: classes27.dex */
public final class CommentControlSwitchHelper {
    public static C1585940rGP LIZJ;
    public static C1585930rGO LIZLLL;
    public static Disposable LJFF;
    public static Disposable LJI;
    public static final PluginProperty<Long> LIZ = new PluginProperty<>("live_comment_control_base_reddot", 0L);
    public static final PluginProperty<Long> LIZIZ = new PluginProperty<>("live_comment_control_advanced_reddot", 0L);
    public static C261880A7z LJ = new C261880A7z();

    @JvmStatic
    public static final long LIZJ() {
        C261880A7z c261880A7z = LJ;
        if (c261880A7z == null) {
            c261880A7z = new C261880A7z();
        }
        return c261880A7z.c;
    }

    @JvmStatic
    public static final Long LIZLLL() {
        long jLIZJ = LIZJ();
        if (jLIZJ == 0) {
            return LIZ.LIZ();
        }
        if (jLIZJ == 1) {
            return LIZIZ.LIZ();
        }
        return null;
    }

    @JvmStatic
    public static final void LJ() {
        long jLIZJ = LIZJ();
        if (jLIZJ == 0) {
            PluginProperty<Long> pluginProperty = LIZ;
            pluginProperty.getClass();
            C289910BHu.LJ(pluginProperty, 1L);
        } else {
            if (jLIZJ != 1) {
                return;
            }
            PluginProperty<Long> pluginProperty2 = LIZIZ;
            pluginProperty2.getClass();
            C289910BHu.LJ(pluginProperty2, 1L);
        }
    }

    public static void LIZ(long j) {
        ALogger.w("CommentControlSwitchHelper", "fetchCommentControlMessage");
        LJI = ((CommentControlRetrofitApi) LiveClient.get().getService(CommentControlRetrofitApi.class)).getCommentControlMessageRequest(j, LIZJ()).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS119S0100000_32((Function1) AFLambdaS390S0000000_32.get$arr$(236), 261), new AConsumerS119S0100000_32((Function1) AFLambdaS358S0000000_6.get$arr$(226), 261));
    }

    public static void LIZIZ(long j) {
        LJFF = ((CommentControlRetrofitApi) LiveClient.get().getService(CommentControlRetrofitApi.class)).getCommentControlStatusRequest(j).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS119S0100000_32((Function1) AFLambdaS390S0000000_32.get$arr$(237), 261), new AConsumerS119S0100000_32((Function1) AFLambdaS390S0000000_32.get$arr$(238), 261));
    }
}
