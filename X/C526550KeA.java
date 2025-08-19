package X;

import android.content.Context;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.familiar.canvas.CanvasVideoData;
import com.ss.android.ugc.aweme.port.internal.InfiniSaveLocalType;
import com.ss.android.ugc.aweme.port.internal.Task;
import com.ss.android.ugc.aweme.publish.AbsInfiniEditSceneSaveLocalTask;
import com.ss.android.ugc.aweme.publish.AbsSaveTask;
import com.ss.android.ugc.aweme.publish.ImageSaveTask;
import com.ss.android.ugc.aweme.publish.ImageToVideoSaveTask;
import com.ss.android.ugc.aweme.publish.InfiniEditSceneSaveAllPackToVideoTask;
import com.ss.android.ugc.aweme.publish.InfiniEditSceneSaveLocalTask;
import com.ss.android.ugc.aweme.publish.OptimizedInfiniEditSceneSaveAllPackToVideoTask;
import com.ss.android.ugc.aweme.publish.SingleImageSaveTask;
import com.ss.android.ugc.aweme.publish.VideoSaveTask;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0KeA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C526550KeA implements InterfaceC526590KeE {
    public static final C526560KeB LIZIZ = new C526560KeB();
    public static volatile C526550KeA LIZJ;
    public final C0TTH LIZ = new C0TTH();

    public final AbsSaveTask LIZLLL(final Context context, int i, final String str) {
        AbsSaveTask videoSaveTask;
        Intrinsics.checkNotNullParameter(context, "context");
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i == 4) {
                            videoSaveTask = new AbsSaveTask(context, str) { // from class: X.0KOx
                                public CallbackRunnable _d_p;

                                @Override // com.ss.android.ugc.aweme.publish.AbsSaveTask
                                public final void LJIILL() {
                                    C526560KeB.LIZLLL(68, 1, "multi_photo", "local", "video_edit_page");
                                }

                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(context, str);
                                    Intrinsics.checkNotNullParameter(context, "context");
                                }

                                @Override // com.ss.android.ugc.aweme.publish.AbsSaveTask
                                public final Object LJIIZILJ(VideoPublishEditModel videoPublishEditModel, Continuation<? super String> continuation) {
                                    List<String> photoPath;
                                    CanvasVideoData canvasVideoData = videoPublishEditModel.canvasVideoData;
                                    if (canvasVideoData != null) {
                                        photoPath = canvasVideoData.getPhotoPath();
                                    } else {
                                        photoPath = null;
                                    }
                                    Intrinsics.checkNotNull(photoPath);
                                    return String.valueOf(AbsSaveTask.LJIJJ(videoPublishEditModel, photoPath));
                                }
                            };
                        } else {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("Unsupported task type: ");
                            sb.append(i);
                            String strRelease = StringBuilderCache.release(sb);
                            strRelease.toString();
                            throw new IllegalStateException(strRelease);
                        }
                    } else {
                        videoSaveTask = new SingleImageSaveTask(context, str);
                    }
                } else {
                    videoSaveTask = new ImageToVideoSaveTask(context, str);
                }
            } else {
                videoSaveTask = new ImageSaveTask(context, str);
            }
        } else {
            videoSaveTask = new VideoSaveTask(context, str);
        }
        videoSaveTask.g = this.LIZ;
        return videoSaveTask;
    }

    public final AbsInfiniEditSceneSaveLocalTask LIZJ(Context context, InfiniSaveLocalType type, String str, boolean z) {
        AbsInfiniEditSceneSaveLocalTask infiniEditSceneSaveLocalTask;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(type, "type");
        int i = C526670KeM.LIZ[type.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    infiniEditSceneSaveLocalTask = new OptimizedInfiniEditSceneSaveAllPackToVideoTask(context, str, z);
                } else {
                    throw new NoWhenBranchMatchedException();
                }
            } else {
                infiniEditSceneSaveLocalTask = new InfiniEditSceneSaveAllPackToVideoTask(context, str, z);
            }
        } else {
            infiniEditSceneSaveLocalTask = new InfiniEditSceneSaveLocalTask(context, str);
        }
        infiniEditSceneSaveLocalTask.g = this.LIZ;
        return infiniEditSceneSaveLocalTask;
    }

    @Override // X.InterfaceC526590KeE
    public final Task LIZ(Context context, int i, String str, VideoPublishEditModel model, C526620KeH c526620KeH) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(model, "model");
        AbsSaveTask absSaveTaskLIZLLL = LIZLLL(context, i, str);
        absSaveTaskLIZLLL.LIZ(c526620KeH);
        absSaveTaskLIZLLL.LJI(model);
        return absSaveTaskLIZLLL;
    }

    @Override // X.InterfaceC526590KeE
    public final Task<CreationData, String> LIZIZ(Context context, String str, CreationData creationData, InfiniSaveLocalType type, boolean z, InterfaceC526530Ke8<CreationData, String> interfaceC526530Ke8) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        Intrinsics.checkNotNullParameter(type, "type");
        AbsInfiniEditSceneSaveLocalTask absInfiniEditSceneSaveLocalTaskLIZJ = LIZJ(context, type, str, z);
        if (interfaceC526530Ke8 != null) {
            absInfiniEditSceneSaveLocalTaskLIZJ.LIZ(interfaceC526530Ke8);
        }
        absInfiniEditSceneSaveLocalTaskLIZJ.LJI(creationData);
        return absInfiniEditSceneSaveLocalTaskLIZJ;
    }
}
