package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.feed.utils.FeedCommonLogger;
import com.ss.android.ugc.aweme.lego.LegoExecutor;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0iIo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1241470iIo {
    public static final void LIZIZ(Object obj, CharSequence charSequence, boolean z) {
        LIZ(obj, 4, null, charSequence, z);
    }

    public static void LIZJ(Object obj, int i, CharSequence charSequence) {
        LIZ(obj, i, null, charSequence, false);
    }

    public static final void LIZ(Object obj, final int i, String str, CharSequence charSequence, boolean z) {
        String simpleName;
        Object objValueOf;
        boolean z2;
        String strRelease = "";
        if (obj == null) {
            simpleName = "";
            objValueOf = "";
        } else {
            simpleName = obj.getClass().getSimpleName();
            objValueOf = Integer.valueOf(obj.hashCode());
        }
        if (str != null && str.length() != 0) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (!z2) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append('@');
            sb.append(str);
            strRelease = StringBuilderCache.release(sb);
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(simpleName);
        sb2.append('@');
        sb2.append(objValueOf);
        sb2.append('}');
        sb2.append(strRelease);
        final String strRelease2 = StringBuilderCache.release(sb2);
        final String strValueOf = String.valueOf(charSequence);
        if (z) {
            return;
        }
        LegoExecutor.INSTANCE.workExecutor(true).submit(new Runnable() { // from class: X.0iIn
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                int i2 = i;
                if (i2 != 2) {
                    if (i2 != 3) {
                        if (i2 != 4) {
                            if (i2 != 5) {
                                if (i2 != 6) {
                                    FeedCommonLogger.LIZ.d(strRelease2, strValueOf);
                                    return;
                                } else {
                                    FeedCommonLogger.LIZ.e(strRelease2, strValueOf, null);
                                    return;
                                }
                            }
                            FeedCommonLogger.LIZ.w(strRelease2, strValueOf);
                            return;
                        }
                        FeedCommonLogger.LIZ.i(strRelease2, strValueOf);
                        return;
                    }
                    FeedCommonLogger.LIZ.d(strRelease2, strValueOf);
                    return;
                }
                ALog.v(strRelease2, strValueOf);
            }
        });
    }
}
