package X;

import com.bytedance.android.anya.BaseMVIView;
import com.bytedance.android.anya.BaseMVIViewModel;
import com.bytedance.android.anya.MVIState;
import com.bytedance.android.anya.internal.MVIBindingImpl;
import com.bytedance.android.livesdk.gift.framework.base.GiftMVITraceListener;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.common.reflect.TypeToken;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Objects;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17d6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public abstract class AbstractC21113717d6 {
    public abstract Collection<BaseMVIViewModel<?, ?>> LIZJ();

    public abstract <STATE extends MVIState<?>, ACTION extends InterfaceC289520BGh> BaseMVIViewModel<STATE, ACTION> LIZLLL(Class<? extends BaseMVIViewModel<STATE, ACTION>> cls);

    public final <ACTION extends InterfaceC289520BGh> void LIZ(ACTION action) {
        Iterator<T> it = LIZJ().iterator();
        while (it.hasNext()) {
            BaseMVIViewModel baseMVIViewModel = (BaseMVIViewModel) it.next();
            if (!(baseMVIViewModel instanceof InterfaceC21107017c1)) {
                final Class<?> cls = baseMVIViewModel.getClass();
                final Class<?> cls2 = action.getClass();
                Object obj = new Object(cls, cls2) { // from class: X.0UX2
                    public final Class<? extends BaseMVIViewModel<?, ?>> LIZ;
                    public final Class<? extends InterfaceC289520BGh> LIZIZ;

                    public final Object[] LIZ() {
                        return new Object[]{this.LIZ, this.LIZIZ};
                    }

                    public final boolean equals(Object obj2) {
                        if (this == obj2) {
                            return true;
                        }
                        if (obj2 instanceof C0UX2) {
                            return CheckNpe.checkEqual(((C0UX2) obj2).LIZ(), LIZ());
                        }
                        return false;
                    }

                    public final int hashCode() {
                        return Objects.hash(LIZ());
                    }

                    public final String toString() {
                        return CheckNpe.toStringFormat("ActionTypeMatcher$CacheEntry:%s,%s", LIZ());
                    }

                    {
                        this.LIZ = cls;
                        this.LIZIZ = cls2;
                    }
                };
                LinkedHashMap linkedHashMap = (LinkedHashMap) C0UX1.LIZ;
                Object objValueOf = linkedHashMap.get(obj);
                if (objValueOf == null) {
                    LinkedHashMap linkedHashMap2 = (LinkedHashMap) C0UX1.LIZIZ;
                    Object rawType = linkedHashMap2.get(cls);
                    if (rawType == null) {
                        TypeToken<?> typeTokenResolveType = TypeToken.of((Class) cls).getSupertype(BaseMVIViewModel.class).resolveType(BaseMVIViewModel.class.getTypeParameters()[1]);
                        Intrinsics.checkExpressionValueIsNotNull(typeTokenResolveType, "TypeToken.of(vmType)\n   …s.java.typeParameters[1])");
                        rawType = typeTokenResolveType.getRawType();
                        Intrinsics.checkExpressionValueIsNotNull(rawType, "TypeToken.of(vmType)\n   …\n                .rawType");
                        linkedHashMap2.put(cls, rawType);
                    }
                    objValueOf = Boolean.valueOf(((Class) rawType).isAssignableFrom(cls2));
                    linkedHashMap.put(obj, objValueOf);
                }
                if (((Boolean) objValueOf).booleanValue()) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("broadcastAction ");
                    sb.append(action);
                    String strRelease = StringBuilderCache.release(sb);
                    InterfaceC21115717dQ interfaceC21115717dQ = C21112317cs.LIZ;
                    if (interfaceC21115717dQ != null) {
                        interfaceC21115717dQ.logW("ttlive_anya", strRelease);
                    }
                    baseMVIViewModel.LJIIZILJ(action);
                }
            }
        }
    }

    public final MVIBindingImpl LIZIZ(BaseMVIView baseMVIView, Class cls) {
        BaseMVIViewModel baseMVIViewModelLIZLLL = LIZLLL(cls);
        if (baseMVIViewModelLIZLLL != null) {
            MVIBindingImpl mVIBindingImpl = new MVIBindingImpl(baseMVIView, baseMVIViewModelLIZLLL);
            Set<T> set = C1642470sja.LIZIZ.LIZ;
            ArrayList arrayList = new ArrayList();
            Iterator it = set.iterator();
            while (it.hasNext()) {
                GiftMVITraceListener giftMVITraceListenerLIZ = ((InterfaceC21115517dO) it.next()).LIZ(this, mVIBindingImpl);
                if (giftMVITraceListenerLIZ != null) {
                    arrayList.add(giftMVITraceListenerLIZ);
                }
            }
            mVIBindingImpl.LIZLLL = new C21113917d8(baseMVIViewModelLIZLLL, arrayList);
            return mVIBindingImpl;
        }
        return null;
    }
}
