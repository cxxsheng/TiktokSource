package X;

import android.content.ContentResolver;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.provider.MediaStore;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.compliance.api.services.businesses.IComplianceBusinessService;
import com.ss.android.ugc.aweme.compliance.business.ComplianceBusinessServiceImpl;
import com.ss.android.ugc.aweme.compliance_protection_business.teen_mode.service.TeenModeBusinessServiceImpl;
import com.ss.android.ugc.aweme.compliance_protection_business_api.teen_mode.service.ITeenModeBusinessService;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.utils.PrivacyPolicyAgreementUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.ALambdaS894S0100000_10;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0HDt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C441740HDt {
    public static final String[] LIZ = {"tmp.png"};
    public static final String[] LIZIZ = {"screenshot", "screen_shot", "screen-shot", "screen shot", "screencapture", "screen_capture", "screen-capture", "screen capture", "screencap", "screen_cap", "screen-cap", "screen cap", "截屏", "截屏录屏"};
    public static final C0H3V LIZJ;
    public static final C441780HDx LIZLLL;
    public static final AtomicBoolean LJ;
    public static final CopyOnWriteArrayList<WeakReference<InterfaceC1490310omA>> LJFF;

    public static void LIZIZ(ContentResolver contentResolver, C441780HDx c441780HDx) {
        if (HeliosOptimize.shouldSkip(100601, contentResolver)) {
            contentResolver.unregisterContentObserver(c441780HDx);
            return;
        }
        Object[] objArr = {c441780HDx};
        if (HeliosOptimize.shouldSkip(100601, contentResolver, objArr)) {
            contentResolver.unregisterContentObserver(c441780HDx);
            return;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/database/ContentObserver;)V");
        extraInfo.setHashTokenValue(778942652);
        extraInfo.psm = 0;
        if (heliosApiHook.preInvoke(100601, "android/content/ContentResolver", "unregisterContentObserver", contentResolver, objArr, "void", extraInfo).isIntercept()) {
            return;
        }
        contentResolver.unregisterContentObserver(c441780HDx);
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [X.0H3V] */
    static {
        Uri INTERNAL_CONTENT_URI = MediaStore.Images.Media.INTERNAL_CONTENT_URI;
        Intrinsics.checkNotNullExpressionValue(INTERNAL_CONTENT_URI, "INTERNAL_CONTENT_URI");
        LIZJ = new C441780HDx(INTERNAL_CONTENT_URI) { // from class: X.0H3V
            public AsyncContext _async_context;

            public static int LJ(Cursor cursor, String str) {
                if (HeliosOptimize.shouldSkip(104503, cursor)) {
                    return cursor.getColumnIndex(str);
                }
                Object[] objArr = {str};
                if (HeliosOptimize.shouldSkip(104503, cursor, objArr)) {
                    return cursor.getColumnIndex(str);
                }
                HeliosApiHook heliosApiHook = new HeliosApiHook();
                ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;)I");
                extraInfo.setHashTokenValue(-349382485);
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

            @Override // X.C441780HDx
            public final void LIZLLL() {
                boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                try {
                    LJFF();
                } finally {
                    CallbackContextCarrier.restore(zReplay);
                }
            }

            public final void LJFF() throws Throwable {
                this.LIZIZ = System.currentTimeMillis();
                Cursor cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query(AppContextManager.INSTANCE.getApplicationContext().getContentResolver(), this.LIZ, new String[]{"_data", "date_added"}, null, null, "date_modified desc");
                if (cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query != null) {
                    Throwable th = null;
                    try {
                        int count = cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getCount();
                        if (this.LIZJ >= count) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("onChange: modify or delete. lastCount=");
                            sb.append(this.LIZJ);
                            sb.append(" curCount=");
                            sb.append(count);
                            CrashlyticsWrapper.log(4, "CommentScreenshotHelper", StringBuilderCache.release(sb));
                            this.LIZJ = count;
                        } else {
                            this.LIZJ = count;
                            if (!cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.moveToFirst()) {
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("onChange: move2first failed! lastCount=");
                                sb2.append(this.LIZJ);
                                sb2.append(" curCount=");
                                sb2.append(count);
                                CrashlyticsWrapper.log(5, "CommentScreenshotHelper", StringBuilderCache.release(sb2));
                            } else {
                                int iLJ = LJ(cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query, "date_added");
                                int iLJ2 = LJ(cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query, "_data");
                                long j = cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getLong(iLJ);
                                String string = cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getString(iLJ2);
                                Intrinsics.checkNotNull(string);
                                LIZJ(j, string, string);
                            }
                        }
                        CloseableKt.closeFinally(cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query, null);
                    } catch (Throwable th2) {
                        try {
                            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.com4.cap.int121", "com_ss_android_ugc_aweme_comment_capture_InternalScreenShotObserver_fork_by_transmit_onChange", "java/lang/Throwable", ProfileManager.VERSION);
                        } catch (Throwable th3) {
                            th = th3;
                        }
                        try {
                            throw th2;
                        } catch (Throwable th4) {
                            th = th4;
                            th = th2;
                            CloseableKt.closeFinally(cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query, th);
                            throw th;
                        }
                    }
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(INTERNAL_CONTENT_URI);
                Intrinsics.checkNotNullParameter(INTERNAL_CONTENT_URI, "uri");
            }
        };
        Uri EXTERNAL_CONTENT_URI = MediaStore.Images.Media.EXTERNAL_CONTENT_URI;
        Intrinsics.checkNotNullExpressionValue(EXTERNAL_CONTENT_URI, "EXTERNAL_CONTENT_URI");
        LIZLLL = new C441780HDx(EXTERNAL_CONTENT_URI);
        LJ = new AtomicBoolean(false);
        LJFF = new CopyOnWriteArrayList<>();
    }

    public static boolean LIZJ() {
        if (AppMonitor.INSTANCE.isAppBackground()) {
            CrashlyticsWrapper.log(5, "CommentScreenshotHelper", "do nothing because the app is in the background");
            return true;
        }
        if (!PrivacyPolicyAgreementUtils.isUserAgreePrivacyPolicy()) {
            CrashlyticsWrapper.log(5, "CommentScreenshotHelper", "do nothing because u didn't agree to the privacy policy");
            return true;
        }
        ITeenModeBusinessService iTeenModeBusinessServiceLIZLLL = TeenModeBusinessServiceImpl.LIZLLL();
        if (iTeenModeBusinessServiceLIZLLL != null && iTeenModeBusinessServiceLIZLLL.isTeenModeOn()) {
            CrashlyticsWrapper.log(5, "CommentScreenshotHelper", "do nothing because in teen mode");
            return true;
        }
        IComplianceBusinessService iComplianceBusinessServiceLIZ = ComplianceBusinessServiceImpl.LIZ();
        if (iComplianceBusinessServiceLIZ == null || !iComplianceBusinessServiceLIZ.isGuestMode()) {
            return false;
        }
        CrashlyticsWrapper.log(5, "CommentScreenshotHelper", "do nothing because in guest mode");
        return true;
    }

    public static void LIZLLL(C0I48 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        CopyOnWriteArrayList<WeakReference<InterfaceC1490310omA>> copyOnWriteArrayList = LJFF;
        ALambdaS894S0100000_10 aLambdaS894S0100000_10 = new ALambdaS894S0100000_10(listener, 19);
        Intrinsics.checkNotNullParameter(copyOnWriteArrayList, "<this>");
        Iterator<WeakReference<InterfaceC1490310omA>> it = copyOnWriteArrayList.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            WeakReference<InterfaceC1490310omA> next = it.next();
            if (((Boolean) aLambdaS894S0100000_10.invoke(next)).booleanValue()) {
                copyOnWriteArrayList.remove(next);
            }
        }
        if (LJFF.size() == 0 && LJ.get()) {
            Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
            try {
                LIZIZ(applicationContext.getContentResolver(), LIZJ);
                LIZIZ(applicationContext.getContentResolver(), LIZLLL);
                kotlin.Result.m1866constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com4.cap.com190", "unregscrcapobs1", "java/lang/Throwable", ProfileManager.VERSION);
                kotlin.Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
            LJ.set(false);
        }
    }

    public static void LIZ(ContentResolver contentResolver, Uri uri, boolean z, C441780HDx c441780HDx) {
        if (c441780HDx != null) {
            CallbackContextCarrier.captureAndSet(c441780HDx);
        }
        if (!HeliosOptimize.shouldSkip(100600, contentResolver)) {
            Object[] objArr = {uri, Boolean.valueOf(z), c441780HDx};
            if (!HeliosOptimize.shouldSkip(100600, contentResolver, objArr)) {
                HeliosApiHook heliosApiHook = new HeliosApiHook();
                ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/net/Uri;ZLandroid/database/ContentObserver;)V");
                extraInfo.setHashTokenValue(-1376260171);
                extraInfo.psm = 0;
                if (heliosApiHook.preInvoke(100600, "android/content/ContentResolver", "registerContentObserver", contentResolver, objArr, "void", extraInfo).isIntercept()) {
                    return;
                }
            }
        }
        contentResolver.registerContentObserver(uri, z, c441780HDx);
    }
}
