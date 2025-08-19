package com.bytedance.android.btm.impl.page.lifecycle.layer1_inner;

import X.C1F0T;
import X.C2303321Ez1;
import X.InterfaceC2303931F0a;
import android.app.Activity;
import com.bytedance.android.btm.api.inner.ALogger;
import com.bytedance.android.btm.api.inner.IMonitor;
import com.bytedance.android.btm.impl.monitor.BtmMonitor;
import com.bytedance.android.btm.impl.page.PageWoods;
import com.bytedance.android.btm.impl.page.lifecycle.ResumeFuncOrigin;
import com.bytedance.android.btm.impl.page.lifecycle.layer2.FilterDispatcher;
import com.bytedance.android.btm.impl.setting.BtmSetting;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Set;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS347S0000000_49;
import kotlin.jvm.internal.ALambdaS55S0010000_4;
import kotlin.jvm.internal.ALambdaS881S0100000_50;
import kotlin.jvm.internal.ALambdaS976S0100000_39;
import kotlin.jvm.internal.Ref;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes47.dex */
public final class BackActivityResumer extends BaseBackResumer {
    public static final String LJ;
    public static final BackActivityResumer LJFF = new BackActivityResumer();

    public BackActivityResumer() {
        super(ResumeFuncOrigin.BackActivity, 1027, 1024);
    }

    static {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BackActivityResumer_");
        sb.append("tryResumePageWhenPaused");
        LJ = StringBuilderCache.release(sb);
    }

    public static void LJIIJ(final Activity activity) {
        Object objLIZ;
        if (BtmSetting.LIZLLL.LIZIZ().LIZIZ().LJJII() != 1) {
            return;
        }
        final Set<Activity> setLJJIJIIJI = C2303321Ez1.LIZIZ().LJJIJIIJI();
        final int size = setLJJIJIIJI.size();
        if (size == 1) {
            final boolean zIsFinishing = activity.isFinishing();
            ALogger aLogger = ALogger.INSTANCE;
            String str = LJ;
            aLogger.btmLayer1(str, false, new ALambdaS55S0010000_4(zIsFinishing, 0));
            C1F0T c1f0tLIZ = PageWoods.LIZ(CollectionsKt___CollectionsKt.last(setLJJIJIIJI));
            if (c1f0tLIZ != null) {
                InterfaceC2303931F0a interfaceC2303931F0aLJIIL = c1f0tLIZ.LJIIL(c1f0tLIZ.e);
                if (interfaceC2303931F0aLJIIL != null && (objLIZ = interfaceC2303931F0aLJIIL.LIZ()) != null) {
                    String str2 = FilterDispatcher.LIZ;
                    if (FilterDispatcher.LJ(objLIZ, LJFF.LIZIZ) == null) {
                        aLogger.btmLayer1(str, false, AFLambdaS347S0000000_49.get$arr$(8));
                        return;
                    }
                }
                final String name = activity.getClass().getName();
                final String name2 = CollectionsKt___CollectionsKt.last(setLJJIJIIJI).getClass().getName();
                Lazy lazy = BtmMonitor.LIZ;
                BtmMonitor.LJ(1043, null, null, null, new Function1<JSONObject, Unit>() { // from class: com.bytedance.android.btm.impl.page.lifecycle.layer1_inner.BackActivityResumer$tryResumePageWhenPaused$$inlined$let$lambda$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(JSONObject jSONObject) throws JSONException {
                        JSONObject jSONObject2 = jSONObject;
                        jSONObject2.put("activity_class_name", name);
                        jSONObject2.put("top_activity_class_name", name2);
                        jSONObject2.put("type", "try_failed");
                        jSONObject2.put("isFinishing", zIsFinishing);
                        return Unit.INSTANCE;
                    }
                }, new ALambdaS976S0100000_39(c1f0tLIZ, 0), 62);
                return;
            }
            return;
        }
        if (size <= 1) {
            return;
        }
        final String name3 = activity.getClass().getName();
        IMonitor.DefaultImpls.monitor$default(BtmMonitor.LIZJ, 1043, null, null, null, false, new Function1<JSONObject, Unit>() { // from class: com.bytedance.android.btm.impl.page.lifecycle.layer1_inner.BackActivityResumer$tryResumePageWhenPaused$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(JSONObject jSONObject) throws JSONException {
                JSONObject jSONObject2 = jSONObject;
                jSONObject2.put("activity_class_name", name3);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("size=");
                sb.append(size);
                jSONObject2.put("type", StringBuilderCache.release(sb));
                return Unit.INSTANCE;
            }
        }, 30, null);
    }

    @Override // com.bytedance.android.btm.impl.page.lifecycle.layer1_inner.BaseBackResumer
    public final void LJ(Activity activity, C1F0T c1f0t) {
        if (BtmSetting.LIZLLL.LIZIZ().LIZIZ().LJIILIIL() == 1) {
            super.LJ(activity, c1f0t);
            return;
        }
        if (LJII(activity, c1f0t) || LJIIIZ(activity, c1f0t)) {
            return;
        }
        ALogger aLogger = ALogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BaseBackResumer_");
        sb.append("tryResumeTopOrPrePages");
        aLogger.btmLayer1(StringBuilderCache.release(sb), false, new ALambdaS881S0100000_50((BaseBackResumer) this, 47));
        InterfaceC2303931F0a interfaceC2303931F0aLJIIL = c1f0t.LJIIL(c1f0t.e);
        final Ref.IntRef intRef = new Ref.IntRef();
        intRef.element = 0;
        while (interfaceC2303931F0aLJIIL != null && intRef.element < 5) {
            Object objLIZ = interfaceC2303931F0aLJIIL.LIZ();
            if (objLIZ != null) {
                String str = FilterDispatcher.LIZ;
                if (FilterDispatcher.LJ(objLIZ, this.LIZIZ) == null) {
                    ALogger aLogger2 = ALogger.INSTANCE;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("BaseBackResumer_");
                    sb2.append("tryResumeTopOrPrePages");
                    aLogger2.btmLayer1(StringBuilderCache.release(sb2), false, new Function0<String>() { // from class: com.bytedance.android.btm.impl.page.lifecycle.layer1_inner.BaseBackResumer$tryResumeTopOrPrePages$2
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public /* bridge */ /* synthetic */ String invoke() {
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("resumed ");
                            sb3.append(intRef.element);
                            return StringBuilderCache.release(sb3);
                        }
                    });
                    return;
                }
            }
            interfaceC2303931F0aLJIIL = interfaceC2303931F0aLJIIL.LIZLLL();
            intRef.element++;
        }
        LIZJ(activity, "");
    }
}
