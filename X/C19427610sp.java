package X;

import android.view.View;
import com.bytedance.ies.bullet.kit.resourceloader.ResourceLoader;
import com.bytedance.ies.bullet.kit.resourceloader.ResourceLoaderService;
import com.bytedance.ies.bullet.service.base.resourceloader.config.TaskConfig;
import com.bytedance.lighten.core.listener.DummyImageLoadListener;
import com.bytedance.memoryx.StringBuilderCache;
import java.lang.reflect.Type;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS250S0300000_27;
import kotlin.jvm.internal.ALambdaS885S0100000_1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10sp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19427610sp {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZ(String filename) {
        Intrinsics.checkNotNullParameter(filename, "filename");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("profile");
        sb.append('/');
        sb.append(filename);
        String strRelease = StringBuilderCache.release(sb);
        C1FRZ.LIZ.getClass();
        return C1FRZ.LIZIZ("aweme_profile_res", strRelease, "");
    }

    public static void LIZLLL(String filename, DummyImageLoadListener listener) {
        Intrinsics.checkNotNullParameter(filename, "filename");
        Intrinsics.checkNotNullParameter(listener, "listener");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("profile");
        sb.append('/');
        sb.append(filename);
        C1FRZ.LIZLLL(C1FRZ.LIZ, "aweme_profile_res", StringBuilderCache.release(sb), listener);
    }

    public static void LIZJ(View view, String folder, String filename) {
        Intrinsics.checkNotNullParameter(folder, "folder");
        Intrinsics.checkNotNullParameter(filename, "filename");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(folder);
        sb.append('/');
        sb.append(filename);
        C1FRZ.LJ(C1FRZ.LIZ, "aweme_profile_res", StringBuilderCache.release(sb), view, true);
    }

    public static void LIZIZ(Type type, Class clazz, Function1 reject, Function1 callback) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        Intrinsics.checkNotNullParameter(reject, "reject");
        Intrinsics.checkNotNullParameter(callback, "callback");
        ResourceLoaderService resourceLoaderServiceWith = ResourceLoader.INSTANCE.with("default_bid", "default_bid");
        C1FRZ.LIZ.getClass();
        String strLIZIZ = C1FRZ.LIZIZ("profile_city_list", "profile/location_aweme_with_id_v2.json", "");
        TaskConfig taskConfig = new TaskConfig("");
        taskConfig.setChannel("profile_city_list");
        taskConfig.setBundle("profile/location_aweme_with_id_v2.json");
        taskConfig.setLoadRetryTimes(1);
        taskConfig.setDynamic(1);
        resourceLoaderServiceWith.loadAsync(strLIZIZ, taskConfig, new ALambdaS250S0300000_27(callback, (Function1<? super List<Object>, Unit>) type, (Type) reject, (Function1<? super Throwable, Unit>) 7), new ALambdaS885S0100000_1(reject, (Function1<? super Boolean, Unit>) 251));
    }
}
