package X;

import android.app.Activity;
import android.content.ContentResolver;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.commercialize.feed.exp.AdScreenBrightnessOpt;
import defpackage.a2;
import java.lang.ref.WeakReference;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;

/* renamed from: X.0b5c, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C964210b5c {
    public static C964240b5f LIZIZ;
    public static WeakReference<Activity> LIZJ;
    public static boolean LIZLLL;
    public static boolean LJ;
    public static List<String> LJI;
    public static final C964210b5c LIZ = new C964210b5c();
    public static float LJFF = -1.0f;
    public static final RunnableC964200b5b LJII = RunnableC964200b5b.a;
    public static final RunnableC964190b5a LJIIIIZZ = RunnableC964190b5a.a;

    public static boolean LIZ(String str) {
        if (AdScreenBrightnessOpt.LIZ().getScale() == 1.0f) {
            return false;
        }
        if (LJI == null) {
            LJI = AdScreenBrightnessOpt.LIZ().getScenes();
        }
        List<String> list = LJI;
        if (list == null || !list.contains(str)) {
            return false;
        }
        return true;
    }

    public final synchronized void LIZIZ(Activity activity) {
        Object objCreateFailure;
        if (LJ) {
            return;
        }
        ThreadUtils.LIZ(LJIIIIZZ);
        ThreadUtils.LIZ(LJII);
        a2.LJII(activity, Float.valueOf(-1.0f));
        C964240b5f c964240b5f = LIZIZ;
        if (!activity.isFinishing() && !activity.isDestroyed() && c964240b5f != null) {
            try {
                ContentResolver contentResolver = activity.getContentResolver();
                if (contentResolver != null) {
                    a2.LIZ(contentResolver, c964240b5f);
                }
                objCreateFailure = Boolean.TRUE;
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            Boolean bool = Boolean.FALSE;
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                objCreateFailure = bool;
            }
            ((Boolean) objCreateFailure).booleanValue();
            LJ = true;
            return;
        }
        LJ = true;
        return;
    }
}
