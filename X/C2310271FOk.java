package X;

import Y.ACallableS2S3100000_34;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonParseException;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.im.business.chat.feature.fullscreenemoji.dynamic.LocalAlphaPlayerUtils;
import com.ss.android.ugc.aweme.im.business.chat.root.viewmodel.KeyWordAnimateViewModel;
import com.ss.android.ugc.aweme.im.sdk.resource.DEmojiConfig;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import com.ss.android.ugc.aweme.im.thread.ImTask;
import com.ss.android.ugc.aweme.live.alphaplayer.model.DataSource;
import java.io.File;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.jvm.internal.ALambdaS195S1200000_50;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1FOk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2310271FOk {
    public final Context LIZ;
    public final LifecycleOwner LIZIZ;
    public InterfaceC21407218jL LIZJ;
    public final C2310281FOl LIZLLL;
    public final C1736280vAt LJ;

    /* JADX WARN: Type inference failed for: r0v2, types: [X.1FOl] */
    /* JADX WARN: Type inference failed for: r0v3, types: [X.0vAt] */
    public C2310271FOk(Context context, LifecycleOwner owner) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(owner, "owner");
        this.LIZ = context;
        this.LIZIZ = owner;
        this.LIZLLL = new InterfaceC21407118jK() { // from class: X.1FOl
            @Override // X.InterfaceC21407118jK
            public final void LIZLLL() {
            }

            @Override // X.InterfaceC21407118jK
            public final void LIZ() {
                NextLiveData<InterfaceC1720860um1> nextLiveDataYk1;
                KeyWordAnimateViewModel keyWordAnimateViewModelLIZ = C1714980ucX.LIZ(this.LIZ.LIZ);
                if (keyWordAnimateViewModelLIZ != null && (nextLiveDataYk1 = keyWordAnimateViewModelLIZ.Yk1()) != null) {
                    nextLiveDataYk1.postValue(null);
                }
            }

            @Override // X.InterfaceC21407118jK
            public final void LIZIZ(int i, int i2, DataSource.ScaleType scaleType) {
                View view;
                Intrinsics.checkNotNullParameter(scaleType, "scaleType");
                C2310271FOk c2310271FOk = this.LIZ;
                float f = i;
                float f2 = i2;
                InterfaceC21407218jL interfaceC21407218jL = c2310271FOk.LIZJ;
                if (interfaceC21407218jL != null && (view = interfaceC21407218jL.getView()) != null && view.getParent() != null && (view.getParent() instanceof FrameLayout)) {
                    Object parent = view.getParent();
                    Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.widget.FrameLayout");
                    View view2 = (View) parent;
                    ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
                    Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
                    FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
                    int screenWidth = UIUtils.getScreenWidth(c2310271FOk.LIZ);
                    int screenHeight = UIUtils.getScreenHeight(c2310271FOk.LIZ);
                    float f3 = f2 / f;
                    int i3 = C2354711Gzi.LIZ[scaleType.ordinal()];
                    if (i3 != 1) {
                        if (i3 != 2) {
                            if (i3 != 3) {
                                if (i3 != 4) {
                                    if (i3 != 5) {
                                        layoutParams2.width = -1;
                                        layoutParams2.height = -1;
                                        layoutParams2.gravity = 17;
                                    } else {
                                        layoutParams2.height = screenHeight;
                                        layoutParams2.width = (int) (screenHeight / f3);
                                        layoutParams2.gravity = 8388613;
                                    }
                                } else {
                                    layoutParams2.height = screenHeight;
                                    layoutParams2.width = (int) (screenHeight / f3);
                                    layoutParams2.gravity = 8388611;
                                }
                            } else {
                                layoutParams2.width = screenWidth;
                                layoutParams2.height = (int) (f3 * screenWidth);
                                layoutParams2.gravity = 80;
                            }
                        } else {
                            layoutParams2.width = screenWidth;
                            layoutParams2.height = (int) (f3 * screenWidth);
                            layoutParams2.gravity = 48;
                        }
                    } else {
                        float f4 = screenHeight;
                        float f5 = screenWidth * f3;
                        if (f4 > f5) {
                            layoutParams2.width = screenWidth;
                            layoutParams2.height = (int) f5;
                        } else {
                            layoutParams2.height = screenHeight;
                            layoutParams2.width = (int) (f4 / f3);
                        }
                        layoutParams2.gravity = 17;
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view2, layoutParams2);
                }
                C2310271FOk c2310271FOk2 = this.LIZ;
                InterfaceC21407218jL interfaceC21407218jL2 = c2310271FOk2.LIZJ;
                if (interfaceC21407218jL2 != null) {
                    View view3 = interfaceC21407218jL2.getView();
                    view3.getMeasuredWidth();
                    view3.getMeasuredHeight();
                    c2310271FOk2.getClass();
                    if (scaleType != DataSource.ScaleType.ScaleAspectFill && scaleType != DataSource.ScaleType.TopFill) {
                        DataSource.ScaleType scaleType2 = DataSource.ScaleType.BottomFill;
                    }
                    int[] iArr = C2354711Gzi.LIZ;
                    scaleType.ordinal();
                }
            }
        };
        this.LJ = new InterfaceC21406918jI() { // from class: X.0vAt
            @Override // X.InterfaceC21406918jI
            public final void LIZIZ(Exception e, String player) {
                Intrinsics.checkNotNullParameter(player, "player");
                Intrinsics.checkNotNullParameter(e, "e");
            }

            @Override // X.InterfaceC21406918jI
            public final /* synthetic */ void LIZJ(Map map) {
            }

            @Override // X.InterfaceC21406918jI
            public final void LIZ(int i, int i2, String playerType, String errorInfo, boolean z) {
                Intrinsics.checkNotNullParameter(playerType, "playerType");
                Intrinsics.checkNotNullParameter(errorInfo, "errorInfo");
                C1736190vAk.LIZIZ(i, i2, "DEmoji", playerType, errorInfo, z);
            }
        };
        InterfaceC21407218jL interfaceC21407218jL = this.LIZJ;
        if (interfaceC21407218jL != null) {
            interfaceC21407218jL.release();
        }
        C2339031GaQ c2339031GaQ = new C2339031GaQ();
        c2339031GaQ.LIZ = context;
        c2339031GaQ.LIZIZ = owner;
        c2339031GaQ.LIZJ = 1;
        try {
            this.LIZJ = new C2354571GzU(c2339031GaQ, new C2401251Isa(context));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.fea.fullscreenemoji.dy.dem1", "cplacon25", "java/lang/Exception", ProfileManager.VERSION);
            this.LIZJ = new C2354571GzU(c2339031GaQ, new C1FRC());
        }
        InterfaceC21407218jL interfaceC21407218jL2 = this.LIZJ;
        if (interfaceC21407218jL2 != null) {
            interfaceC21407218jL2.LJIIIIZZ(this.LIZLLL);
        }
        InterfaceC21407218jL interfaceC21407218jL3 = this.LIZJ;
        if (interfaceC21407218jL3 != null) {
            interfaceC21407218jL3.LIZIZ(this.LJ);
        }
    }

    public final void LIZIZ(ViewGroup viewGroup, DEmojiConfig config) {
        List<String> urlList;
        String str;
        Intrinsics.checkNotNullParameter(config, "config");
        UrlModel urlModelLIZJ = config.LIZJ();
        if (urlModelLIZJ != null && (urlList = urlModelLIZJ.getUrlList()) != null && (!urlList.isEmpty())) {
            String strLIZIZ = config.LIZIZ();
            if (strLIZIZ == null) {
                strLIZIZ = "";
            }
            if (strLIZIZ.length() > 0) {
                UrlModel urlModelLIZJ2 = config.LIZJ();
                Intrinsics.checkNotNull(urlModelLIZJ2);
                List<String> urlList2 = urlModelLIZJ2.getUrlList();
                if (urlList2 == null || (str = urlList2.get(0)) == null) {
                    str = "";
                }
                StringBuilder sb = StringBuilderCache.get();
                Lazy lazy = LocalAlphaPlayerUtils.LIZ;
                sb.append((String) lazy.getValue());
                sb.append('/');
                sb.append(config.LIZIZ());
                sb.append('/');
                String path = StringBuilderCache.release(sb);
                Intrinsics.checkNotNullParameter(path, "path");
                File file = new File(path);
                if (file.exists() && new File(file, "config.json").exists() && new File(file, "output.mp4").exists()) {
                    LIZ(path, "");
                    return;
                }
                String filePath = (String) lazy.getValue();
                String strLIZIZ2 = config.LIZIZ();
                if (strLIZIZ2 == null) {
                    strLIZIZ2 = "";
                }
                ALambdaS195S1200000_50 aLambdaS195S1200000_50 = new ALambdaS195S1200000_50(this, viewGroup, "", 0);
                Intrinsics.checkNotNullParameter(filePath, "filePath");
                ImTask.callInBackground("LocalAlphaPlayerUtils_downloadWithUrl", new ACallableS2S3100000_34(filePath, strLIZIZ2, str, aLambdaS195S1200000_50, 0));
            }
        }
    }

    public final void LIZ(String str, String msgId) {
        String strRelease;
        Intrinsics.checkNotNullParameter(msgId, "msgId");
        if (this.LIZJ != null) {
            String str2 = File.separator;
            if (str.endsWith(str2)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(str);
                sb.append("config.json");
                strRelease = StringBuilderCache.release(sb);
            } else {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(str);
                sb2.append(str2);
                sb2.append("config.json");
                strRelease = StringBuilderCache.release(sb2);
            }
            Intrinsics.checkNotNullExpressionValue(strRelease, "getConfiJsonFilePath(...)");
            String strLJIIZILJ = C1900090zR6.LJIIZILJ(strRelease);
            if (strLJIIZILJ != null && strLJIIZILJ.length() != 0) {
                try {
                    C2310251FOi c2310251FOi = (C2310251FOi) GsonUtil.LJ(C2310251FOi.class, strLJIIZILJ);
                    if (c2310251FOi != null) {
                        DataSource dataSource = new DataSource();
                        dataSource.setMessageId(10L);
                        C2310261FOj c2310261FOj = c2310251FOi.LIZIZ;
                        if (c2310261FOj != null) {
                            Intrinsics.checkNotNull(c2310261FOj);
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append(str);
                            sb3.append(File.separator);
                            sb3.append(c2310261FOj.LIZ);
                            DataSource.DataInfo dataInfo = new DataSource.DataInfo(StringBuilderCache.release(sb3));
                            dataInfo.setScaleType(c2310261FOj.LIZIZ);
                            dataInfo.setVersion(c2310261FOj.LIZJ);
                            dataInfo.setTotalFrame(c2310261FOj.LIZLLL);
                            dataInfo.setVideoWidth(c2310261FOj.LJI);
                            dataInfo.setVideoHeight(c2310261FOj.LJII);
                            dataInfo.setActualWidth(c2310261FOj.LJ);
                            dataInfo.setActualHeight(c2310261FOj.LJFF);
                            dataInfo.setAlphaArea(c2310261FOj.LJIIIIZZ);
                            dataInfo.setRgbArea(c2310261FOj.LJIIIZ);
                            dataInfo.setMasks(c2310261FOj.LJIIJ);
                            dataSource.setLandscapeDataInfo(dataInfo);
                        }
                        C2310261FOj c2310261FOj2 = c2310251FOi.LIZ;
                        if (c2310261FOj2 != null) {
                            Intrinsics.checkNotNull(c2310261FOj2);
                            StringBuilder sb4 = StringBuilderCache.get();
                            sb4.append(str);
                            sb4.append(File.separator);
                            sb4.append(c2310261FOj2.LIZ);
                            DataSource.DataInfo dataInfo2 = new DataSource.DataInfo(StringBuilderCache.release(sb4));
                            dataInfo2.setScaleType(c2310261FOj2.LIZIZ);
                            dataInfo2.setVersion(c2310261FOj2.LIZJ);
                            dataInfo2.setTotalFrame(c2310261FOj2.LIZLLL);
                            dataInfo2.setVideoWidth(c2310261FOj2.LJI);
                            dataInfo2.setVideoHeight(c2310261FOj2.LJII);
                            dataInfo2.setActualWidth(c2310261FOj2.LJ);
                            dataInfo2.setActualHeight(c2310261FOj2.LJFF);
                            dataInfo2.setAlphaArea(c2310261FOj2.LJIIIIZZ);
                            dataInfo2.setRgbArea(c2310261FOj2.LJIIIZ);
                            dataInfo2.setMasks(c2310261FOj2.LJIIJ);
                            dataSource.setPortraitDataInfo(dataInfo2);
                        }
                        InterfaceC21407218jL interfaceC21407218jL = this.LIZJ;
                        if (interfaceC21407218jL != null) {
                            interfaceC21407218jL.LJI(dataSource);
                        }
                    }
                } catch (JsonParseException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.fea.fullscreenemoji.dy.dem1", "st", "com/google/gson/JsonParseException", ProfileManager.VERSION);
                    C559630LqQ.LJI(e, false, false, 14);
                }
            }
        }
    }
}
