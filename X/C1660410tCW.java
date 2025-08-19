package X;

import android.view.View;
import android.widget.ImageView;
import com.bytedance.ies.ugc.aweme.ab.NoteRemoveExperiment;
import com.bytedance.ies.ugc.aweme.horizon.viewholder.FeedShareHorizonSlidesViewHolder;
import com.bytedance.ies.ugc.aweme.horizon.viewholder.HorizonSlidesViewHolder;
import com.bytedance.ies.ugc.aweme.photos.service.ISlidesService;
import com.bytedance.ies.ugc.aweme.photos.service.PhotosService;
import com.bytedance.ies.ugc.aweme.slides.api.SlidesPhotosMultiBitrateApi;
import com.bytedance.ies.ugc.aweme.slides.model.SlidesPhotosMultiBitrateParam;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.familiar.feed.slides.model.SlidesPhotosMultiBitrateResponse;
import com.ss.android.ugc.aweme.feed.adapter.VideoViewHolderProducerParams;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.horizon.ability.ExtendVideoHolderAbility;
import com.ss.ugc.aweme.ImageUrlStruct;
import io.reactivex.Observable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0tCW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1660410tCW implements ISlidesService {
    public static final C1660410tCW LIZ = new C1660410tCW();

    @Override // com.bytedance.ies.ugc.aweme.photos.service.ISlidesService
    public final ExtendVideoHolderAbility getFeedVideoHolderAbility() {
        return new C1663100tGr();
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.service.ISlidesService
    public final boolean isNoteRemoveExperimentEnable() {
        return NoteRemoveExperiment.LIZ();
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.service.ISlidesService
    public final List<ImageUrlStruct> filterVideoClips(Aweme aweme) {
        return C1660490tCe.LIZIZ(aweme);
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.service.ISlidesService
    public final boolean isSlides(Aweme aweme) {
        return C1660490tCe.LJIIJJI(aweme);
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.service.ISlidesService
    public final InterfaceC1660390tCU createSlidesClipRepository(C1660370tCS param) {
        Intrinsics.checkNotNullParameter(param, "param");
        return C1660430tCY.LIZ(param);
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.service.ISlidesService
    public final InterfaceC8241033s getFeedShareSlidesPhotosViewHolder(InterfaceC8240033r interfaceC8240033r) {
        if (interfaceC8240033r != null && (interfaceC8240033r instanceof VideoViewHolderProducerParams)) {
            return new FeedShareHorizonSlidesViewHolder((VideoViewHolderProducerParams) interfaceC8240033r);
        }
        return null;
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.service.ISlidesService
    public final InterfaceC8241033s getNormalHorizonSlidesViewHolder(InterfaceC8240033r interfaceC8240033r) {
        if (interfaceC8240033r != null && (interfaceC8240033r instanceof VideoViewHolderProducerParams)) {
            return new HorizonSlidesViewHolder((VideoViewHolderProducerParams) interfaceC8240033r);
        }
        return null;
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.service.ISlidesService
    public final Observable<SlidesPhotosMultiBitrateResponse> getPhotosMultiBitrateList(SlidesPhotosMultiBitrateParam param) {
        Intrinsics.checkNotNullParameter(param, "param");
        return SlidesPhotosMultiBitrateApi.LIZ.getPhotosMultiBitrateList(param);
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.service.ISlidesService
    public final int getDynamicCount(Aweme aweme) {
        List listLIZIZ;
        if (!C21629519e6.LJJJIL(aweme) || (listLIZIZ = C1660490tCe.LIZIZ(aweme)) == null) {
            return 0;
        }
        return listLIZIZ.size();
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.service.ISlidesService
    public final boolean isSlidesEnableDetail(Aweme aweme) {
        if (aweme == null) {
            return false;
        }
        if (C209100kY.LIZ && C1660490tCe.LJIIJJI(aweme) && !AwemeRawAdExtensions.LJIJ(aweme)) {
            return true;
        }
        return C1079290e5E.LIZIZ.LIZIZ(aweme);
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.service.ISlidesService
    public final boolean isVideoSlides(Aweme aweme) {
        List<ImageUrlStruct> list;
        if (C1660490tCe.LJIIJJI(aweme)) {
            if (aweme != null && (list = aweme.images) != null) {
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    if (((ImageUrlStruct) it.next()).clipType != 4) {
                        return false;
                    }
                }
                return true;
            }
            return true;
        }
        return false;
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.service.ISlidesService
    public final List<ImageUrlStruct> filterImageClips(Aweme aweme) {
        List<ImageUrlStruct> list;
        ArrayList arrayList = null;
        if (aweme != null) {
            list = aweme.images;
        } else {
            list = null;
        }
        if (!C1660490tCe.LJIIJJI(aweme)) {
            if (list != null) {
                arrayList = new ArrayList();
                for (Object obj : list) {
                    if (((ImageUrlStruct) obj).clipType != 1) {
                        arrayList.add(obj);
                    }
                }
            }
        } else if (list != null) {
            arrayList = new ArrayList();
            for (Object obj2 : list) {
                int i = ((ImageUrlStruct) obj2).clipType;
                if (i != 1 && i != 3 && i != 4) {
                    arrayList.add(obj2);
                }
            }
        }
        return arrayList;
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.service.ISlidesService
    public final boolean isDynamicClip(Aweme aweme, int i) {
        return C1660490tCe.LJFF(aweme, i);
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.service.ISlidesService
    public final boolean isSlidesClip(Aweme aweme, int i) {
        return C1660490tCe.LJIIL(aweme, i);
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.service.ISlidesService
    public final void setLivePhotoIcon(View view, Aweme aweme) {
        if (view instanceof ImageView) {
            ((ImageView) view).setImageResource(R.drawable.__res_0x7f08156c);
        }
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.service.ISlidesService
    public final boolean isDynamicClip(Integer num, boolean z) {
        if (((z || C1660420tCX.LIZ) && C1660490tCe.LJIIJ(num)) || C1660490tCe.LJIILJJIL(num)) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.service.ISlidesService
    public final boolean awemeValidForGalleryProgress(Aweme aweme, int i) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        List<ImageUrlStruct> list;
        if (!C21629519e6.LJJJJI(aweme) && i <= 1) {
            z = false;
        } else {
            z = true;
        }
        if (!C21629519e6.LJJJIL(aweme) && !C21629519e6.LJIL(aweme)) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (aweme != null && aweme.isStory() && z && z2) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (PhotosService.LIZIZ.LJIIL(aweme) && aweme != null && (list = aweme.images) != null && list.size() > 1 && aweme != null && !aweme.isStory()) {
            z4 = true;
        } else {
            z4 = false;
        }
        if (C21629519e6.LJIL(aweme) && z) {
            z5 = true;
        } else {
            z5 = false;
        }
        if (!z4 && !z3 && !z5) {
            return false;
        }
        return true;
    }
}
