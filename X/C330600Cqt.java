package X;

import android.content.Context;
import android.os.SystemClock;
import androidx.core.app.ComponentActivity;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.bytedance.android.ec.host.api.player.PlayInfo;
import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.android.ec.model.GalleryMediaModel;
import com.bytedance.android.shopping.anchorv3.detail.widget.VideoHolder;
import com.bytedance.android.shopping.anchorv3.detail.widget.playerblock.PlayerBlock;
import com.bytedance.android.shopping.gallery2.playerblockcompat.GalleryViewerPlayerBlockCompat;
import com.bytedance.android.shopping.utils.GalleryEventUtil;
import com.bytedance.android.ui.ec.widget.photodraweeview.OnDismissListener;
import com.bytedance.android.ui.ec.widget.photodraweeview.OnPageSelectedListener;
import com.bytedance.android.ui.ec.widget.photodraweeview.PhotoViewerDialog;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.AFLambdaS303S0000000_7;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Cqt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C330600Cqt {
    public static final C330600Cqt LIZ = new C330600Cqt();

    public static void LIZ(Context context, List videos, List images, List titlesList, int i, boolean z) {
        final VideoHolder videoHolder;
        InterfaceC333440CvT interfaceC333440CvT;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(videos, "videos");
        Intrinsics.checkNotNullParameter(images, "images");
        Intrinsics.checkNotNullParameter(titlesList, "titlesList");
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(images);
        if (images.size() + (!videos.isEmpty() ? 1 : 0) == 0) {
            return;
        }
        String str = "";
        if (!videos.isEmpty()) {
            PlayInfo playInfo = (PlayInfo) videos.get(0);
            videoHolder = videoHolder;
            VideoHolder videoHolder2 = new VideoHolder(context, null, false, false, 30);
            ECUrlModel eCUrlModel = new ECUrlModel();
            String posterUrl = playInfo.getPosterUrl();
            if (posterUrl == null) {
                posterUrl = "";
            }
            eCUrlModel.setUrlList(CollectionsKt__CollectionsJVMKt.listOf(posterUrl));
            videoHolder.LJI(playInfo, eCUrlModel, AFLambdaS303S0000000_7.get$arr$(717));
            videoHolder.LIZJ();
        } else {
            videoHolder = null;
        }
        if (context instanceof FragmentActivity) {
            ((ComponentActivity) context).getLifecycle().addObserver(new ByteXGenericLifecycleObserver(videoHolder) { // from class: X.0CpB
                public final VideoHolder a;

                @Override // androidx.lifecycle.LifecycleEventObserver
                public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                    if (event == Lifecycle.Event.ON_PAUSE) {
                        pauseVideo();
                    }
                }

                @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
                public final void pauseVideo() {
                    PlayerBlock playerBlock;
                    VideoHolder videoHolder3 = this.a;
                    if (videoHolder3 != null && (playerBlock = videoHolder3.l) != null) {
                        playerBlock.LJJ(false);
                    }
                }

                {
                    this.a = videoHolder;
                }
            });
        }
        if (!z && (!videos.isEmpty())) {
            if (!images.isEmpty()) {
                arrayList.add(0, images.get(0));
            } else {
                String posterUrl2 = ((PlayInfo) videos.get(0)).getPosterUrl();
                if (posterUrl2 != null) {
                    str = posterUrl2;
                }
                arrayList.add(0, str);
            }
        }
        if (videoHolder instanceof InterfaceC333440CvT) {
            interfaceC333440CvT = videoHolder;
        } else {
            interfaceC333440CvT = null;
        }
        final GalleryViewerPlayerBlockCompat galleryViewerPlayerBlockCompat = new GalleryViewerPlayerBlockCompat(context);
        galleryViewerPlayerBlockCompat.setVideoProvider(interfaceC333440CvT);
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            String str2 = (String) it.next();
            GalleryMediaModel galleryMediaModel = new GalleryMediaModel();
            galleryMediaModel.setUrl(str2);
            arrayList2.add(galleryMediaModel);
        }
        galleryViewerPlayerBlockCompat.setMedias(arrayList2, z);
        if (z) {
            galleryViewerPlayerBlockCompat.setIsTabIndicatorVisible(false);
        }
        galleryViewerPlayerBlockCompat.setOnDismissListener(new OnDismissListener() { // from class: X.0Cqo
            /* JADX WARN: Type inference failed for: r0v3, types: [com.bytedance.android.ec.host.api.player.IPlayAbility, com.ss.android.videoshop.api.IVideoPlayListener$Stub] */
            @Override // com.bytedance.android.ui.ec.widget.photodraweeview.OnDismissListener
            public final void onDismiss(int i2) {
                PlayerBlock playerBlock;
                VideoHolder videoHolder3 = videoHolder;
                if (videoHolder3 != null && (playerBlock = videoHolder3.l) != null) {
                    long jElapsedRealtime = SystemClock.elapsedRealtime();
                    InterfaceC329470Cp4 interfaceC329470Cp4 = playerBlock.a;
                    if (interfaceC329470Cp4 != null) {
                        interfaceC329470Cp4.LJ(jElapsedRealtime - playerBlock.y, playerBlock.getFromEntrance());
                    }
                    playerBlock.y = jElapsedRealtime;
                    ?? r0 = playerBlock.f7025m;
                    if (r0 != 0) {
                        r0.release();
                    }
                }
                GalleryEventUtil.LIZIZ(galleryViewerPlayerBlockCompat.getCurrentPosition(), "willDismiss");
            }
        });
        galleryViewerPlayerBlockCompat.setOnPageSelectedListener(new OnPageSelectedListener() { // from class: X.0Cr0
            @Override // com.bytedance.android.ui.ec.widget.photodraweeview.OnPageSelectedListener
            public final void onPageSelected(int i2) {
                GalleryEventUtil.LIZIZ(i2, "didSwipe");
            }
        });
        galleryViewerPlayerBlockCompat.getTitleIndicator().setData(titlesList);
        PhotoViewerDialog.showAnimated$default(galleryViewerPlayerBlockCompat, i, null, 2, null);
    }
}
