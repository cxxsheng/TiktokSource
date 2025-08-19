package X;

import O.O;
import X.C0T36;
import X.C1371370lgK;
import X.C1371380lgL;
import Y.AConsumerS116S0100000_29;
import android.graphics.Typeface;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonSyntaxException;
import com.ss.android.ugc.aweme.editSticker.text.font.ThreadSafeLinkedHashMap;
import com.ss.android.ugc.effectmanager.common.utils.MD5Utils;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.tools.CukaieManifest;
import com.ss.android.ugc.tools.utils.FileUtils;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.io.File;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.ALambdaS107S0400000_29;
import kotlin.jvm.internal.ALambdaS303S0300000_29;
import kotlin.jvm.internal.ALambdaS533S0200000_8;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.0lgK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1371370lgK {
    public static final void LIZLLL(Function0<Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        if (C0T36.LJIIIIZZ().LJIILIIL()) {
            block.invoke();
        }
    }

    public static final C1371380lgL LJIIIIZZ(Effect effect) {
        Intrinsics.checkNotNullParameter(effect, "<this>");
        try {
            C1371380lgL c1371380lgL = (C1371380lgL) GsonProtectorUtils.fromJson(CukaieManifest.LJ(), effect.getExtra(), C1371380lgL.class);
            if (c1371380lgL != null) {
                c1371380lgL.LJIILIIL = effect;
                LJ(c1371380lgL);
                return c1371380lgL;
            }
            return null;
        } catch (JsonSyntaxException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.edi1.tex.fon.tex20", "ttefonstyd", "com/google/gson/JsonSyntaxException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            C737430SpW.LIZIZ(O.C("textFont parse text extra err: ", e.getMessage()));
            return null;
        }
    }

    public static final void LJ(C1371380lgL c1371380lgL) {
        String str = c1371380lgL.LJ;
        if (str != null) {
            boolean zEquals = false;
            if (str.length() > 0) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(c1371380lgL.LJIILIIL.getUnzipPath());
                sb.append(File.separator);
                sb.append(str);
                String strRelease = StringBuilderCache.release(sb);
                String str2 = c1371380lgL.LJI;
                if (str2 != null && str2.length() != 0 && strRelease != null && strRelease.length() != 0) {
                    try {
                        zEquals = StringsKt__StringsJVMKt.equals(c1371380lgL.LJI, MD5Utils.getFileMD5(new File(strRelease)), true);
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.edi1.tex.fon.tex20", "lofonmd", "java/lang/Exception", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("textFont check md5 err: ");
                        sb2.append(e.getMessage());
                        C737430SpW.LIZIZ(StringBuilderCache.release(sb2));
                    }
                    c1371380lgL.LJIIJ = zEquals;
                }
            }
        }
    }

    public static final Typeface LJFF(String path) {
        Intrinsics.checkNotNullParameter(path, "path");
        if (TextUtils.isEmpty(path)) {
            C737430SpW.LIZIZ(O.C("textFont load type path:", path, " is empty!"));
            return null;
        }
        if (!new File(path).exists()) {
            C737430SpW.LIZIZ(O.C("textFont load type path:", path, " not exist !"));
            return null;
        }
        C737430SpW.LIZ(O.C("[TextFontStyleExtensions:loadType] ", path));
        try {
            return GlobalProxyLancet.com_bytedance_sysoptimizer_TypeFaceLancet_createFromFile(path);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.edi1.tex.fon.tex20", "loty", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            C737430SpW.LIZIZ(O.C("textFont load type err: ", e.getMessage()));
            return null;
        }
    }

    public static final Pair LJI(C1371380lgL c1371380lgL) {
        if (c1371380lgL != null) {
            String str = c1371380lgL.LJ;
            if (str != null && str.length() > 0) {
                if (c1371380lgL.LJIIJ && c1371380lgL.LJIILIIL.getUnzipPath().length() > 0 && FileUtils.LIZJ(c1371380lgL.LJIILIIL.getUnzipPath())) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(c1371380lgL.LJIILIIL.getUnzipPath());
                    String str2 = File.separator;
                    sb.append(str2);
                    sb.append(c1371380lgL.LJ);
                    Typeface typefaceLJFF = LJFF(StringBuilderCache.release(sb));
                    if (typefaceLJFF != null) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append(c1371380lgL.LJIILIIL.getUnzipPath());
                        sb2.append(str2);
                        sb2.append(c1371380lgL.LJ);
                        return new Pair(typefaceLJFF, StringBuilderCache.release(sb2));
                    }
                    Iterator it = ArrayIteratorKt.iterator(new File(c1371380lgL.LJIILIIL.getUnzipPath()).listFiles());
                    while (it.hasNext()) {
                        File file = (File) it.next();
                        if (file.isFile()) {
                            String absolutePath = file.getAbsolutePath();
                            Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
                            if (StringsKt__StringsJVMKt.endsWith$default(absolutePath, ".json", false, 2, null)) {
                                continue;
                            } else {
                                String absolutePath2 = file.getAbsolutePath();
                                Intrinsics.checkNotNullExpressionValue(absolutePath2, "getAbsolutePath(...)");
                                Typeface typefaceLJFF2 = LJFF(absolutePath2);
                                if (typefaceLJFF2 != null) {
                                    return new Pair(typefaceLJFF2, file.getAbsolutePath());
                                }
                            }
                        }
                    }
                } else {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("textFont load type fontCheckSuccess: ");
                    sb3.append(c1371380lgL.LJIIJ);
                    sb3.append(" unzip path : ");
                    sb3.append(c1371380lgL.LJIILIIL.getUnzipPath());
                    sb3.append(" exist:");
                    sb3.append(FileUtils.LIZJ(c1371380lgL.LJIILIIL.getUnzipPath()));
                    C737430SpW.LIZIZ(StringBuilderCache.release(sb3));
                }
            } else {
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("textFont fontData file name:");
                sb4.append(c1371380lgL.LJ);
                C737430SpW.LIZIZ(StringBuilderCache.release(sb4));
            }
        }
        C737430SpW.LIZIZ("textFont load type fontData null!!");
        return new Pair(null, null);
    }

    public static final void LJII(C1371380lgL c1371380lgL, ThreadSafeLinkedHashMap typeFontMaps, Function0 function0) {
        Intrinsics.checkNotNullParameter(typeFontMaps, "typeFontMaps");
        if (c1371380lgL == null || typeFontMaps.get(c1371380lgL.LJ) != null) {
            return;
        }
        Pair pairLJI = LJI(c1371380lgL);
        Object first = pairLJI.getFirst();
        String str = (String) pairLJI.getSecond();
        if (c1371380lgL.LJIIJ && typeFontMaps.get(c1371380lgL.LJ) == null && c1371380lgL.LJIILIIL.getUnzipPath().length() > 0 && FileUtils.LIZJ(c1371380lgL.LJIILIIL.getUnzipPath()) && first != null) {
            c1371380lgL.LJIIJJI = str;
            c1371380lgL.LJIIL = 1;
            typeFontMaps.put(c1371380lgL.LJ, first);
        }
        if (function0 != null) {
            function0.invoke();
        }
    }

    public static final void LIZIZ(List effects, ThreadSafeLinkedHashMap typeFontMaps, ThreadSafeLinkedHashMap typeDataMaps, Function3 monitorDownloadErrorData) {
        Intrinsics.checkNotNullParameter(effects, "effects");
        Intrinsics.checkNotNullParameter(typeFontMaps, "typeFontMaps");
        Intrinsics.checkNotNullParameter(typeDataMaps, "typeDataMaps");
        Intrinsics.checkNotNullParameter(monitorDownloadErrorData, "monitorDownloadErrorData");
        LIZJ(effects, typeFontMaps, typeDataMaps, monitorDownloadErrorData, null);
    }

    public static final void LIZJ(final List effects, final ThreadSafeLinkedHashMap typeFontMaps, ThreadSafeLinkedHashMap typeDataMaps, Function3 monitorDownloadErrorData, Function0 function0) {
        Intrinsics.checkNotNullParameter(effects, "effects");
        Intrinsics.checkNotNullParameter(typeFontMaps, "typeFontMaps");
        Intrinsics.checkNotNullParameter(typeDataMaps, "typeDataMaps");
        Intrinsics.checkNotNullParameter(monitorDownloadErrorData, "monitorDownloadErrorData");
        Observable.create(new ObservableOnSubscribe() { // from class: com.ss.android.ugc.aweme.editSticker.text.font.TextFontStyleExtensionKt$fillCollection$3
            @Override // io.reactivex.ObservableOnSubscribe
            public final void subscribe(ObservableEmitter<Triple<C1371380lgL, Typeface, String>> emitter) {
                Intrinsics.checkNotNullParameter(emitter, "emitter");
                Iterator<Effect> it = effects.iterator();
                while (it.hasNext()) {
                    C1371380lgL c1371380lgLLJIIIIZZ = C1371370lgK.LJIIIIZZ(it.next());
                    ALambdaS303S0300000_29 aLambdaS303S0300000_29 = new ALambdaS303S0300000_29(c1371380lgLLJIIIIZZ, (C1371380lgL) typeFontMaps, (Map<String, Typeface>) emitter, (ObservableEmitter<Triple<C1371380lgL, Typeface, String>>) 6);
                    if (!C0T36.LJIIIIZZ().LJIILIIL()) {
                        aLambdaS303S0300000_29.invoke();
                    }
                    C1371370lgK.LIZLLL(new ALambdaS533S0200000_8((ObservableEmitter) emitter, (ObservableEmitter<Triple<C1371380lgL, Typeface, String>>) c1371380lgLLJIIIIZZ, (C1371380lgL) 25));
                }
                emitter.onComplete();
            }
        }).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS116S0100000_29((Function1) new ALambdaS107S0400000_29(typeFontMaps, (Map<String, Typeface>) typeDataMaps, (Map<String, C1371380lgL>) monitorDownloadErrorData, (Function3<? super C1371380lgL, ? super Boolean, ? super Exception, Unit>) function0, (Function0<Unit>) 1), 48));
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0084  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final X.C1371380lgL LIZ(X.C1371380lgL r5, java.util.Map<java.lang.String, android.graphics.Typeface> r6, java.util.Map<java.lang.String, X.C1371380lgL> r7, android.graphics.Typeface r8, java.lang.String r9, kotlin.jvm.functions.Function3<? super X.C1371380lgL, ? super java.lang.Boolean, ? super java.lang.Exception, kotlin.Unit> r10) {
        /*
            Method dump skipped, instructions count: 263
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1371370lgK.LIZ(X.0lgL, java.util.Map, java.util.Map, android.graphics.Typeface, java.lang.String, kotlin.jvm.functions.Function3):X.0lgL");
    }
}
