package X;

import com.bytedance.frameworks.baselib.network.http.retrofit.converter.gson.GsonConverterFactory;
import com.google.gson.GsonBuilder;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.im.bullet.bean.EnumTypeAdapterFactory;
import com.ss.android.ugc.aweme.im.business.chat.feature.petai.PetAIApi;
import com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory.model.ExtraMapTypeAdapterFactory;
import com.ss.android.ugc.aweme.im.sdk.utils.Constants;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vQO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1745890vQO {
    public static final /* synthetic */ C1745890vQO LIZ = new C1745890vQO();

    public static PetAIApi LIZ() {
        C15AS network = PlatformAbility.LIZIZ.getNetwork();
        String API_HOST = Constants.LIZ;
        Intrinsics.checkNotNullExpressionValue(API_HOST, "API_HOST");
        GsonBuilder gsonBuilder = new GsonBuilder();
        gsonBuilder.registerTypeAdapterFactory(new EnumTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new ExtraMapTypeAdapterFactory());
        return (PetAIApi) network.LIZLLL(PetAIApi.class, API_HOST, new C2248401Csd(null, CollectionsKt__CollectionsJVMKt.listOf(GsonConverterFactory.create(gsonBuilder.create())), 15));
    }
}
