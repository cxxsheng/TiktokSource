package X;

import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.lifecycle.ViewModel;
import com.ixigua.create.publish.video.coverpick.other.entity.AlbumInfoSet$MediaInfo;
import com.ixigua.create.publish.video.coverpick.other.entity.AlbumInfoSet$VideoInfo;
import com.ixigua.create.publish.video.coverpick.other.entity.VideoAttachment;
import com.ixigua.xgmediachooser.chooser.NewXGMediaChooserFragment;
import com.ixigua.xgmediachooser.chooser.view.permission.MediaChooserPermissionController;
import com.ixigua.xgmediachooser.other.GalleryRequest;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.shortvideo.permission.CreativePermissionManager;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;

/* renamed from: X.0wCM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1775630wCM extends ViewModel implements CoroutineScope, ByteXGenericLifecycleObserver {
    public NewXGMediaChooserFragment b;
    public volatile C1775640wCN l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f3742m;
    public GalleryRequest n;
    public final /* synthetic */ CoroutineScope a = CoroutineScopeKt.MainScope();
    public final MutableLiveData<List<C1775640wCN>> c = new MutableLiveData<>();
    public final List<C1775640wCN> d = new ArrayList();
    public final List<AlbumInfoSet$MediaInfo> e = new ArrayList();
    public final MutableLiveData<List<AlbumInfoSet$MediaInfo>> f = new MutableLiveData<>();
    public final MutableLiveData<List<AlbumInfoSet$MediaInfo>> g = new MutableLiveData<>();
    public final List<AlbumInfoSet$MediaInfo> h = new ArrayList();
    public final MutableLiveData<List<AlbumInfoSet$MediaInfo>> i = new MutableLiveData<>();
    public final MutableLiveData<GalleryRequest> j = new MutableLiveData<>();
    public final HashMap<String, List<AlbumInfoSet$MediaInfo>> k = new HashMap<>();

    @Override // kotlinx.coroutines.CoroutineScope
    public final CoroutineContext getCoroutineContext() {
        return this.a.getCoroutineContext();
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_RESUME) {
            onResume();
        }
    }

    public final FragmentActivity getActivity() {
        NewXGMediaChooserFragment newXGMediaChooserFragment = this.b;
        if (newXGMediaChooserFragment != null) {
            return newXGMediaChooserFragment.getActivity();
        }
        return null;
    }

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        CoroutineScopeKt.cancel$default(this, null, 1, null);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public final void onResume() {
        MediaChooserPermissionController mediaChooserPermissionController;
        NewXGMediaChooserFragment newXGMediaChooserFragment = this.b;
        if (newXGMediaChooserFragment != null) {
            if (CreativePermissionManager.LJIIIIZZ(12, newXGMediaChooserFragment.getActivity())) {
                newXGMediaChooserFragment.wV(false);
                newXGMediaChooserFragment.Lh();
                return;
            }
            newXGMediaChooserFragment.wV(true);
            if (newXGMediaChooserFragment.n || (mediaChooserPermissionController = newXGMediaChooserFragment.r) == null) {
                return;
            }
            mediaChooserPermissionController.LIZIZ();
        }
    }

    public C1775630wCM() {
        new Bundle();
        this.n = new GalleryRequest();
    }

    public static VideoAttachment al1(AlbumInfoSet$VideoInfo albumInfoSet$VideoInfo) {
        Intrinsics.checkNotNullParameter(albumInfoSet$VideoInfo, "<this>");
        VideoAttachment videoAttachment = new VideoAttachment();
        videoAttachment.b = albumInfoSet$VideoInfo.getId();
        videoAttachment.h = albumInfoSet$VideoInfo.getVideoPath();
        videoAttachment.k = albumInfoSet$VideoInfo.getDuration();
        videoAttachment.f8207m = albumInfoSet$VideoInfo.getHeight();
        videoAttachment.l = albumInfoSet$VideoInfo.getWidth();
        videoAttachment.c = "";
        videoAttachment.d = "";
        Intrinsics.checkNotNull(videoAttachment);
        return videoAttachment;
    }

    public final void Zk1(C1775640wCN bucketInfo) {
        Intrinsics.checkNotNullParameter(bucketInfo, "bucketInfo");
        this.l = bucketInfo;
        if (!Intrinsics.areEqual(bucketInfo.LJ, "audio_all_bucket") && !Intrinsics.areEqual(bucketInfo.LJ, "image_all_bucket") && !Intrinsics.areEqual(bucketInfo.LJ, "video_all_bucket") && !Intrinsics.areEqual(bucketInfo.LJ, "media_all_bucket")) {
            this.g.setValue(this.k.get(bucketInfo.LJ));
        } else {
            this.g.setValue(this.e);
        }
    }

    public static C1775640wCN Yk1(AlbumInfoSet$MediaInfo media, Boolean bool) {
        String parentName;
        String parentPath;
        Intrinsics.checkNotNullParameter(media, "media");
        C1775640wCN c1775640wCN = new C1775640wCN();
        Boolean bool2 = Boolean.TRUE;
        if (Intrinsics.areEqual(bool, bool2)) {
            parentName = "我的相册";
        } else {
            parentName = media.getParentName();
            Intrinsics.checkNotNullExpressionValue(parentName, "getParentName(...)");
        }
        c1775640wCN.LIZ = parentName;
        c1775640wCN.LIZJ = media.getShowImagePath();
        c1775640wCN.LIZLLL = Intrinsics.areEqual(bool, bool2);
        if (Intrinsics.areEqual(bool, bool2)) {
            parentPath = "media_all_bucket";
        } else {
            parentPath = media.getParentPath();
        }
        c1775640wCN.LJ = parentPath;
        return c1775640wCN;
    }
}
