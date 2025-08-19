package com.bytedance.android.anya;

import X.AbstractC1652270szO;
import X.AbstractC21112717cw;
import X.AbstractC21117617dj;
import X.C21116717da;
import X.C21117417dh;
import X.C21117517di;
import X.C21117817dl;
import X.InterfaceC21102317bG;
import X.InterfaceC21118117do;
import X.InterfaceC21118317dq;
import X.InterfaceC21118517ds;
import X.InterfaceC21118617dt;
import X.InterfaceC21118717du;
import X.InterfaceC21120717eE;
import com.bytedance.android.anya.MVIState;
import com.bytedance.android.anya.internal.SubStatePropertyImpl;
import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.mipush.sdk.Constants;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Deprecated;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS402S0000000_43;
import kotlin.jvm.internal.ALambdaS927S0100000_43;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.text.StringsKt__IndentKt;

/* loaded from: classes39.dex */
public abstract class MVIState<STATE extends MVIState<STATE>> {
    public volatile Function0<Unit> notifyParentNodeChange;
    public final InterfaceC21118717du<STATE> dynamicStates = (InterfaceC21118717du<STATE>) new InterfaceC21118717du<STATE>() { // from class: X.17dc
        {
            new LinkedHashMap();
        }
    };
    public final LinkedHashMap<String, AbstractC21117617dj<?, ?>> properties = new LinkedHashMap<>();
    public final Set<AbstractC21117617dj<?, ?>> modifiedProperties = new LinkedHashSet();
    public volatile int maxVersion = -1;
    public final Function1<AbstractC21117617dj<STATE, ?>, Unit> propertyAddedCallback = new ALambdaS927S0100000_43(this, 10);
    public final Function1<AbstractC21117617dj<STATE, ?>, Unit> propertyChangeCallback = new ALambdaS927S0100000_43(this, 11);

    public static /* synthetic */ void maxVersion$annotations() {
    }

    public static /* synthetic */ void modifiedProperties$annotations() {
    }

    public static /* synthetic */ void notifyParentNodeChange$annotations() {
    }

    public static /* synthetic */ void properties$annotations() {
    }

    public static /* synthetic */ void propertyAddedCallback$annotations() {
    }

    public static /* synthetic */ void propertyChangeCallback$annotations() {
    }

    public final void clearModifyState$runtime_release() {
        Iterator<T> it = this.modifiedProperties.iterator();
        while (it.hasNext()) {
            AbstractC21117617dj abstractC21117617dj = (AbstractC21117617dj) it.next();
            abstractC21117617dj.c = 0;
            if (abstractC21117617dj instanceof SubStatePropertyImpl) {
                ((MVIState) abstractC21117617dj.LIZJ()).clearModifyState$runtime_release();
            }
        }
        this.modifiedProperties.clear();
        this.maxVersion = 0;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("{\n            |\"type\": \"");
        sb.append(Reflection.getOrCreateKotlinClass(getClass()).getQualifiedName());
        sb.append("\", \n            |\"properties\": [");
        Collection<AbstractC21117617dj<?, ?>> collectionValues = this.properties.values();
        Intrinsics.checkExpressionValueIsNotNull(collectionValues, "properties.values");
        sb.append(CollectionsKt___CollectionsKt.joinToString$default(collectionValues, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, AFLambdaS402S0000000_43.get$arr$(4), 30, null));
        sb.append("], \n            |\"modified\": [");
        sb.append(CollectionsKt___CollectionsKt.joinToString$default(this.modifiedProperties, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, AFLambdaS402S0000000_43.get$arr$(5), 30, null));
        sb.append("]\n            | } ");
        return StringsKt__IndentKt.trimMargin$default(StringBuilderCache.release(sb), null, 1, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final InterfaceC21102317bG toBusinessStateImpl(AbstractC1652270szO<?, ?> abstractC1652270szO) {
        return toBusinessState(abstractC1652270szO);
    }

    public final <T> InterfaceC21118317dq<STATE, T, InterfaceC21118517ds<STATE, T>> property(T t2) {
        return new C21116717da(new C21117417dh(t2, this.propertyChangeCallback, this.propertyAddedCallback));
    }

    public final <T> C21117417dh<STATE, T> simplePropertyImpl(T t2) {
        return new C21117417dh<>(t2, this.propertyChangeCallback, this.propertyAddedCallback);
    }

    public final /* synthetic */ <T extends MVIState<T>> InterfaceC21118317dq<STATE, InterfaceC21120717eE<T>, InterfaceC21118117do<STATE, T>> stateList(List<? extends T> list) {
        return new C21116717da(new C21117817dl(list, this.propertyChangeCallback, this.propertyAddedCallback));
    }

    public final <T extends MVIState<T>> C21117817dl<STATE, T> stateListImpl(List<? extends T> list) {
        return new C21117817dl<>(list, this.propertyChangeCallback, this.propertyAddedCallback);
    }

    @Deprecated(message = "try data layer instead.")
    public InterfaceC21102317bG toBusinessState(AbstractC1652270szO<STATE, ?> abstractC1652270szO) {
        "Not implemented!".toString();
        throw new IllegalStateException("Not implemented!");
    }

    public final /* synthetic */ <T extends AbstractC21112717cw<T>> InterfaceC21118317dq<STATE, T, Object> reflexState(T t2) {
        Intrinsics.reifiedOperationMarker(4, "T");
        return new C21116717da(new C21117517di(AbstractC21112717cw.class, t2, this.propertyChangeCallback, this.propertyAddedCallback));
    }

    public final /* synthetic */ <T extends MVIState<T>> InterfaceC21118317dq<STATE, T, InterfaceC21118617dt<STATE, T>> subState(T t2) {
        Intrinsics.reifiedOperationMarker(4, "T");
        return new C21116717da(new SubStatePropertyImpl(MVIState.class, t2, this.propertyChangeCallback, this.propertyAddedCallback));
    }

    public final <T extends AbstractC21112717cw<T>> C21117517di<STATE, T> reflexStateImpl(Class<T> cls, T t2) {
        return new C21117517di<>(cls, t2, this.propertyChangeCallback, this.propertyAddedCallback);
    }

    public final <T extends MVIState<?>> SubStatePropertyImpl<STATE, T> subStateImpl(Class<T> cls, T t2) {
        return new SubStatePropertyImpl<>(cls, t2, this.propertyChangeCallback, this.propertyAddedCallback);
    }
}
