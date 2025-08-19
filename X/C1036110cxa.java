package X;

import Y.ACListenerS1S0402000_24;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.core.view.ViewGroupKt;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.popover.DuxPopover;
import com.bytedance.dux.toast.DuxToastV2;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.base.utils.ViewUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.profile.cardentry.IProfileCardEntryView;
import com.ss.android.ugc.aweme.profile.cardentry.Scene;
import com.ss.android.ugc.aweme.profile.model.CardEntriesInfoV3;
import com.ss.android.ugc.aweme.profile.model.CardEntry;
import com.ss.android.ugc.aweme.profile.model.ExpandCardInfo;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.presenter.UserPresenter;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.Sequence;
import t.TimonTransmit;

/* renamed from: X.0cxa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1036110cxa extends C1036120cxb implements C108Q {
    public final UserPresenter b = new UserPresenter();
    public List<Integer> c;

    @Override // X.C108Q
    public final /* synthetic */ void onAllUpdateFinish(boolean z) {
    }

    @Override // X.C108Q
    public final void onHitIllegalMsg(String str, boolean z) {
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v1, types: [com.ss.android.ugc.aweme.profile.cardentry.IProfileCardEntryView] */
    /* JADX WARN: Type inference failed for: r3v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v1, types: [java.lang.Iterable, java.util.List] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v4, types: [java.util.ArrayList] */
    @Override // X.C1036120cxb
    public final void LIZJ() {
        boolean z;
        ?? EmptyList;
        Map<Scene, ? extends List<? extends CardEntry>> map;
        List<? extends CardEntry> list;
        IProfileCardEntryView second;
        Pair<? extends InterfaceC19408910po, ? extends IProfileCardEntryView> pair;
        Set<Scene> setKeySet;
        C19409410pt c19409410ptLIZ = LIZ();
        Scene scene = Scene.FIXED_LAYOUT;
        c19409410ptLIZ.getClass();
        Intrinsics.checkNotNullParameter(scene, "scene");
        Map<Scene, ? extends InterfaceC19410810q7> map2 = c19409410ptLIZ.LJI;
        if (map2 != null && (setKeySet = map2.keySet()) != null && setKeySet.contains(scene)) {
            z = true;
        } else {
            z = false;
        }
        if (z && (map = c19409410ptLIZ.LJ) != null && (list = map.get(scene)) != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                CardEntry cardEntry = (CardEntry) obj;
                Map<Integer, ? extends Pair<? extends InterfaceC19408910po, ? extends IProfileCardEntryView>> map3 = c19409410ptLIZ.LJIIIIZZ;
                if (map3 != null && map3.get(Integer.valueOf(cardEntry.type)) != null) {
                    arrayList.add(obj);
                }
            }
            EmptyList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                CardEntry cardEntry2 = (CardEntry) it.next();
                Map<Integer, ? extends Pair<? extends InterfaceC19408910po, ? extends IProfileCardEntryView>> map4 = c19409410ptLIZ.LJIIIIZZ;
                if (map4 != null && (pair = map4.get(Integer.valueOf(cardEntry2.type))) != null) {
                    second = pair.getSecond();
                } else {
                    second = null;
                }
                EmptyList.add(new Pair(cardEntry2, second));
            }
        } else {
            EmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        for (Pair pair2 : EmptyList) {
            final CardEntry cardEntry3 = (CardEntry) pair2.getFirst();
            final ?? r10 = (IProfileCardEntryView) pair2.getSecond();
            final Scene scene2 = Scene.FIXED_LAYOUT;
            final int size = EmptyList.size();
            if ((r10 instanceof AbstractC19412610qP) && r10 != 0) {
                if (cardEntry3.type == 120) {
                    View view = (View) r10;
                    view.setHapticFeedbackEnabled(false);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(view, new View.OnLongClickListener() { // from class: X.050q
                        @Override // android.view.View.OnLongClickListener
                        public final boolean onLongClick(View view2) {
                            if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                                return LIZ(this, view2);
                            }
                            OperateMonitor.onLongClick(view2, ViewOnLongClickListenerC13257050q.class.getName());
                            return LIZ(this, view2);
                        }

                        public static boolean LIZ(ViewOnLongClickListenerC13257050q viewOnLongClickListenerC13257050q, View view2) {
                            String simpleName;
                            try {
                                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                    String strLIZ = v2.LIZ();
                                    StringBuilder sb = new StringBuilder();
                                    sb.append(System.currentTimeMillis());
                                    sb.append(",3,");
                                    sb.append(viewOnLongClickListenerC13257050q.toString());
                                    sb.append(',');
                                    if (view2 == null) {
                                        simpleName = null;
                                    } else {
                                        simpleName = view2.getClass().getSimpleName();
                                    }
                                    sb.append(simpleName);
                                    sb.append(',');
                                    sb.append(strLIZ);
                                    C0XNL.LIZJ.LIZ(sb.toString());
                                }
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.car1.com3.CardEntryLongPressEditAbility$bindLongPressListener$1", "com_ss_android_ugc_aweme_profile_cardentry_component_CardEntryLongPressEditAbility$bindLongPressListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onLongClick", "java/lang/Exception", ProfileManager.VERSION);
                            }
                            viewOnLongClickListenerC13257050q.getClass();
                            if (Boolean.TRUE != null) {
                                return true;
                            }
                            throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                        }
                    });
                } else {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener((View) r10, new View.OnLongClickListener() { // from class: X.0cxP
                        @Override // android.view.View.OnLongClickListener
                        public final boolean onLongClick(View view2) {
                            if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                                return LIZ(this, view2);
                            }
                            OperateMonitor.onLongClick(view2, ViewOnLongClickListenerC1036000cxP.class.getName());
                            return LIZ(this, view2);
                        }

                        public static boolean LIZ(ViewOnLongClickListenerC1036000cxP viewOnLongClickListenerC1036000cxP, View view2) {
                            String simpleName;
                            try {
                                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                    String strLIZ = v2.LIZ();
                                    StringBuilder sb = new StringBuilder();
                                    sb.append(System.currentTimeMillis());
                                    sb.append(",3,");
                                    sb.append(viewOnLongClickListenerC1036000cxP.toString());
                                    sb.append(',');
                                    if (view2 == null) {
                                        simpleName = null;
                                    } else {
                                        simpleName = view2.getClass().getSimpleName();
                                    }
                                    sb.append(simpleName);
                                    sb.append(',');
                                    sb.append(strLIZ);
                                    C0XNL.LIZJ.LIZ(sb.toString());
                                }
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.car1.com3.CardEntryLongPressEditAbility$bindLongPressListener$2", "com_ss_android_ugc_aweme_profile_cardentry_component_CardEntryLongPressEditAbility$bindLongPressListener$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onLongClick", "java/lang/Exception", ProfileManager.VERSION);
                            }
                            FragmentActivity fragmentActivity = viewOnLongClickListenerC1036000cxP.a.LIZ().LIZIZ;
                            if (fragmentActivity != null) {
                                IProfileCardEntryView iProfileCardEntryView = r10;
                                C1036110cxa c1036110cxa = viewOnLongClickListenerC1036000cxP.a;
                                Scene scene3 = scene2;
                                CardEntry cardEntry4 = cardEntry3;
                                int i = size;
                                SmartImageView iconView = ((AbstractC19412610qP) iProfileCardEntryView).getIconView();
                                if (iconView != null) {
                                    int iLIZIZ = c1036110cxa.LIZ().LIZIZ(scene3, cardEntry4.type);
                                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                                    eventMapBuilderNewBuilder.appendParam("service_name", cardEntry4.title);
                                    StringBuilder sb2 = new StringBuilder();
                                    sb2.append(i);
                                    sb2.append('-');
                                    sb2.append(iLIZIZ + 1);
                                    eventMapBuilderNewBuilder.appendParam("service_index", sb2.toString());
                                    TrackerAttributionWrapper.mobClickHelperOnEventV3("homepage_long_press_expand_area", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.profile.cardentry.component.CardEntryLongPressEditAbility", "com.ss.android.ugc.aweme.profile.cardentry.component.CardEntryLongPressEditAbility", "mobLongPress", "(Lcom/ss/android/ugc/aweme/profile/model/CardEntry;II)V", "0");
                                    int iPx2dp = UnitUtils.px2dp(ScreenUtils.getScreenWidth(iconView.getContext()));
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(iconView, new int[2]);
                                    if ((UnitUtils.px2dp(iconView.getWidth()) + UnitUtils.px2dp(r6[0])) - 16 >= 20 && (iPx2dp - 16) - UnitUtils.px2dp(r6[0]) >= 20) {
                                        iconView.setHapticFeedbackEnabled(true);
                                        final View viewInflate = View.inflate(iconView.getContext(), R.layout.__res_0x7f0d2b98, null);
                                        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
                                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.ypa);
                                        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
                                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.vzk);
                                        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
                                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.divide_line);
                                        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
                                        if (i <= 2) {
                                            ViewUtils.LJ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
                                            ViewUtils.LJ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3);
                                        }
                                        DuxPopover.Builder builder = new DuxPopover.Builder(fragmentActivity);
                                        builder.setBgColor(-13026492);
                                        builder.setUseDefaultView(false);
                                        builder.setView(viewInflate);
                                        builder.setNeedArrow(true);
                                        builder.setAutoDismissDelayMillis(0L);
                                        InterfaceC1036180cxh interfaceC1036180cxh = new InterfaceC1036180cxh() { // from class: X.08rb
                                            @Override // X.InterfaceC1036180cxh
                                            public final void bubbleShow() {
                                                final View view3 = viewInflate;
                                                TimonTransmit.android_view_View_postDelayed(view3, new Runnable() { // from class: X.08ra
                                                    public CallbackRunnable _d_p;

                                                    @Override // java.lang.Runnable
                                                    public final void run() {
                                                        ViewGroup viewGroup;
                                                        Sequence<View> children;
                                                        View view4 = view3;
                                                        if ((view4 instanceof ViewGroup) && (viewGroup = (ViewGroup) view4) != null && (children = ViewGroupKt.getChildren(viewGroup)) != null && (r2 = children.iterator()) != null) {
                                                            for (View view5 : children) {
                                                                if (view5.getVisibility() == 0) {
                                                                    view5.sendAccessibilityEvent(128);
                                                                }
                                                            }
                                                        }
                                                    }
                                                }, 500L);
                                            }
                                        };
                                        builder.getClass();
                                        builder.LJIJJLI = interfaceC1036180cxh;
                                        DuxPopover duxPopoverBuild = builder.build();
                                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS1S0402000_24(c1036110cxa, cardEntry4, i, iLIZIZ, iconView, duxPopoverBuild, 0));
                                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, new ACListenerS1S0402000_24(c1036110cxa, cardEntry4, i, iLIZIZ, fragmentActivity, duxPopoverBuild, 1));
                                        C1222390ho2.LIZJ(duxPopoverBuild, iconView, UnitUtils.px2dp(duxPopoverBuild.getBubbledWidth()));
                                    } else {
                                        iconView.setHapticFeedbackEnabled(false);
                                    }
                                }
                            }
                            if (Boolean.TRUE != null) {
                                return true;
                            }
                            throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                        }
                    });
                }
            }
        }
    }

    @Override // X.C1036120cxb
    public final void LIZIZ(C19409410pt context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.LIZIZ(context);
        this.b.bindView(this);
    }

    @Override // X.C108Q
    public final void onUserUpdateFailed(Exception exc, int i) {
        FragmentActivity fragmentActivity = LIZ().LIZIZ;
        if (fragmentActivity == null) {
            return;
        }
        if (exc instanceof ApiServerException) {
            ApiServerException apiServerException = (ApiServerException) exc;
            if (apiServerException.getErrorCode() == 3299) {
                DuxToastV2.makeShowSystemToast$default(DuxToastV2.INSTANCE, fragmentActivity, fragmentActivity.getString(R.string.__res_0x7f116d71), null, null, 0, false, null, false, 252, null);
                return;
            }
            String errorMsg = apiServerException.getErrorMsg();
            if (errorMsg != null && errorMsg.length() != 0) {
                DuxToastV2.makeShowSystemToast$default(DuxToastV2.INSTANCE, fragmentActivity, apiServerException.getErrorMsg(), null, null, 0, false, null, false, 252, null);
                return;
            } else {
                DuxToastV2.makeShowSystemToast$default(DuxToastV2.INSTANCE, fragmentActivity, fragmentActivity.getString(R.string.__res_0x7f116fc7), null, null, 0, false, null, false, 252, null);
                return;
            }
        }
        DuxToastV2.makeShowSystemToast$default(DuxToastV2.INSTANCE, fragmentActivity, fragmentActivity.getString(R.string.__res_0x7f116fc7), null, null, 0, false, null, false, 252, null);
    }

    @Override // X.C108Q
    public final void onUserInfoReviewResult(int i, User user, String str, boolean z, int i2) {
        ExpandCardInfo expandCardInfo;
        CardEntriesInfoV3 functionInfo;
        Drawable drawable;
        FragmentActivity fragmentActivity = LIZ().LIZIZ;
        if (fragmentActivity != null && (drawable = ContextCompat.getDrawable(fragmentActivity, R.drawable.__res_0x7f082b8f)) != null) {
            DrawableCompat.wrap(drawable);
            drawable.mutate();
            DrawableCompat.setTint(drawable, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(fragmentActivity, R.color.__res_0x7f060096));
            DuxToastV2.makeShowSystemToast$default(DuxToastV2.INSTANCE, fragmentActivity, fragmentActivity.getString(R.string.__res_0x7f11776e), drawable, null, 0, false, null, false, 248, null);
        }
        User curUser = AccountProxyService.userService().getCurUser();
        if (curUser != null && (expandCardInfo = curUser.cardEntriesInfoV3) != null && (functionInfo = expandCardInfo.getFunctionInfo()) != null) {
            functionInfo.setDisplayCardIdList(this.c);
        }
        AccountProxyService.userService().updateCurUser(curUser, "card_entry_long_press_edit");
    }
}
