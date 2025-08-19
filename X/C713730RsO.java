package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.nle.editor_jni.NLEEditor;
import com.bytedance.ies.nle.editor_jni.NLEResType;
import com.bytedance.ies.nle.editor_jni.NLEResourceNode;
import com.bytedance.ies.nle.editor_jni.NLESegmentInfoSticker;
import com.bytedance.ies.nle.editor_jni.NLETrack;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.bytedance.ies.nle.editor_jni.NLETrackType;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* renamed from: X.0RsO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C713730RsO extends AbstractC712450RqK {
    public final C713810RsW LIZIZ;
    public final Boolean LIZJ;

    @Override // X.AbstractC712450RqK
    public final void LIZJ(NLEEditor nleEditor) {
        long j;
        Intrinsics.checkNotNullParameter(nleEditor, "nleEditor");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(" 1.executeNLE ");
        sb.append(this.LIZIZ);
        LJFF(StringBuilderCache.release(sb));
        NLETrack nLETrack = new NLETrack();
        nLETrack.LJLIIL(NLETrackType.STICKER);
        nLETrack.setEnable(true);
        C712030Rpe.LJJIIZ(nLETrack, this.LIZIZ.LIZ.name());
        nLETrack.setExtra("follow_max", String.valueOf(Intrinsics.areEqual(this.LIZJ, Boolean.TRUE)));
        if (C710020RmP.LIZ(nLETrack)) {
            nLETrack.setRewind(nleEditor.LJIIIZ().getRewind());
        }
        NLETrackSlot nLETrackSlot = new NLETrackSlot();
        NLESegmentInfoSticker nLESegmentInfoSticker = new NLESegmentInfoSticker();
        NLEResourceNode nLEResourceNode = new NLEResourceNode();
        nLEResourceNode.LJIILJJIL(this.LIZIZ.LJIIJJI);
        nLEResourceNode.LJIJ(NLEResType.INFO_STICKER);
        if (C714990RuQ.LIZJ) {
            this.LIZIZ.getClass();
        }
        nLESegmentInfoSticker.LJIILIIL(nLEResourceNode);
        String[] strArr = this.LIZIZ.LJIIL;
        if (strArr != null && strArr.length != 0) {
            ArrayList<String> arrayList = new ArrayList<>();
            CollectionsKt__MutableCollectionsKt.addAll(arrayList, strArr);
            nLESegmentInfoSticker.LJII(arrayList);
            int length = strArr.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    break;
                }
                String str = strArr[i];
                if (!StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) "info_sticker_default_params", false, 2, (Object) null)) {
                    i++;
                } else {
                    try {
                        LJII(new JSONObject(str).optJSONObject("info_sticker_default_params"), nLETrackSlot, nLESegmentInfoSticker);
                        break;
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.as.ed.nle1.ope19.st.ope3.inf131", "pastiinp", "java/lang/Throwable", ProfileManager.VERSION);
                    }
                }
            }
        }
        nLETrackSlot.LJLIIL(nLESegmentInfoSticker);
        nLETrackSlot.LJJIJLIJ(0L);
        C713810RsW c713810RsW = this.LIZIZ;
        long j2 = c713810RsW.LIZLLL;
        long j3 = c713810RsW.LJ;
        if (j2 == j3) {
            j = -2;
        } else {
            j = 1000 * j3;
        }
        nLETrackSlot.LJJIII(j);
        String str2 = this.LIZIZ.LJIILJJIL;
        if (str2 != null) {
            C712030Rpe.LJJIIJZLJL(str2, nLETrackSlot);
        }
        new C713160RrT(this.LIZIZ).LJII(nLETrackSlot);
        nLETrack.LJJJJ(nLETrackSlot);
        nleEditor.LJIIIZ().LJJJI(nLETrack);
        this.LIZIZ.LIZIZ = nLETrackSlot.getUUID();
    }

    public C713730RsO(C713810RsW params, Boolean bool) {
        Intrinsics.checkNotNullParameter(params, "params");
        this.LIZIZ = params;
        this.LIZJ = bool;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(" 0.init ");
        sb.append(params);
        LJFF(StringBuilderCache.release(sb));
    }

    public static void LJII(JSONObject jSONObject, NLETrackSlot nLETrackSlot, NLESegmentInfoSticker nLESegmentInfoSticker) {
        if (jSONObject != null) {
            double dOptDouble = jSONObject.optDouble("pos_x", Double.MAX_VALUE);
            if (dOptDouble != Double.MAX_VALUE) {
                nLETrackSlot.LJJIL((float) dOptDouble);
            }
            double dOptDouble2 = jSONObject.optDouble("pos_y", Double.MAX_VALUE);
            if (dOptDouble2 != Double.MAX_VALUE) {
                nLETrackSlot.LJJIZ((float) dOptDouble2);
            }
            double dOptDouble3 = jSONObject.optDouble("rotate", Double.MAX_VALUE);
            if (dOptDouble3 != Double.MAX_VALUE) {
                nLETrackSlot.LJJIJIL((float) dOptDouble3);
            }
            double dOptDouble4 = jSONObject.optDouble("alpha", Double.MAX_VALUE);
            if (dOptDouble4 != Double.MAX_VALUE) {
                nLESegmentInfoSticker.setAlpha((float) dOptDouble4);
            }
            nLETrackSlot.LJJIIZI(jSONObject.optBoolean("flip_x", false));
            nLETrackSlot.LJJIJ(jSONObject.optBoolean("flip_y", false));
        }
    }
}
