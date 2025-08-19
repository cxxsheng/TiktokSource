package X;

import android.net.Uri;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.android.shopping.anchorv3.AnchorV3ParamKt;
import com.bytedance.common.jato.JatoXL;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.live.ILive;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.route_preload.PreloadScene;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* renamed from: X.0ifF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1255380ifF implements InterfaceC1255000ied {
    public static final C1255380ifF LIZ = new C1255380ifF();

    @Override // X.InterfaceC1255000ied
    public final String getId() {
        return "LivePushLandPreloadTaskMatcher";
    }

    @Override // X.InterfaceC1255000ied
    public final AbstractC2276421Dwj<?> LIZ(InterfaceC1255020ief preloadContext) {
        boolean z;
        Intrinsics.checkNotNullParameter(preloadContext, "preloadContext");
        C1EWD.LIZJ(4, "LivePushLandPreload", "getPreloadTask is called.");
        boolean z2 = C1255390ifG.LIZ;
        PreloadScene scene = preloadContext.getScene();
        boolean z3 = true;
        boolean z4 = false;
        if (scene != null && (PreloadScene.PUSH == scene || scene == PreloadScene.DEEPLINK_EXTERNAL)) {
            z = true;
        } else {
            z = false;
        }
        String strLIZIZ = preloadContext.LIZIZ();
        if (strLIZIZ != null) {
            try {
                Uri uri = Uri.parse(strLIZIZ);
                String host = uri.getHost();
                String path = uri.getPath();
                if (!TextUtils.equals(host, "webcast_room") || (!TextUtils.equals("/", path) && !TextUtils.equals("", path))) {
                    if (!TextUtils.equals(host, "live")) {
                        z3 = false;
                    }
                }
                z4 = z3;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.l.pus.liv415", "islivhos", "java/lang/Throwable", ProfileManager.VERSION);
                C1EWD.LIZLLL("LivePushLandPreload", null, th);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getPreloadTask is called. pushScene = ");
        sb.append(z);
        sb.append(", livePush = ");
        sb.append(z4);
        C1EWD.LIZJ(4, "LivePushLandPreload", StringBuilderCache.release(sb));
        if (!z || !z4) {
            return null;
        }
        return new AbstractC2276421Dwj<C1407900mdF>(preloadContext) { // from class: X.0aRn
            @Override // X.AbstractC2276421Dwj
            public final C1407900mdF LIZLLL() {
                long jLongValue;
                boolean z5;
                boolean z6;
                C1407900mdF c1407900mdFPreload;
                Long longOrNull;
                LiveOuterService.LLLLLLIL().LLIILZL();
                if (!C2329561G0p.LIZ.hasPluginInstalled()) {
                    C1EWD.LIZJ(6, "LivePushLandPreload", "LivePushLandPreloadTask  execute is called, lite plugin is not loaded.");
                    return null;
                }
                try {
                    C14OM c14om = C372501Qa.LIZIZ;
                    if (c14om.LJFF()) {
                        JatoXL.bindBigCore();
                    }
                    try {
                        Uri uri2 = Uri.parse(this.LIZ.LIZIZ());
                        String queryParameter = uri2.getQueryParameter("user_id");
                        if (queryParameter != null && (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(queryParameter)) != null) {
                            jLongValue = longOrNull.longValue();
                        } else {
                            jLongValue = 0;
                        }
                        String queryParameter2 = uri2.getQueryParameter("sec_user_id");
                        if (queryParameter2 != null && queryParameter2.length() != 0) {
                            z5 = false;
                        } else {
                            z5 = true;
                        }
                        String str = "";
                        if (z5 && (queryParameter2 = uri2.getQueryParameter("sec_uid")) == null) {
                            queryParameter2 = "";
                        }
                        String queryParameter3 = uri2.getQueryParameter("room_id");
                        if (queryParameter3 == null) {
                            queryParameter3 = "";
                        }
                        String queryParameter4 = uri2.getQueryParameter("enter_from_merge");
                        if (queryParameter4 == null) {
                            queryParameter4 = "";
                        }
                        String queryParameter5 = uri2.getQueryParameter("enter_method");
                        if (queryParameter5 != null) {
                            str = queryParameter5;
                        }
                        C1EWD.LIZJ(4, "LivePushLandPreload", "LivePushLandPreloadTask  before execute is called");
                        ILive live = LiveOuterService.LLLLLLIL().getLive();
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("LivePushLandPreloadTask after execute is called id valid ");
                        if (jLongValue != 0) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        sb2.append(z6);
                        sb2.append(" sec is valid ");
                        sb2.append(AnchorV3ParamKt.isNotNullOrEmpty(queryParameter2));
                        C1EWD.LIZJ(4, "LivePushLandPreload", StringBuilderCache.release(sb2));
                        if (live == null || !live.shouldLivePushPreload(queryParameter3, queryParameter4, str)) {
                            C1EWD.LIZJ(4, "LivePushLandPreload", "LivePushLandPreloadTask  shouldLivePushPreload false");
                            c1407900mdFPreload = null;
                        } else {
                            c1407900mdFPreload = live.preload(String.valueOf(jLongValue), queryParameter2);
                        }
                        if (!c14om.LJFF()) {
                            return c1407900mdFPreload;
                        }
                        JatoXL.resetCoreBind();
                        return c1407900mdFPreload;
                    } catch (Throwable th2) {
                        th = th2;
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.l.pus.pre1.liv519", "oexe", "java/lang/Throwable", ProfileManager.VERSION);
                        C1EWD.LIZLLL("LivePushLandPreload", "LivePushLandPreloadTask execute error.", th);
                        return null;
                    }
                } catch (Throwable th3) {
                    th = th3;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(preloadContext);
                Intrinsics.checkNotNullParameter(preloadContext, "preloadContext");
            }
        };
    }
}
