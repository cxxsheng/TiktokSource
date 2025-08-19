package com.bytedance.android.bst.impl.boundview;

import X.C1CYQ;
import X.C1F25;
import X.C1F26;
import X.C1F2B;
import X.C1F2I;
import X.C1F2S;
import X.C2016407oN;
import android.view.View;
import androidx.core.view.ViewCompat;
import com.bytedance.android.bcm.api.model.BcmParams;
import com.bytedance.android.bst.api.BaseBstModel;
import com.bytedance.android.bst.api.BstEventInterceptor;
import com.bytedance.android.bst.api.ext.ExtKt;
import com.bytedance.android.bst.api.p004const.EventType;
import com.bytedance.android.bst.impl.alogemit.AppLogEmitter;
import com.bytedance.android.bst.impl.alogemit.ParamsMergeStrategy;
import com.bytedance.android.bst.impl.boundview.BSTNode;
import com.bytedance.android.bst.impl.click.ClickCatchTask;
import com.bytedance.android.bst.impl.config.SettingsManager;
import com.bytedance.android.bst.impl.exception.PipelineExceptionKt;
import com.bytedance.android.bst.impl.inner.ErrorCodeReportKt;
import com.bytedance.android.bst.impl.pipeline.Pipeline;
import com.bytedance.android.bst.impl.utils.UtilsKt;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.BtmItem;
import com.bytedance.android.btm.api.model.BtmItemBuilder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS348S0000000_50;
import kotlin.jvm.internal.ALambdaS58S0010000_12;
import kotlin.jvm.internal.ALambdaS838S0100000_7;
import kotlin.jvm.internal.ALambdaS854S0100000_23;
import kotlin.jvm.internal.ALambdaS881S0100000_50;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes47.dex */
public final class BSTNode {
    public final Class<? extends BaseBstModel> LIZ;
    public final String LIZIZ;
    public Pipeline LIZJ;
    public boolean LIZLLL;
    public boolean LJ;
    public boolean LJFF;
    public boolean LJI;
    public WeakReference<View> LJII;
    public C1F2I LJIIIIZZ;
    public boolean LJIIIZ;
    public int LJIIJ;
    public float LJIIJJI;
    public String LJIIL;
    public final ArrayList<Integer> LJIILIIL;
    public final Lazy LJIILJJIL;
    public final String LJIILL;
    public final String LJIILLIIL;
    public final C1F2B LJIIZILJ;
    public C1F26 LJIJ;
    public final AppLogEmitter LJIJI;
    public final /* synthetic */ C1F2S LJIJJ = new C1F2S();

    public final View LJIILL() {
        WeakReference<View> weakReference = this.LJII;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    public final void LJIIIIZZ() {
        this.LJIIIZ = true;
        ExtKt.LIZJ(this.LIZIZ, AFLambdaS348S0000000_50.get$arr$(23));
    }

    public final Object LIZIZ() {
        if (!this.LIZLLL) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this.LIZIZ);
            sb.append(" is dead,can't do lifecycle callback");
            PipelineExceptionKt.LIZ(StringBuilderCache.release(sb));
        }
        if (this.LIZLLL) {
            return this.LIZIZ;
        }
        return null;
    }

    public final void LJIIJ() {
        ExtKt.LIZJ(this.LIZIZ, AFLambdaS348S0000000_50.get$arr$(24));
        this.LJ = true;
        Iterator it = this.LJIJJ.LIZ.iterator();
        while (it.hasNext()) {
            it.next().getClass();
        }
    }

    public final void LJIIJJI() {
        if (LIZIZ() != null) {
            ExtKt.LIZJ(this.LIZIZ, new ALambdaS854S0100000_23(this, 1));
            Iterator it = this.LJIJJ.LIZ.iterator();
            while (it.hasNext()) {
                it.next().getClass();
            }
        }
    }

    public final void LJIILIIL() {
        if (LIZIZ() != null) {
            ExtKt.LIZJ(this.LIZIZ, AFLambdaS348S0000000_50.get$arr$(25));
            Iterator it = this.LJIJJ.LIZ.iterator();
            while (it.hasNext()) {
                Object next = it.next();
                if (this.LIZJ != null) {
                    next.getClass();
                }
            }
            this.LIZJ = null;
        }
    }

    public final String toString() {
        String strLJ;
        String str;
        View viewLJIILL = LJIILL();
        Integer numValueOf = null;
        if (viewLJIILL != null) {
            strLJ = ExtKt.LJ(viewLJIILL.getId());
            if (strLJ == null) {
                strLJ = viewLJIILL.getClass().getSimpleName();
            }
        } else {
            strLJ = null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BSTNode(pipeline:");
        Pipeline pipeline = this.LIZJ;
        if (pipeline != null) {
            str = pipeline.LJIJJLI;
        } else {
            str = null;
        }
        sb.append(str);
        sb.append(",btm:");
        sb.append(this.LJIILLIIL);
        sb.append(",model:");
        sb.append(this.LIZ.getSimpleName());
        sb.append(',');
        sb.append("view:");
        sb.append(strLJ);
        sb.append(",viewIns:");
        View viewLJIILL2 = LJIILL();
        if (viewLJIILL2 != null) {
            numValueOf = Integer.valueOf(viewLJIILL2.hashCode());
        }
        sb.append(numValueOf);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final void LJII() throws JSONException {
        if (LIZIZ() != null) {
            ExtKt.LIZJ(this.LIZIZ, new ALambdaS854S0100000_23(this, 0));
            if (SettingsManager.LIZJ.LJIIIZ() && this.LJIJ.LIZJ.LIZLLL() == 0.0f && !this.LJI) {
                AppLogEmitter appLogEmitter = this.LJIJI;
                String str = this.LJIILLIIL;
                JSONObject jSONObject = new JSONObject();
                if (this.LJIIL.length() == 0) {
                    jSONObject.put("btm", this.LJIILLIIL);
                } else {
                    jSONObject.put("btm_id", this.LJIIL);
                }
                jSONObject.put("exposure_step", this.LJIIJ);
                String json = GsonProtectorUtils.toJson(com.bytedance.android.bst.impl.ext.ExtKt.LIZIZ, this.LJIILIIL);
                Intrinsics.checkExpressionValueIsNotNull(json, "gson.toJson(this)");
                jSONObject.put("error_list", json);
                jSONObject.put("last_exposure_scale", Float.valueOf(this.LJIIJJI));
                for (Map.Entry<String, Object> entry : this.LJIJ.LIZIZ.getExtraInfo().entrySet()) {
                    if (entry.getValue() != null) {
                        jSONObject.put(entry.getKey(), entry.getValue());
                    }
                }
                appLogEmitter.getClass();
                AppLogEmitter.LIZ(str, "show_product_exposure_temp_bst", jSONObject);
            }
            this.LIZLLL = false;
            Iterator it = this.LJIJJ.LIZ.iterator();
            while (it.hasNext()) {
                it.next().getClass();
            }
        }
    }

    public final void LJIIL(int i) {
        this.LJIIJ = i;
        if (i < 0) {
            Integer num = (Integer) CollectionsKt___CollectionsKt.lastOrNull((List) this.LJIILIIL);
            if (num == null || i != num.intValue()) {
                this.LJIILIIL.add(Integer.valueOf(i));
            }
        }
    }

    public final boolean LIZ(ClickCatchTask clickCatchTask) {
        if (this.LJIJ.LIZJ.LIZIZ().LIZ().length() > 0) {
            if (clickCatchTask.e || (this.LJIJ.LIZJ.LIZIZ().LIZ().length() > 0 && !this.LJIIZILJ.LIZIZ.contains(EventType.INSTANCE.getCLICK()))) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final Map<Object, Object> LIZJ(String str) {
        HashMap map = new HashMap();
        EventType.INSTANCE.getClass();
        if (Intrinsics.areEqual(str, EventType.LIZIZ)) {
            boolean z = this.LJFF;
            Object obj = UtilsKt.LIZ;
            Pair pair = TuplesKt.to("bst_first_show", Integer.valueOf(z ? 1 : 0));
            TransmitHandler transmitHandler = com.bytedance.android.bst.impl.ext.ExtKt.LIZ;
            Object first = pair.getFirst();
            Object second = pair.getSecond();
            if (second != null) {
                map.put(first, second);
            }
        }
        return map;
    }

    public final void LJ(Pipeline pipeline) {
        if (LIZIZ() != null) {
            ExtKt.LIZJ(this.LIZIZ, new ALambdaS838S0100000_7(pipeline, 0));
            this.LIZJ = pipeline;
            Iterator it = this.LJIJJ.LIZ.iterator();
            while (it.hasNext()) {
                it.next().getClass();
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v3, types: [X.1F2I, android.view.View$OnAttachStateChangeListener] */
    public final void LJFF(View view) {
        BtmItem btmItemBuild;
        if (LIZIZ() != null) {
            ExtKt.LIZJ(this.LIZIZ, AFLambdaS348S0000000_50.get$arr$(21));
            this.LJII = new WeakReference<>(view);
            Iterator it = this.LJIJJ.LIZ.iterator();
            while (it.hasNext()) {
                it.next().getClass();
            }
            view.setTag(R.id.cbz, this.LJIILLIIL);
            ?? r1 = new View.OnAttachStateChangeListener() { // from class: X.1F2I
                @Override // android.view.View.OnAttachStateChangeListener
                public final void onViewAttachedToWindow(View view2) {
                }

                @Override // android.view.View.OnAttachStateChangeListener
                public final void onViewDetachedFromWindow(View view2) {
                    BSTNode bSTNode = this.a;
                    if (!bSTNode.LJ) {
                        bSTNode.LJIIJ();
                    }
                }
            };
            if (!ViewCompat.isAttachedToWindow(view) && !this.LJ) {
                LJIIJ();
            }
            view.addOnAttachStateChangeListener(r1);
            this.LJIIIIZZ = r1;
            BtmItemBuilder btmItemBuilder = this.LJIIZILJ.LIZ;
            if (btmItemBuilder == null || (btmItemBuild = btmItemBuilder.build()) == null) {
                BtmItemBuilder btmItemBuilder2 = new BtmItemBuilder(this.LJIILLIIL, Boolean.FALSE);
                btmItemBuilder2.withView(view);
                btmItemBuild = btmItemBuilder2.build();
            }
            this.LJIIL = BtmSDK.INSTANCE.createBtmId(btmItemBuild);
            this.LJIIJ = 0;
        }
    }

    public final void LJIILJJIL(boolean z) {
        if (LIZIZ() != null) {
            ExtKt.LIZJ(this.LIZIZ, AFLambdaS348S0000000_50.get$arr$(26));
            Iterator it = this.LJIJJ.LIZ.iterator();
            while (it.hasNext()) {
                Object next = it.next();
                LJIILL();
                next.getClass();
            }
            View viewLJIILL = LJIILL();
            if (viewLJIILL != null) {
                C1F2I c1f2i = this.LJIIIIZZ;
                TransmitHandler transmitHandler = com.bytedance.android.bst.impl.ext.ExtKt.LIZ;
                if (c1f2i != null) {
                    viewLJIILL.removeOnAttachStateChangeListener(c1f2i);
                }
            }
            this.LJII = null;
            if (!z) {
                ExtKt.LIZJ(this.LIZIZ, AFLambdaS348S0000000_50.get$arr$(27));
            }
        }
    }

    public final void LJI(C1CYQ c1cyq) {
        BtmItem btmItemBuild;
        boolean z;
        ParamsMergeStrategy paramsMergeStrategy;
        ParamsMergeStrategy paramsMergeStrategy2;
        if (LIZIZ() == null) {
            ErrorCodeReportKt.LIZJ(this, c1cyq);
            return;
        }
        ExtKt.LIZJ(this.LIZIZ, AFLambdaS348S0000000_50.get$arr$(22));
        Iterator it = this.LJIJJ.LIZ.iterator();
        while (it.hasNext()) {
            it.next().getClass();
        }
        View viewLJIILL = LJIILL();
        if (viewLJIILL == null) {
            ErrorCodeReportKt.LIZIZ(this, c1cyq);
            return;
        }
        BtmItemBuilder btmItemBuilder = this.LJIIZILJ.LIZ;
        if (btmItemBuilder == null || (btmItemBuild = btmItemBuilder.build()) == null) {
            BtmItemBuilder btmItemBuilder2 = new BtmItemBuilder(this.LJIILLIIL, Boolean.FALSE);
            btmItemBuilder2.withView(viewLJIILL);
            btmItemBuild = btmItemBuilder2.build();
        }
        for (Map.Entry<String, BcmParams> entry : this.LJIIZILJ.LJ.entrySet()) {
            btmItemBuild.getContent().put(entry.getKey(), entry.getValue());
        }
        String strCreateBtmId = BtmSDK.INSTANCE.createBtmId(btmItemBuild);
        Map<Object, Object> mapLIZJ = LIZJ(EventType.INSTANCE.getCLICK());
        ((HashMap) mapLIZJ).put("btm_id", strCreateBtmId);
        ArrayList<BstEventInterceptor> arrayList = this.LJIIZILJ.LIZJ;
        if ((arrayList instanceof Collection) && arrayList.isEmpty()) {
            z = false;
        } else {
            Iterator<BstEventInterceptor> it2 = arrayList.iterator();
            while (it2.hasNext()) {
                if (it2.next().onClick(viewLJIILL, this.LJIJ.LIZIZ, mapLIZJ)) {
                    z = true;
                    break;
                }
            }
            z = false;
        }
        ExtKt.LIZJ(this.LIZIZ, new ALambdaS58S0010000_12(z, 0));
        if (!z) {
            if (c1cyq.LIZJ != null) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                for (Map.Entry<String, Object> entry2 : c1cyq.LIZJ.LIZ.entrySet()) {
                    String key = entry2.getKey();
                    Object value = entry2.getValue();
                    if (value != null) {
                        linkedHashMap.put(key, value);
                    }
                }
                String click = EventType.INSTANCE.getCLICK();
                long j = c1cyq.LIZ;
                C2016407oN c2016407oN = c1cyq.LIZJ;
                if (c2016407oN != null && c2016407oN.LIZIZ) {
                    paramsMergeStrategy2 = ParamsMergeStrategy.MANUAL_INNER_BASE;
                } else {
                    paramsMergeStrategy2 = ParamsMergeStrategy.EXTRA_INNER_BASE;
                }
                LIZLLL(click, j, paramsMergeStrategy2, mapLIZJ, linkedHashMap);
                return;
            }
            String click2 = EventType.INSTANCE.getCLICK();
            long j2 = c1cyq.LIZ;
            C2016407oN c2016407oN2 = c1cyq.LIZJ;
            if (c2016407oN2 != null && c2016407oN2.LIZIZ) {
                paramsMergeStrategy = ParamsMergeStrategy.MANUAL_INNER_BASE;
            } else {
                paramsMergeStrategy = ParamsMergeStrategy.EXTRA_INNER_BASE;
            }
            LIZLLL(click2, j2, paramsMergeStrategy, mapLIZJ, null);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0141  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0154  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x015e  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0134 A[EDGE_INSN: B:61:0x0134->B:47:0x0134 BREAK  A[LOOP:1: B:51:0x0158->B:63:?], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIIZ(com.bytedance.android.bst.impl.results.ExposureComputeResult r14) {
        /*
            Method dump skipped, instructions count: 386
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.bst.impl.boundview.BSTNode.LJIIIZ(com.bytedance.android.bst.impl.results.ExposureComputeResult):void");
    }

    public final void LIZLLL(String str, long j, ParamsMergeStrategy paramsMergeStrategy, Map<Object, ? extends Object> map, Map<Object, ? extends Object> map2) {
        Map<Object, ? extends Object> map3 = map2;
        AppLogEmitter appLogEmitter = this.LJIJI;
        C1F26 c1f26 = this.LJIJ;
        if (map3 == null) {
            map3 = new HashMap<>();
        }
        appLogEmitter.LIZIZ(C1F25.LIZ(str, j, c1f26, paramsMergeStrategy, map, map3, this.LJIIZILJ.LJFF));
    }

    public BSTNode(String str, String str2, C1F2B c1f2b, C1F26 c1f26, AppLogEmitter appLogEmitter) {
        this.LJIILL = str;
        this.LJIILLIIL = str2;
        this.LJIIZILJ = c1f2b;
        this.LJIJ = c1f26;
        this.LJIJI = appLogEmitter;
        Class cls = c1f26.LIZIZ.getClass();
        this.LIZ = cls;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BSTNode_");
        sb.append(str2);
        sb.append('_');
        sb.append(cls.getSimpleName());
        this.LIZIZ = StringBuilderCache.release(sb);
        this.LIZLLL = true;
        this.LJ = true;
        this.LJFF = true;
        this.LJIIJ = -8;
        this.LJIIL = "";
        this.LJIILIIL = new ArrayList<>();
        this.LJIILJJIL = LazyKt__LazyJVMKt.lazy(new ALambdaS881S0100000_50(this, 18));
    }
}
