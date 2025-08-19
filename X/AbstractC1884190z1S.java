package X;

import android.os.Looper;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.common.setting.config.GamePromoteIconLocation;
import com.bytedance.android.gamecp.host_api.model.GameImageBundler;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.common.references.CloseableReference;
import com.facebook.imagepipeline.image.CloseableImage;
import io.reactivex.Single;
import io.reactivex.SingleEmitter;
import io.reactivex.SingleOnSubscribe;
import io.reactivex.schedulers.Schedulers;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0z1S, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public abstract class AbstractC1884190z1S {
    public final C1884220z1V LIZ;

    public static String LIZ(GameImageBundler gameImageBundler) {
        Intrinsics.checkNotNullParameter(gameImageBundler, "<this>");
        Integer value = C407050Fqu.LIZ.getValue();
        if (value != null) {
            if (value.intValue() == 0) {
                return gameImageBundler.getOriginImageUrl();
            }
            if (value.intValue() == 1) {
                return gameImageBundler.getThumbImageUrl();
            }
            if (value.intValue() == 2) {
                return gameImageBundler.getThumbHeifImageUrl();
            }
        }
        return gameImageBundler.getOriginImageUrl();
    }

    public AbstractC1884190z1S(GamePromoteIconLocation config) {
        C1884220z1V c1884220z1VCreateFailure;
        Intrinsics.checkNotNullParameter(config, "config");
        try {
            Map<String, C1884220z1V> mapLIZLLL = C1884350z1i.LIZ.getValue().LIZLLL();
            if (mapLIZLLL != null) {
                c1884220z1VCreateFailure = mapLIZLLL.get(config.getLocation());
            } else {
                c1884220z1VCreateFailure = null;
            }
            Result.m1866constructorimpl(c1884220z1VCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.g.com.ut.abs38", "<i", "java/lang/Throwable", ProfileManager.VERSION);
            c1884220z1VCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(c1884220z1VCreateFailure);
        }
        this.LIZ = (C1884220z1V) (Result.m1872isFailureimpl(c1884220z1VCreateFailure) ? null : c1884220z1VCreateFailure);
    }

    public final void LIZJ(final GameImageBundler gameImageBundler, final Function3<? super Boolean, ? super JSONObject, ? super CloseableReference<CloseableImage>, Unit> function3) {
        Object objCreateFailure;
        try {
            objCreateFailure = Boolean.valueOf(C1884350z1i.LIZ.getValue().LIZ());
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.g.com.ut.abs38", "preinn", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Boolean bool = Boolean.FALSE;
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = bool;
        }
        if (!((Boolean) objCreateFailure).booleanValue()) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("error", "switch_close");
            function3.invoke(bool, jSONObject, null);
        } else if (Intrinsics.areEqual(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), Looper.myLooper())) {
            Single.create(new SingleOnSubscribe() { // from class: X.0z1T
                @Override // io.reactivex.SingleOnSubscribe
                public final void subscribe(SingleEmitter<Object> it) throws JSONException {
                    Intrinsics.checkNotNullParameter(it, "it");
                    this.LIZ.LIZIZ(gameImageBundler, function3);
                }
            }).subscribeOn(Schedulers.io()).subscribe();
        } else {
            LIZIZ(gameImageBundler, function3);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ(com.bytedance.android.gamecp.host_api.model.GameImageBundler r10, final kotlin.jvm.functions.Function3<? super java.lang.Boolean, ? super org.json.JSONObject, ? super com.facebook.common.references.CloseableReference<com.facebook.imagepipeline.image.CloseableImage>, kotlin.Unit> r11) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 305
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.AbstractC1884190z1S.LIZIZ(com.bytedance.android.gamecp.host_api.model.GameImageBundler, kotlin.jvm.functions.Function3):void");
    }
}
