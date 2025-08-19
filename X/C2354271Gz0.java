package X;

import com.bytedance.android.livesdk.padutils.PadConfigUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonSyntaxException;
import com.ss.android.ugc.aweme.live.alphaplayer.model.DataSource;
import java.io.File;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Gz0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2354271Gz0 {
    public static void LIZ(InterfaceC1605650rmC interfaceC1605650rmC, String filePath, boolean z, boolean z2, boolean z3, C0ZPW c0zpw, int i) {
        if ((i & 4) != 0) {
            z2 = true;
        }
        if ((i & 8) != 0) {
            z3 = false;
        }
        DataSource.DataInfo dataInfo = null;
        if ((i & 16) != 0) {
            c0zpw = null;
        }
        C2354331Gz6 c2354331Gz6 = (C2354331Gz6) interfaceC1605650rmC;
        c2354331Gz6.getClass();
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        C2354571GzU c2354571GzU = c2354331Gz6.LIZLLL;
        if (c2354571GzU != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("start() called with: playerController = [");
            sb.append(c2354571GzU);
            sb.append(']');
            C21223317um.LIZ("LiveTextureViewPlayerController", StringBuilderCache.release(sb));
            String strLIZJ = C443490HKm.LIZJ(C443490HKm.LIZ(filePath));
            if (strLIZJ != null && strLIZJ.length() != 0) {
                try {
                    C1640320sg7 c1640320sg7 = (C1640320sg7) GsonProtectorUtils.fromJson(C0E5W.LIZJ, strLIZJ, C1640320sg7.class);
                    if (c1640320sg7 != null) {
                        DataSource dataSource = new DataSource();
                        dataSource.setLoop(z);
                        C2354491GzM c2354491GzM = c1640320sg7.LIZ;
                        if (c2354491GzM != null) {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append(filePath);
                            sb2.append(File.separator);
                            sb2.append(c2354491GzM.LIZ);
                            DataSource.DataInfo dataInfo2 = new DataSource.DataInfo(StringBuilderCache.release(sb2));
                            dataInfo2.setScaleType(c2354491GzM.LIZIZ);
                            dataInfo2.setVersion(c2354491GzM.LIZJ);
                            dataInfo2.setTotalFrame(c2354491GzM.LIZLLL);
                            dataInfo2.setVideoWidth(c2354491GzM.LJI);
                            dataInfo2.setVideoHeight(c2354491GzM.LJII);
                            dataInfo2.setActualWidth(c2354491GzM.LJ);
                            dataInfo2.setActualHeight(c2354491GzM.LJFF);
                            dataInfo2.setAlphaArea(c2354491GzM.LJIIIIZZ);
                            dataInfo2.setRgbArea(c2354491GzM.LJIIIZ);
                            dataInfo2.setMasks(c2354491GzM.LJIIJ);
                            dataInfo2.setLayers(c2354491GzM.LIZ());
                            if (PadConfigUtils.LIZJ()) {
                                dataSource.setLandscapeDataInfo(dataInfo2);
                            }
                            dataSource.setPortraitDataInfo(dataInfo2);
                        }
                        if (c0zpw != null && c0zpw.LIZ) {
                            DataSource.DataInfo dataInfoCopy = DataSource.DataInfo.copy(dataSource.getDataInfo(1));
                            if (dataInfoCopy != null) {
                                Integer num = c0zpw.LIZIZ;
                                if (num != null) {
                                    dataInfoCopy.setScaleType(num.intValue());
                                }
                                dataInfo = dataInfoCopy;
                            }
                            dataSource.setLandscapeDataInfo(dataInfo);
                        } else {
                            C2354491GzM c2354491GzM2 = c1640320sg7.LIZIZ;
                            if (c2354491GzM2 != null) {
                                StringBuilder sb3 = StringBuilderCache.get();
                                sb3.append(filePath);
                                sb3.append(File.separator);
                                sb3.append(c2354491GzM2.LIZ);
                                DataSource.DataInfo dataInfo3 = new DataSource.DataInfo(StringBuilderCache.release(sb3));
                                dataInfo3.setScaleType(c2354491GzM2.LIZIZ);
                                dataInfo3.setVersion(c2354491GzM2.LIZJ);
                                dataInfo3.setTotalFrame(c2354491GzM2.LIZLLL);
                                dataInfo3.setVideoWidth(c2354491GzM2.LJI);
                                dataInfo3.setVideoHeight(c2354491GzM2.LJII);
                                dataInfo3.setActualWidth(c2354491GzM2.LJ);
                                dataInfo3.setActualHeight(c2354491GzM2.LJFF);
                                dataInfo3.setAlphaArea(c2354491GzM2.LJIIIIZZ);
                                dataInfo3.setRgbArea(c2354491GzM2.LJIIIZ);
                                dataInfo3.setMasks(c2354491GzM2.LJIIJ);
                                dataInfo3.setLayers(c2354491GzM2.LIZ());
                                dataSource.setLandscapeDataInfo(dataInfo3);
                            }
                        }
                        C658060Pkn c658060Pkn = c2354331Gz6.LJII;
                        if (c658060Pkn instanceof C21245417yL) {
                            Intrinsics.checkNotNull(c658060Pkn, "null cannot be cast to non-null type com.bytedance.android.livesdk.gift.platform.business.effect.player.TTEnginePlayerImpl");
                            ((C21245417yL) c658060Pkn).f4451m = z2;
                        }
                        c2354571GzU.LJII(dataSource, z3);
                        return;
                    }
                } catch (JsonSyntaxException e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.li.gi.pla.bu.ef.pl.liv437", "st", "com/google/gson/JsonSyntaxException", ProfileManager.VERSION);
                    C21223317um.LIZIZ("LiveTextureViewPlayerController", "videoFileModel parse error", e);
                }
                InterfaceC2354451GzI interfaceC2354451GzI = c2354331Gz6.LJFF;
                if (interfaceC2354451GzI != null) {
                    interfaceC2354451GzI.LIZ(0, 0, "", "Gson convert failed: ".concat(strLIZJ), false);
                    return;
                }
                return;
            }
            InterfaceC2354451GzI interfaceC2354451GzI2 = c2354331Gz6.LJFF;
            if (interfaceC2354451GzI2 != null) {
                interfaceC2354451GzI2.LIZ(0, 0, "", "configJson is null", false);
            }
        }
    }
}
