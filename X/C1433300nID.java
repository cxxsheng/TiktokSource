package X;

import com.bytedance.android.live.effect.api.LiveEffectContextFactoryDelegate$Type;
import com.bytedance.android.live.effect.utils.LiveAnchorBeautifyLogHelper;
import com.bytedance.android.livesdkapi.depend.model.Sticker;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0nID, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1433300nID implements InterfaceC1425160n55, InterfaceC1433650nIm {
    public final List<LiveAnchorBeautifyLogHelper> a;

    public final void LIZLLL() {
        Iterator<T> it = this.a.iterator();
        while (it.hasNext()) {
            ((LiveAnchorBeautifyLogHelper) it.next()).LJI(true);
        }
    }

    @Override // X.InterfaceC1435890nMO
    public final void beforeAdd(String str, Sticker sticker) {
        C1425170n56.LIZ(this, str, sticker);
    }

    @Override // X.InterfaceC1425150n54
    public final void LIZ(List<C1435700nM5> sortList, Map<String, ? extends List<Sticker>> allStickerList) {
        Intrinsics.checkNotNullParameter(sortList, "sortList");
        Intrinsics.checkNotNullParameter(allStickerList, "allStickerList");
    }

    public C1433300nID(LiveEffectContextFactoryDelegate$Type type, String eventPage) {
        Intrinsics.checkNotNullParameter(eventPage, "eventPage");
        Intrinsics.checkNotNullParameter(type, "type");
        this.a = CollectionsKt__CollectionsKt.listOf((Object[]) new LiveAnchorBeautifyLogHelper[]{new LiveAnchorBeautifyLogHelper(type, C1431860nFt.LJIIIIZZ, eventPage), new LiveAnchorBeautifyLogHelper(type, C1431860nFt.LIZ, eventPage), new LiveAnchorBeautifyLogHelper(type, C1431860nFt.LJIIJ, eventPage), new LiveAnchorBeautifyLogHelper(type, "livebody", eventPage), new LiveAnchorBeautifyLogHelper(type, "live_adjustment", eventPage), new LiveAnchorBeautifyLogHelper(type, "live_camera_move", eventPage)});
    }

    @Override // X.InterfaceC1435890nMO
    public final void onChange(boolean z, String str, Sticker sticker) {
        LIZIZ(sticker, str, null, z);
    }

    @Override // X.InterfaceC1425160n55
    public final void LIZJ(String str, Sticker sticker, HashMap<String, String> map) {
        for (LiveAnchorBeautifyLogHelper liveAnchorBeautifyLogHelper : this.a) {
            liveAnchorBeautifyLogHelper.getClass();
            C1425170n56.LIZ(liveAnchorBeautifyLogHelper, str, sticker);
        }
    }

    @Override // X.InterfaceC1433670nIo
    public final void LLILLL(String str, Sticker sticker, String str2, float f) {
        C1433660nIn.LIZ(this, str, sticker, str2, f);
    }

    @Override // X.InterfaceC1425160n55
    public final void LIZIZ(Sticker sticker, String str, HashMap map, boolean z) {
        Iterator<T> it = this.a.iterator();
        while (it.hasNext()) {
            ((LiveAnchorBeautifyLogHelper) it.next()).LIZIZ(sticker, str, map, z);
        }
    }

    @Override // X.InterfaceC1433650nIm
    public final void LLIILII(String str, Sticker sticker, String str2, float f, HashMap<String, String> map) {
        Iterator<T> it = this.a.iterator();
        while (it.hasNext()) {
            ((LiveAnchorBeautifyLogHelper) it.next()).LLIILII(str, sticker, str2, f, map);
        }
    }
}
