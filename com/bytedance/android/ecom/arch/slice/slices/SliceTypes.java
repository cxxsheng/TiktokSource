package com.bytedance.android.ecom.arch.slice.slices;

import X.C324730ChQ;
import com.bytedance.android.ecom.arch.slice.ISlice;
import com.bytedance.android.ecom.arch.slice.SlcContext;
import com.bytedance.android.ecom.arch.slice.SliceGroup;
import com.bytedance.android.ecom.arch.slice.slices.group.SlcGroupViewHolder;
import com.bytedance.android.ecom.arch.slice.slices.template.SlcTemplateViewHolder;
import com.bytedance.android.ecom.arch.slice.slices.template.TemplateSlice;
import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes53.dex */
public final class SliceTypes {
    public static final SliceTypes LIZLLL = new SliceTypes();
    public static final Map<String, C324730ChQ<? extends ISlice>> LIZ = MapsKt__MapsKt.hashMapOf(TuplesKt.to("Group", new C324730ChQ(Reflection.getOrCreateKotlinClass(SliceGroup.class), (SliceTypes$SliceMap$1) new Function1<SlcContext, SlcGroupViewHolder>() { // from class: com.bytedance.android.ecom.arch.slice.slices.SliceTypes$SliceMap$1
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ SlcGroupViewHolder invoke(SlcContext slcContext) {
            return new SlcGroupViewHolder(slcContext);
        }
    })), TuplesKt.to("Template", new C324730ChQ(Reflection.getOrCreateKotlinClass(TemplateSlice.class), (SliceTypes$SliceMap$2) new Function1<SlcContext, SlcTemplateViewHolder>() { // from class: com.bytedance.android.ecom.arch.slice.slices.SliceTypes$SliceMap$2
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ SlcTemplateViewHolder invoke(SlcContext slcContext) {
            return new SlcTemplateViewHolder(slcContext);
        }
    })));
    public static final HashMap<String, C324730ChQ<? extends ISlice>> LIZIZ = new HashMap<>();
    public static final ArrayList<Function1<JsonObject, ISlice>> LIZJ = new ArrayList<>();
}
