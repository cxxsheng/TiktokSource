package X;

import android.util.LongSparseArray;
import android.widget.RelativeLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.chatroom.vs_base.util.DataCenterExtensionsKt;
import com.bytedance.android.livesdk.vscore_api.tab.MultiTabType;
import com.bytedance.android.livesdk.vscore_impl.component.tabs.LivePagerTabsStrip;
import com.bytedance.android.livesdk.vscore_impl.component.tabs.LiveTabsWidget;
import com.bytedance.android.livesdk.vscore_impl.component.tabs.utils.TabTraceMonitor;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.episode.Episode;
import com.bytedance.android.livesdkapi.depend.model.live.matchroom.EpisodeBasicInfo;
import com.bytedance.android.livesdkapi.depend.model.live.vs.MultiTab;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06w4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1809306w4 {
    /* JADX WARN: Type inference failed for: r0v1, types: [X.07KL] */
    public final C07KL LIZ(final C1809206w3 manager) {
        Intrinsics.checkNotNullParameter(manager, "manager");
        return new LiveTabsWidget(manager) { // from class: X.07KL
            public final InterfaceC1809406w5 s;

            @Override // com.bytedance.android.livesdk.vscore_impl.component.tabs.LiveTabsWidget, com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                super.onStateChanged(lifecycleOwner, event);
            }

            @Override // com.bytedance.android.livesdk.vscore_impl.component.tabs.LiveTabsWidget
            public final InterfaceC1886907Km Ah() {
                final DataCenter dataCenter = this.dataCenter;
                return new InterfaceC1886907Km(dataCenter) { // from class: X.07KN
                    public final DataCenter LIZ;

                    {
                        this.LIZ = dataCenter;
                    }

                    @Override // X.InterfaceC1886907Km
                    public final void LIZ(Map<String, String> logMap) {
                        InterfaceC1894107Ng interfaceC1894107NgLJFF;
                        Intrinsics.checkNotNullParameter(logMap, "logMap");
                        DataCenter dataCenter2 = this.LIZ;
                        if (dataCenter2 != null && (interfaceC1894107NgLJFF = C1756906nc.LJFF()) != null) {
                            interfaceC1894107NgLJFF.sendLog(dataCenter2, "livesdk_replay_video_tab_duration", logMap, new Object[0]);
                        }
                    }

                    @Override // X.InterfaceC1886907Km
                    public final void LIZIZ(Map<String, String> logMap) {
                        Intrinsics.checkNotNullParameter(logMap, "logMap");
                        DataCenter dataCenter2 = this.LIZ;
                        if (dataCenter2 != null) {
                            logMap.put("is_replay", ProfileManager.VERSION);
                            InterfaceC1894107Ng interfaceC1894107NgLJFF = C1756906nc.LJFF();
                            if (interfaceC1894107NgLJFF != null) {
                                interfaceC1894107NgLJFF.sendLog(dataCenter2, "livesdk_replay_video_tab_entrance_show", logMap, new Object[0]);
                            }
                        }
                    }

                    @Override // X.InterfaceC1886907Km
                    public final void LIZJ(Map<String, String> logMap) {
                        InterfaceC1894107Ng interfaceC1894107NgLJFF;
                        Intrinsics.checkNotNullParameter(logMap, "logMap");
                        DataCenter dataCenter2 = this.LIZ;
                        if (dataCenter2 != null && (interfaceC1894107NgLJFF = C1756906nc.LJFF()) != null) {
                            interfaceC1894107NgLJFF.sendLog(dataCenter2, "livesdk_replay_video_tab_show", logMap, new Object[0]);
                        }
                    }
                };
            }

            @Override // com.bytedance.android.livesdk.vscore_impl.component.tabs.LiveTabsWidget
            public final Fragment zh() {
                InterfaceC1144304Sw<Pair<Fragment, FragmentManager>> interfaceC1144304SwLIZLLL;
                Pair<Fragment, FragmentManager> pair;
                InterfaceC1753706n6 interfaceC1753706n6LIZJ = C1756906nc.LIZJ();
                if (interfaceC1753706n6LIZJ != null && (interfaceC1144304SwLIZLLL = interfaceC1753706n6LIZJ.LIZLLL(this.dataCenter)) != null && (pair = interfaceC1144304SwLIZLLL.get()) != null) {
                    return pair.getFirst();
                }
                return null;
            }

            @Override // com.bytedance.android.livesdk.vscore_impl.component.tabs.LiveTabsWidget
            public final List<MultiTab.TabItem> Kg() {
                long roomId;
                Episode episodeLIZ;
                EpisodeBasicInfo episodeBasicInfo;
                MultiTab replaysTabs;
                List<MultiTab.TabItem> validTabs;
                IRoom iRoomLJ;
                LongSparseArray<ArrayList<C1887007Kn>> longSparseArray = C1886807Kl.LIZ;
                DataCenter dataCenter = this.dataCenter;
                if (dataCenter != null && (iRoomLJ = C1883907Ji.LJ(dataCenter)) != null) {
                    roomId = iRoomLJ.getRoomId();
                } else {
                    roomId = 0;
                }
                C1886807Kl.LIZ(roomId, TabTraceMonitor.MultitabLinkEvent.MultitabLoadDataInit, null);
                ArrayList arrayList = new ArrayList();
                DataCenter dataCenter2 = this.dataCenter;
                if (dataCenter2 != null && (episodeLIZ = DataCenterExtensionsKt.LIZ(dataCenter2)) != null && (episodeBasicInfo = episodeLIZ.episodeBasicInfo) != null && (replaysTabs = episodeBasicInfo.getReplaysTabs()) != null && (validTabs = replaysTabs.getValidTabs()) != null) {
                    arrayList.addAll(validTabs);
                }
                return arrayList;
            }

            @Override // com.bytedance.android.livesdk.vscore_impl.component.tabs.LiveTabsWidget
            public final Long th() {
                long tabId;
                Long l;
                DataCenter dataCenter = this.dataCenter;
                if (dataCenter != null && (l = (Long) dataCenter.get("multitab_select_tabid", (String) Long.valueOf(MultiTabType.REPLAY_TAB.getTabId()))) != null) {
                    tabId = l.longValue();
                } else {
                    tabId = MultiTabType.REPLAY_TAB.getTabId();
                }
                return Long.valueOf(tabId);
            }

            @Override // com.bytedance.android.livesdk.vscore_impl.component.tabs.LiveTabsWidget
            public final String Jg() {
                Long lValueOf;
                Episode episodeLIZ;
                EpisodeBasicInfo episodeBasicInfo;
                MultiTab replaysTabs;
                List<MultiTab.TabItem> validTabs;
                Object next;
                String color;
                C1886207Kf c1886207Kf;
                List<C1886207Kf> list = this.f;
                if (list != null && (c1886207Kf = (C1886207Kf) CollectionsKt___CollectionsKt.getOrNull(list, this.g)) != null) {
                    lValueOf = Long.valueOf(c1886207Kf.LIZIZ);
                } else {
                    lValueOf = null;
                }
                DataCenter dataCenter = this.dataCenter;
                Intrinsics.checkNotNullExpressionValue(dataCenter, "dataCenter");
                EpisodeBasicInfo episodeBasicInfo2 = DataCenterExtensionsKt.LIZ(dataCenter).episodeBasicInfo;
                if (episodeBasicInfo2 != null && (replaysTabs = episodeBasicInfo2.getReplaysTabs()) != null && (validTabs = replaysTabs.getValidTabs()) != null) {
                    Iterator<T> it = validTabs.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            next = it.next();
                            long tabId = ((MultiTab.TabItem) next).getTabId();
                            if (lValueOf != null && tabId == lValueOf.longValue()) {
                                break;
                            }
                        } else {
                            next = null;
                            break;
                        }
                    }
                    MultiTab.TabItem tabItem = (MultiTab.TabItem) next;
                    if (tabItem != null && (color = tabItem.getColor()) != null) {
                        return color;
                    }
                }
                DataCenter dataCenter2 = this.dataCenter;
                if (dataCenter2 == null || (episodeLIZ = DataCenterExtensionsKt.LIZ(dataCenter2)) == null || (episodeBasicInfo = episodeLIZ.episodeBasicInfo) == null) {
                    return null;
                }
                return episodeBasicInfo.getColor();
            }

            {
                Intrinsics.checkNotNullParameter(manager, "manager");
                this.s = manager;
            }

            @Override // com.bytedance.android.livesdk.vscore_impl.component.tabs.LiveTabsWidget
            public final void Ih(int i) {
                Jh(i, 0, C1621630sBy.LJIIIIZZ(R.dimen.__res_0x7f070d9d));
            }

            @Override // com.bytedance.android.livesdk.vscore_impl.component.tabs.LiveTabsWidget, com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
            public final void onInit(Object[] objArr) {
                super.onInit(objArr);
                Lg(false);
                LivePagerTabsStrip livePagerTabsStrip = this.c;
                if (livePagerTabsStrip != null) {
                    livePagerTabsStrip.setUnderlineColor(0);
                }
            }

            @Override // com.bytedance.android.livesdk.vscore_impl.component.tabs.LiveTabsWidget
            public final void xh(long j) {
                DataCenter dataCenter = this.dataCenter;
                if (dataCenter != null) {
                    dataCenter.lambda$put$1("multitab_select_tabid", Long.valueOf(j));
                }
                Kh(true);
            }

            @Override // com.bytedance.android.livesdk.vscore_impl.component.tabs.LiveTabsWidget
            public final C1886107Ke Ig(MultiTab.TabItem tabItem) {
                Intrinsics.checkNotNullParameter(tabItem, "tabItem");
                if (tabItem.getTabId() == MultiTabType.REPLAY_TAB.getTabId()) {
                    long tabId = tabItem.getTabId();
                    String tabName = tabItem.getTabName();
                    if (tabName == null) {
                        tabName = "";
                    }
                    return new C1886107Ke(tabName, this.s.LIZ(), tabId);
                }
                return null;
            }

            @Override // com.bytedance.android.livesdk.vscore_impl.component.tabs.LiveTabsWidget, com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
            public final void onLoad(Object[] objArr) {
                this.i = true;
                super.onLoad(objArr);
                String strJg = Jg();
                if (strJg != null && strJg.length() > 0) {
                    try {
                        int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(strJg);
                        RelativeLayout relativeLayout = this.b;
                        if (relativeLayout != null) {
                            relativeLayout.setBackgroundColor(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor);
                        }
                    } catch (IllegalArgumentException e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.li.rep2.w.rep86", "olo", "java/lang/IllegalArgumentException", ProfileManager.VERSION);
                    }
                }
                Jh(C847640X6x.LIZLLL(), 0, C1621630sBy.LJIIIIZZ(R.dimen.__res_0x7f070d9d));
                this.i = false;
            }

            /* JADX WARN: Removed duplicated region for block: B:6:0x001c  */
            @Override // com.bytedance.android.livesdk.vscore_impl.component.tabs.LiveTabsWidget
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final android.net.Uri.Builder Lh(java.lang.String r6) {
                /*
                    r5 = this;
                    java.lang.String r0 = "url"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
                    X.07KR r2 = X.C1756906nc.LJ()
                    if (r2 == 0) goto L1c
                    android.net.Uri r1 = android.net.Uri.parse(r6)
                    java.lang.String r0 = "parse(...)"
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
                    com.bytedance.ies.sdk.widgets.DataCenter r0 = r5.dataCenter
                    android.net.Uri r0 = r2.LIZ(r1, r0)
                    if (r0 != 0) goto L20
                L1c:
                    android.net.Uri r0 = android.net.Uri.parse(r6)
                L20:
                    java.lang.String r0 = r0.toString()
                    android.net.Uri r0 = android.net.Uri.parse(r0)
                    android.net.Uri$Builder r4 = r0.buildUpon()
                    java.lang.String r0 = "is_replay"
                    java.lang.String r2 = "1"
                    r4.appendQueryParameter(r0, r2)
                    com.bytedance.ies.sdk.widgets.DataCenter r0 = r5.dataCenter
                    if (r0 == 0) goto L7f
                    com.bytedance.android.livesdkapi.depend.model.live.episode.Episode r0 = com.bytedance.android.livesdk.chatroom.vs_base.util.DataCenterExtensionsKt.LIZ(r0)
                    if (r0 == 0) goto L7f
                    int r1 = r0.style
                    r0 = 2
                    if (r1 != r0) goto L7f
                L42:
                    java.lang.String r0 = "vs_is_portrait_content"
                    r4.appendQueryParameter(r0, r2)
                    com.bytedance.ies.sdk.widgets.DataCenter r0 = r5.dataCenter
                    if (r0 == 0) goto L60
                    com.bytedance.android.livesdkapi.depend.model.live.episode.Episode r0 = com.bytedance.android.livesdk.chatroom.vs_base.util.DataCenterExtensionsKt.LIZ(r0)
                    if (r0 == 0) goto L60
                    com.bytedance.android.livesdkapi.depend.model.live.matchroom.EpisodeBasicInfo r0 = r0.episodeBasicInfo
                    if (r0 == 0) goto L60
                    java.lang.String r1 = r0.getReplayThemeId()
                    if (r1 == 0) goto L60
                    java.lang.String r0 = "theme_id"
                    r4.appendQueryParameter(r0, r1)
                L60:
                    com.bytedance.ies.sdk.widgets.DataCenter r0 = r5.dataCenter
                    if (r0 == 0) goto L7b
                    com.bytedance.android.livesdkapi.depend.model.live.episode.Episode r0 = com.bytedance.android.livesdk.chatroom.vs_base.util.DataCenterExtensionsKt.LIZ(r0)
                    if (r0 == 0) goto L7b
                    com.bytedance.android.livesdkapi.depend.model.live.matchroom.EpisodeBasicInfo r0 = r0.episodeBasicInfo
                    if (r0 == 0) goto L7b
                    long r2 = r0.getContentId()
                    java.lang.String r1 = "vs_content_id"
                    java.lang.String r0 = java.lang.String.valueOf(r2)
                    r4.appendQueryParameter(r1, r0)
                L7b:
                    kotlin.jvm.internal.Intrinsics.checkNotNull(r4)
                    return r4
                L7f:
                    java.lang.String r2 = "0"
                    goto L42
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C07KL.Lh(java.lang.String):android.net.Uri$Builder");
            }
        };
    }
}
