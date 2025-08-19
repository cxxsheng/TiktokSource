package X;

import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.property.EditPageSupportSlipGenericTemplateForMultiImage;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniClipOriginalData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.tools.biz.render.InfiniResourceMode;
import com.ss.android.ugc.gamora.editor.toolbar.optimize.OptimizeEditToolbarLocalPosition;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Scx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C729640Scx implements C0SE5<C1394830mIA> {
    public static final C729640Scx LIZ = new C729640Scx();
    public static boolean LIZIZ;

    static {
        OptimizeEditToolbarLocalPosition optimizeEditToolbarLocalPosition = OptimizeEditToolbarLocalPosition.RED_PACKET;
        OptimizeEditToolbarLocalPosition optimizeEditToolbarLocalPosition2 = OptimizeEditToolbarLocalPosition.RED_PACKET;
        OptimizeEditToolbarLocalPosition optimizeEditToolbarLocalPosition3 = OptimizeEditToolbarLocalPosition.RED_PACKET;
        OptimizeEditToolbarLocalPosition optimizeEditToolbarLocalPosition4 = OptimizeEditToolbarLocalPosition.RED_PACKET;
        LIZIZ = true;
    }

    public static boolean LIZJ(CreationData creationData) {
        boolean z;
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        if (CreationReviewerExtKt.LLLFZ(creationData)) {
            if (((InfiniClipOriginalData) CollectionsKt___CollectionsKt.first((List) ((InfiniPackData) CollectionsKt___CollectionsKt.first((List) creationData.getEditorData().getPackData())).getOriginDataList())).getType() == InfiniResourceMode.VIDEO || ((InfiniClipOriginalData) CollectionsKt___CollectionsKt.first((List) ((InfiniPackData) CollectionsKt___CollectionsKt.first((List) creationData.getEditorData().getPackData())).getOriginDataList())).getType() != InfiniResourceMode.IMAGE) {
                return true;
            }
            return false;
        }
        if (CreationReviewerExtKt.s0(creationData) || CreationReviewerExtKt.s0(creationData)) {
            return false;
        }
        boolean zLLILLL = CreationReviewerExtKt.LLILLL(creationData);
        boolean zLLLLLLLLLL = CreationReviewerExtKt.LLLLLLLLLL(creationData);
        boolean zLLLF = CreationReviewerExtKt.LLLF(creationData);
        boolean zK = CreationReviewerExtKt.k(creationData);
        if (!zLLLLLLLLLL && !zLLLF && !zK) {
            z = false;
        } else {
            z = true;
        }
        if ((!zLLILLL && !z) || EditPageSupportSlipGenericTemplateForMultiImage.LIZ(creationData)) {
            return true;
        }
        return false;
    }

    @Override // X.C0SE5
    public final Object LIZ(ObjectContainer objectContainer, AbstractC2274651Dts parentScene, boolean z) {
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        Intrinsics.checkNotNullParameter(objectContainer, "objectContainer");
        return LIZIZ(parentScene, objectContainer, R.id.hh6, null, z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:108:0x03c1  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x03c8  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x03d6  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x03e4  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x03f2  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0400  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x0490  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x049e  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x04ac  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x0531  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x0559  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x0567  */
    /* JADX WARN: Removed duplicated region for block: B:224:0x0589  */
    /* JADX WARN: Removed duplicated region for block: B:227:0x0597  */
    /* JADX WARN: Removed duplicated region for block: B:262:0x0620  */
    /* JADX WARN: Removed duplicated region for block: B:280:0x066c  */
    /* JADX WARN: Removed duplicated region for block: B:283:0x067a  */
    /* JADX WARN: Removed duplicated region for block: B:289:0x0691  */
    /* JADX WARN: Removed duplicated region for block: B:292:0x069f  */
    /* JADX WARN: Removed duplicated region for block: B:299:0x06c3 A[EDGE_INSN: B:299:0x06c3->B:287:0x068b BREAK  A[LOOP:0: B:295:0x06b1->B:333:?]] */
    /* JADX WARN: Removed duplicated region for block: B:300:0x06cc  */
    /* JADX WARN: Removed duplicated region for block: B:301:0x06cf  */
    /* JADX WARN: Removed duplicated region for block: B:302:0x06d2  */
    /* JADX WARN: Removed duplicated region for block: B:319:0x0727  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.C1394830mIA LIZIZ(final X.AbstractC2274651Dts r47, final com.bytedance.objectcontainer.ObjectContainer r48, int r49, java.lang.Boolean r50, boolean r51) {
        /*
            Method dump skipped, instructions count: 1915
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C729640Scx.LIZIZ(X.1Dts, com.bytedance.objectcontainer.ObjectContainer, int, java.lang.Boolean, boolean):X.0mIA");
    }
}
