package X;

import androidx.lifecycle.DefaultLifecycleObserver;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.IRelatedVideoService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.longvideo.LVideoMetaAppointmentInfo;
import com.ss.android.ugc.aweme.lvideo.theater.model.TopicCardAppointStruct;
import com.ss.android.ugc.aweme.lvideo.theater.newui.factory.block.recommend.submodule.HolderRootVM;
import com.ss.android.ugc.aweme.lvideo.theater.newui.factory.block.recommend.submodule.bottom.BottomAppointBtnPresenter;
import com.ss.ugc.aweme.AlbumInfoStruct;
import com.ss.ugc.aweme.LVideoBriefStruct;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.StateFlow;

/* renamed from: X.09Fo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2383709Fo implements DefaultLifecycleObserver, ByteXGenericLifecycleObserver {
    public final /* synthetic */ BottomAppointBtnPresenter a;

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final /* synthetic */ void onCreate(LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "owner");
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final /* synthetic */ void onDestroy(LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "owner");
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final /* synthetic */ void onPause(LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "owner");
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final /* synthetic */ void onStart(LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "owner");
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final /* synthetic */ void onStop(LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "owner");
    }

    public C2383709Fo(BottomAppointBtnPresenter bottomAppointBtnPresenter) {
        this.a = bottomAppointBtnPresenter;
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final void onResume(LifecycleOwner owner) {
        Aweme aweme;
        LVideoBriefStruct lVideoBriefStruct;
        AlbumInfoStruct albumInfoStruct;
        String str;
        TopicCardAppointStruct topicCardAppointStruct;
        Intrinsics.checkNotNullParameter(owner, "owner");
        C2383509Fm c2383509Fm = this.a.b;
        if (c2383509Fm != null && (aweme = c2383509Fm.b) != null && (lVideoBriefStruct = aweme.lvideoBrief) != null && (albumInfoStruct = lVideoBriefStruct.albumInfo) != null && (str = albumInfoStruct.albumId) != null) {
            IRelatedVideoService.Companion.get().LJIJJ();
            StateFlow<LVideoMetaAppointmentInfo> stateFlowLJ = C2384709Fy.LIZ.LJ(str);
            if (stateFlowLJ != null && stateFlowLJ.getValue() != null) {
                C2383509Fm c2383509Fm2 = this.a.b;
                if (c2383509Fm2 != null && (topicCardAppointStruct = c2383509Fm2.c) != null) {
                    topicCardAppointStruct.setAppointmentInfo(stateFlowLJ.getValue());
                }
                HolderRootVM holderRootVMU = this.a.U();
                if (holderRootVMU != null) {
                    holderRootVMU.cl1(this.a.b);
                }
            }
            this.a.getClass();
            this.a.getClass();
        }
    }
}
