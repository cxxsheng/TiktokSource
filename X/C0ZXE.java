package X;

import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.uikit.base.LiveFlavorUtils;
import com.bytedance.android.livesdk.chatroom.resolution.AutoResolutionManager;
import com.bytedance.android.livesdk.chatroom.resolution.newresolution.interceptor.LocalSaveInterceptor;
import com.bytedance.android.livesdk.chatroom.resolution.newresolution.processor.InnerResolutionProcessor;
import com.bytedance.android.livesdkapi.depend.model.live.IBaseStreamUrl;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.StreamUrl;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scene.Scene;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ZXE, reason: invalid class name */
/* loaded from: classes16.dex */
public final class C0ZXE {
    public static final List<C0ZXH> LIZ;

    static {
        ArrayList arrayList = new ArrayList();
        LIZ = arrayList;
        arrayList.add(new C0ZXH() { // from class: X.0ZXD
            @Override // X.C0ZXH
            public final int LIZIZ(IBaseStreamUrl iBaseStreamUrl, String str) {
                return C0ZXB.LIZ(iBaseStreamUrl, str);
            }

            /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
            @Override // X.C0ZXH
            public final C0ZUV LIZ(long j, IBaseStreamUrl streamUrl, String defaultResolutionKey, String resolutionScene) {
                boolean z;
                Intrinsics.checkNotNullParameter(streamUrl, "streamUrl");
                Intrinsics.checkNotNullParameter(defaultResolutionKey, "defaultResolutionKey");
                Intrinsics.checkNotNullParameter(resolutionScene, "resolutionScene");
                switch (resolutionScene.hashCode()) {
                    case -2015085181:
                        if (!resolutionScene.equals("preview_resolution")) {
                            return null;
                        }
                        break;
                    case -1978661085:
                        if (!resolutionScene.equals("small_window_resolution")) {
                            return null;
                        }
                        break;
                    case -1845429681:
                        if (!resolutionScene.equals("inner_float_window_resolution")) {
                            return null;
                        }
                        break;
                    case 622477137:
                        if (resolutionScene.equals("pull_stream_resolution")) {
                            if (C1135404Pl.LIZ.getValue().getGameResolutionOptimize() && streamUrl.getCompoundSceneType() != 2) {
                                z = false;
                            } else {
                                z = true;
                            }
                            String str = "origin";
                            if (streamUrl.isCompoundScene() && z) {
                                AutoResolutionManager autoResolutionManager = InnerResolutionProcessor.LJI;
                                Long lValueOf = Long.valueOf(j);
                                autoResolutionManager.getClass();
                                AutoResolutionManager.LJII(0, lValueOf);
                                String compoundStreamDefaultQualitySdkKey = streamUrl.getCompoundStreamDefaultQualitySdkKey();
                                if (compoundStreamDefaultQualitySdkKey != null) {
                                    str = compoundStreamDefaultQualitySdkKey;
                                }
                                C0ZUV c0zuv = new C0ZUV(str, ProfileManager.VERSION, null, 12);
                                C904510ZTq.LIZ(j, c0zuv);
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("roomId:");
                                sb.append(j);
                                sb.append(" Intercept by VPassDefaultInterceptor,sdkKey:");
                                sb.append(c0zuv.LIZ);
                                sb.append(",roomDefault:");
                                sb.append(streamUrl.getCompoundStreamDefaultQualitySdkKey());
                                ALogger.i("ResolutionInterceptor", StringBuilderCache.release(sb));
                                return c0zuv;
                            }
                            if ((!C0ZZI.LIZ.getValue().getVpaasResolutionDisable() || streamUrl.getVrType() < 1) && streamUrl.getVPassDefault()) {
                                String strLIZ = C0ZXC.LIZ(streamUrl);
                                if (strLIZ != null) {
                                    str = strLIZ;
                                }
                                C0ZUV c0zuv2 = new C0ZUV(str, ProfileManager.VERSION, null, 12);
                                C904510ZTq.LIZ(j, c0zuv2);
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("roomId:");
                                sb2.append(j);
                                sb2.append(" Intercept by VPassDefaultInterceptor,sdkKey:");
                                sb2.append(c0zuv2.LIZ);
                                sb2.append(",roomDefault:");
                                sb2.append(C0ZXC.LIZ(streamUrl));
                                ALogger.i("ResolutionInterceptor", StringBuilderCache.release(sb2));
                                return c0zuv2;
                            }
                        }
                        return null;
                    case 1757530424:
                        if (!resolutionScene.equals("float_window_resolution")) {
                            return null;
                        }
                        break;
                    default:
                        return null;
                }
                if (!LiveFlavorUtils.isDouyin || ((!C0ZZI.LIZ.getValue().getVpaasResolutionDisable() || streamUrl.getVrType() < 1) && streamUrl.getVPassDefault())) {
                    C0ZUV c0zuv3 = new C0ZUV(defaultResolutionKey, GeckoXAdapter.INVALID_BUCKET_ID, null, 12);
                    if (streamUrl.getVPassDefault()) {
                        c0zuv3.LIZIZ = ProfileManager.VERSION;
                    }
                    C904510ZTq.LIZ(j, c0zuv3);
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("roomId:");
                    sb3.append(j);
                    sb3.append(" Intercept by VPassDefaultInterceptor,sdkKey:");
                    sb3.append(c0zuv3.LIZ);
                    sb3.append(",roomDefault:");
                    sb3.append(C0ZXC.LIZ(streamUrl));
                    ALogger.i("ResolutionInterceptor", StringBuilderCache.release(sb3));
                    return c0zuv3;
                }
                return null;
            }
        });
        arrayList.add(new LocalSaveInterceptor());
        arrayList.add(new C0ZXH() { // from class: X.0ZXF
            @Override // X.C0ZXH
            public final int LIZIZ(IBaseStreamUrl iBaseStreamUrl, String str) {
                return C0ZXB.LIZ(iBaseStreamUrl, str);
            }

            /* JADX WARN: Code restructure failed: missing block: B:180:0x02fe, code lost:
            
                r11 = r7.iterator();
             */
            /* JADX WARN: Code restructure failed: missing block: B:181:0x0306, code lost:
            
                if (r11.hasNext() != false) goto L188;
             */
            /* JADX WARN: Code restructure failed: missing block: B:182:0x0308, code lost:
            
                r5 = null;
             */
            /* JADX WARN: Code restructure failed: missing block: B:183:0x0309, code lost:
            
                r5 = (com.bytedance.android.live.core.feature.VqscoreOnlineStage) r5;
             */
            /* JADX WARN: Code restructure failed: missing block: B:184:0x030b, code lost:
            
                if (r5 == null) goto L277;
             */
            /* JADX WARN: Code restructure failed: missing block: B:185:0x030d, code lost:
            
                if (r10 == 1) goto L197;
             */
            /* JADX WARN: Code restructure failed: missing block: B:187:0x0313, code lost:
            
                return r5.getType();
             */
            /* JADX WARN: Code restructure failed: missing block: B:188:0x0314, code lost:
            
                r5 = r11.next();
             */
            /* JADX WARN: Code restructure failed: missing block: B:189:0x031c, code lost:
            
                if (r11.hasNext() == false) goto L183;
             */
            /* JADX WARN: Code restructure failed: missing block: B:190:0x031e, code lost:
            
                r2 = ((com.bytedance.android.live.core.feature.VqscoreOnlineStage) r5).getScore();
             */
            /* JADX WARN: Code restructure failed: missing block: B:191:0x0325, code lost:
            
                r8 = r11.next();
                r6 = ((com.bytedance.android.live.core.feature.VqscoreOnlineStage) r8).getScore();
             */
            /* JADX WARN: Code restructure failed: missing block: B:192:0x0334, code lost:
            
                if (java.lang.Double.compare(r2, r6) <= 0) goto L194;
             */
            /* JADX WARN: Code restructure failed: missing block: B:193:0x0336, code lost:
            
                r5 = r8;
                r2 = r6;
             */
            /* JADX WARN: Code restructure failed: missing block: B:195:0x033c, code lost:
            
                if (r11.hasNext() != false) goto L326;
             */
            /* JADX WARN: Code restructure failed: missing block: B:197:0x033f, code lost:
            
                r3 = r14.iterator();
             */
            /* JADX WARN: Code restructure failed: missing block: B:199:0x0347, code lost:
            
                if (r3.hasNext() == false) goto L315;
             */
            /* JADX WARN: Code restructure failed: missing block: B:200:0x0349, code lost:
            
                r2 = r3.next();
             */
            /* JADX WARN: Code restructure failed: missing block: B:201:0x035a, code lost:
            
                if (kotlin.jvm.internal.Intrinsics.areEqual(((com.bytedance.android.livesdkapi.depend.model.live.LiveCoreSDKData.Quality) r2).sdkKey, r5.getType()) == false) goto L317;
             */
            /* JADX WARN: Code restructure failed: missing block: B:202:0x035c, code lost:
            
                r2 = (com.bytedance.android.livesdkapi.depend.model.live.LiveCoreSDKData.Quality) r2;
             */
            /* JADX WARN: Code restructure failed: missing block: B:203:0x035e, code lost:
            
                if (r2 == null) goto L228;
             */
            /* JADX WARN: Code restructure failed: missing block: B:204:0x0360, code lost:
            
                r6 = r2.level;
                r3 = new java.util.ArrayList();
                r2 = r14.iterator();
             */
            /* JADX WARN: Code restructure failed: missing block: B:206:0x036f, code lost:
            
                if (r2.hasNext() == false) goto L319;
             */
            /* JADX WARN: Code restructure failed: missing block: B:207:0x0371, code lost:
            
                r1 = r2.next();
             */
            /* JADX WARN: Code restructure failed: missing block: B:208:0x037a, code lost:
            
                if (((com.bytedance.android.livesdkapi.depend.model.live.LiveCoreSDKData.Quality) r1).level >= r6) goto L321;
             */
            /* JADX WARN: Code restructure failed: missing block: B:209:0x037c, code lost:
            
                r3.add(r1);
             */
            /* JADX WARN: Code restructure failed: missing block: B:210:0x0380, code lost:
            
                r2 = null;
             */
            /* JADX WARN: Code restructure failed: missing block: B:211:0x0382, code lost:
            
                r3 = r3.iterator();
             */
            /* JADX WARN: Code restructure failed: missing block: B:212:0x038a, code lost:
            
                if (r3.hasNext() == false) goto L221;
             */
            /* JADX WARN: Code restructure failed: missing block: B:213:0x038c, code lost:
            
                r4 = r3.next();
             */
            /* JADX WARN: Code restructure failed: missing block: B:214:0x0394, code lost:
            
                if (r3.hasNext() == false) goto L221;
             */
            /* JADX WARN: Code restructure failed: missing block: B:215:0x0396, code lost:
            
                r2 = r6 - ((com.bytedance.android.livesdkapi.depend.model.live.LiveCoreSDKData.Quality) r4).level;
             */
            /* JADX WARN: Code restructure failed: missing block: B:216:0x039d, code lost:
            
                r1 = r3.next();
                r0 = r6 - ((com.bytedance.android.livesdkapi.depend.model.live.LiveCoreSDKData.Quality) r1).level;
             */
            /* JADX WARN: Code restructure failed: missing block: B:217:0x03a8, code lost:
            
                if (r2 <= r0) goto L219;
             */
            /* JADX WARN: Code restructure failed: missing block: B:218:0x03aa, code lost:
            
                r4 = r1;
                r2 = r0;
             */
            /* JADX WARN: Code restructure failed: missing block: B:220:0x03b0, code lost:
            
                if (r3.hasNext() != false) goto L324;
             */
            /* JADX WARN: Code restructure failed: missing block: B:221:0x03b2, code lost:
            
                r4 = (com.bytedance.android.livesdkapi.depend.model.live.LiveCoreSDKData.Quality) r4;
             */
            /* JADX WARN: Code restructure failed: missing block: B:222:0x03b4, code lost:
            
                if (r4 == null) goto L226;
             */
            /* JADX WARN: Code restructure failed: missing block: B:223:0x03b6, code lost:
            
                r0 = r4.sdkKey;
             */
            /* JADX WARN: Code restructure failed: missing block: B:224:0x03b8, code lost:
            
                if (r0 == null) goto L226;
             */
            /* JADX WARN: Code restructure failed: missing block: B:225:0x03ba, code lost:
            
                return r0;
             */
            /* JADX WARN: Code restructure failed: missing block: B:227:0x03bf, code lost:
            
                return r5.getType();
             */
            /* JADX WARN: Code restructure failed: missing block: B:229:0x03c4, code lost:
            
                return r5.getType();
             */
            /* JADX WARN: Code restructure failed: missing block: B:230:0x03c5, code lost:
            
                r9 = r7.iterator();
             */
            /* JADX WARN: Code restructure failed: missing block: B:231:0x03cd, code lost:
            
                if (r9.hasNext() != false) goto L249;
             */
            /* JADX WARN: Code restructure failed: missing block: B:232:0x03cf, code lost:
            
                r5 = null;
             */
            /* JADX WARN: Code restructure failed: missing block: B:233:0x03d0, code lost:
            
                r5 = (com.bytedance.android.live.core.feature.VqscoreOnlineStage) r5;
             */
            /* JADX WARN: Code restructure failed: missing block: B:234:0x03d2, code lost:
            
                if (r5 == null) goto L277;
             */
            /* JADX WARN: Code restructure failed: missing block: B:235:0x03d4, code lost:
            
                r3 = r14.iterator();
             */
            /* JADX WARN: Code restructure failed: missing block: B:237:0x03dc, code lost:
            
                if (r3.hasNext() == false) goto L327;
             */
            /* JADX WARN: Code restructure failed: missing block: B:238:0x03de, code lost:
            
                r2 = r3.next();
             */
            /* JADX WARN: Code restructure failed: missing block: B:239:0x03ef, code lost:
            
                if (kotlin.jvm.internal.Intrinsics.areEqual(((com.bytedance.android.livesdkapi.depend.model.live.LiveCoreSDKData.Quality) r2).sdkKey, r5.getType()) == false) goto L329;
             */
            /* JADX WARN: Code restructure failed: missing block: B:240:0x03f1, code lost:
            
                r2 = (com.bytedance.android.livesdkapi.depend.model.live.LiveCoreSDKData.Quality) r2;
             */
            /* JADX WARN: Code restructure failed: missing block: B:241:0x03f3, code lost:
            
                if (r2 == null) goto L274;
             */
            /* JADX WARN: Code restructure failed: missing block: B:242:0x03f5, code lost:
            
                r6 = r2.level;
                r3 = new java.util.ArrayList();
                r2 = r14.iterator();
             */
            /* JADX WARN: Code restructure failed: missing block: B:244:0x0404, code lost:
            
                if (r2.hasNext() == false) goto L330;
             */
            /* JADX WARN: Code restructure failed: missing block: B:245:0x0406, code lost:
            
                r1 = r2.next();
             */
            /* JADX WARN: Code restructure failed: missing block: B:246:0x040f, code lost:
            
                if (((com.bytedance.android.livesdkapi.depend.model.live.LiveCoreSDKData.Quality) r1).level <= r6) goto L333;
             */
            /* JADX WARN: Code restructure failed: missing block: B:247:0x0411, code lost:
            
                r3.add(r1);
             */
            /* JADX WARN: Code restructure failed: missing block: B:248:0x0415, code lost:
            
                r2 = null;
             */
            /* JADX WARN: Code restructure failed: missing block: B:249:0x0417, code lost:
            
                r5 = r9.next();
             */
            /* JADX WARN: Code restructure failed: missing block: B:250:0x041f, code lost:
            
                if (r9.hasNext() == false) goto L233;
             */
            /* JADX WARN: Code restructure failed: missing block: B:251:0x0421, code lost:
            
                r2 = ((com.bytedance.android.live.core.feature.VqscoreOnlineStage) r5).getScore();
             */
            /* JADX WARN: Code restructure failed: missing block: B:252:0x0428, code lost:
            
                r8 = r9.next();
                r6 = ((com.bytedance.android.live.core.feature.VqscoreOnlineStage) r8).getScore();
             */
            /* JADX WARN: Code restructure failed: missing block: B:253:0x0437, code lost:
            
                if (java.lang.Double.compare(r2, r6) >= 0) goto L255;
             */
            /* JADX WARN: Code restructure failed: missing block: B:254:0x0439, code lost:
            
                r5 = r8;
                r2 = r6;
             */
            /* JADX WARN: Code restructure failed: missing block: B:256:0x043f, code lost:
            
                if (r9.hasNext() != false) goto L338;
             */
            /* JADX WARN: Code restructure failed: missing block: B:258:0x0442, code lost:
            
                r3 = r3.iterator();
             */
            /* JADX WARN: Code restructure failed: missing block: B:259:0x044a, code lost:
            
                if (r3.hasNext() == false) goto L268;
             */
            /* JADX WARN: Code restructure failed: missing block: B:260:0x044c, code lost:
            
                r4 = r3.next();
             */
            /* JADX WARN: Code restructure failed: missing block: B:261:0x0454, code lost:
            
                if (r3.hasNext() == false) goto L268;
             */
            /* JADX WARN: Code restructure failed: missing block: B:262:0x0456, code lost:
            
                r2 = ((com.bytedance.android.livesdkapi.depend.model.live.LiveCoreSDKData.Quality) r4).level - r6;
             */
            /* JADX WARN: Code restructure failed: missing block: B:263:0x045c, code lost:
            
                r1 = r3.next();
                r0 = ((com.bytedance.android.livesdkapi.depend.model.live.LiveCoreSDKData.Quality) r1).level - r6;
             */
            /* JADX WARN: Code restructure failed: missing block: B:264:0x0466, code lost:
            
                if (r2 <= r0) goto L266;
             */
            /* JADX WARN: Code restructure failed: missing block: B:265:0x0468, code lost:
            
                r4 = r1;
                r2 = r0;
             */
            /* JADX WARN: Code restructure failed: missing block: B:267:0x046e, code lost:
            
                if (r3.hasNext() != false) goto L336;
             */
            /* JADX WARN: Code restructure failed: missing block: B:268:0x0470, code lost:
            
                r4 = (com.bytedance.android.livesdkapi.depend.model.live.LiveCoreSDKData.Quality) r4;
             */
            /* JADX WARN: Code restructure failed: missing block: B:269:0x0472, code lost:
            
                if (r4 == null) goto L272;
             */
            /* JADX WARN: Code restructure failed: missing block: B:270:0x0474, code lost:
            
                r0 = r4.sdkKey;
             */
            /* JADX WARN: Code restructure failed: missing block: B:271:0x0476, code lost:
            
                if (r0 != null) goto L339;
             */
            /* JADX WARN: Code restructure failed: missing block: B:273:0x047c, code lost:
            
                return r5.getType();
             */
            /* JADX WARN: Code restructure failed: missing block: B:275:0x0481, code lost:
            
                return r5.getType();
             */
            /* JADX WARN: Code restructure failed: missing block: B:339:?, code lost:
            
                return r0;
             */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public static java.lang.String LIZJ(long r12, java.lang.String r14, com.bytedance.android.livesdkapi.depend.model.live.StreamUrl r15, java.lang.String r16) throws java.lang.NumberFormatException {
                /*
                    Method dump skipped, instructions count: 1156
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C0ZXF.LIZJ(long, java.lang.String, com.bytedance.android.livesdkapi.depend.model.live.StreamUrl, java.lang.String):java.lang.String");
            }

            /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
            /* JADX WARN: Removed duplicated region for block: B:14:0x005f  */
            /* JADX WARN: Removed duplicated region for block: B:169:0x03eb  */
            /* JADX WARN: Removed duplicated region for block: B:38:0x00e4  */
            /* JADX WARN: Removed duplicated region for block: B:44:0x010a A[PHI: r5 r6
              0x010a: PHI (r5v26 java.lang.String) = (r5v21 java.lang.String), (r5v27 java.lang.String) binds: [B:67:0x0193, B:43:0x0108] A[DONT_GENERATE, DONT_INLINE]
              0x010a: PHI (r6v34 java.lang.String) = (r6v27 java.lang.String), (r6v40 java.lang.String) binds: [B:67:0x0193, B:43:0x0108] A[DONT_GENERATE, DONT_INLINE]] */
            /* JADX WARN: Removed duplicated region for block: B:5:0x003d A[PHI: r3
              0x003d: PHI (r3v40 X.0ZUV) = (r3v1 X.0ZUV), (r3v2 X.0ZUV), (r3v17 X.0ZUV), (r3v41 X.0ZUV) binds: [B:108:0x0284, B:71:0x01a2, B:31:0x00cf, B:4:0x003c] A[DONT_GENERATE, DONT_INLINE]] */
            /* JADX WARN: Removed duplicated region for block: B:62:0x016f  */
            /* JADX WARN: Removed duplicated region for block: B:8:0x004b  */
            @Override // X.C0ZXH
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final X.C0ZUV LIZ(long r34, com.bytedance.android.livesdkapi.depend.model.live.IBaseStreamUrl r36, java.lang.String r37, java.lang.String r38) throws java.lang.NumberFormatException {
                /*
                    Method dump skipped, instructions count: 1122
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C0ZXF.LIZ(long, com.bytedance.android.livesdkapi.depend.model.live.IBaseStreamUrl, java.lang.String, java.lang.String):X.0ZUV");
            }

            public static void LIZLLL(long j, String str, String str2, String str3, String str4) {
                if (Intrinsics.areEqual(str2, "0")) {
                    return;
                }
                C2359291HGy.LIZLLL().sendLogAsync("livesdk_live_strategy_resolution_unmatch", MapsKt__MapsKt.mutableMapOf(TuplesKt.to(Scene.SCENE_SERVICE, str), TuplesKt.to(MiPushCommandMessage.KEY_REASON, str2), TuplesKt.to("room_id", String.valueOf(j)), TuplesKt.to("resolution", String.valueOf(str3)), TuplesKt.to("combinid", str4)), new Object[0]);
            }
        });
        arrayList.add(new C0ZXH() { // from class: X.0ZXA
            @Override // X.C0ZXH
            public final int LIZIZ(IBaseStreamUrl iBaseStreamUrl, String str) {
                return C0ZXB.LIZ(iBaseStreamUrl, str);
            }

            @Override // X.C0ZXH
            public final C0ZUV LIZ(long j, IBaseStreamUrl streamUrl, String defaultResolutionKey, String resolutionScene) {
                Intrinsics.checkNotNullParameter(streamUrl, "streamUrl");
                Intrinsics.checkNotNullParameter(defaultResolutionKey, "defaultResolutionKey");
                Intrinsics.checkNotNullParameter(resolutionScene, "resolutionScene");
                C0ZUV c0zuv = new C0ZUV(defaultResolutionKey, "4", null, 12);
                if (defaultResolutionKey.length() == 0) {
                    c0zuv.LIZIZ = GeckoXAdapter.INVALID_BUCKET_ID;
                }
                C904510ZTq.LIZ(j, c0zuv);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("roomId:");
                sb.append(j);
                sb.append(" Intercept by RoomDefaultInterceptor,sdkKey:");
                sb.append(c0zuv.LIZ);
                sb.append(",roomDefault:");
                sb.append(streamUrl.getMultiStreamDefaultQualitySdkKey());
                ALogger.i("ResolutionInterceptor", StringBuilderCache.release(sb));
                return c0zuv;
            }
        });
    }

    public static C0ZUV LIZ(Room room, String windowScene) {
        Intrinsics.checkNotNullParameter(room, "room");
        Intrinsics.checkNotNullParameter(windowScene, "windowScene");
        StreamUrl streamUrl = room.getStreamUrl();
        String str = "";
        if (streamUrl != null) {
            Iterator it = ((ArrayList) LIZ).iterator();
            while (it.hasNext()) {
                C0ZXH c0zxh = (C0ZXH) it.next();
                long roomId = room.getRoomId();
                String multiStreamDefaultQualitySdkKey = room.getMultiStreamDefaultQualitySdkKey();
                if (multiStreamDefaultQualitySdkKey == null) {
                    multiStreamDefaultQualitySdkKey = "";
                }
                C0ZUV c0zuvLIZ = c0zxh.LIZ(roomId, streamUrl, multiStreamDefaultQualitySdkKey, windowScene);
                if (c0zuvLIZ != null) {
                    return c0zuvLIZ;
                }
            }
        }
        String multiStreamDefaultQualitySdkKey2 = room.getMultiStreamDefaultQualitySdkKey();
        if (multiStreamDefaultQualitySdkKey2 != null) {
            str = multiStreamDefaultQualitySdkKey2;
        }
        return new C0ZUV(str, GeckoXAdapter.INVALID_BUCKET_ID, null, 12);
    }
}
