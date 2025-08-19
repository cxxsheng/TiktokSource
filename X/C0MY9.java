package X;

import com.ss.android.ugc.aweme.emoji.model.Emoji;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.gif.gifcollect.GifCollectServiceLogic;
import java.util.List;
import kotlin.reflect.KProperty;

/* renamed from: X.0MY9, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0MY9 implements InterfaceC1741560vJP {
    public final /* synthetic */ GifCollectServiceLogic a;

    @Override // X.InterfaceC1741560vJP
    public final void LLZZ(String str, List list, boolean z) {
    }

    @Override // X.InterfaceC1741560vJP
    public final void onGetSelfEmojis(List<Emoji> list) {
    }

    @Override // X.InterfaceC1741560vJP
    public final void p(String str, boolean z, List list, List list2) {
    }

    @Override // X.InterfaceC1741560vJP
    public final void y3(List<Emoji> list, Emoji emoji, boolean z, String str) {
    }

    public C0MY9(GifCollectServiceLogic gifCollectServiceLogic) {
        this.a = gifCollectServiceLogic;
    }

    @Override // X.InterfaceC1741560vJP
    public final void r0(List<Emoji> list) {
        GifCollectServiceLogic gifCollectServiceLogic = this.a;
        KProperty<Object>[] kPropertyArr = GifCollectServiceLogic.k;
        gifCollectServiceLogic.h.setValue(Boolean.TRUE);
    }

    @Override // X.InterfaceC1741560vJP
    public final void C3(String str, List list, boolean z) {
        GifCollectServiceLogic gifCollectServiceLogic = this.a;
        if (z) {
            gifCollectServiceLogic.h.setValue(Boolean.TRUE);
        } else {
            gifCollectServiceLogic.getClass();
        }
    }

    @Override // X.InterfaceC1741560vJP
    public final void l(String str, List list, boolean z) {
        GifCollectServiceLogic gifCollectServiceLogic = this.a;
        if (z) {
            gifCollectServiceLogic.h.setValue(Boolean.TRUE);
        } else {
            gifCollectServiceLogic.getClass();
        }
    }
}
