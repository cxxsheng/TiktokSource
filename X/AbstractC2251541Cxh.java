package X;

import android.content.Context;
import android.content.SharedPreferences;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Cxh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public abstract class AbstractC2251541Cxh {
    public final SharedPreferences LIZ;
    public final String LIZIZ;

    public AbstractC2251541Cxh(String str, C2251561Cxj c2251561Cxj, Context context) {
        this.LIZIZ = str;
        c2251561Cxj.getClass();
        SharedPreferences sharedPreferences = KevaSpAopHook.getSharedPreferences(context, "uid", 0);
        Intrinsics.checkExpressionValueIsNotNull(sharedPreferences, "context.getSharedPrefere…ension) \"uid\" else \"\", 0)");
        this.LIZ = sharedPreferences;
    }
}
