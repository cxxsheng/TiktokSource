package Y;

import X.C0S2M;
import X.C0SFS;
import X.C1894850zIe;
import X.C1894860zIf;
import X.C2268221DjV;
import X.C500380Jd3;
import X.C719950S5u;
import X.C721230SAs;
import X.InterfaceC427040Gi3;
import X.InterfaceC744940T3x;
import bolts.Continuation;
import bolts.Task;
import bolts.TaskCompletionSource;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.davinci.configs.AwemeAlbumServiceImpl;
import com.ss.android.ugc.aweme.draft.repository.DraftResourceType;
import com.ss.android.ugc.aweme.images.ImageEditBean;
import com.ss.android.ugc.aweme.privewedit.SingleVEImageEditScene;
import com.ss.android.ugc.aweme.services.composer.editor.ClipComposer;
import com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.ImportVideoInfo;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.tools.draft.repository.DraftPathService;
import com.ss.android.ugc.gamora.editor.EditRootScene;
import com.ss.android.ugc.tools.utils.FileAdapterUtils;
import com.ss.ugc.android.editor.core.api.params.EditMedia;
import java.io.File;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS107S1000000_9;
import kotlin.jvm.internal.ALambdaS240S0300000_17;
import kotlin.jvm.internal.ALambdaS490S0200000_17;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes10.dex */
public class ACallableS52S0300000_17 implements Callable {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.$t) {
            case 0:
                return call$0(this);
            case 1:
                return call$1(this);
            case 2:
                return call$2(this);
            case 3:
                return call$3(this);
            default:
                return null;
        }
    }

    public static final Object call$0(ACallableS52S0300000_17 aCallableS52S0300000_17) {
        ((SingleVEImageEditScene) aCallableS52S0300000_17.l0).LLJJIJIIJIL((ImageEditBean) aCallableS52S0300000_17.l1, (Function0) aCallableS52S0300000_17.l2);
        return Unit.INSTANCE;
    }

    public static final Object call$1(ACallableS52S0300000_17 aCallableS52S0300000_17) {
        EditRootScene editRootScene = (EditRootScene) aCallableS52S0300000_17.l0;
        Object obj = ((ArrayList) aCallableS52S0300000_17.l1).get(((C0S2M) aCallableS52S0300000_17.l2).LIZJ);
        Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
        C0S2M c0s2m = (C0S2M) aCallableS52S0300000_17.l2;
        Intrinsics.checkNotNull(c0s2m);
        editRootScene.getClass();
        CreativeMonitorExperiment.LJII("tool_performance_video_decode_info", new ALambdaS240S0300000_17((ImportVideoInfo) obj, editRootScene, c0s2m, 172));
        return Unit.INSTANCE;
    }

    public static final Object call$2(ACallableS52S0300000_17 aCallableS52S0300000_17) {
        String str;
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        C1894860zIf c1894860zIfLIZ = ((C1894850zIe) aCallableS52S0300000_17.l0).LIZ();
        C0SFS c0sfs = (C0SFS) aCallableS52S0300000_17.l1;
        if (c0sfs != null && (str = (String) c0sfs.LJ.getValue()) != null) {
            ALambdaS107S1000000_9 aLambdaS107S1000000_9 = new ALambdaS107S1000000_9(str, 10);
            C0SFS c0sfs2 = (C0SFS) aCallableS52S0300000_17.l1;
            final ALambdaS490S0200000_17 aLambdaS490S0200000_17 = new ALambdaS490S0200000_17(taskCompletionSource, (TaskCompletionSource<List<C719950S5u>>) c0sfs2, (C0SFS) 412);
            c0sfs2.getClass();
            Task.callInBackground(new ACallableS404S0100000_17(c0sfs2, 0)).continueWith(new Continuation() { // from class: X.02hY
                @Override // bolts.Continuation
                public final Object then(Task task) {
                    aLambdaS490S0200000_17.invoke(Boolean.valueOf(task.isCompleted()));
                    return Unit.INSTANCE;
                }
            });
            taskCompletionSource.getTask().continueWithTask(new AContinuationS191S0300000_37(c1894860zIfLIZ, (C1894850zIe) aCallableS52S0300000_17.l0, aLambdaS107S1000000_9, 1), c1894860zIfLIZ).onSuccess(new AContinuationS295S0200000_1((Function1) aCallableS52S0300000_17.l2, aLambdaS107S1000000_9, 1), Task.UI_THREAD_EXECUTOR, c1894860zIfLIZ);
        }
        return Unit.INSTANCE;
    }

    public static final Object call$3(ACallableS52S0300000_17 aCallableS52S0300000_17) {
        String fileUri;
        List<EditMedia> list = (List) aCallableS52S0300000_17.l0;
        InterfaceC744940T3x interfaceC744940T3x = (InterfaceC744940T3x) aCallableS52S0300000_17.l1;
        AwemeAlbumServiceImpl awemeAlbumServiceImpl = (AwemeAlbumServiceImpl) aCallableS52S0300000_17.l2;
        for (EditMedia editMedia : list) {
            String name = new File(editMedia.getPath()).getName();
            Object data = interfaceC744940T3x.getData();
            if (data instanceof CreationData) {
                String strLJIILIIL = FileAdapterUtils.LJIILIIL(editMedia.getPath(), true);
                Intrinsics.checkNotNull(name);
                awemeAlbumServiceImpl.getClass();
                int iLastIndexOf$default = StringsKt__StringsKt.lastIndexOf$default((CharSequence) name, '.', 0, false, 6, (Object) null);
                if (iLastIndexOf$default <= 0 || iLastIndexOf$default >= name.length() - 1) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(name);
                    sb.append('.');
                    sb.append(strLJIILIIL);
                    name = StringBuilderCache.release(sb);
                }
                InterfaceC427040Gi3 interfaceC427040Gi3LJLL = C2268221DjV.LIZ().LJLL();
                String creationId = ((BaseShortVideoContext) data).getEditContextModel().getCreationId();
                if (creationId == null) {
                    creationId = C500380Jd3.LIZ();
                }
                DraftPathService draftPathServiceLJ = interfaceC427040Gi3LJLL.LJ(creationId);
                String path = editMedia.getPath();
                Intrinsics.checkNotNull(name);
                File fileLIZJ = draftPathServiceLJ.LIZJ(path, name, DraftResourceType.ADVANCED_EDIT);
                ClipComposer clipComposer = (ClipComposer) ((LinkedHashMap) C721230SAs.LJIIZILJ).get(editMedia.getInfiniComposerID());
                if (clipComposer != null) {
                    if (fileLIZJ == null || (fileUri = fileLIZJ.getPath()) == null) {
                        fileUri = clipComposer.getFileUri();
                    }
                    clipComposer.setFileUrl(fileUri);
                }
            } else if (data instanceof VideoPublishEditModel) {
                DraftPathService draftPathServiceLIZ = C2268221DjV.LIZ().LJLL().LIZ((VideoPublishEditModel) data);
                String path2 = editMedia.getPath();
                Intrinsics.checkNotNull(name);
                draftPathServiceLIZ.LIZJ(path2, name, DraftResourceType.ADVANCED_EDIT);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ACallableS52S0300000_17(Object obj, SingleVEImageEditScene singleVEImageEditScene, ImageEditBean imageEditBean, Function0<Unit> function0) {
        this.$t = function0;
        this.l0 = obj;
        this.l1 = singleVEImageEditScene;
        this.l2 = imageEditBean;
    }
}
