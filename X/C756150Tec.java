package X;

import android.content.Context;
import android.database.Cursor;
import android.graphics.BitmapFactory;
import android.graphics.ColorSpace;
import android.net.Uri;
import android.os.Build;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.album.importpipeline.TarotChangleAngleDefaultValue;
import com.ss.android.ugc.aweme.draft.repository.DraftCopyException;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.utils.FileMetaInfoQueryManager;
import com.ss.android.vesdk.VEUtils;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Objects;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0Tec, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C756150Tec {
    public static final /* synthetic */ int LIZ = 0;

    public static void LJII(C756160Ted metaInfo) {
        Intrinsics.checkNotNullParameter(metaInfo, "metaInfo");
        System.currentTimeMillis();
        String mimeType = VEUtils.getMimeType(metaInfo.LJIILLIIL);
        System.currentTimeMillis();
        metaInfo.LJIILIIL = mimeType;
    }

    public static void LIZ(C756160Ted c756160Ted) {
        c756160Ted.LJIILL = ((Number) C1108450eqG.LIZ(Math.min(c756160Ted.LIZ, c756160Ted.LIZIZ), Math.max(c756160Ted.LIZ, c756160Ted.LIZIZ), c756160Ted.LJII, c756160Ted.LJIIIIZZ).getFirst()).intValue();
    }

    public static String LJ(Context context, Uri uri) throws Throwable {
        Cursor cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query(context.getContentResolver(), uri, new String[]{"_data"}, null, null, null);
        Throwable th = null;
        if (cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query != null) {
            try {
                if (cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.moveToFirst()) {
                    String string = cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getString(cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getColumnIndexOrThrow("_data"));
                    CloseableKt.closeFinally(new FileInputStream(string), null);
                    CloseableKt.closeFinally(cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query, null);
                    return string;
                }
            } catch (Throwable th2) {
                try {
                    CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.al.imp2.ut.met13", "gdcol4", "java/lang/Throwable", ProfileManager.VERSION);
                    try {
                        throw th2;
                    } catch (Throwable th3) {
                        th = th3;
                        th = th2;
                        CloseableKt.closeFinally(cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query, th);
                        throw th;
                    }
                } catch (Throwable th4) {
                    th = th4;
                }
            }
        }
        CloseableKt.closeFinally(cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query, null);
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0056  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String LIZIZ(android.content.Context r14, android.net.Uri r15) {
        /*
            java.lang.String r5 = "1"
            java.lang.String r4 = "java/lang/Throwable"
            java.lang.String r3 = "con1uritpat"
            java.lang.String r2 = "c.s.a.u.aw.al.imp2.ut.met13"
            java.lang.System.currentTimeMillis()
            r7 = 0
            java.lang.String r6 = "content"
            java.lang.String r1 = r15.getScheme()     // Catch: java.lang.Throwable -> L58
            r0 = 1
            boolean r0 = kotlin.text.StringsKt.equals(r6, r1, r0)     // Catch: java.lang.Throwable -> L58
            if (r0 == 0) goto L56
            java.lang.String r8 = r15.toString()     // Catch: java.lang.Throwable -> L58
            java.lang.String r0 = "toString(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r8, r0)     // Catch: java.lang.Throwable -> L58
            java.lang.String r0 = "/"
            java.lang.String[] r9 = new java.lang.String[]{r0}     // Catch: java.lang.Throwable -> L58
            r10 = 0
            r12 = 6
            r13 = 0
            r11 = r10
            java.util.List r0 = kotlin.text.StringsKt.split$default(r8, r9, r10, r11, r12, r13)     // Catch: java.lang.Throwable -> L58
            java.lang.Object r0 = kotlin.collections.CollectionsKt.last(r0)     // Catch: java.lang.Throwable -> L58
            java.lang.String r0 = (java.lang.String) r0     // Catch: java.lang.Throwable -> L58
            java.lang.Long r0 = kotlin.text.StringsKt.toLongOrNull(r0)     // Catch: java.lang.Throwable -> L58
            if (r0 == 0) goto L56
            long r0 = r0.longValue()     // Catch: java.lang.Throwable -> L58
            X.0Tsv r6 = X.C2268221DjV.LIZ()     // Catch: java.lang.Throwable -> L58
            X.0K3g r6 = r6.LJJLIIIIJ()     // Catch: java.lang.Throwable -> L58
            com.ss.android.ugc.aweme.album.model.MyMediaModel r0 = r6.LJIIL(r0)     // Catch: java.lang.Throwable -> L58
            if (r0 == 0) goto L56
            java.lang.String r1 = com.ss.android.ugc.aweme.album.utils.AlbumUtilsKt.LIZIZ(r0)     // Catch: java.lang.Throwable -> L58
        L52:
            kotlin.Result.m1866constructorimpl(r1)     // Catch: java.lang.Throwable -> L58
            goto L63
        L56:
            r1 = r7
            goto L52
        L58:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r2, r3, r4, r5)
            java.lang.Object r1 = kotlin.ResultKt.createFailure(r0)
            kotlin.Result.m1866constructorimpl(r1)
        L63:
            boolean r0 = kotlin.Result.m1872isFailureimpl(r1)
            if (r0 == 0) goto L6a
            r1 = r7
        L6a:
            java.lang.String r1 = (java.lang.String) r1
            boolean r0 = android.text.TextUtils.isEmpty(r1)
            if (r0 == 0) goto L8f
            java.lang.String r1 = bytedance.util.BdFileUtils.convertUriToPath(r14, r15)     // Catch: java.lang.Throwable -> L7a
            kotlin.Result.m1866constructorimpl(r1)     // Catch: java.lang.Throwable -> L7a
            goto L85
        L7a:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r2, r3, r4, r5)
            java.lang.Object r1 = kotlin.ResultKt.createFailure(r0)
            kotlin.Result.m1866constructorimpl(r1)
        L85:
            boolean r0 = kotlin.Result.m1872isFailureimpl(r1)
            if (r0 != 0) goto L8c
            r7 = r1
        L8c:
            r1 = r7
            java.lang.String r1 = (java.lang.String) r1
        L8f:
            java.lang.System.currentTimeMillis()
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C756150Tec.LIZIZ(android.content.Context, android.net.Uri):java.lang.String");
    }

    public static void LJIIIIZZ(Context context, Uri uri, C756160Ted c756160Ted) throws Throwable {
        InputStream inputStreamOpenInputStream;
        int i;
        try {
            System.currentTimeMillis();
            C0QW5 c0qw5LIZLLL = FileMetaInfoQueryManager.LIZLLL(3, C421990GZu.LIZ(uri), false);
            System.currentTimeMillis();
            int i2 = c0qw5LIZLLL.LJFF;
            if (i2 != 0 && (i = c0qw5LIZLLL.LJI) != 0) {
                c756160Ted.LIZ = i2;
                c756160Ted.LIZIZ = i;
                c756160Ted.LIZLLL = c0qw5LIZLLL.LJ;
                return;
            }
            InputStream inputStream = null;
            String name = null;
            inputStream = null;
            try {
                try {
                    BitmapFactory.Options options = new BitmapFactory.Options();
                    options.inJustDecodeBounds = true;
                    inputStreamOpenInputStream = context.getContentResolver().openInputStream(uri);
                    if (inputStreamOpenInputStream != null) {
                        try {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream(inputStreamOpenInputStream, null, options);
                            c756160Ted.LIZ = options.outWidth;
                            c756160Ted.LIZIZ = options.outHeight;
                            if (Build.VERSION.SDK_INT >= 26) {
                                ColorSpace colorSpace = options.outColorSpace;
                                if (colorSpace != null) {
                                    name = colorSpace.getName();
                                }
                                c756160Ted.LJIIZILJ = name;
                            }
                            inputStreamOpenInputStream.close();
                        } catch (Exception e) {
                            e = e;
                            inputStream = inputStreamOpenInputStream;
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.al.imp2.ut.met13", "trpar5imi", "java/lang/Exception", ProfileManager.VERSION);
                            C0UAS c0uas = C0UAS.LIZIZ;
                            ToolsLogUtil.e(c0uas, e);
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("MetaDataUtils tryParserImageInfo return Exception with uri:");
                            sb.append(uri);
                            sb.append(" reason:");
                            sb.append(e);
                            ToolsLogUtil.e(c0uas, new IllegalStateException(StringBuilderCache.release(sb)));
                            if (inputStream != null) {
                                inputStream.close();
                            }
                        } catch (Throwable th) {
                            th = th;
                            inputStreamOpenInputStream.close();
                            throw th;
                        }
                    }
                } catch (Exception e2) {
                    e = e2;
                }
            } finally {
                th = th;
                if (inputStreamOpenInputStream == null) {
                }
                inputStreamOpenInputStream.close();
                throw th;
            }
        } catch (IOException e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.al.imp2.ut.met13", "trpar5imi", "java/io/IOException", ProfileManager.VERSION);
            C0UAS c0uas2 = C0UAS.LIZIZ;
            ToolsLogUtil.e(c0uas2, e3);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("MetaDataUtils tryParserImageInfo return Exception with uri:");
            sb2.append(uri);
            sb2.append(" reason:");
            sb2.append(e3);
            ToolsLogUtil.e(c0uas2, new IllegalStateException(StringBuilderCache.release(sb2)));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x0112  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String LJFF(android.content.Context r10, android.net.Uri r11, java.lang.String r12) throws java.lang.Exception {
        /*
            Method dump skipped, instructions count: 365
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C756150Tec.LJFF(android.content.Context, android.net.Uri, java.lang.String):java.lang.String");
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x00ce  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJI(X.C756160Ted r12, android.net.Uri r13, java.lang.Boolean r14) {
        /*
            Method dump skipped, instructions count: 271
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C756150Tec.LJI(X.0Ted, android.net.Uri, java.lang.Boolean):void");
    }

    public static C756160Ted LIZJ(Context context, Uri sourceUri, boolean z, Boolean bool) {
        C756160Ted c756160TedLIZ;
        InterfaceC515450K3g interfaceC515450K3gLJJLIIIIJ;
        Integer numLIZ;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(sourceUri, "sourceUri");
        System.currentTimeMillis();
        String str = "";
        try {
            if (z) {
                VEUtils.VEVideoFileInfo vEVideoFileInfoLIZIZ = C515440K3f.LIZIZ(C421990GZu.LIZ(sourceUri));
                if (vEVideoFileInfoLIZIZ == null) {
                    C0UAS c0uas = C0UAS.LIZIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("VEUtils.getVEVideoFileInfo return null with uri:");
                    sb.append(sourceUri);
                    ToolsLogUtil.e(c0uas, new IllegalStateException(StringBuilderCache.release(sb)));
                    return null;
                }
                c756160TedLIZ = C756140Teb.LIZ(vEVideoFileInfoLIZIZ);
                String strLIZIZ = LIZIZ(context, sourceUri);
                if (strLIZIZ != null) {
                    str = strLIZIZ;
                }
                c756160TedLIZ.LJIILLIIL = str;
                LIZ(c756160TedLIZ);
                LJII(c756160TedLIZ);
                c756160TedLIZ.LIZJ = new File(c756160TedLIZ.LJIILLIIL).length();
            } else {
                c756160TedLIZ = C756140Teb.LIZ(new VEUtils.VEVideoFileInfo());
                try {
                    if (StringsKt__StringsJVMKt.equals(MiPushMessage.KEY_CONTENT, sourceUri.getScheme(), true)) {
                        String string = sourceUri.toString();
                        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                        Long longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull((String) CollectionsKt___CollectionsKt.last(StringsKt__StringsKt.split$default((CharSequence) string, new String[]{"/"}, false, 0, 6, (Object) null)));
                        if (longOrNull != null) {
                            long jLongValue = longOrNull.longValue();
                            InterfaceC765020Tsv interfaceC765020TsvLIZ = C2268221DjV.LIZ();
                            if (interfaceC765020TsvLIZ != null && (interfaceC515450K3gLJJLIIIIJ = interfaceC765020TsvLIZ.LJJLIIIIJ()) != null && (numLIZ = interfaceC515450K3gLJJLIIIIJ.LIZ(jLongValue)) != null) {
                                c756160TedLIZ.LIZLLL = numLIZ.intValue();
                            }
                        }
                    }
                    if (c756160TedLIZ.LIZLLL == 0) {
                        c756160TedLIZ.LIZLLL = ((Number) TarotChangleAngleDefaultValue.LIZ.getValue()).intValue();
                    }
                    Result.m1866constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.al.imp2.ut.met13", "ext", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
                String strLIZIZ2 = LIZIZ(context, sourceUri);
                if (strLIZIZ2 != null) {
                    str = strLIZIZ2;
                }
                c756160TedLIZ.LJIILLIIL = str;
                LJII(c756160TedLIZ);
                c756160TedLIZ.LJIIL = true;
                LJI(c756160TedLIZ, sourceUri, bool);
                c756160TedLIZ.LIZJ = new File(c756160TedLIZ.LJIILLIIL).length();
                System.currentTimeMillis();
                LJIIIIZZ(context, sourceUri, c756160TedLIZ);
                System.currentTimeMillis();
            }
            C0UAS tag = C0UAS.LIZIZ;
            Objects.toString(sourceUri);
            c756160TedLIZ.toString();
            System.currentTimeMillis();
            int i = C1G59.LIZ;
            Intrinsics.checkNotNullParameter(tag, "tag");
            return c756160TedLIZ;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.al.imp2.ut.met13", "ext", "java/lang/Exception", ProfileManager.VERSION);
            C0UAS c0uas2 = C0UAS.LIZIZ;
            ToolsLogUtil.e(c0uas2, e);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("MetaDataUtils extract return Exception with uri:");
            sb2.append(sourceUri);
            ToolsLogUtil.e(c0uas2, new IllegalStateException(StringBuilderCache.release(sb2)));
            return null;
        }
    }

    public static C756160Ted LIZLLL(Context context, Uri sourceUri, boolean z, String creationId, Boolean bool) {
        C756160Ted c756160TedLIZ;
        Unit unit;
        InterfaceC515450K3g interfaceC515450K3gLJJLIIIIJ;
        Integer numLIZ;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(sourceUri, "sourceUri");
        Intrinsics.checkNotNullParameter(creationId, "creationId");
        if (!StringsKt__StringsJVMKt.equals(MiPushMessage.KEY_CONTENT, sourceUri.getScheme(), true)) {
            return LIZJ(context, sourceUri, z, bool);
        }
        try {
            String strLJFF = LJFF(context, sourceUri, creationId);
            if (strLJFF == null) {
                return LIZJ(context, sourceUri, z, null);
            }
            System.currentTimeMillis();
            try {
                if (z) {
                    VEUtils.VEVideoFileInfo vEVideoFileInfoLIZIZ = C515440K3f.LIZIZ(strLJFF);
                    if (vEVideoFileInfoLIZIZ == null) {
                        C0UAS c0uas = C0UAS.LIZIZ;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("VEUtils.getVEVideoFileInfo return null with uri:");
                        sb.append(sourceUri);
                        ToolsLogUtil.e(c0uas, new IllegalStateException(StringBuilderCache.release(sb)));
                        return null;
                    }
                    c756160TedLIZ = C756140Teb.LIZ(vEVideoFileInfoLIZIZ);
                    c756160TedLIZ.LJIILLIIL = strLJFF;
                    LIZ(c756160TedLIZ);
                    LJII(c756160TedLIZ);
                    c756160TedLIZ.LIZJ = new File(c756160TedLIZ.LJIILLIIL).length();
                } else {
                    c756160TedLIZ = C756140Teb.LIZ(new VEUtils.VEVideoFileInfo());
                    try {
                        String string = sourceUri.toString();
                        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                        Long longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull((String) CollectionsKt___CollectionsKt.last(StringsKt__StringsKt.split$default((CharSequence) string, new String[]{"/"}, false, 0, 6, (Object) null)));
                        if (longOrNull != null) {
                            long jLongValue = longOrNull.longValue();
                            InterfaceC765020Tsv interfaceC765020TsvLIZ = C2268221DjV.LIZ();
                            if (interfaceC765020TsvLIZ != null && (interfaceC515450K3gLJJLIIIIJ = interfaceC765020TsvLIZ.LJJLIIIIJ()) != null && (numLIZ = interfaceC515450K3gLJJLIIIIJ.LIZ(jLongValue)) != null) {
                                c756160TedLIZ.LIZLLL = numLIZ.intValue();
                            }
                            unit = Unit.INSTANCE;
                        } else {
                            unit = null;
                        }
                        Result.m1866constructorimpl(unit);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.al.imp2.ut.met13", "extractV2", "java/lang/Throwable", ProfileManager.VERSION);
                        Result.m1866constructorimpl(ResultKt.createFailure(th));
                    }
                    if (c756160TedLIZ.LIZLLL == 0) {
                        c756160TedLIZ.LIZLLL = ((Number) TarotChangleAngleDefaultValue.LIZ.getValue()).intValue();
                    }
                    c756160TedLIZ.LJIILLIIL = strLJFF;
                    LJII(c756160TedLIZ);
                    c756160TedLIZ.LJIIL = true;
                    c756160TedLIZ.LIZJ = new File(c756160TedLIZ.LJIILLIIL).length();
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    LJIIIIZZ(context, sourceUri, c756160TedLIZ);
                    long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                    LJI(c756160TedLIZ, sourceUri, bool);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("tryParserImageInfo() cost: ");
                    sb2.append(jCurrentTimeMillis2);
                    StringBuilderCache.release(sb2);
                }
                C0UAS tag = C0UAS.LIZIZ;
                sourceUri.toString();
                c756160TedLIZ.toString();
                System.currentTimeMillis();
                int i = C1G59.LIZ;
                Intrinsics.checkNotNullParameter(tag, "tag");
                return c756160TedLIZ;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.al.imp2.ut.met13", "extractV2", "java/lang/Exception", ProfileManager.VERSION);
                C0UAS c0uas2 = C0UAS.LIZIZ;
                ToolsLogUtil.e(c0uas2, e);
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("MetaDataUtils extract return Exception with uri:");
                sb3.append(sourceUri);
                ToolsLogUtil.e(c0uas2, new IllegalStateException(StringBuilderCache.release(sb3)));
                return null;
            }
        } catch (DraftCopyException e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.al.imp2.ut.met13", "extractV2", "com/ss/android/ugc/aweme/draft/repository/DraftCopyException", ProfileManager.VERSION);
            C0UAS c0uas3 = C0UAS.LIZIZ;
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("getFilePathFromUri() failed with uri:");
            sb4.append(sourceUri);
            ToolsLogUtil.e(c0uas3, StringBuilderCache.release(sb4));
            return null;
        }
    }
}
