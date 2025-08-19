package Y;

import X.C0TUA;
import com.bytedance.ies.nle.editor_jni.INLEListenerCommon;
import com.bytedance.ies.nle.mediapublic.NLEPlayerPublic;
import com.bytedance.ies.nle.mediapublic.nlesession.NLEMediaSessionPublic;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.shortvideo.model.ExtractFramesModel;
import com.ss.android.ugc.aweme.shortvideo.model.FrameItem;
import com.ss.android.ugc.aweme.tools.extract.CustomStickerExtractor;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.maintrack.NLETrackEditorRuntimeImpl;
import com.ss.android.ugc.tools.utils.FileUtils;
import io.reactivex.ObservableEmitter;
import io.reactivex.functions.Action;
import java.io.File;
import java.util.Iterator;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes11.dex */
public class AActionS410S0200000_18 implements Action {
    public final int $t;
    public Object l0;
    public Object l1;

    @Override // io.reactivex.functions.Action
    public final void run() {
        switch (this.$t) {
            case 0:
                run$0(this);
                break;
            case 1:
                run$1(this);
                break;
            case 2:
                run$2(this);
                break;
            case 3:
                run$3(this);
                break;
        }
    }

    public static final void run$3(AActionS410S0200000_18 aActionS410S0200000_18) {
        ((NLETrackEditorRuntimeImpl) aActionS410S0200000_18.l0).getClass();
        ((ObservableEmitter) aActionS410S0200000_18.l1).onComplete();
    }

    public static final void run$2(AActionS410S0200000_18 aActionS410S0200000_18) {
        ((NLEPlayerPublic) ((NLEMediaSessionPublic) aActionS410S0200000_18.l0).LJIIIIZZ()).L0((INLEListenerCommon) ((Ref.ObjectRef) aActionS410S0200000_18.l1).element);
        ((Ref.ObjectRef) aActionS410S0200000_18.l1).element = null;
        ((NLEPlayerPublic) ((NLEMediaSessionPublic) aActionS410S0200000_18.l0).LJIIIIZZ()).destroy();
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x004b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void run$1(Y.AActionS410S0200000_18 r4) {
        /*
            java.lang.Object r1 = r4.l0
            com.ss.android.ugc.aweme.tools.extract.InfiniCustomStickerExtractor r1 = (com.ss.android.ugc.aweme.tools.extract.InfiniCustomStickerExtractor) r1
            com.ss.android.ugc.aweme.shortvideo.infini.CreationData r0 = r1.LJFF
            boolean r0 = com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt.j(r0)
            r3 = 1
            if (r0 != 0) goto L4b
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.publish.ImageSupportDynamicFrameCheckSwitch.LIZ
            com.ss.android.ugc.aweme.shortvideo.infini.CreationData r0 = r1.LJFF
            boolean r0 = com.ss.android.ugc.aweme.publish.ImageSupportDynamicFrameCheckSwitch.LIZ(r0)
            if (r0 != 0) goto L4b
            java.lang.Object r0 = r4.l0
            com.ss.android.ugc.aweme.tools.extract.InfiniCustomStickerExtractor r0 = (com.ss.android.ugc.aweme.tools.extract.InfiniCustomStickerExtractor) r0
            com.ss.android.ugc.aweme.shortvideo.infini.CreationData r0 = r0.LJFF
            com.ss.android.ugc.aweme.shortvideo.infini.InfiniSecurityData r0 = r0.getSafeData()
            com.ss.android.ugc.aweme.shortvideo.model.ExtractFramesModel r1 = r0.getExtractFramesModel()
        L25:
            if (r1 == 0) goto L35
            java.lang.Object r1 = r4.l0
            com.ss.android.ugc.aweme.tools.extract.InfiniCustomStickerExtractor r1 = (com.ss.android.ugc.aweme.tools.extract.InfiniCustomStickerExtractor) r1
            java.lang.String r0 = r1.LJI
            com.ss.android.ugc.tools.utils.FileUtils.LJIJ(r0)
            java.lang.String r0 = r1.LJI
            com.ss.android.ugc.tools.utils.FileUtils.LJIJI(r0)
        L35:
            java.lang.Object r0 = r4.l1
            X.0TUA r0 = (X.C0TUA) r0
            r0.LIZ(r3)
            java.lang.Object r0 = r4.l0
            com.ss.android.ugc.aweme.tools.extract.InfiniCustomStickerExtractor r0 = (com.ss.android.ugc.aweme.tools.extract.InfiniCustomStickerExtractor) r0
            r0.LJII()
            java.lang.Object r0 = r4.l0
            com.ss.android.ugc.aweme.tools.extract.InfiniCustomStickerExtractor r0 = (com.ss.android.ugc.aweme.tools.extract.InfiniCustomStickerExtractor) r0
            r0.LJFF()
            return
        L4b:
            java.lang.Object r0 = r4.l0
            com.ss.android.ugc.aweme.tools.extract.InfiniCustomStickerExtractor r0 = (com.ss.android.ugc.aweme.tools.extract.InfiniCustomStickerExtractor) r0
            com.ss.android.ugc.aweme.shortvideo.infini.CreationData r0 = r0.LJFF
            com.ss.android.ugc.aweme.shortvideo.infini.InfiniProjectData r0 = r0.getEditorData()
            java.util.List r0 = r0.getPackData()
            java.util.Iterator r2 = r0.iterator()
        L5d:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L35
            java.lang.Object r1 = r2.next()
            r0 = r1
            com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData r0 = (com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData) r0
            com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackSecurityData r0 = r0.getSecurityData()
            com.ss.android.ugc.aweme.shortvideo.model.ExtractFramesModel r0 = r0.getExtractFramesModel()
            if (r0 == 0) goto L5d
            goto L25
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.AActionS410S0200000_18.run$1(Y.AActionS410S0200000_18):void");
    }

    public static final void run$0(AActionS410S0200000_18 aActionS410S0200000_18) {
        ExtractFramesModel extractFramesModel = ((CustomStickerExtractor) aActionS410S0200000_18.l0).LJFF.extractFramesModel;
        if (extractFramesModel != null && extractFramesModel.getExtractFramesDir() != null) {
            String extractFramesDir = ((CustomStickerExtractor) aActionS410S0200000_18.l0).LJFF.extractFramesModel.getExtractFramesDir();
            String separator = File.separator;
            Intrinsics.checkNotNullExpressionValue(separator, "separator");
            if (!StringsKt__StringsJVMKt.endsWith$default(extractFramesDir, separator, false, 2, null)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(extractFramesDir);
                sb.append(separator);
                extractFramesDir = StringBuilderCache.release(sb);
            }
            File[] fileArrListFiles = new File(((CustomStickerExtractor) aActionS410S0200000_18.l0).LJI).listFiles();
            if (fileArrListFiles != null && fileArrListFiles.length != 0) {
                Iterator it = ArrayIteratorKt.iterator(fileArrListFiles);
                while (it.hasNext()) {
                    File file = (File) it.next();
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(extractFramesDir);
                    sb2.append(file.getName());
                    String strRelease = StringBuilderCache.release(sb2);
                    FileUtils.LJFF(file.getAbsolutePath(), strRelease);
                    ((CustomStickerExtractor) aActionS410S0200000_18.l0).LJFF.extractFramesModel.addFrameAtLastSegment(new FrameItem(strRelease, 2, -1, false, null, null));
                }
            }
            FileUtils.LJIJ(((CustomStickerExtractor) aActionS410S0200000_18.l0).LJI);
            FileUtils.LJIJI(((CustomStickerExtractor) aActionS410S0200000_18.l0).LJI);
        }
        ((C0TUA) aActionS410S0200000_18.l1).LIZ(true);
        ((CustomStickerExtractor) aActionS410S0200000_18.l0).LJII();
        ((CustomStickerExtractor) aActionS410S0200000_18.l0).LJFF();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AActionS410S0200000_18(Object obj, NLEMediaSessionPublic nLEMediaSessionPublic, Ref.ObjectRef<INLEListenerCommon> objectRef) {
        this.$t = objectRef;
        this.l0 = obj;
        this.l1 = nLEMediaSessionPublic;
    }
}
