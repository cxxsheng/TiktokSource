package X;

import Y.AConsumerS97S0100000_9;
import Y.AOSubscribeS49S1200000_9;
import android.app.Application;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.effectplatform.EffectPlatformExtension;
import com.ss.android.ugc.aweme.shortvideo.model.LivePhotoModel;
import com.ss.android.ugc.effectmanager.EffectConfiguration;
import com.ss.android.ugc.effectmanager.common.model.UrlModel;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.ugc.effectplatform.EffectConfig;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.io.FilesKt__FileTreeWalkKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS232S0300000_9;
import kotlin.jvm.internal.ALambdaS35S1400000_9;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Glv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C429440Glv {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZLLL(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        C1G59.LJIILJJIL(C1DWT.LIZIZ, "EffectLoadHelper", msg);
    }

    public static String LIZIZ(C0GU1 effectPlatform) {
        String str;
        EffectConfig effectConfig;
        Intrinsics.checkNotNullParameter(effectPlatform, "effectPlatform");
        StringBuilder sb = StringBuilderCache.get();
        EffectConfiguration effectConfiguration = effectPlatform.getEffectConfiguration();
        if (effectConfiguration != null && (effectConfig = effectConfiguration.getEffectConfig()) != null) {
            str = effectConfig.LJIIIZ;
        } else {
            str = null;
        }
        sb.append(str);
        sb.append(File.separator);
        sb.append("live_photo_change_effect");
        return StringBuilderCache.release(sb);
    }

    public static boolean LIZJ(String path) {
        Intrinsics.checkNotNullParameter(path, "path");
        if (path.length() == 0) {
            return false;
        }
        File file = new File(path);
        if (!file.exists() || !file.isDirectory()) {
            return false;
        }
        Iterator<File> it = FilesKt__FileTreeWalkKt.walkTopDown(file).iterator();
        int i = 0;
        while (it.hasNext()) {
            File next = it.next();
            if (next.isFile() && next.length() > 0) {
                i++;
            }
        }
        if (i == 16) {
            return true;
        }
        return false;
    }

    public static void LIZ(LivePhotoModel effectModel, Function1 success, Function0 fail) {
        boolean z;
        Effect effect;
        Intrinsics.checkNotNullParameter(effectModel, "effectModel");
        Intrinsics.checkNotNullParameter(success, "success");
        Intrinsics.checkNotNullParameter(fail, "fail");
        if (effectModel.getEffect() != null) {
            z = true;
        } else {
            z = false;
        }
        if (z && (effect = effectModel.getEffect()) != null && effect.getUnzipPath() != null) {
            LIZLLL("load from cache");
            success.invoke(effectModel.getEffect());
            return;
        }
        Application applicationLIZIZ = C2268221DjV.LIZIZ();
        Intrinsics.checkNotNullExpressionValue(applicationLIZIZ, "getApplication(...)");
        C0GU1 c0gu1LIZIZ = EffectPlatformExtension.LIZIZ(applicationLIZIZ, true, null);
        C691240QxD.LIZ();
        if (!Intrinsics.areEqual("67711367", "67711367")) {
            C691240QxD.LIZ();
            if (!Intrinsics.areEqual("67711365", "67711367")) {
                LIZLLL("start download");
                c0gu1LIZIZ.LIZJ(CollectionsKt__CollectionsJVMKt.listOf("67711367"), true, null, new C429430Glu(fail, effectModel, success));
                return;
            }
        }
        String strLIZIZ = LIZIZ(c0gu1LIZIZ);
        Effect effect2 = new Effect("", new ArrayList(), null, "", "", "", new UrlModel(new ArrayList(), null, null, null), new UrlModel(new ArrayList(), null, null, null), new UrlModel(new ArrayList(), null, null, null), new UrlModel(new ArrayList(), null, null, null), 0, new ArrayList(), null, new ArrayList(), "", null, new ArrayList(), null, 0, 0, "", "", "", "", null, null, "", "", "", false, "", false, "", null, 0L, "", null, 0L, null, null, null, "", "", false, "", "", null, "0.0.10.15", null, null, null, null, null, null, null, null, -1, -1L, null, -1L, new UrlModel(new ArrayList(), null, null, null), null, 0L, null, null, 0L, 0, 0L, false, "", null);
        effect2.setEffect_id("67711367");
        effect2.setUnzipPath(strLIZIZ);
        Observable.create(new AOSubscribeS49S1200000_9(effectModel, strLIZIZ, effect2, 4)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS97S0100000_9((Function1) new ALambdaS232S0300000_9(effectModel, (LivePhotoModel) effect2, (Effect) success, (Function1<? super Effect, Unit>) 43), 56), new AConsumerS97S0100000_9((Function1) new ALambdaS893S0100000_9(new ALambdaS35S1400000_9(c0gu1LIZIZ, (C0GU1) "67711367", (String) success, (Function1<? super Effect, Unit>) fail, (Function0<Unit>) effectModel, (LivePhotoModel) 3), (Function0<Unit>) 543), 56));
    }
}
