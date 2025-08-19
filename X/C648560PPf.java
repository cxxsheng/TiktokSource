package X;

import com.bytedance.android.livesdk.message.model.KtvMusic;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PPf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C648560PPf extends AbstractC648660PPp {
    public static final /* synthetic */ int LIZIZ = 0;

    @Override // X.AbstractC648660PPp
    public final String LIZJ() {
        return "lyric";
    }

    @Override // X.AbstractC648660PPp
    public final String LIZIZ(KtvMusic music) {
        Intrinsics.checkNotNullParameter(music, "music");
        return C648550PPe.LIZ(music.LJIILIIL());
    }

    @Override // X.AbstractC648660PPp
    public final String LIZ(KtvMusic music) {
        String str;
        Intrinsics.checkNotNullParameter(music, "music");
        List<String> listLJIILLIIL = music.LJIILLIIL();
        if (listLJIILLIIL != null) {
            str = (String) CollectionsKt___CollectionsKt.firstOrNull((List) listLJIILLIIL);
        } else {
            str = null;
        }
        return C648550PPe.LIZIZ(music.LJIILIIL(), str);
    }

    @Override // X.AbstractC648660PPp
    public final String LIZLLL(KtvMusic music) {
        String str;
        Intrinsics.checkNotNullParameter(music, "music");
        List<String> listLJIILLIIL = music.LJIILLIIL();
        if (listLJIILLIIL == null || (str = (String) CollectionsKt___CollectionsKt.getOrNull(listLJIILLIIL, 0)) == null) {
            return "";
        }
        return str;
    }
}
