package X;

import android.content.Context;
import android.text.TextUtils;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.base.InteractSceneType;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.sticker.InteractStickerParams;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import com.ss.android.ugc.aweme.sticker.longvideo.LongVideoInteractStickerView;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0adC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C946590adC extends AbstractC946720adP {
    public boolean LJ;

    @Override // X.AbstractC946720adP
    public final boolean LIZLLL() {
        return true;
    }

    @Override // X.AbstractC946720adP
    public final boolean LIZJ() {
        if (!this.LJ && !C3062010n.LIZ()) {
            return false;
        }
        return true;
    }

    @Override // X.AbstractC946720adP
    public final InterfaceC1665500tKj LIZIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        LongVideoInteractStickerView longVideoInteractStickerView = new LongVideoInteractStickerView(context, null);
        this.LIZJ = longVideoInteractStickerView;
        return longVideoInteractStickerView;
    }

    @Override // X.AbstractC946720adP
    public final void LIZ(InteractStickerStruct data, InteractStickerParams interactStickerParams, InteractSceneType sceneType, Aweme aweme) {
        String authorUid;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(sceneType, "sceneType");
        super.LIZ(data, interactStickerParams, sceneType, aweme);
        if (aweme != null) {
            authorUid = aweme.getAuthorUid();
        } else {
            authorUid = null;
        }
        this.LJ = TextUtils.equals(authorUid, AccountProxyService.userService().getCurUserId());
    }
}
