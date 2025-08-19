package X;

import android.text.TextUtils;
import android.view.View;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0YBo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public abstract class AbstractC874330YBo extends AbstractC874340YBp {
    @Override // X.AbstractC874340YBp
    public final int[] j2() {
        return C10K4.LIZ(201);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC1332560kfj
    public final void K0() {
        Video video;
        String str;
        T t2 = this.a;
        if (t2 != 0 && (video = ((Aweme) t2).getVideo()) != null) {
            if (video.getCover() != null) {
                UrlModel cover = video.getCover();
                Intrinsics.checkNotNull(cover);
                if (cover.getUrlList() != null) {
                    UrlModel cover2 = video.getCover();
                    Intrinsics.checkNotNull(cover2);
                    List<String> urlList = cover2.getUrlList();
                    if (urlList == null || urlList.size() != 0) {
                        UrlModel cover3 = video.getCover();
                        Intrinsics.checkNotNull(cover3);
                        List<String> urlList2 = cover3.getUrlList();
                        if (urlList2 != null) {
                            str = urlList2.get(0);
                        } else {
                            str = null;
                        }
                        if (!TextUtils.isEmpty(str)) {
                            l2(video.getCover(), "TeenAbsCellViewHolder");
                            return;
                        }
                    }
                }
            }
            this.b.setImageResource(R.color.__res_0x7f060040);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC874330YBo(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC874340YBp
    public final void l2(UrlModel urlModel, String str) {
        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(urlModel));
        if (j2() != null) {
            lightenImageRequestBuilderLoad.LIZLLL(j2());
        }
        lightenImageRequestBuilderLoad.into(this.b);
        lightenImageRequestBuilderLoad.callerId("TeenAbsCellViewHolder");
        lightenImageRequestBuilderLoad.display();
        T t2 = this.a;
        if (t2 != 0 && ((Aweme) t2).getVideo() != null) {
            Video video = ((Aweme) this.a).getVideo();
            Intrinsics.checkNotNull(video);
            video.setCachedOuterCoverUrl(urlModel);
            Video video2 = ((Aweme) this.a).getVideo();
            Intrinsics.checkNotNull(video2);
            video2.setCachedOuterCoverSize(j2());
        }
    }
}
