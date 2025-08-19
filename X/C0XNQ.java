package X;

import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.Constants;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.0XNQ, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0XNQ {
    public static final /* synthetic */ int LIZ = 0;

    static {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Boolean bool = Boolean.TRUE;
        linkedHashMap.put("bottomMargin", bool);
        linkedHashMap.put("topMargin", bool);
        linkedHashMap.put("leftMargin", bool);
        linkedHashMap.put("rightMargin", bool);
    }

    public static String LIZIZ(View view) throws Resources.NotFoundException {
        String resourcePackageName;
        String str;
        int id = view.getId();
        Resources resources = view.getResources();
        if (resources == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append('#');
            sb.append(Integer.toHexString(id));
            return StringBuilderCache.release(sb);
        }
        if (((id >>> 24) & 255) == 127) {
            resourcePackageName = "";
            str = "";
        } else {
            resourcePackageName = resources.getResourcePackageName(id);
            Intrinsics.checkNotNullExpressionValue(resourcePackageName, "getResourcePackageName(...)");
            str = Constants.COLON_SEPARATOR;
        }
        String resourceTypeName = resources.getResourceTypeName(id);
        String resourceEntryName = resources.getResourceEntryName(id);
        StringBuilder sb2 = new StringBuilder(resourcePackageName.length() + 1 + str.length() + resourceTypeName.length() + 1 + resourceEntryName.length());
        sb2.append("@");
        sb2.append(resourcePackageName);
        sb2.append(str);
        sb2.append(resourceTypeName);
        sb2.append("/");
        sb2.append(resourceEntryName);
        String string = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public static void LIZ(StringBuilder sb, Object obj) throws IllegalAccessException, SecurityException, IllegalArgumentException {
        Field[] fields = obj.getClass().getFields();
        Intrinsics.checkNotNull(fields);
        for (Field field : fields) {
            if (!Modifier.isStatic(field.getModifiers())) {
                try {
                    field.setAccessible(true);
                    Object obj2 = field.get(obj);
                    if (obj2 != null) {
                        sb.append(field.getName());
                        sb.append(Constants.COLON_SEPARATOR);
                        sb.append(obj2);
                        sb.append(";");
                    }
                } catch (IllegalAccessException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bug.vie12", "gfiestr", "java/lang/IllegalAccessException", ProfileManager.VERSION);
                    sb.append("failed to get property of name: " + field.getName() + " , " + obj.getClass().getSimpleName());
                }
            }
        }
    }

    public static void LIZJ(View view, StringBuilder sb, int i) {
        String string;
        String str;
        String strReplace$default = StringsKt__StringsJVMKt.replace$default(new String(new char[i]), "\u0000", "  ", false, 4, (Object) null);
        String str2 = strReplace$default + '[' + view.getClass().getSimpleName() + ']';
        try {
            string = str2 + ' ' + LIZIZ(view) + '\n';
        } catch (Resources.NotFoundException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bug.vie12", "gvme", "android/content/res/Resources$NotFoundException", ProfileManager.VERSION);
            StringBuilder sb2 = new StringBuilder();
            sb2.append(str2);
            sb2.append(' ');
            int id = view.getId();
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append('#');
            sb3.append(Integer.toHexString(id));
            sb2.append(StringBuilderCache.release(sb3));
            sb2.append('\n');
            string = sb2.toString();
        }
        sb.append(string);
        try {
            StringBuilder sb4 = new StringBuilder();
            sb4.append("layout:");
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            Intrinsics.checkNotNullExpressionValue(layoutParams, "getLayoutParams(...)");
            LIZ(sb4, layoutParams);
            sb4.append("|||");
            sb4.append("view:");
            LIZ(sb4, view);
            str = strReplace$default + ' ' + ((Object) sb4) + " \n";
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.bug.vie12", "gvdetme", "java/lang/Throwable", ProfileManager.VERSION);
            str = strReplace$default + ' ' + th.getMessage() + " \n";
        }
        sb.append(str);
        if (view instanceof ViewGroup) {
            int i2 = i + 1;
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i3 = 0; i3 < childCount; i3++) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewGroup, i3);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, "getChildAt(...)");
                LIZJ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, sb, i2);
            }
        }
    }
}
