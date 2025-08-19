package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.ies.nle.editor_jni.NLETimeSpaceNode;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.ss.ugc.android.editor.track.fuctiontrack.TrackPanelSlotType;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0SKQ, reason: invalid class name */
/* loaded from: classes10.dex */
public final class C0SKQ {
    public static NLEModel LIZ;

    public static boolean LIZ(NLETrackSlot slot) {
        Intrinsics.checkNotNullParameter(slot, "slot");
        String extra = slot.getExtra("is_fake_collection_slot");
        Intrinsics.checkNotNullExpressionValue(extra, "getExtra(...)");
        if (extra.length() > 0) {
            return true;
        }
        return false;
    }

    public static List LIZIZ(NLEModel nleModel, List trackList) {
        Intrinsics.checkNotNullParameter(trackList, "trackList");
        Intrinsics.checkNotNullParameter(nleModel, "nleModel");
        LIZ = nleModel;
        NLETrackSlot nLETrackSlot = new NLETrackSlot();
        ArrayList arrayList = new ArrayList();
        Iterator it = trackList.iterator();
        long jMin = Long.MAX_VALUE;
        String extra = "";
        long jMax = Long.MIN_VALUE;
        long jMin2 = Long.MAX_VALUE;
        long jMax2 = Long.MIN_VALUE;
        while (it.hasNext()) {
            Iterator<T> it2 = ((C0SKR) it.next()).LIZIZ.entrySet().iterator();
            while (it2.hasNext()) {
                NLETimeSpaceNode nLETimeSpaceNode = (NLETimeSpaceNode) ((Map.Entry) it2.next()).getKey();
                jMin2 = Math.min(jMin2, nLETimeSpaceNode.LJ());
                jMax = Math.max(jMax, nLETimeSpaceNode.LIZLLL());
                jMin = Math.min(jMin, nLETimeSpaceNode.LJIIJJI());
                jMax2 = Math.max(jMax2, nLETimeSpaceNode.LIZIZ());
                String uuid = nLETimeSpaceNode.getUUID();
                Intrinsics.checkNotNullExpressionValue(uuid, "getUUID(...)");
                arrayList.add(uuid);
                if (nLETimeSpaceNode.hasExtra("audio_stick_points")) {
                    extra = nLETimeSpaceNode.getExtra("audio_stick_points");
                    Intrinsics.checkNotNullExpressionValue(extra, "getExtra(...)");
                }
            }
        }
        nLETrackSlot.LJJIIZ(jMin2);
        nLETrackSlot.LJJIIJZLJL(jMax);
        nLETrackSlot.LJJIJLIJ(jMin);
        nLETrackSlot.LJJIII(jMax2);
        nLETrackSlot.LJJII(jMax2 - jMin);
        nLETrackSlot.setExtra("is_fake_collection_slot", ProfileManager.VERSION);
        nLETrackSlot.setExtra("slotList", CollectionsKt___CollectionsKt.joinToString$default(arrayList, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null));
        if (!StringsKt__StringsKt.isBlank(extra)) {
            nLETrackSlot.setExtra("audio_stick_points", extra);
        }
        return CollectionsKt__CollectionsJVMKt.listOf(new C0SKR(0, MapsKt__MapsJVMKt.mapOf(TuplesKt.to(nLETrackSlot, TrackPanelSlotType.MUSIC))));
    }
}
