package X;

import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.gamora.editor.sticker.read.ReadTextEffectScene;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1FGN, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1FGN implements C1FGM {
    public final /* synthetic */ ReadTextEffectScene LIZ;

    @Override // X.C1FGM
    public final void onFail(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
    }

    public C1FGN(ReadTextEffectScene readTextEffectScene) {
        this.LIZ = readTextEffectScene;
    }

    @Override // X.C1FGM
    public final void onSuccess(List<C1FGE> favoriteList) {
        PagerAdapter adapter;
        C1FGX c1fgxLIZJ;
        C1FGF c1fgfLJJI;
        Intrinsics.checkNotNullParameter(favoriteList, "favoriteList");
        ReadTextEffectScene readTextEffectScene = this.LIZ;
        readTextEffectScene.u = favoriteList;
        readTextEffectScene.LLLIIL(readTextEffectScene.r);
        ViewPager viewPager = this.LIZ.f13874Y;
        String speakerID = null;
        if (viewPager != null) {
            adapter = viewPager.getAdapter();
        } else {
            adapter = null;
        }
        C1FGH c1fgh = (C1FGH) adapter;
        ReadTextEffectScene readTextEffectScene2 = this.LIZ;
        if (c1fgh != null && (c1fgfLJJI = c1fgh.LJJI()) != null) {
            c1fgfLJJI.LIZJ(readTextEffectScene2.u);
        }
        InterfaceC734580Skv interfaceC734580Skv = this.LIZ.k;
        if (interfaceC734580Skv != null && (c1fgxLIZJ = interfaceC734580Skv.LIZJ()) != null) {
            speakerID = c1fgxLIZJ.getSpeakerID();
        }
        if (StringExtKt.isNotNullOrEmpty(speakerID)) {
            this.LIZ.LLLZIIL(speakerID);
        }
    }
}
