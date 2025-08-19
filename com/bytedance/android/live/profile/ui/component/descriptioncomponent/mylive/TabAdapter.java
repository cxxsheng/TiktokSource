package com.bytedance.android.live.profile.ui.component.descriptioncomponent.mylive;

import X.C1295704vQ;
import X.C956040asR;
import X.C956170ase;
import X.InterfaceC1603630riw;
import X.InterfaceC1702406ep;
import X.InterfaceC954850aqW;
import X.InterfaceC956000asN;
import X.InterfaceC956160asd;
import X.InterfaceC956380asz;
import X.InterfaceC956410at2;
import Y.AActionS585S0100000_22;
import android.app.Activity;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.ecom.arch.slice.action.IAction;
import com.bytedance.android.live.base.model.user.MyLiveTab;
import com.bytedance.android.live.core.setting.LIVE_DSL_NEW_LYNX_AIR_NO_JS;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.profile.ui.base.ProfileContextKt;
import com.bytedance.android.live.profile.ui.component.descriptioncomponent.mylive.utils.TabDataHelper;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.IRoomContextService;
import com.bytedance.android.livesdk.dsl.util.DSLActionEnum;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.ss.android.ugc.aweme.R;
import io.reactivex.disposables.Disposables;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS125S0101000_22;
import kotlin.jvm.internal.ALambdaS853S0100000_22;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class TabAdapter extends RecyclerView.Adapter<TabViewHolder> {
    public final DataCenter a;
    public final InterfaceC954850aqW b;
    public final ProfileTabsComponent c;
    public final List<TabDataHelper> d;
    public Function1<? super String, Unit> e;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return ((ArrayList) this.d).size();
    }

    public static final class TabViewHolder extends RecyclerView.ViewHolder {
        public final View a;
        public final Lazy b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public TabViewHolder(View itemContainer) {
            super(itemContainer);
            Intrinsics.checkNotNullParameter(itemContainer, "itemContainer");
            this.a = itemContainer;
            this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS853S0100000_22(this, 353));
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d4062, parent, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return new TabViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, final int i) {
        RecyclerView recyclerView;
        InterfaceC956410at2 value;
        Context context;
        InterfaceC1603630riw roomDslService;
        InterfaceC1702406ep<InterfaceC956410at2> interfaceC1702406epIa;
        final TabViewHolder holder = (TabViewHolder) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        final TabDataHelper tabDataHelper = (TabDataHelper) CollectionsKt___CollectionsKt.getOrNull(this.d, i);
        if (tabDataHelper != null) {
            RecyclerView recyclerView2 = (RecyclerView) holder.b.getValue();
            if (recyclerView2 != null) {
                C956170ase c956170ase = new C956170ase();
                tabDataHelper.LIZIZ = c956170ase;
                c956170ase.a = tabDataHelper;
                ((ArrayList) tabDataHelper.LJFF).clear();
                C956040asR c956040asR = null;
                ((ArrayList) tabDataHelper.LJFF).addAll(tabDataHelper.LIZIZ(0, tabDataHelper.LIZ(null, tabDataHelper.LIZ.getItems())));
                c956170ase.setData(tabDataHelper.LJFF);
                c956170ase.notifyDataSetChanged();
                RecyclerView recyclerView3 = (RecyclerView) holder.b.getValue();
                IRoomContextService iRoomContextService = (IRoomContextService) ServiceManager.getService(IRoomContextService.class);
                if (iRoomContextService != null && (roomDslService = iRoomContextService.getRoomDslService(this.a, 0L)) != null && (interfaceC1702406epIa = roomDslService.Ia()) != null) {
                    value = interfaceC1702406epIa.getValue();
                } else {
                    value = null;
                }
                InterfaceC956160asd interfaceC956160asd = (InterfaceC956160asd) tabDataHelper.LIZJ.getValue();
                if (recyclerView3 != null) {
                    context = recyclerView3.getContext();
                } else {
                    context = null;
                }
                Activity activityLIZ = C1295704vQ.LIZ(context);
                if (recyclerView3 != null && value != null && activityLIZ != null) {
                    c956040asR = new C956040asR(activityLIZ, recyclerView3, c956170ase, value, interfaceC956160asd);
                    c956040asR.LJFF = new ALambdaS125S0101000_22(this, i, 3);
                    final Function1<? super String, Unit> function1 = this.e;
                    c956040asR.LJ.put(DSLActionEnum.CustomProfileCardDismiss.getText(), new InterfaceC956380asz(function1) { // from class: X.0asx
                        public final Function1<String, Unit> LIZ;

                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            this.LIZ = function1;
                        }

                        @Override // X.InterfaceC956380asz
                        public final void LIZ(C956180asf c956180asf, IAction action, View targetView, InterfaceC1510010pHw curTemplateHolder) {
                            String strLJ;
                            Function1<String, Unit> function12;
                            Intrinsics.checkNotNullParameter(action, "action");
                            Intrinsics.checkNotNullParameter(targetView, "targetView");
                            Intrinsics.checkNotNullParameter(curTemplateHolder, "curTemplateHolder");
                            Map<String, Object> params = action.getParams();
                            if (params != null && (strLJ = C950980akH.LJ(params, "scheme")) != null && (function12 = this.LIZ) != null) {
                                function12.invoke(strLJ);
                            }
                        }
                    });
                    if (LIVE_DSL_NEW_LYNX_AIR_NO_JS.INSTANCE.getValue().booleanValue()) {
                        RxUtilKt.LIZIZ(Disposables.LIZ(new AActionS585S0100000_22(c956040asR, 0)), this.c.LJIIIZ);
                    }
                }
                c956170ase.c = c956040asR;
                recyclerView2.setAdapter(c956170ase);
            }
            RecyclerView recyclerView4 = (RecyclerView) holder.b.getValue();
            if (recyclerView4 != null) {
                LinearLayoutManager linearLayoutManager = new LinearLayoutManager(holder.a.getContext());
                linearLayoutManager.setOrientation(1);
                recyclerView4.setLayoutManager(linearLayoutManager);
            }
            MyLiveTab.Extra extra = tabDataHelper.LIZLLL;
            if (extra != null && extra.getHasMore() && (recyclerView = (RecyclerView) holder.b.getValue()) != null) {
                recyclerView.addOnScrollListener(new RecyclerView.OnScrollListener(tabDataHelper) { // from class: X.0asQ
                    public final TabDataHelper a;

                    {
                        Intrinsics.checkNotNullParameter(tabDataHelper, "tabDataHelper");
                        this.a = tabDataHelper;
                    }

                    @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
                    public final void onScrolled(RecyclerView recyclerView5, int i2, int i3) {
                        LinearLayoutManager linearLayoutManager2;
                        Intrinsics.checkNotNullParameter(recyclerView5, "recyclerView");
                        super.onScrolled(recyclerView5, i2, i3);
                        RecyclerView.LayoutManager layoutManager = recyclerView5.getLayoutManager();
                        if ((layoutManager instanceof LinearLayoutManager) && (linearLayoutManager2 = (LinearLayoutManager) layoutManager) != null && linearLayoutManager2.getItemCount() <= linearLayoutManager2.findLastVisibleItemPosition() + 1 + 2) {
                            this.a.LIZJ();
                        }
                    }
                });
            }
            ProfileTabsComponent component = this.c;
            final InterfaceC954850aqW profileContext = this.b;
            Intrinsics.checkNotNullParameter(component, "component");
            Intrinsics.checkNotNullParameter(profileContext, "profileContext");
            InterfaceC956000asN interfaceC956000asN = new InterfaceC956000asN() { // from class: X.0arw
                @Override // X.InterfaceC956000asN
                public final void LIZ(int i2, boolean z) {
                    Integer numLIZJ;
                    RecyclerView recyclerView5;
                    if (i == i2) {
                        InterfaceC954870aqY interfaceC954870aqYLJIILIIL = ProfileContextKt.LJIILIIL(profileContext);
                        Integer numLJ = null;
                        if (interfaceC954870aqYLJIILIIL != null) {
                            numLIZJ = interfaceC954870aqYLJIILIIL.LIZJ();
                        } else {
                            numLIZJ = null;
                        }
                        InterfaceC954870aqY interfaceC954870aqYLJIILIIL2 = ProfileContextKt.LJIILIIL(profileContext);
                        if (interfaceC954870aqYLJIILIIL2 != null) {
                            numLJ = interfaceC954870aqYLJIILIIL2.LJ();
                        }
                        if (numLIZJ != null && numLJ != null && numLIZJ.intValue() < numLJ.intValue() && (recyclerView5 = (RecyclerView) holder.b.getValue()) != null) {
                            recyclerView5.scrollToPosition(0);
                        }
                    }
                }
            };
            component.getClass();
            if (component.LIZJ == null) {
                component.LIZJ = new ArrayList();
            }
            List<InterfaceC956000asN> list = component.LIZJ;
            if (list != null) {
                ((ArrayList) list).add(interfaceC956000asN);
            }
        }
    }

    public TabAdapter(DataCenter dataCenter, InterfaceC954850aqW profileContext, ProfileTabsComponent component) {
        Intrinsics.checkNotNullParameter(profileContext, "profileContext");
        Intrinsics.checkNotNullParameter(component, "component");
        this.a = dataCenter;
        this.b = profileContext;
        this.c = component;
        this.d = new ArrayList();
    }
}
