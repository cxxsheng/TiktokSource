package X;

import android.appwidget.AppWidgetProviderInfo;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.user.engagement.common.service.SettingsServiceImpl;
import com.bytedance.user.engagement.common.settings.LocalSettings;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Hz3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C463060Hz3 {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZ(AppWidgetProviderInfo appWidgetProviderInfo) {
        Intrinsics.checkNotNullParameter(appWidgetProviderInfo, "appWidgetProviderInfo");
        int i = appWidgetProviderInfo.minWidth;
        int i2 = appWidgetProviderInfo.minHeight;
        LocalSettings localSettingsLIZ = SettingsServiceImpl.LIZ.LIZ();
        int iLLLIIIIL = localSettingsLIZ.LLLIIIIL();
        int iLLLLLZ = localSettingsLIZ.LLLLLZ();
        if (iLLLIIIIL > 0 && iLLLLLZ > 0) {
            int iCeil = (int) Math.ceil(i / iLLLIIIIL);
            int iCeil2 = (int) Math.ceil(i2 / iLLLLLZ);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("minWidth: ");
            sb.append(i);
            sb.append(" minHeight:");
            sb.append(i2);
            sb.append(" iconSizeW: ");
            sb.append(iLLLIIIIL);
            sb.append(" iconSizeH: ");
            sb.append(iLLLLLZ);
            sb.append(" xNum: ");
            sb.append(iCeil);
            sb.append(" yNum:");
            sb.append(iCeil2);
            C463080Hz5.LIZ("WidgetSpanUtils", StringBuilderCache.release(sb));
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(iCeil);
            sb2.append(" x ");
            sb2.append(iCeil2);
            return StringBuilderCache.release(sb2);
        }
        C463080Hz5.LIZ("WidgetSpanUtils", "not inject icon  size,use default widget dimension");
        return "";
    }
}
