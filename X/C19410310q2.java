package X;

import Y.AComparatorS817S0100000_38;
import Y.ATListenerS456S0200000_38;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.ImageView;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.profile.cardentry.CardEntryManager;
import com.ss.android.ugc.aweme.profile.cardentry.IProfileCardEntryView;
import com.ss.android.ugc.aweme.profile.cardentry.ProfileCardEntryServiceManger;
import com.ss.android.ugc.aweme.profile.model.CardEntry;
import com.ss.android.ugc.aweme.profile.model.CardEntryEditWrapModel;
import com.ss.android.ugc.aweme.profile.model.EditPageInfoStruct;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10q2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19410310q2 extends AbstractC19411910qI implements C0BR5 {
    public final CardEntryManager a;
    public final InterfaceC19414310qg b;
    public final InterfaceC19414510qi c;
    public C811850VmG d;
    public final ViewGroup e;
    public CardEntryEditWrapModel f;

    @Override // X.C0BR5
    public final void LLILII() {
        ViewCompat.setTranslationZ(this.itemView, 0.0f);
        this.itemView.setBackgroundColor(0);
    }

    @Override // X.C0BR5
    public final void LJJIZ() {
        ViewCompat.setTranslationZ(this.itemView, 10.0f);
        View view = this.itemView;
        view.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(view.getContext(), R.color.BGPrimary));
    }

    @Override // X.AbstractC19411910qI
    public final void h2(final CardEntryEditWrapModel cardEntryEditWrapModel) {
        AbstractC19412610qP c19274810Md;
        Object obj;
        View view;
        char c;
        boolean z;
        int i;
        ViewGroup viewGroup;
        this.f = cardEntryEditWrapModel;
        if (cardEntryEditWrapModel != null) {
            CardEntryManager cardEntryManager = this.a;
            CardEntry cardEntryLIZ = cardEntryEditWrapModel.LIZ();
            Intrinsics.checkNotNullExpressionValue(cardEntryLIZ, "getCardEntry(...)");
            C19408410pj c19408410pj = new C19408410pj(cardEntryEditWrapModel.LIZ(), cardEntryEditWrapModel.LIZJ(), cardEntryEditWrapModel.LIZLLL(), AccountProxyService.userService().getCurUser(), new HashMap(), null);
            Context context = this.itemView.getContext();
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            FragmentActivity activity = (FragmentActivity) context;
            cardEntryManager.getClass();
            Intrinsics.checkNotNullParameter(activity, "activity");
            if (cardEntryManager.c.get(cardEntryLIZ.type) != null) {
                Object obj2 = cardEntryManager.c.get(cardEntryLIZ.type);
                Intrinsics.checkNotNullExpressionValue(obj2, "get(...)");
                obj = (IProfileCardEntryView) obj2;
            } else {
                int size = ((ArrayList) cardEntryManager.d).size();
                int i2 = size + 1;
                ((ArrayList) cardEntryManager.d).add(cardEntryLIZ);
                IProfileCardEntryView.CardAppearance.CardShowingPage cardShowingPage = cardEntryManager.a.LIZ;
                if (cardShowingPage != null && C19410210q1.LIZ[cardShowingPage.ordinal()] == 1) {
                    c19274810Md = new C811850VmG(activity, cardEntryManager.a, cardEntryLIZ.type);
                } else {
                    c19274810Md = new C19274810Md(cardEntryLIZ.type, activity, cardEntryManager.a, cardEntryLIZ.cardId);
                }
                InterfaceC19408910po interfaceC19408910poLJ = ProfileCardEntryServiceManger.LJFF().LJ(cardEntryLIZ.type, new C19408410pj(cardEntryLIZ, size, i2, c19408410pj.LIZJ, c19408410pj.LJ, c19408410pj.LJFF), c19274810Md, activity);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c19274810Md, new View.OnClickListener() { // from class: X.04hl
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        ViewEventTracker.onViewClick(view2);
                        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                            LIZ(this, view2);
                        } else {
                            OperateMonitor.onClick(view2, ViewOnClickListenerC1211004hl.class.getName());
                            LIZ(this, view2);
                        }
                    }

                    public static void LIZ(ViewOnClickListenerC1211004hl viewOnClickListenerC1211004hl, View view2) {
                        String simpleName;
                        viewOnClickListenerC1211004hl.getClass();
                        try {
                            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                String strLIZ = v2.LIZ();
                                StringBuilder sb = new StringBuilder();
                                sb.append(System.currentTimeMillis());
                                sb.append(",2,");
                                sb.append(viewOnClickListenerC1211004hl.toString());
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
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.car1.CardEntryManager$getSingleCardEntryView$1", "com_ss_android_ugc_aweme_profile_cardentry_CardEntryManager$getSingleCardEntryView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                        }
                    }
                });
                cardEntryManager.c.put(cardEntryLIZ.type, c19274810Md);
                cardEntryManager.o.put(c19274810Md, interfaceC19408910poLJ);
                obj = c19274810Md;
            }
            C811850VmG c811850VmG = null;
            if ((obj instanceof AbstractC19412610qP) && (view = (AbstractC19412610qP) obj) != null) {
                if (!Intrinsics.areEqual(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this.e, 0), view)) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this.e);
                    ViewParent parent = view.getParent();
                    if ((parent instanceof ViewGroup) && (viewGroup = (ViewGroup) parent) != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, view);
                    }
                    this.e.addView(view, new ViewGroup.LayoutParams(-1, -2));
                    if (view instanceof C811850VmG) {
                        c811850VmG = (C811850VmG) view;
                    }
                    this.d = c811850VmG;
                }
                int iLJ = cardEntryEditWrapModel.LJ();
                if (iLJ != 1) {
                    if (iLJ != 2) {
                        c = 0;
                    } else {
                        c = 1;
                    }
                } else {
                    c = 2;
                }
                EditPageInfoStruct editPageInfoStruct = cardEntryEditWrapModel.LIZ().editPageInfo;
                if (editPageInfoStruct != null && editPageInfoStruct.showOnEditPage == 2) {
                    c = 0;
                }
                final C811850VmG c811850VmG2 = this.d;
                if (c811850VmG2 != null) {
                    if (cardEntryEditWrapModel.LJ() != 2 && (!this.a.j)) {
                        z = true;
                    } else {
                        z = false;
                    }
                    ImageView imageView = c811850VmG2.l;
                    if (z) {
                        i = 0;
                    } else {
                        i = 8;
                    }
                    imageView.setVisibility(i);
                    if (c != 0) {
                        if (c != 1) {
                            ImageView imageView2 = c811850VmG2.h;
                            imageView2.setVisibility(0);
                            imageView2.setImageResource(R.drawable.__res_0x7f085073);
                            imageView2.setContentDescription("删除");
                        } else {
                            ImageView imageView3 = c811850VmG2.h;
                            imageView3.setVisibility(0);
                            imageView3.setImageResource(R.drawable.__res_0x7f084fae);
                            imageView3.setContentDescription("添加");
                        }
                    } else {
                        c811850VmG2.h.setVisibility(4);
                    }
                    c811850VmG2.setIndicatorClickListener(new View.OnClickListener() { // from class: X.10qJ
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) {
                            ViewEventTracker.onViewClick(view2);
                            if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                                LIZ(this, view2);
                            } else {
                                OperateMonitor.onClick(view2, ViewOnClickListenerC19412010qJ.class.getName());
                                LIZ(this, view2);
                            }
                        }

                        public static void LIZ(ViewOnClickListenerC19412010qJ viewOnClickListenerC19412010qJ, View view2) {
                            String simpleName;
                            C19410310q2 c19410310q2 = viewOnClickListenerC19412010qJ.a;
                            CardEntryEditWrapModel cardEntryEditWrapModel2 = cardEntryEditWrapModel;
                            c19410310q2.getClass();
                            EditPageInfoStruct editPageInfoStruct2 = cardEntryEditWrapModel2.LIZ().editPageInfo;
                            if (editPageInfoStruct2 != null && editPageInfoStruct2.showOnEditPage == 2) {
                                DmtToast.makeNeutralToast(c811850VmG2.getContext(), R.string.__res_0x7f116f27).show();
                            } else {
                                C19410310q2 c19410310q22 = viewOnClickListenerC19412010qJ.a;
                                InterfaceC19414510qi interfaceC19414510qi = c19410310q22.c;
                                CardEntryEditWrapModel cardEntryEditWrapModel3 = cardEntryEditWrapModel;
                                int adapterPosition = c19410310q22.getAdapterPosition();
                                C19412110qK c19412110qK = ((C19413810qb) interfaceC19414510qi).LIZ;
                                c19412110qK.getClass();
                                int iLJ2 = cardEntryEditWrapModel3.LJ();
                                if (iLJ2 == 2) {
                                    if (adapterPosition >= ((ArrayList) c19412110qK.b).size()) {
                                        CrashlyticsWrapper.log("CardEntryEditListAdapter", "position is out of range!");
                                    } else if (adapterPosition <= c19412110qK.f) {
                                        CrashlyticsWrapper.log("CardEntryEditListAdapter", "item is not in nodisplayable area!");
                                    } else {
                                        ((CardEntryEditWrapModel) ((ArrayList) c19412110qK.b).get(adapterPosition)).LJI(1);
                                        if (c19412110qK.f == ((ArrayList) c19412110qK.b).size() - 2) {
                                            ((ArrayList) c19412110qK.b).add(c19412110qK.h);
                                        }
                                        ArrayList arrayList = (ArrayList) c19412110qK.b;
                                        arrayList.add(c19412110qK.f, arrayList.remove(adapterPosition));
                                        c19412110qK.f++;
                                        if (((CardEntryEditWrapModel) ((ArrayList) c19412110qK.b).get(c19412110qK.e + 1)).LJ() == 3) {
                                            ((ArrayList) c19412110qK.b).remove(c19412110qK.e + 1);
                                            c19412110qK.f--;
                                        }
                                        c19412110qK.l.LIZ();
                                        c19412110qK.notifyDataSetChanged();
                                    }
                                } else if (iLJ2 == 1) {
                                    if (adapterPosition <= c19412110qK.e) {
                                        CrashlyticsWrapper.log("CardEntryEditListAdapter", "position is out of range!");
                                    } else {
                                        int i3 = c19412110qK.f;
                                        if (adapterPosition >= i3) {
                                            CrashlyticsWrapper.log("CardEntryEditListAdapter", "item is not in displayable area!");
                                        } else {
                                            if (((CardEntryEditWrapModel) ((ArrayList) c19412110qK.b).get(i3 + 1)).LJ() == 3) {
                                                ((ArrayList) c19412110qK.b).remove(c19412110qK.f + 1);
                                            }
                                            ((CardEntryEditWrapModel) ((ArrayList) c19412110qK.b).get(adapterPosition)).LJI(2);
                                            int i4 = c19412110qK.f;
                                            if (i4 == c19412110qK.e + 2) {
                                                ((ArrayList) c19412110qK.b).add(c19412110qK.g);
                                                Collections.swap(c19412110qK.b, adapterPosition, ((ArrayList) r1).size() - 1);
                                            } else {
                                                c19412110qK.f = i4 - 1;
                                                ArrayList arrayList2 = (ArrayList) c19412110qK.b;
                                                arrayList2.add(arrayList2.remove(adapterPosition));
                                            }
                                            int i5 = c19412110qK.f + 1;
                                            int size2 = ((ArrayList) c19412110qK.b).size() - 1;
                                            int size3 = ((ArrayList) c19412110qK.b).size() - 1;
                                            List listSubList = ((ArrayList) c19412110qK.b).subList(i5, size2);
                                            int size4 = listSubList.size();
                                            List<Integer> list = c19412110qK.a;
                                            if (list != null && list.contains(Integer.valueOf(((CardEntryEditWrapModel) ((ArrayList) c19412110qK.b).get(size3)).LIZ().type))) {
                                                size4 = Collections.binarySearch(listSubList, ((ArrayList) c19412110qK.b).get(size3), new AComparatorS817S0100000_38(c19412110qK, 0));
                                            }
                                            if (size4 < 0) {
                                                size4 = -(size4 + 1);
                                            }
                                            ArrayList arrayList3 = (ArrayList) c19412110qK.b;
                                            arrayList3.add(size4 + i5, arrayList3.remove(size3));
                                            c19412110qK.l.LIZ();
                                            c19412110qK.notifyDataSetChanged();
                                        }
                                    }
                                    if (cardEntryEditWrapModel3.LIZ().type == 42) {
                                        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                                        eventMapBuilderNewBuilder.appendParam("function_name", cardEntryEditWrapModel3.LIZ().title);
                                        eventMapBuilderNewBuilder.appendParam("type", "delete");
                                        TrackerAttributionWrapper.mobClickHelperOnEventV3("change_avatar_expand_service_edit", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.profile.adapter.CardEntryEditListAdapter", "com.ss.android.ugc.aweme.profile.adapter.CardEntryEditListAdapter", "onCardIndicatorIconClick", "(Lcom/ss/android/ugc/aweme/profile/model/CardEntryEditWrapModel;I)V", "0");
                                    }
                                }
                                InterfaceC19416510r2 interfaceC19416510r2 = c19412110qK.j;
                                if (interfaceC19416510r2 != null) {
                                    interfaceC19416510r2.k0(c19412110qK.LLLLIL());
                                }
                            }
                            try {
                                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                    String strLIZ = v2.LIZ();
                                    StringBuilder sb = new StringBuilder();
                                    sb.append(System.currentTimeMillis());
                                    sb.append(",2,");
                                    sb.append(viewOnClickListenerC19412010qJ.toString());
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
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.ada.CardEntryEditHolder$bind$1$1$1", "com_ss_android_ugc_aweme_profile_adapter_CardEntryEditHolder$bind$1$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                            }
                        }
                    });
                    c811850VmG2.setDragIconTouchListener(new ATListenerS456S0200000_38(this, cardEntryEditWrapModel, 1));
                }
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C19410310q2(View itemView, CardEntryManager mCardEntryManager, InterfaceC19414310qg onStartDragListener, C19413810qb onCardIndicatorIconClick) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(mCardEntryManager, "mCardEntryManager");
        Intrinsics.checkNotNullParameter(onStartDragListener, "onStartDragListener");
        Intrinsics.checkNotNullParameter(onCardIndicatorIconClick, "onCardIndicatorIconClick");
        this.a = mCardEntryManager;
        this.b = onStartDragListener;
        this.c = onCardIndicatorIconClick;
        this.e = (ViewGroup) itemView;
    }
}
