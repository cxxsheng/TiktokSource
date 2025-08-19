package X;

import cn.everphoto.core.localmedia.Asset;
import cn.everphoto.onekey.dicomponent.OneKeyComponents;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0QQm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C674370QQm {
    public static final C674370QQm LIZ = new C674370QQm();
    public static volatile boolean LIZIZ;

    public static void LIZIZ(String path) {
        Intrinsics.checkNotNullParameter(path, "path");
        if (LIZIZ) {
            OneKeyComponents.LIZ().scheduler().cancelPreload(path);
            return;
        }
        throw new RuntimeException("OneKeyTemplateClient have not bean initialized");
    }

    public static void LIZ(Asset asset, Function0 function0) {
        Intrinsics.checkNotNullParameter(asset, "asset");
        if (LIZIZ) {
            OneKeyComponents.LIZ().scheduler().LIZ(asset, function0);
            return;
        }
        throw new RuntimeException("OneKeyTemplateClient have not bean initialized");
    }
}
