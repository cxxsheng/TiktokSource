package X;

import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.luna.biz.entitlement.bean.SubsInfo;
import com.ss.android.ugc.aweme.apibean.miniluna.idl.IPlayable;
import com.ss.android.ugc.aweme.comment.services.AwemeCommentCount;
import com.ss.android.ugc.aweme.dsp.common.utils.DiversionFromAction;
import com.ss.android.ugc.aweme.dsp.common.utils.MiniLunaCommonParams;
import com.ss.android.ugc.aweme.dsp.common.utils.MiniLunaLoggerUtil;
import com.ss.android.ugc.aweme.dsp.common.utils.MusicKVUtils;
import com.ss.android.ugc.aweme.dsp.luna.EnterMiniMethod;
import com.ss.android.ugc.aweme.dsp.luna.GuideUseLunaScene;
import com.ss.android.ugc.aweme.dsp.luna.MainTitleTagStyle;
import com.ss.android.ugc.aweme.dsp.luna.MiniLunaEnterData;
import com.ss.android.ugc.aweme.dsp.luna.event.DirectToLunaClickArea;
import com.ss.android.ugc.aweme.dsp.playerservice.datasource.MDLunaDataSource;
import com.ss.android.ugc.aweme.dsp.playpage.base.MDPlayerBaseViewModel;
import com.ss.android.ugc.aweme.external.DiversionEntranceParam;
import com.ss.android.ugc.aweme.external.MobParam;
import com.ss.android.ugc.aweme.miniluna.DspType;
import com.ss.android.ugc.aweme.miniluna.diversion.MiniLunaGuideUseLunaUtil;
import com.ss.android.ugc.aweme.miniluna.idl.media.Track;
import com.ss.android.ugc.aweme.miniluna.idl.media.TrackPlayable;
import com.ss.android.ugc.aweme.miniluna.util.DiversionBottomBarAction;
import com.ss.android.ugc.aweme.miniluna.util.DiversionEntranceUtils;
import com.ss.android.ugc.aweme.miniluna.util.VipRefresher;
import com.ss.android.ugc.aweme.player.player.PageContext;
import com.ss.android.ugc.aweme.settings.GuideUseLunaDialogScene;
import java.util.HashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS923S0100000_39;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Akw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public abstract class AbstractC2192671Akw extends MDPlayerBaseViewModel implements InterfaceC2195121Aot {
    public boolean A;
    public boolean B;
    public boolean C;
    public final boolean s = true;

    /* renamed from: t, reason: collision with root package name */
    public final MutableLiveData<Boolean> f4587t = new MutableLiveData<>();
    public final MutableLiveData<Boolean> u = new MutableLiveData<>();
    public final MutableLiveData<C2194581Ao1> v = new MutableLiveData<>();
    public final MutableLiveData<C1363680lTv> w = new MutableLiveData<>();
    public final MutableLiveData<AwemeCommentCount> x = new MutableLiveData<>();
    public MDLunaDataSource y;
    public Function1<? super C12Y1, Unit> z;

    @Override // X.InterfaceC2195121Aot
    public final void HI0() {
    }

    @Override // com.ss.android.ugc.aweme.dsp.playpage.base.MDPlayerBaseViewModel
    public final boolean bl1() {
        return this.s;
    }

    @Override // X.InterfaceC2195121Aot
    public final void oP() {
        nl1();
    }

    @Override // X.InterfaceC2195121Aot
    public final void tZ0() {
        nl1();
    }

    @Override // com.ss.android.ugc.aweme.dsp.playpage.base.MDPlayerBaseViewModel, X.C1363370lTQ, androidx.lifecycle.ViewModel
    public void onCleared() {
        Lazy<VipRefresher> lazy = VipRefresher.f;
        C2191661AjJ.LIZ().LJIIJ(this);
        super.onCleared();
    }

    public final void kl1() {
        MDLunaDataSource mDLunaDataSource;
        AbstractC2194381Anh abstractC2194381AnhAl1 = al1();
        C2194581Ao1 current = null;
        if (abstractC2194381AnhAl1 != null) {
            current = abstractC2194381AnhAl1.getCurrent();
        }
        if ((current instanceof MDLunaDataSource) && (mDLunaDataSource = (MDLunaDataSource) current) != null) {
            this.y = mDLunaDataSource;
        }
    }

    public final void nl1() {
        DiversionEntranceParam diversionEntranceParam;
        Object lunaOriginData;
        Track track;
        Function1<? super C12Y1, Unit> function1 = this.z;
        if (function1 != null) {
            PageContext pageContext = this.b;
            TrackPlayable trackPlayable = null;
            if (pageContext != null) {
                diversionEntranceParam = pageContext.e;
            } else {
                diversionEntranceParam = null;
            }
            DiversionBottomBarAction diversionBottomBarAction = DiversionBottomBarAction.VipStatusChanged;
            MDLunaDataSource mDLunaDataSource = this.y;
            if (mDLunaDataSource != null) {
                lunaOriginData = mDLunaDataSource.getLunaOriginData();
            } else {
                lunaOriginData = null;
            }
            if (lunaOriginData instanceof TrackPlayable) {
                trackPlayable = (TrackPlayable) lunaOriginData;
            }
            boolean z = false;
            if (trackPlayable != null && (track = trackPlayable.getTrack()) != null && track.getOnlyVipPlayable()) {
                z = true;
            }
            function1.invoke(DiversionEntranceUtils.LIZ(diversionEntranceParam, diversionBottomBarAction, true, z));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void ml1(X.C2194581Ao1 r5) {
        /*
            r4 = this;
            com.ss.android.ugc.aweme.player.player.PageContext r0 = r4.b
            r1 = 1
            r3 = 0
            if (r0 == 0) goto L2f
            com.ss.android.ugc.aweme.external.DiversionEntranceParam r0 = r0.e
            if (r0 == 0) goto L2f
            boolean r0 = r0.LJ()
            if (r0 != r1) goto L2f
            r2 = 1
            com.ss.android.ugc.aweme.player.player.PageContext r0 = r4.b
            if (r0 == 0) goto L30
            com.ss.android.ugc.aweme.external.DiversionEntranceParam r0 = r0.e
            if (r0 == 0) goto L30
            boolean r0 = r0.LIZLLL()
            if (r0 != r1) goto L30
        L1f:
            androidx.lifecycle.MutableLiveData<X.1Ao1> r0 = r4.v
            r0.postValue(r5)
        L24:
            com.ss.android.ugc.aweme.player.player.PageContext r0 = r4.b
            if (r0 == 0) goto L2e
            com.ss.android.ugc.aweme.external.DiversionEntranceParam r0 = r0.e
            if (r0 == 0) goto L2e
            r0.h = r3
        L2e:
            return
        L2f:
            r2 = 0
        L30:
            androidx.lifecycle.MutableLiveData<java.lang.Boolean> r1 = r4.f4587t
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            r1.setValue(r0)
            if (r2 == 0) goto L24
            goto L1f
        */
        throw new UnsupportedOperationException("Method not decompiled: X.AbstractC2192671Akw.ml1(X.1Ao1):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0046  */
    @org.greenrobot.eventbus.Subscribe
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onLunaUserInfoChangeEvent(X.C2193061AlZ r6) {
        /*
            r5 = this;
            java.lang.String r0 = "event"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            X.1Anh r0 = r5.al1()
            r4 = 0
            if (r0 == 0) goto L4c
            X.1Ao1 r1 = r0.getCurrent()
        L10:
            boolean r0 = r1 instanceof com.ss.android.ugc.aweme.dsp.playerservice.datasource.MDLunaDataSource
            if (r0 == 0) goto L4a
            com.ss.android.ugc.aweme.dsp.playerservice.datasource.MDLunaDataSource r1 = (com.ss.android.ugc.aweme.dsp.playerservice.datasource.MDLunaDataSource) r1
            if (r1 == 0) goto L4a
            com.ss.android.ugc.aweme.apibean.miniluna.idl.IPlayable r1 = r1.getLunaOriginData()
        L1c:
            boolean r0 = r1 instanceof com.ss.android.ugc.aweme.miniluna.idl.media.TrackPlayable
            if (r0 == 0) goto L48
            com.ss.android.ugc.aweme.miniluna.idl.media.TrackPlayable r1 = (com.ss.android.ugc.aweme.miniluna.idl.media.TrackPlayable) r1
        L22:
            r3 = 0
            if (r1 == 0) goto L46
            com.ss.android.ugc.aweme.miniluna.idl.media.Track r0 = r1.getTrack()
            if (r0 == 0) goto L46
            boolean r0 = r0.getOnlyVipPlayable()
            r2 = 1
            if (r0 != r2) goto L46
        L32:
            kotlin.jvm.functions.Function1<? super X.12Y1, kotlin.Unit> r1 = r5.z
            if (r1 == 0) goto L45
            com.ss.android.ugc.aweme.player.player.PageContext r0 = r5.b
            if (r0 == 0) goto L3c
            com.ss.android.ugc.aweme.external.DiversionEntranceParam r4 = r0.e
        L3c:
            com.ss.android.ugc.aweme.miniluna.util.DiversionBottomBarAction r0 = com.ss.android.ugc.aweme.miniluna.util.DiversionBottomBarAction.UserInfoArrived
            X.12Y1 r0 = com.ss.android.ugc.aweme.miniluna.util.DiversionEntranceUtils.LIZ(r4, r0, r3, r2)
            r1.invoke(r0)
        L45:
            return
        L46:
            r2 = 0
            goto L32
        L48:
            r1 = r4
            goto L22
        L4a:
            r1 = r4
            goto L1c
        L4c:
            r1 = r4
            goto L10
        */
        throw new UnsupportedOperationException("Method not decompiled: X.AbstractC2192671Akw.onLunaUserInfoChangeEvent(X.1AlZ):void");
    }

    @Override // X.InterfaceC2195121Aot
    public final void cW(SubsInfo oldState, SubsInfo newState) {
        Intrinsics.checkNotNullParameter(oldState, "oldState");
        Intrinsics.checkNotNullParameter(newState, "newState");
        nl1();
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0023  */
    @Override // com.ss.android.ugc.aweme.dsp.playpage.base.MDPlayerBaseViewModel
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void cl1(com.ss.android.ugc.aweme.dsp.common.api.bean.dsp.DspScene r3, com.ss.android.ugc.aweme.dsp.MDPageKey r4) {
        /*
            r2 = this;
            java.lang.String r0 = "scene"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            super.cl1(r3, r4)
            com.ss.android.ugc.aweme.player.player.PageContext r0 = r2.b
            if (r0 == 0) goto L23
            com.ss.android.ugc.aweme.external.DiversionEntranceParam r0 = r0.e
            if (r0 == 0) goto L23
            boolean r1 = r0.LJ()
            r0 = 1
            if (r1 != r0) goto L23
        L17:
            r2.B = r0
            kotlin.Lazy<com.ss.android.ugc.aweme.miniluna.util.VipRefresher> r0 = com.ss.android.ugc.aweme.miniluna.util.VipRefresher.f
            com.ss.android.ugc.aweme.miniluna.util.VipRefresher r0 = X.C2191661AjJ.LIZ()
            r0.LIZJ(r2)
            return
        L23:
            r0 = 0
            goto L17
        */
        throw new UnsupportedOperationException("Method not decompiled: X.AbstractC2192671Akw.cl1(com.ss.android.ugc.aweme.dsp.common.api.bean.dsp.DspScene, com.ss.android.ugc.aweme.dsp.MDPageKey):void");
    }

    public final void il1(DirectToLunaClickArea clickArea, String isShowComplianceInfo) {
        C2194581Ao1 current;
        Object lunaOriginData;
        String sceneName;
        String str;
        MobParam mobParam;
        MDLunaDataSource mDLunaDataSource;
        Intrinsics.checkNotNullParameter(clickArea, "clickArea");
        Intrinsics.checkNotNullParameter(isShowComplianceInfo, "isShowComplianceInfo");
        AbstractC2194381Anh abstractC2194381AnhAl1 = al1();
        TrackPlayable trackPlayable = null;
        if (abstractC2194381AnhAl1 != null) {
            current = abstractC2194381AnhAl1.getCurrent();
        } else {
            current = null;
        }
        if ((current instanceof MDLunaDataSource) && (mDLunaDataSource = (MDLunaDataSource) current) != null) {
            lunaOriginData = mDLunaDataSource.getLunaOriginData();
        } else {
            lunaOriginData = null;
        }
        if (lunaOriginData instanceof TrackPlayable) {
            trackPlayable = (TrackPlayable) lunaOriginData;
        }
        PageContext pageContext = this.b;
        if (pageContext == null || (mobParam = pageContext.c) == null || (sceneName = mobParam.getSceneName()) == null) {
            sceneName = "";
        }
        boolean zLIZ = C12YL.LIZ(sceneName);
        C2193121Alf c2193121AlfLIZ = C2192571Akm.LIZ(trackPlayable, clickArea);
        MiniLunaCommonParams miniLunaCommonParamsLIZ = C2189291AfU.LIZ(this.b, DspType.MINI);
        HashMap map = new HashMap();
        map.put("is_show_compliance_info", isShowComplianceInfo);
        if (zLIZ) {
            str = "coin";
        } else {
            str = "not_coin";
        }
        map.put("excitation_type", str);
        MiniLunaLoggerUtil.LJIJI(miniLunaCommonParamsLIZ, c2193121AlfLIZ, map);
    }

    public final void ll1(C2194581Ao1 c2194581Ao1, FragmentActivity fragmentActivity) {
        EnterMiniMethod enterMiniMethod;
        GuideUseLunaScene guideUseLunaScene;
        GuideUseLunaDialogScene guideUseLunaDialogScene;
        MDLunaDataSource mDLunaDataSource;
        MobParam mobParam;
        MiniLunaEnterData miniLunaEnterData;
        Context applicationContext = fragmentActivity;
        PageContext pageContext = this.b;
        IPlayable lunaOriginData = null;
        if (pageContext != null && (mobParam = pageContext.c) != null && (miniLunaEnterData = mobParam.getMiniLunaEnterData()) != null) {
            enterMiniMethod = miniLunaEnterData.b;
        } else {
            enterMiniMethod = null;
        }
        EnterMiniMethod.Companion.getClass();
        if (Intrinsics.areEqual(enterMiniMethod, EnterMiniMethod.IM_CHAT)) {
            guideUseLunaScene = GuideUseLunaScene.MINI_DEFAULT_POPUP_IM;
        } else {
            guideUseLunaScene = GuideUseLunaScene.MINI_DEFAULT_POPUP;
        }
        if ((c2194581Ao1 instanceof MDLunaDataSource) && (mDLunaDataSource = (MDLunaDataSource) c2194581Ao1) != null) {
            lunaOriginData = mDLunaDataSource.getLunaOriginData();
        }
        if (lunaOriginData != null && C2193501AmH.LIZJ(lunaOriginData)) {
            GuideUseLunaDialogScene.Companion.getClass();
            guideUseLunaDialogScene = GuideUseLunaDialogScene.MINI_DEFAULT_POPUP_VIP;
        } else {
            GuideUseLunaDialogScene.Companion.getClass();
            guideUseLunaDialogScene = GuideUseLunaDialogScene.MINI_DEFAULT_POPUP;
        }
        MiniLunaGuideUseLunaUtil miniLunaGuideUseLunaUtil = MiniLunaGuideUseLunaUtil.LIZ;
        DiversionFromAction diversionFromAction = DiversionFromAction.MINI_INTERCEPT_PLAY_GUIDE_DIALOG;
        GuideUseLunaScene guideUseLunaSceneLIZ = C2199171AvQ.LIZ(guideUseLunaScene);
        if (applicationContext == null) {
            applicationContext = AppContextManager.INSTANCE.getApplicationContext();
        }
        PageContext pageContext2 = this.b;
        ALambdaS923S0100000_39 aLambdaS923S0100000_39 = new ALambdaS923S0100000_39(this, 481);
        MainTitleTagStyle mainTitleTagStyle = MainTitleTagStyle.DEFAULT;
        Function0<Unit> function0 = new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.miniluna.playpage.base.MDLunaBasePlayerViewModel$showInterceptPlayByGuideDialog$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                Lazy lazy = MusicKVUtils.LIZ;
                int iIntValue = ((Number) MusicKVUtils.LIZLLL("total_show_time_in_lifecycle", 0)).intValue();
                MusicKVUtils.LJI(Integer.valueOf(iIntValue + 1), "total_show_time_in_lifecycle");
                if (iIntValue == 0) {
                    MusicKVUtils.LJI(Long.valueOf(System.currentTimeMillis()), "first_show_in_lifecycle_time");
                }
                this.this$0.C = true;
                return Unit.INSTANCE;
            }
        };
        miniLunaGuideUseLunaUtil.getClass();
        MiniLunaGuideUseLunaUtil.LIZLLL(diversionFromAction, guideUseLunaSceneLIZ, guideUseLunaDialogScene, applicationContext, lunaOriginData, pageContext2, aLambdaS923S0100000_39, true, true, mainTitleTagStyle, function0);
    }

    public final void hl1(GuideUseLunaScene scene, boolean z) {
        String playableId;
        IPlayable lunaOriginData;
        String id;
        List<String> list;
        String strLIZJ;
        DiversionEntranceParam diversionEntranceParam;
        DiversionEntranceParam diversionEntranceParam2;
        MobParam mobParam;
        MiniLunaEnterData miniLunaEnterData;
        String str;
        DiversionEntranceParam diversionEntranceParam3;
        TrackPlayable trackPlayable;
        DiversionEntranceParam diversionEntranceParam4;
        Intrinsics.checkNotNullParameter(scene, "scene");
        PageContext pageContext = this.b;
        String str2 = "";
        if (pageContext == null || (diversionEntranceParam4 = pageContext.e) == null || (playableId = diversionEntranceParam4.a) == null) {
            playableId = "";
        }
        MDLunaDataSource mDLunaDataSource = this.y;
        HashMap<String, String> map = null;
        if (mDLunaDataSource != null) {
            lunaOriginData = mDLunaDataSource.getLunaOriginData();
        } else {
            lunaOriginData = null;
        }
        if (!(lunaOriginData instanceof TrackPlayable) || (trackPlayable = (TrackPlayable) lunaOriginData) == null) {
            id = "";
        } else {
            MDLunaDataSource mDLunaDataSource2 = this.y;
            if (mDLunaDataSource2 == null) {
                id = "";
            } else {
                id = mDLunaDataSource2.getId();
            }
            playableId = trackPlayable.getPlayableId();
        }
        PageContext pageContext2 = this.b;
        if (pageContext2 != null && (diversionEntranceParam3 = pageContext2.e) != null && (list = diversionEntranceParam3.b) != null && (!list.isEmpty())) {
            playableId = (String) CollectionsKt___CollectionsKt.firstOrNull((List) list);
            if (playableId == null) {
                playableId = "";
            }
        } else {
            list = null;
        }
        MiniLunaGuideUseLunaUtil miniLunaGuideUseLunaUtil = MiniLunaGuideUseLunaUtil.LIZ;
        GuideUseLunaScene guideUseLunaSceneLIZ = C2199171AvQ.LIZ(scene);
        PageContext pageContext3 = this.b;
        if (pageContext3 != null && (mobParam = pageContext3.c) != null && (miniLunaEnterData = mobParam.getMiniLunaEnterData()) != null && (str = miniLunaEnterData.d) != null) {
            str2 = str;
        }
        PageContext pageContext4 = this.b;
        if (pageContext4 != null && (diversionEntranceParam2 = pageContext4.e) != null) {
            strLIZJ = diversionEntranceParam2.LIZJ(playableId);
        } else {
            strLIZJ = null;
        }
        C2196381Aqv c2196381Aqv = new C2196381Aqv(id, str2, null, null, null, playableId, "bottom_guide_bar", null, strLIZJ, null, 668);
        PageContext pageContext5 = this.b;
        if (pageContext5 != null && (diversionEntranceParam = pageContext5.e) != null) {
            map = diversionEntranceParam.l;
        }
        MiniLunaGuideUseLunaUtil.LIZ(miniLunaGuideUseLunaUtil, playableId, list, guideUseLunaSceneLIZ, c2196381Aqv, map, z, null, null, null, null, 7984);
    }

    @Override // com.ss.android.ugc.aweme.dsp.playpage.base.MDPlayerBaseViewModel, com.ss.android.ugc.aweme.player.queue.IMusicQueueListener
    public void onCurrentDataSourceChanged(C2194581Ao1 c2194581Ao1, C18RH c18rh) {
        String str;
        DiversionEntranceParam diversionEntranceParam;
        TrackPlayable trackPlayable;
        Track track;
        IPlayable lunaOriginData;
        TrackPlayable trackPlayable2;
        Track track2;
        MDLunaDataSource mDLunaDataSource;
        String id;
        String id2;
        MDLunaDataSource mDLunaDataSource2;
        super.onCurrentDataSourceChanged(c2194581Ao1, c18rh);
        IPlayable lunaOriginData2 = null;
        DiversionEntranceParam diversionEntranceParam2 = null;
        if (this.r) {
            C1363680lTv value = this.w.getValue();
            if (value != null && (mDLunaDataSource2 = value.LIZ) != null) {
                id = mDLunaDataSource2.getId();
            } else {
                id = null;
            }
            if (c2194581Ao1 != null) {
                id2 = c2194581Ao1.getId();
            } else {
                id2 = null;
            }
            if (!Intrinsics.areEqual(id, id2)) {
                this.w.postValue(new C1363680lTv(null));
            }
        }
        if (c18rh != null) {
            str = c18rh.LIZ;
        } else {
            str = null;
        }
        boolean z = false;
        boolean z2 = true;
        if (Intrinsics.areEqual(str, "FROM_CHANGE_PLAYLIST_AUTO_SET_DATA_SOURCE")) {
            if ((c2194581Ao1 instanceof MDLunaDataSource) && (mDLunaDataSource = (MDLunaDataSource) c2194581Ao1) != null) {
                lunaOriginData = mDLunaDataSource.getLunaOriginData();
            } else {
                lunaOriginData = null;
            }
            if (!(lunaOriginData instanceof TrackPlayable) || (trackPlayable2 = (TrackPlayable) lunaOriginData) == null || (track2 = trackPlayable2.getTrack()) == null || !track2.getOnlyVipPlayable()) {
                z2 = false;
            }
            Function1<? super C12Y1, Unit> function1 = this.z;
            if (function1 != null) {
                PageContext pageContext = this.b;
                if (pageContext != null) {
                    diversionEntranceParam2 = pageContext.e;
                }
                function1.invoke(DiversionEntranceUtils.LIZ(diversionEntranceParam2, DiversionBottomBarAction.FirstMusicArrived, false, z2));
                return;
            }
            return;
        }
        Function1<? super C12Y1, Unit> function12 = this.z;
        if (function12 == null) {
            return;
        }
        PageContext pageContext2 = this.b;
        if (pageContext2 != null) {
            diversionEntranceParam = pageContext2.e;
        } else {
            diversionEntranceParam = null;
        }
        DiversionBottomBarAction diversionBottomBarAction = DiversionBottomBarAction.MusicChange;
        MDLunaDataSource mDLunaDataSource3 = this.y;
        if (mDLunaDataSource3 != null) {
            lunaOriginData2 = mDLunaDataSource3.getLunaOriginData();
        }
        if ((lunaOriginData2 instanceof TrackPlayable) && (trackPlayable = (TrackPlayable) lunaOriginData2) != null && (track = trackPlayable.getTrack()) != null && track.getOnlyVipPlayable()) {
            z = true;
        }
        function12.invoke(DiversionEntranceUtils.LIZ(diversionEntranceParam, diversionBottomBarAction, true, z));
    }
}
