package com.bytedance.android.ec.hybrid.card.api;

import X.C592370N5c;
import android.content.ComponentCallbacks2;
import android.content.Context;
import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.ec.hybrid.ECHybridExtensionsKt;
import com.bytedance.android.ec.hybrid.card.impl.ECLynxCard;
import com.bytedance.android.ec.hybrid.card.impl.ECLynxLoadType;
import com.bytedance.android.ec.hybrid.list.entity.ECHybridListItemVO;
import com.bytedance.android.ec.hybrid.service.ECAppStateManager;
import com.bytedance.android.shopping.verse.api.IVerseService;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS311S0000000_14;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes7.dex */
public final class ECLynxLoadParam {
    public static final Lazy<IVerseService> LJJIJIIJIL = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(34));
    public final String LIZ;
    public final Context LIZIZ;
    public final ViewGroup LIZJ;
    public final String LIZLLL;
    public final ECLynxSsrParam LJ;
    public final String LJFF;
    public final Lifecycle LJI;
    public final String LJII;
    public final List<String> LJIIIIZZ;
    public final Map<String, Object> LJIIIZ;
    public final Long LJIIJ;
    public final IECLynxCardLifeCycle LJIIJJI;
    public final Map<String, Object> LJIIL;
    public final Map<String, Object> LJIILIIL;
    public final ViewGroup.LayoutParams LJIILJJIL;
    public final Map<String, IDLXBridgeMethod> LJIILL;
    public final Integer LJIILLIIL;
    public final Integer LJIIZILJ;
    public final String LJIJ;
    public final String LJIJI;
    public final Map<String, String> LJIJJ;
    public final C592370N5c LJIJJLI;
    public final String LJIL;
    public final boolean LJJ;
    public final boolean LJJI;
    public final List<Object> LJJIFFI;
    public ECLynxLoadType LJJII;
    public final boolean LJJIII;
    public final ECLynxCard LJJIIJ;
    public final ECHybridListItemVO LJJIIJZLJL;
    public final int LJJIIZ;
    public final Function1<Map<String, ? extends Object>, Unit> LJJIIZI;
    public final ECAppStateManager LJJIJ;
    public Lifecycle LJJIJIIJI;

    public static final class Builder {
        public final Context LIZ;
        public final ViewGroup LIZIZ;
        public final String LIZJ;
        public ECLynxCard LIZLLL;
        public ECHybridListItemVO LJ;
        public String LJFF;
        public String LJI;
        public boolean LJII;
        public Lifecycle LJIIIIZZ;
        public String LJIIIZ;
        public ECLynxSsrParam LJIIJ;
        public List<String> LJIIJJI;
        public Map<String, ? extends Object> LJIIL;
        public Long LJIILIIL;
        public IECLynxCardLifeCycle LJIILJJIL;
        public Map<String, ? extends Object> LJIILL;
        public Map<String, ? extends Object> LJIILLIIL;
        public Map<String, ? extends IDLXBridgeMethod> LJIIZILJ;
        public Map<String, String> LJIJ;
        public String LJIJI;
        public ViewGroup.LayoutParams LJIJJ;
        public Integer LJIJJLI;
        public C592370N5c LJIL;
        public boolean LJJ;
        public Integer LJJI;
        public String LJJIFFI;
        public final String LJJII;
        public final List<Object> LJJIII;
        public Function1<? super Map<String, ? extends Object>, Unit> LJJIIJ;
        public ECAppStateManager LJJIIJZLJL;
        public ECLynxLoadType LJJIIZ;
        public boolean LJJIIZI;
        public int LJJIJ;

        public final ECLynxLoadParam build() {
            return new ECLynxLoadParam(this);
        }

        public final Builder initData(String str) {
            this.LJIIIZ = str;
            return this;
        }

        public final Builder pageLifecycle(Lifecycle lifecycle) {
            this.LJIIIIZZ = lifecycle;
            return this;
        }

        public final Builder rootGlobalProps(Map<String, ? extends Object> map) {
            this.LJIILLIIL = map;
            return this;
        }

        public final void LIZ(Map map) {
            Intrinsics.checkNotNullParameter(map, "map");
            this.LJIJ = map;
        }

        public final Builder appendInitData(Map<String, ? extends Object> appendData) {
            Intrinsics.checkNotNullParameter(appendData, "appendData");
            this.LJIIL = appendData;
            return this;
        }

        public final Builder ecBridgeMap(Map<String, ? extends IDLXBridgeMethod> ecBridgeMap) {
            Intrinsics.checkNotNullParameter(ecBridgeMap, "ecBridgeMap");
            this.LJIIZILJ = ecBridgeMap;
            return this;
        }

        public final Builder ecGlobalProps(Map<String, ? extends Object> ecGlobalProps) {
            Intrinsics.checkNotNullParameter(ecGlobalProps, "ecGlobalProps");
            this.LJIILL = ecGlobalProps;
            return this;
        }

        public final Builder ecLayoutParams(ViewGroup.LayoutParams ecLayoutParams) {
            Intrinsics.checkNotNullParameter(ecLayoutParams, "ecLayoutParams");
            this.LJIJJ = ecLayoutParams;
            return this;
        }

        public final Builder intECLynxSsrParam(ECLynxSsrParam ecLynxSsrParam) {
            Intrinsics.checkNotNullParameter(ecLynxSsrParam, "ecLynxSsrParam");
            this.LJIIJ = ecLynxSsrParam;
            return this;
        }

        public final Builder lifecycle(IECLynxCardLifeCycle lifecycle) {
            Intrinsics.checkNotNullParameter(lifecycle, "lifecycle");
            this.LJIILJJIL = lifecycle;
            return this;
        }

        public final Builder sceneID(String sceneID) {
            Intrinsics.checkNotNullParameter(sceneID, "sceneID");
            this.LJJIFFI = sceneID;
            return this;
        }

        public final Builder setLoadStrategy(ECLynxLoadType strategy) {
            Intrinsics.checkNotNullParameter(strategy, "strategy");
            this.LJJIIZ = strategy;
            return this;
        }

        public final Builder timeoutThreshold(long j) {
            this.LJIILIIL = Long.valueOf(j);
            return this;
        }

        public final Builder addConsumerBehavior(List<? extends Object> list) {
            Intrinsics.checkNotNullParameter(list, "list");
            ((ArrayList) this.LJJIII).addAll(list);
            return this;
        }

        public final Builder pageName(String str) {
            if (str == null || !Boolean.valueOf(!StringsKt__StringsKt.isBlank(str)).booleanValue()) {
                str = null;
            }
            this.LJFF = str;
            return this;
        }

        @Deprecated(message = "this constructor can not pass page's lifecycle, may occur error about lifecycle")
        public Builder(Context context, String schema, ViewGroup parentView) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(schema, "schema");
            Intrinsics.checkNotNullParameter(parentView, "parentView");
            this.LJI = "";
            this.LJJIFFI = "";
            this.LJJII = "";
            this.LJJIII = new ArrayList();
            this.LJJIIZ = ECLynxLoadType.DEFAULT;
            this.LJJIIZI = true;
            this.LJJIJ = -1;
            this.LIZ = context;
            this.LIZJ = schema;
            this.LIZIZ = parentView;
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public Builder(Context context, Lifecycle lifecycle, ViewGroup parentView, String schema) {
            this(context, schema, parentView);
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(parentView, "parentView");
            Intrinsics.checkNotNullParameter(schema, "schema");
            this.LJIIIIZZ = lifecycle;
        }
    }

    public final Lifecycle LIZ() {
        LifecycleOwner lifecycleOwner;
        if (this.LJJIJIIJI == null) {
            Lifecycle lifecycle = this.LJI;
            if (lifecycle == null) {
                ComponentCallbacks2 componentCallbacks2FindActivity = ECHybridExtensionsKt.findActivity(this.LIZIZ);
                lifecycle = null;
                if ((componentCallbacks2FindActivity instanceof LifecycleOwner) && (lifecycleOwner = (LifecycleOwner) componentCallbacks2FindActivity) != null) {
                    lifecycle = lifecycleOwner.getLifecycle();
                }
            }
            this.LJJIJIIJI = lifecycle;
        }
        return this.LJJIJIIJI;
    }

    public ECLynxLoadParam(Builder builder) {
        this.LIZ = builder.LJI;
        this.LIZIZ = builder.LIZ;
        this.LIZJ = builder.LIZIZ;
        String str = builder.LIZJ;
        Lazy<IVerseService> lazy = LJJIJIIJIL;
        if (lazy.getValue() != null) {
            IVerseService value = lazy.getValue();
            if (value != null) {
                value.getMallDebugService();
            }
            str = builder.LIZJ;
        }
        this.LIZLLL = str;
        this.LJ = builder.LJIIJ;
        this.LJFF = builder.LJFF;
        this.LJI = builder.LJIIIIZZ;
        this.LJII = builder.LJIIIZ;
        this.LJIIIIZZ = builder.LJIIJJI;
        this.LJIIIZ = builder.LJIIL;
        this.LJIIJ = builder.LJIILIIL;
        this.LJIIJJI = builder.LJIILJJIL;
        this.LJIIL = builder.LJIILL;
        this.LJIILIIL = builder.LJIILLIIL;
        this.LJIILJJIL = builder.LJIJJ;
        this.LJIILL = builder.LJIIZILJ;
        this.LJIILLIIL = builder.LJIJJLI;
        this.LJIIZILJ = builder.LJJI;
        this.LJIJ = builder.LJJIFFI;
        this.LJIJI = builder.LJJII;
        this.LJIJJ = builder.LJIJ;
        this.LJIJJLI = builder.LJIL;
        this.LJIL = builder.LJIJI;
        this.LJJ = builder.LJII;
        this.LJJI = builder.LJJIIZI;
        this.LJJIFFI = builder.LJJIII;
        this.LJJII = builder.LJJIIZ;
        this.LJJIII = builder.LJJ;
        this.LJJIIJ = builder.LIZLLL;
        this.LJJIIJZLJL = builder.LJ;
        this.LJJIIZ = builder.LJJIJ;
        this.LJJIIZI = builder.LJJIIJ;
        this.LJJIJ = builder.LJJIIJZLJL;
    }
}
