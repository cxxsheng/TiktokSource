package X;

import O.O;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.playlet.center.preload.PlayletCenterHighDiggUtils;
import com.ss.android.ugc.aweme.playlet.exp.PlayletCenterCacheStrategyExp;
import com.ss.android.ugc.aweme.utils.FileUtils;
import com.ss.ugc.aweme.ContainerStyle;
import com.ss.ugc.aweme.GeneralLabelStruct;
import com.ss.ugc.aweme.LabelCandidate;
import com.ss.ugc.aweme.LabelContainer;
import com.ss.ugc.aweme.LabelElement;
import com.ss.ugc.aweme.LabelTextInfo;
import com.ss.ugc.aweme.LabelTextStyle;
import com.ss.ugc.aweme.PlayProgressStruct;
import com.ss.ugc.aweme.StaticLabelInfo;
import com.ss.ugc.aweme.StaticLabelStyle;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.util.ArrayList;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.11JM, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C11JM {
    public final List<C1B29> LIZ;
    public final List<C1B29> LIZIZ;
    public final List<C1B29> LIZJ;
    public final List<C1B29> LIZLLL;
    public final List<C1B29> LJ;
    public final List<C1B29> LJFF;
    public final List<C1B29> LJI;

    /* JADX WARN: Multi-variable type inference failed */
    public C11JM() {
        List arrayList = new ArrayList();
        this.LIZ = arrayList;
        List listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(new C1B29() { // from class: X.12Zk
            public String LIZ;

            @Override // X.C1B29
            public final String LIZIZ() {
                return "widget";
            }

            @Override // X.C1B29
            public final Aweme LIZ() {
                if (!TextUtils.isEmpty(this.LIZ)) {
                    return AwemeService.LJIJI().getAwemeById(this.LIZ);
                }
                return null;
            }

            @Override // X.C1B29
            public final boolean LIZJ(String previousPage, String aidList) {
                Intrinsics.checkNotNullParameter(previousPage, "previousPage");
                Intrinsics.checkNotNullParameter(aidList, "aidList");
                this.LIZ = aidList;
                if (TextUtils.equals(previousPage, "micro_end") && !TextUtils.isEmpty(this.LIZ)) {
                    return true;
                }
                if (TextUtils.equals(previousPage, "playlet_push") && !TextUtils.isEmpty(this.LIZ)) {
                    return true;
                }
                return false;
            }
        });
        this.LIZIZ = listMutableListOf;
        List listMutableListOf2 = CollectionsKt__CollectionsKt.mutableListOf(new C1B29() { // from class: X.12Zk
            public String LIZ;

            @Override // X.C1B29
            public final String LIZIZ() {
                return "widget";
            }

            @Override // X.C1B29
            public final Aweme LIZ() {
                if (!TextUtils.isEmpty(this.LIZ)) {
                    return AwemeService.LJIJI().getAwemeById(this.LIZ);
                }
                return null;
            }

            @Override // X.C1B29
            public final boolean LIZJ(String previousPage, String aidList) {
                Intrinsics.checkNotNullParameter(previousPage, "previousPage");
                Intrinsics.checkNotNullParameter(aidList, "aidList");
                this.LIZ = aidList;
                if (TextUtils.equals(previousPage, "micro_end") && !TextUtils.isEmpty(this.LIZ)) {
                    return true;
                }
                if (TextUtils.equals(previousPage, "playlet_push") && !TextUtils.isEmpty(this.LIZ)) {
                    return true;
                }
                return false;
            }
        }, new C1B29() { // from class: X.14dQ
            @Override // X.C1B29
            public final String LIZIZ() {
                return "watch_history";
            }

            public static Keva LIZLLL() {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("playlet_feed_cache_");
                sb.append(AccountProxyService.userService().getCurUserId());
                Keva kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo(StringBuilderCache.release(sb), 1);
                Intrinsics.checkNotNullExpressionValue(kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo, "getRepo(...)");
                return kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo;
            }

            /* JADX WARN: Not initialized variable reg: 5, insn: 0x00a6: MOVE (r7 I:??[OBJECT, ARRAY]) = (r5 I:??[OBJECT, ARRAY]) (LINE:393382), block:B:23:0x00a6 */
            public final Aweme LJ() throws Throwable {
                Closeable closeable;
                FileInputStream fileInputStream;
                String absolutePath = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir(AppContextManager.INSTANCE.getApplicationContext()).getAbsolutePath();
                Closeable closeable2 = null;
                if (absolutePath == null) {
                    return null;
                }
                StringBuilder sb = new StringBuilder();
                sb.append(absolutePath);
                String str = File.separator;
                sb.append(str);
                sb.append("playlet_restore");
                String string = sb.toString();
                StringBuilder sb2 = new StringBuilder();
                sb2.append(string);
                sb2.append(str);
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("playlet_");
                sb3.append(AccountProxyService.userService().getCurUserId());
                sb3.append(".pb");
                sb2.append(StringBuilderCache.release(sb3));
                File file = new File(sb2.toString());
                if (file.isFile()) {
                    try {
                        if (file.exists()) {
                            try {
                                fileInputStream = new FileInputStream(file);
                                try {
                                    Aweme awemeDecode = Aweme.ADAPTER.decode(fileInputStream);
                                    FileUtils.LIZIZ(fileInputStream);
                                    return awemeDecode;
                                } catch (Exception e) {
                                    e = e;
                                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pla2.cen.pre1.PlayletCenterWatchHistoryCache", "gres7pla4", "java/lang/Exception", ProfileManager.VERSION);
                                    ALog.e("PlayletCenterWatchHistoryCache", "getRestorePlaylet: " + e.getMessage());
                                    FileUtils.LIZIZ(fileInputStream);
                                    return null;
                                }
                            } catch (Exception e2) {
                                e = e2;
                                fileInputStream = null;
                            } catch (Throwable th) {
                                th = th;
                                FileUtils.LIZIZ(closeable2);
                                throw th;
                            }
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        closeable2 = closeable;
                    }
                }
                return null;
            }

            @Override // X.C1B29
            public final Aweme LIZ() throws Throwable {
                GeneralLabelStruct generalLabelStruct;
                LabelCandidate[] labelCandidateArr;
                LabelCandidate labelCandidate;
                StaticLabelInfo staticLabelInfo;
                LabelContainer[] labelContainerArr;
                LabelContainer labelContainer;
                LabelElement[] labelElementArr;
                LabelElement labelElement;
                LabelTextInfo labelTextInfo;
                LabelTextStyle labelTextStyle;
                Object objCreateFailure;
                try {
                    Aweme awemeLJ = LJ();
                    if (awemeLJ != null) {
                        long j = LIZLLL().getLong("recently_watching_position", 0L);
                        try {
                            PlayProgressStruct playProgressStruct = new PlayProgressStruct();
                            playProgressStruct.playProgress = j;
                            playProgressStruct.lastModifiedTime = System.currentTimeMillis() / 1000;
                            awemeLJ.playProgress = playProgressStruct;
                            generalLabelStruct = new GeneralLabelStruct();
                            generalLabelStruct.strategy = 1;
                            labelCandidateArr = new LabelCandidate[1];
                            labelCandidate = new LabelCandidate();
                            labelCandidate.businessId = "series_revist";
                            labelCandidate.priority = 12061L;
                            labelCandidate.type = 0;
                            staticLabelInfo = new StaticLabelInfo();
                            StaticLabelStyle staticLabelStyle = new StaticLabelStyle();
                            staticLabelStyle.containerNumber = 1;
                            staticLabelInfo.style = staticLabelStyle;
                            labelContainerArr = new LabelContainer[1];
                            labelContainer = new LabelContainer();
                            labelContainer.id = "series_revist_label";
                            labelContainer.template = 0;
                            ContainerStyle containerStyle = new ContainerStyle();
                            containerStyle.color = "#FFFFFF";
                            containerStyle.transparency = 100;
                            containerStyle.borderRadius = 4;
                            containerStyle.padding = CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{4, 4});
                            containerStyle.height = 20;
                            labelContainer.style = containerStyle;
                            labelElementArr = new LabelElement[1];
                            labelElement = new LabelElement();
                            labelElement.type = 0;
                            labelTextInfo = new LabelTextInfo();
                            labelTextInfo.content = "上次看到本集";
                            labelTextStyle = new LabelTextStyle();
                        } catch (Exception e) {
                            e = e;
                        }
                        try {
                            labelTextStyle.size = 12;
                            labelTextStyle.bold = true;
                            labelTextStyle.fontColor = "#161823";
                            labelTextStyle.maxCharacter = 20;
                            labelTextInfo.style = labelTextStyle;
                            labelElement.text = labelTextInfo;
                            labelElementArr[0] = labelElement;
                            labelContainer.elements = CollectionsKt__CollectionsKt.mutableListOf(labelElementArr);
                            labelContainerArr[0] = labelContainer;
                            staticLabelInfo.containers = CollectionsKt__CollectionsKt.mutableListOf(labelContainerArr);
                            labelCandidate.staticLabel = staticLabelInfo;
                            labelCandidateArr[0] = labelCandidate;
                            generalLabelStruct.candidates = CollectionsKt__CollectionsKt.mutableListOf(labelCandidateArr);
                            awemeLJ.generalLabel = generalLabelStruct;
                            awemeLJ.setExtraInfoModel(null);
                            try {
                                if (TextUtils.isEmpty(awemeLJ.extraInfo)) {
                                    objCreateFailure = new JSONObject();
                                } else {
                                    objCreateFailure = new JSONObject(awemeLJ.extraInfo);
                                }
                                Result.m1866constructorimpl(objCreateFailure);
                            } catch (Throwable th) {
                                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pla2.cen.pre1.PlayletCenterWatchHistoryCache", "returnCache", "java/lang/Throwable", ProfileManager.VERSION);
                                objCreateFailure = ResultKt.createFailure(th);
                                Result.m1866constructorimpl(objCreateFailure);
                            }
                            JSONObject jSONObject = new JSONObject();
                            if (Result.m1872isFailureimpl(objCreateFailure)) {
                                objCreateFailure = jSONObject;
                            }
                            ((JSONObject) objCreateFailure).put("series_tab_insert_type", "this_episode");
                            awemeLJ.extraInfo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString((JSONObject) objCreateFailure);
                            return awemeLJ;
                        } catch (Exception e2) {
                            e = e2;
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pla2.cen.pre1.PlayletCenterWatchHistoryCache", "returnCache", "java/lang/Exception", ProfileManager.VERSION);
                            ALog.e("PlayletCenterWatchHistoryCache", "loadCache: " + e.getMessage());
                            return awemeLJ;
                        }
                    }
                } catch (Exception e3) {
                    CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.pla2.cen.pre1.PlayletCenterWatchHistoryCache", "returnCache", "java/lang/Exception", ProfileManager.VERSION);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("initCache: ");
                    sb.append(e3.getMessage());
                    ALog.e("PlayletCenterWatchHistoryCache", StringBuilderCache.release(sb));
                }
                return null;
            }

            @Override // X.C1B29
            public final boolean LIZJ(String previousPage, String aidList) {
                Intrinsics.checkNotNullParameter(previousPage, "previousPage");
                Intrinsics.checkNotNullParameter(aidList, "aidList");
                if (!TextUtils.isEmpty(aidList) || !AccountProxyService.userService().isLogin()) {
                    return false;
                }
                if (System.currentTimeMillis() >= LIZLLL().getLong("recently_watching_data_expire_time", 0L)) {
                    return false;
                }
                return true;
            }
        });
        this.LIZJ = listMutableListOf2;
        List listMutableListOf3 = CollectionsKt__CollectionsKt.mutableListOf(new C1B29() { // from class: X.12Zk
            public String LIZ;

            @Override // X.C1B29
            public final String LIZIZ() {
                return "widget";
            }

            @Override // X.C1B29
            public final Aweme LIZ() {
                if (!TextUtils.isEmpty(this.LIZ)) {
                    return AwemeService.LJIJI().getAwemeById(this.LIZ);
                }
                return null;
            }

            @Override // X.C1B29
            public final boolean LIZJ(String previousPage, String aidList) {
                Intrinsics.checkNotNullParameter(previousPage, "previousPage");
                Intrinsics.checkNotNullParameter(aidList, "aidList");
                this.LIZ = aidList;
                if (TextUtils.equals(previousPage, "micro_end") && !TextUtils.isEmpty(this.LIZ)) {
                    return true;
                }
                if (TextUtils.equals(previousPage, "playlet_push") && !TextUtils.isEmpty(this.LIZ)) {
                    return true;
                }
                return false;
            }
        }, new C1B29() { // from class: X.0iHW
            @Override // X.C1B29
            public final String LIZIZ() {
                return "high_digg";
            }

            @Override // X.C1B29
            public final Aweme LIZ() {
                try {
                    return LIZLLL();
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pla2.cen.pre1.PlayletCenterHighDiggCache", "returnCache", "java/lang/Exception", ProfileManager.VERSION);
                    ALog.e("PlayletCenterHighDiggCache", O.C("initCache: ", e.getMessage()));
                    return null;
                }
            }

            public final Aweme LIZLLL() throws Throwable {
                FileInputStream fileInputStream;
                String absolutePath = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir(AppContextManager.INSTANCE.getApplicationContext()).getAbsolutePath();
                FileInputStream fileInputStream2 = null;
                if (absolutePath == null) {
                    return null;
                }
                new StringBuilder();
                String str = File.separator;
                String strC = O.C(absolutePath, str, "playlet_high_digg_restore");
                new StringBuilder();
                File file = new File(O.C(strC, str, PlayletCenterHighDiggUtils.LIZIZ()));
                if (!file.isFile() || !file.exists()) {
                    return null;
                }
                try {
                    fileInputStream = new FileInputStream(file);
                    try {
                        try {
                            Aweme awemeDecode = Aweme.ADAPTER.decode(fileInputStream);
                            FileUtils.LIZIZ(fileInputStream);
                            return awemeDecode;
                        } catch (Exception e) {
                            e = e;
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pla2.cen.pre1.PlayletCenterHighDiggCache", "gres7pla4", "java/lang/Exception", ProfileManager.VERSION);
                            ALog.e("PlayletCenterHighDiggCache", O.C("getRestorePlaylet: ", e.getMessage()));
                            FileUtils.LIZIZ(fileInputStream);
                            return null;
                        }
                    } catch (Throwable th) {
                        th = th;
                        fileInputStream2 = fileInputStream;
                        FileUtils.LIZIZ(fileInputStream2);
                        throw th;
                    }
                } catch (Exception e2) {
                    e = e2;
                    fileInputStream = null;
                } catch (Throwable th2) {
                    th = th2;
                    FileUtils.LIZIZ(fileInputStream2);
                    throw th;
                }
            }

            @Override // X.C1B29
            public final boolean LIZJ(String previousPage, String aidList) {
                Intrinsics.checkNotNullParameter(previousPage, "previousPage");
                Intrinsics.checkNotNullParameter(aidList, "aidList");
                if (!TextUtils.isEmpty(aidList) || !AccountProxyService.userService().isLogin()) {
                    return false;
                }
                if (System.currentTimeMillis() >= PlayletCenterHighDiggUtils.LIZ().getLong("high_digg_data_expire_time", 0L)) {
                    return false;
                }
                return true;
            }
        });
        this.LIZLLL = listMutableListOf3;
        List listMutableListOf4 = CollectionsKt__CollectionsKt.mutableListOf(new C1B29() { // from class: X.12Zk
            public String LIZ;

            @Override // X.C1B29
            public final String LIZIZ() {
                return "widget";
            }

            @Override // X.C1B29
            public final Aweme LIZ() {
                if (!TextUtils.isEmpty(this.LIZ)) {
                    return AwemeService.LJIJI().getAwemeById(this.LIZ);
                }
                return null;
            }

            @Override // X.C1B29
            public final boolean LIZJ(String previousPage, String aidList) {
                Intrinsics.checkNotNullParameter(previousPage, "previousPage");
                Intrinsics.checkNotNullParameter(aidList, "aidList");
                this.LIZ = aidList;
                if (TextUtils.equals(previousPage, "micro_end") && !TextUtils.isEmpty(this.LIZ)) {
                    return true;
                }
                if (TextUtils.equals(previousPage, "playlet_push") && !TextUtils.isEmpty(this.LIZ)) {
                    return true;
                }
                return false;
            }
        }, new C1B29() { // from class: X.14dQ
            @Override // X.C1B29
            public final String LIZIZ() {
                return "watch_history";
            }

            public static Keva LIZLLL() {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("playlet_feed_cache_");
                sb.append(AccountProxyService.userService().getCurUserId());
                Keva kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo(StringBuilderCache.release(sb), 1);
                Intrinsics.checkNotNullExpressionValue(kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo, "getRepo(...)");
                return kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo;
            }

            /* JADX WARN: Not initialized variable reg: 5, insn: 0x00a6: MOVE (r7 I:??[OBJECT, ARRAY]) = (r5 I:??[OBJECT, ARRAY]) (LINE:393382), block:B:23:0x00a6 */
            public final Aweme LJ() throws Throwable {
                Closeable closeable;
                FileInputStream fileInputStream;
                String absolutePath = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir(AppContextManager.INSTANCE.getApplicationContext()).getAbsolutePath();
                Closeable closeable2 = null;
                if (absolutePath == null) {
                    return null;
                }
                StringBuilder sb = new StringBuilder();
                sb.append(absolutePath);
                String str = File.separator;
                sb.append(str);
                sb.append("playlet_restore");
                String string = sb.toString();
                StringBuilder sb2 = new StringBuilder();
                sb2.append(string);
                sb2.append(str);
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("playlet_");
                sb3.append(AccountProxyService.userService().getCurUserId());
                sb3.append(".pb");
                sb2.append(StringBuilderCache.release(sb3));
                File file = new File(sb2.toString());
                if (file.isFile()) {
                    try {
                        if (file.exists()) {
                            try {
                                fileInputStream = new FileInputStream(file);
                                try {
                                    Aweme awemeDecode = Aweme.ADAPTER.decode(fileInputStream);
                                    FileUtils.LIZIZ(fileInputStream);
                                    return awemeDecode;
                                } catch (Exception e) {
                                    e = e;
                                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pla2.cen.pre1.PlayletCenterWatchHistoryCache", "gres7pla4", "java/lang/Exception", ProfileManager.VERSION);
                                    ALog.e("PlayletCenterWatchHistoryCache", "getRestorePlaylet: " + e.getMessage());
                                    FileUtils.LIZIZ(fileInputStream);
                                    return null;
                                }
                            } catch (Exception e2) {
                                e = e2;
                                fileInputStream = null;
                            } catch (Throwable th) {
                                th = th;
                                FileUtils.LIZIZ(closeable2);
                                throw th;
                            }
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        closeable2 = closeable;
                    }
                }
                return null;
            }

            @Override // X.C1B29
            public final Aweme LIZ() throws Throwable {
                GeneralLabelStruct generalLabelStruct;
                LabelCandidate[] labelCandidateArr;
                LabelCandidate labelCandidate;
                StaticLabelInfo staticLabelInfo;
                LabelContainer[] labelContainerArr;
                LabelContainer labelContainer;
                LabelElement[] labelElementArr;
                LabelElement labelElement;
                LabelTextInfo labelTextInfo;
                LabelTextStyle labelTextStyle;
                Object objCreateFailure;
                try {
                    Aweme awemeLJ = LJ();
                    if (awemeLJ != null) {
                        long j = LIZLLL().getLong("recently_watching_position", 0L);
                        try {
                            PlayProgressStruct playProgressStruct = new PlayProgressStruct();
                            playProgressStruct.playProgress = j;
                            playProgressStruct.lastModifiedTime = System.currentTimeMillis() / 1000;
                            awemeLJ.playProgress = playProgressStruct;
                            generalLabelStruct = new GeneralLabelStruct();
                            generalLabelStruct.strategy = 1;
                            labelCandidateArr = new LabelCandidate[1];
                            labelCandidate = new LabelCandidate();
                            labelCandidate.businessId = "series_revist";
                            labelCandidate.priority = 12061L;
                            labelCandidate.type = 0;
                            staticLabelInfo = new StaticLabelInfo();
                            StaticLabelStyle staticLabelStyle = new StaticLabelStyle();
                            staticLabelStyle.containerNumber = 1;
                            staticLabelInfo.style = staticLabelStyle;
                            labelContainerArr = new LabelContainer[1];
                            labelContainer = new LabelContainer();
                            labelContainer.id = "series_revist_label";
                            labelContainer.template = 0;
                            ContainerStyle containerStyle = new ContainerStyle();
                            containerStyle.color = "#FFFFFF";
                            containerStyle.transparency = 100;
                            containerStyle.borderRadius = 4;
                            containerStyle.padding = CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{4, 4});
                            containerStyle.height = 20;
                            labelContainer.style = containerStyle;
                            labelElementArr = new LabelElement[1];
                            labelElement = new LabelElement();
                            labelElement.type = 0;
                            labelTextInfo = new LabelTextInfo();
                            labelTextInfo.content = "上次看到本集";
                            labelTextStyle = new LabelTextStyle();
                        } catch (Exception e) {
                            e = e;
                        }
                        try {
                            labelTextStyle.size = 12;
                            labelTextStyle.bold = true;
                            labelTextStyle.fontColor = "#161823";
                            labelTextStyle.maxCharacter = 20;
                            labelTextInfo.style = labelTextStyle;
                            labelElement.text = labelTextInfo;
                            labelElementArr[0] = labelElement;
                            labelContainer.elements = CollectionsKt__CollectionsKt.mutableListOf(labelElementArr);
                            labelContainerArr[0] = labelContainer;
                            staticLabelInfo.containers = CollectionsKt__CollectionsKt.mutableListOf(labelContainerArr);
                            labelCandidate.staticLabel = staticLabelInfo;
                            labelCandidateArr[0] = labelCandidate;
                            generalLabelStruct.candidates = CollectionsKt__CollectionsKt.mutableListOf(labelCandidateArr);
                            awemeLJ.generalLabel = generalLabelStruct;
                            awemeLJ.setExtraInfoModel(null);
                            try {
                                if (TextUtils.isEmpty(awemeLJ.extraInfo)) {
                                    objCreateFailure = new JSONObject();
                                } else {
                                    objCreateFailure = new JSONObject(awemeLJ.extraInfo);
                                }
                                Result.m1866constructorimpl(objCreateFailure);
                            } catch (Throwable th) {
                                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pla2.cen.pre1.PlayletCenterWatchHistoryCache", "returnCache", "java/lang/Throwable", ProfileManager.VERSION);
                                objCreateFailure = ResultKt.createFailure(th);
                                Result.m1866constructorimpl(objCreateFailure);
                            }
                            JSONObject jSONObject = new JSONObject();
                            if (Result.m1872isFailureimpl(objCreateFailure)) {
                                objCreateFailure = jSONObject;
                            }
                            ((JSONObject) objCreateFailure).put("series_tab_insert_type", "this_episode");
                            awemeLJ.extraInfo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString((JSONObject) objCreateFailure);
                            return awemeLJ;
                        } catch (Exception e2) {
                            e = e2;
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pla2.cen.pre1.PlayletCenterWatchHistoryCache", "returnCache", "java/lang/Exception", ProfileManager.VERSION);
                            ALog.e("PlayletCenterWatchHistoryCache", "loadCache: " + e.getMessage());
                            return awemeLJ;
                        }
                    }
                } catch (Exception e3) {
                    CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.pla2.cen.pre1.PlayletCenterWatchHistoryCache", "returnCache", "java/lang/Exception", ProfileManager.VERSION);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("initCache: ");
                    sb.append(e3.getMessage());
                    ALog.e("PlayletCenterWatchHistoryCache", StringBuilderCache.release(sb));
                }
                return null;
            }

            @Override // X.C1B29
            public final boolean LIZJ(String previousPage, String aidList) {
                Intrinsics.checkNotNullParameter(previousPage, "previousPage");
                Intrinsics.checkNotNullParameter(aidList, "aidList");
                if (!TextUtils.isEmpty(aidList) || !AccountProxyService.userService().isLogin()) {
                    return false;
                }
                if (System.currentTimeMillis() >= LIZLLL().getLong("recently_watching_data_expire_time", 0L)) {
                    return false;
                }
                return true;
            }
        }, new C1B29() { // from class: X.0iHW
            @Override // X.C1B29
            public final String LIZIZ() {
                return "high_digg";
            }

            @Override // X.C1B29
            public final Aweme LIZ() {
                try {
                    return LIZLLL();
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pla2.cen.pre1.PlayletCenterHighDiggCache", "returnCache", "java/lang/Exception", ProfileManager.VERSION);
                    ALog.e("PlayletCenterHighDiggCache", O.C("initCache: ", e.getMessage()));
                    return null;
                }
            }

            public final Aweme LIZLLL() throws Throwable {
                FileInputStream fileInputStream;
                String absolutePath = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir(AppContextManager.INSTANCE.getApplicationContext()).getAbsolutePath();
                FileInputStream fileInputStream2 = null;
                if (absolutePath == null) {
                    return null;
                }
                new StringBuilder();
                String str = File.separator;
                String strC = O.C(absolutePath, str, "playlet_high_digg_restore");
                new StringBuilder();
                File file = new File(O.C(strC, str, PlayletCenterHighDiggUtils.LIZIZ()));
                if (!file.isFile() || !file.exists()) {
                    return null;
                }
                try {
                    fileInputStream = new FileInputStream(file);
                    try {
                        try {
                            Aweme awemeDecode = Aweme.ADAPTER.decode(fileInputStream);
                            FileUtils.LIZIZ(fileInputStream);
                            return awemeDecode;
                        } catch (Exception e) {
                            e = e;
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pla2.cen.pre1.PlayletCenterHighDiggCache", "gres7pla4", "java/lang/Exception", ProfileManager.VERSION);
                            ALog.e("PlayletCenterHighDiggCache", O.C("getRestorePlaylet: ", e.getMessage()));
                            FileUtils.LIZIZ(fileInputStream);
                            return null;
                        }
                    } catch (Throwable th) {
                        th = th;
                        fileInputStream2 = fileInputStream;
                        FileUtils.LIZIZ(fileInputStream2);
                        throw th;
                    }
                } catch (Exception e2) {
                    e = e2;
                    fileInputStream = null;
                } catch (Throwable th2) {
                    th = th2;
                    FileUtils.LIZIZ(fileInputStream2);
                    throw th;
                }
            }

            @Override // X.C1B29
            public final boolean LIZJ(String previousPage, String aidList) {
                Intrinsics.checkNotNullParameter(previousPage, "previousPage");
                Intrinsics.checkNotNullParameter(aidList, "aidList");
                if (!TextUtils.isEmpty(aidList) || !AccountProxyService.userService().isLogin()) {
                    return false;
                }
                if (System.currentTimeMillis() >= PlayletCenterHighDiggUtils.LIZ().getLong("high_digg_data_expire_time", 0L)) {
                    return false;
                }
                return true;
            }
        });
        this.LJ = listMutableListOf4;
        List listMutableListOf5 = CollectionsKt__CollectionsKt.mutableListOf(new C1B29() { // from class: X.12Zk
            public String LIZ;

            @Override // X.C1B29
            public final String LIZIZ() {
                return "widget";
            }

            @Override // X.C1B29
            public final Aweme LIZ() {
                if (!TextUtils.isEmpty(this.LIZ)) {
                    return AwemeService.LJIJI().getAwemeById(this.LIZ);
                }
                return null;
            }

            @Override // X.C1B29
            public final boolean LIZJ(String previousPage, String aidList) {
                Intrinsics.checkNotNullParameter(previousPage, "previousPage");
                Intrinsics.checkNotNullParameter(aidList, "aidList");
                this.LIZ = aidList;
                if (TextUtils.equals(previousPage, "micro_end") && !TextUtils.isEmpty(this.LIZ)) {
                    return true;
                }
                if (TextUtils.equals(previousPage, "playlet_push") && !TextUtils.isEmpty(this.LIZ)) {
                    return true;
                }
                return false;
            }
        }, new C1B29() { // from class: X.0iHW
            @Override // X.C1B29
            public final String LIZIZ() {
                return "high_digg";
            }

            @Override // X.C1B29
            public final Aweme LIZ() {
                try {
                    return LIZLLL();
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pla2.cen.pre1.PlayletCenterHighDiggCache", "returnCache", "java/lang/Exception", ProfileManager.VERSION);
                    ALog.e("PlayletCenterHighDiggCache", O.C("initCache: ", e.getMessage()));
                    return null;
                }
            }

            public final Aweme LIZLLL() throws Throwable {
                FileInputStream fileInputStream;
                String absolutePath = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir(AppContextManager.INSTANCE.getApplicationContext()).getAbsolutePath();
                FileInputStream fileInputStream2 = null;
                if (absolutePath == null) {
                    return null;
                }
                new StringBuilder();
                String str = File.separator;
                String strC = O.C(absolutePath, str, "playlet_high_digg_restore");
                new StringBuilder();
                File file = new File(O.C(strC, str, PlayletCenterHighDiggUtils.LIZIZ()));
                if (!file.isFile() || !file.exists()) {
                    return null;
                }
                try {
                    fileInputStream = new FileInputStream(file);
                    try {
                        try {
                            Aweme awemeDecode = Aweme.ADAPTER.decode(fileInputStream);
                            FileUtils.LIZIZ(fileInputStream);
                            return awemeDecode;
                        } catch (Exception e) {
                            e = e;
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pla2.cen.pre1.PlayletCenterHighDiggCache", "gres7pla4", "java/lang/Exception", ProfileManager.VERSION);
                            ALog.e("PlayletCenterHighDiggCache", O.C("getRestorePlaylet: ", e.getMessage()));
                            FileUtils.LIZIZ(fileInputStream);
                            return null;
                        }
                    } catch (Throwable th) {
                        th = th;
                        fileInputStream2 = fileInputStream;
                        FileUtils.LIZIZ(fileInputStream2);
                        throw th;
                    }
                } catch (Exception e2) {
                    e = e2;
                    fileInputStream = null;
                } catch (Throwable th2) {
                    th = th2;
                    FileUtils.LIZIZ(fileInputStream2);
                    throw th;
                }
            }

            @Override // X.C1B29
            public final boolean LIZJ(String previousPage, String aidList) {
                Intrinsics.checkNotNullParameter(previousPage, "previousPage");
                Intrinsics.checkNotNullParameter(aidList, "aidList");
                if (!TextUtils.isEmpty(aidList) || !AccountProxyService.userService().isLogin()) {
                    return false;
                }
                if (System.currentTimeMillis() >= PlayletCenterHighDiggUtils.LIZ().getLong("high_digg_data_expire_time", 0L)) {
                    return false;
                }
                return true;
            }
        }, new C1B29() { // from class: X.14dQ
            @Override // X.C1B29
            public final String LIZIZ() {
                return "watch_history";
            }

            public static Keva LIZLLL() {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("playlet_feed_cache_");
                sb.append(AccountProxyService.userService().getCurUserId());
                Keva kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo(StringBuilderCache.release(sb), 1);
                Intrinsics.checkNotNullExpressionValue(kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo, "getRepo(...)");
                return kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo;
            }

            /* JADX WARN: Not initialized variable reg: 5, insn: 0x00a6: MOVE (r7 I:??[OBJECT, ARRAY]) = (r5 I:??[OBJECT, ARRAY]) (LINE:393382), block:B:23:0x00a6 */
            public final Aweme LJ() throws Throwable {
                Closeable closeable;
                FileInputStream fileInputStream;
                String absolutePath = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir(AppContextManager.INSTANCE.getApplicationContext()).getAbsolutePath();
                Closeable closeable2 = null;
                if (absolutePath == null) {
                    return null;
                }
                StringBuilder sb = new StringBuilder();
                sb.append(absolutePath);
                String str = File.separator;
                sb.append(str);
                sb.append("playlet_restore");
                String string = sb.toString();
                StringBuilder sb2 = new StringBuilder();
                sb2.append(string);
                sb2.append(str);
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("playlet_");
                sb3.append(AccountProxyService.userService().getCurUserId());
                sb3.append(".pb");
                sb2.append(StringBuilderCache.release(sb3));
                File file = new File(sb2.toString());
                if (file.isFile()) {
                    try {
                        if (file.exists()) {
                            try {
                                fileInputStream = new FileInputStream(file);
                                try {
                                    Aweme awemeDecode = Aweme.ADAPTER.decode(fileInputStream);
                                    FileUtils.LIZIZ(fileInputStream);
                                    return awemeDecode;
                                } catch (Exception e) {
                                    e = e;
                                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pla2.cen.pre1.PlayletCenterWatchHistoryCache", "gres7pla4", "java/lang/Exception", ProfileManager.VERSION);
                                    ALog.e("PlayletCenterWatchHistoryCache", "getRestorePlaylet: " + e.getMessage());
                                    FileUtils.LIZIZ(fileInputStream);
                                    return null;
                                }
                            } catch (Exception e2) {
                                e = e2;
                                fileInputStream = null;
                            } catch (Throwable th) {
                                th = th;
                                FileUtils.LIZIZ(closeable2);
                                throw th;
                            }
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        closeable2 = closeable;
                    }
                }
                return null;
            }

            @Override // X.C1B29
            public final Aweme LIZ() throws Throwable {
                GeneralLabelStruct generalLabelStruct;
                LabelCandidate[] labelCandidateArr;
                LabelCandidate labelCandidate;
                StaticLabelInfo staticLabelInfo;
                LabelContainer[] labelContainerArr;
                LabelContainer labelContainer;
                LabelElement[] labelElementArr;
                LabelElement labelElement;
                LabelTextInfo labelTextInfo;
                LabelTextStyle labelTextStyle;
                Object objCreateFailure;
                try {
                    Aweme awemeLJ = LJ();
                    if (awemeLJ != null) {
                        long j = LIZLLL().getLong("recently_watching_position", 0L);
                        try {
                            PlayProgressStruct playProgressStruct = new PlayProgressStruct();
                            playProgressStruct.playProgress = j;
                            playProgressStruct.lastModifiedTime = System.currentTimeMillis() / 1000;
                            awemeLJ.playProgress = playProgressStruct;
                            generalLabelStruct = new GeneralLabelStruct();
                            generalLabelStruct.strategy = 1;
                            labelCandidateArr = new LabelCandidate[1];
                            labelCandidate = new LabelCandidate();
                            labelCandidate.businessId = "series_revist";
                            labelCandidate.priority = 12061L;
                            labelCandidate.type = 0;
                            staticLabelInfo = new StaticLabelInfo();
                            StaticLabelStyle staticLabelStyle = new StaticLabelStyle();
                            staticLabelStyle.containerNumber = 1;
                            staticLabelInfo.style = staticLabelStyle;
                            labelContainerArr = new LabelContainer[1];
                            labelContainer = new LabelContainer();
                            labelContainer.id = "series_revist_label";
                            labelContainer.template = 0;
                            ContainerStyle containerStyle = new ContainerStyle();
                            containerStyle.color = "#FFFFFF";
                            containerStyle.transparency = 100;
                            containerStyle.borderRadius = 4;
                            containerStyle.padding = CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{4, 4});
                            containerStyle.height = 20;
                            labelContainer.style = containerStyle;
                            labelElementArr = new LabelElement[1];
                            labelElement = new LabelElement();
                            labelElement.type = 0;
                            labelTextInfo = new LabelTextInfo();
                            labelTextInfo.content = "上次看到本集";
                            labelTextStyle = new LabelTextStyle();
                        } catch (Exception e) {
                            e = e;
                        }
                        try {
                            labelTextStyle.size = 12;
                            labelTextStyle.bold = true;
                            labelTextStyle.fontColor = "#161823";
                            labelTextStyle.maxCharacter = 20;
                            labelTextInfo.style = labelTextStyle;
                            labelElement.text = labelTextInfo;
                            labelElementArr[0] = labelElement;
                            labelContainer.elements = CollectionsKt__CollectionsKt.mutableListOf(labelElementArr);
                            labelContainerArr[0] = labelContainer;
                            staticLabelInfo.containers = CollectionsKt__CollectionsKt.mutableListOf(labelContainerArr);
                            labelCandidate.staticLabel = staticLabelInfo;
                            labelCandidateArr[0] = labelCandidate;
                            generalLabelStruct.candidates = CollectionsKt__CollectionsKt.mutableListOf(labelCandidateArr);
                            awemeLJ.generalLabel = generalLabelStruct;
                            awemeLJ.setExtraInfoModel(null);
                            try {
                                if (TextUtils.isEmpty(awemeLJ.extraInfo)) {
                                    objCreateFailure = new JSONObject();
                                } else {
                                    objCreateFailure = new JSONObject(awemeLJ.extraInfo);
                                }
                                Result.m1866constructorimpl(objCreateFailure);
                            } catch (Throwable th) {
                                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pla2.cen.pre1.PlayletCenterWatchHistoryCache", "returnCache", "java/lang/Throwable", ProfileManager.VERSION);
                                objCreateFailure = ResultKt.createFailure(th);
                                Result.m1866constructorimpl(objCreateFailure);
                            }
                            JSONObject jSONObject = new JSONObject();
                            if (Result.m1872isFailureimpl(objCreateFailure)) {
                                objCreateFailure = jSONObject;
                            }
                            ((JSONObject) objCreateFailure).put("series_tab_insert_type", "this_episode");
                            awemeLJ.extraInfo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString((JSONObject) objCreateFailure);
                            return awemeLJ;
                        } catch (Exception e2) {
                            e = e2;
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pla2.cen.pre1.PlayletCenterWatchHistoryCache", "returnCache", "java/lang/Exception", ProfileManager.VERSION);
                            ALog.e("PlayletCenterWatchHistoryCache", "loadCache: " + e.getMessage());
                            return awemeLJ;
                        }
                    }
                } catch (Exception e3) {
                    CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.pla2.cen.pre1.PlayletCenterWatchHistoryCache", "returnCache", "java/lang/Exception", ProfileManager.VERSION);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("initCache: ");
                    sb.append(e3.getMessage());
                    ALog.e("PlayletCenterWatchHistoryCache", StringBuilderCache.release(sb));
                }
                return null;
            }

            @Override // X.C1B29
            public final boolean LIZJ(String previousPage, String aidList) {
                Intrinsics.checkNotNullParameter(previousPage, "previousPage");
                Intrinsics.checkNotNullParameter(aidList, "aidList");
                if (!TextUtils.isEmpty(aidList) || !AccountProxyService.userService().isLogin()) {
                    return false;
                }
                if (System.currentTimeMillis() >= LIZLLL().getLong("recently_watching_data_expire_time", 0L)) {
                    return false;
                }
                return true;
            }
        });
        this.LJFF = listMutableListOf5;
        this.LJI = arrayList;
        if (PlayletCenterCacheStrategyExp.LIZ() == 1) {
            arrayList = listMutableListOf;
        } else if (PlayletCenterCacheStrategyExp.LIZ() == 2) {
            arrayList = listMutableListOf2;
        } else if (PlayletCenterCacheStrategyExp.LIZ() == 3) {
            arrayList = listMutableListOf3;
        } else if (PlayletCenterCacheStrategyExp.LIZ() == 4) {
            arrayList = listMutableListOf4;
        } else if (PlayletCenterCacheStrategyExp.LIZ() == 5) {
            arrayList = listMutableListOf5;
        }
        this.LJI = arrayList;
    }
}
