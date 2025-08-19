package X;

import Y.ARunnableS353S0100000_17;
import android.app.Application;
import android.content.Context;
import android.text.TextUtils;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.google.common.util.concurrent.Futures;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.beauty.BeautyInfoBuriedPoint;
import com.ss.android.ugc.aweme.feed.service.CommonFeedService;
import com.ss.android.ugc.aweme.ktv.KtvAudioParam;
import com.ss.android.ugc.aweme.ktv.KtvRecordParam;
import com.ss.android.ugc.aweme.property.BeautyArchitectureTransformation;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.publish.IShortVideoFutureDelegate;
import com.ss.android.ugc.aweme.shortvideo.AVUploadMiscInfoStruct;
import com.ss.android.ugc.aweme.shortvideo.SynthetiseResult;
import com.ss.android.ugc.aweme.shortvideo.beauty.BeautifySegmentInfo;
import com.ss.android.ugc.aweme.shortvideo.beauty.EditBeautifySegmentInfo;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.edit.infosticker.interact.InteractTrackPage;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackDataReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.infini.utils.checker.handler.LinkHashMapWrapper;
import com.ss.android.ugc.aweme.shortvideo.mob.dataadapter.provider.EditModelDataProvider;
import com.ss.android.ugc.aweme.shortvideo.mob.dataadapter.provider.InfiniCreationDataProvider;
import com.ss.android.ugc.aweme.shortvideo.model.VideoCreation;
import com.ss.android.ugc.aweme.shortvideo.network.factory.CreativeNetworkFactory;
import com.ss.android.ugc.aweme.shortvideo.scheduledpublish.ScheduledPublishHelper;
import com.ss.android.ugc.aweme.sticker.data.CreateAnchorInfo;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import com.ss.android.ugc.aweme.tools.biz.render.InfiniPackMode;
import com.ss.android.ugc.aweme.tools.draft.service.DraftMobService;
import com.ss.android.ugc.aweme.tools.extract.UploadFrameMonitorHelper;
import com.ss.android.ugc.aweme.wavepublish.infini.utils.ImageUtilsKt;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.ugc.aweme.ImageAlbumMusicInfo;
import com.ss.ugc.aweme.creative.UploadSaveModel;
import com.xiaomi.mipush.sdk.Constants;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ThreadFactory;
import kotlin.io.FilesKt__UtilsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0TFz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C748080TFz implements IShortVideoFutureDelegate {
    public static final ArrayList<Integer> LIZIZ = new ArrayList<>(Arrays.asList(106, 107, 108, 110, 146, 151, 153, 155));
    public static final ExecutorService LIZJ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadExecutor(new ThreadFactory() { // from class: X.0Gxb
        @Override // java.util.concurrent.ThreadFactory
        public final Thread newThread(Runnable runnable) {
            TransmitThread transmitThread = new TransmitThread(runnable);
            ThreadMethodProxy.setName(transmitThread, "sdk-synthetise");
            return transmitThread;
        }
    });
    public final List<CreateAnchorInfo> LIZ = new ArrayList();

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:1002:0x1e4a  */
    /* JADX WARN: Removed duplicated region for block: B:1005:0x1e6a  */
    /* JADX WARN: Removed duplicated region for block: B:1008:0x1e7d  */
    /* JADX WARN: Removed duplicated region for block: B:1011:0x1e96  */
    /* JADX WARN: Removed duplicated region for block: B:1014:0x1eb7  */
    /* JADX WARN: Removed duplicated region for block: B:1019:0x1edf  */
    /* JADX WARN: Removed duplicated region for block: B:1032:0x1f30  */
    /* JADX WARN: Removed duplicated region for block: B:1038:0x1f4b  */
    /* JADX WARN: Removed duplicated region for block: B:1043:0x1f6d  */
    /* JADX WARN: Removed duplicated region for block: B:1053:0x1fa9  */
    /* JADX WARN: Removed duplicated region for block: B:1057:0x1fb2  */
    /* JADX WARN: Removed duplicated region for block: B:1060:0x1fbf  */
    /* JADX WARN: Removed duplicated region for block: B:1065:0x1fea A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:1069:0x1ff7  */
    /* JADX WARN: Removed duplicated region for block: B:1075:0x2011  */
    /* JADX WARN: Removed duplicated region for block: B:1080:0x2026  */
    /* JADX WARN: Removed duplicated region for block: B:1084:0x203b  */
    /* JADX WARN: Removed duplicated region for block: B:1089:0x207d  */
    /* JADX WARN: Removed duplicated region for block: B:1091:0x2087  */
    /* JADX WARN: Removed duplicated region for block: B:1092:0x208a  */
    /* JADX WARN: Removed duplicated region for block: B:1115:0x1825 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:1149:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:621:0x1403  */
    /* JADX WARN: Removed duplicated region for block: B:624:0x1416  */
    /* JADX WARN: Removed duplicated region for block: B:627:0x1429  */
    /* JADX WARN: Removed duplicated region for block: B:637:0x145f  */
    /* JADX WARN: Removed duplicated region for block: B:640:0x1483  */
    /* JADX WARN: Removed duplicated region for block: B:643:0x1492  */
    /* JADX WARN: Removed duplicated region for block: B:646:0x14a1  */
    /* JADX WARN: Removed duplicated region for block: B:649:0x14ad  */
    /* JADX WARN: Removed duplicated region for block: B:652:0x14bd  */
    /* JADX WARN: Removed duplicated region for block: B:655:0x14c8  */
    /* JADX WARN: Removed duplicated region for block: B:658:0x14e9  */
    /* JADX WARN: Removed duplicated region for block: B:668:0x1544  */
    /* JADX WARN: Removed duplicated region for block: B:671:0x1558  */
    /* JADX WARN: Removed duplicated region for block: B:674:0x1568  */
    /* JADX WARN: Removed duplicated region for block: B:687:0x1592  */
    /* JADX WARN: Removed duplicated region for block: B:690:0x159e  */
    /* JADX WARN: Removed duplicated region for block: B:693:0x15ab  */
    /* JADX WARN: Removed duplicated region for block: B:696:0x15b7  */
    /* JADX WARN: Removed duplicated region for block: B:709:0x1608  */
    /* JADX WARN: Removed duplicated region for block: B:717:0x1630  */
    /* JADX WARN: Removed duplicated region for block: B:720:0x1640  */
    /* JADX WARN: Removed duplicated region for block: B:736:0x169e  */
    /* JADX WARN: Removed duplicated region for block: B:739:0x16b2  */
    /* JADX WARN: Removed duplicated region for block: B:742:0x16c8  */
    /* JADX WARN: Removed duplicated region for block: B:748:0x1715  */
    /* JADX WARN: Removed duplicated region for block: B:751:0x171d  */
    /* JADX WARN: Removed duplicated region for block: B:754:0x1734  */
    /* JADX WARN: Removed duplicated region for block: B:771:0x17d9  */
    /* JADX WARN: Removed duplicated region for block: B:772:0x17dc  */
    /* JADX WARN: Removed duplicated region for block: B:774:0x17f8  */
    /* JADX WARN: Removed duplicated region for block: B:775:0x17ff  */
    /* JADX WARN: Removed duplicated region for block: B:776:0x1818  */
    /* JADX WARN: Removed duplicated region for block: B:777:0x181b  */
    /* JADX WARN: Removed duplicated region for block: B:778:0x1822  */
    /* JADX WARN: Removed duplicated region for block: B:787:0x1866  */
    /* JADX WARN: Removed duplicated region for block: B:788:0x1869  */
    /* JADX WARN: Removed duplicated region for block: B:789:0x186c  */
    /* JADX WARN: Removed duplicated region for block: B:790:0x186f  */
    /* JADX WARN: Removed duplicated region for block: B:791:0x1872  */
    /* JADX WARN: Removed duplicated region for block: B:799:0x18a0  */
    /* JADX WARN: Removed duplicated region for block: B:806:0x18cb  */
    /* JADX WARN: Removed duplicated region for block: B:825:0x198d  */
    /* JADX WARN: Removed duplicated region for block: B:830:0x19c0  */
    /* JADX WARN: Removed duplicated region for block: B:833:0x19d3  */
    /* JADX WARN: Removed duplicated region for block: B:843:0x19f5  */
    /* JADX WARN: Removed duplicated region for block: B:848:0x1a06  */
    /* JADX WARN: Removed duplicated region for block: B:851:0x1a11  */
    /* JADX WARN: Removed duplicated region for block: B:854:0x1a26  */
    /* JADX WARN: Removed duplicated region for block: B:857:0x1a2e  */
    /* JADX WARN: Removed duplicated region for block: B:881:0x1ac2  */
    /* JADX WARN: Removed duplicated region for block: B:887:0x1af4  */
    /* JADX WARN: Removed duplicated region for block: B:890:0x1b18  */
    /* JADX WARN: Removed duplicated region for block: B:893:0x1b2f  */
    /* JADX WARN: Removed duplicated region for block: B:901:0x1b91  */
    /* JADX WARN: Removed duplicated region for block: B:904:0x1ba7  */
    /* JADX WARN: Removed duplicated region for block: B:916:0x1bf0  */
    /* JADX WARN: Removed duplicated region for block: B:919:0x1c0f  */
    /* JADX WARN: Removed duplicated region for block: B:922:0x1c3b  */
    /* JADX WARN: Removed duplicated region for block: B:930:0x1c5e  */
    /* JADX WARN: Removed duplicated region for block: B:935:0x1c78  */
    /* JADX WARN: Removed duplicated region for block: B:936:0x1c7a  */
    /* JADX WARN: Removed duplicated region for block: B:940:0x1c8d  */
    /* JADX WARN: Removed duplicated region for block: B:946:0x1cad  */
    /* JADX WARN: Removed duplicated region for block: B:960:0x1cfc  */
    /* JADX WARN: Removed duplicated region for block: B:966:0x1d38  */
    /* JADX WARN: Removed duplicated region for block: B:971:0x1d8d  */
    /* JADX WARN: Removed duplicated region for block: B:986:0x1ded  */
    /* JADX WARN: Removed duplicated region for block: B:988:0x1df1  */
    /* JADX WARN: Type inference failed for: r10v4 */
    /* JADX WARN: Type inference failed for: r10v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r10v53 */
    /* JADX WARN: Type inference failed for: r11v3 */
    /* JADX WARN: Type inference failed for: r11v4, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r11v44, types: [org.json.JSONArray] */
    /* JADX WARN: Type inference failed for: r11v64 */
    /* JADX WARN: Type inference failed for: r11v70 */
    /* JADX WARN: Type inference failed for: r11v71, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r11v72 */
    /* JADX WARN: Type inference failed for: r13v4, types: [org.json.JSONArray] */
    /* JADX WARN: Type inference failed for: r1v100 */
    /* JADX WARN: Type inference failed for: r1v101, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v104 */
    /* JADX WARN: Type inference failed for: r1v105, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v125 */
    /* JADX WARN: Type inference failed for: r1v144 */
    /* JADX WARN: Type inference failed for: r1v157 */
    /* JADX WARN: Type inference failed for: r1v158, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v164 */
    /* JADX WARN: Type inference failed for: r1v165 */
    /* JADX WARN: Type inference failed for: r1v189 */
    /* JADX WARN: Type inference failed for: r1v191 */
    /* JADX WARN: Type inference failed for: r1v192, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v194 */
    /* JADX WARN: Type inference failed for: r1v195, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v196 */
    /* JADX WARN: Type inference failed for: r1v197 */
    /* JADX WARN: Type inference failed for: r1v198 */
    /* JADX WARN: Type inference failed for: r1v208 */
    /* JADX WARN: Type inference failed for: r1v209 */
    /* JADX WARN: Type inference failed for: r1v215 */
    /* JADX WARN: Type inference failed for: r1v218 */
    /* JADX WARN: Type inference failed for: r1v222 */
    /* JADX WARN: Type inference failed for: r1v223 */
    /* JADX WARN: Type inference failed for: r1v25 */
    /* JADX WARN: Type inference failed for: r1v26, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v261 */
    /* JADX WARN: Type inference failed for: r1v47 */
    /* JADX WARN: Type inference failed for: r1v48, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v49 */
    /* JADX WARN: Type inference failed for: r1v50, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v57 */
    /* JADX WARN: Type inference failed for: r1v58, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v61 */
    /* JADX WARN: Type inference failed for: r1v62, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v66 */
    /* JADX WARN: Type inference failed for: r1v67, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v68 */
    /* JADX WARN: Type inference failed for: r1v69, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v80 */
    /* JADX WARN: Type inference failed for: r1v81, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v82 */
    /* JADX WARN: Type inference failed for: r1v83, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v87 */
    /* JADX WARN: Type inference failed for: r1v88, types: [java.lang.Object] */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZLLL(X.InterfaceC744940T3x r19, java.util.LinkedHashMap r20, com.ss.android.ugc.aweme.shortvideo.model.VideoCreation r21, java.lang.String r22) throws org.json.JSONException, java.lang.NumberFormatException {
        /*
            Method dump skipped, instructions count: 8347
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C748080TFz.LIZLLL(X.0T3x, java.util.LinkedHashMap, com.ss.android.ugc.aweme.shortvideo.model.VideoCreation, java.lang.String):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:141:0x034f  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x03b8  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x03d1  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x03e2  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x0463  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x048a  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x04fe  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x0519  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x051f  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x0524  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x054a  */
    /* JADX WARN: Removed duplicated region for block: B:220:0x0574  */
    /* JADX WARN: Removed duplicated region for block: B:231:0x05b9  */
    /* JADX WARN: Removed duplicated region for block: B:236:0x05de A[LOOP:7: B:234:0x05d8->B:236:0x05de, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:256:0x066c  */
    /* JADX WARN: Removed duplicated region for block: B:260:0x0691  */
    /* JADX WARN: Removed duplicated region for block: B:269:0x06ca  */
    /* JADX WARN: Removed duplicated region for block: B:280:0x0709 A[LOOP:9: B:278:0x0703->B:280:0x0709, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:286:0x0735  */
    /* JADX WARN: Removed duplicated region for block: B:299:0x0794  */
    /* JADX WARN: Removed duplicated region for block: B:312:0x07e8  */
    /* JADX WARN: Removed duplicated region for block: B:315:0x07f5  */
    /* JADX WARN: Removed duplicated region for block: B:318:0x07fe  */
    /* JADX WARN: Removed duplicated region for block: B:324:0x0812  */
    /* JADX WARN: Removed duplicated region for block: B:330:0x0843  */
    /* JADX WARN: Removed duplicated region for block: B:336:0x086f  */
    /* JADX WARN: Removed duplicated region for block: B:339:0x0885  */
    /* JADX WARN: Removed duplicated region for block: B:342:0x08a5  */
    /* JADX WARN: Removed duplicated region for block: B:345:0x08ba  */
    /* JADX WARN: Removed duplicated region for block: B:352:0x08eb  */
    /* JADX WARN: Removed duplicated region for block: B:355:0x0910  */
    /* JADX WARN: Removed duplicated region for block: B:358:0x0923  */
    /* JADX WARN: Removed duplicated region for block: B:361:0x0932  */
    /* JADX WARN: Removed duplicated region for block: B:367:0x094e  */
    /* JADX WARN: Removed duplicated region for block: B:410:0x0609 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:422:0x0635 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:452:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(android.app.Application r23, X.InterfaceC744940T3x r24, com.ss.android.ugc.aweme.shortvideo.SynthetiseResult r25, java.util.LinkedHashMap<java.lang.String, java.lang.String> r26, com.ss.android.ugc.aweme.shortvideo.model.VideoCreation r27) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 2600
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C748080TFz.LIZ(android.app.Application, X.0T3x, com.ss.android.ugc.aweme.shortvideo.SynthetiseResult, java.util.LinkedHashMap, com.ss.android.ugc.aweme.shortvideo.model.VideoCreation):void");
    }

    @Override // com.ss.android.ugc.aweme.services.publish.IShortVideoFutureDelegate
    public final boolean isSaveToCamera(Object obj) {
        return LJIIL(obj, true);
    }

    @Override // com.ss.android.ugc.aweme.services.publish.IShortVideoFutureDelegate
    public final long getUploadFileSize(Object obj) {
        return new File(((VideoPublishEditModel) obj).mOutputFile).length();
    }

    public final LinkedHashMap<String, String> LJIIIZ(InterfaceC744940T3x interfaceC744940T3x) throws Throwable {
        LinkedHashMap<String, String> linkedHashMap = new LinkedHashMap<>();
        LIZLLL(interfaceC744940T3x, linkedHashMap, null, null);
        LIZ(null, interfaceC744940T3x, null, linkedHashMap, null);
        interfaceC744940T3x.jp(linkedHashMap);
        C1G59.LJIILJJIL(C0GHI.LIZIZ, "RED_PACKET", linkedHashMap.toString());
        return linkedHashMap;
    }

    public static JSONArray LJIILL(String str) {
        try {
            JSONArray jSONArray = new JSONArray();
            for (String str2 : str.split(Constants.ACCEPT_TIME_SEPARATOR_SP)) {
                jSONArray.put(str2);
            }
            return jSONArray;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.sho3", "str2tjar", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    public static boolean LJIILJJIL(InterfaceC744940T3x interfaceC744940T3x) {
        if (interfaceC744940T3x == null || interfaceC744940T3x.LJIJ() || interfaceC744940T3x.xq()) {
            return false;
        }
        int activityVideoType = interfaceC744940T3x.getEditContextModel().getActivityVideoType();
        int i = 0;
        while (true) {
            ArrayList<Integer> arrayList = LIZIZ;
            if (i < arrayList.size()) {
                if (activityVideoType == arrayList.get(i).intValue()) {
                    return true;
                }
                i++;
            } else {
                List<InteractStickerStruct> listLJIIIZ = C0TMS.LJIIIZ(interfaceC744940T3x.mo15if(), InteractTrackPage.TRACK_PAGE_EDIT);
                if (listLJIIIZ == null || listLJIIIZ.isEmpty()) {
                    return false;
                }
                for (InteractStickerStruct interactStickerStruct : listLJIIIZ) {
                    if (interactStickerStruct.postShareInfo != null || interactStickerStruct.videoShareInfo != null) {
                        if (activityVideoType != -1) {
                            return false;
                        }
                        return true;
                    }
                }
                return false;
            }
        }
    }

    public static boolean LJIIJJI(CreationData creationData) {
        List<InfiniPackData> packData = creationData.getEditorData().getPackData();
        if (C746210T8u.LIZ() && (packData.isEmpty() || packData.get(0).getMode() != InfiniPackMode.MULTI)) {
            if (packData.isEmpty() || CreationReviewerExtKt.LLZLL(creationData)) {
                return false;
            }
            if (!InfiniPackDataReviewerExtKt.LJJLIL(packData.get(0)) && !"shoot".equals(creationData.getEditReportModel().getContentSource()) && !creationData.getEditorData().getAutoEnhanceInfo().isOn() && !CreationReviewerExtKt.LIZIZ(creationData) && !CreationReviewerExtKt.LLLILZJ(creationData) && !CreationReviewerExtKt.LLJJJ(creationData) && !CreationReviewerExtKt.LLJJIJIL(creationData) && !Boolean.TRUE.equals(creationData.getAdvanceEditorModel().isAdvancedEditNew()) && (packData.get(0).getMode() != InfiniPackMode.SINGLE_VIDEO || InfiniPackDataReviewerExtKt.LJJJJLL(packData.get(0)) || creationData.getEditorData().getAudioData().getMusic() == null)) {
                return false;
            }
        }
        return true;
    }

    public static void LJIIJ(String str, LinkedHashMap linkedHashMap) {
        if (TextUtils.equals("6", str)) {
            linkedHashMap.put("aweme_type", "109");
        }
    }

    public static void LIZIZ(InterfaceC744940T3x interfaceC744940T3x, LinkedHashMap<String, String> linkedHashMap) throws JSONException {
        if (interfaceC744940T3x.of()) {
            String strHp = interfaceC744940T3x.hp();
            if (!TextUtils.isEmpty(strHp)) {
                JSONObject jSONObject = new JSONObject();
                try {
                    String strLIZJ = CommonFeedService.LIZ().LIZJ(strHp);
                    jSONObject.put("stage", 2);
                    if (TextUtils.isEmpty(strLIZJ)) {
                        strLIZJ = "";
                    }
                    jSONObject.put("pre_item_id", strLIZJ);
                    jSONObject.put("pre_creation_id", strHp);
                    linkedHashMap.put("fast_forward", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.sho3", "aquishtsto3p", "org/json/JSONException", ProfileManager.VERSION);
                }
            }
        }
        if (interfaceC744940T3x.km()) {
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2.put("stage", 1);
                linkedHashMap.put("fast_forward", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2));
            } catch (JSONException e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.sho.sho3", "aquishtsto3p", "org/json/JSONException", ProfileManager.VERSION);
            }
        }
    }

    public static void LIZJ(InterfaceC744940T3x interfaceC744940T3x, Map map) throws JSONException {
        long jLongValue = 0;
        if (interfaceC744940T3x.getPublishModel().getPublicTime() != null && interfaceC744940T3x.getPublishModel().getPublicTime().longValue() > 0) {
            jLongValue = interfaceC744940T3x.getPublishModel().getPublicTime().longValue();
        }
        if (!ScheduledPublishHelper.LIZ(interfaceC744940T3x.Ri())) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("public_time", jLongValue / 1000);
            jSONObject.put("timer_status", interfaceC744940T3x.Oo());
            map.put("timer_info", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.sho3", "asch4pubti", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    @Override // com.ss.android.ugc.aweme.services.publish.IShortVideoFutureDelegate
    public final C755690Tds<SynthetiseResult> createSingleImageSynthesisFuture(Context context, Object obj) {
        int i;
        C2317371Fga.LJII();
        VideoPublishEditModel videoPublishEditModel = (VideoPublishEditModel) obj;
        if (C701330RWe.LJJIJLIJ(videoPublishEditModel.getEditReportModel().getShootWay())) {
            i = 12;
        } else if (videoPublishEditModel.getPublishModel().getSaveModel() != null && videoPublishEditModel.getPublishModel().getSaveModel().getSaveType() == 1) {
            i = 10;
        } else {
            i = 0;
        }
        C0GHI c0ghi = C0GHI.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ShortVideoFutureDelegate >>> pageMode : ");
        sb.append(i);
        C1G59.LJIILIIL(c0ghi, StringBuilderCache.release(sb));
        C0TYN c0tyn = new C0TYN(new C719710S4w(i), videoPublishEditModel, context);
        C745110T4o c745110T4o = new C745110T4o();
        Executor executor = Task.UI_THREAD_EXECUTOR;
        Futures.addCallback(c0tyn, c745110T4o, executor);
        Futures.addCallback(c0tyn, new C0TG9(videoPublishEditModel.getOutputFile(), videoPublishEditModel.getVideoLength()), executor);
        return c0tyn;
    }

    public static void LJFF(InterfaceC744940T3x interfaceC744940T3x, LinkedHashMap linkedHashMap) throws JSONException {
        String str;
        linkedHashMap.put("beautify_info", BeautyInfoBuriedPoint.LJFF());
        linkedHashMap.put("beautify_used", String.valueOf(BeautyInfoBuriedPoint.LIZLLL(BeautyInfoBuriedPoint.LIZLLL)));
        try {
            BeautifySegmentInfo beautifySegmentInfoDr = interfaceC744940T3x.Dr();
            JSONObject jSONObject = new JSONObject();
            if (beautifySegmentInfoDr == null) {
                return;
            }
            if (beautifySegmentInfoDr.getMobShootBeautifyName() != null && !beautifySegmentInfoDr.getMobShootBeautifyName().isEmpty()) {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("name", LJIILL(beautifySegmentInfoDr.getMobShootBeautifyName()));
                jSONObject2.put("value", LJIILL(beautifySegmentInfoDr.getMobShootBeautifyValue()));
                jSONObject.put("beauty", jSONObject2);
            }
            if (beautifySegmentInfoDr.getMobShootMakeupName() != null && !beautifySegmentInfoDr.getMobShootMakeupName().isEmpty()) {
                JSONObject jSONObject3 = new JSONObject();
                jSONObject3.put("name", LJIILL(beautifySegmentInfoDr.getMobShootMakeupName()));
                jSONObject3.put("value", LJIILL(beautifySegmentInfoDr.getMobShootMakeupValue()));
                jSONObject.put("makeup", jSONObject3);
            }
            if (beautifySegmentInfoDr.getMobShootBodyShapeNameList() != null && !beautifySegmentInfoDr.getMobShootBodyShapeNameList().isEmpty()) {
                JSONObject jSONObject4 = new JSONObject();
                jSONObject4.put("name", LJIILL(beautifySegmentInfoDr.getMobShootBodyShapeNameList()));
                jSONObject4.put("value", LJIILL(beautifySegmentInfoDr.getMobShootBodyShapeValueList()));
                jSONObject.put("bodyshape", jSONObject4);
            }
            linkedHashMap.put("shoot_beautify_info", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
            if (beautifySegmentInfoDr.isBeautify()) {
                str = ProfileManager.VERSION;
            } else {
                str = "0";
            }
            linkedHashMap.put("is_beautify", str);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.sho3", "apbea2p", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LJI(InterfaceC744940T3x interfaceC744940T3x, LinkedHashMap linkedHashMap) throws JSONException {
        String str;
        try {
            EditBeautifySegmentInfo editBeautifySegmentInfoXr = interfaceC744940T3x.Xr();
            JSONObject jSONObject = new JSONObject();
            if (editBeautifySegmentInfoXr == null) {
                return;
            }
            if (BeautyArchitectureTransformation.LIZ()) {
                List<String> editBeautifyNameList = editBeautifySegmentInfoXr.getEditBeautifyNameList();
                List<String> editBeautifyvalueList = editBeautifySegmentInfoXr.getEditBeautifyvalueList();
                JSONArray jSONArray = new JSONArray();
                JSONArray jSONArray2 = new JSONArray();
                for (int i = 0; i < editBeautifyNameList.size(); i++) {
                    if (editBeautifyNameList.get(i) != null && !editBeautifyNameList.get(i).isEmpty() && i < editBeautifyvalueList.size()) {
                        jSONArray.put(LJIILL(editBeautifyNameList.get(i)));
                        jSONArray2.put(LJIILL(editBeautifyvalueList.get(i)));
                    }
                }
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("name", jSONArray);
                jSONObject2.put("value", jSONArray2);
                jSONObject.put("beauty", jSONObject2);
            } else if (editBeautifySegmentInfoXr.getEditBeautifyName() != null && !editBeautifySegmentInfoXr.getEditBeautifyName().isEmpty()) {
                JSONObject jSONObject3 = new JSONObject();
                jSONObject3.put("name", LJIILL(editBeautifySegmentInfoXr.getEditBeautifyName()));
                jSONObject3.put("value", LJIILL(editBeautifySegmentInfoXr.getEditBeautifyValue()));
                jSONObject.put("beauty", jSONObject3);
            }
            linkedHashMap.put("edit_beautify_info", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
            if (editBeautifySegmentInfoXr.isUseEditBeautify()) {
                str = ProfileManager.VERSION;
            } else {
                str = "0";
            }
            linkedHashMap.put("is_edit_beautify", str);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.sho3", "apedbea2p", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static boolean LJIIL(Object obj, boolean z) {
        boolean z2;
        String strLIZLLL;
        VideoPublishEditModel videoPublishEditModel = (VideoPublishEditModel) obj;
        if (!videoPublishEditModel.isSaveLocal() || videoPublishEditModel.isQuickShareToStoryPublish()) {
            return false;
        }
        if (videoPublishEditModel.isImageEditMode() && videoPublishEditModel.getImageAlbumData() != null && videoPublishEditModel.getImageAlbumData().getImageAlbumItems() != null && videoPublishEditModel.getImageAlbumData().getImageAlbumItems().size() == 1) {
            if (z) {
                ExecutorC703230RbS.b.execute(new ARunnableS353S0100000_17(videoPublishEditModel, 9));
            }
            return true;
        }
        String localTempPath = videoPublishEditModel.getLocalTempPath();
        boolean zIsSaveToLocalPathInsteadOfAlbum = videoPublishEditModel.isSaveToLocalPathInsteadOfAlbum();
        if (!videoPublishEditModel.isSaveToAlbum() && zIsSaveToLocalPathInsteadOfAlbum) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (TextUtils.isEmpty(localTempPath) || !new File(localTempPath).exists() || new File(localTempPath).length() <= 0) {
            return false;
        }
        if (z) {
            String name = new File(localTempPath).getName();
            if (z2) {
                strLIZLLL = C1893040zFj.LJ(1, localTempPath, name, true);
            } else {
                InterfaceC765190TtC interfaceC765190TtC = C2317371Fga.LJIJ;
                Application application = C2317371Fga.LIZ;
                interfaceC765190TtC.getClass();
                strLIZLLL = C1893040zFj.LIZLLL(1, localTempPath, C483580Ir3.LIZ(application), name, null, true);
            }
            videoPublishEditModel.getPublishModel().getSaveModel().setLocalFinalPath(strLIZLLL);
        }
        return true;
    }

    public static boolean LJIILIIL(CreationData creationData, boolean z) {
        boolean z2;
        String str;
        String strLIZLLL;
        UploadSaveModel saveModel = creationData.getPublishModel().getSaveModel();
        if (saveModel == null) {
            C1G59.LJI(C0GHI.LIZIZ, "saveToCameraIfNeedWithCreation | saveLocalModel is null");
            return false;
        }
        if (saveModel.getWatermarkStrategy() != 1) {
            if (!saveModel.isSaveLocal()) {
                C1G59.LJI(C0GHI.LIZIZ, "saveToCameraIfNeedWithCreation | isSaveLocal is false");
                return false;
            }
            if (!LJIIJJI(creationData)) {
                C1G59.LJI(C0GHI.LIZIZ, "saveToCameraIfNeedWithCreation | not need save album");
                return false;
            }
        }
        if (!CreationReviewerExtKt.LLZZZIL(creationData) && !CreationReviewerExtKt.LLZZZZ(creationData)) {
            List<InfiniPackData> packData = creationData.getEditorData().getPackData();
            if (C746210T8u.LIZ() && !packData.isEmpty() && !InfiniPackDataReviewerExtKt.LJJLIIIJLJLI(packData.get(0)) && ((InfiniPackDataReviewerExtKt.LJJJJLI(packData.get(0)) || InfiniPackDataReviewerExtKt.LJJJJZ(packData.get(0))) && IExternalService.Companion.getOrDefault().albumService().isDeviceSupportLivePhoto(null) && z)) {
                C1G59.LJIILIIL(C0GHI.LIZIZ, "saveToCameraIfNeedWithCreation | livephoto");
                String strLIZ = ImageUtilsKt.LIZ(creationData, packData.get(0));
                C2268221DjV.LIZ().LJJJZ();
                DraftMobService.LIZ.LIZLLL(creationData.getEditContextModel().getCreationId(), strLIZ, true);
                return true;
            }
            String localTempPath = saveModel.getLocalTempPath();
            boolean savePrivatePath = saveModel.getSavePrivatePath();
            if (!saveModel.getSaveToAlbum() && savePrivatePath) {
                z2 = false;
            } else {
                z2 = true;
            }
            if (!TextUtils.isEmpty(localTempPath) && new File(localTempPath).exists() && new File(localTempPath).length() > 0) {
                if (z) {
                    String name = new File(localTempPath).getName();
                    if (z2) {
                        strLIZLLL = C1893040zFj.LJ(1, localTempPath, name, true);
                    } else {
                        InterfaceC765190TtC interfaceC765190TtC = C2317371Fga.LJIJ;
                        Application application = C2317371Fga.LIZ;
                        interfaceC765190TtC.getClass();
                        strLIZLLL = C1893040zFj.LIZLLL(1, localTempPath, C483580Ir3.LIZ(application), name, null, true);
                    }
                    C0GHI c0ghi = C0GHI.LIZIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("saveToCameraIfNeedWithCreation | real save outputPath = ");
                    sb.append(strLIZLLL);
                    C1G59.LJIILIIL(c0ghi, StringBuilderCache.release(sb));
                    saveModel.setLocalFinalPath(strLIZLLL);
                    C2268221DjV.LIZ().LJJJZ();
                    DraftMobService.LIZ.LIZLLL(creationData.getEditContextModel().getCreationId(), strLIZLLL, true);
                }
                C0GHI c0ghi2 = C0GHI.LIZIZ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("saveToCameraIfNeedWithCreation | isRealSave = ");
                if (z) {
                    str = "true";
                } else {
                    str = "false";
                }
                sb2.append(str);
                C1G59.LJIILIIL(c0ghi2, StringBuilderCache.release(sb2));
                return true;
            }
            C1G59.LJIILIIL(C0GHI.LIZIZ, "saveToCameraIfNeedWithCreation | not match condition");
            C2268221DjV.LIZ().LJJJZ();
            DraftMobService.LIZ.LIZLLL(creationData.getEditContextModel().getCreationId(), localTempPath, false);
            return false;
        }
        if (z && !C746210T8u.LIZ()) {
            List<InfiniPackData> packData2 = creationData.getEditorData().getPackData();
            if (!packData2.isEmpty()) {
                String path = packData2.get(0).getSyntheticData().getImageUploadData().getOutputPath();
                if (!TextUtils.isEmpty(path)) {
                    Intrinsics.checkNotNullParameter(path, "path");
                    File fileLIZ = C1898770zOy.LIZ(path, false);
                    if (fileLIZ.exists()) {
                        try {
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append(FilesKt__UtilsKt.getNameWithoutExtension(fileLIZ));
                            sb3.append(System.currentTimeMillis());
                            sb3.append(".jpg");
                            C1893040zFj.LJ(2, fileLIZ.getAbsolutePath(), StringBuilderCache.release(sb3), false);
                            return true;
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.sho3", "satcamifneewcre", "java/lang/Exception", ProfileManager.VERSION);
                            C1G59.LJIIIZ(C0GHI.LIZIZ, e);
                        }
                    }
                }
            }
        }
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x00fa, code lost:
    
        if (r2 == null) goto L27;
     */
    @Override // com.ss.android.ugc.aweme.services.publish.IShortVideoFutureDelegate
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.C755690Tds<com.ss.android.ugc.aweme.shortvideo.SynthetiseResult> createVideoSynthesisFuture(java.lang.Object r17, java.lang.String r18) {
        /*
            Method dump skipped, instructions count: 275
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C748080TFz.createVideoSynthesisFuture(java.lang.Object, java.lang.String):X.0Tds");
    }

    public static AVUploadMiscInfoStruct LJII(AVUploadMiscInfoStruct aVUploadMiscInfoStruct, String str, int i) {
        int i2;
        if (!TextUtils.isEmpty(str) && i < Integer.MAX_VALUE) {
            i2 = i + 1;
        } else {
            str = GeckoXAdapter.INVALID_BUCKET_ID;
            i2 = 0;
        }
        aVUploadMiscInfoStruct.setOriginalGroupId(str);
        aVUploadMiscInfoStruct.setOriginalGidDistance(i2);
        return aVUploadMiscInfoStruct;
    }

    public static String LJIIIIZZ(int i, int i2, float f) {
        return GsonProtectorUtils.toJson(CreativeNetworkFactory.LIZLLL(), new ImageAlbumMusicInfo(Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf((int) (f * 100.0f))));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final LinkHashMapWrapper LJ(Application application, InterfaceC744940T3x interfaceC744940T3x, VideoCreation videoCreation, SynthetiseResult synthetiseResult, String str) throws Throwable {
        if (interfaceC744940T3x.sr() != null && interfaceC744940T3x.sr().getPublish() != null && interfaceC744940T3x.sr().getPublish().getHotspot() != null && (interfaceC744940T3x instanceof EditModelDataProvider)) {
            ((EditModelDataProvider) interfaceC744940T3x).LIZ.hotSpotSentence = interfaceC744940T3x.sr().getPublish().getHotspot().getHotspotId();
        }
        interfaceC744940T3x.rj();
        interfaceC744940T3x.ej();
        LinkHashMapWrapper linkHashMapWrapper = new LinkHashMapWrapper();
        LIZLLL(interfaceC744940T3x, linkHashMapWrapper, videoCreation, str);
        if (!TextUtils.isEmpty(interfaceC744940T3x.getCity())) {
            linkHashMapWrapper.put("city", interfaceC744940T3x.getCity());
        }
        if (!TextUtils.isEmpty(interfaceC744940T3x.getLongitude())) {
            linkHashMapWrapper.put("longitude", interfaceC744940T3x.getLongitude());
        }
        if (!TextUtils.isEmpty(interfaceC744940T3x.getLatitude())) {
            linkHashMapWrapper.put("latitude", interfaceC744940T3x.getLatitude());
        }
        LIZ(application, interfaceC744940T3x, synthetiseResult, linkHashMapWrapper, videoCreation);
        if (interfaceC744940T3x.hasLegalChapter()) {
            Gson gson = C2317371Fga.LIZIZ;
            if (gson == null) {
                gson = new Gson();
            }
            linkHashMapWrapper.put("chapter", GsonProtectorUtils.toJson(gson, interfaceC744940T3x.getDraftChapter()));
        }
        Integer numEo = interfaceC744940T3x.Eo();
        if (numEo != null) {
            linkHashMapWrapper.put("chapter_recommend_source", String.valueOf(numEo));
        }
        Integer numRp = interfaceC744940T3x.Rp();
        if (numRp != null) {
            linkHashMapWrapper.put("recommend_chapter_apply_status", String.valueOf(numRp));
        }
        KtvRecordParam ktvRecordParamLJI = interfaceC744940T3x.LJI();
        if (ktvRecordParamLJI != null) {
            linkHashMapWrapper.put("karaoke_id", ktvRecordParamLJI.getId());
            linkHashMapWrapper.put("aweme_type", String.valueOf(110));
            if (ktvRecordParamLJI.getReverberation() != null) {
                linkHashMapWrapper.put("pop_music_effect_id", ktvRecordParamLJI.getReverberation().getId());
            }
            if (ktvRecordParamLJI.getRecordMode() == 1) {
                linkHashMapWrapper.put("pop_music_type", "audio");
                if (ktvRecordParamLJI.getMvMode() == 1) {
                    linkHashMapWrapper.put("karaoke_video_type", "shoot");
                } else {
                    linkHashMapWrapper.put("karaoke_video_type", "official");
                }
            } else {
                linkHashMapWrapper.put("pop_music_type", UGCMonitor.TYPE_VIDEO);
            }
            KtvAudioParam originTrack = ktvRecordParamLJI.getOriginTrack();
            if (originTrack != null && !originTrack.getTimeList().isEmpty() && originTrack.getEnableAudioTrack()) {
                linkHashMapWrapper.put("pop_origin_status", "on");
            } else {
                linkHashMapWrapper.put("pop_origin_status", "off");
            }
        }
        interfaceC744940T3x.jp(linkHashMapWrapper);
        interfaceC744940T3x.Kn();
        C545560LLb c545560LLb = C545560LLb.LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DraftMonitor anchor_business_type=");
        sb.append((String) linkHashMapWrapper.get("anchor_business_type"));
        c545560LLb.LJIIJ(StringBuilderCache.release(sb));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("DraftMonitor anchor_content=");
        sb2.append((String) linkHashMapWrapper.get("anchor_content"));
        c545560LLb.LJIIJ(StringBuilderCache.release(sb2));
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("DraftMonitor anchor=");
        sb3.append((String) linkHashMapWrapper.get("anchor"));
        c545560LLb.LJIIJ(StringBuilderCache.release(sb3));
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("DraftMonitor anchor_business_type=");
        sb4.append((String) linkHashMapWrapper.get("anchor_business_type"));
        c545560LLb.LJIIJ(StringBuilderCache.release(sb4));
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append("DraftMonitor avatar_decoration_id=");
        sb5.append((String) linkHashMapWrapper.get("avatar_decoration_id"));
        c545560LLb.LJIIJ(StringBuilderCache.release(sb5));
        StringBuilder sb6 = StringBuilderCache.get();
        sb6.append("DraftMonitor e_marketing_tool=");
        sb6.append((String) linkHashMapWrapper.get("e_marketing_tool"));
        c545560LLb.LJIIJ(StringBuilderCache.release(sb6));
        StringBuilder sb7 = StringBuilderCache.get();
        sb7.append("DraftMonitor mission_id=");
        sb7.append((String) linkHashMapWrapper.get("mission_id"));
        c545560LLb.LJIIJ(StringBuilderCache.release(sb7));
        StringBuilder sb8 = StringBuilderCache.get();
        sb8.append("DraftMonitor mission_type=");
        sb8.append((String) linkHashMapWrapper.get("mission_type"));
        c545560LLb.LJIIJ(StringBuilderCache.release(sb8));
        StringBuilder sb9 = StringBuilderCache.get();
        sb9.append("DraftMonitor star_atlas_order_id=");
        sb9.append((String) linkHashMapWrapper.get("star_atlas_order_id"));
        c545560LLb.LJIIJ(StringBuilderCache.release(sb9));
        StringBuilder sb10 = StringBuilderCache.get();
        sb10.append("DraftMonitor star_atlas_extra=");
        sb10.append((String) linkHashMapWrapper.get("star_atlas_extra"));
        c545560LLb.LJIIJ(StringBuilderCache.release(sb10));
        StringBuilder sb11 = StringBuilderCache.get();
        sb11.append("DraftMonitor star_atlas_channel=");
        sb11.append((String) linkHashMapWrapper.get("star_atlas_channel"));
        c545560LLb.LJIIJ(StringBuilderCache.release(sb11));
        StringBuilder sb12 = StringBuilderCache.get();
        sb12.append("DraftMonitor task_id=");
        sb12.append((String) linkHashMapWrapper.get("task_id"));
        c545560LLb.LJIIJ(StringBuilderCache.release(sb12));
        StringBuilder sb13 = StringBuilderCache.get();
        sb13.append("DraftMonitor creation_id=");
        sb13.append((String) linkHashMapWrapper.get("creation_id"));
        c545560LLb.LJIIJ(StringBuilderCache.release(sb13));
        StringBuilder sb14 = StringBuilderCache.get();
        sb14.append("DraftMonitor original=");
        sb14.append((String) linkHashMapWrapper.get("original"));
        c545560LLb.LJIIJ(StringBuilderCache.release(sb14));
        StringBuilder sb15 = StringBuilderCache.get();
        sb15.append("DraftMonitor shoot_way=");
        sb15.append((String) linkHashMapWrapper.get("shoot_way"));
        c545560LLb.LJIIJ(StringBuilderCache.release(sb15));
        StringBuilder sb16 = StringBuilderCache.get();
        sb16.append("DraftMonitor shoot_enter_from=");
        sb16.append((String) linkHashMapWrapper.get("shoot_enter_from"));
        c545560LLb.LJIIJ(StringBuilderCache.release(sb16));
        StringBuilder sb17 = StringBuilderCache.get();
        sb17.append("DraftMonitor search_clue_id=");
        sb17.append((String) linkHashMapWrapper.get("search_clue_id"));
        c545560LLb.LJIIJ(StringBuilderCache.release(sb17));
        StringBuilder sb18 = StringBuilderCache.get();
        sb18.append("DraftMonitor activity_mob_json=");
        sb18.append((String) linkHashMapWrapper.get("activity_mob_json"));
        c545560LLb.LJIIJ(StringBuilderCache.release(sb18));
        StringBuilder sb19 = StringBuilderCache.get();
        sb19.append("DraftMonitor activity_extra_json=");
        sb19.append((String) linkHashMapWrapper.get("activity_extra_json"));
        c545560LLb.LJIIJ(StringBuilderCache.release(sb19));
        StringBuilder sb20 = StringBuilderCache.get();
        sb20.append("DraftMonitor activity_video_type=");
        sb20.append((String) linkHashMapWrapper.get("activity_video_type"));
        c545560LLb.LJIIJ(StringBuilderCache.release(sb20));
        String originDuetResourceUri = interfaceC744940T3x.Pq().getOriginDuetResourceUri();
        if (!TextUtils.isEmpty(originDuetResourceUri)) {
            linkHashMapWrapper.put("origin_duet_resource_uri", originDuetResourceUri);
        }
        if (interfaceC744940T3x instanceof EditModelDataProvider) {
            UploadFrameMonitorHelper.LJFF(((EditModelDataProvider) interfaceC744940T3x).LIZ, linkHashMapWrapper);
        } else if (interfaceC744940T3x instanceof InfiniCreationDataProvider) {
            UploadFrameMonitorHelper.LJFF(((InfiniCreationDataProvider) interfaceC744940T3x).LIZ, linkHashMapWrapper);
            return linkHashMapWrapper;
        }
        return linkHashMapWrapper;
    }
}
