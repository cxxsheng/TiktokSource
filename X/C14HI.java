package X;

import android.content.Context;
import android.content.res.Configuration;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.dux.window.DuxWindowAdaptManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.search.abtest.pad.SearchPadMultiOptV3fixWidth;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.14HI, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C14HI {
    public static final /* synthetic */ int LIZ = 0;

    /* JADX WARN: Removed duplicated region for block: B:58:0x012a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static int LJ(androidx.fragment.app.FragmentActivity r11) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 307
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C14HI.LJ(androidx.fragment.app.FragmentActivity):int");
    }

    public static int LIZ(Context context, Configuration configuration) {
        Integer numValueOf;
        if (configuration != null) {
            numValueOf = Integer.valueOf((int) C938603ev.LIZ(configuration.screenWidthDp));
        } else {
            numValueOf = null;
        }
        return LIZIZ(context, numValueOf, null);
    }

    public static int LIZLLL(Context context, Configuration configuration) {
        if (configuration != null) {
            Integer numValueOf = Integer.valueOf((int) C938603ev.LIZ(configuration.screenHeightDp));
            if (numValueOf.intValue() > 0) {
                return numValueOf.intValue();
            }
        }
        if (context == null) {
            context = AppContextManager.INSTANCE.getApplicationContext();
        }
        return UIUtils.getScreenHeight(context);
    }

    @JvmStatic
    public static final int LIZIZ(Context context, Integer num, Function1<? super Context, Boolean> function1) {
        Context applicationContext;
        int screenWidth;
        Boolean boolInvoke;
        if (context == null) {
            applicationContext = AppContextManager.INSTANCE.getApplicationContext();
        } else {
            applicationContext = context;
        }
        Integer numValueOf = null;
        if (C899050Z8q.LIZ) {
            if (C860160Xhz.LIZ) {
                if (SearchPadMultiOptV3fixWidth.LIZ()) {
                    DuxWindowAdaptManager.INSTANCE.getClass();
                    screenWidth = DuxWindowAdaptManager.LJI(null).LIZJ;
                    if (num != null) {
                        screenWidth = num.intValue();
                    }
                } else if (num != null) {
                    screenWidth = num.intValue();
                } else {
                    screenWidth = UIUtils.getScreenWidth(context);
                }
                if (C490201on.LIZ) {
                    if (function1 != null) {
                        boolInvoke = function1.invoke(applicationContext);
                    } else {
                        boolInvoke = null;
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("[getListContainerWidth] SearchPadMultiOptV3.isOpen isDoubleColumn:");
                    if (function1 != null) {
                        numValueOf = Integer.valueOf(function1.hashCode());
                    }
                    sb.append(numValueOf);
                    sb.append(" screenWidth:");
                    sb.append(num);
                    sb.append(" invoke:");
                    sb.append(boolInvoke);
                    sb.append(" width:");
                    sb.append(DuxUnitExtensionKt.LIZ(Integer.valueOf(screenWidth)));
                    sb.append(' ');
                    new RuntimeException();
                    sb.append("");
                    C1181120gjT.LIZ("SearchScreenUtils", StringBuilderCache.release(sb));
                    if (Intrinsics.areEqual(boolInvoke, Boolean.TRUE)) {
                        return screenWidth;
                    }
                }
                int i = C896300YzB.LIZ;
                if (screenWidth >= i) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("[getListContainerWidth] CONTAINER_WIDTH:");
                    sb2.append(DuxUnitExtensionKt.LIZ(Integer.valueOf(i)));
                    C1181120gjT.LIZ("SearchScreenUtils", StringBuilderCache.release(sb2));
                    return i;
                }
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("[getListContainerWidth] width:");
                sb3.append(DuxUnitExtensionKt.LIZ(Integer.valueOf(screenWidth)));
                C1181120gjT.LIZ("SearchScreenUtils", StringBuilderCache.release(sb3));
                return screenWidth;
            }
            return C896300YzB.LIZ;
        }
        if (C860380XiL.LIZ()) {
            return C860380XiL.LIZJ();
        }
        if (num != null) {
            num.intValue();
            if (num.intValue() > 0) {
                num.intValue();
                return num.intValue();
            }
        }
        return UIUtils.getScreenWidth(applicationContext);
    }
}
