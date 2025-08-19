package X;

import android.text.TextUtils;
import android.util.LruCache;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.portrait.api.PortraitCenterService;
import com.ss.android.ugc.aweme.audio.AudioUtils;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.ml.ab.SmartVolumeAdjustmentConfig;
import com.ss.android.ugc.aweme.ml.infra.PortraitFilterConfig;
import com.ss.ugc.aweme.VideoTagStruct;
import com.ss.ugc.clientai.core.api.SmartInputData;
import com.ss.ugc.clientai.core.api.SmartOutputData;
import com.ss.ugc.clientai.core.api.SmartService;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsJVMKt;
import org.json.JSONObject;

/* renamed from: X.133f, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C199900133f extends SmartService implements InterfaceC19936012sd {
    public static final /* synthetic */ int r = 0;
    public boolean e;
    public SmartVolumeAdjustmentConfig f;
    public SmartService g;
    public int h;
    public boolean i;
    public long j;
    public long k;
    public final float l;

    /* renamed from: m, reason: collision with root package name */
    public final int f4054m;
    public float n;
    public float o;
    public int p;
    public final LruCache<String, SmartOutputData> q;

    @Override // com.ss.ugc.clientai.core.api.SmartService
    public final void LJIIIZ() {
        SmartService smartService = this.g;
        if (smartService != null) {
            smartService.LJIIIZ();
        }
    }

    @Override // com.ss.ugc.clientai.core.api.SmartService
    public final SmartOutputData LJII() {
        SmartService smartService;
        if (this.i || (smartService = this.g) == null) {
            return null;
        }
        return smartService.LJII();
    }

    @Override // com.ss.ugc.clientai.core.api.SmartService
    public final boolean enable() {
        SmartService smartService = this.g;
        if (smartService != null) {
            return smartService.enable();
        }
        return false;
    }

    public C199900133f() {
        super("smart_volume_adjustment");
        this.l = -12.0f;
        this.f4054m = -1;
        this.n = -7.0f;
        this.o = -14.0f;
        this.q = new LruCache<>(100);
    }

    public final SmartOutputData LJIILJJIL() {
        List<SmartVolumeAdjustmentConfig.VolumeChangeConfig> volumeChangeConfig;
        SmartVolumeAdjustmentConfig smartVolumeAdjustmentConfig = this.f;
        if (smartVolumeAdjustmentConfig != null && (volumeChangeConfig = smartVolumeAdjustmentConfig.getVolumeChangeConfig()) != null && volumeChangeConfig.size() > 1) {
            float fLIZLLL = C199939134s.LIZLLL();
            int soundOutputDevice = AudioUtils.getSoundOutputDevice(AppContextManager.INSTANCE.getApplicationContext());
            if (soundOutputDevice != 0) {
                if (soundOutputDevice == 1 || soundOutputDevice == 2) {
                    return LJJI(fLIZLLL + volumeChangeConfig.get(1).getLufsChange(), volumeChangeConfig.get(1).getDynamic(), true);
                }
            } else {
                return LJJI(fLIZLLL + volumeChangeConfig.get(0).getLufsChange(), volumeChangeConfig.get(0).getDynamic(), true);
            }
        }
        return LJJI(this.l, this.f4054m, false);
    }

    public final SmartOutputData LJIJ() {
        List<SmartVolumeAdjustmentConfig.VolumeChangeConfig> volumeChangeConfig;
        SmartVolumeAdjustmentConfig smartVolumeAdjustmentConfig = this.f;
        if (smartVolumeAdjustmentConfig != null && (volumeChangeConfig = smartVolumeAdjustmentConfig.getVolumeChangeConfig()) != null && volumeChangeConfig.size() > 1) {
            float fLIZLLL = C199939134s.LIZLLL();
            Integer numLIZ = C522850KVs.LIZ();
            if (numLIZ != null && numLIZ.intValue() == 1) {
                return LJJI(fLIZLLL + volumeChangeConfig.get(0).getLufsChange(), volumeChangeConfig.get(0).getDynamic(), true);
            }
        }
        return LJJI(this.l, this.f4054m, false);
    }

    public final SmartOutputData LJIL() {
        List<SmartVolumeAdjustmentConfig.VolumeChangeConfig> volumeChangeConfig;
        SmartVolumeAdjustmentConfig smartVolumeAdjustmentConfig = this.f;
        if (smartVolumeAdjustmentConfig != null && (volumeChangeConfig = smartVolumeAdjustmentConfig.getVolumeChangeConfig()) != null && volumeChangeConfig.size() > 1) {
            float fLIZLLL = C199939134s.LIZLLL();
            String str = C13B5.LIZ;
            if (NetworkUtils.isWifi(AppContextManager.INSTANCE.getApplicationContext())) {
                return LJJI(fLIZLLL + volumeChangeConfig.get(0).getLufsChange(), volumeChangeConfig.get(0).getDynamic(), true);
            }
            return LJJI(fLIZLLL + volumeChangeConfig.get(1).getLufsChange(), volumeChangeConfig.get(1).getDynamic(), true);
        }
        return LJJI(this.l, this.f4054m, false);
    }

    public final SmartOutputData LJIJJLI() {
        List<SmartVolumeAdjustmentConfig.VolumeChangeConfig> volumeChangeConfig;
        SmartVolumeAdjustmentConfig smartVolumeAdjustmentConfig = this.f;
        if (smartVolumeAdjustmentConfig != null && (volumeChangeConfig = smartVolumeAdjustmentConfig.getVolumeChangeConfig()) != null && volumeChangeConfig.size() > 3) {
            float fLIZLLL = C199939134s.LIZLLL();
            AppContextManager appContextManager = AppContextManager.INSTANCE;
            double currentMusicVolume = AudioUtils.getCurrentMusicVolume(appContextManager.getApplicationContext());
            double musicMaxVolume = AudioUtils.getMusicMaxVolume(appContextManager.getApplicationContext());
            if (musicMaxVolume > 0.0d) {
                double d = currentMusicVolume / musicMaxVolume;
                if (d < 0.25d && d >= 0.0d) {
                    return LJJI(fLIZLLL + volumeChangeConfig.get(0).getLufsChange(), volumeChangeConfig.get(0).getDynamic(), true);
                }
                if (d < 0.5d && d >= 0.25d) {
                    return LJJI(fLIZLLL + volumeChangeConfig.get(1).getLufsChange(), volumeChangeConfig.get(1).getDynamic(), true);
                }
                if (d < 0.75d && d >= 0.5d) {
                    return LJJI(fLIZLLL + volumeChangeConfig.get(2).getLufsChange(), volumeChangeConfig.get(2).getDynamic(), true);
                }
                if (d >= 0.75d) {
                    return LJJI(fLIZLLL + volumeChangeConfig.get(3).getLufsChange(), volumeChangeConfig.get(3).getDynamic(), true);
                }
            }
        }
        return LJJI(this.l, this.f4054m, false);
    }

    public final SmartOutputData LJIILLIIL() {
        List<SmartVolumeAdjustmentConfig.VolumeChangeConfig> volumeChangeConfig;
        List<Integer> nightList;
        List<Integer> morningList;
        Boolean boolValueOf;
        boolean z;
        List<Integer> morningList2;
        SmartVolumeAdjustmentConfig smartVolumeAdjustmentConfig;
        List<String> morningHarList;
        List<Integer> nightList2;
        SmartVolumeAdjustmentConfig smartVolumeAdjustmentConfig2;
        List<String> nightHarList;
        List<Integer> morningList3;
        List<Integer> nightList3;
        SmartVolumeAdjustmentConfig smartVolumeAdjustmentConfig3 = this.f;
        if (smartVolumeAdjustmentConfig3 != null && (volumeChangeConfig = smartVolumeAdjustmentConfig3.getVolumeChangeConfig()) != null && volumeChangeConfig.size() > 1) {
            float fLIZLLL = C199939134s.LIZLLL();
            C19952112vE.LJII();
            int i = C19952112vE.LIZ;
            PortraitCenterService.LJIIJ.getClass();
            String strLIZJ = C19929112rW.LIZ().LIZJ("cl_ai_har");
            if (strLIZJ == null) {
                strLIZJ = "";
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("adjustByHar nightList:");
            SmartVolumeAdjustmentConfig smartVolumeAdjustmentConfig4 = this.f;
            Boolean boolValueOf2 = null;
            if (smartVolumeAdjustmentConfig4 != null) {
                nightList = smartVolumeAdjustmentConfig4.getNightList();
            } else {
                nightList = null;
            }
            sb.append(nightList);
            sb.append(" morningList:");
            SmartVolumeAdjustmentConfig smartVolumeAdjustmentConfig5 = this.f;
            if (smartVolumeAdjustmentConfig5 != null) {
                morningList = smartVolumeAdjustmentConfig5.getMorningList();
            } else {
                morningList = null;
            }
            sb.append(morningList);
            sb.append(" hour:");
            sb.append(i);
            sb.append(" isNight:");
            SmartVolumeAdjustmentConfig smartVolumeAdjustmentConfig6 = this.f;
            if (smartVolumeAdjustmentConfig6 != null && (nightList3 = smartVolumeAdjustmentConfig6.getNightList()) != null) {
                boolValueOf = Boolean.valueOf(nightList3.contains(Integer.valueOf(i)));
            } else {
                boolValueOf = null;
            }
            sb.append(boolValueOf);
            sb.append(" isMorning:");
            SmartVolumeAdjustmentConfig smartVolumeAdjustmentConfig7 = this.f;
            if (smartVolumeAdjustmentConfig7 != null && (morningList3 = smartVolumeAdjustmentConfig7.getMorningList()) != null) {
                boolValueOf2 = Boolean.valueOf(morningList3.contains(Integer.valueOf(i)));
            }
            sb.append(boolValueOf2);
            sb.append(" har:");
            sb.append(strLIZJ);
            sb.append(" lying:");
            sb.append(TextUtils.equals(strLIZJ, "3"));
            sb.append(" walk/car:");
            if (!TextUtils.equals(strLIZJ, ProfileManager.VERSION) && !TextUtils.equals(strLIZJ, "2")) {
                z = false;
            } else {
                z = true;
            }
            sb.append(z);
            StringBuilderCache.release(sb);
            SmartVolumeAdjustmentConfig smartVolumeAdjustmentConfig8 = this.f;
            if (smartVolumeAdjustmentConfig8 != null && (nightList2 = smartVolumeAdjustmentConfig8.getNightList()) != null && nightList2.contains(Integer.valueOf(i)) && (smartVolumeAdjustmentConfig2 = this.f) != null && (nightHarList = smartVolumeAdjustmentConfig2.getNightHarList()) != null && nightHarList.contains(strLIZJ)) {
                return LJJI(fLIZLLL + volumeChangeConfig.get(0).getLufsChange(), volumeChangeConfig.get(0).getDynamic(), true);
            }
            SmartVolumeAdjustmentConfig smartVolumeAdjustmentConfig9 = this.f;
            if (smartVolumeAdjustmentConfig9 != null && (morningList2 = smartVolumeAdjustmentConfig9.getMorningList()) != null && morningList2.contains(Integer.valueOf(i)) && (smartVolumeAdjustmentConfig = this.f) != null && (morningHarList = smartVolumeAdjustmentConfig.getMorningHarList()) != null && morningHarList.contains(strLIZJ)) {
                return LJJI(fLIZLLL + volumeChangeConfig.get(1).getLufsChange(), volumeChangeConfig.get(1).getDynamic(), true);
            }
        }
        return LJJI(this.l, this.f4054m, false);
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x0048, code lost:
    
        if (r2 < 0.0f) goto L23;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.ss.ugc.clientai.core.api.SmartOutputData LJIILL(com.ss.ugc.clientai.core.api.SmartInputData r6) {
        /*
            r5 = this;
            r4 = 0
            if (r6 == 0) goto L55
            java.util.Map<java.lang.String, java.lang.Object> r1 = r6.LJ
            if (r1 == 0) goto L55
            java.lang.String r0 = "target_aid"
            java.util.HashMap r1 = (java.util.HashMap) r1
            java.lang.Object r0 = r1.get(r0)
        Lf:
            java.lang.String r0 = (java.lang.String) r0
            com.ss.android.ugc.aweme.feed.model.Aweme r3 = X.C19948912ui.LIZ(r0)
            if (r3 == 0) goto L57
            boolean r0 = r3.isAd()
            if (r0 != 0) goto L57
            java.lang.String r2 = X.C19890112lE.LIZ
            int r1 = X.C19890112lE.LIZIZ
            boolean r0 = X.C19L1.LIZIZ(r2, r3, r1)
            if (r0 != 0) goto L37
            boolean r0 = X.C19L1.LIZJ(r2, r3, r1)
            if (r0 != 0) goto L37
            com.ss.android.ugc.aweme.commerce.service.ICommerceService r0 = X.C1027220cjF.LIZIZ()
            boolean r0 = r0.showECAnchor(r3)
            if (r0 == 0) goto L57
        L37:
            com.ss.android.ugc.aweme.ml.ab.SmartVolumeAdjustmentConfig r0 = r5.f
            if (r0 == 0) goto L52
            com.ss.android.ugc.aweme.ml.ab.SmartVolumeAdjustmentConfig$EcommerceAudioConfig r0 = r0.getEcommerceAudioConfig()
            if (r0 == 0) goto L52
            float r2 = r0.getTargetLufs()
            r0 = 0
            int r0 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r0 >= 0) goto L57
        L4a:
            r1 = 1
            int r0 = r5.f4054m
            com.ss.ugc.clientai.core.api.SmartOutputData r0 = r5.LJJI(r2, r0, r1)
            return r0
        L52:
            r2 = -1052770304(0xffffffffc1400000, float:-12.0)
            goto L4a
        L55:
            r0 = r4
            goto Lf
        L57:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C199900133f.LJIILL(com.ss.ugc.clientai.core.api.SmartInputData):com.ss.ugc.clientai.core.api.SmartOutputData");
    }

    public final boolean LJJ(SmartInputData smartInputData) {
        SmartVolumeAdjustmentConfig smartVolumeAdjustmentConfig;
        Object obj;
        Map<String, Object> mapImportantMap;
        if (!enable() || (smartVolumeAdjustmentConfig = this.f) == null) {
            return true;
        }
        int i = smartVolumeAdjustmentConfig.skipCount;
        if (i > 0 && this.h < i) {
            if (smartInputData != null && (mapImportantMap = smartInputData.importantMap()) != null) {
                obj = mapImportantMap.get("moment");
            } else {
                obj = null;
            }
            if (TextUtils.equals(String.valueOf(obj), "play")) {
                this.h++;
                return true;
            }
        }
        if (smartVolumeAdjustmentConfig.runTimeGap > 0) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (jCurrentTimeMillis - this.j < smartVolumeAdjustmentConfig.runTimeGap) {
                return true;
            }
            this.j = jCurrentTimeMillis;
        }
        PortraitFilterConfig filters = smartVolumeAdjustmentConfig.getFilters();
        if (filters != null) {
            PortraitFilterConfig.Companion.getClass();
            if (!C1760140vnN.LIZ(filters)) {
                this.i = true;
                return true;
            }
            this.i = false;
        }
        return false;
    }

    public final SmartOutputData LJIJJ(SmartInputData smartInputData) {
        List<SmartVolumeAdjustmentConfig.VolumeChangeConfig> volumeChangeConfig;
        Object obj;
        Map<String, Object> map;
        List<VideoTagStruct> list;
        List<Long> videoTagsForIncrease;
        Boolean boolValueOf;
        List<Long> videoTagsForDecrease;
        Boolean boolValueOf2;
        List<Long> videoTagsForDecrease2;
        List<Long> videoTagsForIncrease2;
        List<Long> videoTagsForDecrease3;
        List<Long> videoTagsForIncrease3;
        Map<String, Object> map2;
        SmartVolumeAdjustmentConfig smartVolumeAdjustmentConfig = this.f;
        if (smartVolumeAdjustmentConfig != null && (volumeChangeConfig = smartVolumeAdjustmentConfig.getVolumeChangeConfig()) != null && volumeChangeConfig.size() > 1) {
            float fLIZLLL = C199939134s.LIZLLL();
            Object obj2 = null;
            if (smartInputData != null && (map2 = smartInputData.LJ) != null) {
                obj = ((HashMap) map2).get("target_aid");
            } else {
                obj = null;
            }
            Aweme awemeLIZ = C19948912ui.LIZ((String) obj);
            if (awemeLIZ != null && (list = awemeLIZ.videoTag) != null) {
                for (VideoTagStruct videoTagStruct : list) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("adjustByVideoTag videoTagsForIncrease:");
                    SmartVolumeAdjustmentConfig smartVolumeAdjustmentConfig2 = this.f;
                    if (smartVolumeAdjustmentConfig2 != null) {
                        videoTagsForIncrease = smartVolumeAdjustmentConfig2.getVideoTagsForIncrease();
                    } else {
                        videoTagsForIncrease = null;
                    }
                    sb.append(videoTagsForIncrease);
                    sb.append(" tagId:");
                    sb.append(videoTagStruct.tagId);
                    sb.append(" containTag:");
                    SmartVolumeAdjustmentConfig smartVolumeAdjustmentConfig3 = this.f;
                    if (smartVolumeAdjustmentConfig3 != null && (videoTagsForIncrease3 = smartVolumeAdjustmentConfig3.getVideoTagsForIncrease()) != null) {
                        boolValueOf = Boolean.valueOf(videoTagsForIncrease3.contains(Long.valueOf(videoTagStruct.tagId)));
                    } else {
                        boolValueOf = null;
                    }
                    sb.append(boolValueOf);
                    StringBuilderCache.release(sb);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("adjustByVideoTag videoTagsForDecrease:");
                    SmartVolumeAdjustmentConfig smartVolumeAdjustmentConfig4 = this.f;
                    if (smartVolumeAdjustmentConfig4 != null) {
                        videoTagsForDecrease = smartVolumeAdjustmentConfig4.getVideoTagsForDecrease();
                    } else {
                        videoTagsForDecrease = null;
                    }
                    sb2.append(videoTagsForDecrease);
                    sb2.append(" tagId:");
                    sb2.append(videoTagStruct.tagId);
                    sb2.append(" containTag:");
                    SmartVolumeAdjustmentConfig smartVolumeAdjustmentConfig5 = this.f;
                    if (smartVolumeAdjustmentConfig5 != null && (videoTagsForDecrease3 = smartVolumeAdjustmentConfig5.getVideoTagsForDecrease()) != null) {
                        boolValueOf2 = Boolean.valueOf(videoTagsForDecrease3.contains(Long.valueOf(videoTagStruct.tagId)));
                    } else {
                        boolValueOf2 = null;
                    }
                    sb2.append(boolValueOf2);
                    StringBuilderCache.release(sb2);
                    SmartVolumeAdjustmentConfig smartVolumeAdjustmentConfig6 = this.f;
                    if (smartVolumeAdjustmentConfig6 != null && (videoTagsForIncrease2 = smartVolumeAdjustmentConfig6.getVideoTagsForIncrease()) != null && videoTagsForIncrease2.contains(Long.valueOf(videoTagStruct.tagId))) {
                        return LJJI(fLIZLLL + volumeChangeConfig.get(0).getLufsChange(), volumeChangeConfig.get(0).getDynamic(), true);
                    }
                    SmartVolumeAdjustmentConfig smartVolumeAdjustmentConfig7 = this.f;
                    if (smartVolumeAdjustmentConfig7 != null && (videoTagsForDecrease2 = smartVolumeAdjustmentConfig7.getVideoTagsForDecrease()) != null && videoTagsForDecrease2.contains(Long.valueOf(videoTagStruct.tagId))) {
                        return LJJI(fLIZLLL + volumeChangeConfig.get(1).getLufsChange(), volumeChangeConfig.get(1).getDynamic(), true);
                    }
                }
            }
            if (smartInputData != null && (map = smartInputData.LJ) != null) {
                obj2 = ((HashMap) map).get("video_type");
            }
            if (TextUtils.equals((String) obj2, "music")) {
                return LJJI(fLIZLLL + volumeChangeConfig.get(0).getLufsChange(), volumeChangeConfig.get(0).getDynamic(), true);
            }
        }
        return LJJI(this.l, this.f4054m, false);
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0131 A[Catch: all -> 0x0185, TryCatch #0 {all -> 0x0185, blocks: (B:58:0x00b2, B:60:0x00b6, B:62:0x00bc, B:64:0x00c2, B:66:0x00c6, B:68:0x00cc, B:69:0x00d0, B:71:0x00d4, B:73:0x00dc, B:75:0x00e2, B:76:0x00e6, B:81:0x00f5, B:83:0x00f9, B:85:0x00ff, B:87:0x0103, B:88:0x0109, B:90:0x0111, B:92:0x0117, B:94:0x0121, B:98:0x012d, B:100:0x0131, B:102:0x0137, B:104:0x013d, B:107:0x0144, B:109:0x0148, B:111:0x014e, B:113:0x0154, B:115:0x015a, B:119:0x0162, B:122:0x016a, B:124:0x0174, B:125:0x0177, B:127:0x017f), top: B:137:0x00b2 }] */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0148 A[Catch: all -> 0x0185, TryCatch #0 {all -> 0x0185, blocks: (B:58:0x00b2, B:60:0x00b6, B:62:0x00bc, B:64:0x00c2, B:66:0x00c6, B:68:0x00cc, B:69:0x00d0, B:71:0x00d4, B:73:0x00dc, B:75:0x00e2, B:76:0x00e6, B:81:0x00f5, B:83:0x00f9, B:85:0x00ff, B:87:0x0103, B:88:0x0109, B:90:0x0111, B:92:0x0117, B:94:0x0121, B:98:0x012d, B:100:0x0131, B:102:0x0137, B:104:0x013d, B:107:0x0144, B:109:0x0148, B:111:0x014e, B:113:0x0154, B:115:0x015a, B:119:0x0162, B:122:0x016a, B:124:0x0174, B:125:0x0177, B:127:0x017f), top: B:137:0x00b2 }] */
    /* JADX WARN: Removed duplicated region for block: B:115:0x015a A[Catch: all -> 0x0185, TryCatch #0 {all -> 0x0185, blocks: (B:58:0x00b2, B:60:0x00b6, B:62:0x00bc, B:64:0x00c2, B:66:0x00c6, B:68:0x00cc, B:69:0x00d0, B:71:0x00d4, B:73:0x00dc, B:75:0x00e2, B:76:0x00e6, B:81:0x00f5, B:83:0x00f9, B:85:0x00ff, B:87:0x0103, B:88:0x0109, B:90:0x0111, B:92:0x0117, B:94:0x0121, B:98:0x012d, B:100:0x0131, B:102:0x0137, B:104:0x013d, B:107:0x0144, B:109:0x0148, B:111:0x014e, B:113:0x0154, B:115:0x015a, B:119:0x0162, B:122:0x016a, B:124:0x0174, B:125:0x0177, B:127:0x017f), top: B:137:0x00b2 }] */
    /* JADX WARN: Removed duplicated region for block: B:116:0x015d  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0160 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0174 A[Catch: all -> 0x0185, TryCatch #0 {all -> 0x0185, blocks: (B:58:0x00b2, B:60:0x00b6, B:62:0x00bc, B:64:0x00c2, B:66:0x00c6, B:68:0x00cc, B:69:0x00d0, B:71:0x00d4, B:73:0x00dc, B:75:0x00e2, B:76:0x00e6, B:81:0x00f5, B:83:0x00f9, B:85:0x00ff, B:87:0x0103, B:88:0x0109, B:90:0x0111, B:92:0x0117, B:94:0x0121, B:98:0x012d, B:100:0x0131, B:102:0x0137, B:104:0x013d, B:107:0x0144, B:109:0x0148, B:111:0x014e, B:113:0x0154, B:115:0x015a, B:119:0x0162, B:122:0x016a, B:124:0x0174, B:125:0x0177, B:127:0x017f), top: B:137:0x00b2 }] */
    /* JADX WARN: Removed duplicated region for block: B:127:0x017f A[Catch: all -> 0x0185, TRY_LEAVE, TryCatch #0 {all -> 0x0185, blocks: (B:58:0x00b2, B:60:0x00b6, B:62:0x00bc, B:64:0x00c2, B:66:0x00c6, B:68:0x00cc, B:69:0x00d0, B:71:0x00d4, B:73:0x00dc, B:75:0x00e2, B:76:0x00e6, B:81:0x00f5, B:83:0x00f9, B:85:0x00ff, B:87:0x0103, B:88:0x0109, B:90:0x0111, B:92:0x0117, B:94:0x0121, B:98:0x012d, B:100:0x0131, B:102:0x0137, B:104:0x013d, B:107:0x0144, B:109:0x0148, B:111:0x014e, B:113:0x0154, B:115:0x015a, B:119:0x0162, B:122:0x016a, B:124:0x0174, B:125:0x0177, B:127:0x017f), top: B:137:0x00b2 }] */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0199  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00b6 A[Catch: all -> 0x0185, TryCatch #0 {all -> 0x0185, blocks: (B:58:0x00b2, B:60:0x00b6, B:62:0x00bc, B:64:0x00c2, B:66:0x00c6, B:68:0x00cc, B:69:0x00d0, B:71:0x00d4, B:73:0x00dc, B:75:0x00e2, B:76:0x00e6, B:81:0x00f5, B:83:0x00f9, B:85:0x00ff, B:87:0x0103, B:88:0x0109, B:90:0x0111, B:92:0x0117, B:94:0x0121, B:98:0x012d, B:100:0x0131, B:102:0x0137, B:104:0x013d, B:107:0x0144, B:109:0x0148, B:111:0x014e, B:113:0x0154, B:115:0x015a, B:119:0x0162, B:122:0x016a, B:124:0x0174, B:125:0x0177, B:127:0x017f), top: B:137:0x00b2 }] */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00d4 A[Catch: all -> 0x0185, TryCatch #0 {all -> 0x0185, blocks: (B:58:0x00b2, B:60:0x00b6, B:62:0x00bc, B:64:0x00c2, B:66:0x00c6, B:68:0x00cc, B:69:0x00d0, B:71:0x00d4, B:73:0x00dc, B:75:0x00e2, B:76:0x00e6, B:81:0x00f5, B:83:0x00f9, B:85:0x00ff, B:87:0x0103, B:88:0x0109, B:90:0x0111, B:92:0x0117, B:94:0x0121, B:98:0x012d, B:100:0x0131, B:102:0x0137, B:104:0x013d, B:107:0x0144, B:109:0x0148, B:111:0x014e, B:113:0x0154, B:115:0x015a, B:119:0x0162, B:122:0x016a, B:124:0x0174, B:125:0x0177, B:127:0x017f), top: B:137:0x00b2 }] */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00f9 A[Catch: all -> 0x0185, TryCatch #0 {all -> 0x0185, blocks: (B:58:0x00b2, B:60:0x00b6, B:62:0x00bc, B:64:0x00c2, B:66:0x00c6, B:68:0x00cc, B:69:0x00d0, B:71:0x00d4, B:73:0x00dc, B:75:0x00e2, B:76:0x00e6, B:81:0x00f5, B:83:0x00f9, B:85:0x00ff, B:87:0x0103, B:88:0x0109, B:90:0x0111, B:92:0x0117, B:94:0x0121, B:98:0x012d, B:100:0x0131, B:102:0x0137, B:104:0x013d, B:107:0x0144, B:109:0x0148, B:111:0x014e, B:113:0x0154, B:115:0x015a, B:119:0x0162, B:122:0x016a, B:124:0x0174, B:125:0x0177, B:127:0x017f), top: B:137:0x00b2 }] */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0103 A[Catch: all -> 0x0185, TryCatch #0 {all -> 0x0185, blocks: (B:58:0x00b2, B:60:0x00b6, B:62:0x00bc, B:64:0x00c2, B:66:0x00c6, B:68:0x00cc, B:69:0x00d0, B:71:0x00d4, B:73:0x00dc, B:75:0x00e2, B:76:0x00e6, B:81:0x00f5, B:83:0x00f9, B:85:0x00ff, B:87:0x0103, B:88:0x0109, B:90:0x0111, B:92:0x0117, B:94:0x0121, B:98:0x012d, B:100:0x0131, B:102:0x0137, B:104:0x013d, B:107:0x0144, B:109:0x0148, B:111:0x014e, B:113:0x0154, B:115:0x015a, B:119:0x0162, B:122:0x016a, B:124:0x0174, B:125:0x0177, B:127:0x017f), top: B:137:0x00b2 }] */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0128  */
    @Override // com.ss.ugc.clientai.core.api.SmartService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.ss.ugc.clientai.core.api.SmartOutputData runSync(com.ss.ugc.clientai.core.api.SmartInputData r8) {
        /*
            Method dump skipped, instructions count: 420
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C199900133f.runSync(com.ss.ugc.clientai.core.api.SmartInputData):com.ss.ugc.clientai.core.api.SmartOutputData");
    }

    public final SmartOutputData LJIIZILJ(SmartInputData smartInputData) {
        List<SmartVolumeAdjustmentConfig.VolumeChangeConfig> volumeChangeConfig;
        Object obj;
        Object obj2;
        SmartVolumeAdjustmentConfig smartVolumeAdjustmentConfig;
        SmartVolumeAdjustmentConfig smartVolumeAdjustmentConfig2;
        SmartVolumeAdjustmentConfig.VolumePortraitConfig volumePortraitConfig;
        Aweme awemeLIZ;
        JSONObject metaJson;
        Float fValueOf;
        Float fValueOf2;
        Float fValueOf3;
        String str;
        String str2;
        String str3;
        SmartVolumeAdjustmentConfig smartVolumeAdjustmentConfig3;
        String label;
        Map<String, Object> map;
        JSONObject metaJson2;
        List<String> audioTypeList;
        JSONObject videoTagsV2Json;
        Object objOpt;
        Number number;
        List<Long> videoTagsForIncrease;
        Boolean boolValueOf;
        List<Long> videoTagsForDecrease;
        Boolean boolValueOf2;
        List<Long> videoTagsForDecrease2;
        List<Long> videoTagsForIncrease2;
        List<Long> videoTagsForDecrease3;
        List<Long> videoTagsForIncrease3;
        List<Long> videoTagsForIncrease4;
        Boolean boolValueOf3;
        List<Long> videoTagsForDecrease4;
        Boolean boolValueOf4;
        List<Long> videoTagsForDecrease5;
        List<Long> videoTagsForIncrease5;
        List<Long> videoTagsForDecrease6;
        List<Long> videoTagsForIncrease6;
        Map<String, Object> map2;
        SmartVolumeAdjustmentConfig smartVolumeAdjustmentConfig4 = this.f;
        if (smartVolumeAdjustmentConfig4 != null && (volumeChangeConfig = smartVolumeAdjustmentConfig4.getVolumeChangeConfig()) != null && volumeChangeConfig.size() > 6) {
            float fLIZLLL = C199939134s.LIZLLL();
            if (smartInputData != null && (map2 = smartInputData.LJ) != null) {
                obj = ((HashMap) map2).get("target_aid");
            } else {
                obj = null;
            }
            String str4 = (String) obj;
            Aweme awemeLIZ2 = C19948912ui.LIZ(str4);
            if (awemeLIZ2 != null) {
                List<VideoTagStruct> list = awemeLIZ2.videoTag;
                if (list != null) {
                    for (VideoTagStruct videoTagStruct : list) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("adjustByMulti videoTagsForIncrease:");
                        SmartVolumeAdjustmentConfig smartVolumeAdjustmentConfig5 = this.f;
                        if (smartVolumeAdjustmentConfig5 != null) {
                            videoTagsForIncrease4 = smartVolumeAdjustmentConfig5.getVideoTagsForIncrease();
                        } else {
                            videoTagsForIncrease4 = null;
                        }
                        sb.append(videoTagsForIncrease4);
                        sb.append(" tagId:");
                        sb.append(videoTagStruct.tagId);
                        sb.append(" containTag:");
                        SmartVolumeAdjustmentConfig smartVolumeAdjustmentConfig6 = this.f;
                        if (smartVolumeAdjustmentConfig6 != null && (videoTagsForIncrease6 = smartVolumeAdjustmentConfig6.getVideoTagsForIncrease()) != null) {
                            boolValueOf3 = Boolean.valueOf(videoTagsForIncrease6.contains(Long.valueOf(videoTagStruct.tagId)));
                        } else {
                            boolValueOf3 = null;
                        }
                        sb.append(boolValueOf3);
                        StringBuilderCache.release(sb);
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("adjustByMulti videoTagsForDecrease:");
                        SmartVolumeAdjustmentConfig smartVolumeAdjustmentConfig7 = this.f;
                        if (smartVolumeAdjustmentConfig7 != null) {
                            videoTagsForDecrease4 = smartVolumeAdjustmentConfig7.getVideoTagsForDecrease();
                        } else {
                            videoTagsForDecrease4 = null;
                        }
                        sb2.append(videoTagsForDecrease4);
                        sb2.append(" tagId:");
                        sb2.append(videoTagStruct.tagId);
                        sb2.append(" containTag:");
                        SmartVolumeAdjustmentConfig smartVolumeAdjustmentConfig8 = this.f;
                        if (smartVolumeAdjustmentConfig8 != null && (videoTagsForDecrease6 = smartVolumeAdjustmentConfig8.getVideoTagsForDecrease()) != null) {
                            boolValueOf4 = Boolean.valueOf(videoTagsForDecrease6.contains(Long.valueOf(videoTagStruct.tagId)));
                        } else {
                            boolValueOf4 = null;
                        }
                        sb2.append(boolValueOf4);
                        StringBuilderCache.release(sb2);
                        SmartVolumeAdjustmentConfig smartVolumeAdjustmentConfig9 = this.f;
                        if (smartVolumeAdjustmentConfig9 != null && (videoTagsForIncrease5 = smartVolumeAdjustmentConfig9.getVideoTagsForIncrease()) != null && videoTagsForIncrease5.contains(Long.valueOf(videoTagStruct.tagId))) {
                            return LJJI(fLIZLLL + volumeChangeConfig.get(0).getLufsChange(), volumeChangeConfig.get(0).getDynamic(), true);
                        }
                        SmartVolumeAdjustmentConfig smartVolumeAdjustmentConfig10 = this.f;
                        if (smartVolumeAdjustmentConfig10 != null && (videoTagsForDecrease5 = smartVolumeAdjustmentConfig10.getVideoTagsForDecrease()) != null && videoTagsForDecrease5.contains(Long.valueOf(videoTagStruct.tagId))) {
                            return LJJI(fLIZLLL + volumeChangeConfig.get(1).getLufsChange(), volumeChangeConfig.get(1).getDynamic(), true);
                        }
                    }
                }
                SmartVolumeAdjustmentConfig smartVolumeAdjustmentConfig11 = this.f;
                if (smartVolumeAdjustmentConfig11 != null && smartVolumeAdjustmentConfig11.getUseTagV2() && (videoTagsV2Json = awemeLIZ2.getVideoTagsV2Json()) != null) {
                    Iterator<String> itKeys = videoTagsV2Json.keys();
                    while (itKeys.hasNext()) {
                        JSONObject jSONObjectOptJSONObject = videoTagsV2Json.optJSONObject(itKeys.next());
                        if (jSONObjectOptJSONObject != null) {
                            objOpt = jSONObjectOptJSONObject.opt("tag_id");
                        } else {
                            objOpt = null;
                        }
                        if ((objOpt instanceof Number) && (number = (Number) objOpt) != null) {
                            long jLongValue = number.longValue();
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("adjustByMulti videoTagsForIncrease:");
                            SmartVolumeAdjustmentConfig smartVolumeAdjustmentConfig12 = this.f;
                            if (smartVolumeAdjustmentConfig12 != null) {
                                videoTagsForIncrease = smartVolumeAdjustmentConfig12.getVideoTagsForIncrease();
                            } else {
                                videoTagsForIncrease = null;
                            }
                            sb3.append(videoTagsForIncrease);
                            sb3.append(" tagIdV2:");
                            sb3.append(jLongValue);
                            sb3.append(" containTag:");
                            SmartVolumeAdjustmentConfig smartVolumeAdjustmentConfig13 = this.f;
                            if (smartVolumeAdjustmentConfig13 != null && (videoTagsForIncrease3 = smartVolumeAdjustmentConfig13.getVideoTagsForIncrease()) != null) {
                                boolValueOf = Boolean.valueOf(videoTagsForIncrease3.contains(Long.valueOf(jLongValue)));
                            } else {
                                boolValueOf = null;
                            }
                            sb3.append(boolValueOf);
                            StringBuilderCache.release(sb3);
                            StringBuilder sb4 = StringBuilderCache.get();
                            sb4.append("adjustByMulti videoTagsForDecrease:");
                            SmartVolumeAdjustmentConfig smartVolumeAdjustmentConfig14 = this.f;
                            if (smartVolumeAdjustmentConfig14 != null) {
                                videoTagsForDecrease = smartVolumeAdjustmentConfig14.getVideoTagsForDecrease();
                            } else {
                                videoTagsForDecrease = null;
                            }
                            sb4.append(videoTagsForDecrease);
                            sb4.append(" tagIdV2:");
                            sb4.append(jLongValue);
                            sb4.append(" containTag:");
                            SmartVolumeAdjustmentConfig smartVolumeAdjustmentConfig15 = this.f;
                            if (smartVolumeAdjustmentConfig15 != null && (videoTagsForDecrease3 = smartVolumeAdjustmentConfig15.getVideoTagsForDecrease()) != null) {
                                boolValueOf2 = Boolean.valueOf(videoTagsForDecrease3.contains(Long.valueOf(jLongValue)));
                            } else {
                                boolValueOf2 = null;
                            }
                            sb4.append(boolValueOf2);
                            StringBuilderCache.release(sb4);
                            SmartVolumeAdjustmentConfig smartVolumeAdjustmentConfig16 = this.f;
                            if (smartVolumeAdjustmentConfig16 != null && (videoTagsForIncrease2 = smartVolumeAdjustmentConfig16.getVideoTagsForIncrease()) != null && videoTagsForIncrease2.contains(Long.valueOf(jLongValue))) {
                                return LJJI(fLIZLLL + volumeChangeConfig.get(0).getLufsChange(), volumeChangeConfig.get(0).getDynamic(), true);
                            }
                            SmartVolumeAdjustmentConfig smartVolumeAdjustmentConfig17 = this.f;
                            if (smartVolumeAdjustmentConfig17 != null && (videoTagsForDecrease2 = smartVolumeAdjustmentConfig17.getVideoTagsForDecrease()) != null && videoTagsForDecrease2.contains(Long.valueOf(jLongValue))) {
                                return LJJI(fLIZLLL + volumeChangeConfig.get(1).getLufsChange(), volumeChangeConfig.get(1).getDynamic(), true);
                            }
                        }
                    }
                }
                SmartVolumeAdjustmentConfig smartVolumeAdjustmentConfig18 = this.f;
                if (smartVolumeAdjustmentConfig18 != null && smartVolumeAdjustmentConfig18.getJudgeAd() && awemeLIZ2.isAd()) {
                    return LJJI(fLIZLLL + volumeChangeConfig.get(2).getLufsChange(), volumeChangeConfig.get(2).getDynamic(), true);
                }
                SmartVolumeAdjustmentConfig smartVolumeAdjustmentConfig19 = this.f;
                if (smartVolumeAdjustmentConfig19 != null && smartVolumeAdjustmentConfig19.getJudgeAudio() && (metaJson2 = awemeLIZ2.getMetaJson()) != null) {
                    Object objOpt2 = metaJson2.opt("exp_sf");
                    if (!(objOpt2 instanceof String)) {
                        objOpt2 = null;
                    }
                    SmartVolumeAdjustmentConfig smartVolumeAdjustmentConfig20 = this.f;
                    if (smartVolumeAdjustmentConfig20 != null && (audioTypeList = smartVolumeAdjustmentConfig20.getAudioTypeList()) != null && CollectionsKt___CollectionsKt.contains(audioTypeList, objOpt2)) {
                        return LJJI(fLIZLLL + volumeChangeConfig.get(3).getLufsChange(), volumeChangeConfig.get(3).getDynamic(), true);
                    }
                }
            }
            if (smartInputData != null && (map = smartInputData.LJ) != null) {
                obj2 = ((HashMap) map).get("video_type");
            } else {
                obj2 = null;
            }
            if (TextUtils.equals((String) obj2, "music")) {
                return LJJI(fLIZLLL + volumeChangeConfig.get(0).getLufsChange(), volumeChangeConfig.get(0).getDynamic(), true);
            }
            SmartVolumeAdjustmentConfig smartVolumeAdjustmentConfig21 = this.f;
            if (smartVolumeAdjustmentConfig21 != null && smartVolumeAdjustmentConfig21.getJudgeDevice()) {
                int soundOutputDevice = AudioUtils.getSoundOutputDevice(AppContextManager.INSTANCE.getApplicationContext());
                if (soundOutputDevice != 0) {
                    if (soundOutputDevice == 1 || soundOutputDevice == 2) {
                        return LJJI(fLIZLLL + volumeChangeConfig.get(5).getLufsChange(), volumeChangeConfig.get(5).getDynamic(), true);
                    }
                } else {
                    return LJJI(fLIZLLL + volumeChangeConfig.get(4).getLufsChange(), volumeChangeConfig.get(4).getDynamic(), true);
                }
            }
            SmartVolumeAdjustmentConfig smartVolumeAdjustmentConfig22 = this.f;
            if (smartVolumeAdjustmentConfig22 != null && smartVolumeAdjustmentConfig22.getJudgeDefault()) {
                return LJJI(fLIZLLL + volumeChangeConfig.get(6).getLufsChange(), volumeChangeConfig.get(6).getDynamic(), true);
            }
            if (volumeChangeConfig.size() > 8 && (smartVolumeAdjustmentConfig3 = this.f) != null && smartVolumeAdjustmentConfig3.getJudgeOutdoor()) {
                SmartOutputData smartOutputDataLJII = C199903133i.LIZ.LJII();
                if (smartOutputDataLJII != null) {
                    label = smartOutputDataLJII.getLabel();
                } else {
                    label = null;
                }
                if (Intrinsics.areEqual(label, ProfileManager.VERSION)) {
                    return LJJI(fLIZLLL + volumeChangeConfig.get(7).getLufsChange(), volumeChangeConfig.get(7).getDynamic(), true);
                }
                if (Intrinsics.areEqual(label, "0")) {
                    return LJJI(fLIZLLL + volumeChangeConfig.get(8).getLufsChange(), volumeChangeConfig.get(8).getDynamic(), true);
                }
            }
            if (volumeChangeConfig.size() > 10 && (smartVolumeAdjustmentConfig = this.f) != null && smartVolumeAdjustmentConfig.getJudgeVolumePortrait() && (smartVolumeAdjustmentConfig2 = this.f) != null && (volumePortraitConfig = smartVolumeAdjustmentConfig2.getVolumePortraitConfig()) != null && volumePortraitConfig.getConfidenceKey() != null && volumePortraitConfig.getRatioKey() != null && volumePortraitConfig.getHistoryLufsKey() != null && (awemeLIZ = C19948912ui.LIZ(str4)) != null && (metaJson = awemeLIZ.getMetaJson()) != null) {
                Object objOpt3 = metaJson.opt(volumePortraitConfig.getRatioKey());
                if ((objOpt3 instanceof String) && (str3 = (String) objOpt3) != null) {
                    fValueOf = Float.valueOf(Float.parseFloat(str3));
                } else {
                    fValueOf = null;
                }
                Object objOpt4 = metaJson.opt(volumePortraitConfig.getConfidenceKey());
                if ((objOpt4 instanceof String) && (str2 = (String) objOpt4) != null) {
                    fValueOf2 = Float.valueOf(Float.parseFloat(str2));
                } else {
                    fValueOf2 = null;
                }
                Object objOpt5 = metaJson.opt(volumePortraitConfig.getHistoryLufsKey());
                if ((objOpt5 instanceof String) && (str = (String) objOpt5) != null) {
                    fValueOf3 = Float.valueOf(Float.parseFloat(str));
                } else {
                    fValueOf3 = null;
                }
                if (fValueOf != null && fValueOf2 != null && fValueOf3 != null) {
                    if (fValueOf3.floatValue() > -7.0f) {
                        fValueOf3 = Float.valueOf(-12.0f);
                    }
                    if (fValueOf.floatValue() > volumePortraitConfig.getIncreaseRatioThreshold() && fValueOf2.floatValue() > volumePortraitConfig.getConfidenceThreshold()) {
                        return LJJI(fValueOf3.floatValue() + volumeChangeConfig.get(9).getLufsChange(), volumeChangeConfig.get(9).getDynamic(), true);
                    }
                    if (fValueOf.floatValue() < volumePortraitConfig.getDecreaseRatioThreshold() && fValueOf2.floatValue() > volumePortraitConfig.getConfidenceThreshold()) {
                        return LJJI(fValueOf3.floatValue() + volumeChangeConfig.get(10).getLufsChange(), volumeChangeConfig.get(10).getDynamic(), true);
                    }
                }
            }
        }
        return LJJI(this.l, this.f4054m, false);
    }

    @Override // X.InterfaceC19936012sd
    public void onSmartCommonEvent(String type, C19948512ue c19948512ue) {
        SmartVolumeAdjustmentConfig smartVolumeAdjustmentConfig;
        Intrinsics.checkNotNullParameter(type, "type");
        if (Intrinsics.areEqual(type, "play_first_frame") && c19948512ue != null) {
            SmartVolumeAdjustmentConfig smartVolumeAdjustmentConfig2 = this.f;
            if ((smartVolumeAdjustmentConfig2 != null && smartVolumeAdjustmentConfig2.getOpenForTrack()) || ((smartVolumeAdjustmentConfig = this.f) != null && smartVolumeAdjustmentConfig.getTriggerByDefault())) {
                runAsync(C199875132g.LJFF(C19947612uV.LIZ(c19948512ue), c19948512ue.LJIIIZ("enterType")), new SmartService.Callback() { // from class: X.12w4
                    @Override // com.ss.ugc.clientai.core.api.SmartService.Callback
                    public final void onSmartResult(SmartOutputData smartOutputData) {
                        C199900133f c199900133f = this.LIZ;
                        synchronized (c199900133f.a) {
                            Iterator<InterfaceC19956812vz> it = c199900133f.a.iterator();
                            Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
                            while (it.hasNext()) {
                                InterfaceC19956812vz next = it.next();
                                Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                                next.LJIIZILJ(smartOutputData);
                            }
                        }
                    }
                });
            }
        }
    }

    public final SmartOutputData LJIJI(SmartInputData smartInputData, SmartOutputData smartOutputData) {
        Float f;
        float fFloatValue;
        JSONObject metaJson;
        String str;
        Float floatOrNull;
        float coefficientA;
        float coefficientB;
        float coefficientC;
        float offsetRangeLower;
        SmartVolumeAdjustmentConfig.SourceLoudnessConfig sourceLoudnessConfig;
        SmartVolumeAdjustmentConfig.SourceLoudnessConfig sourceLoudnessConfig2;
        SmartVolumeAdjustmentConfig.SourceLoudnessConfig sourceLoudnessConfig3;
        SmartVolumeAdjustmentConfig.SourceLoudnessConfig sourceLoudnessConfig4;
        SmartVolumeAdjustmentConfig.SourceLoudnessConfig sourceLoudnessConfig5;
        String str2;
        Float floatOrNull2;
        SmartVolumeAdjustmentConfig.SourceLoudnessConfig sourceLoudnessConfig6;
        Map<String, Object> map;
        boolean z = false;
        if (smartOutputData != null && Intrinsics.areEqual(smartOutputData.LIZJ().get("success"), Boolean.TRUE)) {
            Object obj = smartOutputData.LIZJ().get("lufs");
            Object obj2 = null;
            if (obj instanceof Float) {
                f = (Float) obj;
            } else {
                f = null;
            }
            float fFloatValue2 = -12.0f;
            if (f != null) {
                fFloatValue = f.floatValue();
            } else {
                fFloatValue = -12.0f;
            }
            if (smartInputData != null && (map = smartInputData.LJ) != null) {
                obj2 = ((HashMap) map).get("target_aid");
            }
            Aweme awemeLIZ = C19948912ui.LIZ((String) obj2);
            if (awemeLIZ != null && (metaJson = awemeLIZ.getMetaJson()) != null) {
                SmartVolumeAdjustmentConfig smartVolumeAdjustmentConfig = this.f;
                if (smartVolumeAdjustmentConfig != null && (sourceLoudnessConfig6 = smartVolumeAdjustmentConfig.getSourceLoudnessConfig()) != null && sourceLoudnessConfig6.getUseVolumeInfo()) {
                    z = true;
                }
                if (z) {
                    Object objOpt = metaJson.opt("loudness");
                    if ((objOpt instanceof String) && (str2 = (String) objOpt) != null && (floatOrNull2 = StringsKt__StringNumberConversionsJVMKt.toFloatOrNull(str2)) != null) {
                        fFloatValue2 = floatOrNull2.floatValue();
                    } else {
                        Float fLIZIZ = C19954512vc.LIZIZ(metaJson);
                        if (fLIZIZ != null) {
                            fFloatValue2 = fLIZIZ.floatValue();
                        }
                    }
                } else {
                    Object objOpt2 = metaJson.opt("loudness");
                    if ((objOpt2 instanceof String) && (str = (String) objOpt2) != null && (floatOrNull = StringsKt__StringNumberConversionsJVMKt.toFloatOrNull(str)) != null) {
                        fFloatValue2 = floatOrNull.floatValue();
                    }
                }
                SmartVolumeAdjustmentConfig smartVolumeAdjustmentConfig2 = this.f;
                if (smartVolumeAdjustmentConfig2 != null && (sourceLoudnessConfig5 = smartVolumeAdjustmentConfig2.getSourceLoudnessConfig()) != null) {
                    coefficientA = sourceLoudnessConfig5.getCoefficientA();
                } else {
                    coefficientA = 1.0f;
                }
                SmartVolumeAdjustmentConfig smartVolumeAdjustmentConfig3 = this.f;
                float offsetRangeUpper = 0.0f;
                if (smartVolumeAdjustmentConfig3 != null && (sourceLoudnessConfig4 = smartVolumeAdjustmentConfig3.getSourceLoudnessConfig()) != null) {
                    coefficientB = sourceLoudnessConfig4.getCoefficientB();
                } else {
                    coefficientB = 0.0f;
                }
                SmartVolumeAdjustmentConfig smartVolumeAdjustmentConfig4 = this.f;
                if (smartVolumeAdjustmentConfig4 != null && (sourceLoudnessConfig3 = smartVolumeAdjustmentConfig4.getSourceLoudnessConfig()) != null) {
                    coefficientC = sourceLoudnessConfig3.getCoefficientC();
                } else {
                    coefficientC = 0.0f;
                }
                SmartVolumeAdjustmentConfig smartVolumeAdjustmentConfig5 = this.f;
                if (smartVolumeAdjustmentConfig5 != null && (sourceLoudnessConfig2 = smartVolumeAdjustmentConfig5.getSourceLoudnessConfig()) != null) {
                    offsetRangeLower = sourceLoudnessConfig2.getOffsetRangeLower();
                } else {
                    offsetRangeLower = 0.0f;
                }
                SmartVolumeAdjustmentConfig smartVolumeAdjustmentConfig6 = this.f;
                if (smartVolumeAdjustmentConfig6 != null && (sourceLoudnessConfig = smartVolumeAdjustmentConfig6.getSourceLoudnessConfig()) != null) {
                    offsetRangeUpper = sourceLoudnessConfig.getOffsetRangeUpper();
                }
                return LJJI(Math.min(Math.max(((fFloatValue - coefficientC) - (coefficientB * fFloatValue2)) / coefficientA, fFloatValue - offsetRangeLower), fFloatValue + offsetRangeUpper), this.f4054m, true);
            }
        }
        return smartOutputData;
    }

    @Override // com.ss.ugc.clientai.core.api.SmartService
    public final void LJIIJJI(long j, final SmartInputData smartInputData, final SmartService.Callback callback) {
        final long jCurrentTimeMillis;
        Object obj = null;
        if (smartInputData != null && !LJJ(smartInputData)) {
            Map<String, Object> map = smartInputData.LJ;
            if (map != null) {
                obj = ((HashMap) map).get("target_aid");
            }
            final String str = (String) obj;
            if (str != null && this.q.get(str) != null) {
                return;
            }
            long j2 = this.k;
            if (j2 > 0) {
                j = j2;
            }
            if (C20011013Bh.LIZ) {
                jCurrentTimeMillis = System.currentTimeMillis();
            } else {
                jCurrentTimeMillis = 0;
            }
            SmartService smartService = this.g;
            if (smartService != null) {
                smartService.LJIIJJI(j, smartInputData, new SmartService.Callback() { // from class: X.12xp
                    @Override // com.ss.ugc.clientai.core.api.SmartService.Callback
                    public final void onSmartResult(SmartOutputData smartOutputData) {
                        Map<String, Object> map2;
                        SmartService.Callback callback2 = callback;
                        if (callback2 != null) {
                            callback2.onSmartResult(smartOutputData);
                        }
                        Object obj2 = null;
                        if (smartOutputData != null) {
                            map2 = smartOutputData.LIZLLL;
                        } else {
                            map2 = null;
                        }
                        if (str != null && smartOutputData != null && smartOutputData.success() && map2 != null) {
                            Object obj3 = map2.get("success");
                            if (obj3 instanceof Boolean) {
                                obj2 = obj3;
                            }
                            if (Intrinsics.areEqual(obj2, Boolean.TRUE)) {
                                this.q.put(str, smartOutputData);
                            }
                        }
                        if (C20011013Bh.LIZ) {
                            long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("runAsyncDelay end cost:");
                            sb.append(jCurrentTimeMillis2);
                            sb.append(" result:");
                            sb.append(smartOutputData);
                            sb.append(" extInputs:");
                            sb.append(C199875132g.LJIIJ(smartInputData));
                            StringBuilderCache.release(sb);
                        }
                    }
                });
                return;
            }
            return;
        }
        if (callback != null) {
            callback.onSmartResult(null);
        }
    }

    public final SmartOutputData LJJI(float f, int i, boolean z) {
        SmartOutputData smartOutputData = new SmartOutputData((Object) null);
        Map<String, Object> mapLIZJ = smartOutputData.LIZJ();
        if (z) {
            mapLIZJ.put("success", Boolean.valueOf(z));
            float f2 = this.n;
            if (f > f2) {
                mapLIZJ.put("lufs", Float.valueOf(f2));
            } else {
                float f3 = this.o;
                if (f < f3) {
                    mapLIZJ.put("lufs", Float.valueOf(f3));
                } else {
                    mapLIZJ.put("lufs", Float.valueOf(f));
                }
            }
            mapLIZJ.put("dynamic", Integer.valueOf(i));
            smartOutputData.LJ = 0;
            return smartOutputData;
        }
        smartOutputData.LJ = -5;
        return smartOutputData;
    }
}
