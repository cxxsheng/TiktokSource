package Y;

import X.C0XNL;
import X.C1300104w8;
import X.C1704906fE;
import X.C1724606iP;
import X.C1737806kX;
import X.C1741306l6;
import X.C1804930wxc;
import X.C1804940wxd;
import X.C1I3C;
import X.C1I3I;
import X.C1I3J;
import X.C1I3K;
import X.C1I3O;
import X.C1I3Z;
import X.C21248617yr;
import X.C21415318ke;
import X.C2243681Cl1;
import X.C2243711Cl4;
import X.C2243731Cl6;
import X.C2381201I3f;
import X.C2381221I3h;
import X.C2381231I3i;
import X.InterfaceC1384605Nh;
import X.InterfaceC1669606Yx;
import X.InterfaceC1679906bC;
import X.InterfaceC1818206xV;
import X.InterfaceC2381211I3g;
import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.GridView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.performance.api.IPerfToolsService;
import com.bytedance.android.live.performance.views.PerftoolsRelativeLayout;
import com.bytedance.android.live.performance.views.charts.LineChartView;
import com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatus;
import com.bytedance.android.livesdkapi.depend.model.live.episode.Episode;
import com.bytedance.android.livesdkapi.depend.model.live.episode.EpisodeMod;
import com.bytedance.android.livesdkapi.depend.model.live.episode.EpisodeVideo;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.window.WindowViewHook;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes49.dex */
public class ACListenerS19S0101000_52 implements View.OnClickListener {
    public final int $t;
    public int i1;
    public Object l0;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.$t) {
            case 0:
                onClick$0(this, view);
                break;
            case 1:
                onClick$1(this, view);
                break;
            case 2:
                onClick$2(this, view);
                break;
        }
    }

    public static final void onClick$0(ACListenerS19S0101000_52 aCListenerS19S0101000_52, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$0(aCListenerS19S0101000_52, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS19S0101000_52.class.getName());
            LIZ$0(aCListenerS19S0101000_52, view);
        }
    }

    public static final void onClick$2(ACListenerS19S0101000_52 aCListenerS19S0101000_52, View view) {
        LinearLayout linearLayout;
        C1804940wxd c1804940wxd;
        LineChartView lineChartView;
        C2381201I3f c2381201I3f = (C2381201I3f) aCListenerS19S0101000_52.l0;
        int i = aCListenerS19S0101000_52.i1;
        c2381201I3f.d = i;
        InterfaceC2381211I3g interfaceC2381211I3g = c2381201I3f.c;
        if (interfaceC2381211I3g != null) {
            int iIntValue = c2381201I3f.getItem(i).intValue();
            C2381221I3h c2381221I3h = (C2381221I3h) interfaceC2381211I3g;
            if (c2381221I3h.LJIJI != null && c2381221I3h.LJIIL != null) {
                if (c2381221I3h.LJJIFFI != iIntValue && (linearLayout = c2381221I3h.LJIILIIL) != null && linearLayout.getVisibility() == 0 && c2381221I3h.LJIJI != null) {
                    LineChartView lineChartView2 = c2381221I3h.LJIIL;
                    if (C2381231I3i.LJIIIZ(iIntValue)) {
                        c1804940wxd = null;
                    } else {
                        c1804940wxd = C2381231I3i.LJII.get(Integer.valueOf(iIntValue));
                    }
                    lineChartView2.setCurrentDataShowRange(c1804940wxd);
                    List<Double> dataForPerformanceEntrance = c2381221I3h.LJIJI.getDataForPerformanceEntrance(iIntValue);
                    if (dataForPerformanceEntrance != null && (lineChartView = c2381221I3h.LJIIL) != null) {
                        lineChartView.setData(dataForPerformanceEntrance);
                    }
                    c2381221I3h.LJIILLIIL.setText(c2381221I3h.LJIJI.getPerformanceChartTitle(iIntValue));
                }
                c2381221I3h.LJJIFFI = iIntValue;
            }
        }
    }

    public static void LIZ$0(ACListenerS19S0101000_52 aCListenerS19S0101000_52, View view) {
        String simpleName;
        DataCenter dataCenter;
        InterfaceC1384605Nh interfaceC1384605Nh;
        int i;
        C1I3J c1i3j = ((C1I3K) aCListenerS19S0101000_52.l0).a;
        C1I3Z c1i3z = ((C1I3O) ((ArrayList) c1i3j.LJI).get(aCListenerS19S0101000_52.i1)).LIZ;
        if (c1i3z != null) {
            C1I3C c1i3c = c1i3z.LIZ;
            C1I3C c1i3c2 = c1i3j.LJIIIZ.get(c1i3c.LIZ);
            if (c1i3c2 == null) {
                c1i3c2 = new C1I3C();
                Intrinsics.checkNotNull(c1i3c);
                C1I3I.LIZ(c1i3c, c1i3c2);
                HashMap<String, C1I3C> map = c1i3j.LJIIIZ;
                String str = c1i3c.LIZ;
                if (str == null) {
                    str = "";
                }
                map.put(str, c1i3c2);
            }
            int i2 = c1i3c2.LJIILIIL.LIZJ;
            if (i2 != 0) {
                if (i2 != 1) {
                    if (i2 != 2) {
                        int i3 = 3;
                        if (i2 != 3) {
                            if (i2 != 5) {
                                if (i2 == 6 || i2 == 7) {
                                    c1i3j.LJIIIZ(c1i3c2);
                                }
                            } else if (c1i3c2.LJIILL == 3) {
                                C1741306l6.LIZIZ("该节目暂时无法播放", 0);
                            } else if (c1i3j.LIZ) {
                                Bundle bundle = new Bundle();
                                if (c1i3c2.LJIILL == 4) {
                                    bundle.putInt("live.intent.extra.ITEM_TYPE", 25);
                                } else {
                                    bundle.putInt("live.intent.extra.ITEM_TYPE", 16);
                                }
                                bundle.putLong("live.intent.extra.ITEM_ID", c1i3c2.LJIIJJI);
                                bundle.putString("live.intent.extra.VS_VIDEO_ID", c1i3c2.LIZ);
                                if (c1i3c2.LJIIL == 1) {
                                    bundle.putInt("live.intent.extra.SCREEN_ORIENTATION", 1);
                                } else {
                                    bundle.putInt("live.intent.extra.SCREEN_ORIENTATION", 0);
                                }
                                Episode episode = new Episode();
                                episode.title = c1i3c2.LIZJ;
                                episode.itemId = c1i3c2.LJIIJ;
                                episode.setId(c1i3c2.LJIIJJI);
                                episode.seasonId = c1i3c2.LJ;
                                episode.currentPeriod = c1i3c2.LIZIZ;
                                EpisodeMod episodeMod = new EpisodeMod();
                                episodeMod.episodeType = 1;
                                episodeMod.episodeRecordType = 1;
                                episodeMod.episodeSubType = 1;
                                int i4 = c1i3c2.LJIILL;
                                if (i4 != 0) {
                                    i3 = i4;
                                }
                                episodeMod.episodeStage = i3;
                                episode.episodeMod = episodeMod;
                                Long l = c1i3c2.LJIILJJIL.position;
                                if (l == null || l.longValue() != -1) {
                                    episode.vsWatermark = c1i3c2.LJIILJJIL;
                                }
                                EpisodeVideo episodeVideo = new EpisodeVideo();
                                episodeVideo.duration = c1i3c2.LJI;
                                episodeVideo.vid = c1i3c2.LIZ;
                                episode.video = episodeVideo;
                                if (c1i3c2.LJIIL == 1) {
                                    i = 2;
                                } else {
                                    i = 1;
                                }
                                episode.style = i;
                                IRoomAuthStatus iRoomAuthStatus = (IRoomAuthStatus) ((FlexModel) C21248617yr.LIZLLL(IRoomAuthStatus.class));
                                iRoomAuthStatus.setCastScreen(2);
                                iRoomAuthStatus.setMultiplierPlayback(1);
                                episode.setRoomAuthStatus(iRoomAuthStatus);
                                bundle.putString("live.intent.extra.VS_EPISODE", GsonProtectorUtils.toJson(new Gson(), episode));
                                Bundle bundle2 = new Bundle();
                                bundle2.putString("enter_from_merge", "personal_homepage");
                                bundle2.putString("enter_method", "my_download_list");
                                bundle.putBundle("live.intent.extra.ENTER_LIVE_EXTRA", bundle2);
                                Context context = c1i3j.LJ;
                                if (context != null) {
                                    C1724606iP.LIZ().startLive(context, c1i3c2.LJIIJJI, bundle);
                                }
                            } else {
                                C1737806kX c1737806kX = c1i3j.LJIIJJI;
                                if (c1737806kX != null && (interfaceC1384605Nh = c1737806kX.a) != null) {
                                    interfaceC1384605Nh.LIZ();
                                }
                                if (c1i3c2.LJIIZILJ != null) {
                                    InterfaceC1669606Yx interfaceC1669606YxLJ = C1704906fE.LJ();
                                    if (interfaceC1669606YxLJ != null) {
                                        C1737806kX c1737806kX2 = c1i3j.LJIIJJI;
                                        if (c1737806kX2 != null) {
                                            dataCenter = c1737806kX2.dataCenter;
                                        } else {
                                            dataCenter = null;
                                        }
                                        InterfaceC1679906bC interfaceC1679906bCLIZ = interfaceC1669606YxLJ.LIZ(dataCenter);
                                        if (interfaceC1679906bCLIZ != null) {
                                            interfaceC1679906bCLIZ.switchPlayVideo(c1i3c2.LJIIZILJ);
                                        }
                                    }
                                } else {
                                    Bundle bundle3 = new Bundle();
                                    bundle3.putString("enter_from_merge", "vs_player_detail");
                                    bundle3.putString("enter_method", "download_list");
                                    bundle3.putInt("live.intent.extra.ITEM_TYPE", 25);
                                    bundle3.putLong("live.intent.extra.ITEM_ID", c1i3c2.LJIIJJI);
                                    bundle3.putString("live.intent.extra.VS_VIDEO_ID", c1i3c2.LIZ);
                                    InterfaceC1818206xV interfaceC1818206xVLIZLLL = C1704906fE.LIZLLL();
                                    if (interfaceC1818206xVLIZLLL != null) {
                                        interfaceC1818206xVLIZLLL.LIZ(c1i3c2.LJIIJJI, "", bundle3);
                                    }
                                }
                            }
                        } else {
                            c1i3j.LJIIJ(c1i3c2);
                        }
                    } else {
                        c1i3j.LJIIIZ(c1i3c2);
                    }
                } else {
                    c1i3j.LJIIJ(c1i3c2);
                }
            } else {
                c1i3j.LJIIIZ(c1i3c2);
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS19S0101000_52.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.ch.rep2.ca.ui.ReplayCacheAdapter$bindBasicInfo$1", "com_bytedance_android_livesdk_chatroom_replay_cache_ui_ReplayCacheAdapter$bindBasicInfo$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static final void onClick$1(ACListenerS19S0101000_52 aCListenerS19S0101000_52, View view) {
        LineChartView lineChartView;
        C21415318ke c21415318ke = (C21415318ke) aCListenerS19S0101000_52.l0;
        int i = aCListenerS19S0101000_52.i1;
        C2381221I3h c2381221I3h = (C2381221I3h) c21415318ke.c;
        int i2 = c2381221I3h.LJJI;
        if (i2 != i) {
            if (i2 == 4) {
                if (c2381221I3h.LJIJ != null && c2381221I3h.LJ()) {
                    C2243681Cl1 c2243681Cl1 = c2381221I3h.LJIJ;
                    ((ArrayList) c2243681Cl1.b).clear();
                    c2243681Cl1.notifyDataSetChanged();
                }
            } else if (c2381221I3h.LJIIJJI != null && c2381221I3h.LIZLLL()) {
                C2243711Cl4 c2243711Cl4 = c2381221I3h.LJIIJJI;
                ((ArrayList) c2243711Cl4.b).clear();
                c2243711Cl4.notifyDataSetChanged();
            }
        }
        c2381221I3h.LJJI = i;
        c2381221I3h.LIZIZ();
        Activity activity = c2381221I3h.LJJ;
        if (activity != null && c2381221I3h.LIZ != null && c2381221I3h.LJIJI != null) {
            C1804940wxd c1804940wxd = null;
            PerftoolsRelativeLayout perftoolsRelativeLayout = (PerftoolsRelativeLayout) LayoutInflater.from(activity).inflate(R.layout.__res_0x7f0d43a1, (ViewGroup) null);
            c2381221I3h.LIZJ = perftoolsRelativeLayout;
            perftoolsRelativeLayout.setActivity(c2381221I3h.LJJ);
            FrameLayout frameLayout = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c2381221I3h.LIZJ, R.id.dxn);
            c2381221I3h.LJ = frameLayout;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(frameLayout, new ACListenerS88S0100000_52(c2381221I3h, 3));
            c2381221I3h.LJIILIIL = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c2381221I3h.LIZJ, R.id.fr__res_0x7f0a2990);
            c2381221I3h.LJIIJ = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c2381221I3h.LIZJ, R.id.fqr);
            c2381221I3h.LJIILLIIL = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c2381221I3h.LIZJ, R.id.fr__res_0x7f0a298e);
            c2381221I3h.LJIIL = (LineChartView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c2381221I3h.LIZJ, R.id.fr8);
            c2381221I3h.LJIIJJI = new C2243711Cl4(c2381221I3h.LJJ);
            c2381221I3h.LJIILJJIL = (GridView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c2381221I3h.LIZJ, R.id.fr_);
            c2381221I3h.LJIILL = new C2381201I3f(c2381221I3h.LJJ, c2381221I3h);
            c2381221I3h.LJIIZILJ = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c2381221I3h.LIZJ, R.id.fr9);
            c2381221I3h.LJIJ = new C2243681Cl1(c2381221I3h.LJJ);
            c2381221I3h.LJJIII = (Button) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c2381221I3h.LIZJ, R.id.fr6);
            c2381221I3h.LJJIIJ = (Button) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c2381221I3h.LIZJ, R.id.fr7);
            C2381201I3f c2381201I3f = c2381221I3h.LJIILL;
            c2381201I3f.LIZIZ(1000);
            c2381201I3f.LIZIZ(1001);
            c2381201I3f.LIZIZ(1002);
            c2381201I3f.LIZIZ(1003);
            c2381201I3f.LIZIZ(1004);
            c2381201I3f.LIZIZ(1005);
            c2381201I3f.LIZIZ(1006);
            c2381201I3f.LIZIZ(1007);
            c2381201I3f.LIZIZ(1008);
            c2381201I3f.LIZIZ(1009);
            c2381201I3f.LIZIZ(1010);
            c2381201I3f.LIZIZ(1011);
            c2381201I3f.LIZIZ(1012);
            c2381201I3f.LIZIZ(1013);
            c2381201I3f.LIZIZ(1015);
            c2381201I3f.LIZIZ(1016);
            c2381201I3f.LIZIZ(1017);
            c2381201I3f.LIZIZ(1018);
            c2381201I3f.LIZIZ(1020);
            for (int i3 = 0; i3 < c2381221I3h.LJIILL.getCount(); i3++) {
                int iIntValue = c2381221I3h.LJIILL.getItem(i3).intValue();
                if (!C2381231I3i.LJIIIZ(iIntValue)) {
                    C2381231I3i.LJII.put(Integer.valueOf(iIntValue), new C1804940wxd());
                }
            }
            c2381221I3h.LJIIJ.setAdapter(c2381221I3h.LJIIJJI);
            c2381221I3h.LJIILJJIL.setAdapter((ListAdapter) c2381221I3h.LJIILL);
            c2381221I3h.LJIIZILJ.setAdapter(c2381221I3h.LJIJ);
            c2381221I3h.LJIIJ.setLayoutManager(new LinearLayoutManager(c2381221I3h.LJJ));
            c2381221I3h.LJIIZILJ.setLayoutManager(new LinearLayoutManager(c2381221I3h.LJJ));
            WindowManager.LayoutParams layoutParams = c2381221I3h.LIZIZ;
            layoutParams.width = 950;
            layoutParams.height = -2;
            layoutParams.x = 0;
            layoutParams.y = (int) C1300104w8.LIZ(c2381221I3h.LJJ, 5.0f);
            c2381221I3h.LIZIZ.gravity = 8388611;
            c2381221I3h.LJFF();
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(c2381221I3h.LIZJ, c2381221I3h.LJIL);
            WindowManager windowManager = c2381221I3h.LIZ;
            PerftoolsRelativeLayout perftoolsRelativeLayout2 = c2381221I3h.LIZJ;
            WindowManager.LayoutParams layoutParams2 = c2381221I3h.LIZIZ;
            WindowViewHook.onWindowViewAdded(new Object[]{perftoolsRelativeLayout2, layoutParams2});
            windowManager.addView(perftoolsRelativeLayout2, layoutParams2);
            c2381221I3h.LJIIL.setWidth(c2381221I3h.LIZIZ.width);
            c2381221I3h.LJI = true;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c2381221I3h.LJJIII, new ACListenerS88S0100000_52(c2381221I3h, 4));
            c2381221I3h.LJJIII.setClickable(false);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c2381221I3h.LJJIIJ, new ACListenerS88S0100000_52(c2381221I3h, 5));
            c2381221I3h.LJJIIJ.setClickable(false);
            c2381221I3h.LJIIL.setBackwardButton(c2381221I3h.LJJIII);
            c2381221I3h.LJIIL.setForwardButton(c2381221I3h.LJJIIJ);
            int i4 = c2381221I3h.LJJI;
            if (i4 == -1) {
                c2381221I3h.LJIILIIL.setVisibility(8);
                c2381221I3h.LJIIJ.setVisibility(8);
            } else if (i4 == 4) {
                c2381221I3h.LJIILIIL.setVisibility(0);
                c2381221I3h.LJIIJ.setVisibility(8);
                IPerfToolsService iPerfToolsService = c2381221I3h.LJIJI;
                if (iPerfToolsService != null) {
                    TextView textView = c2381221I3h.LJIILLIIL;
                    C2381201I3f c2381201I3f2 = c2381221I3h.LJIILL;
                    textView.setText(iPerfToolsService.getPerformanceChartTitle(c2381201I3f2.getItem(c2381201I3f2.d).intValue()));
                }
            } else {
                c2381221I3h.LJIILIIL.setVisibility(8);
                c2381221I3h.LJIIJ.setVisibility(0);
            }
            IPerfToolsService iPerfToolsService2 = c2381221I3h.LJIJI;
            if (iPerfToolsService2 != null) {
                List<C2243731Cl6> dataForEntrance = iPerfToolsService2.getDataForEntrance(c2381221I3h.LJJI);
                List<Double> dataForPerformanceEntrance = c2381221I3h.LJIJI.getDataForPerformanceEntrance(c2381221I3h.LJJIFFI);
                if (c2381221I3h.LJJ != null && c2381221I3h.LJI && dataForEntrance != null) {
                    for (C2243731Cl6 c2243731Cl6 : dataForEntrance) {
                        if (c2381221I3h.LJJI == 4) {
                            if (c2381221I3h.LJIJ != null && c2381221I3h.LJ()) {
                                if (!C1804930wxc.LIZ()) {
                                    c2381221I3h.LJJII.post(new ARunnableS179S0200000_48(c2381221I3h, c2243731Cl6, 7));
                                } else {
                                    c2381221I3h.LJIJ.LLLLIL(c2243731Cl6);
                                }
                            }
                        } else if (c2381221I3h.LJIIJJI != null && c2381221I3h.LIZLLL()) {
                            if (!C1804930wxc.LIZ()) {
                                c2381221I3h.LJJII.post(new ARunnableS179S0200000_48(c2381221I3h, c2243731Cl6, 8));
                            } else {
                                c2381221I3h.LJIIJJI.LLLLIL(c2243731Cl6);
                            }
                        }
                    }
                    if (c2381221I3h.LJJI == 4 && dataForPerformanceEntrance != null && (lineChartView = c2381221I3h.LJIIL) != null) {
                        int i5 = c2381221I3h.LJJIFFI;
                        if (!C2381231I3i.LJIIIZ(i5)) {
                            c1804940wxd = C2381231I3i.LJII.get(Integer.valueOf(i5));
                        }
                        lineChartView.setCurrentDataShowRange(c1804940wxd);
                        LineChartView lineChartView2 = c2381221I3h.LJIIL;
                        if (lineChartView2 != null) {
                            lineChartView2.setData(dataForPerformanceEntrance);
                        }
                    }
                }
            }
        }
    }

    public ACListenerS19S0101000_52(Object obj, int i, int i2) {
        this.$t = i2;
        this.l0 = obj;
        this.i1 = i;
    }
}
