package com.bytedance.android.live.broadcast.preview.ui.replay;

import X.AbstractC1128204Mr;
import X.C078W;
import X.C0XNL;
import X.C1756906nc;
import X.C1888507Lc;
import X.C944130aZE;
import X.InterfaceC1162304Zu;
import X.InterfaceC1485280oe3;
import X.InterfaceC1894107Ng;
import Y.AConsumerS117S0100000_30;
import android.content.Context;
import android.view.View;
import com.bytedance.android.live.base.model.ModelUtilsKt;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.base.model.user.IUser;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.broadcast.preview.viewmodel.ReplayVisibilityContext;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.IToolbarManager$IToolbarBehavior$CC;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.bytedance.android.livesdk.reddot.RedDot;
import com.bytedance.android.livesdkapi.depend.model.live.episode.Episode;
import com.bytedance.android.livesdkapi.depend.model.live.episode.EpisodeExtraBasicInfo;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import defpackage.v2;
import io.reactivex.android.schedulers.AndroidSchedulers;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS39S0200100_30;
import kotlin.jvm.internal.ALambdaS56S0100100_30;
import kotlin.jvm.internal.ALambdaS861S0100000_30;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class ReplayToolbarVisibilitySettingBehavior implements C078W {
    public final Context a;
    public final Episode b;
    public final String c;
    public DataCenter d;
    public final Lazy e;

    @Override // X.C078W
    public final /* synthetic */ void Fq(C1888507Lc c1888507Lc) {
        IToolbarManager$IToolbarBehavior$CC.$default$onShow(c1888507Lc, this);
    }

    @Override // X.C078W
    public final /* synthetic */ void KC(C1888507Lc c1888507Lc) {
        IToolbarManager$IToolbarBehavior$CC.$default$onBehaviorUpdate(c1888507Lc, this);
    }

    @Override // X.C078W
    public final /* synthetic */ void j0(View view, DataCenter dataCenter) {
        IToolbarManager$IToolbarBehavior$CC.$default$onUnload(this, view, dataCenter);
    }

    @Override // X.C078W
    public final /* synthetic */ void onDialogClose() {
        IToolbarManager$IToolbarBehavior$CC.$default$onDialogClose(this);
    }

    @Override // X.C078W
    public final /* synthetic */ void onHide(boolean z) {
        IToolbarManager$IToolbarBehavior$CC.$default$onHide(this, z);
    }

    @Override // X.C078W
    public final /* synthetic */ RedDot q() {
        return IToolbarManager$IToolbarBehavior$CC.$default$configRedDot(this);
    }

    @Override // X.C078W
    public final /* synthetic */ void qd(AbstractC1128204Mr abstractC1128204Mr) {
        IToolbarManager$IToolbarBehavior$CC.$default$onCommand(this, abstractC1128204Mr);
    }

    @Override // X.C078W
    public final /* synthetic */ void ry(ToolbarButton toolbarButton) {
        IToolbarManager$IToolbarBehavior$CC.$default$setCurToolbarButton(this, toolbarButton);
    }

    @Override // X.C078W
    public final /* synthetic */ void setAlpha(float f) {
        IToolbarManager$IToolbarBehavior$CC.$default$setAlpha(this, f);
    }

    @Override // X.C078W
    public final /* synthetic */ boolean showRedDot() {
        return IToolbarManager$IToolbarBehavior$CC.$default$showRedDot(this);
    }

    public final ReplayVisibilityContext LIZIZ() {
        return (ReplayVisibilityContext) this.e.getValue();
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ(this, view);
        } else {
            OperateMonitor.onClick(view, ReplayToolbarVisibilitySettingBehavior.class.getName());
            LIZ(this, view);
        }
    }

    public ReplayToolbarVisibilitySettingBehavior(Context context, Episode episode) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(episode, "episode");
        this.a = context;
        this.b = episode;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ReplayToolbarVisibilitySettingBehavior[");
        sb.append(hashCode());
        sb.append(']');
        this.c = StringBuilderCache.release(sb);
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS861S0100000_30(this, 193));
    }

    public static void LIZ(ReplayToolbarVisibilitySettingBehavior replayToolbarVisibilitySettingBehavior, View view) {
        String strLIZIZ;
        String str;
        Integer numValueOf;
        Integer numValueOf2;
        IUser currentUser;
        InterfaceC1485280oe3 interfaceC1485280oe3User;
        List<User> list;
        List<User> list2;
        List<User> list3;
        List<User> list4;
        replayToolbarVisibilitySettingBehavior.getClass();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        ReplayVisibilityContext replayVisibilityContextLIZIZ = replayToolbarVisibilitySettingBehavior.LIZIZ();
        String simpleName = null;
        String strLIZIZ2 = "";
        if (replayVisibilityContextLIZIZ == null || (list4 = replayVisibilityContextLIZIZ.f5633Y) == null) {
            strLIZIZ = "";
        } else {
            ArrayList arrayList = new ArrayList();
            Iterator it = ((ArrayList) list4).iterator();
            while (it.hasNext()) {
                Object next = it.next();
                if (next instanceof User) {
                    arrayList.add(next);
                }
            }
            ArrayList arrayList2 = new ArrayList();
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                Object objLIZ = ModelUtilsKt.LIZ(User.class, it2.next());
                if (objLIZ != null) {
                    arrayList2.add(objLIZ);
                }
            }
            strLIZIZ = C944130aZE.LIZIZ(null, arrayList2);
        }
        linkedHashMap.put("available_user_list", strLIZIZ);
        Episode episode = replayToolbarVisibilitySettingBehavior.b;
        if (episode == null || (str = episode.idStr) == null) {
            str = "";
        }
        linkedHashMap.put("episode_id", str);
        ReplayVisibilityContext replayVisibilityContextLIZIZ2 = replayToolbarVisibilitySettingBehavior.LIZIZ();
        if (replayVisibilityContextLIZIZ2 != null && (list3 = replayVisibilityContextLIZIZ2.Z) != null) {
            ArrayList arrayList3 = new ArrayList();
            Iterator it3 = ((ArrayList) list3).iterator();
            while (it3.hasNext()) {
                Object next2 = it3.next();
                if (next2 instanceof User) {
                    arrayList3.add(next2);
                }
            }
            ArrayList arrayList4 = new ArrayList();
            Iterator it4 = arrayList3.iterator();
            while (it4.hasNext()) {
                Object objLIZ2 = ModelUtilsKt.LIZ(User.class, it4.next());
                if (objLIZ2 != null) {
                    arrayList4.add(objLIZ2);
                }
            }
            strLIZIZ2 = C944130aZE.LIZIZ(null, arrayList4);
        }
        linkedHashMap.put("unavailable_user_list", strLIZIZ2);
        ReplayVisibilityContext replayVisibilityContextLIZIZ3 = replayToolbarVisibilitySettingBehavior.LIZIZ();
        if (replayVisibilityContextLIZIZ3 != null && (list2 = replayVisibilityContextLIZIZ3.f5633Y) != null) {
            numValueOf = Integer.valueOf(((ArrayList) list2).size());
        } else {
            numValueOf = null;
        }
        linkedHashMap.put("available_list_length", String.valueOf(numValueOf));
        ReplayVisibilityContext replayVisibilityContextLIZIZ4 = replayToolbarVisibilitySettingBehavior.LIZIZ();
        if (replayVisibilityContextLIZIZ4 != null && (list = replayVisibilityContextLIZIZ4.Z) != null) {
            numValueOf2 = Integer.valueOf(((ArrayList) list).size());
        } else {
            numValueOf2 = null;
        }
        linkedHashMap.put("unavailable_list_length", String.valueOf(numValueOf2));
        InterfaceC1894107Ng interfaceC1894107NgLJFF = C1756906nc.LJFF();
        if (interfaceC1894107NgLJFF != null) {
            interfaceC1894107NgLJFF.LIZIZ(replayToolbarVisibilitySettingBehavior.d, "livesdk_live_visible_replay_setting_click", linkedHashMap, new Object[0]);
        }
        InterfaceC1894107Ng interfaceC1894107NgLJFF2 = C1756906nc.LJFF();
        if (interfaceC1894107NgLJFF2 != null) {
            interfaceC1894107NgLJFF2.sendLog(replayToolbarVisibilitySettingBehavior.d, "livesdk_replay_video_more_setting_click", null, new Object[0]);
        }
        ALambdaS914S0100000_30 aLambdaS914S0100000_30 = new ALambdaS914S0100000_30(replayToolbarVisibilitySettingBehavior, 224);
        long jCurrentTimeMillis = System.currentTimeMillis();
        IUserService iUserService = (IUserService) ServiceManager.getService(IUserService.class);
        if (iUserService != null && (interfaceC1485280oe3User = iUserService.user()) != null) {
            currentUser = interfaceC1485280oe3User.getCurrentUser();
        } else {
            currentUser = null;
        }
        if (currentUser instanceof User) {
            ((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().queryUserWithIdExt(((User) currentUser).getIdStr()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS39S0200100_30((Function1) aLambdaS914S0100000_30, (Function1<? super Boolean, Unit>) replayToolbarVisibilitySettingBehavior, (ReplayToolbarVisibilitySettingBehavior) jCurrentTimeMillis, 4L), 126), new AConsumerS117S0100000_30((Function1) new ALambdaS56S0100100_30(replayToolbarVisibilitySettingBehavior, jCurrentTimeMillis, 6), 126));
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(replayToolbarVisibilitySettingBehavior.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.bro.pre2.ui.rep2.ReplayToolbarVisibilitySettingBehavior", "com_bytedance_android_live_broadcast_preview_ui_replay_ReplayToolbarVisibilitySettingBehavior_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r5v1, types: [java.util.Collection] */
    /* JADX WARN: Type inference failed for: r5v2, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r5v3, types: [java.util.Collection] */
    /* JADX WARN: Type inference failed for: r5v4, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r5v5, types: [java.util.ArrayList] */
    @Override // X.C078W
    public final void LLLLLLIL(View view, DataCenter dataCenter) {
        ?? EmptyList;
        ?? EmptyList2;
        int iIntValue;
        EpisodeExtraBasicInfo episodeExtraBasicInfo;
        Integer visibility;
        EpisodeExtraBasicInfo episodeExtraBasicInfo2;
        List<IBaseUser> visibilityUnavailableUserList;
        EpisodeExtraBasicInfo episodeExtraBasicInfo3;
        List<IBaseUser> visibilityAvailableUserList;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        IToolbarManager$IToolbarBehavior$CC.$default$onLoad(this, view, dataCenter);
        this.d = dataCenter;
        InterfaceC1894107Ng interfaceC1894107NgLJFF = C1756906nc.LJFF();
        Long lValueOf = null;
        if (interfaceC1894107NgLJFF != null) {
            interfaceC1894107NgLJFF.sendLog(dataCenter, "livesdk_replay_video_more_setting_show", null, new Object[0]);
        }
        ReplayVisibilityContext replayVisibilityContextLIZIZ = LIZIZ();
        Episode episode = this.b;
        replayVisibilityContextLIZIZ.getClass();
        Intrinsics.checkNotNullParameter(episode, "episode");
        if (replayVisibilityContextLIZIZ.f5632X == null) {
            replayVisibilityContextLIZIZ.getEpisode().setValue(episode);
            Episode value = replayVisibilityContextLIZIZ.getEpisode().getValue();
            if (value != null) {
                lValueOf = Long.valueOf(value.getId());
            }
            replayVisibilityContextLIZIZ.f5632X = lValueOf;
            ((ArrayList) replayVisibilityContextLIZIZ.f5633Y).clear();
            List<User> list = replayVisibilityContextLIZIZ.f5633Y;
            Episode value2 = replayVisibilityContextLIZIZ.getEpisode().getValue();
            if (value2 != null && (episodeExtraBasicInfo3 = value2.episodeExtraBasicInfo) != null && (visibilityAvailableUserList = episodeExtraBasicInfo3.getVisibilityAvailableUserList()) != null) {
                ArrayList arrayList = new ArrayList();
                for (Object obj : visibilityAvailableUserList) {
                    if (obj instanceof User) {
                        arrayList.add(obj);
                    }
                }
                EmptyList = new ArrayList();
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    Object objLIZ = ModelUtilsKt.LIZ(User.class, it.next());
                    if (objLIZ != null) {
                        EmptyList.add(objLIZ);
                    }
                }
            } else {
                EmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
            ((ArrayList) list).addAll(EmptyList);
            ((ArrayList) replayVisibilityContextLIZIZ.Z).clear();
            List<User> list2 = replayVisibilityContextLIZIZ.Z;
            Episode value3 = replayVisibilityContextLIZIZ.getEpisode().getValue();
            if (value3 != null && (episodeExtraBasicInfo2 = value3.episodeExtraBasicInfo) != null && (visibilityUnavailableUserList = episodeExtraBasicInfo2.getVisibilityUnavailableUserList()) != null) {
                ArrayList arrayList2 = new ArrayList();
                for (Object obj2 : visibilityUnavailableUserList) {
                    if (obj2 instanceof User) {
                        arrayList2.add(obj2);
                    }
                }
                EmptyList2 = new ArrayList();
                Iterator it2 = arrayList2.iterator();
                while (it2.hasNext()) {
                    Object objLIZ2 = ModelUtilsKt.LIZ(User.class, it2.next());
                    if (objLIZ2 != null) {
                        EmptyList2.add(objLIZ2);
                    }
                }
            } else {
                EmptyList2 = CollectionsKt__CollectionsKt.emptyList();
            }
            ((ArrayList) list2).addAll(EmptyList2);
            Episode value4 = replayVisibilityContextLIZIZ.getEpisode().getValue();
            if (value4 != null && (episodeExtraBasicInfo = value4.episodeExtraBasicInfo) != null && (visibility = episodeExtraBasicInfo.getVisibility()) != null) {
                iIntValue = visibility.intValue();
            } else {
                iIntValue = 0;
            }
            replayVisibilityContextLIZIZ.H0 = iIntValue;
            ((InterfaceC1162304Zu) replayVisibilityContextLIZIZ.V.LIZ(replayVisibilityContextLIZIZ, ReplayVisibilityContext.L0[0])).setValue(Integer.valueOf(replayVisibilityContextLIZIZ.H0));
            replayVisibilityContextLIZIZ.Wl1();
        }
    }
}
