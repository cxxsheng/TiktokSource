package X;

import android.content.SharedPreferences;
import com.bytedance.android.gamecp.common.utils.Sp;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.gamecp.cloudgame_impl.api.LoadingPageResponse;
import com.bytedance.gamecp.cloudgame_impl.helper.CloudGamePlayType;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import io.reactivex.disposables.CompositeDisposable;
import java.util.HashSet;
import java.util.Set;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.123W, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C123W extends AbstractC197420125v {
    public final CompositeDisposable c;

    @Override // X.AbstractC197420125v
    public final void LJFF() {
        this.c.dispose();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C123W(AnonymousClass1258 middleWire) {
        super(middleWire);
        Intrinsics.checkNotNullParameter(middleWire, "middleWire");
        this.c = new CompositeDisposable();
    }

    public final LoadingPageResponse LJIIJ(String str, String str2) {
        Object objNewInstance;
        Object objCreateFailure;
        CloudGamePlayType.Companion.getClass();
        CloudGamePlayType cloudGamePlayTypeLIZ = C192198100z.LIZ(str2);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("key_cloud_game_loading_config_");
        sb.append(str);
        sb.append('_');
        sb.append(cloudGamePlayTypeLIZ.getType());
        String strRelease = StringBuilderCache.release(sb);
        SharedPreferences sharedPreferencesLIZIZ = Sp.LIZIZ();
        Object obj = null;
        if (String.class == String.class) {
            objNewInstance = C1791230wbW.LIZLLL(sharedPreferencesLIZIZ, strRelease);
        } else if (String.class == Boolean.class) {
            Object objValueOf = Boolean.valueOf(C1791230wbW.LJFF(sharedPreferencesLIZIZ, strRelease, false));
            if (!(objValueOf instanceof String)) {
                objValueOf = null;
            }
            objNewInstance = (String) objValueOf;
        } else if (String.class == Float.class) {
            Object objValueOf2 = Float.valueOf(C1791230wbW.LIZ(sharedPreferencesLIZIZ, strRelease));
            if (!(objValueOf2 instanceof String)) {
                objValueOf2 = null;
            }
            objNewInstance = (String) objValueOf2;
        } else if (String.class == Long.class) {
            Object objValueOf3 = Long.valueOf(C1791230wbW.LIZJ(sharedPreferencesLIZIZ, strRelease));
            if (!(objValueOf3 instanceof String)) {
                objValueOf3 = null;
            }
            objNewInstance = (String) objValueOf3;
        } else if (String.class == Integer.class) {
            Object objValueOf4 = Integer.valueOf(C1791230wbW.LIZIZ(sharedPreferencesLIZIZ, strRelease));
            if (!(objValueOf4 instanceof String)) {
                objValueOf4 = null;
            }
            objNewInstance = (String) objValueOf4;
        } else if (Set.class.isAssignableFrom(String.class)) {
            Object objLJ = C1791230wbW.LJ(sharedPreferencesLIZIZ, strRelease, new HashSet());
            if (!(objLJ instanceof String)) {
                objLJ = null;
            }
            objNewInstance = (String) objLJ;
        } else {
            C1EWE.LIZIZ(6, "Sp", "return type no support " + Reflection.getOrCreateKotlinClass(String.class));
            objNewInstance = String.class.newInstance();
        }
        String str3 = (String) objNewInstance;
        if (str3 == null || str3.length() == 0) {
            return null;
        }
        try {
            objCreateFailure = (LoadingPageResponse) C637502Ty.LJII(LoadingPageResponse.class, str3);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.g.cl.h.clo73", "gloares1fca", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (!Result.m1872isFailureimpl(objCreateFailure)) {
            obj = objCreateFailure;
        }
        return (LoadingPageResponse) obj;
    }
}
