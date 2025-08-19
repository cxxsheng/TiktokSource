package X;

import com.bytedance.android.xr.business.effect.data.XrEffectResourceManager;
import com.bytedance.common.utility.Logger;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.effectmanager.common.task.ExceptionResult;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectChannelListener;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.effectmanager.effect.model.EffectCategoryResponse;
import com.ss.android.ugc.effectmanager.effect.model.EffectChannelResponse;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0G1N, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C0G1N implements IFetchEffectChannelListener {
    @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectChannelListener
    public final void onFail(ExceptionResult exceptionResult) {
        Integer numValueOf;
        XrEffectResourceManager.LIZJ.getClass();
        String str = XrEffectResourceManager.LIZLLL;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onStickerLoaded onFail error: ");
        String msg = null;
        if (exceptionResult != null) {
            numValueOf = Integer.valueOf(exceptionResult.getErrorCode());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        sb.append(' ');
        if (exceptionResult != null) {
            msg = exceptionResult.getMsg();
        }
        sb.append(msg);
        Logger.e(str, StringBuilderCache.release(sb));
    }

    @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
    public final void onSuccess(EffectChannelResponse effectChannelResponse) {
        Integer numValueOf;
        List<EffectCategoryResponse> categoryResponseList;
        List<Effect> allCategoryEffects;
        EffectChannelResponse effectChannelResponse2 = effectChannelResponse;
        XrEffectResourceManager.LIZJ.getClass();
        String str = XrEffectResourceManager.LIZLLL;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onStickerLoaded onSuccess sticker size= ");
        if (effectChannelResponse2 != null && (allCategoryEffects = effectChannelResponse2.getAllCategoryEffects()) != null) {
            numValueOf = Integer.valueOf(allCategoryEffects.size());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        Logger.d(str, StringBuilderCache.release(sb));
        if (effectChannelResponse2 != null && (categoryResponseList = effectChannelResponse2.getCategoryResponseList()) != null) {
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(categoryResponseList, 10));
            for (EffectCategoryResponse effectCategoryResponse : categoryResponseList) {
                List<Effect> totalEffects = effectCategoryResponse.getTotalEffects();
                ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(totalEffects, 10));
                for (final Effect effect : totalEffects) {
                    Object obj = new Object(effect) { // from class: X.0FlL
                        public final Effect LIZ;
                        public final int LIZIZ;

                        public final int hashCode() {
                            return this.LIZ.hashCode();
                        }

                        public final String toString() {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("StatusEffectModel(effect=");
                            sb2.append(this.LIZ);
                            sb2.append(", status=");
                            sb2.append(this.LIZIZ);
                            sb2.append(')');
                            return StringBuilderCache.release(sb2);
                        }

                        {
                            Intrinsics.checkNotNullParameter(effect, "effect");
                            this.LIZ = effect;
                            this.LIZIZ = 0;
                        }

                        public final boolean equals(Object obj2) {
                            Class<?> cls;
                            if (this == obj2) {
                                return true;
                            }
                            if (obj2 != null) {
                                cls = obj2.getClass();
                            } else {
                                cls = null;
                            }
                            if (!Intrinsics.areEqual(C403600FlL.class, cls)) {
                                return false;
                            }
                            Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type com.bytedance.android.xr.business.effect.data.StatusEffectModel");
                            if (Intrinsics.areEqual(this.LIZ, ((C403600FlL) obj2).LIZ)) {
                                return true;
                            }
                            return false;
                        }
                    };
                    effectCategoryResponse.getName();
                    arrayList2.add(obj);
                }
                final List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList2);
                final String name = effectCategoryResponse.getName();
                final String key = effectCategoryResponse.getKey();
                arrayList.add(new Object(name, key, mutableList) { // from class: X.0G1O
                    public final String LIZ;
                    public final String LIZIZ;
                    public final List<C403600FlL> LIZJ;

                    public final int hashCode() {
                        return (this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode();
                    }

                    public final boolean equals(Object obj2) {
                        Class<?> cls;
                        if (this == obj2) {
                            return true;
                        }
                        if (obj2 != null) {
                            cls = obj2.getClass();
                        } else {
                            cls = null;
                        }
                        if (!Intrinsics.areEqual(C0G1O.class, cls)) {
                            return false;
                        }
                        Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type com.bytedance.android.xr.business.effect.data.PanelCategoryModel");
                        C0G1O c0g1o = (C0G1O) obj2;
                        if (Intrinsics.areEqual(this.LIZ, c0g1o.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0g1o.LIZIZ)) {
                            return true;
                        }
                        return false;
                    }

                    {
                        Intrinsics.checkNotNullParameter(name, "category");
                        Intrinsics.checkNotNullParameter(key, "key");
                        Intrinsics.checkNotNullParameter(mutableList, "mutableList");
                        this.LIZ = name;
                        this.LIZIZ = key;
                        this.LIZJ = mutableList;
                    }
                });
            }
            new ArrayList().addAll(arrayList);
            throw null;
        }
    }
}
