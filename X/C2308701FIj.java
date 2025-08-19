package X;

import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener;
import java.io.File;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1FIj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2308701FIj {
    public static final String LIZ;
    public static final String LIZIZ;
    public static final C428970GlA LIZJ;

    static {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(C2317371Fga.LIZ));
        String str = File.separator;
        sb.append(str);
        sb.append("superentrance");
        String strRelease = StringBuilderCache.release(sb);
        LIZ = strRelease;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(strRelease);
        sb2.append(str);
        sb2.append("special_plus_icon.png");
        LIZIZ = StringBuilderCache.release(sb2);
        LIZJ = new C428970GlA();
    }

    public static void LIZ(Context context, String stickerId, IFetchEffectListener iFetchEffectListener) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(stickerId, "stickerId");
        Intrinsics.checkNotNullParameter(iFetchEffectListener, "iFetchEffectListener");
        C1G59.LIZJ(C1339120kqJ.LIZIZ, "SpecialPlus, downloadSticker sticker need download and start download");
        new C2308691FIi(context).LIZ(stickerId, iFetchEffectListener);
    }
}
