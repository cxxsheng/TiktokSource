package Y;

import X.C03D9;
import X.C1328810kZg;
import X.C1385110m2U;
import android.text.TextUtils;
import bolts.Continuation;
import bolts.Task;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.socialbase.downloader.depend.AbsDownloadListener;
import com.ss.android.socialbase.downloader.exception.BaseException;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.ugc.aweme.discover.model.Commerce3DVideo;
import com.ss.android.ugc.aweme.download.component_api.AbsDownloadTask;
import com.ss.android.ugc.aweme.download.component_api.DownloadServiceManager;
import com.ss.android.ugc.aweme.sticker.interact.animator.mention.AtFriendsViewModel;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import com.ss.android.ugc.playerkit.model.PrepareData;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes24.dex */
public class AContinuationS68S1200000_29 implements Continuation {
    public final int $t;
    public Object l1;
    public Object l2;
    public String s0;

    @Override // bolts.Continuation
    public final Object then(Task task) {
        switch (this.$t) {
            case 0:
                return then$0(this, task);
            case 1:
                return then$1(this, task);
            default:
                return null;
        }
    }

    public static final Object then$0(AContinuationS68S1200000_29 aContinuationS68S1200000_29, Task task) {
        List<String> listEmptyList;
        List list = (List) aContinuationS68S1200000_29.l1;
        String str = ((C1328810kZg) aContinuationS68S1200000_29.l2).LJIIZILJ;
        String str2 = aContinuationS68S1200000_29.s0;
        final C1328810kZg c1328810kZg = (C1328810kZg) aContinuationS68S1200000_29.l2;
        AbsDownloadListener absDownloadListener = new AbsDownloadListener() { // from class: X.0kaK
            @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
            public final void onSuccessed(DownloadInfo downloadInfo) {
                String strRelease;
                if (downloadInfo == null) {
                    strRelease = "";
                } else {
                    String savePath = downloadInfo.getSavePath();
                    if (savePath != null && StringsKt__StringsJVMKt.endsWith$default(savePath, "/", false, 2, null)) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(downloadInfo.getSavePath());
                        sb.append(downloadInfo.getName());
                        strRelease = StringBuilderCache.release(sb);
                    } else {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append(downloadInfo.getSavePath());
                        sb2.append(File.separator);
                        sb2.append(downloadInfo.getName());
                        strRelease = StringBuilderCache.release(sb2);
                    }
                }
                if (!TextUtils.isEmpty(strRelease)) {
                    C1328810kZg c1328810kZg2 = c1328810kZg;
                    if (c1328810kZg2.LJIJ == null) {
                        PrepareData prepareData = new PrepareData(strRelease);
                        if (!PlayerSettingCenter.INSTANCE.getEnableRawUrlIdFix()) {
                            prepareData.LJJ = strRelease;
                        }
                        prepareData.LJJL = false;
                        prepareData.LJJJLL = "commerce_3d";
                        prepareData.LJIIIIZZ = new InterfaceC20089313cG() { // from class: X.0kaL
                            @Override // X.InterfaceC20089313cG
                            public final String getFirstFrameKey() {
                                return null;
                            }

                            @Override // X.InterfaceC20089313cG
                            public final String getPrepareKey() {
                                return null;
                            }

                            @Override // X.InterfaceC20089313cG
                            public final /* synthetic */ boolean isConfigEquals(InterfaceC20089313cG interfaceC20089313cG) {
                                return C20084313bS.LIZ(this, interfaceC20089313cG);
                            }

                            @Override // X.InterfaceC20089313cG
                            public final boolean isLoop() {
                                return false;
                            }

                            @Override // X.InterfaceC20089313cG
                            public final boolean isPlayLoop() {
                                return false;
                            }
                        };
                        c1328810kZg2.LJIJ = prepareData;
                    }
                    C1328810kZg c1328810kZg3 = c1328810kZg;
                    c1328810kZg3.LJIILIIL = true;
                    c1328810kZg3.LIZ();
                }
            }

            @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
            public final void onFailed(DownloadInfo downloadInfo, BaseException baseException) {
                String cid;
                Commerce3DVideo commerce3DVideo = c1328810kZg.LJIILJJIL;
                if (commerce3DVideo != null) {
                    cid = commerce3DVideo.getCid();
                } else {
                    cid = null;
                }
                C0WOE.LIZJ(cid);
            }
        };
        if (list != null && !list.isEmpty()) {
            if (list.size() > 1) {
                listEmptyList = list.subList(1, list.size());
            } else {
                listEmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
            DownloadServiceManager downloadServiceManager = DownloadServiceManager.INSTANCE;
            AbsDownloadTask absDownloadTaskWith = downloadServiceManager.getDownloadService().with((String) list.get(0));
            absDownloadTaskWith.LIZJ(listEmptyList);
            absDownloadTaskWith.name(str2);
            absDownloadTaskWith.savePath(str);
            absDownloadTaskWith.retryCount(3);
            absDownloadTaskWith.LJJIJIIJIL = 3;
            absDownloadTaskWith.monitorScene("challenge_3d_video");
            absDownloadTaskWith.autoRemoveListener(downloadServiceManager.isAutoRemoveListener());
            absDownloadTaskWith.mainThreadListener(absDownloadListener);
            absDownloadTaskWith.download();
        }
        return Unit.INSTANCE;
    }

    public static final Object then$1(AContinuationS68S1200000_29 aContinuationS68S1200000_29, Task task) {
        if (!task.isFaulted() && !task.isCancelled()) {
            AtFriendsViewModel atFriendsViewModel = (AtFriendsViewModel) aContinuationS68S1200000_29.l1;
            atFriendsViewModel.LJI = true;
            ((ArrayList) atFriendsViewModel.LJ).addAll(((C1385110m2U) task.getResult()).LIZ);
            if (((ArrayList) ((AtFriendsViewModel) aContinuationS68S1200000_29.l1).LJ).isEmpty()) {
                AtFriendsViewModel.LJ((AtFriendsViewModel) aContinuationS68S1200000_29.l1, aContinuationS68S1200000_29.s0);
            }
        } else {
            AtFriendsViewModel.LJ((AtFriendsViewModel) aContinuationS68S1200000_29.l1, aContinuationS68S1200000_29.s0);
        }
        AtFriendsViewModel atFriendsViewModel2 = (AtFriendsViewModel) aContinuationS68S1200000_29.l1;
        List list = (List) aContinuationS68S1200000_29.l2;
        String str = aContinuationS68S1200000_29.s0;
        atFriendsViewModel2.getClass();
        Task taskContinueWithTask = Task.callInBackground(new C03D9(atFriendsViewModel2, str, list)).continueWithTask(new AContinuationS663S0100000_12(atFriendsViewModel2, 26), Task.UI_THREAD_EXECUTOR);
        Intrinsics.checkNotNullExpressionValue(taskContinueWithTask, "continueWithTask(...)");
        return taskContinueWithTask;
    }

    public AContinuationS68S1200000_29(Object obj, String str, Object obj2, int i) {
        this.$t = i;
        this.l1 = obj;
        this.l2 = obj2;
        this.s0 = str;
    }
}
