package X;

import com.ss.android.ugc.aweme.tools.infini.sticker.utils.StickerDragPerfHelper;
import com.ss.android.ugc.tools.sticker.manager.BaseSticker;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SvW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C741150SvW {
    public final BaseSticker LIZ;
    public final String LIZIZ;
    public final Map<String, C741130SvU> LIZJ;
    public boolean LIZLLL;
    public final /* synthetic */ StickerDragPerfHelper LJ;

    public C741150SvW(StickerDragPerfHelper stickerDragPerfHelper, BaseSticker sticker, String stickerUuid) {
        HashMap map = new HashMap();
        Intrinsics.checkNotNullParameter(sticker, "sticker");
        Intrinsics.checkNotNullParameter(stickerUuid, "stickerUuid");
        this.LJ = stickerDragPerfHelper;
        this.LIZ = sticker;
        this.LIZIZ = stickerUuid;
        this.LIZJ = map;
        this.LIZLLL = true;
    }
}
