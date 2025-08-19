package X;

import android.content.Context;
import android.net.Uri;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.config.OppoEchoSettingGuidePageUrl;
import com.bytedance.android.livesdk.schema.interfaces.IBaseLiveActionHandler;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* renamed from: X.0Phu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C656270Phu {
    @JvmStatic
    public static final void LIZ(Context context) {
        ReadOnlyProperty readOnlyProperty = C668970Q5s.LLJJJ;
        KProperty<?>[] kPropertyArr = C668970Q5s.LIZ;
        String string = Uri.parse(((OppoEchoSettingGuidePageUrl) readOnlyProperty.getValue(null, kPropertyArr[143])).getLynxScheme()).buildUpon().appendQueryParameter("url", ((OppoEchoSettingGuidePageUrl) readOnlyProperty.getValue(null, kPropertyArr[143])).getLynxUrl()).build().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        ((IBaseLiveActionHandler) ServiceManager.LJIIJ(IBaseLiveActionHandler.class)).handle(context, string);
        InterfaceC651360PZz interfaceC651360PZz = C651350PZy.LIZ;
        if (interfaceC651360PZz != null) {
            interfaceC651360PZz.LJIIIIZZ();
        }
    }
}
