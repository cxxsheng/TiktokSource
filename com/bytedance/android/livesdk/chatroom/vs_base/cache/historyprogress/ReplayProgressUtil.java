package com.bytedance.android.livesdk.chatroom.vs_base.cache.historyprogress;

import X.AnonymousClass0701;
import X.C1728906j6;
import X.C442650HHg;
import X.C941030aUE;
import Y.AConsumerS91S0100000_3;
import android.content.SharedPreferences;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import io.reactivex.Observable;
import java.util.HashMap;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS355S0000000_3;
import org.json.JSONException;

/* loaded from: classes34.dex */
public final class ReplayProgressUtil {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final C1728906j6 LIZ(long j) {
        try {
            C1728906j6 c1728906j6 = (C1728906j6) new Gson().fromJson(KevaSpAopHook.getSharedPreferences(C442650HHg.LIZ(), "live_vs_sp_play_progress_cache", 0).getString(String.valueOf(j), ""), C1728906j6.class);
            if (c1728906j6 == null) {
                return new C1728906j6(0L, 0L);
            }
            return c1728906j6;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.ch.vs_.ca.his.rep30", "glocpro2wts", "java/lang/Exception", ProfileManager.VERSION);
            return new C1728906j6(0L, 0L);
        }
    }

    @JvmStatic
    public static final void LIZJ(long j, long j2) {
        SharedPreferences.Editor editorEdit = KevaSpAopHook.getSharedPreferences(C442650HHg.LIZ(), "live_vs_sp_play_progress_cache", 0).edit();
        try {
            editorEdit.putString(String.valueOf(j), GsonProtectorUtils.toJson(new Gson(), new C1728906j6(j2, System.currentTimeMillis())));
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.ch.vs_.ca.his.rep30", "sapro2tloc", "org/json/JSONException", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("save local progress failed ");
            sb.append(e);
            ALogger.e("VSVideoProgressUtil", StringBuilderCache.release(sb));
        }
        editorEdit.apply();
    }

    public static void LIZIZ(long j, long j2, Integer num, Integer num2) {
        HashMap<String, String> map = new HashMap<>();
        if (num != null) {
            map.put("pno", String.valueOf(num.intValue()));
        }
        if (num2 != null) {
            map.put("vcode", String.valueOf(num2.intValue()));
        }
        Observable<C941030aUE<Object>> observableLeave = ((ProgressApi) AnonymousClass0701.LJIILIIL().getService(ProgressApi.class)).leave(Long.valueOf(j), Long.valueOf(j2 / 1000), map);
        if (observableLeave != null) {
            observableLeave.subscribe(new AConsumerS91S0100000_3((Function1) AFLambdaS355S0000000_3.get$arr$(433), 655), new AConsumerS91S0100000_3((Function1) AFLambdaS355S0000000_3.get$arr$(434), 655));
        }
    }
}
