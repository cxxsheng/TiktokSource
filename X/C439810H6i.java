package X;

import android.app.AppOpsManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.net.Uri;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.ies.ugc.classroom_host_impl.utils.shortcut_permmission.ShortcutPermissionStatus;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.alog.middleware.ALogService;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0H6i, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C439810H6i {
    public static final C439810H6i LIZ = new C439810H6i();

    public static InterfaceC439830H6k LIZ() {
        C0H6Y.LIZ.getClass();
        if (Intrinsics.areEqual(C0H6Y.LIZIZ().LIZ, "emui")) {
            return new InterfaceC439830H6k() { // from class: X.0H6f
                @Override // X.InterfaceC439830H6k
                public final Intent LIZ(Context context) {
                    Intrinsics.checkNotNullParameter(context, "context");
                    return C439820H6j.LIZ.LIZ(context);
                }

                @Override // X.InterfaceC439830H6k
                public final ShortcutPermissionStatus LIZIZ(Context context) {
                    Object objCreateFailure;
                    Intrinsics.checkNotNullParameter(context, "context");
                    try {
                        if (Intrinsics.areEqual(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.huawei.hsm.permission.PermissionManager").getMethod("canSendBroadcast", Context.class, Intent.class), null, new Object[]{context, new Intent("com.android.launcher.action.INSTALL_SHORTCUT")}), Boolean.TRUE)) {
                            objCreateFailure = ShortcutPermissionStatus.GRANTED;
                        } else {
                            objCreateFailure = ShortcutPermissionStatus.DENIED;
                        }
                        Result.m1866constructorimpl(objCreateFailure);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.ie.u.cla3.ut.sho7.emu", "chpe", "java/lang/Throwable", ProfileManager.VERSION);
                        objCreateFailure = ResultKt.createFailure(th);
                        Result.m1866constructorimpl(objCreateFailure);
                    }
                    Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
                    if (thM1869exceptionOrNullimpl != null) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("EmUIPerChecker checkPermission error, ");
                        sb.append(thM1869exceptionOrNullimpl.getMessage());
                        ALogService.dSafely("ShortcutPermissionChecker", StringBuilderCache.release(sb));
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("EmUIPerChecker checkPermission error, ");
                        sb2.append(thM1869exceptionOrNullimpl.getMessage());
                        C2125608Eh.LIZ("emui", StringBuilderCache.release(sb2));
                        objCreateFailure = ShortcutPermissionStatus.UNKNOWN;
                    }
                    return (ShortcutPermissionStatus) objCreateFailure;
                }
            };
        }
        if (Intrinsics.areEqual(C0H6Y.LIZIZ().LIZ, "harmony_os")) {
            return new InterfaceC439830H6k() { // from class: X.0H6g
                @Override // X.InterfaceC439830H6k
                public final Intent LIZ(Context context) {
                    Intrinsics.checkNotNullParameter(context, "context");
                    return C439820H6j.LIZ.LIZ(context);
                }

                @Override // X.InterfaceC439830H6k
                public final ShortcutPermissionStatus LIZIZ(Context context) {
                    Object objCreateFailure;
                    Intrinsics.checkNotNullParameter(context, "context");
                    try {
                        if (Intrinsics.areEqual(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.huawei.hsm.permission.PermissionManager").getMethod("canSendBroadcast", Context.class, Intent.class), null, new Object[]{context, new Intent("com.android.launcher.action.INSTALL_SHORTCUT")}), Boolean.TRUE)) {
                            objCreateFailure = ShortcutPermissionStatus.GRANTED;
                        } else {
                            objCreateFailure = ShortcutPermissionStatus.DENIED;
                        }
                        Result.m1866constructorimpl(objCreateFailure);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.ie.u.cla3.ut.sho7.har9", "chpe", "java/lang/Throwable", ProfileManager.VERSION);
                        objCreateFailure = ResultKt.createFailure(th);
                        Result.m1866constructorimpl(objCreateFailure);
                    }
                    Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
                    if (thM1869exceptionOrNullimpl != null) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("HarmonyOsPerChecker checkPermission error, ");
                        sb.append(thM1869exceptionOrNullimpl.getMessage());
                        ALogService.dSafely("ShortcutPermissionChecker", StringBuilderCache.release(sb));
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("HarmonyOsPerChecker checkPermission error, ");
                        sb2.append(thM1869exceptionOrNullimpl.getMessage());
                        C2125608Eh.LIZ("harmony_os", StringBuilderCache.release(sb2));
                        objCreateFailure = ShortcutPermissionStatus.UNKNOWN;
                    }
                    return (ShortcutPermissionStatus) objCreateFailure;
                }
            };
        }
        if (Intrinsics.areEqual(C0H6Y.LIZIZ().LIZ, "magic_ui")) {
            return new InterfaceC439830H6k() { // from class: X.0H6h
                @Override // X.InterfaceC439830H6k
                public final Intent LIZ(Context context) {
                    Intrinsics.checkNotNullParameter(context, "context");
                    return C439820H6j.LIZ.LIZ(context);
                }

                @Override // X.InterfaceC439830H6k
                public final ShortcutPermissionStatus LIZIZ(Context context) {
                    Object objCreateFailure;
                    Intrinsics.checkNotNullParameter(context, "context");
                    try {
                        if (Intrinsics.areEqual(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.huawei.hsm.permission.PermissionManager").getMethod("canSendBroadcast", Context.class, Intent.class), null, new Object[]{context, new Intent("com.android.launcher.action.INSTALL_SHORTCUT")}), Boolean.TRUE)) {
                            objCreateFailure = ShortcutPermissionStatus.GRANTED;
                        } else {
                            objCreateFailure = ShortcutPermissionStatus.DENIED;
                        }
                        Result.m1866constructorimpl(objCreateFailure);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.ie.u.cla3.ut.sho7.mag2", "chpe", "java/lang/Throwable", ProfileManager.VERSION);
                        objCreateFailure = ResultKt.createFailure(th);
                        Result.m1866constructorimpl(objCreateFailure);
                    }
                    Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
                    if (thM1869exceptionOrNullimpl != null) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("MagicUIPerChecker checkPermission error, ");
                        sb.append(thM1869exceptionOrNullimpl.getMessage());
                        ALogService.dSafely("ShortcutPermissionChecker", StringBuilderCache.release(sb));
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("MagicUIPerChecker checkPermission error, ");
                        sb2.append(thM1869exceptionOrNullimpl.getMessage());
                        C2125608Eh.LIZ("magic_ui", StringBuilderCache.release(sb2));
                        objCreateFailure = ShortcutPermissionStatus.UNKNOWN;
                    }
                    return (ShortcutPermissionStatus) objCreateFailure;
                }
            };
        }
        if (Intrinsics.areEqual(C0H6Y.LIZIZ().LIZ, "magic_od")) {
            return new InterfaceC439830H6k() { // from class: X.0H6e
                @Override // X.InterfaceC439830H6k
                public final Intent LIZ(Context context) {
                    Intrinsics.checkNotNullParameter(context, "context");
                    return C439820H6j.LIZ.LIZ(context);
                }

                @Override // X.InterfaceC439830H6k
                public final ShortcutPermissionStatus LIZIZ(Context context) {
                    Object objCreateFailure;
                    Intrinsics.checkNotNullParameter(context, "context");
                    try {
                        Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.hihonor.hsm.permission.PinShortcutPermission");
                        if (Intrinsics.areEqual(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getMethod("allowOp", new Class[0]), clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getConstructor(new Class[0]).newInstance(new Object[0]), new Object[0]), Boolean.TRUE)) {
                            objCreateFailure = ShortcutPermissionStatus.GRANTED;
                        } else {
                            objCreateFailure = ShortcutPermissionStatus.DENIED;
                        }
                        Result.m1866constructorimpl(objCreateFailure);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.ie.u.cla3.ut.sho7.mag1", "chpe", "java/lang/Throwable", ProfileManager.VERSION);
                        objCreateFailure = ResultKt.createFailure(th);
                        Result.m1866constructorimpl(objCreateFailure);
                    }
                    Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
                    if (thM1869exceptionOrNullimpl != null) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("MagicOSPerChecker checkPermission error, ");
                        sb.append(thM1869exceptionOrNullimpl.getMessage());
                        ALogService.dSafely("ShortcutPermissionChecker", StringBuilderCache.release(sb));
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("MagicOSPerChecker checkPermission error, ");
                        sb2.append(thM1869exceptionOrNullimpl.getMessage());
                        C2125608Eh.LIZ("magic_os", StringBuilderCache.release(sb2));
                        objCreateFailure = ShortcutPermissionStatus.UNKNOWN;
                    }
                    return (ShortcutPermissionStatus) objCreateFailure;
                }
            };
        }
        if (Intrinsics.areEqual(C0H6Y.LIZIZ().LIZ, "funtouch_os")) {
            return C439750H6c.LIZ;
        }
        if (Intrinsics.areEqual(C0H6Y.LIZIZ().LIZ, "origin_os")) {
            return new InterfaceC439830H6k() { // from class: X.0H6b
                public static int LIZJ(Cursor cursor, String str) {
                    if (HeliosOptimize.shouldSkip(104503, cursor)) {
                        return cursor.getColumnIndex(str);
                    }
                    Object[] objArr = {str};
                    if (HeliosOptimize.shouldSkip(104503, cursor, objArr)) {
                        return cursor.getColumnIndex(str);
                    }
                    HeliosApiHook heliosApiHook = new HeliosApiHook();
                    ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;)I");
                    extraInfo.setHashTokenValue(2026620950);
                    extraInfo.psm = 0;
                    com.bytedance.helios.statichook.api.Result resultPreInvoke = heliosApiHook.preInvoke(104503, "android/database/Cursor", "getColumnIndex", cursor, objArr, "int", extraInfo);
                    if (resultPreInvoke.isIntercept()) {
                        heliosApiHook.postInvoke(104503, "android/database/Cursor", "getColumnIndex", cursor, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
                        return ((Integer) resultPreInvoke.getReturnValue()).intValue();
                    }
                    int columnIndex = cursor.getColumnIndex(str);
                    heliosApiHook.postInvoke(104503, "android/database/Cursor", "getColumnIndex", cursor, objArr, Integer.valueOf(columnIndex), extraInfo, true);
                    return columnIndex;
                }

                @Override // X.InterfaceC439830H6k
                public final Intent LIZ(Context context) {
                    Intrinsics.checkNotNullParameter(context, "context");
                    return C439750H6c.LIZ.LIZ(context);
                }

                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Type inference failed for: r3v3, types: [android.database.Cursor] */
                /* JADX WARN: Type inference failed for: r3v5 */
                @Override // X.InterfaceC439830H6k
                public final ShortcutPermissionStatus LIZIZ(Context context) {
                    Object objCreateFailure;
                    Intrinsics.checkNotNullParameter(context, "context");
                    Ref.ObjectRef objectRef = new Ref.ObjectRef();
                    try {
                        T tCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query(context.getContentResolver(), Uri.parse("content://com.bbk.launcher2.settings/favorites"), null, null, null, null);
                        if (tCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query == 0) {
                            tCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query = 0;
                        } else {
                            while (tCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.moveToNext()) {
                                int iLIZJ = LIZJ(tCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query, "intent");
                                int iLIZJ2 = LIZJ(tCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query, "shortcutPermission");
                                String string = tCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getString(iLIZJ);
                                if (!TextUtils.isEmpty(string)) {
                                    Intrinsics.checkNotNull(string);
                                    String packageName = context.getApplicationContext().getPackageName();
                                    Intrinsics.checkNotNullExpressionValue(packageName, "getPackageName(...)");
                                    if (StringsKt__StringsKt.contains$default((CharSequence) string, (CharSequence) packageName, false, 2, (Object) null) && Intrinsics.areEqual(StringsKt__StringsKt.split$default((CharSequence) string, new String[]{"/"}, false, 0, 6, (Object) null).get(0), context.getApplicationContext().getPackageName())) {
                                        int i = tCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getInt(iLIZJ2);
                                        if (i != 16) {
                                            if (i != 17) {
                                                return ShortcutPermissionStatus.DENIED;
                                            }
                                            return ShortcutPermissionStatus.ASK;
                                        }
                                        return ShortcutPermissionStatus.GRANTED;
                                    }
                                }
                            }
                        }
                        objectRef.element = tCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query;
                        objCreateFailure = ShortcutPermissionStatus.UNKNOWN;
                        Result.m1866constructorimpl(objCreateFailure);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.ie.u.cla3.ut.sho7.ori14", "chpe", "java/lang/Throwable", ProfileManager.VERSION);
                        objCreateFailure = ResultKt.createFailure(th);
                        Result.m1866constructorimpl(objCreateFailure);
                    }
                    Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
                    if (thM1869exceptionOrNullimpl != null) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("OriginOsPerChecker checkPermission error, ");
                        sb.append(thM1869exceptionOrNullimpl.getMessage());
                        ALogService.dSafely("ShortcutPermissionChecker", StringBuilderCache.release(sb));
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("OriginOsPerChecker checkPermission error, ");
                        sb2.append(thM1869exceptionOrNullimpl.getMessage());
                        C2125608Eh.LIZ("origin_os", StringBuilderCache.release(sb2));
                        objCreateFailure = ShortcutPermissionStatus.UNKNOWN;
                    }
                    ShortcutPermissionStatus shortcutPermissionStatus = (ShortcutPermissionStatus) objCreateFailure;
                    Cursor cursor = (Cursor) objectRef.element;
                    if (cursor != null) {
                        cursor.close();
                    }
                    return shortcutPermissionStatus;
                }
            };
        }
        if (Intrinsics.areEqual(C0H6Y.LIZIZ().LIZ, "color_os")) {
            return new InterfaceC439830H6k() { // from class: X.0H6Z
                public static int LIZJ(Cursor cursor) {
                    if (HeliosOptimize.shouldSkip(104503, cursor)) {
                        return cursor.getColumnIndex("value");
                    }
                    Object[] objArr = {"value"};
                    if (HeliosOptimize.shouldSkip(104503, cursor, objArr)) {
                        return cursor.getColumnIndex("value");
                    }
                    HeliosApiHook heliosApiHook = new HeliosApiHook();
                    ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;)I");
                    extraInfo.setHashTokenValue(-589185167);
                    extraInfo.psm = 0;
                    com.bytedance.helios.statichook.api.Result resultPreInvoke = heliosApiHook.preInvoke(104503, "android/database/Cursor", "getColumnIndex", cursor, objArr, "int", extraInfo);
                    if (resultPreInvoke.isIntercept()) {
                        heliosApiHook.postInvoke(104503, "android/database/Cursor", "getColumnIndex", cursor, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
                        return ((Integer) resultPreInvoke.getReturnValue()).intValue();
                    }
                    int columnIndex = cursor.getColumnIndex("value");
                    heliosApiHook.postInvoke(104503, "android/database/Cursor", "getColumnIndex", cursor, objArr, Integer.valueOf(columnIndex), extraInfo, true);
                    return columnIndex;
                }

                @Override // X.InterfaceC439830H6k
                public final Intent LIZ(Context context) {
                    Intrinsics.checkNotNullParameter(context, "context");
                    Intent intent = new Intent();
                    intent.putExtra("packagename", context.getPackageName());
                    intent.setClassName("com.oppo.launcher", "com.oppo.launcher.shortcut.ShortcutSettingsActivity");
                    if (C439730H6a.LIZ(context, intent)) {
                        return intent;
                    }
                    intent.setComponent(new ComponentName("com.color.safecenter", "com.color.safecenter.permission.PermissionManagerActivity"));
                    if (!C439730H6a.LIZ(context, intent)) {
                        return new Intent("android.settings.SETTINGS");
                    }
                    return intent;
                }

                /* JADX WARN: Code restructure failed: missing block: B:19:0x0088, code lost:
                
                    if (r1.intValue() < 0) goto L22;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:22:0x008d, code lost:
                
                    r4 = new kotlin.jvm.internal.Ref.ObjectRef();
                 */
                /* JADX WARN: Code restructure failed: missing block: B:23:0x0092, code lost:
                
                    r9 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query(r15.getContentResolver(), android.net.Uri.parse("content://settings/secure/launcher_shortcut_permission_settings"), null, null, null, null);
                 */
                /* JADX WARN: Code restructure failed: missing block: B:24:0x00a4, code lost:
                
                    if (r9 == null) goto L38;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:26:0x00aa, code lost:
                
                    if (r9.moveToNext() == false) goto L54;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:27:0x00ac, code lost:
                
                    r8 = r9.getString(LIZJ(r9));
                 */
                /* JADX WARN: Code restructure failed: missing block: B:28:0x00b8, code lost:
                
                    if (android.text.TextUtils.isEmpty(r8) != false) goto L58;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:29:0x00ba, code lost:
                
                    kotlin.jvm.internal.Intrinsics.checkNotNull(r8);
                    r1 = com.bytedance.memoryx.StringBuilderCache.get();
                    r1.append(r15.getApplicationContext().getPackageName());
                    r1.append(',');
                 */
                /* JADX WARN: Code restructure failed: missing block: B:30:0x00da, code lost:
                
                    if (kotlin.text.StringsKt__StringsKt.contains$default((java.lang.CharSequence) r8, (java.lang.CharSequence) com.bytedance.memoryx.StringBuilderCache.release(r1), false, 2, (java.lang.Object) null) == false) goto L59;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:31:0x00dc, code lost:
                
                    r1 = com.bytedance.memoryx.StringBuilderCache.get();
                    r1.append(r15.getApplicationContext().getPackageName());
                    r1.append(", 1");
                 */
                /* JADX WARN: Code restructure failed: missing block: B:32:0x00f8, code lost:
                
                    if (kotlin.text.StringsKt__StringsKt.contains$default((java.lang.CharSequence) r8, (java.lang.CharSequence) com.bytedance.memoryx.StringBuilderCache.release(r1), false, 2, (java.lang.Object) null) == false) goto L35;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:34:0x00fc, code lost:
                
                    return com.bytedance.ies.ugc.classroom_host_impl.utils.shortcut_permmission.ShortcutPermissionStatus.GRANTED;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:36:0x00ff, code lost:
                
                    return com.bytedance.ies.ugc.classroom_host_impl.utils.shortcut_permmission.ShortcutPermissionStatus.DENIED;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:37:0x0100, code lost:
                
                    r6 = r9;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:38:0x0101, code lost:
                
                    r4.element = r6;
                    r1 = com.bytedance.ies.ugc.classroom_host_impl.utils.shortcut_permmission.ShortcutPermissionStatus.UNKNOWN;
                    kotlin.Result.m1866constructorimpl(r1);
                 */
                /* JADX WARN: Code restructure failed: missing block: B:39:0x0109, code lost:
                
                    r2 = move-exception;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:40:0x010a, code lost:
                
                    com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r2, "c.b.ie.u.cla3.ut.sho7.col63", "chbelcolos7", "java/lang/Throwable", com.bytedance.common.profilesdk.ProfileManager.VERSION);
                    r1 = kotlin.ResultKt.createFailure(r2);
                    kotlin.Result.m1866constructorimpl(r1);
                 */
                /* JADX WARN: Multi-variable type inference failed */
                @Override // X.InterfaceC439830H6k
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final com.bytedance.ies.ugc.classroom_host_impl.utils.shortcut_permmission.ShortcutPermissionStatus LIZIZ(android.content.Context r15) {
                    /*
                        Method dump skipped, instructions count: 348
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C0H6Z.LIZIZ(android.content.Context):com.bytedance.ies.ugc.classroom_host_impl.utils.shortcut_permmission.ShortcutPermissionStatus");
                }
            };
        }
        if (Intrinsics.areEqual(C0H6Y.LIZIZ().LIZ, "miui")) {
            return new InterfaceC439830H6k() { // from class: X.0H6d
                @Override // X.InterfaceC439830H6k
                public final Intent LIZ(Context context) {
                    Intrinsics.checkNotNullParameter(context, "context");
                    Intent intent = new Intent("miui.intent.action.APP_PERM_EDITOR");
                    intent.setComponent(new ComponentName("com.miui.securitycenter", "com.miui.permcenter.permissions.PermissionsEditorActivity"));
                    intent.putExtra("extra_pkgname", context.getPackageName());
                    if (!C439730H6a.LIZ(context, intent)) {
                        return C439820H6j.LIZ.LIZ(context);
                    }
                    return intent;
                }

                @Override // X.InterfaceC439830H6k
                public final ShortcutPermissionStatus LIZIZ(Context context) {
                    Object objCreateFailure;
                    String string;
                    Intrinsics.checkNotNullParameter(context, "context");
                    try {
                        Object systemService = context.getSystemService("appops");
                        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.AppOpsManager");
                        AppOpsManager appOpsManager = (AppOpsManager) systemService;
                        String packageName = context.getApplicationContext().getPackageName();
                        Intrinsics.checkNotNullExpressionValue(packageName, "getPackageName(...)");
                        int i = context.getApplicationInfo().uid;
                        Class<?> cls = appOpsManager.getClass();
                        Class<?> cls2 = Integer.TYPE;
                        Object objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(cls.getDeclaredMethod("checkOpNoThrow", cls2, cls2, String.class), appOpsManager, new Object[]{10017, Integer.valueOf(i), packageName});
                        if (objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke != null) {
                            string = objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke.toString();
                        } else {
                            string = null;
                        }
                        if (Intrinsics.areEqual(string, "0")) {
                            objCreateFailure = ShortcutPermissionStatus.GRANTED;
                        } else if (Intrinsics.areEqual(string, ProfileManager.VERSION)) {
                            objCreateFailure = ShortcutPermissionStatus.DENIED;
                        } else {
                            objCreateFailure = ShortcutPermissionStatus.UNKNOWN;
                        }
                        Result.m1866constructorimpl(objCreateFailure);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.ie.u.cla3.ut.sho7.miu5", "chpe", "java/lang/Throwable", ProfileManager.VERSION);
                        objCreateFailure = ResultKt.createFailure(th);
                        Result.m1866constructorimpl(objCreateFailure);
                    }
                    Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
                    if (thM1869exceptionOrNullimpl != null) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("MiUIPerChecker checkPermission error, ");
                        sb.append(thM1869exceptionOrNullimpl.getMessage());
                        ALogService.dSafely("ShortcutPermissionChecker", StringBuilderCache.release(sb));
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("MiUIPerChecker checkPermission error, ");
                        sb2.append(thM1869exceptionOrNullimpl.getMessage());
                        C2125608Eh.LIZ("miui", StringBuilderCache.release(sb2));
                        objCreateFailure = ShortcutPermissionStatus.UNKNOWN;
                    }
                    return (ShortcutPermissionStatus) objCreateFailure;
                }
            };
        }
        return C439820H6j.LIZ;
    }
}
