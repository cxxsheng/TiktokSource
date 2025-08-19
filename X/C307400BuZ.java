package X;

import com.bytedance.android.live.liveinteract.interactivesong.impl.InteractiveSongContext;
import com.bytedance.android.live.liveinteract.playmode.IncompatibleTag;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.ktvapi.IKtvService;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0BuZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C307400BuZ {
    public static final Map<Integer, InterfaceC307520Bul> LIZ;

    static {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LIZ = linkedHashMap;
        linkedHashMap.put(29, new AbstractC307410Bua() { // from class: X.0BuY
            @Override // X.InterfaceC307520Bul
            public final void tryStartPlayMode(HashMap<String, Object> map) {
            }

            @Override // X.InterfaceC307520Bul
            public final void tryStopPlayMode(HashMap<String, Object> map) {
            }

            @Override // X.InterfaceC307520Bul
            public final boolean isOpen() {
                return C0BVB.LIZ();
            }

            @Override // X.InterfaceC307520Bul
            public final C307420Bub getPlayModeInfo() {
                String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f118e53);
                Intrinsics.checkNotNullExpressionValue(strLJJIII, "getString(...)");
                return new C307420Bub(29, strLJJIII);
            }

            @Override // X.InterfaceC307520Bul
            public final ArrayList<C307490Bui> getIncompatibleSourceList() {
                IncompatibleTag incompatibleTag = IncompatibleTag.PLAY_MODE;
                return CollectionsKt__CollectionsKt.arrayListOf(new C307490Bui(incompatibleTag, 5), new C307490Bui(incompatibleTag, 6, ""), new C307490Bui(incompatibleTag, 7, ""), new C307490Bui(incompatibleTag, 11, ""), new C307490Bui(incompatibleTag, 16, ""), new C307490Bui(incompatibleTag, 17, ""), new C307490Bui(incompatibleTag, 19, ""), new C307490Bui(incompatibleTag, 21, ""), new C307490Bui(incompatibleTag, 22, ""), new C307490Bui(incompatibleTag, 23, ""));
            }

            @Override // X.AbstractC307410Bua, X.InterfaceC307520Bul
            public final C307460Buf isCanOpen(HashMap<String, Object> map) {
                if (((IKtvService) ServiceManager.LJIIJ(IKtvService.class)).currentIsMultipleKtvModeV2()) {
                    IncompatibleTag incompatibleTag = IncompatibleTag.PLAY_MODE;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(incompatibleTag);
                    sb.append("_21");
                    String strRelease = StringBuilderCache.release(sb);
                    String strLJJIIJ = C1621630sBy.LJJIIJ(R.string.__res_0x7f118e54, C1621630sBy.LJJIII(R.string.__res_0x7f119e00));
                    Intrinsics.checkNotNullExpressionValue(strLJJIIJ, "getString(...)");
                    return new C307460Buf(incompatibleTag, 21, false, strRelease, strLJJIIJ);
                }
                InterfaceC309410Bxo interfaceC309410BxoLJIIL = C1635900sYz.LJIIL();
                if (interfaceC309410BxoLJIIL != null && interfaceC309410BxoLJIIL.Q31()) {
                    IncompatibleTag incompatibleTag2 = IncompatibleTag.PLAY_MODE;
                    int i = getPlayModeInfo().LIZ;
                    String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11a004);
                    Intrinsics.checkNotNullExpressionValue(strLJJIII, "getString(...)");
                    return new C307460Buf(incompatibleTag2, i, false, "giftVote", strLJJIII);
                }
                InteractiveSongContext.x.getClass();
                if (C0CID.LJFF()) {
                    IncompatibleTag incompatibleTag3 = IncompatibleTag.PLAY_MODE;
                    int i2 = getPlayModeInfo().LIZ;
                    String strLJJIII2 = C1621630sBy.LJJIII(R.string.__res_0x7f11a005);
                    Intrinsics.checkNotNullExpressionValue(strLJJIII2, "getString(...)");
                    return new C307460Buf(incompatibleTag3, i2, false, "giftVote", strLJJIII2);
                }
                return super.isCanOpen(map);
            }
        });
    }
}
