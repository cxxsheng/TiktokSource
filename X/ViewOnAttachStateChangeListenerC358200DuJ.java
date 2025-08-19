package X;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.ecom.arch.slice.render.context.SlcTemplateContext;
import com.bytedance.android.ecom.arch.slice.render.elements.flexbox.SlcFlexElementViewManager;
import com.bytedance.android.ecom.arch.slice.render.util.SlcDimensExtensionsKt;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.new_cart.container.CartSliceCustomWidgetAdapterComponent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DuJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class ViewOnAttachStateChangeListenerC358200DuJ extends SlcFlexElementViewManager implements View.OnAttachStateChangeListener {
    public final Function0<CartSliceCustomWidgetAdapterComponent> M4;

    @Override // com.bytedance.android.ecom.arch.slice.render.elements.flexbox.SlcFlexElementViewManager, com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcViewManager
    public final /* bridge */ /* synthetic */ View onCreateView(Context context) {
        return onCreateView(context);
    }

    @Override // com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcViewGroupManager, com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcViewManager
    public final void onAfterBindSelf(Map<String, ? extends Object> dataCtx) {
        Intrinsics.checkNotNullParameter(dataCtx, "dataCtx");
        super.onAfterBindSelf(dataCtx);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View v) {
        C358220DuL c358220DuL;
        Intrinsics.checkNotNullParameter(v, "v");
        VType view = getView();
        if ((view instanceof C358220DuL) && (c358220DuL = (C358220DuL) view) != null) {
            c358220DuL.LJII();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View v) {
        C358220DuL c358220DuL;
        Intrinsics.checkNotNullParameter(v, "v");
        VType view = getView();
        if ((view instanceof C358220DuL) && (c358220DuL = (C358220DuL) view) != null) {
            c358220DuL.LJII();
        }
    }

    @Override // com.bytedance.android.ecom.arch.slice.render.elements.flexbox.SlcFlexElementViewManager, com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcViewManager
    public final C283300Awn onCreateView(Context context) {
        C357620DtN c357620DtN;
        Intrinsics.checkNotNullParameter(context, "context");
        CartSliceCustomWidgetAdapterComponent cartSliceCustomWidgetAdapterComponentInvoke = this.M4.invoke();
        C360930Dyi c360930Dyi = null;
        if (cartSliceCustomWidgetAdapterComponentInvoke != null) {
            c357620DtN = cartSliceCustomWidgetAdapterComponentInvoke.LJI;
        } else {
            c357620DtN = null;
        }
        CartSliceCustomWidgetAdapterComponent cartSliceCustomWidgetAdapterComponentInvoke2 = this.M4.invoke();
        if (cartSliceCustomWidgetAdapterComponentInvoke2 != null) {
            c360930Dyi = cartSliceCustomWidgetAdapterComponentInvoke2.LIZIZ;
        }
        C358220DuL c358220DuL = new C358220DuL(context, c357620DtN, c360930Dyi);
        c358220DuL.addOnAttachStateChangeListener(this);
        return c358220DuL;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.android.ecom.arch.slice.render.elements.flexbox.SlcFlexElementViewManager, com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcViewManager
    public final void onUpdateProp(Map<String, ? extends Object> props) {
        int iIntValue;
        List listEmptyList;
        String str;
        C358220DuL c358220DuL;
        String string;
        Number number;
        Intrinsics.checkNotNullParameter(props, "props");
        super.onUpdateProp(props);
        Object obj = props.get("slide_threshold");
        if ((obj instanceof Number) && (number = (Number) obj) != null) {
            iIntValue = number.intValue();
        } else {
            iIntValue = 210;
        }
        Object obj2 = props.get("bottom_buttons");
        if (!(obj2 instanceof List) || (listEmptyList = (List) obj2) == null) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        Object obj3 = props.get("product_id");
        if (obj3 instanceof String) {
            str = (String) obj3;
        } else {
            str = null;
        }
        if (str == null) {
            str = "";
        }
        VType view = getView();
        if ((view instanceof C358220DuL) && (c358220DuL = (C358220DuL) view) != null) {
            int iSlcDp = SlcDimensExtensionsKt.slcDp(Integer.valueOf(iIntValue), getTemplateContext().getTemplateDisplayMetrics());
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listEmptyList, 10));
            Iterator it = listEmptyList.iterator();
            while (it.hasNext()) {
                Object obj4 = ((Map) it.next()).get("key");
                if (obj4 == null || (string = obj4.toString()) == null) {
                    string = "";
                }
                arrayList.add(string);
            }
            c358220DuL.i = iSlcDp;
            c358220DuL.n = str;
            c358220DuL.f1527m = arrayList;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c358220DuL, new View.OnClickListener() { // from class: X.04f8
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    ViewEventTracker.onViewClick(view2);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view2);
                    } else {
                        OperateMonitor.onClick(view2, ViewOnClickListenerC1194704f8.class.getName());
                        LIZ(this, view2);
                    }
                }

                public static void LIZ(ViewOnClickListenerC1194704f8 viewOnClickListenerC1194704f8, View view2) {
                    String simpleName;
                    viewOnClickListenerC1194704f8.getClass();
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(viewOnClickListenerC1194704f8.toString());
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
                        CatcherTrace.reportThrowable(e, "c.b.a.sh.new7.sl.wid.ProductCardContainerView$bind$1", "com_bytedance_android_shopping_new_cart_slice_widgets_ProductCardContainerView$bind$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ViewOnAttachStateChangeListenerC358200DuJ(SlcTemplateContext slcTemplateContext, Function0<CartSliceCustomWidgetAdapterComponent> provider) {
        C360930Dyi c360930Dyi;
        C359780Dwr c359780Dwr;
        List<InterfaceC361020Dyr> list;
        super(slcTemplateContext);
        Intrinsics.checkNotNullParameter(slcTemplateContext, "slcTemplateContext");
        Intrinsics.checkNotNullParameter(provider, "provider");
        this.M4 = provider;
        InterfaceC361020Dyr interfaceC361020Dyr = new InterfaceC361020Dyr() { // from class: X.0DuK
            /* JADX WARN: Multi-variable type inference failed */
            @Override // X.InterfaceC361020Dyr
            public final void onResume() {
                C358220DuL c358220DuL;
                VType view = this.LIZ.getView();
                if ((view instanceof C358220DuL) && (c358220DuL = (C358220DuL) view) != null) {
                    c358220DuL.LJII();
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // X.InterfaceC361020Dyr
            public void onDispatchTouchEvent(MotionEvent motionEvent) {
                C358220DuL c358220DuL;
                if (motionEvent != null) {
                    if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                        VType view = this.LIZ.getView();
                        if ((view instanceof C358220DuL) && (c358220DuL = (C358220DuL) view) != null) {
                            C358220DuL.LJI(c358220DuL, false);
                        }
                    }
                }
            }
        };
        CartSliceCustomWidgetAdapterComponent cartSliceCustomWidgetAdapterComponentInvoke = provider.invoke();
        if (cartSliceCustomWidgetAdapterComponentInvoke != null && (c360930Dyi = cartSliceCustomWidgetAdapterComponentInvoke.LIZIZ) != null && (c359780Dwr = c360930Dyi.LIZIZ) != null && (list = c359780Dwr.LIZIZ) != null) {
            list.add(interfaceC361020Dyr);
        }
    }
}
