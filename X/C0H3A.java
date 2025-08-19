package X;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import java.util.regex.Matcher;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0H3A, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0H3A {
    public static final C0H3A LIZ = new C0H3A();

    public static int LIZIZ(Cursor cursor) {
        if (HeliosOptimize.shouldSkip(104503, cursor)) {
            return cursor.getColumnIndex("value");
        }
        Object[] objArr = {"value"};
        if (HeliosOptimize.shouldSkip(104503, cursor, objArr)) {
            return cursor.getColumnIndex("value");
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;)I");
        extraInfo.setHashTokenValue(1918780799);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(104503, "android/database/Cursor", "getColumnIndex", cursor, objArr, "int", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(104503, "android/database/Cursor", "getColumnIndex", cursor, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return ((Integer) resultPreInvoke.getReturnValue()).intValue();
        }
        int columnIndex = cursor.getColumnIndex("value");
        heliosApiHook.postInvoke(104503, "android/database/Cursor", "getColumnIndex", cursor, objArr, Integer.valueOf(columnIndex), extraInfo, true);
        return columnIndex;
    }

    public static boolean LIZJ() throws NumberFormatException {
        int i;
        try {
            Matcher matcher = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("V(\\d+)\\.\\d+").matcher(C440360H8l.LIZ());
            if (matcher.find()) {
                String strGroup = matcher.group(1);
                Intrinsics.checkNotNull(strGroup);
                i = Integer.parseInt(strGroup);
            } else {
                i = 0;
            }
            ALog.i("ColorOsAdapter", "ColorsOS version is " + i);
            if (i <= 8) {
                return false;
            }
            return true;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.ug.leg.sho2.rom1.col23", "isovecol15", "java/lang/Exception", ProfileManager.VERSION);
            ALog.e("ColorOsAdapter", e);
            return false;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v1, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r8v3 */
    public static int LIZ(Context context) {
        Object obj;
        Intrinsics.checkNotNullParameter(context, "context");
        Object obj2 = 2;
        if (Build.VERSION.SDK_INT < 26) {
            return 2;
        }
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        try {
            T tCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query(context.getContentResolver(), Uri.parse("content://settings/secure/launcher_shortcut_permission_settings"), null, null, null, null);
            if (tCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query == 0) {
                tCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query = 0;
            } else {
                while (tCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.moveToNext()) {
                    String string = tCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getString(LIZIZ(tCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query));
                    if (!TextUtils.isEmpty(string)) {
                        Intrinsics.checkNotNull(string);
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(context.getApplicationContext().getPackageName());
                        sb.append(',');
                        if (StringsKt__StringsKt.contains$default((CharSequence) string, (CharSequence) StringBuilderCache.release(sb), false, 2, (Object) null)) {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append(context.getApplicationContext().getPackageName());
                            sb2.append(", 1");
                            return StringsKt__StringsKt.contains$default((CharSequence) string, (CharSequence) StringBuilderCache.release(sb2), false, 2, (Object) null) ? 1 : 0;
                        }
                    }
                }
            }
            objectRef.element = tCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query;
            kotlin.Result.m1866constructorimpl(obj2);
            obj = obj2;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.ug.leg.sho2.rom1.col23", "chbelcolos7", "java/lang/Throwable", ProfileManager.VERSION);
            Object objCreateFailure = ResultKt.createFailure(th);
            kotlin.Result.m1866constructorimpl(objCreateFailure);
            obj = objCreateFailure;
        }
        if (kotlin.Result.m1869exceptionOrNullimpl(obj) == null) {
            obj2 = obj;
        }
        Integer num = (Number) obj2;
        num.intValue();
        Cursor cursor = (Cursor) objectRef.element;
        if (cursor != null) {
            cursor.close();
        }
        return num.intValue();
    }
}
