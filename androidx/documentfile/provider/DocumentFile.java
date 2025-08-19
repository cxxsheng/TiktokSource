package androidx.documentfile.provider;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import com.GlobalProxyLancet;

/* loaded from: classes3.dex */
public abstract class DocumentFile {
    public abstract String getName();

    public static DocumentFile fromSingleUri(final Context context, final Uri uri) {
        return new DocumentFile(context, uri) { // from class: X.0HHo
            public final Context LIZ;
            public final Uri LIZIZ;

            @Override // androidx.documentfile.provider.DocumentFile
            public final String getName() throws Throwable {
                String str;
                Cursor cursor = null;
                string = null;
                string = null;
                String string = null;
                Cursor cursor2 = null;
                try {
                    Cursor cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query(this.LIZ.getContentResolver(), this.LIZIZ, new String[]{"_display_name"}, null, null, null);
                    try {
                        if (cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.moveToFirst() && !cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.isNull(0)) {
                            string = cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getString(0);
                        }
                    } catch (Exception unused) {
                    } catch (Throwable th) {
                        th = th;
                        cursor = cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query;
                        if (cursor != null) {
                            try {
                                cursor.close();
                                throw th;
                            } catch (RuntimeException e) {
                                throw e;
                            } catch (Exception unused2) {
                                throw th;
                            }
                        }
                        throw th;
                    }
                    str = string;
                    cursor2 = cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query;
                } catch (Exception unused3) {
                    str = null;
                } catch (Throwable th2) {
                    th = th2;
                }
                if (cursor2 != null) {
                    try {
                        cursor2.close();
                        return str;
                    } catch (RuntimeException e2) {
                        throw e2;
                    } catch (Exception unused4) {
                    }
                }
                return str;
            }

            {
                this.LIZ = context;
                this.LIZIZ = uri;
            }
        };
    }
}
