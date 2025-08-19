package Y;

import X.C01UI;
import X.C0XNL;
import X.C1033580ctV;
import X.C1037040cz5;
import X.C1037910d0U;
import X.C1037960d0Z;
import X.C1038390d1G;
import X.C1039670d3K;
import X.C1043750d9u;
import X.C1047690dGG;
import X.C1056400dUJ;
import X.C1881110ywU;
import X.C644350P9a;
import X.InterfaceC1036430cy6;
import X.InterfaceC1048310dHG;
import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.LinearSmoothScroller;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.comment.adapter.vh.components.VHSharedDataComponent;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.model.CommentItemViewState;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.search.model.SearchEnterParam;
import com.ss.android.ugc.aweme.search.visualsearch.vm.VisualSearchHistoryViewModel;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.HashMap;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.ALambdaS168S0101000_24;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes18.dex */
public class ACListenerS15S0101000_24 implements View.OnClickListener {
    public final int $t;
    public int i1;
    public Object l0;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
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
            case 3:
                onClick$3(this, view);
                break;
        }
    }

    public static final void onClick$0(ACListenerS15S0101000_24 aCListenerS15S0101000_24, View view) throws JSONException {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$0(aCListenerS15S0101000_24, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS15S0101000_24.class.getName());
            LIZ$0(aCListenerS15S0101000_24, view);
        }
    }

    public static final void onClick$1(ACListenerS15S0101000_24 aCListenerS15S0101000_24, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$1(aCListenerS15S0101000_24, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS15S0101000_24.class.getName());
            LIZ$1(aCListenerS15S0101000_24, view);
        }
    }

    public static final void onClick$2(ACListenerS15S0101000_24 aCListenerS15S0101000_24, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$2(aCListenerS15S0101000_24, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS15S0101000_24.class.getName());
            LIZ$2(aCListenerS15S0101000_24, view);
        }
    }

    public static final void onClick$3(ACListenerS15S0101000_24 aCListenerS15S0101000_24, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$3(aCListenerS15S0101000_24, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS15S0101000_24.class.getName());
            LIZ$3(aCListenerS15S0101000_24, view);
        }
    }

    public static void LIZ$1(ACListenerS15S0101000_24 aCListenerS15S0101000_24, View view) {
        C644350P9a c644350P9a;
        Comment comment;
        CommentItemViewState commentItemViewState;
        VHSharedDataComponent vHSharedDataComponentLIZIZ = C1038390d1G.LIZIZ((C1037040cz5) aCListenerS15S0101000_24.l0);
        String simpleName = null;
        if (vHSharedDataComponentLIZIZ != null) {
            c644350P9a = vHSharedDataComponentLIZIZ.LJIIIIZZ;
        } else {
            c644350P9a = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.jr__res_0x7f0a42ab);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        C1037960d0Z c1037960d0Z = (C1037960d0Z) ((C1037040cz5) aCListenerS15S0101000_24.l0).LIZLLL;
        if (c1037960d0Z != null && (commentItemViewState = c1037960d0Z.LIZ) != null) {
            comment = commentItemViewState.getComment();
        } else {
            comment = null;
        }
        C1039670d3K.LJIILL(c644350P9a, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, comment, aCListenerS15S0101000_24.i1);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS15S0101000_24.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com4.ada.vh.com7.ImagesCommentComponent$showImage$2", "com_ss_android_ugc_aweme_comment_adapter_vh_components_ImagesCommentComponent$showImage$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$3(ACListenerS15S0101000_24 aCListenerS15S0101000_24, View view) {
        String enterSearchFrom;
        String enterFromSecond;
        VisualSearchHistoryViewModel visualSearchHistoryViewModel;
        C1033580ctV c1033580ctV = (C1033580ctV) aCListenerS15S0101000_24.l0;
        c1033580ctV.getClass();
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        SearchEnterParam searchEnterParam = c1033580ctV.f;
        String simpleName = null;
        if (searchEnterParam != null) {
            enterSearchFrom = searchEnterParam.getEnterSearchFrom();
        } else {
            enterSearchFrom = null;
        }
        eventMapBuilderNewBuilder.appendParam("enter_from", enterSearchFrom);
        SearchEnterParam searchEnterParam2 = c1033580ctV.f;
        if (searchEnterParam2 != null) {
            enterFromSecond = searchEnterParam2.getEnterFromSecond();
        } else {
            enterFromSecond = null;
        }
        eventMapBuilderNewBuilder.appendParam("enter_from_second", enterFromSecond);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("single_picture_delete_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.search.visualsearch.adapter.VisualSearchHistorySubCardAdapter", "com.ss.android.ugc.aweme.search.visualsearch.adapter.VisualSearchHistorySubCardAdapter", "sendMobEvent", "()V", "0");
        C1033580ctV c1033580ctV2 = (C1033580ctV) aCListenerS15S0101000_24.l0;
        if (c1033580ctV2.b.a) {
            int i = aCListenerS15S0101000_24.i1;
            String id = c1033580ctV2.a.get(i).getId();
            if (id != null && id.length() != 0 && (visualSearchHistoryViewModel = c1033580ctV2.e) != null) {
                String id2 = c1033580ctV2.a.get(i).getId();
                Intrinsics.checkNotNull(id2);
                visualSearchHistoryViewModel.Yk1(CollectionsKt__CollectionsJVMKt.listOf(id2), new ALambdaS168S0101000_24(c1033580ctV2, i, 1));
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS15S0101000_24.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.vis1.ada.VisualSearchHistorySubCardAdapter$getView$1", "com_ss_android_ugc_aweme_search_visualsearch_adapter_VisualSearchHistorySubCardAdapter$getView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$0(ACListenerS15S0101000_24 aCListenerS15S0101000_24, View view) throws JSONException {
        Long lValueOf;
        C1881110ywU c1881110ywU = (C1881110ywU) aCListenerS15S0101000_24.l0;
        Intrinsics.checkNotNull(view);
        int i = aCListenerS15S0101000_24.i1;
        c1881110ywU.getClass();
        JSONObject jSONObjectPut = new JSONObject().put("carrier_source", "flagshop_im").put("source_method", "message");
        Message message = c1881110ywU.a;
        String strRelease = null;
        if (message != null) {
            lValueOf = Long.valueOf(message.getMsgId());
        } else {
            lValueOf = null;
        }
        JSONObject jSONObjectPut2 = jSONObjectPut.put("message_id", String.valueOf(lValueOf));
        String schema = c1881110ywU.b.get(i).getSchema();
        C01UI c01ui = new C01UI(schema);
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject().put("entrance_info", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectPut2)));
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
        Map<String, String> map = c01ui.LIZ;
        strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString.toString();
        map.put("meta_params", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
        c01ui.LIZ();
        if (schema != null) {
            if (StringsKt__StringsKt.indexOf$default((CharSequence) schema, '?', 0, false, 6, (Object) null) >= 0) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(schema);
                sb.append('&');
                sb.append(c01ui.LIZ());
                strRelease = StringBuilderCache.release(sb);
            } else {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(schema);
                sb2.append('?');
                sb2.append(c01ui.LIZ());
                strRelease = StringBuilderCache.release(sb2);
            }
        }
        SmartRouter.buildRoute(view.getContext(), String.valueOf(strRelease)).open();
        String productId = c1881110ywU.b.get(i).getProductId();
        if (productId != null) {
            HashMap<String, String> map2 = new HashMap<>();
            map2.put("component_id", productId);
            c1881110ywU.d.LIZ(map2);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                C0XNL.LIZJ.LIZ(System.currentTimeMillis() + ",2," + aCListenerS15S0101000_24.toString() + ',' + view.getClass().getSimpleName() + ',' + v2.LIZ());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.en.mes2.v.pro14.ada.ProductContentAdapter$ViewHolder$bindData$4", "com_ss_android_ugc_aweme_enterprise_messagecard_view_product_adapter_ProductContentAdapter$ViewHolder$bindData$4_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$2(ACListenerS15S0101000_24 aCListenerS15S0101000_24, View view) {
        ViewGroup viewGroup;
        RecyclerView.LayoutManager layoutManager;
        final Context context;
        RecyclerView recyclerViewLJIJI;
        InterfaceC1048310dHG interfaceC1048310dHG;
        RecyclerView recyclerViewLJIJI2;
        MutableLiveData<Integer> mutableLiveData;
        int containerHeight;
        RecyclerView recyclerViewLJIJI3;
        RecyclerView recyclerViewLJIJI4;
        C1037910d0U c1037910d0U = (C1037910d0U) aCListenerS15S0101000_24.l0;
        int i = aCListenerS15S0101000_24.i1;
        C1047690dGG c1047690dGG = c1037910d0U.e;
        Fragment fragment = c1047690dGG.e;
        String simpleName = null;
        if (fragment != null && (viewGroup = c1037910d0U.g) != null) {
            final C1043750d9u c1043750d9u = c1047690dGG.i;
            c1037910d0U.h = true;
            viewGroup.setVisibility(8);
            InterfaceC1048310dHG interfaceC1048310dHG2 = (InterfaceC1048310dHG) C1056400dUJ.LIZ(InterfaceC1048310dHG.class, fragment);
            if (interfaceC1048310dHG2 != null && (recyclerViewLJIJI4 = interfaceC1048310dHG2.LJIJI()) != null) {
                layoutManager = recyclerViewLJIJI4.getLayoutManager();
            } else {
                layoutManager = null;
            }
            final LinearLayoutManager linearLayoutManager = (LinearLayoutManager) layoutManager;
            if (linearLayoutManager != null) {
                if (c1043750d9u != null && (mutableLiveData = c1043750d9u.q) != null) {
                    InterfaceC1036430cy6 interfaceC1036430cy6 = (InterfaceC1036430cy6) C1056400dUJ.LIZ(InterfaceC1036430cy6.class, fragment);
                    int height = 0;
                    if (interfaceC1036430cy6 != null) {
                        containerHeight = interfaceC1036430cy6.getContainerHeight();
                    } else {
                        containerHeight = 0;
                    }
                    int i2 = i + containerHeight;
                    InterfaceC1048310dHG interfaceC1048310dHG3 = (InterfaceC1048310dHG) C1056400dUJ.LIZ(InterfaceC1048310dHG.class, fragment);
                    if (interfaceC1048310dHG3 != null && (recyclerViewLJIJI3 = interfaceC1048310dHG3.LJIJI()) != null) {
                        height = recyclerViewLJIJI3.getHeight();
                    }
                    mutableLiveData.setValue(Integer.valueOf(i2 - height));
                }
                final Fragment fragment2 = c1037910d0U.e.e;
                if (fragment2 != null && (interfaceC1048310dHG = (InterfaceC1048310dHG) C1056400dUJ.LIZ(InterfaceC1048310dHG.class, fragment2)) != null && (recyclerViewLJIJI2 = interfaceC1048310dHG.LJIJI()) != null) {
                    recyclerViewLJIJI2.addOnScrollListener(new RecyclerView.OnScrollListener() { // from class: X.0d0T
                        @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
                        public final void onScrollStateChanged(RecyclerView recyclerView, int i3) {
                            RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition;
                            C1043750d9u c1043750d9u2;
                            MutableLiveData<Integer> mutableLiveData2;
                            int containerHeight2;
                            RecyclerView recyclerViewLJIJI5;
                            RecyclerView recyclerViewLJIJI6;
                            RecyclerView recyclerViewLJIJI7;
                            Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
                            if (i3 == 0) {
                                InterfaceC1048310dHG interfaceC1048310dHG4 = (InterfaceC1048310dHG) C1056400dUJ.LIZ(InterfaceC1048310dHG.class, fragment2);
                                if (interfaceC1048310dHG4 != null && (recyclerViewLJIJI7 = interfaceC1048310dHG4.LJIJI()) != null) {
                                    recyclerViewLJIJI7.removeOnScrollListener(this);
                                }
                                InterfaceC1048310dHG interfaceC1048310dHG5 = (InterfaceC1048310dHG) C1056400dUJ.LIZ(InterfaceC1048310dHG.class, fragment2);
                                RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition2 = null;
                                if (interfaceC1048310dHG5 != null && (recyclerViewLJIJI6 = interfaceC1048310dHG5.LJIJI()) != null) {
                                    viewHolderFindViewHolderForAdapterPosition = recyclerViewLJIJI6.findViewHolderForAdapterPosition(linearLayoutManager.findFirstVisibleItemPosition());
                                } else {
                                    viewHolderFindViewHolderForAdapterPosition = null;
                                }
                                Rect rectLIZ = C0MF9.LIZ(viewHolderFindViewHolderForAdapterPosition);
                                InterfaceC1048310dHG interfaceC1048310dHG6 = (InterfaceC1048310dHG) C1056400dUJ.LIZ(InterfaceC1048310dHG.class, fragment2);
                                if (interfaceC1048310dHG6 != null && (recyclerViewLJIJI5 = interfaceC1048310dHG6.LJIJI()) != null) {
                                    viewHolderFindViewHolderForAdapterPosition2 = recyclerViewLJIJI5.findViewHolderForAdapterPosition(linearLayoutManager.findLastVisibleItemPosition());
                                }
                                Rect rectLIZ2 = C0MF9.LIZ(viewHolderFindViewHolderForAdapterPosition2);
                                if (rectLIZ != null && rectLIZ2 != null && (c1043750d9u2 = c1043750d9u) != null && (mutableLiveData2 = c1043750d9u2.r) != null) {
                                    InterfaceC1036430cy6 interfaceC1036430cy62 = (InterfaceC1036430cy6) C1056400dUJ.LIZ(InterfaceC1036430cy6.class, fragment2);
                                    if (interfaceC1036430cy62 != null) {
                                        containerHeight2 = interfaceC1036430cy62.getContainerHeight();
                                    } else {
                                        containerHeight2 = 0;
                                    }
                                    mutableLiveData2.setValue(Integer.valueOf(RangesKt___RangesKt.coerceAtLeast(0, containerHeight2 - (rectLIZ2.bottom - rectLIZ.top))));
                                }
                            }
                        }
                    });
                }
                InterfaceC1048310dHG interfaceC1048310dHG4 = (InterfaceC1048310dHG) C1056400dUJ.LIZ(InterfaceC1048310dHG.class, fragment);
                if (interfaceC1048310dHG4 != null && (recyclerViewLJIJI = interfaceC1048310dHG4.LJIJI()) != null) {
                    context = recyclerViewLJIJI.getContext();
                } else {
                    context = null;
                }
                LinearSmoothScroller linearSmoothScroller = new LinearSmoothScroller(context) { // from class: X.0cy7
                    @Override // androidx.recyclerview.widget.LinearSmoothScroller
                    public final int getVerticalSnapPreference() {
                        return -1;
                    }
                };
                linearSmoothScroller.setTargetPosition(1);
                linearLayoutManager.startSmoothScroll(linearSmoothScroller);
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS15S0101000_24.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com4.com33.lis17.scrolltofirst.ScrollToFirstUiModule$initScrollToComment$1", "com_ss_android_ugc_aweme_comment_commentlist_listcontainer_scrolltofirst_ScrollToFirstUiModule$initScrollToComment$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public ACListenerS15S0101000_24(Object obj, int i, int i2) {
        this.$t = i2;
        this.l0 = obj;
        this.i1 = i;
    }
}
