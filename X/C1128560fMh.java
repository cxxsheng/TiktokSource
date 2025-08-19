package X;

import android.app.Activity;
import android.graphics.PointF;
import android.view.MotionEvent;
import android.view.View;
import com.bytedance.android.ug.UGFileUtilsKt;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.framework.services.dyext.ServiceManagerExt;
import com.ss.android.ugc.aweme.goldbooster_api.IPendantGrayService;
import com.ss.android.ugc.campaign.float_pendant.FloatViewLayout;
import com.ss.android.ugc.pendant.ability.IGoldPendantAbility;
import com.ss.android.ugc.pendant.config.PendantState;
import com.ss.android.ugc.pendant.core.FloatLayerService;
import com.ss.android.ugc.pendant.core.FloatLayerServiceImpl;
import com.ss.android.ugc.pendant_base.impl.PendantFactoryImpl;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS323S0000000_25;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.0fMh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public class C1128560fMh extends AbstractC1128570fMi implements InterfaceC1128400fMR, InterfaceC1126760fJn {
    public final String c;
    public final C1128420fMT d;
    public PendantState e;
    public final Map<Integer, View> f;
    public final String g;
    public final Lazy h;
    public InterfaceC1128170fM4 i;
    public final HashSet<Disposable> j;

    @Override // X.InterfaceC1129150fNe
    public boolean LIZLLL(InterfaceC1128610fMm layerContext) {
        Intrinsics.checkNotNullParameter(layerContext, "layerContext");
        return true;
    }

    public <T extends IGoldPendantAbility> T query(Class<T> clazz) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        return null;
    }

    public String LLZ() {
        return this.c;
    }

    public C1128420fMT LLZLLLL() {
        return this.d;
    }

    @Override // X.InterfaceC1126760fJn
    public final PointF getCurPosition() {
        C1129130fNc c1129130fNc = this.a;
        if (c1129130fNc != null) {
            return c1129130fNc.LIZ();
        }
        return null;
    }

    @Override // X.InterfaceC1126420fJF
    public final List<InterfaceC1126390fJC> LLJL() {
        InterfaceC1128170fM4 interfaceC1128170fM4LIZ;
        List<C1128120fLz> listLJIILJJIL = null;
        if (this.i == null) {
            FloatLayerService floatLayerServiceLJI = FloatLayerServiceImpl.LJI();
            if (floatLayerServiceLJI != null) {
                Object obj = LLZLLLL().LIZ;
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.pendant_base.new_pendant_frame.base.BasePendantConfig");
                ((AbstractC1127610fLA) obj).getType();
                Object obj2 = LLZLLLL().LIZ;
                Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type com.ss.android.ugc.pendant_base.new_pendant_frame.base.BasePendantConfig");
                interfaceC1128170fM4LIZ = floatLayerServiceLJI.LIZ("pendant", ((AbstractC1127610fLA) obj2).getName());
            } else {
                interfaceC1128170fM4LIZ = null;
            }
            this.i = interfaceC1128170fM4LIZ;
        }
        InterfaceC1128170fM4 interfaceC1128170fM4 = this.i;
        if (interfaceC1128170fM4 != null) {
            listLJIILJJIL = interfaceC1128170fM4.LJIILJJIL();
        }
        ArrayList arrayList = new ArrayList();
        if (listLJIILJJIL != null) {
            Iterator<T> it = listLJIILJJIL.iterator();
            while (it.hasNext()) {
                View view = ((C1128120fLz) it.next()).LJFF;
                if ((view instanceof InterfaceC1126390fJC) && view != null) {
                    arrayList.add(view);
                }
            }
        }
        return arrayList;
    }

    @Override // X.InterfaceC1126420fJF
    /* renamed from: LLZZ, reason: merged with bridge method [inline-methods] */
    public final InterfaceC1126390fJC getTopView() {
        View view;
        C1128120fLz c1128120fLzLIZJ;
        InterfaceC1128170fM4 interfaceC1128170fM4LIZ;
        if (this.i == null) {
            FloatLayerService floatLayerServiceLJI = FloatLayerServiceImpl.LJI();
            if (floatLayerServiceLJI != null) {
                Object obj = LLZLLLL().LIZ;
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.pendant_base.new_pendant_frame.base.BasePendantConfig");
                ((AbstractC1127610fLA) obj).getType();
                Object obj2 = LLZLLLL().LIZ;
                Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type com.ss.android.ugc.pendant_base.new_pendant_frame.base.BasePendantConfig");
                interfaceC1128170fM4LIZ = floatLayerServiceLJI.LIZ("pendant", ((AbstractC1127610fLA) obj2).getName());
            } else {
                interfaceC1128170fM4LIZ = null;
            }
            this.i = interfaceC1128170fM4LIZ;
            String str = this.g;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getTopView ");
            sb.append(this.i);
            C1102220egD.LIZJ(str, StringBuilderCache.release(sb));
        }
        InterfaceC1128170fM4 interfaceC1128170fM4 = this.i;
        if (interfaceC1128170fM4 != null && (c1128120fLzLIZJ = interfaceC1128170fM4.LIZJ(AppMonitor.INSTANCE.getCurrentActivity())) != null) {
            view = c1128120fLzLIZJ.LJFF;
        } else {
            view = null;
        }
        if (!(view instanceof InterfaceC1126390fJC)) {
            return null;
        }
        return (InterfaceC1126390fJC) view;
    }

    @Override // X.AbstractC1128570fMi, X.InterfaceC1129150fNe
    public void onDestroy() {
        ALog.i(this.g, "onDestroy");
        this.i = null;
        PendantFactoryImpl.LJII().LJI(LLZ());
        Iterator<Disposable> it = this.j.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            Disposable next = it.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            next.dispose();
        }
        LLZLLLL().LIZJ.stopTimer();
        super.onDestroy();
    }

    public void startPendantCount() {
        ALog.i(this.g, "Allowance startPendantCount");
        if (this.e == PendantState.COUNT_DOWN) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(LLZ());
            sb.append(":start timer");
            C1128530fMe.LIZ(StringBuilderCache.release(sb));
            InterfaceC1129440fO7 interfaceC1129440fO7 = LLZLLLL().LIZJ;
            LLZLLLL().LIZ.LIZLLL();
            interfaceC1129440fO7.LJIILLIIL(100L);
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(LLZ());
        sb2.append(":filter start timer. state:");
        sb2.append(this.e);
        C1128530fMe.LIZ(StringBuilderCache.release(sb2));
    }

    @Override // X.InterfaceC1126760fJn
    public final void stopPendantCount() {
        ALog.i(this.g, "Allowance stopPendantCount");
        if (this.e == PendantState.COUNT_DOWN) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(LLZ());
            sb.append(":stop timer");
            C1128530fMe.LIZ(StringBuilderCache.release(sb));
            LLZLLLL().LIZJ.stopTimer();
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(LLZ());
        sb2.append(":filter stop timer. state:");
        sb2.append(this.e);
        C1128530fMe.LIZ(StringBuilderCache.release(sb2));
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    public String getEnterFrom() {
        C1127460fKv currentScene;
        Object obj = C1101980efp.LIZ.get(Reflection.getOrCreateKotlinClass(InterfaceC1128070fLu.class));
        if (obj == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getService not found: ");
            sb.append(Reflection.getOrCreateKotlinClass(InterfaceC1128070fLu.class).getQualifiedName());
            C1102220egD.LIZIZ("UGPendantServiceManager", StringBuilderCache.release(sb));
        }
        if (!(obj instanceof InterfaceC1128070fLu)) {
            obj = null;
        }
        InterfaceC1128070fLu interfaceC1128070fLu = (InterfaceC1128070fLu) obj;
        if (interfaceC1128070fLu != null && (currentScene = interfaceC1128070fLu.getCurrentScene()) != null) {
            Keva keva = C1127640fLD.LIZ;
            String str = currentScene.LIZ;
            int iHashCode = str.hashCode();
            if (iHashCode != -1335224239) {
                if (iHashCode != -1266283874) {
                    if (iHashCode == -485371922 && str.equals("homepage")) {
                        String str2 = currentScene.LIZIZ;
                        if (str2 != null) {
                            switch (str2.hashCode()) {
                                case -1268958287:
                                    if (str2.equals("follow")) {
                                        return "homepage_follow";
                                    }
                                    break;
                                case -1049482625:
                                    if (str2.equals("nearby")) {
                                        return "homepage_fresh";
                                    }
                                    break;
                                case 526379367:
                                    if (str2.equals("nearby_groupbuy")) {
                                        return "homepage_life";
                                    }
                                    break;
                                case 787407493:
                                    if (str2.equals("familiar")) {
                                        return "homepage_familiar";
                                    }
                                    break;
                                case 989204668:
                                    if (str2.equals("recommend")) {
                                        return "homepage_hot";
                                    }
                                    break;
                            }
                        }
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append(currentScene.LIZ);
                        sb2.append('_');
                        sb2.append(currentScene.LIZIZ);
                        return StringBuilderCache.release(sb2);
                    }
                } else if (str.equals("friend")) {
                    return "homepage_familiar";
                }
            } else if (str.equals("detail")) {
                return "video_detail";
            }
            String str3 = currentScene.LIZIZ;
            if (str3 != null && str3.length() != 0) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append(currentScene.LIZ);
                sb3.append('_');
                sb3.append(currentScene.LIZIZ);
                return StringBuilderCache.release(sb3);
            }
            return currentScene.LIZ;
        }
        return "";
    }

    @Override // X.AbstractC1128570fMi, X.InterfaceC1129150fNe
    public final void LLIFFJFJJ(C1128120fLz viewHolder) {
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        ALog.i(this.g, "onRecycle");
    }

    @Override // X.AbstractC1128570fMi, X.InterfaceC1129150fNe
    public final void LLLFF(C1128120fLz viewHolder) {
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        ALog.i(this.g, "onDrag");
        View view = viewHolder.LJFF;
        if (view != null) {
            view.setAlpha(0.5f);
        }
    }

    public C1128560fMh(C1128420fMT pipelineConfig) {
        Intrinsics.checkNotNullParameter(pipelineConfig, "pipelineConfig");
        this.c = "shopping_allowance";
        this.d = pipelineConfig;
        this.e = PendantState.COUNT_DOWN;
        this.f = new LinkedHashMap();
        this.g = "NewBasePendantPresenter";
        this.h = LazyKt__LazyJVMKt.lazy(AFLambdaS323S0000000_25.get$arr$(604));
        this.j = new HashSet<>();
    }

    @Override // X.InterfaceC1128400fMR
    public final void setPendantGray(boolean z) {
        List<C1128120fLz> listLJIILJJIL;
        InterfaceC1128170fM4 interfaceC1128170fM4LIZ;
        String str = this.g;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setPendantGray ");
        sb.append(z);
        ALog.i(str, StringBuilderCache.release(sb));
        if (this.i == null) {
            FloatLayerService floatLayerServiceLJI = FloatLayerServiceImpl.LJI();
            if (floatLayerServiceLJI != null) {
                Object obj = LLZLLLL().LIZ;
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.pendant_base.new_pendant_frame.base.BasePendantConfig");
                ((AbstractC1127610fLA) obj).getType();
                Object obj2 = LLZLLLL().LIZ;
                Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type com.ss.android.ugc.pendant_base.new_pendant_frame.base.BasePendantConfig");
                interfaceC1128170fM4LIZ = floatLayerServiceLJI.LIZ("pendant", ((AbstractC1127610fLA) obj2).getName());
            } else {
                interfaceC1128170fM4LIZ = null;
            }
            this.i = interfaceC1128170fM4LIZ;
        }
        InterfaceC1128170fM4 interfaceC1128170fM4 = this.i;
        if (interfaceC1128170fM4 != null && (listLJIILJJIL = interfaceC1128170fM4.LJIILJJIL()) != null) {
            for (C1128120fLz c1128120fLz : listLJIILJJIL) {
                Object tag = c1128120fLz.LIZIZ.getTag(R.id.s96);
                if (!(tag instanceof Boolean)) {
                    tag = null;
                }
                if (!Intrinsics.areEqual(Boolean.valueOf(z), tag)) {
                    C1125620fHx.LIZ(c1128120fLz.LIZIZ, z);
                    c1128120fLz.LIZIZ.setTag(R.id.s96, Boolean.valueOf(z));
                }
            }
        }
    }

    @Override // X.InterfaceC1126760fJn
    public void LJJLIIIJ(float f, float f2) {
        C1129130fNc c1129130fNc = this.a;
        if (c1129130fNc != null) {
            c1129130fNc.LIZIZ(new PointF(0.0f, f2));
        }
    }

    @Override // X.AbstractC1128570fMi, X.InterfaceC1129150fNe
    public void LJJLIIJ(InterfaceC1128610fMm layerContext, C1128120fLz viewHolder) {
        Intrinsics.checkNotNullParameter(layerContext, "layerContext");
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        super.LJJLIIJ(layerContext, viewHolder);
    }

    @Override // X.AbstractC1128570fMi, X.InterfaceC1129150fNe
    public final void LJJJZ(Activity activity, C1128120fLz viewHolder) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        this.f.remove(Integer.valueOf(activity.hashCode()));
        super.LJJJZ(activity, viewHolder);
    }

    @Override // X.AbstractC1128570fMi, X.InterfaceC1129150fNe
    public final void LLLLL(C1128120fLz viewHolder, MotionEvent event) {
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        Intrinsics.checkNotNullParameter(event, "event");
        ALog.i(this.g, "onDragEnd");
        View view = viewHolder.LJFF;
        if (view != null) {
            view.setAlpha(1.0f);
        }
    }

    @Override // X.AbstractC1128570fMi
    public boolean LLLLLLIL(C1128120fLz viewHolder, boolean z) {
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        String str = this.g;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onAdsorption inFromRecycle:");
        sb.append(z);
        ALog.i(str, StringBuilderCache.release(sb));
        return false;
    }

    @Override // X.InterfaceC1128400fMR
    public final void updatePendantState(PendantState newState, boolean z) {
        Intrinsics.checkNotNullParameter(newState, "newState");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onPendantStateChange:");
        sb.append(newState);
        C1128530fMe.LIZ(StringBuilderCache.release(sb));
        this.e = newState;
    }

    @Override // X.AbstractC1128570fMi, X.InterfaceC1129150fNe
    public final void LJJIJL(InterfaceC1128610fMm layerContext, C1128120fLz viewHolder) {
        boolean z;
        Intrinsics.checkNotNullParameter(layerContext, "layerContext");
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        IPendantGrayService iPendantGrayService = (IPendantGrayService) ServiceManagerExt.getOrNull(IPendantGrayService.class);
        if (iPendantGrayService != null && iPendantGrayService.isPendantSetGray()) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            C1125620fHx.LIZ(viewHolder.LIZIZ, true);
            viewHolder.LIZIZ.setTag(R.id.s96, Boolean.TRUE);
        } else {
            viewHolder.LIZIZ.setTag(R.id.s96, Boolean.FALSE);
        }
        super.LJJIJL(layerContext, viewHolder);
    }

    @Override // X.InterfaceC1129150fNe
    public final InterfaceC1128130fM0 LLLLLL(final InterfaceC1128610fMm layerContext, C1129130fNc layerInfo, FloatViewLayout rootView) {
        Intrinsics.checkNotNullParameter(layerContext, "layerContext");
        Intrinsics.checkNotNullParameter(layerInfo, "layerInfo");
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        return new InterfaceC1128130fM0() { // from class: X.0fMZ
            @Override // X.InterfaceC1128130fM0
            public final void release() {
            }

            @Override // X.InterfaceC1128130fM0
            public final View getView() {
                C1128560fMh c1128560fMh = this.LIZ;
                Activity context = layerContext.getActivity().get();
                if (context == null) {
                    context = UGFileUtilsKt.getContext();
                }
                c1128560fMh.getClass();
                Intrinsics.checkNotNullParameter(context, "context");
                View view = (View) ((LinkedHashMap) c1128560fMh.f).get(Integer.valueOf(context.hashCode()));
                if (view == null) {
                    C1126500fJN c1126500fJNLIZ = c1128560fMh.LLZLLLL().LIZIZ.LIZ(c1128560fMh.LLZLLLL().LIZ, context);
                    c1126500fJNLIZ.getView();
                    c1128560fMh.f.put(Integer.valueOf(context.hashCode()), c1126500fJNLIZ);
                    return c1126500fJNLIZ;
                }
                return view;
            }
        };
    }
}
