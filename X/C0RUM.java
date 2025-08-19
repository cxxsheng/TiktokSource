package X;

import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.io.File;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0RUM, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0RUM {
    public final LifecycleOwner LIZ;
    public final ShortVideoContext LIZIZ;
    public final Effect LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final String LJFF;
    public final String LJI;
    public final String LJII;

    public C0RUM(AppCompatActivity owner, ShortVideoContext shortVideoContext, Effect faceSticker) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
        Intrinsics.checkNotNullParameter(faceSticker, "faceSticker");
        this.LIZ = owner;
        this.LIZIZ = shortVideoContext;
        this.LIZJ = faceSticker;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(faceSticker.getUnzipPath());
        String str = File.separator;
        sb.append(str);
        sb.append("res_split");
        String strRelease = StringBuilderCache.release(sb);
        this.LIZLLL = strRelease;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(strRelease);
        sb2.append(str);
        sb2.append("background_v");
        this.LJ = StringBuilderCache.release(sb2);
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(strRelease);
        sb3.append(str);
        sb3.append("background_a");
        this.LJFF = StringBuilderCache.release(sb3);
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append(C0RUV.LIZ(shortVideoContext.F));
        sb4.append("background_v");
        this.LJI = StringBuilderCache.release(sb4);
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append(C0RUV.LIZ(shortVideoContext.F));
        sb5.append("background_a");
        this.LJII = StringBuilderCache.release(sb5);
    }
}
