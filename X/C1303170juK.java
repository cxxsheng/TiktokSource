package X;

import android.content.Context;
import android.content.MutableContextWrapper;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.LayoutInflaterCompat;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.reflect.Constructor;
import java.util.HashMap;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0juK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1303170juK {
    public static View LIZ(int i, Context context) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(context, "context");
        C1303180juL c1303180juL = new C1303180juL(context);
        Object obj = null;
        try {
            LayoutInflaterCompat.setFactory2(c1303180juL, new LayoutInflater.Factory2() { // from class: X.0HtO
                public final String[] a = {"android.widget.", "android.view.", "android.webkit."};
                public final HashMap<String, Constructor<? extends View>> b = new HashMap<>();

                @Override // android.view.LayoutInflater.Factory
                public final View onCreateView(String name, Context context2, AttributeSet attrs) {
                    Intrinsics.checkNotNullParameter(name, "name");
                    Intrinsics.checkNotNullParameter(context2, "context");
                    Intrinsics.checkNotNullParameter(attrs, "attrs");
                    return null;
                }

                public final View LIZ(Context context2, AttributeSet attributeSet, String str, String str2) throws NoSuchMethodException, SecurityException {
                    String strRelease;
                    Constructor<? extends View> constructor = this.b.get(str);
                    if (constructor == null) {
                        if (str2 == null) {
                            strRelease = str;
                        } else {
                            try {
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append(str2);
                                sb.append(str);
                                strRelease = StringBuilderCache.release(sb);
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.b.a.sh.sto.hom.pre1.sto60", "cvbpre12", "java/lang/Exception", ProfileManager.VERSION);
                                return null;
                            }
                        }
                        constructor = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(strRelease, false, context2.getClassLoader()).asSubclass(View.class).getConstructor(Context.class, AttributeSet.class);
                        this.b.put(str, constructor);
                    }
                    Intrinsics.checkNotNull(constructor);
                    constructor.setAccessible(true);
                    MutableContextWrapper mutableContextWrapper = new MutableContextWrapper(context2);
                    mutableContextWrapper.setTheme(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getApplicationInfo(context2.getPackageManager(), mutableContextWrapper.getPackageName(), 0).theme);
                    return constructor.newInstance(mutableContextWrapper, attributeSet);
                }

                @Override // android.view.LayoutInflater.Factory2
                public final View onCreateView(View view, String name, Context context2, AttributeSet attrs) throws NoSuchMethodException, SecurityException {
                    String attributeValue;
                    Intrinsics.checkNotNullParameter(name, "name");
                    Intrinsics.checkNotNullParameter(context2, "context");
                    Intrinsics.checkNotNullParameter(attrs, "attrs");
                    if (Intrinsics.areEqual(name, "view")) {
                        attributeValue = attrs.getAttributeValue(null, "class");
                        Intrinsics.checkNotNullExpressionValue(attributeValue, "getAttributeValue(...)");
                    } else {
                        attributeValue = name;
                    }
                    if (-1 == StringsKt__StringsKt.indexOf$default((CharSequence) name, '.', 0, false, 6, (Object) null)) {
                        int length = this.a.length;
                        for (int i2 = 0; i2 < length; i2++) {
                            View viewLIZ = LIZ(context2, attrs, attributeValue, this.a[i2]);
                            if (viewLIZ != null) {
                                return viewLIZ;
                            }
                        }
                        return null;
                    }
                    return LIZ(context2, attrs, name, null);
                }
            });
            objCreateFailure = c1303180juL.inflate(i, (ViewGroup) null, false);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.sh.sto.hom.pre1.sto43", "inf", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (!Result.m1872isFailureimpl(objCreateFailure)) {
            obj = objCreateFailure;
        }
        return (View) obj;
    }
}
