package X;

import android.content.ContentResolver;
import android.content.Context;
import android.database.ContentObserver;
import android.database.Cursor;
import android.database.SQLException;
import android.os.Build;
import android.provider.MediaStore;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import java.lang.ref.WeakReference;
import java.util.List;
import java.util.Locale;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0H3m, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C439070H3m extends ContentObserver {
    public WeakReference<Context> LIZ;
    public int LIZIZ;
    public AsyncContext _async_context;

    public static int LIZ(Cursor cursor, String str) {
        if (HeliosOptimize.shouldSkip(104503, cursor)) {
            return cursor.getColumnIndex(str);
        }
        Object[] objArr = {str};
        if (HeliosOptimize.shouldSkip(104503, cursor, objArr)) {
            return cursor.getColumnIndex(str);
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;)I");
        extraInfo.setHashTokenValue(-1586601979);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(104503, "android/database/Cursor", "getColumnIndex", cursor, objArr, "int", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(104503, "android/database/Cursor", "getColumnIndex", cursor, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return ((Integer) resultPreInvoke.getReturnValue()).intValue();
        }
        int columnIndex = cursor.getColumnIndex(str);
        heliosApiHook.postInvoke(104503, "android/database/Cursor", "getColumnIndex", cursor, objArr, Integer.valueOf(columnIndex), extraInfo, true);
        return columnIndex;
    }

    @Override // android.database.ContentObserver
    public final void onChange(boolean z) {
        boolean zReplay = CallbackContextCarrier.replay(this._async_context);
        try {
            LIZIZ(z);
        } finally {
            CallbackContextCarrier.restore(zReplay);
        }
    }

    public C439070H3m() {
        super(null);
    }

    public static boolean LIZJ(String str) {
        Locale ENGLISH = Locale.ENGLISH;
        Intrinsics.checkNotNullExpressionValue(ENGLISH, "ENGLISH");
        String lowerCase = str.toLowerCase(ENGLISH);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        for (String str2 : C441560HDb.LIZJ) {
            if (StringsKt__StringsKt.contains$default((CharSequence) lowerCase, (CharSequence) str2, false, 2, (Object) null)) {
                return true;
            }
        }
        return false;
    }

    public final void LIZIZ(boolean z) throws Throwable {
        Context context;
        String str;
        InterfaceC439080H3n interfaceC439080H3n;
        super.onChange(z);
        WeakReference<Context> weakReference = this.LIZ;
        if (weakReference != null && (context = weakReference.get()) != null) {
            String[] strArr = new String[2];
            strArr[0] = "date_added";
            int i = Build.VERSION.SDK_INT;
            String str2 = "_data";
            if (i < 29) {
                str = "_data";
            } else {
                str = "relative_path";
            }
            strArr[1] = str;
            Cursor cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query = null;
            try {
                try {
                    try {
                        ContentResolver contentResolver = context.getContentResolver();
                        if (contentResolver != null) {
                            cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query(contentResolver, MediaStore.Images.Media.EXTERNAL_CONTENT_URI, strArr, null, null, "date_modified desc ");
                            if (cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query != null) {
                                try {
                                    int count = cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getCount();
                                    int i2 = this.LIZIZ;
                                    if (i2 == 0) {
                                        this.LIZIZ = count;
                                    } else if (i2 >= count) {
                                        try {
                                            cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.close();
                                            return;
                                        } catch (SQLException e) {
                                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.uti.sea20", "ocha1", "android/database/SQLException", ProfileManager.VERSION);
                                            return;
                                        }
                                    }
                                    this.LIZIZ = count;
                                    if (cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.moveToFirst()) {
                                        if (i >= 29) {
                                            str2 = "relative_path";
                                        }
                                        String string = cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getString(LIZ(cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query, str2));
                                        if (System.currentTimeMillis() - (cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getLong(LIZ(cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query, "date_added")) * 1000) < 5000) {
                                            Intrinsics.checkNotNull(string);
                                            if (LIZJ(string) && (interfaceC439080H3n = (InterfaceC439080H3n) CollectionsKt___CollectionsKt.lastOrNull((List) C441560HDb.LIZIZ)) != null) {
                                                interfaceC439080H3n.onChange(string);
                                            }
                                        }
                                    }
                                    cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.close();
                                } catch (SQLException e2) {
                                    e = e2;
                                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.uti.sea20", "ocha1", "android/database/SQLException", ProfileManager.VERSION);
                                    if (cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query != null) {
                                        cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.close();
                                    }
                                } catch (Throwable th) {
                                    th = th;
                                    try {
                                        cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.close();
                                        throw th;
                                    } catch (SQLException e3) {
                                        CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.sea.uti.sea20", "ocha1", "android/database/SQLException", ProfileManager.VERSION);
                                        throw th;
                                    }
                                }
                            }
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        if (cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query != null) {
                        }
                        throw th;
                    }
                } catch (SQLException e4) {
                    e = e4;
                }
            } catch (SQLException e5) {
                CatcherTrace.reportThrowable(e5, "c.s.a.u.aw.sea.uti.sea20", "ocha1", "android/database/SQLException", ProfileManager.VERSION);
            }
        }
    }
}
