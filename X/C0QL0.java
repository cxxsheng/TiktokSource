package X;

import android.os.Bundle;
import android.text.TextUtils;
import android.widget.TextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.album.MvChoosePhotoScene;
import com.ss.android.ugc.aweme.album.model.AvAlbumTab;
import com.ss.android.ugc.aweme.album.model.ChooseMediaViewModel;
import com.ss.android.ugc.aweme.album.model.MyMediaModel;
import com.ss.android.ugc.aweme.album.utils.AlbumExtensionKt;
import com.ss.android.ugc.aweme.album.utils.AvAlbumMobUtilsKt;
import com.ss.android.ugc.aweme.mediachoose.helper.MediaModel;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.MutableSharedFlow;

/* renamed from: X.0QL0, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0QL0 implements InterfaceC540200L0l {
    public final /* synthetic */ MvChoosePhotoScene LIZ;

    public C0QL0(MvChoosePhotoScene mvChoosePhotoScene) {
        this.LIZ = mvChoosePhotoScene;
    }

    @Override // X.InterfaceC540200L0l
    public final void LIZ(C099G c099g, boolean z) {
        InterfaceC526270Kdi albumRecommendApi;
        boolean z2;
        String str;
        MutableSharedFlow<List<C099G>> mutableSharedFlow;
        List<List<C099G>> replayCache;
        if (c099g == null) {
            return;
        }
        C418110GKw c418110GKw = C418110GKw.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AlbumChooseCallback onClick() called with: model = ");
        sb.append(c099g.LIZ());
        sb.append(", isClick = ");
        sb.append(z);
        sb.append(", loadFlag = ");
        sb.append(24);
        sb.append(", refreshAll = ");
        sb.append(true);
        C1G59.LIZLLL(c418110GKw, "MediaRepoManager", StringBuilderCache.release(sb));
        Lazy lazy = AlbumExtensionKt.LIZ;
        ArrayList arrayList = new ArrayList(c099g.LIZJ);
        if (this.LIZ.tabData.LIZLLL(AvAlbumTab.PHOTO)) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("isPhotoLoaded updatePhotoMediaList ");
            sb2.append(((ArrayList) c099g.LIZJ).size());
            C1G59.LIZLLL(c418110GKw, "MediaRepoManager", StringBuilderCache.release(sb2));
            ChooseMediaViewModel mChooseMediaViewModel = this.LIZ.getMChooseMediaViewModel();
            if (mChooseMediaViewModel != null) {
                String key = c099g.LIZ;
                Intrinsics.checkNotNullExpressionValue(key, "key");
                mChooseMediaViewModel.f8571m.setValue(new C526060KdN(arrayList, true, key, null, 8));
                mChooseMediaViewModel.b.clear();
                mChooseMediaViewModel.b.addAll(arrayList);
                if (mChooseMediaViewModel.w == 3) {
                    mChooseMediaViewModel.zl1(mChooseMediaViewModel.b, null);
                }
            }
        }
        if (this.LIZ.tabData.LIZLLL(AvAlbumTab.LIVEPHOTO)) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("isPhotoLoaded updateLivePhotoMediaList ");
            sb3.append(((ArrayList) c099g.LIZJ).size());
            C1G59.LIZLLL(c418110GKw, "MediaRepoManager", StringBuilderCache.release(sb3));
            ChooseMediaViewModel mChooseMediaViewModel2 = this.LIZ.getMChooseMediaViewModel();
            if (mChooseMediaViewModel2 != null) {
                ArrayList arrayList2 = new ArrayList();
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    Object next = it.next();
                    if (((MediaModel) next).isLivePhotoType()) {
                        arrayList2.add(next);
                    }
                }
                ArrayList arrayList3 = new ArrayList(arrayList2);
                String key2 = c099g.LIZ;
                Intrinsics.checkNotNullExpressionValue(key2, "key");
                mChooseMediaViewModel2.Il1(key2, true, arrayList3);
            }
        }
        C672940QKz c672940QKz = this.LIZ.tabData;
        AvAlbumTab avAlbumTab = AvAlbumTab.VIDEO;
        if (c672940QKz.LIZLLL(avAlbumTab)) {
            C418110GKw c418110GKw2 = C418110GKw.LIZIZ;
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("isVideoLoaded updateVideoMediaList ");
            sb4.append(((ArrayList) c099g.LIZLLL).size());
            C1G59.LIZLLL(c418110GKw2, "MediaRepoManager", StringBuilderCache.release(sb4));
            ChooseMediaViewModel mChooseMediaViewModel3 = this.LIZ.getMChooseMediaViewModel();
            if (mChooseMediaViewModel3 != null) {
                ArrayList arrayList4 = new ArrayList(c099g.LIZLLL);
                String key3 = c099g.LIZ;
                Intrinsics.checkNotNullExpressionValue(key3, "key");
                mChooseMediaViewModel3.l.setValue(new C526060KdN(arrayList4, true, key3, null, 8));
                mChooseMediaViewModel3.c.clear();
                mChooseMediaViewModel3.c.addAll(arrayList4);
                if (mChooseMediaViewModel3.w == 2) {
                    mChooseMediaViewModel3.zl1(mChooseMediaViewModel3.c, null);
                }
            }
        }
        C672940QKz c672940QKz2 = this.LIZ.tabData;
        AvAlbumTab avAlbumTab2 = AvAlbumTab.ALL;
        if (c672940QKz2.LIZLLL(avAlbumTab2)) {
            C418110GKw c418110GKw3 = C418110GKw.LIZIZ;
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("isVideoLoaded && isPhotoLoaded updateAllMediaList ");
            sb5.append(c099g.LIZ());
            C1G59.LIZLLL(c418110GKw3, "MediaRepoManager", StringBuilderCache.release(sb5));
            ChooseMediaViewModel mChooseMediaViewModel4 = this.LIZ.getMChooseMediaViewModel();
            if (mChooseMediaViewModel4 != null) {
                ArrayList arrayList5 = new ArrayList(c099g.LIZIZ);
                String key4 = c099g.LIZ;
                Intrinsics.checkNotNullExpressionValue(key4, "key");
                mChooseMediaViewModel4.k.setValue(new C526060KdN(arrayList5, true, key4, null, 8));
                mChooseMediaViewModel4.d.clear();
                mChooseMediaViewModel4.d.addAll(arrayList5);
                if (mChooseMediaViewModel4.w == 1) {
                    mChooseMediaViewModel4.zl1(mChooseMediaViewModel4.d, null);
                }
            }
        }
        if (this.LIZ.tabData.LIZLLL(avAlbumTab2)) {
            InterfaceC526270Kdi albumRecommendApi2 = this.LIZ.getAlbumRecommendApi();
            if (albumRecommendApi2 != null) {
                List<MyMediaModel> list = c099g.LIZIZ;
                Intrinsics.checkNotNullExpressionValue(list, "getAllList(...)");
                String key5 = c099g.LIZ;
                Intrinsics.checkNotNullExpressionValue(key5, "key");
                albumRecommendApi2.VI0(key5, list);
            }
        } else if (this.LIZ.tabData.LIZLLL(AvAlbumTab.PHOTO)) {
            InterfaceC526270Kdi albumRecommendApi3 = this.LIZ.getAlbumRecommendApi();
            if (albumRecommendApi3 != null) {
                List<MyMediaModel> photoList = c099g.LIZJ;
                Intrinsics.checkNotNullExpressionValue(photoList, "photoList");
                String key6 = c099g.LIZ;
                Intrinsics.checkNotNullExpressionValue(key6, "key");
                albumRecommendApi3.VI0(key6, photoList);
            }
        } else if (this.LIZ.tabData.LIZLLL(avAlbumTab)) {
            InterfaceC526270Kdi albumRecommendApi4 = this.LIZ.getAlbumRecommendApi();
            if (albumRecommendApi4 != null) {
                List<MyMediaModel> videoList = c099g.LIZLLL;
                Intrinsics.checkNotNullExpressionValue(videoList, "videoList");
                String key7 = c099g.LIZ;
                Intrinsics.checkNotNullExpressionValue(key7, "key");
                albumRecommendApi4.VI0(key7, videoList);
            }
        } else if (this.LIZ.tabData.LIZLLL(AvAlbumTab.LIVEPHOTO) && (albumRecommendApi = this.LIZ.getAlbumRecommendApi()) != null) {
            List<MyMediaModel> livephotoList = c099g.LJ;
            Intrinsics.checkNotNullExpressionValue(livephotoList, "livephotoList");
            String key8 = c099g.LIZ;
            Intrinsics.checkNotNullExpressionValue(key8, "key");
            albumRecommendApi.VI0(key8, livephotoList);
        }
        if (!TextUtils.isEmpty(c099g.LIZ)) {
            MvChoosePhotoScene mvChoosePhotoScene = this.LIZ;
            TextView textView = mvChoosePhotoScene.titleTextView;
            if (textView != null) {
                String str2 = mvChoosePhotoScene.getAvAlbumModel().w4;
                if (str2 == null) {
                    str2 = c099g.LIZ;
                }
                textView.setText(str2);
            }
            this.LIZ.currentAlbumTagKey = c099g.LIZ;
        }
        MvChoosePhotoScene mvChoosePhotoScene2 = this.LIZ;
        long j = mvChoosePhotoScene2.pageLoadAtTime;
        ChooseMediaViewModel mChooseMediaViewModel5 = mvChoosePhotoScene2.getMChooseMediaViewModel();
        if (mChooseMediaViewModel5 != null && (mutableSharedFlow = mChooseMediaViewModel5.f) != null && (replayCache = mutableSharedFlow.getReplayCache()) != null && (!replayCache.isEmpty())) {
            z2 = true;
        } else {
            z2 = false;
        }
        AvAlbumMobUtilsKt.LJJIJLIJ(c099g, j, z2);
        MvChoosePhotoScene mvChoosePhotoScene3 = this.LIZ;
        if (!mvChoosePhotoScene3.hasMobMvEnterAlbum) {
            mvChoosePhotoScene3.hasMobMvEnterAlbum = true;
            Bundle arguments = mvChoosePhotoScene3.getArguments();
            c099g.LIZ();
            AvAlbumMobUtilsKt.LJJIIZ(arguments);
        }
        this.LIZ.pageLoadAtTime = System.currentTimeMillis();
        if (z) {
            this.LIZ.animAlbumTabImg(false);
            if (Intrinsics.areEqual(this.LIZ.getAllKey(), c099g.LIZ)) {
                str = "default";
            } else {
                str = "other";
            }
            AvAlbumMobUtilsKt.LJJIII(this.LIZ.getAvAlbumModel().c, str);
            if (this.LIZ.getChooseAlbumFragmentLazy() != null) {
                this.LIZ.changeAlbumSceneAccessibility(true);
            }
        }
    }
}
