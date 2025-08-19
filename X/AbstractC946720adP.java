package X;

import android.content.Context;
import com.ss.android.ugc.aweme.base.InteractSceneType;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.sticker.InteractStickerParams;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0adP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public abstract class AbstractC946720adP {
    public InteractStickerStruct LIZ;
    public Aweme LIZIZ;
    public InterfaceC1665500tKj LIZJ;
    public String LIZLLL;

    public abstract InterfaceC1665500tKj LIZIZ(Context context);

    public boolean LIZJ() {
        return true;
    }

    public abstract boolean LIZLLL();

    public AbstractC946720adP() {
        InteractSceneType interactSceneType = InteractSceneType.VIEW;
    }

    public void LIZ(InteractStickerStruct data, InteractStickerParams interactStickerParams, InteractSceneType sceneType, Aweme aweme) {
        String str;
        C1665280tKN c1665280tKN;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(sceneType, "sceneType");
        this.LIZ = data;
        this.LIZIZ = aweme;
        if (interactStickerParams != null && (c1665280tKN = interactStickerParams.LJIJI) != null) {
            str = c1665280tKN.LIZ;
        } else {
            str = null;
        }
        this.LIZLLL = str;
    }
}
