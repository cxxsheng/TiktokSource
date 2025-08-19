package X;

import com.bytedance.tools.kcp.spongepreference.runtime.Preference;
import com.bytedance.tools.kcp.spongepreference.runtime.SpongePreferenceManager;
import kotlin.jvm.internal.MutablePropertyReference0Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlin.reflect.TypesJVMKt;

/* renamed from: X.0suq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1649450suq {
    public static final /* synthetic */ KProperty<Object>[] LIZ;
    public static final Preference LIZIZ;

    static {
        MutablePropertyReference0Impl mutablePropertyReference0Impl = new MutablePropertyReference0Impl(C1649450suq.class, "LIVE_VIP_EMOJI_CACHE_FILE_NAME", "getLIVE_VIP_EMOJI_CACHE_FILE_NAME()Ljava/lang/String;", 1);
        Reflection.mutableProperty0(mutablePropertyReference0Impl);
        LIZ = new KProperty[]{mutablePropertyReference0Impl};
        LIZIZ = SpongePreferenceManager.getFactory().LIZ("live_vip_emoji_cache_file_name", "liveVipEmojiTemplateCache.png_0", TypesJVMKt.getJavaType(Reflection.typeOf(String.class)));
    }
}
