package X;

import android.util.Log;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.scene.Scene;
import io.reactivex.disposables.CompositeDisposable;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ohQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public abstract class AbstractC1487370ohQ {
    public final C1791560wc3 LIZ;
    public final Set<Integer> LIZIZ;

    public abstract boolean LIZIZ();

    /* JADX WARN: Type inference failed for: r0v1, types: [X.0wc3] */
    public AbstractC1487370ohQ() {
        new CompositeDisposable();
        this.LIZ = new ThreadLocal<DateFormat>() { // from class: X.0wc3
            @Override // java.lang.ThreadLocal
            public final DateFormat initialValue() {
                return new SimpleDateFormat("yyyy-MM-dd HH:mm:ss:SSS", Locale.CHINA);
            }
        };
        this.LIZIZ = SetsKt__SetsKt.setOf((Object[]) new Integer[]{1, 2, 3, 4});
    }

    public final void LIZ(Map<String, String> map) {
        String str;
        InterfaceC1702306eo<Boolean> interfaceC1702306eoIsAnchor;
        if (!LIZIZ()) {
            return;
        }
        map.put(Scene.SCENE_SERVICE, String.valueOf(C267220ASn.LIZ()));
        map.put("play_mode", "[normal]");
        map.put("stack_track", Log.getStackTraceString(new Throwable()));
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
        if (roomContextLIZLLL != null && (interfaceC1702306eoIsAnchor = roomContextLIZLLL.isAnchor()) != null && interfaceC1702306eoIsAnchor.getValue().booleanValue()) {
            str = "anchor";
        } else if (C0C7H.LJIIJ().LJIIL()) {
            str = "guest";
        } else {
            str = "user";
        }
        map.put("role", str);
        map.put("is_self_singer", "false");
    }

    public final void LIZJ(String sense, Map<String, String> params, InterfaceC1448940nhR callback, C1451820nm5 config) {
        String str;
        Intrinsics.checkNotNullParameter(sense, "sense");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(config, "config");
        if (!LIZIZ()) {
            return;
        }
        LIZ(params);
        DateFormat dateFormat = get();
        if (dateFormat != null) {
            str = dateFormat.format(new Date());
        } else {
            str = null;
        }
        new C1487380ohR(sense, String.valueOf(str), params);
        C1487450ohY.LIZ.LIZIZ("revenue_pk", sense, params, callback, config);
    }

    public final void LIZLLL(String sense, Map<String, String> params, InterfaceC1448940nhR callback, C1451820nm5 config) {
        String str;
        Intrinsics.checkNotNullParameter(sense, "sense");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(config, "config");
        if (!LIZIZ()) {
            return;
        }
        LIZ(params);
        DateFormat dateFormat = get();
        if (dateFormat != null) {
            str = dateFormat.format(new Date());
        } else {
            str = null;
        }
        new C1487380ohR(sense, String.valueOf(str), params);
        C1487450ohY.LIZ.LJFF("revenue_pk", sense, params, callback, config);
    }

    public final void LJ(String sense, Map<String, String> params, InterfaceC1448940nhR callback, C1451820nm5 config) {
        String str;
        Intrinsics.checkNotNullParameter(sense, "sense");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(config, "config");
        if (!LIZIZ()) {
            return;
        }
        LIZ(params);
        DateFormat dateFormat = get();
        if (dateFormat != null) {
            str = dateFormat.format(new Date());
        } else {
            str = null;
        }
        new C1487380ohR(sense, String.valueOf(str), params);
        C1487450ohY.LIZ.LIZLLL("revenue_pk", sense, params, callback, config);
    }
}
