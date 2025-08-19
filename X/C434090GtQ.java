package X;

import android.app.Activity;
import android.content.Intent;
import com.ss.android.ugc.aweme.album.extra.CutSameCompressExtraData;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import com.ss.android.ugc.aweme.tools.cutsamemv.model.NewMvItem;
import com.ss.android.ugc.aweme.tools.mvtemplate.MvServiceImpl;
import com.ss.android.ugc.aweme.tools.mvtemplate.cutsame.CutSameThemeUtils;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GtQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C434090GtQ {
    public final /* synthetic */ MvServiceImpl LIZ;

    public C434090GtQ(MvServiceImpl mvServiceImpl) {
        this.LIZ = mvServiceImpl;
    }

    public final void LIZ(Activity activity, int i, int i2, Intent intent) {
        CutSameThemeUtils cutSameThemeUtils = CutSameThemeUtils.LIZ;
        MvServiceImpl mvServiceImpl = this.LIZ;
        NewMvItem newMvItem = mvServiceImpl.LIZJ;
        ShortVideoContext shortVideoContext = mvServiceImpl.LIZ;
        cutSameThemeUtils.getClass();
        CutSameThemeUtils.LIZ(activity, i, i2, intent, newMvItem, shortVideoContext);
        MvServiceImpl mvServiceImpl2 = this.LIZ;
        CutSameThemeUtils.LIZJ(activity, i, intent, mvServiceImpl2.LIZJ, mvServiceImpl2.LIZ);
        ShortVideoContext shortVideoContext2 = this.LIZ.LIZ;
        String musicPath = shortVideoContext2.getMusicPath();
        String str = shortVideoContext2.d;
        InteractStickerStruct interactStickerStruct = shortVideoContext2.v;
        String str2 = shortVideoContext2.F;
        Intrinsics.checkNotNullExpressionValue(str2, "getCreationId(...)");
        new CutSameCompressExtraData(musicPath, str, interactStickerStruct, str2);
        CutSameThemeUtils.LIZIZ(activity, i, i2, intent);
    }
}
