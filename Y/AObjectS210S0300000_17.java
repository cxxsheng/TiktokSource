package Y;

import X.C08VT;
import X.C0SU7;
import X.C721190SAo;
import X.C721520SBv;
import X.C722920SHf;
import X.InterfaceC741680SwN;
import com.bytedance.ies.nle.editor_jni.NLETrack;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.bytedance.ies.nle.editor_jni.NLETrackType;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackDataReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackLivePhotoData;
import com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.uicomponents.ADVEditorBottomBarComponent;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import com.ss.android.ugc.aweme.tools.infini.livephoto.InfiniLivePhotoComponentV3;
import com.ss.ugc.android.editor.core.NLEEditorContext;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS901S0100000_17;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes10.dex */
public class AObjectS210S0300000_17 implements C08VT {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        switch (this.$t) {
            case 0:
                onChanged$0(this, obj);
                break;
            case 1:
                onChanged$1(this, obj);
                break;
            case 2:
                onChanged$2(this, obj);
                break;
            case 3:
                onChanged$3(this, obj);
                break;
        }
    }

    public static final void onChanged$0(AObjectS210S0300000_17 aObjectS210S0300000_17, Object obj) {
        C721190SAo c721190SAo = (C721190SAo) obj;
        ((NLEEditorContext) aObjectS210S0300000_17.l0).getPlayer().pause();
        String string = ((ADVEditorBottomBarComponent) aObjectS210S0300000_17.l1).s0().getString(R.string.__res_0x7f110359);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        C0SU7.LIZJ(string);
        if (c721190SAo.LIZ == NLETrackType.AUDIO) {
            List<NLETrack> listLJFF = C721520SBv.LJFF(C722920SHf.LJIIJ((NLEEditorContext) aObjectS210S0300000_17.l0));
            if ((!listLJFF.isEmpty()) && c721190SAo.LIZIZ == null) {
                NLETrack nLETrack = (NLETrack) CollectionsKt___CollectionsKt.lastOrNull((List) listLJFF);
                if (nLETrack != null) {
                    ADVEditorBottomBarComponent aDVEditorBottomBarComponent = (ADVEditorBottomBarComponent) aObjectS210S0300000_17.l1;
                    String[] strArr = (String[]) aObjectS210S0300000_17.l2;
                    ArrayList<NLETrackSlot> arrayListLJJLIIJ = nLETrack.LJJLIIJ();
                    Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIJ, "getSortedSlots(...)");
                    Iterator<NLETrackSlot> it = arrayListLJJLIIJ.iterator();
                    while (it.hasNext()) {
                        if (nLETrack.LJJLIIJ().indexOf(it.next()) == nLETrack.LJJLIIJ().size() - 1) {
                            aDVEditorBottomBarComponent.setState(new ALambdaS901S0100000_17(strArr, 343));
                        }
                    }
                    return;
                }
                return;
            }
            if (c721190SAo.LIZIZ == null) {
                ((ADVEditorBottomBarComponent) aObjectS210S0300000_17.l1).setState(new ALambdaS901S0100000_17((String[]) aObjectS210S0300000_17.l2, 344));
            }
        }
    }

    public static final void onChanged$1(AObjectS210S0300000_17 aObjectS210S0300000_17, Object obj) {
        boolean z;
        int mode;
        InterfaceC741680SwN interfaceC741680SwN = (InterfaceC741680SwN) CollectionsKt___CollectionsKt.firstOrNull((List) ((InfiniWindowsPreviewApi) aObjectS210S0300000_17.l0).Ae().LJJIJLIJ());
        if (interfaceC741680SwN != null) {
            Ref.IntRef intRef = (Ref.IntRef) aObjectS210S0300000_17.l1;
            InfiniWindowsPreviewApi infiniWindowsPreviewApi = (InfiniWindowsPreviewApi) aObjectS210S0300000_17.l0;
            InfiniLivePhotoComponentV3 infiniLivePhotoComponentV3 = (InfiniLivePhotoComponentV3) aObjectS210S0300000_17.l2;
            if (InfiniPackDataReviewerExtKt.LJJJLZIJ(interfaceC741680SwN.getData())) {
                boolean z2 = false;
                if (intRef.element == 1 && infiniWindowsPreviewApi.Ae().LJJIJLIJ().size() != 1) {
                    z = true;
                } else {
                    z = false;
                }
                if (intRef.element != 1 && infiniWindowsPreviewApi.Ae().LJJIJLIJ().size() == 1) {
                    z2 = true;
                }
                if (z || z2) {
                    InfiniPackLivePhotoData livePhotoData = interfaceC741680SwN.getData().getLivePhotoData();
                    if (livePhotoData != null) {
                        mode = livePhotoData.getMode();
                    } else {
                        mode = 3;
                    }
                    infiniLivePhotoComponentV3.x0(mode, interfaceC741680SwN);
                }
            }
        }
        ((Ref.IntRef) aObjectS210S0300000_17.l1).element = ((InfiniWindowsPreviewApi) aObjectS210S0300000_17.l0).Ae().LJJIJLIJ().size();
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00ce  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void onChanged$2(Y.AObjectS210S0300000_17 r8, java.lang.Object r9) {
        /*
            Method dump skipped, instructions count: 260
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.AObjectS210S0300000_17.onChanged$2(Y.AObjectS210S0300000_17, java.lang.Object):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00e1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void onChanged$3(Y.AObjectS210S0300000_17 r9, java.lang.Object r10) {
        /*
            Method dump skipped, instructions count: 279
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.AObjectS210S0300000_17.onChanged$3(Y.AObjectS210S0300000_17, java.lang.Object):void");
    }

    public AObjectS210S0300000_17(Object obj, Object obj2, Object obj3, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
        this.l2 = obj3;
    }
}
