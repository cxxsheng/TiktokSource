package X;

import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.cache.FeedCacheConfig;
import com.ss.android.ugc.aweme.feed.cache.goldhouse.ABConfig;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.BitRate;
import com.ss.android.ugc.aweme.feed.model.FeedItemList;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.model.VideoUrlModel;
import com.ss.android.ugc.aweme.video.simplayer.legacy.ColdBootPreCreateDecoderExperiment;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import com.ss.android.ugc.playerkit.simapicommon.model.SimVideo;
import com.ss.android.ugc.playerkit.simapicommon.model.SimVideoUrlModel;
import com.ss.ugc.aweme.BitrateAudioStruct;
import com.ss.ugc.aweme.BitrateMetaStruct;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* renamed from: X.13Pj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20047613Pj {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZ(Video video) {
        VideoUrlModel playAddr;
        if (video == null || (playAddr = video.getPlayAddr()) == null || playAddr.getUrlList() == null) {
            return null;
        }
        List<String> urlList = video.getPlayAddr().getUrlList();
        Intrinsics.checkNotNull(urlList);
        if (urlList.size() <= 0) {
            return null;
        }
        List<String> urlList2 = video.getPlayAddr().getUrlList();
        Intrinsics.checkNotNull(urlList2);
        return urlList2.get(0);
    }

    public static void LJI(Video video) {
        if (FeedCacheConfig.LJI.getValue().booleanValue()) {
            LIZLLL(video, false);
        }
        if (video != null) {
            LIZJ(video);
            if (video.hasValidDash() && FeedCacheConfig.LJII.getValue().booleanValue()) {
                video.setDashVideoInfo(null);
            }
        }
    }

    public static void LIZJ(Video video) {
        if (video != null && video.getBitRate() != null) {
            List<BitRate> bitRate = video.getBitRate();
            Intrinsics.checkNotNull(bitRate);
            if (bitRate.size() > 0) {
                ArrayList arrayList = new ArrayList();
                List<BitRate> bitRate2 = video.getBitRate();
                Intrinsics.checkNotNull(bitRate2);
                int size = bitRate2.size();
                for (int i = 0; i < size; i++) {
                    List<BitRate> bitRate3 = video.getBitRate();
                    Intrinsics.checkNotNull(bitRate3);
                    BitRate bitRate4 = bitRate3.get(i);
                    if (bitRate4 != null && !TextUtils.equals(bitRate4.hdrType, ProfileManager.VERSION) && !TextUtils.equals(bitRate4.hdrType, "2")) {
                        arrayList.add(bitRate4);
                    }
                }
                if (arrayList.size() > 0) {
                    video.setBitRate(arrayList);
                }
            }
        }
    }

    public static String LIZIZ(Video video) {
        C13NO c13noLIZIZ;
        List<String> listUrlList;
        String str;
        VideoUrlModel h264PlayAddr;
        LIZJ(video);
        String str2 = null;
        if (FeedCacheConfig.LJI.getValue().booleanValue()) {
            if (video == null || video.getBitRate() == null) {
                return null;
            }
            List<BitRate> bitRate = video.getBitRate();
            Intrinsics.checkNotNull(bitRate);
            if (bitRate.size() <= 0) {
                return null;
            }
            List<BitRate> bitRate2 = video.getBitRate();
            Intrinsics.checkNotNull(bitRate2);
            int bitRate3 = 0;
            for (BitRate bitRate4 : bitRate2) {
                if (bitRate4.getBitRate() > bitRate3 && bitRate4.urlList() != null && bitRate4.urlList().size() > 0) {
                    bitRate3 = bitRate4.getBitRate();
                    str2 = bitRate4.urlList().get(0);
                }
            }
            return str2;
        }
        if (((Boolean) ColdBootPreCreateDecoderExperiment.LIZ.getValue()).booleanValue()) {
            if (video == null || (h264PlayAddr = video.getH264PlayAddr()) == null || h264PlayAddr.getUrlList() == null) {
                return null;
            }
            List<String> urlList = video.getH264PlayAddr().getUrlList();
            Intrinsics.checkNotNull(urlList);
            if (urlList.size() <= 0) {
                return null;
            }
            List<String> urlList2 = video.getH264PlayAddr().getUrlList();
            Intrinsics.checkNotNull(urlList2);
            return urlList2.get(0);
        }
        if (PlayerSettingCenter.getColdBootCacheSelectConfig().intValue() > 0) {
            if (video != null) {
                SimVideo simVideoLJIIIZ = C20055213Sh.LJIIIZ(video);
                if (simVideoLJIIIZ != null) {
                    simVideoLJIIIZ.setColdBoot(true);
                }
                SimVideoUrlModel simVideoUrlModelLJIIIZ = C13ZK.LJIIIZ(simVideoLJIIIZ);
                if (simVideoUrlModelLJIIIZ != null) {
                    C13O5.LIZ.getClass();
                    C13NA c13na = C13N9.LIZIZ;
                    C13NA c13na2 = C13NB.LIZ;
                    C13NA c13na3 = C13N9.LIZJ;
                    if (!Intrinsics.areEqual(c13na2, c13na3) && (c13noLIZIZ = C13N9.LIZIZ(simVideoUrlModelLJIIIZ, c13na3)) != null && (listUrlList = c13noLIZIZ.urlList()) != null && (str = (String) CollectionsKt___CollectionsKt.firstOrNull((List) listUrlList)) != null) {
                        return str;
                    }
                    return LIZ(video);
                }
            }
            return LIZ(video);
        }
        return LIZ(video);
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x00a5  */
    /* JADX WARN: Type inference failed for: r0v23, types: [T, kotlin.Unit] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZLLL(com.ss.android.ugc.aweme.feed.model.Video r9, boolean r10) {
        /*
            r5 = 0
            if (r9 == 0) goto L8f
            java.util.List r0 = r9.getBitRate()
        L7:
            boolean r0 = X.C410370FwG.LIZ(r0)
            if (r0 != 0) goto Ld7
            com.ss.android.ugc.aweme.feed.cache.goldhouse.ABConfig r0 = com.ss.android.ugc.aweme.feed.cache.goldhouse.ABConfig.LIZ
            r0.getClass()
            boolean r0 = com.ss.android.ugc.aweme.feed.cache.goldhouse.ABConfig.LIZJ()
            if (r0 == 0) goto L8c
            if (r9 == 0) goto Ldc
            r9.setDashVideoInfo(r5)
        L1d:
            java.util.List r4 = r9.getBitRate()
            if (r4 == 0) goto Ld7
            com.ss.aweme.paas.CallScope r2 = new com.ss.aweme.paas.CallScope
            r2.<init>()
            com.ss.aweme.paas.AwemePaasTargetUtilsKt.getCurrentAppTarget()
            boolean r0 = r2.getHasMatched()
            if (r0 != 0) goto L39
            com.ss.aweme.paas.CallResult r1 = r2.getCallResult()
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            r1.value = r0
        L39:
            r2.getCallResult()
            boolean r0 = com.ss.android.ugc.aweme.feed.cache.goldhouse.ABConfig.LIZJ()
            if (r0 != 0) goto L50
            if (r10 == 0) goto La5
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.feed.experiment.OfflineModeIncreaseCoverExp.LIZIZ
            java.lang.Object r0 = r0.getValue()
            X.0i3m r0 = (X.C1232150i3m) r0
            int r0 = r0.LIZ
            if (r0 == 0) goto La5
        L50:
            java.util.Iterator r8 = r4.iterator()
            r7 = r5
        L55:
            boolean r0 = r8.hasNext()
            if (r0 == 0) goto L92
            java.lang.Object r6 = r8.next()
            com.ss.android.ugc.aweme.feed.model.BitRate r6 = (com.ss.android.ugc.aweme.feed.model.BitRate) r6
            if (r6 == 0) goto L55
            java.util.List r0 = r6.urlList()
            boolean r0 = X.C410370FwG.LIZ(r0)
            if (r0 != 0) goto L55
            java.lang.String r3 = r6.getGearName()
            r2 = 0
            if (r3 == 0) goto L55
            java.lang.String r1 = "720"
            r0 = 2
            boolean r1 = kotlin.text.StringsKt.contains$default(r3, r1, r2, r0, r5)
            r0 = 1
            if (r1 != r0) goto L55
            if (r7 == 0) goto L8a
            int r1 = r7.getBitRate()
            int r0 = r6.getBitRate()
            if (r1 <= r0) goto L55
        L8a:
            r7 = r6
            goto L55
        L8c:
            if (r9 == 0) goto Ldc
            goto L1d
        L8f:
            r0 = r5
            goto L7
        L92:
            if (r7 == 0) goto La5
            r4.clear()
            r4.add(r7)
            com.ss.android.ugc.aweme.feed.cache.goldhouse.ABConfig r0 = com.ss.android.ugc.aweme.feed.cache.goldhouse.ABConfig.LIZ
            r0.getClass()
            boolean r0 = com.ss.android.ugc.aweme.feed.cache.goldhouse.ABConfig.LIZJ()
            if (r0 != 0) goto Ld7
        La5:
            java.util.Iterator r3 = r4.iterator()
        La9:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto Lcf
            java.lang.Object r2 = r3.next()
            com.ss.android.ugc.aweme.feed.model.BitRate r2 = (com.ss.android.ugc.aweme.feed.model.BitRate) r2
            if (r2 == 0) goto La9
            java.util.List r0 = r2.urlList()
            boolean r0 = X.C410370FwG.LIZ(r0)
            if (r0 != 0) goto La9
            if (r5 == 0) goto Lcd
            int r1 = r5.getBitRate()
            int r0 = r2.getBitRate()
            if (r1 >= r0) goto La9
        Lcd:
            r5 = r2
            goto La9
        Lcf:
            if (r5 == 0) goto Ld7
            r4.clear()
            r4.add(r5)
        Ld7:
            if (r9 == 0) goto Ldc
            LIZJ(r9)
        Ldc:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C20047613Pj.LIZLLL(com.ss.android.ugc.aweme.feed.model.Video, boolean):void");
    }

    public static void LJ(FeedItemList feedItemList, boolean z) {
        List<BitRate> bitRate;
        Video video;
        String videoModelStrDirectly;
        List<BitRate> rawBitRate;
        if (feedItemList.getItems() != null) {
            List<Aweme> items = feedItemList.getItems();
            Intrinsics.checkNotNull(items);
            for (Aweme aweme : items) {
                if (aweme != null) {
                    if (z) {
                        LIZLLL(aweme.getVideo(), z);
                    } else {
                        Video video2 = aweme.getVideo();
                        List<BitRate> bitRate2 = null;
                        if (video2 != null) {
                            bitRate = video2.getBitRate();
                        } else {
                            bitRate = null;
                        }
                        if (!C410370FwG.LIZ(bitRate)) {
                            ABConfig.LIZ.getClass();
                            if (ABConfig.LIZJ() && (video = aweme.getVideo()) != null) {
                                video.setDashVideoInfo(null);
                            }
                            Video video3 = aweme.getVideo();
                            if (video3 != null) {
                                bitRate2 = video3.getBitRate();
                            }
                            LJFF(aweme, bitRate2, false);
                        } else {
                            Video video4 = aweme.getVideo();
                            if (video4 != null) {
                                videoModelStrDirectly = video4.getVideoModelStrDirectly();
                            } else {
                                videoModelStrDirectly = null;
                            }
                            if (videoModelStrDirectly == null || videoModelStrDirectly.length() == 0) {
                                Video video5 = aweme.getVideo();
                                if (video5 != null) {
                                    rawBitRate = video5.getRawBitRate();
                                } else {
                                    rawBitRate = null;
                                }
                                if (!C410370FwG.LIZ(rawBitRate)) {
                                    Video video6 = aweme.getVideo();
                                    if (video6 != null) {
                                        bitRate2 = video6.getRawBitRate();
                                    }
                                    LJFF(aweme, bitRate2, true);
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    public static void LJFF(Aweme aweme, List list, boolean z) {
        BitRate bitRate;
        String str;
        List<BitrateAudioStruct> list2;
        String str2;
        List<BitrateAudioStruct> list3;
        List<BitrateAudioStruct> list4;
        String gearName;
        if (list != null) {
            ABConfig.LIZ.getClass();
            if (ABConfig.LIZJ()) {
                Iterator it = list.iterator();
                bitRate = null;
                while (it.hasNext()) {
                    BitRate bitRate2 = (BitRate) it.next();
                    if (bitRate2 != null && !C410370FwG.LIZ(bitRate2.urlList()) && (gearName = bitRate2.getGearName()) != null && StringsKt__StringsKt.contains$default((CharSequence) gearName, (CharSequence) "720", false, 2, (Object) null) && (bitRate == null || bitRate.getBitRate() > bitRate2.getBitRate())) {
                        bitRate = bitRate2;
                    }
                }
                if (bitRate != null) {
                    list.clear();
                    list.add(bitRate);
                    ABConfig.LIZ.getClass();
                    if (!ABConfig.LIZJ()) {
                    }
                }
                if (!z && bitRate != null && (str = bitRate.videoExtra) != null) {
                    try {
                        String strOptString = new JSONObject(str).optString("audio_file_id");
                        Video video = aweme.getVideo();
                        if (video != null && (list2 = video.bitRateAudio) != null) {
                            for (BitrateAudioStruct bitrateAudioStruct : list2) {
                                BitrateMetaStruct bitrateMetaStruct = bitrateAudioStruct.audioMeta;
                                if (bitrateMetaStruct != null) {
                                    str2 = bitrateMetaStruct.fileId;
                                } else {
                                    str2 = null;
                                }
                                if (Intrinsics.areEqual(str2, strOptString)) {
                                    Video video2 = aweme.getVideo();
                                    if (video2 != null && (list4 = video2.bitRateAudio) != null) {
                                        list4.clear();
                                    }
                                    Video video3 = aweme.getVideo();
                                    if (video3 != null && (list3 = video3.bitRateAudio) != null) {
                                        list3.add(bitrateAudioStruct);
                                        return;
                                    }
                                    return;
                                }
                            }
                            return;
                        }
                        return;
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.ca.loa.vid248", "remred2bit2ratfogol1hou4", "java/lang/Exception", ProfileManager.VERSION);
                        return;
                    }
                }
                return;
            }
            bitRate = null;
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                BitRate bitRate3 = (BitRate) it2.next();
                if (bitRate3 != null && !C410370FwG.LIZ(bitRate3.urlList()) && (bitRate == null || bitRate.getBitRate() < bitRate3.getBitRate())) {
                    bitRate = bitRate3;
                }
            }
            if (bitRate != null) {
                list.clear();
                list.add(bitRate);
            }
            if (!z) {
            }
        }
    }
}
