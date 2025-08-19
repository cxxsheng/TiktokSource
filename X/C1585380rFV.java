package X;

import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import java.util.HashMap;

/* renamed from: X.0rFV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1585380rFV {
    public final Object LIZ;
    public final int LIZIZ;
    public final boolean LIZJ;
    public final boolean LIZLLL;
    public final boolean LJ;
    public String LJFF;
    public final IImageModel LJI;
    public final String LJII;
    public final String LJIIIIZZ;
    public String LJIIIZ;
    public String LJIIJ;
    public final HashMap<String, String> LJIIJJI;
    public boolean LJIIL;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ContactUser{mBase=");
        sb.append(this.LIZ);
        sb.append(", mType=");
        sb.append(this.LIZIZ);
        sb.append(", isStickTop=");
        sb.append(this.LIZJ);
        sb.append(", mDisplayName='");
        sb.append(this.LJFF);
        sb.append('\'');
        sb.append(", mDisplayAvatar=");
        sb.append(this.LJI);
        sb.append(", mUidString='");
        sb.append(this.LJII);
        sb.append('\'');
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public C1585380rFV(IMUser iMUser, int i, boolean z, String str, ImageModel imageModel, String str2, String str3) {
        this.LJIIJJI = new HashMap<>();
        this.LIZIZ = i;
        this.LIZ = iMUser;
        this.LIZLLL = true;
        this.LIZJ = z;
        this.LJ = true;
        this.LJFF = str;
        this.LJI = imageModel;
        this.LJII = str2;
        this.LJIIIIZZ = str3;
    }

    public C1585380rFV(Object obj, int i, boolean z, boolean z2, String str, ImageModel imageModel, String str2) {
        this.LJIIJJI = new HashMap<>();
        this.LIZIZ = i;
        this.LIZ = obj;
        this.LIZLLL = z;
        this.LIZJ = z2;
        this.LJFF = str;
        this.LJI = imageModel;
        this.LJII = str2;
    }
}
