package com.bytedance.android.ecom.arch;

import X.C324730ChQ;
import com.bytedance.android.ecom.arch.slice.ISlice;
import com.bytedance.android.ecom.arch.slice.SlcContext;
import com.bytedance.android.ecom.arch.slice.debug.SlcDebug;
import com.bytedance.android.ecom.arch.slice.slices.SlcBaseViewHolder;
import com.bytedance.android.ecom.arch.slice.slices.SliceTypes;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.JsonObject;
import java.util.HashMap;
import kotlin.jvm.JvmClassMappingKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* loaded from: classes53.dex */
public final class SliceContainer {
    public static final SliceContainer INSTANCE = new SliceContainer();

    public final void registerFallbackParser(Function1<? super JsonObject, ? extends ISlice> function1) {
        SliceTypes.LIZLLL.getClass();
        SliceTypes.LIZJ.add(function1);
    }

    public final <Slice extends ISlice> void registerCustomSlice(final String str, Class<Slice> cls, Function1<? super SlcContext, ? extends SlcBaseViewHolder<Slice>> function1) {
        SliceTypes.LIZLLL.getClass();
        HashMap<String, C324730ChQ<? extends ISlice>> map = SliceTypes.LIZIZ;
        if (map.containsKey(str)) {
            SlcDebug.assertNotPossible(null, new Function0<String>() { // from class: com.bytedance.android.ecom.arch.slice.slices.SliceTypes$registerCustomSlice$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ String invoke() {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("sliceType type:");
                    sb.append(str);
                    sb.append(" 已经注册过了");
                    return StringBuilderCache.release(sb);
                }
            });
        } else {
            map.put(str, new C324730ChQ<>(JvmClassMappingKt.getKotlinClass(cls), function1));
        }
    }
}
